package cn.szhg.tduck.util;

import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.graphstream.graph.implementations.SingleGraph;
import java.util.*;
import java.util.stream.Collectors;

public class PathFinder {
    public static void addMetroLine() {
        // 创建图
        Graph graph = new SingleGraph("Shenzhen Metro Example");
        graph.setStrict(false);
        graph.setAutoCreate(true);
    }

    public static void main(String[] args) {
        // 创建图
        Graph graph = new SingleGraph("Shenzhen Metro Example");
        graph.setStrict(false);
        graph.setAutoCreate(true);

        // 添加所有线路
        addMetroLine(graph, Arrays.asList(
                "罗湖", "国贸", "老街", "大剧院", "科学馆", "华强路", "岗厦", "会展中心", "购物公园",
                "香蜜湖", "车公庙", "竹子林", "侨城东", "华侨城", "世界之窗", "白石洲", "高新园", "深大",
                "桃园", "大新", "鲤鱼门", "前海湾", "新安", "宝安中心", "宝体", "坪洲", "西乡", "固戍", "后瑞", "机场东"
        ));

        addMetroLine(graph, Arrays.asList(
                "盐田路", "深外高中", "盐田港西", "海山", "沙头角", "梧桐山南", "莲塘", "仙湖路", "莲塘口岸",
                "新秀", "黄贝岭", "湖贝", "大剧院", "燕南", "华强北", "岗厦北", "市民中心", "福田", "莲花西",
                "景田", "香梅北", "香蜜", "侨香", "安托山", "深康", "侨城北", "世界之窗", "红树湾", "科苑",
                "后海", "登良", "海月", "湾厦", "东角头", "水湾", "海上世界", "蛇口港", "赤湾"
        ));

        addMetroLine(graph, Arrays.asList(
                "双龙", "南联", "龙城广场", "吉祥", "爱联", "大运", "荷坳", "永湖", "横岗", "塘坑", "六约",
                "丹竹头", "大芬", "木棉湾", "布吉", "草埔", "水贝", "田贝", "翠竹", "晒布", "老街", "红岭",
                "通新岭", "华新", "莲花村", "少年宫", "福田", "购物公园", "石厦", "益田", "福保"
        ));

        addMetroLine(graph, Arrays.asList(
                "牛湖", "观澜湖", "松元厦", "观澜", "长湖", "茜坑", "竹村", "清湖北", "清湖", "龙华",
                "龙胜", "上塘", "红山", "深圳北站", "白石龙", "民乐", "上梅林", "莲花北", "少年宫", "市民中心",
                "会展中心", "福民", "福田口岸"
        ));

        addMetroLine(graph, Arrays.asList(
                "赤湾", "荔湾", "铁路公园", "妈湾", "前湾公园", "前湾", "桂湾", "前海湾", "临海", "宝华",
                "宝安中心", "翻身", "灵芝", "洪浪北", "兴东", "留仙洞", "西丽", "大学城", "塘朗", "长岭陂",
                "深圳北站", "民治", "五和", "坂田", "杨美", "上水径", "下水径", "长龙", "布吉", "百鸽笼",
                "布心", "太安", "怡景", "黄贝岭"
        ));

        addMetroLine(graph, Arrays.asList(
                "松岗", "溪头", "松岗公园", "薯田埔", "合水口", "公明广场", "红花山", "楼村", "科学公园",
                "光明", "光明大街", "凤凰城", "长圳", "上屋", "官田", "阳台山东", "元芬", "上芬", "红山",
                "深圳北站", "梅林关", "翰岭", "银湖", "八卦岭", "体育中心", "通新岭", "科学馆"
        ));

        addMetroLine(graph, Arrays.asList(
                "太安", "田贝", "洪湖", "笋岗", "红岭北", "八卦岭", "黄木岗", "华新", "华强北", "华强南",
                "赤尾", "福邻", "皇岗口岸", "福民", "皇岗村", "石厦", "沙尾", "上沙", "车公庙", "农林",
                "安托山", "深云", "桃源村", "龙井", "珠光", "茶光", "西丽", "西丽湖"
        ));

        addMetroLine(graph, Arrays.asList(
                "前湾", "梦海", "怡海", "荔林", "南油西", "南油", "南山书城", "深大南", "粤海门", "高新南",
                "红树湾南", "深湾", "深圳湾公园", "下沙", "车公庙", "香梅", "景田", "梅景", "下梅林", "梅村",
                "上梅林", "孖岭", "银湖", "泥岗", "红岭北", "园岭", "红岭", "红岭南", "鹿丹村", "人民南",
                "向西村", "文锦"
        ));

        addMetroLine(graph, Arrays.asList(
                "双拥街", "平湖", "禾花", "华南城", "木古", "上李朗", "凉帽山", "甘坑", "雪象", "岗头",
                "华为", "贝尔路", "坂田北", "五和", "光雅园", "南坑", "雅宝", "孖岭", "冬瓜岭", "莲花村",
                "岗厦北", "岗厦", "福民", "福田口岸"
        ));



// 11号线（机场线）
        addMetroLine(graph, Arrays.asList(
                "碧头", "松岗", "后亭", "沙井", "马安山", "塘尾", "桥头", "福永", "机场北", "机场",
                "碧海湾", "宝安", "前海湾", "南山", "后海", "红树湾南", "车公庙", "福田", "岗厦北"
        ));

// 12号线（南宝线）
        addMetroLine(graph, Arrays.asList(
                "左炮台东", "太子湾", "海上世界", "花果山", "四海", "南油", "南光", "南山", "桃园",
                "南头古城", "中山公园", "同乐南", "新安公园", "灵芝", "上川", "流塘", "宝安客运站",
                "宝田一路", "平峦山", "西乡桃源", "钟屋南", "黄田", "兴围", "机场东", "福围", "怀德",
                "福永", "桥头西", "福海西", "国展", "国展北", "海上田园南", "海上田园东"
        ));

// 13号线（石岩线 / 在建）
        addMetroLine(graph, Arrays.asList(
                "深圳湾口岸", "人才公园", "后海", "科苑", "粤海门", "深大", "高新中", "高新北",
                "西丽高铁站", "石鼓", "留仙洞", "百旺港大", "应人石", "罗租", "石岩", "上屋"
        ));

// 14号线（坪山线）
        addMetroLine(graph, Arrays.asList(
                "岗厦北", "黄木岗", "罗湖北", "布吉", "石芽岭", "六约北", "四联", "坳背", "大运",
                "嶂背", "南约", "宝龙", "锦龙", "坪山围", "坪山广场", "坪山中心", "坑梓", "沙田"
        ));
        addMetroLine(graph, Arrays.asList(
                "田心", "技术大学", "石井", "燕子湖", "沙壆", "东纵纪念馆", "坪环", "坪山围",
                "六和", "新和", "坪山", "宝龙同乐", "龙东", "新塘围", "双龙", "龙园", "盛平",
                "尚景", "回龙埔", "愉园", "黄阁坑", "龙城公园", "大运中心", "大运"
        ));



        // 假设你想找到一条路径：从“罗湖”到“世界之窗”，经过“科学馆”
//        List<String> waypoints = Arrays.asList("前湾","世界之窗","双龙");
//        List<String> fullPath = findPathThroughNodes(graph, waypoints);
//        if (!fullPath.isEmpty()) {
//            System.out.println("完整路径:");
//            System.out.println(String.join(" → ", fullPath));
//        } else {
//            System.out.println("无法找到指定路径");
//        }

        List<String> waypoints = Arrays.asList("大运","龙园","布吉");
        int n = 5;

        List<String> paths = findPathThroughNodes(graph, waypoints);
        System.out.println(paths);



        // 清理资源
        graph.clear();
    }



