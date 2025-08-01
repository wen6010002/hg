package cn.szhg.tduck.personnel.service.Impl;

import cn.szhg.tduck.personnel.entity.PersonnelInformation;
import cn.szhg.tduck.personnel.mapper.PersonnelInformationMapper;
import cn.szhg.tduck.personnel.service.PersonnelInformationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PersonnelInformationServiceImpl extends ServiceImpl<PersonnelInformationMapper, PersonnelInformation> implements PersonnelInformationService {
}
