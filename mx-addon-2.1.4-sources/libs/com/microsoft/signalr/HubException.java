package com.microsoft.signalr;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/HubException.class */
public class HubException extends RuntimeException {
    private static final long serialVersionUID = -572019264269821519L;

    public HubException() {
    }

    public HubException(String errorMessage) {
        super(errorMessage);
    }

    public HubException(String errorMessage, Exception innerException) {
        super(errorMessage, innerException);
    }
}
