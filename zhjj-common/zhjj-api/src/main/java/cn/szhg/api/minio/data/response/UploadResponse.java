package cn.szhg.api.minio.data.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 用途
 * <p>
 *
 * @Description
 * @Author 10045
 * @Date 2023/6/14 10:14
 **/
@Accessors(chain = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String bucketName;

    private String uploadUrl;

    private String minioFileName;

    private Long fileId;

    public UploadResponse(String uploadUrl, Long fileId) {
        this.uploadUrl = uploadUrl;
        this.fileId = fileId;
    }
}
