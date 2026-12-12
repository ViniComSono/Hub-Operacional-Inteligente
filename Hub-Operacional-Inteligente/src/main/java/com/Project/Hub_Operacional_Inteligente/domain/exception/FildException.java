package com.Project.Hub_Operacional_Inteligente.domain.exception;
import lombok.Getter;

@Getter
public class FildException {
    String field;
    Object rejectedValue;
    String message;
}
