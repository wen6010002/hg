package cn.szhg.profile.domain.enums.executiveTrace;

import cn.szhg.api.smartbrain.vo.AllCluesOverviewVo;
import cn.szhg.profile.vo.executiveTrace.CheckFocusDataVO;
import cn.szhg.profile.vo.executiveTrace.ImageDataVO;
import cn.szhg.profile.vo.executiveTrace.MailDataVO;
import cn.szhg.profile.vo.executiveTrace.TravelDataVO;

import java.util.Arrays;

public enum ModelCodeHandlerEnums {

    MAN_FOCUS("ManFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            CheckFocusDataVO checkFocusDataVO = new CheckFocusDataVO();
            checkFocusDataVO.setVirtualLocalVos(vo.getVirtualLocalVos());
            checkFocusDataVO.setCheckStatisticsVos(vo.getCheckStatisticsVos());
            checkFocusDataVO.setCheckSplashedVo(vo.getCheckSplashedVo());
            checkFocusDataVO.setCheckCustomInformationVo(vo.getCheckCustomInformationVo());
            checkFocusDataVO.setCheckReassignmentVo(vo.getCheckReassignmentVo());
            checkFocusDataVO.setCheckInsApprovalVos(vo.getCheckInsApprovalVos());
            return checkFocusDataVO;
        }
    },
    MODIFY_DISTRIBUTION_FOCUS("ModifyDistributionFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            CheckFocusDataVO checkFocusDataVO = new CheckFocusDataVO();
            checkFocusDataVO.setVirtualLocalVos(vo.getVirtualLocalVos());
            checkFocusDataVO.setCheckStatisticsVos(vo.getCheckStatisticsVos());
            checkFocusDataVO.setCheckSplashedVo(vo.getCheckSplashedVo());
            checkFocusDataVO.setCheckCustomInformationVo(vo.getCheckCustomInformationVo());
            checkFocusDataVO.setCheckReassignmentVo(vo.getCheckReassignmentVo());
            checkFocusDataVO.setCheckInsApprovalVos(vo.getCheckInsApprovalVos());
            return checkFocusDataVO;
        }
    },
    DRIVEWAY_FOCUS("DrivewayFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            TravelDataVO travelDataVO = new TravelDataVO();
            travelDataVO.setTravelSplashedVo(vo.getTravelSplashedVo());
            travelDataVO.setTravelPassOutVos(vo.getTravelPassOutVos());
            return travelDataVO;
        }
    },
    GOODS_HANDLE("GoodsHandle") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            return vo.getGoodsHandleDetailEntities();
        }
    },
    DISCLOSURE_WORK("DisclosureWork") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            return vo.getDisclosureWorkDetailVo();
        }
    },
    IMAGE_FOCUS("ImageFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            ImageDataVO imageDataVO = new ImageDataVO();
            imageDataVO.setCheckStatisticsVos(vo.getCheckStatisticsVos());
            imageDataVO.setCheckSplashedVo(vo.getCheckSplashedVo());
            imageDataVO.setCheckCustomInformationVo(vo.getCheckCustomInformationVo());
            return imageDataVO;
        }
    },
    MACHINE_RELEASE_CONTINUOUSLY("MachineReleaseContinuously") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            ImageDataVO imageDataVO = new ImageDataVO();
            imageDataVO.setCheckStatisticsVos(vo.getCheckStatisticsVos());
            imageDataVO.setCheckSplashedVo(vo.getCheckSplashedVo());
            imageDataVO.setCheckCustomInformationVo(vo.getCheckCustomInformationVo());
            return imageDataVO;
        }
    },
    MAIL_CROSS_BORDER_FOCUS("MailCrossBorderFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            MailDataVO mailDataVO = new MailDataVO();
            mailDataVO.setMailCheckSplashedVo(vo.getMailCheckSplashedVo());
            mailDataVO.setMailFocusStatisticsVos(vo.getMailFocusStatisticsVos());
            return mailDataVO;
        }
    },
    MACHINE_UPDATE("MachineUpdate") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            return vo.getMachineRevertDetailVos();
        }
    },
    CROSS_PRESCRIPTION("CrossPrescription") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            return vo.getCrossPrescriptionDetailPage();
        }
    },
    CROSS_BORDER_FOCUS("CrossBorderFocus") {
        @Override
        public Object handle(AllCluesOverviewVo vo) {
            return vo.getCrossCheckSplashedVo();
        }
    };

    private final String code;

    ModelCodeHandlerEnums(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public abstract Object handle(AllCluesOverviewVo vo);

    // 根据 modelCode 获取处理器
    public static ModelCodeHandlerEnums getHandler(String modelCode) {
        return Arrays.stream(values())
                .filter(handler -> handler.code.equals(modelCode))
                .findFirst()
                .orElse(null);
    }
}
