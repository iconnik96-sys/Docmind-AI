package com.doc.docmindai.common.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponse {

    private String message;

    private LocalDateTime timestamp;

    private int status;

    private String error;

}
