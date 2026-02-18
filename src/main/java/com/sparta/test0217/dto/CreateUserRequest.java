package com.sparta.test0217.dto;

import lombok.Getter;

@Getter
public class CreateUserRequest {

    // 전달하고 싶은 내용만 리퀘스트에 넣기
    private String name;
    private String email;
    private String address;
}
