package com.pluralsight.RequestScope;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/request")
public class RequestController {

    private final RequestInfoService requestInfoService;

    public RequestController(RequestInfoService requestInfoService){
        this.requestInfoService = requestInfoService;
    }

    @GetMapping("/details")
    public String getDetails(@RequestParam String username){

        requestInfoService.initializeRequest(
                username,
                "/request/details"
        );

        return requestInfoService.getRequestDetails();
    }

}
