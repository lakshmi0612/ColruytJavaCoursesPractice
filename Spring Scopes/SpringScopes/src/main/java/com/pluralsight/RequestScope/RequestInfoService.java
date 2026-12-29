package com.pluralsight.RequestScope;

import org.springframework.stereotype.Service;

@Service
public class RequestInfoService {

    private final RequestInfo requestInfo;

    public RequestInfoService(RequestInfo requestInfo){
        this.requestInfo = requestInfo;
    }

    public void initializeRequest(String usernamme, String url){
        requestInfo.setRequestedUrl(url);
        requestInfo.setUsername(usernamme);
    }

    public String getRequestDetails() {

        return "Request ID: " + requestInfo.getRequestId()
                + "\nUsername: " + requestInfo.getUsername()
                + "\nRequested URL: " + requestInfo.getRequestedUrl()
                + "\nRequest Start Time: " + requestInfo.getRequestStartTime();
    }
}
