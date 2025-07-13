package cn.szhg.tduck.util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.vo.commonTrader.CommonTraderObject;
import org.graphstream.graph.Graph;
import org.graphstream.graph.implementations.SingleGraph;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GraphUtil {
//    public static Graph getMetroLine() {
//        // 创建图
//        Graph graph = new SingleGraph("Shenzhen Metro Example");
//        graph.setStrict(false);
//        graph.setAutoCreate(true);
//
//        // 添加所有线路
//        addMetroLine(graph, Arrays.asList(
//                "罗湖", "国贸", "老街", "大剧院", "科学馆", "华强路", "岗厦", "会展中心", "购物公园",
//                "香蜜湖", "车公庙", "竹子林", "侨城东", "华侨城", "世界之窗", "白石洲", "高新园", "深大",
//                "桃园", "大新", "鲤鱼门", "前海湾", "新安", "宝安中心", "宝体", "坪洲", "西乡", "固戍", "后瑞", "机场东"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "盐田路", "深外高中", "盐田港西", "海山", "沙头角", "梧桐山南", "莲塘", "仙湖路", "莲塘口岸",
//                "新秀", "黄贝岭", "湖贝", "大剧院", "燕南", "华强北", "岗厦北", "市民中心", "福田", "莲花西",
//                "景田", "香梅北", "香蜜", "侨香", "安托山", "深康", "侨城北", "世界之窗", "红树湾", "科苑",
//                "后海", "登良", "海月", "湾厦", "东角头", "水湾", "海上世界", "蛇口港", "赤湾"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "双龙", "南联", "龙城广场", "吉祥", "爱联", "大运", "荷坳", "永湖", "横岗", "塘坑", "六约",
//                "丹竹头", "大芬", "木棉湾", "布吉", "草埔", "水贝", "田贝", "翠竹", "晒布", "老街", "红岭",
//                "通新岭", "华新", "莲花村", "少年宫", "福田", "购物公园", "石厦", "益田", "福保"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "牛湖", "观澜湖", "松元厦", "观澜", "长湖", "茜坑", "竹村", "清湖北", "清湖", "龙华",
//                "龙胜", "上塘", "红山", "深圳北站", "白石龙", "民乐", "上梅林", "莲花北", "少年宫", "市民中心",
//                "会展中心", "福民", "福田口岸"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "赤湾", "荔湾", "铁路公园", "妈湾", "前湾公园", "前湾", "桂湾", "前海湾", "临海", "宝华",
//                "宝安中心", "翻身", "灵芝", "洪浪北", "兴东", "留仙洞", "西丽", "大学城", "塘朗", "长岭陂",
//                "深圳北站", "民治", "五和", "坂田", "杨美", "上水径", "下水径", "长龙", "布吉", "百鸽笼",
//                "布心", "太安", "怡景", "黄贝岭"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "松岗", "溪头", "松岗公园", "薯田埔", "合水口", "公明广场", "红花山", "楼村", "科学公园",
//                "光明", "光明大街", "凤凰城", "长圳", "上屋", "官田", "阳台山东", "元芬", "上芬", "红山",
//                "深圳北站", "梅林关", "翰岭", "银湖", "八卦岭", "体育中心", "通新岭", "科学馆"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "太安", "田贝", "洪湖", "笋岗", "红岭北", "八卦岭", "黄木岗", "华新", "华强北", "华强南",
//                "赤尾", "福邻", "皇岗口岸", "福民", "皇岗村", "石厦", "沙尾", "上沙", "车公庙", "农林",
//                "安托山", "深云", "桃源村", "龙井", "珠光", "茶光", "西丽", "西丽湖"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "前湾", "梦海", "怡海", "荔林", "南油西", "南油", "南山书城", "深大南", "粤海门", "高新南",
//                "红树湾南", "深湾", "深圳湾公园", "下沙", "车公庙", "香梅", "景田", "梅景", "下梅林", "梅村",
//                "上梅林", "孖岭", "银湖", "泥岗", "红岭北", "园岭", "红岭", "红岭南", "鹿丹村", "人民南",
//                "向西村", "文锦"
//        ));
//
//        addMetroLine(graph, Arrays.asList(
//                "双拥街", "平湖", "禾花", "华南城", "木古", "上李朗", "凉帽山", "甘坑", "雪象", "岗头",
//                "华为", "贝尔路", "坂田北", "五和", "光雅园", "南坑", "雅宝", "孖岭", "冬瓜岭", "莲花村",
//                "岗厦北", "岗厦", "福民", "福田口岸"
//        ));
//
//
//
//// 11号线（机场线）
//        addMetroLine(graph, Arrays.asList(
//                "碧头", "松岗", "后亭", "沙井", "马安山", "塘尾", "桥头", "福永", "机场北", "机场",
//                "碧海湾", "宝安", "前海湾", "南山", "后海", "红树湾南", "车公庙", "福田", "岗厦北"
//        ));
//
//// 12号线（南宝线）
//        addMetroLine(graph, Arrays.asList(
//                "左炮台东", "太子湾", "海上世界", "花果山", "四海", "南油", "南光", "南山", "桃园",
//                "南头古城", "中山公园", "同乐南", "新安公园", "灵芝", "上川", "流塘", "宝安客运站",
//                "宝田一路", "平峦山", "西乡桃源", "钟屋南", "黄田", "兴围", "机场东", "福围", "怀德",
//                "福永", "桥头西", "福海西", "国展", "国展北", "海上田园南", "海上田园东"
//        ));
//
//// 13号线（石岩线 / 在建）
//        addMetroLine(graph, Arrays.asList(
//                "深圳湾口岸", "人才公园", "后海", "科苑", "粤海门", "深大", "高新中", "高新北",
//                "西丽高铁站", "石鼓", "留仙洞", "百旺港大", "应人石", "罗租", "石岩", "上屋"
//        ));
//
//// 14号线（坪山线）
//        addMetroLine(graph, Arrays.asList(
//                "岗厦北", "黄木岗", "罗湖北", "布吉", "石芽岭", "六约北", "四联", "坳背", "大运",
//                "嶂背", "南约", "宝龙", "锦龙", "坪山围", "坪山广场", "坪山中心", "坑梓", "沙田"
//        ));
//        addMetroLine(graph, Arrays.asList(
//                "田心", "技术大学", "石井", "燕子湖", "沙壆", "东纵纪念馆", "坪环", "坪山围",
//                "六和", "新和", "坪山", "宝龙同乐", "龙东", "新塘围", "双龙", "龙园", "盛平",
//                "尚景", "回龙埔", "愉园", "黄阁坑", "龙城公园", "大运中心", "大运"
//        ));
//        return graph;
//    }
//
//

    public Graph generateGraph(List<CommonTraderObject> commonTraderObjects, Graph graph){


        if (CollectionUtil.isEmpty(commonTraderObjects)){
            return graph;
        }
        if (graph == null){
            graph = new SingleGraph("default");
            graph.setStrict(false);
            graph.setAutoCreate(true);
        }
        addLine(commonTraderObjects,graph);

        return graph;

    }
    /**
     * 添加地铁线路到图中
     */
    private static void addLine(List<CommonTraderObject> commonTraderObjects, Graph graph) {
        commonTraderObjects.parallelStream().forEach(commonTraderObject -> {
            if (StrUtil.isNotBlank(commonTraderObject.getTradingCounterpartyName())){
                // 当共同交易对手不为空时需要添加两条边
                graph.addEdge(commonTraderObject.getName() +commonTraderObject.getTradingCounterpartyName(),commonTraderObject.getName(),commonTraderObject.getTradingCounterpartyName());
                graph.addEdge(commonTraderObject.getName2() +commonTraderObject.getTradingCounterpartyName(),commonTraderObject.getName2(),commonTraderObject.getTradingCounterpartyName());
            }else {
                graph.addEdge(commonTraderObject.getName()+commonTraderObject.getName2(), commonTraderObject.getName(), commonTraderObject.getName2());
            }

        });
    }

}
