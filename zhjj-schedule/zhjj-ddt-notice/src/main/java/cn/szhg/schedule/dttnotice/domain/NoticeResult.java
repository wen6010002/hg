package cn.szhg.schedule.dttnotice.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * 通知结构
 *
 * @author 30597
 * @since 2025-07-31 14:13
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoticeResult {
    private Set<String> sendedUserIds;

    private Integer noticeCount;
}
