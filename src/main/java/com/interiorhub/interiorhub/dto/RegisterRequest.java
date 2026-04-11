package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    public String name;
    public String email;
    public String password;
    public String role;   // USER or VENDOR
    public String city;
    public String phone;
}
