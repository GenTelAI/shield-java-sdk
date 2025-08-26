package com.gentel.shield.http;

public class HttpTimeoutException extends HttpTransportException {
    public HttpTimeoutException(String msg, Throwable cause){ super(msg, cause); }
}
