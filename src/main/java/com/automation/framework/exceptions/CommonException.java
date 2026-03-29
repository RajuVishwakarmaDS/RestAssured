package com.automation.framework.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Custom runtime exception for the automation framework.
 * <p>
 * Logs the exception message when instantiated.
 */
public class CommonException extends RuntimeException {

    private static final Logger log = LoggerFactory.getLogger(CommonException.class);

    /**
     * Constructs a CommonException with the given message.
     *
     * @param message the exception message
     */
    public CommonException(String message) {
        super(message);
        log.error("Exception occurred: {}", message);
    }

    /**
     * Constructs a CommonException with a message and cause.
     *
     * @param message the exception message
     * @param cause   the underlying exception
     */
    public CommonException(String message, Throwable cause) {
        super(message, cause);
        log.error("Exception occurred: {}", message, cause);
    }
}