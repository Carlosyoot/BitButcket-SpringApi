package com.api.bitbutcket.CONTROLLER;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.bitbutcket.DTO.CompareRequest;
import com.api.bitbutcket.DTO.CompareResponse;
import com.api.bitbutcket.SERVICES.DiferenceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/compare")
public class CompareController {
    
    private final DiferenceService diferenceService;

    public CompareController(DiferenceService diferenceService){
        this.diferenceService = diferenceService;
    }

    @PostMapping
    public CompareResponse compare(@RequestBody CompareRequest request) {
        String result = diferenceService.ShowDiffence(request.getOldData(), request.getNewData());
        return new CompareResponse(result);
    }
    
}
