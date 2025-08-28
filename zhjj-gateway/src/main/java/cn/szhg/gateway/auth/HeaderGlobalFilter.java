package cn.szhg.gateway.auth;

import cn.szhg.base.constant.GatewayConstants;
import cn.szhg.base.utils.IPUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * 请求头参数修并设置其真实客户端IP
 *
 * @author 30597
 * @since 2025-04-24 15:57
 */
@Slf4j
@Component
public class HeaderGlobalFilter implements GlobalFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {//exchange存储变量，chain放行
        ServerHttpRequest request = exchange.getRequest();

        String requestURI =request.getURI().toString();
        // 打印服务请求路径、原始ip地址、请求参数
        log.warn("请求：{} from {} to {}", request.getMethod(),requestURI, request.getRemoteAddress());
        // gateway当前的服务器ip
        log.warn("请求URI：{} ", requestURI);
        ServerHttpRequest mutableReq = request.mutate()
                .header(GatewayConstants.X_CLIENT_IP, String.valueOf(request.getRemoteAddress()))
                .header(GatewayConstants.X_REQUEST_URI, requestURI)
                .build();
        ServerWebExchange mutableExchange = exchange.mutate().request(mutableReq).build();
        return chain.filter(mutableExchange);
    }

    @Override
    public int getOrder() {
        return -101;
    }
}
