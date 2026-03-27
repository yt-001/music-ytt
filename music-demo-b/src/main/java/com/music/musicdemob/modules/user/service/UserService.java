package com.music.musicdemob.modules.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.musicdemob.modules.user.dto.LoginDTO;
import com.music.musicdemob.modules.user.dto.RegisterDTO;
import com.music.musicdemob.modules.user.dto.UserUpdateDTO;
import com.music.musicdemob.modules.user.entity.User;
import com.music.musicdemob.modules.user.vo.LoginVO;
import com.music.musicdemob.modules.user.vo.UserInfoVO;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO dto);

    /**
     * 用户注册
     */
    void register(RegisterDTO dto);

    /**
     * 获取当前用户信息
     */
    UserInfoVO getCurrentUser();

    /**
     * 更新用户信息
     */
    void updateUserInfo(UserUpdateDTO dto);

    /**
     * 检查用户名是否存在
     */
    boolean checkUsername(String username);
}
