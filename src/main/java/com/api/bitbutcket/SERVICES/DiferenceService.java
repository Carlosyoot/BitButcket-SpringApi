package com.api.bitbutcket.SERVICES;

import org.springframework.stereotype.Service;

@Service
public class DiferenceService {
    
    public String ShowDiffence(String oldData, String newData){
        if(oldData.equals(newData)){
            return "Nenhuma diferença encontrada";
        }

        StringBuilder diff = new StringBuilder();
        diff.append("OLD: ").append(oldData).append("\n");
        diff.append("NEW  ").append(newData).append("\n");
        return diff.toString();
    }
}
