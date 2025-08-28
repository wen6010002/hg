package cn.szhg.tduck.treasure.service;

import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public interface ExcelReadHandler {

    /**
     * @deprecated: 校验excel的表头是否符合要求
     * @param path excel路径
     *
     *
     * */
    Integer headerSniffing(String path,String sheetName) throws IOException;




    /**
     * @deprecated: 提起Excel中的数据
     * @param path excel路径
     *
     *
     * */
    Boolean readData(String path);



    /**
     * @deprecated: 读取excel表头
     * @param path excel路径
     *
     *
     * */
    Boolean readHeader(String path,String sheetName) throws IOException;

}
