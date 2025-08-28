package cn.szhg.tduck.filter;

import org.ahocorasick.trie.Emit;
import org.ahocorasick.trie.Trie;

import java.util.*;


public class KeywordMatcher {

    private final Trie trie;

    public KeywordMatcher() {
        this(new ArrayList<>());
    }


    public KeywordMatcher(Collection<String> keywords) {
        Trie.TrieBuilder builder = Trie.builder();
        for (String keyword : keywords) {
            builder.addKeyword(keyword);
        }
        this.trie = builder.build();
    }

    // 判断是否包含任意关键词
    public boolean containsAnyKeyword(String text) {
        return trie.containsMatch(text);
    }

    // 获取所有匹配到的关键词
    public Collection<Emit> getAllMatches(String text) {
        return trie.parseText(text);
    }

    // 批量检查多个字符串
    public Map<String, Boolean> batchCheck(List<String> texts) {
        Map<String, Boolean> result = new HashMap<>();
        for (String text : texts) {
            result.put(text, containsAnyKeyword(text));
        }
        return result;
    }

//    public static void main(String[] args) {
//        List<String> keywords = Arrays.asList("京东", "淘宝", "美团","微信支付","百度","平安支付");
//        List<String> testStrings = Arrays.asList("淘天集团", "京东南", "百度", "美图");
//
//        KeywordMatcher matcher = new KeywordMatcher(keywords);
//        System.out.println(matcher.containsAnyKeyword("平安"));
////        Map<String, Boolean> results = matcher.batchCheck(testStrings);
////        for (Map.Entry<String, Boolean> entry : results.entrySet()) {
////            System.out.println(entry.getKey() + " -> " + entry.getValue());
////        }
////
////        // 查看具体匹配了哪些词
////        String sampleText = "淘天集团111京东南";
////        Collection<Emit> matches = matcher.getAllMatches(sampleText);
////        System.out.println("匹配详情：" + matches);
//    }
}
