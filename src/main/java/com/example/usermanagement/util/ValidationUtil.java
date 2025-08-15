package com.example.usermanagement.util;

public class ValidationUtil {
    public static void validateString(String value, String filedName){
        if(value==null || value.trim().isEmpty()){
            throw new IllegalArgumentException(filedName+" cannot be null or empty");
        }
    }
}
