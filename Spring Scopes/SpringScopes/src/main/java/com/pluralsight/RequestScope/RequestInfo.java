package com.pluralsight.RequestScope;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.UUID;

@Component
@RequestScope
public class RequestInfo {

    private final String requestId = UUID.randomUUID().toString();

    private String username;

    private String requestedUrl;

    private final long requestStartTime = System.currentTimeMillis();

    public String getRequestId() {
        return requestId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRequestedUrl() {
        return requestedUrl;
    }

    public void setRequestedUrl(String requestedUrl) {
        this.requestedUrl = requestedUrl;
    }

    public long getRequestStartTime() {
        return requestStartTime;
    }
}
