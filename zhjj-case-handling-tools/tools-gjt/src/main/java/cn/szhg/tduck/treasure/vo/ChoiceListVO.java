package cn.szhg.tduck.treasure.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChoiceListVO {
    List<ChoiceVO> nameOptions;
    List<ChoiceVO> currentCountOptions;
    List<ChoiceVO> currentCardOptions;
}
