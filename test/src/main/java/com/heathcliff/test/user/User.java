package com.heathcliff.test.user;

public record User(
    Integer Id,
    String name,
    String username,
    String email,
    Address address,
    String phone,
    String Website,
    Company company
) {
    
}
