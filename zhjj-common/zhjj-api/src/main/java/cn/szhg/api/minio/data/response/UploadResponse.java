package cn.szhg.api.minio.data.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
public class UploadResponse {

    private String bucketName;

    private String minIoUrl;

    private String nginxUrl;

    private String minioFileName;

    private String tempMinIoUrl;

    public UploadResponse(String minIoUrl, String nginxUrl) {
        this.minIoUrl = minIoUrl;
        this.nginxUrl = nginxUrl;
    }

    public UploadResponse(String minIoUrl, String tempMinIoUrl, String minioFileName) {
        this.minIoUrl = minIoUrl;
        this.tempMinIoUrl = tempMinIoUrl;
        this.minioFileName = minioFileName;
    }
    public UploadResponse(String tempMinIoUrl) {
        this.tempMinIoUrl = tempMinIoUrl;
    }
}
