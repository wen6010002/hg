package cn.szhg.minio.infrastructure.mysql.mapper;

import cn.szhg.minio.entity.CommonFile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 通用文件表 Mapper 接口
 * 继承 BaseMapper，自动拥有 CRUD 能力
 * </p>
 *
 * @author jin
 * @since 2025-11-27
 */
@Mapper
public interface CommonFileMapper extends BaseMapper<CommonFile> {

}