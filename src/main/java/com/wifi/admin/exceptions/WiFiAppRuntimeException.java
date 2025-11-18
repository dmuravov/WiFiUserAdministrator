package com.wifi.admin.exceptions;

import java.io.Serial;

public class WiFiAppRuntimeException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    public WiFiAppRuntimeException(final String message) {
        super(message);
    }

    public WiFiAppRuntimeException(final String message, final Throwable throwable) {
        super(message, throwable);
    }
}
