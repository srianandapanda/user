package com.example.customerdemo.user.dto;

public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String phone_number;

    public UserResponse() {}

    public UserResponse(Long id, String name, String email, Integer age, String phone_number) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.phone_number = phone_number;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getPhone_number() { return phone_number; }
    public void setPhone_number(String phone_number) { this.phone_number = phone_number; }
} 