    //----------------------------------------111111111------------------------//




    /**
     * 添加地铁线路到图中
     */
    private static void addMetroLine(Graph graph, List<String> stations) {
        for (int i = 0; i < stations.size() - 1; i++) {
            String stationA = stations.get(i);
            String stationB = stations.get(i + 1);
            graph.addEdge(stationA + stationB, stationA, stationB);
        }
    }











    // 辅助方法，用于移除已找到路径上的边，防止下次搜索再次使用这些边
    private static void excludePathEdges(Graph graph, List<String> path) {
        for (int i = 0; i < path.size() - 1; i++) {
            String edgeId1 = path.get(i) + path.get(i + 1);
            String edgeId2 = path.get(i + 1) + path.get(i);

            graph.removeEdge(edgeId1);
            graph.removeEdge(edgeId2);
        }
    }



    /**
     * 找出一条路径，依次经过给定的节点列表
     */
    public static List<String> findPathThroughNodes(Graph graph, List<String> waypoints) {
        if (waypoints == null || waypoints.size() < 2) {
            return waypoints != null && !waypoints.isEmpty() ? new ArrayList<>(waypoints) : Collections.emptyList();
        }

        List<String> fullPath = new ArrayList<>();

        for (int i = 0; i < waypoints.size() - 1; i++) {
            String start = waypoints.get(i);
            String end = waypoints.get(i + 1);

            List<String> segment = bfsFindPath(graph, start, end);
            if (segment == null) {
                System.out.println("无法找到从 " + start + " 到 " + end + " 的路径");
                return Collections.emptyList();
            }

            // 第一段全加，其余段去掉起点避免重复
            if (i == 0) {
                fullPath.addAll(segment);
            } else {
                fullPath.addAll(segment.subList(1, segment.size()));
            }
        }

        return fullPath;
    }
    /**
     * 使用 BFS 查找最短路径 - 最简化实现
     */
    public static List<String> bfsFindPath(Graph graph, String startId, String endId) {
        if (graph == null || startId == null || endId == null) {
            return null;
        }

        Node startNode = graph.getNode(startId);
        Node endNode = graph.getNode(endId);
        if (startNode == null || endNode == null) {
            return null;
        }

        if (startId.equals(endId)) {
            return List.of(startId);
        }

        Queue<String> queue = new LinkedList<>();
        Map<String, String> parentMap = new HashMap<>();
        Set<String> visited = new HashSet<>();

        queue.offer(startId);
        visited.add(startId);
        parentMap.put(startId, null);

        while (!queue.isEmpty()) {
            String currentId = queue.poll();

            if (currentId.equals(endId)) {
                return buildPath(parentMap, startId, endId);
            }

            // 获取邻居节点 - 使用最基础的方法
            List<String> neighbors = findNeighbors(graph, currentId);
            for (String neighborId : neighbors) {
                if (!visited.contains(neighborId)) {
                    visited.add(neighborId);
                    parentMap.put(neighborId, currentId);
                    queue.offer(neighborId);
                }
            }
        }

        return null;
    }

