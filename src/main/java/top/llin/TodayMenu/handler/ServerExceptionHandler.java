package top.llin.TodayMenu.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import top.llin.TodayMenu.enums.ErrorCode;
import top.llin.TodayMenu.exception.ServiceException;
import top.llin.TodayMenu.result.Result;

import java.net.BindException;

@Slf4j
@RestControllerAdvice
public class ServerExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public Result<String> handleException(ServiceException e) {
        return Result.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(BindException.class)
    public Result<String> handleAccessDeniedException(Exception e) {
        return Result.error(ErrorCode.FORBIDDEN);
    }

    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        log.error("服务器异常", e.getMessage());
        return Result.error(ErrorCode.INTERNAL_SERVER_ERROR);
    }
}
