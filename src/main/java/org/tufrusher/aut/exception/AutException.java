package org.tufrusher.aut.exception;

import lombok.Getter;

/**
 * 本框架专属提示异常
 *
 * @author 璃樘鼎臻
 * @since 2026/1/18 16:22
 **/
@Getter
public class AutException extends RuntimeException {
    public AutException(String message) {
        super(message);
    }
}
