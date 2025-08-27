package com.workshop.helloworldapi.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@Api(tags = "Hello World", description = "Simple Hello World endpoint")
public class HelloWorldController {

    @GetMapping("/")
    @ApiOperation(value = "Get Hello World message", notes = "Returns a simple Hello World JSON response")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Successful response")
    })
    public Map<String, String> hello() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello World");
        return response;
    }
}
