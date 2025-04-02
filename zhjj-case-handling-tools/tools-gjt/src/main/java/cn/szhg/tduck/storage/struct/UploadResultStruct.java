package cn.szhg.tduck.storage.struct;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * @author : smalljop
 * @description : 上传收集结果
 * @create :  2021/06/07 16:37
 **/
@NoArgsConstructor
@AllArgsConstructor
public class UploadResultStruct {

    private String name;
    private String  url;
    private Long uid;
    private String status;

    public UploadResultStruct(String name, Object url) {
        this.name = name;
        this.url = url.toString();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(Object url) {
        this.url = url.toString();
    }

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
