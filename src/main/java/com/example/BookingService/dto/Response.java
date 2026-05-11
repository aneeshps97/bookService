package com.example.BookingService.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Schema(name = "Response",
description = "Holds the response value of the apis")
public class Response<T> {

    @Schema(name = "statusCode",description = "Holds status codes")
    int statusCode;

    @Schema(name = "Status", description = "Holds http status")
     int status;
    @Schema(name = "message",description = "Holds response message")
    String message;

    @Schema(name = "data", description = "Holds response data from apis")
    T data;

    public Response() {
    }

    public Response(int statusCode, int status, String message, T data) {
        this.statusCode = statusCode;
        this.status = status;
        this.message = message;
        this.data = data;
    }
}

