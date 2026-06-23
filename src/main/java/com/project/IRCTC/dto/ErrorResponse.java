package com.project.IRCTC.dto;

import lombok.Builder;

@Builder
public record ErrorResponse (String message, String code, boolean success){
}
