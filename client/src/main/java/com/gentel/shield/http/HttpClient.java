package com.gentel.shield.http;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;

import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class HttpClient {
    private static final String MEDIA_TYPE_JSON = "application/json; charset=utf-8";

    private final OkHttpClient client;

    public final ObjectMapper mapper;

    private static ObjectMapper objectMapper() {
    ObjectMapper objectMapper = JsonMapper.builder()
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true)
        .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true)
        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
        .configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true)
        .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
        .build();

        objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

        JavaTimeModule javaTimeModule = new JavaTimeModule();

        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        javaTimeModule.addSerializer(LocalDate.class, new LocalDateSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern("HH:mm:ss")));

        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        javaTimeModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern("HH:mm:ss")));

        objectMapper.registerModule(javaTimeModule);

        objectMapper.setDefaultPropertyInclusion(Include.ALWAYS);
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        return objectMapper;
    }

    public HttpClient() {
        this.client = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true).build();
        this.mapper = objectMapper();
    }


    public HttpClient(OkHttpClient client, ObjectMapper mapper) {
        this.client = Objects.requireNonNull(client);
        this.mapper = Objects.requireNonNull(mapper);
    }

    public <Req, Resp> Resp postJson(
            String baseUrl, String path, Req reqBody,
            Class<Resp> respType,
            Map<String, String> headers, Map<String, String> query) {

        JavaType jt = mapper.getTypeFactory().constructType(respType);
        return postJson(baseUrl, path, reqBody, jt, headers, query);
    }

    public <Req, Resp> Resp postJson(
            String baseUrl, String path, Req reqBody,
            TypeReference<Resp> typeRef,
            Map<String, String> headers, Map<String, String> query) {

        JavaType jt = mapper.getTypeFactory().constructType(typeRef);
        return postJson(baseUrl, path, reqBody, jt, headers, query);
    }

    public <Req, Resp> Resp postJson(
            String baseUrl, String path, Req reqBody,
            JavaType respType,
            Map<String, String> headers, Map<String, String> query) {

        HttpUrl url = buildUrl(baseUrl, path, query);

        String json;
        try {
            json = mapper.writeValueAsString(reqBody);
        } catch (JsonProcessingException e) {
            throw new JsonCodecException("Failed to serialize request body to JSON", e);
        }

        RequestBody body = RequestBody.create(json, MediaType.parse(MEDIA_TYPE_JSON));
        Request.Builder rb = new Request.Builder().url(url).post(body);
        if (headers != null) headers.forEach(rb::addHeader);
        Request request = rb.build();

        try (Response response = client.newCall(request).execute()) {
            String respStr = response.body() != null ? response.body().string() : null;
            if (!response.isSuccessful()) throw new HttpStatusException(response.code(), respStr);
            if (respType == null || respStr == null || respStr.isEmpty()
                    || respType.getRawClass() == Void.class || respType.getRawClass() == void.class) {
                return null;
            }
            try {
                return mapper.readValue(respStr, respType);
            } catch (IOException e) {
                throw new JsonCodecException("Failed to parse response JSON", e);
            }
        } catch (SocketTimeoutException e) {
            throw new HttpTimeoutException("Request timed out", e);
        } catch (IOException e) {
            throw new HttpUnreachableException("Network/transport error", e);
        }
    }

    public <Resp> Resp getJson(
            String baseUrl, String path,
            Class<Resp> respType,
            Map<String, String> headers, Map<String, String> query) {

        JavaType jt = mapper.getTypeFactory().constructType(respType);
        return getJson(baseUrl, path, jt, headers, query);
    }

    public <Resp> Resp getJson(
            String baseUrl, String path,
            TypeReference<Resp> typeRef,
            Map<String, String> headers, Map<String, String> query) {

        JavaType jt = mapper.getTypeFactory().constructType(typeRef);
        return getJson(baseUrl, path, jt, headers, query);
    }

    public <Resp> Resp getJson(
            String baseUrl, String path,
            JavaType respType,
            Map<String, String> headers, Map<String, String> query) {

        HttpUrl url = buildUrl(baseUrl, path, query);
        Request.Builder rb = new Request.Builder().url(url).get();
        if (headers != null) headers.forEach(rb::addHeader);

        try (Response response = client.newCall(rb.build()).execute()) {
            String respStr = response.body() != null ? response.body().string() : null;
            if (!response.isSuccessful()) throw new HttpStatusException(response.code(), respStr);
            if (respType == null || respStr == null || respStr.isEmpty()
                    || respType.getRawClass() == Void.class || respType.getRawClass() == void.class) {
                return null;
            }
            try {
                return mapper.readValue(respStr, respType);
            } catch (IOException e) {
                throw new JsonCodecException("Failed to parse response JSON", e);
            }
        } catch (SocketTimeoutException e) {
            throw new HttpTimeoutException("Request timed out", e);
        } catch (IOException e) {
            throw new HttpUnreachableException("Network/transport error", e);
        }
    }

    private static HttpUrl buildUrl(String baseUrl, String path, Map<String, String> query) {
        if (baseUrl == null || baseUrl.isEmpty()) throw new IllegalArgumentException("baseUrl cannot be null");
        String u = trimTailSlash(baseUrl) + "/" + trimHeadSlash(path);
        HttpUrl.Builder ub = Objects.requireNonNull(HttpUrl.parse(u), "Url Illegal").newBuilder();
        if (query != null) query.forEach(ub::addQueryParameter);
        return ub.build();
    }

    private static String trimTailSlash(String s){ return s!=null && s.endsWith("/") ? s.substring(0, s.length()-1) : s; }

    private static String trimHeadSlash(String s){ return s!=null && s.startsWith("/") ? s.substring(1) : (s==null? "" : s); }
}
