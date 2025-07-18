package cn.szhg.tduck.system.vo;

import cn.szhg.tduck.system.entity.SysDeptEntity;
import cn.szhg.tduck.system.entity.SysMenuEntity;
import cn.szhg.tduck.system.entity.SysUserEntity;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TreeSelectVO 树结构数据封装类
 *
 * @author smalljop
 */
@Schema(description = "树结构数据封装类")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class TreeSelectVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 节点ID
     */
    @Schema(description = "节点ID")
    private String id;

    /**
     * 节点名称,即在树形结构显示的节点的名称
     */
    @Schema(description = "节点名称,即在树形结构显示的节点的名称")
    private String label;

    /**
     * 父节点Id
     */
    @Schema(description = "父节点Id")
    private String parentId;

    /**
     * 节点类型(如:'user','dept','menu')
     */
    @Schema(description = "节点类型(如:'user','dept','menu')")
    private String type;

    /**
     * 显示顺序
     */
    @Schema(description = "显示顺序")
    private Integer sort;

    /**
     * 子节点
     */
    @Schema(description = "子节点")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<TreeSelectVO> children;

//    public TreeSelectVO(SysDeptEntity dept) {
//        this.id = dept.getId();
//        this.parentId = dept.getParentId();
//        this.label = dept.getName();
//        this.sort = dept.getSort();
//        this.type = "dept";
//        this.children = dept.getChildren().stream().map(TreeSelectVO::new).collect(Collectors.toList());
//    }

//    public TreeSelectVO(SysMenuEntity menu) {
//        this.id = menu.getId();
//        this.parentId = menu.getParentId();
//        this.label = menu.getMenuName();
//        this.sort = menu.getSort();
//        this.type = "menu";
//        this.children = menu.getChildren().stream().map(TreeSelectVO::new).collect(Collectors.toList());
//    }
//
//    public TreeSelectVO(SysUserEntity user) {
//        this.id = user.getId();
//        this.parentId = user.getDeptId();
//        this.label = user.getStandardName();
//        this.sort = user.getSort();
//        this.type = "user";
//        this.children = null;
//    }

}
