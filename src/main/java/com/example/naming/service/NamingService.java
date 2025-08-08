package com.example.naming.service;

import com.example.naming.dto.NamingRequest;
import com.example.naming.dto.NamingResponse;
import com.example.naming.util.GPTClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NamingService {

    private final GPTClient gptClient;

    public NamingResponse generateName(NamingRequest request) {
        String prompt = String.format(
                "다음 설명을 기반으로 %s 언어에서 사용할 %s명을 %s 형식으로 하나 추천해줘.\n설명: %s",
                request.getLanguage(),
                request.getType(),
                request.getNamingConvention(),
                request.getDescription()
        );

        String result = gptClient.getGPTAnswer(prompt);
        return new NamingResponse(result);
    }
}
