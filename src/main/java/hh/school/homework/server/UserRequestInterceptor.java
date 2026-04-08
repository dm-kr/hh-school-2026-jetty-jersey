package hh.school.homework.server;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;

import java.lang.reflect.Type;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
public class UserRequestInterceptor extends RequestBodyAdviceAdapter {

  private final HttpServletRequest request;

  @Override
  public boolean supports(MethodParameter methodParameter,
                          Type targetType,
                          Class<? extends HttpMessageConverter<?>> converterType) {
    return targetType.equals(User.class);
  }

  @Override
  public Object afterBodyRead(Object body,
                              HttpInputMessage inputMessage,
                              MethodParameter parameter,
                              Type targetType,
                              Class<? extends HttpMessageConverter<?>> converterType) {
    Instant time = Instant.now().truncatedTo(ChronoUnit.SECONDS);
    log.info("[{}] {} request with body: {}", time, request.getMethod(), body);
    return super.afterBodyRead(body, inputMessage, parameter, targetType, converterType);
  }
}