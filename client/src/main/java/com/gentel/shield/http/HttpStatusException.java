package com.gentel.shield.http;

public class HttpStatusException extends HttpRequestException {
    public final int code; public final String responseBody;
    public HttpStatusException(int code, String body){
        super("HTTP " + code + (body!=null?": "+(body.length()>200?body.substring(0,200)+"...":body):""));
        this.code = code; this.responseBody = body;
    }
}