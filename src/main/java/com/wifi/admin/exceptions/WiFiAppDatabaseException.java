package com.wifi.admin.exceptions;

import java.io.Serial;
import java.sql.SQLException;

public class WiFiAppDatabaseException extends SQLException {
    @Serial
    private static final long serialVersionUID = 1L;

    public WiFiAppDatabaseException(final String message) {
        super(message);
    }

    public WiFiAppDatabaseException(final String message, final Throwable throwable) {
        super(message, throwable);
    }
}
