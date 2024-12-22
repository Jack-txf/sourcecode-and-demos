package com.feng.guarde.exception;

import com.feng.guarde.common.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
@Slf4j
public class GlobalException {

    @ExceptionHandler(value = Exception.class)
    public R handleException(HttpServletRequest request, Exception e) {
        log.error("【错误】");
        String requestURI = request.getRequestURI(); // 请求的uri
        String method = request.getMethod();
        log.info("【请求】: {}, 【方式】: {}", requestURI, method);
        e.printStackTrace();
        return R.fail(4444).setData("msg", e.getMessage());
    }
}
