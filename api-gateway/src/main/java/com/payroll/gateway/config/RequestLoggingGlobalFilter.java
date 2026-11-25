
package com.payroll.gateway.config;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class RequestLoggingGlobalFilter
        implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        long startTime = System.currentTimeMillis();

        String path = exchange.getRequest()
                               .getURI()
                               .getPath();

        String method = exchange.getRequest()
                                .getMethod()
                                .name();

        System.out.println("Incoming Request: " + method + " " + path);

        return chain.filter(exchange)
                .then(Mono.fromRunnable(() -> {

                    long endTime = System.currentTimeMillis();

                    long executionTime = endTime - startTime;

                    System.out.println(
                        "Completed Request: " + path
                        + " | Time Taken: " + executionTime + " ms"
                    );
                }));
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
