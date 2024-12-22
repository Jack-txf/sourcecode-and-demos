package com.feng.guarde.limited;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@Slf4j
public class ResGuarder implements HandlerInterceptor {
    private static final String FORWARD_URL = "http://124.222.85.75:2358";
    private final RedisTemplate<String, Object> redisTemplate;
    private final RestTemplate restTemplate;
    public ResGuarder(RedisTemplate<String, Object> redisTemplate, RestTemplate restTemplate) {
        this.redisTemplate = redisTemplate;
        this.restTemplate = restTemplate;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("【请求开始】=======");
        String requestURI = request.getRequestURI(); // 请求的uri
        if ( requestURI.equals("/error")) return false;

        String method = request.getMethod();
        log.info("【请求】: {}, 【方式】: {}", requestURI, method);
        if ( method.equals("POST")) {
            return tacklePostRequest(request, response);
        } else if ( method.equals("GET")) {
            return tackleGetRequest(request, response);
        } else {
            response.setStatus(403);
            response.setContentType("application/json");
            PrintWriter writer = response.getWriter();
            writer.write("不允许GET、POST以外的请求!");
            return false;
        }
    }

    private boolean tackleGetRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String url = FORWARD_URL + request.getRequestURI(); // 转发的地址
        String queryString = request.getQueryString();
        log.info("请求参数： {}", queryString);
        if ( queryString != null) url = url + "?" + queryString;
        log.info("【转发】地址： {}", url);
        String resStr = restTemplate.getForObject(url + "?" + queryString, String.class);
        log.info("【转发】请求结果： {}", resStr);
        response.setStatus(200);
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();
        assert resStr != null;
        writer.write(resStr);
        return false;
    }

    private boolean tacklePostRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String url = FORWARD_URL + request.getRequestURI(); // 转发的地址
        //获取请求body
        byte[] bodyBytes = StreamUtils.copyToByteArray(request.getInputStream());
        String body = new String(bodyBytes, request.getCharacterEncoding());
        log.info("请求体：{}", body);
        // 构建请求头
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type","application/json");
        // 组装请求头和请求体
        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        log.info("【转发】地址： {}", url);
        String resStr = restTemplate.postForObject(url, entity, String.class);
        log.info("【转发】请求结果： {}", resStr);
        response.setStatus(200);
        response.setContentType("application/json");
        PrintWriter writer = response.getWriter();
        assert resStr != null;
        writer.write(resStr);
        return false;
    }
}
