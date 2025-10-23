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
 * 数字画像-业务实现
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

    private static final String GPT_URL = "http://10.94.81.135:8098/api/v1/openai/chat/completions";

    private static final String MODEL = "7eb2f181-8c9a-4666-972a-33b9361d18da";

    private static final String APIKEY = "HQ66NFK-AHM4DC5-KDRWCKY-HJX0AZZ";

    private final ExecutorService executorService = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors() * 5,
            60L, TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(Runtime.getRuntime().availableProcessors() * 5), new ThreadPoolExecutor.CallerRunsPolicy());


    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        PersonBasicInfoVO basicInfo = personalMapper.getBasicInfo(code);
        return basicInfo == null ? new PersonBasicInfoVO() : basicInfo;
    }

    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }

    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code)
                .stream()
                .sorted(Collections.reverseOrder())
                .peek(assessmentVO -> {
                    // 创建新对象或修改后返回
                    assessmentVO.setAssessDate(assessmentVO.getAssessDate().substring(0, 4));
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProblemMainDataVO> getProblemMainData(String code) {
        return xfProblemFacadeService.getList(code).getDatas()
                .stream()
                .map(this::convertToProblemMainDataVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换问题数据
     * @param problem 问题数据
     * @return 问题线索摘要信息
     */
    private ProblemMainDataVO convertToProblemMainDataVO(XfProblemInfo problem) {
        ProblemMainDataVO problemMainData = new ProblemMainDataVO();

        String dateToFormat = StrUtil.isNotBlank(problem.getHandTime()) ?
                problem.getHandTime() : problem.getCreateDate();

        if (StrUtil.isNotBlank(dateToFormat)) {
            problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(dateToFormat), PersonalConstant.LOCAL_DATE_FORMAT));
        }

        problemMainData.setProblemType(problem.getProblemType());
        problemMainData.setProblemDetail(problem.getProblemDesc());
        return problemMainData;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusDfljTableVO> getDflzData(String code) {
        return dfljTableFacadeService.getDataByCodeAndStatus(code, PersonalConstant.STATUS_FINISH).getDatas()
                .stream()
                .map(this::convertToDfljTableVO)
                .collect(Collectors.toList());
    }

    /**
     * 转换为VO对象
     *
     * @param busDfljTable 数据库对象
     * @return VO对象
     */
    private BusDfljTableVO convertToDfljTableVO(DfljTableVO busDfljTable) {
        BusDfljTableVO busDfljTableVO = new BusDfljTableVO();
        busDfljTableVO.setDate(busDfljTable.getDate());
        busDfljTableVO.setContent(busDfljTable.getContent());

        String yearPath = busDfljTable.getDate().getYear() + PersonalConstant.SEPARATOR;
        busDfljTableVO.setPreviewPath(minioFacadeService.getPreviewUrl(
                busDfljTable.getProfilePath(), busDfljTable.getBucket(), yearPath).getData());
        busDfljTableVO.setDownloadPath(minioFacadeService.getDownloadUrl(
                busDfljTable.getProfilePath(), busDfljTable.getBucket(), yearPath).getData());

        return busDfljTableVO;
    }

    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }

    @Override
    public List<OrganizationalVO> organizationalOpinions(String code) {
        // TODO: 实现真实的业务逻辑，当前返回占位数据
        List<OrganizationalVO> ans = new ArrayList<>();
        for (int i = 1; i <= PersonalConstant.ORGANIZATIONAL_OPINIONS_COUNT; i++) {
            ans.add(new OrganizationalVO("获取党组织评价意见" + i));
        }
        return ans;
    }

    @Override
    public List<UnderreportingVO> personNotMatch(String code) {
        return personalMapper.personNotMatch(code);
    }

    @Override
    public EmployeeInfoVO getPersonalInfo(String code) {
        return personalMapper.getPersonalInfo(code);
    }

    @Override
    public List<ResumeVO> getResume(String code) {
        return personalMapper.getResume(code);
    }

    @Override
    public List<FamilyMemberInfoVO> getFamilyMember(String code) {
        return personalMapper.getFamilyMember(code);
    }

    @Override
    public List<EducationRecordVO> getEducation(String code) {
        return personalMapper.getEducation(code);
    }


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

    @Override
    public String getAllGptInfo(String code) {
        if (code == null || code.isEmpty()) {
            throw new RuntimeException("海关编码不能为空");
        }
        String redisKey = getGptInfoRedisKey(code);
        //判断缓存中是否存在
        if (stringRedisTemplate.hasKey(redisKey)) {
            return stringRedisTemplate.opsForValue().get(redisKey);
        }

        // 使用CompletableFuture异步获取数据

        //先获取惩戒信息 如果有惩戒信息就使用最严厉的语气
        LambdaQueryWrapper<Punish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Punish::getCode, code);
        List<Punish> punishList = punishMapper.selectList(queryWrapper);
        final boolean badFlag = !punishList.isEmpty();

        List<CompletableFuture<String>> futures = new ArrayList<>();
        for (GptType type : GptType.values()) {
            CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
                // 从策略工厂中获取策略
                Strategy strategy = gptStrategyFactory.getStrategy(type);
                // 使用策略获取数据
                GptInfo gptInfo = strategy.getGptInfo(code,badFlag);
                if (gptInfo == null || StringUtils.isEmpty(gptInfo.getDataJson())) {
                    return "";
                }
                String requestOrder = gptInfo.toString();
//                System.out.println(Thread.currentThread().getName() + "-requestOrder = " + requestOrder);
                try {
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
        StringBuilder builder = new StringBuilder();
        futures.forEach(future -> {
            try {
                String s = future.get();
                if (StringUtils.isNotBlank(s)) {
                    builder.append(s.replaceAll("\n\n", "\n\t"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        String result = builder.toString();
        stringRedisTemplate.opsForValue().set(redisKey, result, AcheNameEnum.GPT_INFO.getAcheTime(), TimeUnit.SECONDS);

        return result;

    }

    /**
     * 获取gpt信息缓存key
     * @param code 关号
     * @return 缓存key
     */
    private String getGptInfoRedisKey(String code) {
        return AcheNameEnum.GPT_INFO.getAcheName() + ":" + code;
    }

    private String getGptResponse(String request) {
        // 设置请求头
        HttpHeaders requestHeaders = new HttpHeaders();
        requestHeaders.set("Authorization", "Bearer " + APIKEY);
        //设置请求体
        List<ChatCompletionMessage> messages = new ArrayList<>();
        messages.add(ChatCompletionMessage.builder()
                .content(request)
                .role(ChatCompletionMessage.Role.USER.getName())
                .build());
        ChatCompletion chat = ChatCompletion.builder()
                .model(MODEL)
                .messages(messages)
                .build();
        HttpEntity<ChatCompletion> requestEntity = new HttpEntity<>(chat, requestHeaders);
        ChatResponse chatResponse = restTemplate.postForObject(GPT_URL, requestEntity, ChatResponse.class);
        String result = Optional.ofNullable(chatResponse).map(ChatResponse::getMessage).map(ChatCompletionMessage::getContent)
                .orElseThrow(() -> new RuntimeException("响应异常"));
        //通过正则表单式去掉开头的<think>和结尾为</think>直接的内容
        return result.replaceAll("(?s)<think>.*?</think>", "");
    }

}
