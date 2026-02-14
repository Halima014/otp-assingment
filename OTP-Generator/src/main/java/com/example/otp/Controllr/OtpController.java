package com.example.otp.Controllr;

import org.springframework.web.bind.annotation.*;

import com.example.otp.model.OtpResponse;
import com.example.otp.service.OtpService;

@RestController
@RequestMapping("/api/otp")
@CrossOrigin(origins = "http://localhost:4200")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @GetMapping("/generate")
    public OtpResponse generateOtp(@RequestParam int digits) {
        String otp = otpService.generateOtp(digits);
        return new OtpResponse(otp, 30);
    }
}
