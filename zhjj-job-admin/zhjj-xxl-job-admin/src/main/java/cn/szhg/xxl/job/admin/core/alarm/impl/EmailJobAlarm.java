package cn.szhg.xxl.job.admin.core.alarm.impl;

import cn.szhg.api.notice.service.NoticeFacadeService;
import cn.szhg.xxl.job.admin.core.alarm.JobAlarm;
import cn.szhg.xxl.job.admin.core.conf.XxlJobAdminConfig;
import cn.szhg.xxl.job.admin.core.model.XxlJobGroup;
import cn.szhg.xxl.job.admin.core.model.XxlJobInfo;
import cn.szhg.xxl.job.admin.core.model.XxlJobLog;
import cn.szhg.xxl.job.admin.core.util.I18nUtil;
import com.xxl.job.core.biz.model.ReturnT;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.text.MessageFormat;

/**
 * job alarm by email
 *
 * @author xuxueli 2020-01-19
 */

@Component
@RequiredArgsConstructor
public class EmailJobAlarm implements JobAlarm {
    private static final Logger logger = LoggerFactory.getLogger(EmailJobAlarm.class);

    @DubboReference(version = "1.0.0")
    private  NoticeFacadeService noticeFacadeService;


    /**
     * fail alarm
     *
     */
    @Override
    public boolean doAlarm(XxlJobInfo info, XxlJobLog jobLog){
        logger.info("触发失败系统{}", jobLog.getId());
        boolean alarmResult = true;
        // send monitor email
        if (info!=null && info.getAlarmEmail()!=null && !info.getAlarmEmail().trim().isEmpty()) {
            // alarmContent
            String alarmContent = "Alarm Job LogId=" + jobLog.getId();
            if (jobLog.getTriggerCode() != ReturnT.SUCCESS_CODE) {
                alarmContent += "<br>TriggerMsg=<br>" + jobLog.getTriggerMsg();
            }
            if (jobLog.getHandleCode()>0 && jobLog.getHandleCode() != ReturnT.SUCCESS_CODE) {
                alarmContent += "<br>HandleCode=" + jobLog.getHandleMsg();
            }

            // email info
            XxlJobGroup group = XxlJobAdminConfig.getAdminConfig().getXxlJobGroupDao().load(info.getJobGroup());
            String personal = I18nUtil.getString("admin_name_full");
            String title = I18nUtil.getString("jobconf_monitor");
            String content = MessageFormat.format(loadEmailJobAlarmTemplate(),
                    group!=null?group.getTitle():"null",
                    info.getId(),
                    info.getJobDesc(),
                    alarmContent);
            String username = info.getAlarmEmail().split(",")[0];
            String uid = info.getAlarmEmail().split(",")[1];
            try {
                noticeFacadeService.sendH2012Notice(uid, username, content);
            } catch (Exception e) {
                logger.error(">>>>>>>>>>> xxl-job, job fail alarm msg send error, JobLogId:{}", jobLog.getId(), e);
                alarmResult = false;
            }

        }

        return alarmResult;
    }

    /**
     * load email job alarm template
     *
     * @return
     */
    private static final String loadEmailJobAlarmTemplate(){
        String mailBodyTemplate = "<h5>" + I18nUtil.getString("jobconf_monitor_detail") + "：</span>" +
                "<table border=\"1\" cellpadding=\"3\" style=\"border-collapse:collapse; width:80%;\" >\n" +
                "   <thead style=\"font-weight: bold;color: #ffffff;background-color: #ff8c00;\" >" +
                "      <tr>\n" +
                "         <td width=\"20%\" >"+ I18nUtil.getString("jobinfo_field_jobgroup") +"</td>\n" +
                "         <td width=\"10%\" >"+ I18nUtil.getString("jobinfo_field_id") +"</td>\n" +
                "         <td width=\"20%\" >"+ I18nUtil.getString("jobinfo_field_jobdesc") +"</td>\n" +
                "         <td width=\"10%\" >"+ I18nUtil.getString("jobconf_monitor_alarm_title") +"</td>\n" +
                "         <td width=\"40%\" >"+ I18nUtil.getString("jobconf_monitor_alarm_content") +"</td>\n" +
                "      </tr>\n" +
                "   </thead>\n" +
                "   <tbody>\n" +
                "      <tr>\n" +
                "         <td>{0}</td>\n" +
                "         <td>{1}</td>\n" +
                "         <td>{2}</td>\n" +
                "         <td>"+ I18nUtil.getString("jobconf_monitor_alarm_type") +"</td>\n" +
                "         <td>{3}</td>\n" +
                "      </tr>\n" +
                "   </tbody>\n" +
                "</table>";

        return mailBodyTemplate;
    }

}
