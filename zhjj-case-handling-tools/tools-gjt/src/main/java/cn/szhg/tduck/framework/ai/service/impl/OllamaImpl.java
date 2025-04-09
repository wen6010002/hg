package cn.szhg.tduck.framework.ai.service.impl;

import cn.szhg.tduck.framework.ai.service.GptService;
import jakarta.annotation.Resource;
//import org.springframework.ai.chat.model.ChatResponse;
//import org.springframework.ai.chat.prompt.Prompt;
//import org.springframework.ai.ollama.OllamaChatModel;
//import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.stereotype.Service;

@Service
public class OllamaImpl implements GptService {
//    @Resource
//    private OllamaChatModel ollamaChatModel;

    @Override
    public String getResponse(String prompt) {
        // 1. 配置 Ollama 参数
//        OllamaOptions options = OllamaOptions.builder()
//                .model("deepseek-r1:14b")
//                .temperature(0.25)
//                .build();
//
//        // 2. 直接传入 Prompt + OllamaOptions（无需转换）
//        ChatResponse response = ollamaChatModel.call(new Prompt(prompt));
//
//        // 3. 获取 AI 回复（新版本用 getContent()）
//        return response.getResult().getOutput().getContent();
        return "";
    }
}