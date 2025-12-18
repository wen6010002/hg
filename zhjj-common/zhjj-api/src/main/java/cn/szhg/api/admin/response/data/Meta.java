package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class Meta implements Serializable {
  private String title;

  private List<String> roles;

  private List<String> auths;
}
