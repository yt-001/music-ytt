package com.music.musicdemob.modules.user.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 登录返回结果
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginVO {

    /** Token */
    private String token;

    /** 用户信息 */
    private UserInfoVO userInfo;
}
