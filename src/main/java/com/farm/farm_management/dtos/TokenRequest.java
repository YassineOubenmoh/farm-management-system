package com.farm.farm_management.dtos;




public class TokenRequest {

    String oldToken;
    String email;

    public TokenRequest(String oldToken, String email) {
        this.oldToken = oldToken;
        this.email = email;
    }

    public String getOldToken() {
        return oldToken;
    }

    public void setOldToken(String oldToken) {
        this.oldToken = oldToken;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "TokenRequest{" +
                "oldToken='" + oldToken + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
