package com.music.musicdemob.modules.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * 用户更新参数
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserUpdateDTO {

    /** 昵称 */
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    private String nickname;

    /** 头像URL */
    @Size(max = 255, message = "头像URL长度不能超过255个字符")
    private String avatar;

    /** 邮箱 */
    @Email(message = "邮箱格式不正确")
    @Size(max = 100, message = "邮箱长度不能超过100个字符")
    private String email;

    /** 手机号 */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    /** 性别：0-未知 1-男 2-女 */
    @Pattern(regexp = "^[012]$", message = "性别值只能为0、1或2")
    private String gender;

    /** 生日 */
    private LocalDate birthday;

    /** 个性签名 */
    @Size(max = 255, message = "个性签名长度不能超过255个字符")
    private String signature;
}
