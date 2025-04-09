package cn.szhg.tduck.treasure.dto;

import cn.szhg.tduck.common.util.LocalDateTimeDeserializer1;
import cn.szhg.tduck.common.util.LocalDateTimeSerializer1;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class TimeDto {

    @Schema(title = "createTime1", description = "创建时间1")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    @JsonDeserialize(using = LocalDateTimeDeserializer1.class)
    @JsonSerialize(using = LocalDateTimeSerializer1.class)
    private LocalDateTime createTime1;




    private Boolean success;


}
