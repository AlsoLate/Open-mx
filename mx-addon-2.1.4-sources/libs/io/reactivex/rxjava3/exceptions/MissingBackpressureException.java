package io.reactivex.rxjava3.exceptions;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/exceptions/MissingBackpressureException.class */
public final class MissingBackpressureException extends RuntimeException {
    private static final long serialVersionUID = 8517344746016032542L;
    public static final String DEFAULT_MESSAGE = "Could not emit value due to lack of requests";

    public MissingBackpressureException() {
    }

    public MissingBackpressureException(String message) {
        super(message);
    }

    public static MissingBackpressureException createDefault() {
        return new MissingBackpressureException(DEFAULT_MESSAGE);
    }
}
