package cn.szhg.profile.domain.service.personal.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.neo4j.response.data.PersonBasicInfoVO;
import cn.szhg.api.oa.response.data.DfljTableVO;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;
import cn.szhg.profile.domain.entity.personal.*;
import cn.szhg.profile.domain.enums.personal.AcheNameEnum;
import cn.szhg.profile.domain.enums.personal.GptType;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.profile.domain.strategy.personal.Strategy;
import cn.szhg.profile.domain.strategy.personal.impl.GptStrategyFactory;
import cn.szhg.profile.infrastructure.mysql.mapper.PersonalMapper;
import cn.szhg.profile.infrastructure.mysql.mapper.PunishMapper;
import cn.szhg.profile.vo.personal.personal.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * 数字画像服务实现类
 * 提供个人画像的综合信息查询功能，包括基本信息、工作履历、考核评价、问题线索等
 * 集成AI生成功能，使用GPT模型生成个人画像分析报告
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class PersonalServiceImpl implements PersonalService {

    private final XfProblemFacadeService xfProblemFacadeService;

    private final DfljTableFacadeService dfljTableFacadeService;

    private final PersonalMapper personalMapper;

    private final MinioFacadeService minioFacadeService;

    private final StringRedisTemplate stringRedisTemplate;

    private final PunishMapper punishMapper;

    private final GptStrategyFactory gptStrategyFactory;

    private final RestTemplate restTemplate;

    /**
     * GPT服务地址
     */
    private static final String GPT_URL = "http://10.94.81.135:8098/api/v1/openai/chat/completions";

    /**
     * GPT模型ID
     */
    private static final String MODEL = "7eb2f181-8c9a-4666-972a-33b9361d18da";

    /**
     * GPT API密钥
     */
    private static final String APIKEY = "HQ66NFK-AHM4DC5-KDRWCKY-HJX0AZZ";

    /**
     * 异步执行线程池，用于并发调用GPT接口
     * 核心线程数为CPU核心数，最大线程数为CPU核心数的5倍
     * 使用调用者运行策略防止任务被拒绝
     */
    private final ExecutorService executorService = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors() * 5,
            60L, TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(Runtime.getRuntime().availableProcessors() * 5), new ThreadPoolExecutor.CallerRunsPolicy());


    /**
     * 获取人员基本信息
     *
     * @param code 人员编码
     * @return 人员基本信息，如果未找到则返回空对象
     */
    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        PersonBasicInfoVO basicInfo = personalMapper.getBasicInfo(code);
        return basicInfo == null ? new PersonBasicInfoVO() : basicInfo;
    }

    /**
     * 获取工作调动信息列表
     *
     * @param code 人员编码
     * @return 工作调动记录列表
     */
    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }

    /**
     * 获取考核评价信息列表
     * 按年份倒序排列，并将考核日期格式化为年份（前4位）
     *
     * @param code 人员编码
     * @return 考核评价记录列表
     */
    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code)
                .stream()
                .sorted(Collections.reverseOrder())
                .peek(assessmentVO -> {
                    // 提取年份：将完整日期格式化为年份（前4位）
                    assessmentVO.setAssessDate(assessmentVO.getAssessDate().substring(0, 4));
                })
                .collect(Collectors.toList());
    }

    /**
     * 获取问题线索主要数据列表
     * 从信访问题系统查询并转换为问题摘要信息
     *
     * @param code 人员编码
     * @return 问题线索摘要列表
     */
    @Override
    public List<ProblemMainDataVO> getProblemMainData(String code) {
        return xfProblemFacadeService.getList(code).getDatas()
                .stream()
                .map(this::convertToProblemMainDataVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换问题数据为问题摘要VO
     * 提取问题的关键信息（日期、类型、描述）
     *
     * @param problem 信访问题信息
     * @return 问题线索摘要信息
     */
    private ProblemMainDataVO convertToProblemMainDataVO(XfProblemInfo problem) {
        ProblemMainDataVO problemMainData = new ProblemMainDataVO();

        // 优先使用处理时间，若不存在则使用创建时间
        String dateToFormat = StrUtil.isNotBlank(problem.getHandTime()) ?
                problem.getHandTime() : problem.getCreateDate();

        // 格式化日期
        if (StrUtil.isNotBlank(dateToFormat)) {
            problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(dateToFormat), PersonalConstant.LOCAL_DATE_FORMAT));
        }

        problemMainData.setProblemType(problem.getProblemType());
        problemMainData.setProblemDetail(problem.getProblemDesc());
        return problemMainData;
    }

    /**
     * 获取档案立卷数据列表
     * 只查询已完成状态的档案，并为每条记录生成预览和下载链接
     *
     * @param code 人员编码
     * @return 档案立卷数据列表，包含预览和下载路径
     */
    @Override
    @Transactional(readOnly = true)
    public List<BusDfljTableVO> getDflzData(String code) {
        return dfljTableFacadeService.getDataByCodeAndStatus(code, PersonalConstant.STATUS_FINISH).getDatas()
                .stream()
                .map(this::convertToDfljTableVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换档案立卷数据为VO对象
     * 通过MinIO服务生成文件的预览和下载链接
     *
     * @param busDfljTable 档案立卷数据
     * @return 包含预览和下载路径的VO对象
     */
    private BusDfljTableVO convertToDfljTableVO(DfljTableVO busDfljTable) {
        BusDfljTableVO busDfljTableVO = new BusDfljTableVO();
        busDfljTableVO.setDate(busDfljTable.getDate());
        busDfljTableVO.setContent(busDfljTable.getContent());

        // 构建年份路径（用于MinIO对象存储）
        String yearPath = busDfljTable.getDate().getYear() + PersonalConstant.SEPARATOR;
        // 生成预览URL
        busDfljTableVO.setPreviewPath(minioFacadeService.getPreviewUrl(
                busDfljTable.getProfilePath(), busDfljTable.getBucket(), yearPath).getData());
        // 生成下载URL
        busDfljTableVO.setDownloadPath(minioFacadeService.getDownloadUrl(
                busDfljTable.getProfilePath(), busDfljTable.getBucket(), yearPath).getData());

        return busDfljTableVO;
    }

    /**
     * 获取廉政信息列表
     *
     * @param code 人员编码
     * @return 廉政信息列表
     */
    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    /**
     * 获取奖励信息列表
     *
     * @param code 人员编码
     * @return 奖励信息列表
     */
    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }

    /**
     * 获取党组织评价意见列表
     * TODO: 当前返回占位数据，需要对接真实的组织评价系统
     *
     * @param code 人员编码
     * @return 党组织评价意见列表
     */
    @Override
    public List<OrganizationalVO> organizationalOpinions(String code) {
        // TODO: 实现真实的业务逻辑，当前返回占位数据
        List<OrganizationalVO> ans = new ArrayList<>();
        for (int i = 1; i <= PersonalConstant.ORGANIZATIONAL_OPINIONS_COUNT; i++) {
            ans.add(new OrganizationalVO("获取党组织评价意见" + i));
        }
        return ans;
    }

    /**
     * 获取个人事项漏报瞒报信息列表
     *
     * @param code 人员编码
     * @return 漏报瞒报信息列表
     */
    @Override
    public List<UnderreportingVO> personNotMatch(String code) {
        return personalMapper.personNotMatch(code);
    }

    /**
     * 获取个人详细信息
     *
     * @param code 人员编码
     * @return 个人详细信息
     */
    @Override
    public EmployeeInfoVO getPersonalInfo(String code) {
        return personalMapper.getPersonalInfo(code);
    }

    /**
     * 获取个人履历信息列表
     *
     * @param code 人员编码
     * @return 履历信息列表
     */
    @Override
    public List<ResumeVO> getResume(String code) {
        return personalMapper.getResume(code);
    }

    /**
     * 获取家庭成员信息列表
     *
     * @param code 人员编码
     * @return 家庭成员信息列表
     */
    @Override
    public List<FamilyMemberInfoVO> getFamilyMember(String code) {
        return personalMapper.getFamilyMember(code);
    }

    /**
     * 获取教育经历信息列表
     *
     * @param code 人员编码
     * @return 教育经历信息列表
     */
    @Override
    public List<EducationRecordVO> getEducation(String code) {
        return personalMapper.getEducation(code);
    }

    /**
     * 获取个人综合评分
     * TODO: 当前返回默认评分，需要对接真实的评分系统
     *
     * @param code 人员编码
     * @return 综合评分数据（包含多个维度的评分）
     */
    @Override
    public ScoreVO getScore(String code) {
        // TODO: 没有实表，当前返回默认评分数据
        return new ScoreVO(
                PersonalConstant.DEFAULT_SCORE,
                PersonalConstant.DEFAULT_SCORE,
                PersonalConstant.DEFAULT_SCORE,
                PersonalConstant.DEFAULT_SCORE,
                PersonalConstant.DEFAULT_SCORE,
                PersonalConstant.DEFAULT_SCORE
        );
    }

    /**
     * 使用GPT生成个人画像综合分析报告
     * 该方法会根据人员的各类信息（基本信息、廉政情况、工作履历等）调用GPT生成多维度的分析报告
     * 使用Redis缓存避免重复调用，使用异步并发方式提升生成速度
     * 业务流程：
     * 1. 检查Redis缓存，如果存在直接返回
     * 2. 查询惩戒记录，判断是否需要使用严厉语气
     * 3. 遍历所有GPT类型（基本信息、廉政、工作等维度）并发调用GPT接口
     * 4. 合并所有GPT响应结果
     * 5. 将结果缓存到Redis并返回
     *
     * @param code 人员编码
     * @return GPT生成的个人画像综合分析报告
     * @throws RuntimeException 当人员编码为空时抛出异常
     */
    @Override
    public String getAllGptInfo(String code) {
        if (code == null || code.isEmpty()) {
            throw new RuntimeException("海关编码不能为空");
        }
        String redisKey = getGptInfoRedisKey(code);

        // 优先从缓存中获取
        if (stringRedisTemplate.hasKey(redisKey)) {
            return stringRedisTemplate.opsForValue().get(redisKey);
        }

        // 查询惩戒信息，如果有惩戒记录则使用严厉语气生成报告
        LambdaQueryWrapper<Punish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Punish::getCode, code);
        List<Punish> punishList = punishMapper.selectList(queryWrapper);
        final boolean badFlag = !punishList.isEmpty();

        // 使用CompletableFuture异步并发调用GPT接口，针对每个维度生成报告
        List<CompletableFuture<String>> futures = new ArrayList<>();
        for (GptType type : GptType.values()) {
            CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                // 从策略工厂中获取对应类型的策略
                Strategy strategy = gptStrategyFactory.getStrategy(type);
                // 使用策略获取该维度的数据并构建GPT请求
                GptInfo gptInfo = strategy.getGptInfo(code, badFlag);
                if (gptInfo == null || StringUtils.isEmpty(gptInfo.getDataJson())) {
                    return "";
                }
                String requestOrder = gptInfo.toString();
                try {
                    // 调用GPT接口获取响应
                    String result = getGptResponse(requestOrder);
                    System.out.println(Thread.currentThread().getName() + "-result = " + result);
                    return result;
                } catch (Exception e) {
                    e.printStackTrace();
                    return "";
                }
            }, executorService);
            futures.add(future);
        }

        // 等待所有异步任务完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // 合并所有GPT响应结果
        StringBuilder builder = new StringBuilder();
        futures.forEach(future -> {
            try {
                String s = future.get();
                if (StringUtils.isNotBlank(s)) {
                    // 格式化换行：将双换行替换为换行+制表符
                    builder.append(s.replaceAll("\n\n", "\n\t"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        String result = builder.toString();
        // 将结果缓存到Redis，设置过期时间
        stringRedisTemplate.opsForValue().set(redisKey, result, AcheNameEnum.GPT_INFO.getAcheTime(), TimeUnit.SECONDS);

        return result;
    }

    /**
     * 生成GPT信息的Redis缓存键
     *
     * @param code 人员编码
     * @return Redis缓存键，格式为：gpt_info:编码
     */
    private String getGptInfoRedisKey(String code) {
        return AcheNameEnum.GPT_INFO.getAcheName() + ":" + code;
    }

    /**
     * 调用GPT接口获取响应
     * 发送HTTP请求到GPT服务，获取生成的文本内容
     *
     * @param request GPT请求内容（包含prompt和数据）
     * @return GPT生成的响应文本，已去除think标签内容
     * @throws RuntimeException 当GPT响应异常时抛出
     */
    private String getGptResponse(String request) {
        // 设置请求头，添加Bearer Token认证
        HttpHeaders requestHeaders = new HttpHeaders();
        requestHeaders.set("Authorization", "Bearer " + APIKEY);

        // 构建GPT请求体
        List<ChatCompletionMessage> messages = new ArrayList<>();
        messages.add(ChatCompletionMessage.builder()
                .content(request)
                .role(ChatCompletionMessage.Role.USER.getName())
                .build());
        ChatCompletion chat = ChatCompletion.builder()
                .model(MODEL)
                .messages(messages)
                .build();

        // 发送HTTP POST请求到GPT服务
        HttpEntity<ChatCompletion> requestEntity = new HttpEntity<>(chat, requestHeaders);
        ChatResponse chatResponse = restTemplate.postForObject(GPT_URL, requestEntity, ChatResponse.class);

        // 提取响应内容
        String result = Optional.ofNullable(chatResponse)
                .map(ChatResponse::getMessage)
                .map(ChatCompletionMessage::getContent)
                .orElseThrow(() -> new RuntimeException("响应异常"));

        // 去除GPT思考过程标签（<think>...</think>）
        return result.replaceAll("(?s)<think>.*?</think>", "");
    }

}
