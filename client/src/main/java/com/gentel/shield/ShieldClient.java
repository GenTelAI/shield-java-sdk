package com.gentel.shield;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.gentel.shield.core.Format;
import com.gentel.shield.core.GenericResponse;
import com.gentel.shield.core.Modal;
import com.gentel.shield.core.Role;
import com.gentel.shield.core.ShieldHttpRequest;
import com.gentel.shield.core.ShieldHttpResponse;
import com.gentel.shield.core.ShieldRequest;
import com.gentel.shield.core.ShieldResponse;
import com.gentel.shield.exception.ConnectionException;
import com.gentel.shield.exception.ServerException;
import com.gentel.shield.exception.ShieldException;
import com.gentel.shield.http.HttpClient;
import com.gentel.shield.http.HttpStatusException;
import com.gentel.shield.http.HttpTimeoutException;
import com.gentel.shield.http.HttpUnreachableException;
import com.gentel.shield.http.JsonCodecException;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShieldClient {
    private static final String API_KEY_HEADER = "Shield-Api-Key";
    private static final String API_BASE_URL = "https://shield.gentel.com/api/shield/v1/";
    @Builder.Default
    private String baseUrl = API_BASE_URL;

    private String apikey;

    public ShieldClient(String apikey) {
        this.apikey = apikey;
        this.baseUrl = API_BASE_URL;
    }

    public ShieldClient(String baseUrl, String apikey) {
        this.baseUrl = baseUrl;
        this.apikey = apikey;
    }

    /**
     * Detect Text Content.
     *
     *
     * @param text String.
     * @return {@link ShieldResponse} - Populated object information and metadata.
     * @throws ShieldException thrown to indicate Shield service returned an error response.
     * @see ShieldResponse
     */
    public ShieldResponse TextDetect(String text) throws ShieldException {
        ShieldRequest req = ShieldRequest.builder()
            .Modal(Modal.TEXT)
            .format(Format.PLAIN)
            .role(Role.USER)
            .content(text)
            .build();

        return this.Detect(req);
    }

    /**
     * Detect Image Content.
     *
     *
     * @param format {@link Format} object.
     * @param content String.
     * @return {@link ShieldResponse} - Populated object information and metadata.
     * @throws ShieldException thrown to indicate Shield service returned an error response.
     * @see ShieldResponse
     */
    public ShieldResponse ImageDectect(Format format, String content) throws ShieldException {
        ShieldRequest req = ShieldRequest.builder()
            .Modal(Modal.IMAGE)
            .format(format)
            .role(Role.USER)
            .content(content)
            .build();

        return  this.Detect(req);
    }

    /**
     * Detect Content.
     *
     *
     * @param req {@link ShieldRequest} object.
     * @return {@link ShieldResponse} - Populated object information and metadata.
     * @throws ShieldException thrown to indicate Shield service returned an error response.
     * @see ShieldResponse
     */
    public ShieldResponse Detect(ShieldRequest req) throws ShieldException {
        HttpClient http = new HttpClient();
        Map<String, String> headers = new HashMap<>();
        headers.put(API_KEY_HEADER, this.apikey);

        ShieldHttpRequest httpReq = ShieldHttpRequest.fromShieldRequest(req);

        try {
            GenericResponse<ShieldHttpResponse> httpResp = http.postJson(this.baseUrl, req.getModal().getName(), httpReq, new TypeReference<GenericResponse<ShieldHttpResponse>>(){}, headers, null);
            if (httpResp == null) {
                throw new ServerException("Unknown Response");
            } else if (httpResp.getData() == null) {
                throw new ShieldException(httpResp.getCode(), httpResp.getMessage());
            }
            return httpResp.getData().toShieldResponse();
        } catch (HttpStatusException e) {
            throw new ServerException(e.getMessage());
        } catch (HttpTimeoutException | HttpUnreachableException e) {
            throw new ConnectionException(e.getMessage());
        } catch (JsonCodecException e) {
            throw new ServerException(e.getMessage());
        } catch (RuntimeException e) {
            throw new ShieldException(1000, e.getMessage());
        }
    }
}
