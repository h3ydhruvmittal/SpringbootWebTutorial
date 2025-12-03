package com.h3ydhruv.SpringbootWebTutorial.advices;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {

    private String message;
    private LocalDateTime timeStamp;
    private T data;

    public ApiResponse(T data, String message){
        this.data = data;
        this.message = message;
        this.timeStamp = LocalDateTime.now();
    }
}
