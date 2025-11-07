package com.telus.digital.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@AllArgsConstructor
@Getter
@Setter
public class ResponseDto {
    private UUID uuid;
    private String message;
}
