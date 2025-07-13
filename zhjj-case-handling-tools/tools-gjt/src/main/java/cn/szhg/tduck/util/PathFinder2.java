//package cn.szhg.tduck.util;
//
//import org.graphstream.graph.Graph;
//import org.graphstream.graph.Node;
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//import static cn.szhg.tduck.util.PathFinder.findNeighbors;
//
//public class PathFinder2 {
//
//
//
//
//
//    public static List<List<String>> findNShortestPaths(Graph graph, List<String> waypoints, int n) {
//        if (waypoints == null || waypoints.size() < 2 || n <= 0) {
//            return Collections.emptyList();
//        }
//
//        List<List<List<String>>> allSegments = new ArrayList<>();
//
//        // 对每一段求出所有最短路径
//        for (int i = 0; i < waypoints.size() - 1; i++) {
//            String start = waypoints.get(i);
//            String end = waypoints.get(i + 1);
//            List<List<String>> paths = bfsFindAllShortestPaths(graph, start, end);
//            if (paths.isEmpty()) {
//                System.out.println("无法找到从 " + start + " 到 " + end + " 的路径");
//                return Collections.emptyList();
//            }
//            allSegments.add(paths);
//        }
//        System.out.println(allSegments);
//        // 合并所有路径段
//        List<List<String>> combinedPaths = combinePathSegments(allSegments);
//
//        // 去重 & 按长度排序（最短优先）
//        //Set<String> seen = new HashSet<>();
//
//        return combinedPaths.stream()
//                .distinct() // 去重路径
//                .sorted(Comparator.comparingInt(List::size)) // 按长度排序
//                .limit(n) // 只取前 n 条
//                .collect(Collectors.toList());
//    }
//
//    /**
//     * 给定一系列路径段（如 A->B 的路径集合，B->C 的路径集合），组合出所有可能的完整路径
//     */
//    public static List<List<String>> combinePathSegments(List<List<List<String>>> segments) {
//        List<List<String>> result = new ArrayList<>();
//        combineRecursive(segments, 0, new ArrayList<>(), result);
//        return result;
//    }
//
//    private static void combineRecursive(List<List<List<String>>> segments, int index,
//                                         List<String> current, List<List<String>> result) {
//        if (index == segments.size()) {
//            result.add(new ArrayList<>(current));
//            return;
//        }
//
//        for (List<String> segment : segments.get(index)) {
//            if (!current.isEmpty()) {
//                // 去掉中间重复的节点
//                segment = new ArrayList<>(segment.subList(1, segment.size()));
//            }
//            current.addAll(segment);
//            combineRecursive(segments, index + 1, current, result);
//            for (int i = 0; i < segment.size(); i++) current.remove(current.size() - 1);
//        }
//    }
//
//    /**
//     * 使用 BFS 找出从 start 到 end 的所有最短路径
//     */
//    public static List<List<String>> bfsFindAllShortestPaths(Graph graph, String startId, String endId) {
//        List<List<String>> result = new ArrayList<>();
//
//        if (graph == null || startId == null || endId == null) return result;
//
//        Node startNode = graph.getNode(startId);
//        Node endNode = graph.getNode(endId);
//        if (startNode == null || endNode == null) return result;
//
//        if (startId.equals(endId)) {
//            result.add(List.of(startId));
//            return result;
//        }
//
//        Queue<String> queue = new LinkedList<>();
//        Map<String, List<String>> parentMap = new HashMap<>();
//        Map<String, Integer> distanceMap = new HashMap<>();
//
//        queue.offer(startId);
//        distanceMap.put(startId, 0);
//        parentMap.put(startId, new ArrayList<>());
//
//        while (!queue.isEmpty()) {
//            String current = queue.poll();
//            int currentDist = distanceMap.get(current);
//            for (String neighbor : findNeighbors(graph, current)) {
//                if (!distanceMap.containsKey(neighbor)) {
//                    distanceMap.put(neighbor, currentDist + 1);
//                    parentMap.put(neighbor, new ArrayList<>(Collections.singletonList(current)));
//                    queue.offer(neighbor);
//                } else if (distanceMap.get(neighbor) == currentDist + 1) {
//                    parentMap.get(neighbor).add(current);
//                }
//            }
//        }
//
//        // 从 end 回溯构建所有路径
//        List<String> path = new ArrayList<>();
//        dfsBuildAllPaths(endId, parentMap, path, result);
//
//        return result;
//    }
//
//    // DFS 构建所有路径
//    private static void dfsBuildAllPaths(String node, Map<String, List<String>> parentMap,
//                                         List<String> path, List<List<String>> result) {
//        path.addFirst(node);
//        if (parentMap.get(node).isEmpty()) {
//            result.add(new ArrayList<>(path));
//        } else {
//            for (String parent : parentMap.get(node)) {
//                dfsBuildAllPaths(parent, parentMap, path, result);
//            }
//        }
//        path.removeFirst();
//    }
//
//
//    public static void main(String[] args) {
//        List<String> waypoints = Arrays.asList("大运","布吉");
//        int n = 5;
//        Graph metroLine = GraphUtil.getMetroLine();
//        List<List<String>> paths = findNShortestPaths(metroLine, waypoints,3);
//        for (List<String> path : paths) {
//            System.out.println(String.join(" → ", path));
//        }
//
//        System.out.println("找到的前 3 条最短路径：");
//        for (List<String> path : paths) {
//            System.out.println(path);
//        }
//    }
//}
