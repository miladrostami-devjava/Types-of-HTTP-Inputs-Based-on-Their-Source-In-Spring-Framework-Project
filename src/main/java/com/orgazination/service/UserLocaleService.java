package com.orgazination.service;

import org.springframework.stereotype.Service;

@Service
public class UserLocaleService {

    public String getLocalizedWelcomeMessage(String localeHeader) {

        if (localeHeader == null || localeHeader.isBlank()) {
            localeHeader = "en-US"; // default
        }

        switch (localeHeader) {
            case "fa-IR":
                return "خوش آمدید. این پیام بر اساس Accept-Language شما تولید شده است.";

            case "en-US":
                return "Welcome! This message is generated based on your Accept-Language header.";

            case "ar-SA":
                return "مرحباً! تم إنشاء هذه الرسالة بناءً على ترويسة Accept-Language.";

            default:
                return "Welcome! (Default Language Applied)";
        }
    }
}
