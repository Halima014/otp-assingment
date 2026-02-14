package com.example.otp.model;

public class OtpResponse {
    private String otp;
    private long expiresIn;

    public OtpResponse(String otp, long expiresIn) {
        this.otp = otp;
        this.expiresIn = expiresIn;
    }

    public String getOtp() {
        return otp;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}
