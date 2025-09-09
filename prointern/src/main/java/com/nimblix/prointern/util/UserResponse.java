package com.nimblix.prointern.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserResponse<T> {
    private boolean success;
    private String message;
    private T data;
}
