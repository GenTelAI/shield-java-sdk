package com.gentel.shield.http;

public class HttpTransportException extends HttpRequestException {
    public HttpTransportException(String msg, Throwable cause){ super(msg, cause); }
}
