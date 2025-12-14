package com.orgazination.service;

import com.orgazination.exception.BadRequestException;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationHeaderService {

    public String validateTokenAndLogAction(String token,String actionName){
        if (token == null || !token.startsWith("Bearer ")){
            throw new BadRequestException("Authorization header is missing or invalid");
        }
        String extractedToken = token.substring(7);//remove Bearer "
        if (extractedToken.length() < 10){
            throw new BadRequestException("Token format is invalid.");
        }
        System.out.println("AUDIT LOG → Action: " + actionName + ", Token: " + extractedToken);

        return "Token validated successfully. Action logged: " + actionName;
    }

}
