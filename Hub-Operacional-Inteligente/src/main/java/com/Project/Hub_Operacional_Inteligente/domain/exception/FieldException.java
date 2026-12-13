package com.Project.Hub_Operacional_Inteligente.domain.exception;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class FieldException {
    String field;
    Object rejectedValue;
    String message;
}