    /**
     * 通过检查所有边来找到邻居节点 - 最兼容的方法
     */
    public static List<String> findNeighbors(Graph graph, String nodeId) {
        List<String> neighbors = new ArrayList<>();

        // 遍历所有节点，检查是否有边相连
        for (int i = 0; i < graph.getNodeCount(); i++) {
            Node node = graph.getNode(i);
            if (node != null && !node.getId().equals(nodeId)) {
                String otherId = node.getId();

                // 检查是否存在边（双向检查）
                if (hasEdgeBetween(graph, nodeId, otherId)) {
                    neighbors.add(otherId);
                }
            }
        }

        return neighbors;
    }

    /**
     * 检查两个节点之间是否有边
     */
    public static boolean hasEdgeBetween(Graph graph, String nodeId1, String nodeId2) {
        // 尝试不同的边ID命名方式
        String edgeId1 = nodeId1 + nodeId2;
        String edgeId2 = nodeId2 + nodeId1;

        return graph.getEdge(edgeId1) != null || graph.getEdge(edgeId2) != null;
    }

    /**
     * 根据 parentMap 重建路径
     */
    private static List<String> buildPath(Map<String, String> parentMap, String start, String end) {
        List<String> path = new ArrayList<>();
        String current = end;

        while (current != null) {
            path.add(current);
            current = parentMap.get(current);
        }

        Collections.reverse(path);
        return path;
    }


}
