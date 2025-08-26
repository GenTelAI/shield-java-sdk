package com.gentel.shield.http;

public class HttpRequestException extends RuntimeException {
    public HttpRequestException(String msg, Throwable cause){ super(msg, cause); }
    public HttpRequestException(String msg){ super(msg); }
}