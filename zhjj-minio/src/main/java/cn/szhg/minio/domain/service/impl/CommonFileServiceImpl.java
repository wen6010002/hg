package cn.szhg.minio.domain.service.impl;

import cn.szhg.minio.domain.service.CommonFileService;
import cn.szhg.minio.entity.CommonFile;
import cn.szhg.minio.infrastructure.mysql.mapper.CommonFileMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 通用文件表 服务实现类
 * </p>
 *
 * @author jin
 * @since 2025-11-27
 */
@Service
@RequiredArgsConstructor
public class CommonFileServiceImpl extends ServiceImpl<CommonFileMapper, CommonFile>
        implements CommonFileService {
}