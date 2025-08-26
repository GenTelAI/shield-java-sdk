package com.gentel.shield.http;

public class HttpUnreachableException extends HttpTransportException {
    public HttpUnreachableException(String msg, Throwable cause){ super(msg, cause); }
}
