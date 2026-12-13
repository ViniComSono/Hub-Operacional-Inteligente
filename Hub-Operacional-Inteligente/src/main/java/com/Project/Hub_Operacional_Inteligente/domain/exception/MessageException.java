package com.Project.Hub_Operacional_Inteligente.domain.exception;
import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import java.time.Instant;
import java.util.List;

@Builder
@Getter
public class MessageException {
    HttpStatus status;
    String message;
    String path;
    Instant instant;
    List<FieldException> fields;
}
