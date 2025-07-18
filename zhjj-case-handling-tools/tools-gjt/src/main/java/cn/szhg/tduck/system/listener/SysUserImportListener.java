//package cn.szhg.tduck.system.listener;
//
//import cn.hutool.core.bean.BeanUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.common.util.SpringContextUtils;
//import cn.szhg.tduck.framework.excel.core.ExcelListener;
//import cn.szhg.tduck.framework.excel.core.ExcelResult;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.service.SysConfigService;
//import cn.szhg.tduck.system.service.SysUserService;
//import com.alibaba.excel.context.AnalysisContext;
//import com.alibaba.excel.event.AnalysisEventListener;
//import lombok.extern.slf4j.Slf4j;
//
//import java.util.List;
//
//import static cn.szhg.tduck.system.constant.SysConfigConstants.DEFAULT_PASSWORD;
//
//
///**
// * 系统用户自定义导入
// *
// * @author Lion Li
// */
//@Slf4j
//public class SysUserImportListener extends AnalysisEventListener<SysUserEntity> implements ExcelListener<SysUserEntity> {
//
//    private final SysUserService userService;
//
//    private final String password;
//
//    private final Boolean isUpdateSupport;
//
//    private final String operName;
//    private final StringBuilder successMsg = new StringBuilder();
//    private final StringBuilder failureMsg = new StringBuilder();
//    private int successNum = 0;
//    private int failureNum = 0;
//
//    public SysUserImportListener(Boolean isUpdateSupport) {
//        String initPassword = SpringContextUtils.getBean(SysConfigService.class).getConfigValueByKey(DEFAULT_PASSWORD);
//        this.userService = SpringContextUtils.getBean(SysUserService.class);
//        this.password = SecurityUtils.encryptPassword(initPassword);
//        this.isUpdateSupport = isUpdateSupport;
//        this.operName = SecurityUtils.getUsername();
//    }
//
//    @Override
//    public void invoke(SysUserEntity userVo, AnalysisContext context) {
//        SysUserEntity user = this.userService.getUserByUsername(userVo.getUsername());
//        try {
//            // 验证是否存在这个用户
//            if (ObjectUtil.isNull(user)) {
//                user = BeanUtil.toBean(userVo, SysUserEntity.class);
//                user.setPassword(password);
//                user.setCreateBy(operName);
//                userService.insertUser(user);
//                successNum++;
//                successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getUsername()).append(" 导入成功");
//            } else if (isUpdateSupport) {
//                user.setUpdateBy(operName);
//                //userService.updateUser(user);
//                successNum++;
//                successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getUsername()).append(" 更新成功");
//            } else {
//                failureNum++;
//                failureMsg.append("<br/>").append(failureNum).append("、账号 ").append(user.getUsername()).append(" 已存在");
//            }
//        } catch (Exception e) {
//            failureNum++;
//            String msg = "<br/>" + failureNum + "、账号 " + user.getUsername() + " 导入失败：";
//            failureMsg.append(msg).append(e.getMessage());
//            log.error(msg, e);
//        }
//    }
//
//    @Override
//    public void doAfterAllAnalysed(AnalysisContext context) {
//
//    }
//
//    @Override
//    public ExcelResult<SysUserEntity> getExcelResult() {
//        return new ExcelResult<SysUserEntity>() {
//
//            @Override
//            public String getAnalysis() {
//                if (failureNum > 0) {
//                    failureMsg.insert(0, "很抱歉,导入失败！共 " + failureNum + " 条数据格式不正确,错误如下：");
//                    throw new RuntimeException(failureMsg.toString());
//                } else {
//                    successMsg.insert(0, "恭喜您,数据已全部导入成功！共 " + successNum + " 条,数据如下：");
//                }
//                return successMsg.toString();
//            }
//
//            @Override
//            public List<SysUserEntity> getList() {
//                return null;
//            }
//
//            @Override
//            public List<String> getErrorList() {
//                return null;
//            }
//        };
//    }
//}
