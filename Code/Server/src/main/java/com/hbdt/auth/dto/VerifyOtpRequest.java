package com.hbdt.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "AuthVerifyOtpRequest", description = "Yêu cầu xác minh OTP đăng ký tài khoản")
public class VerifyOtpRequest {

    @NotBlank(message = "Tên đăng nhập không được để trống")
    private String username;

    @NotBlank(message = "Mã OTP không được để trống")
    private String otp;
}
