package com.example.naming.controller;

import com.example.naming.dto.NamingRequest;
import com.example.naming.dto.NamingResponse;
import com.example.naming.service.NamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/naming")
@RequiredArgsConstructor
public class NamingController {

    private final NamingService namingService;

    @PostMapping
    public NamingResponse generateName(@RequestBody NamingRequest request) {
        return namingService.generateName(request);
    }
}
