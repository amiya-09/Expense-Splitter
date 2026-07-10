package com.amiya.expense_splitter.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CreateUserRequest {
    private String name;
    private String email;
    private String password;
}
