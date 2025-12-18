package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 权限信息
 *
 * @author 30597
 * @since 2025-04-18 14:39
 */
@Data
public class PermissionInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 权限ID
     */
    private String id;

    /**
     * 权限标识
     */
    private String permit;

    /**
       * 权限名称
       */
      private String name;

      /**
       * 权限编码
       */
      private String code;

      /**
       * 权限类型
       */
      private String type;

      /**
       * 权限路径
       */
      private String path;

      /**
       * 权限图标
       */
      private String icon;

      /**
       * 权限排序
       */
      private Integer sort;

      /**
       * 父级ID
       */
      private String parentId;

      /**
       * 状态
       */
      private Integer status;
}
