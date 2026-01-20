package com.test.test.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
@Slf4j
public class ExceptionAdvice {
    @ExceptionHandler(NoHandlerFoundException.class)
    public void handle404(){
        log.error("404 에러");
    }
}
