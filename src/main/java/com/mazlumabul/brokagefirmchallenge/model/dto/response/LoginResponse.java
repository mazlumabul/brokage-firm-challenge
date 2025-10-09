package com.mazlumabul.brokagefirmchallenge.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private Long customerId;
    private String name;
    private String email;
    private boolean isAdmin;
    private String token;
}
