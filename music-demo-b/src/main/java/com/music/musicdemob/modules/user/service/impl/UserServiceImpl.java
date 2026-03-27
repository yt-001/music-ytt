package com.music.musicdemob.modules.user.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.musicdemob.modules.user.dto.LoginDTO;
import com.music.musicdemob.modules.user.dto.RegisterDTO;
import com.music.musicdemob.modules.user.dto.UserUpdateDTO;
import com.music.musicdemob.modules.user.entity.User;
import com.music.musicdemob.modules.user.vo.LoginVO;
import com.music.musicdemob.modules.user.vo.UserInfoVO;
import com.music.musicdemob.exception.BusinessException;
import com.music.musicdemob.modules.user.mapper.UserMapper;
import com.music.musicdemob.modules.user.service.UserService;
import com.music.musicdemob.util.SecurityUtil;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = this.getOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, dto.getUsername()));

        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        if (!SecurityUtil.matchesPassword(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }

        String token = SecurityUtil.generateToken(user.getId());

        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setUserInfo(BeanUtil.copyProperties(user, UserInfoVO.class));
        return vo;
    }

    @Override
    public void register(RegisterDTO dto) {
        if (checkUsername(dto.getUsername())) {
            throw new BusinessException("用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(SecurityUtil.encodePassword(dto.getPassword()));
        user.setNickname(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setStatus(1);

        this.save(user);
    }

    @Override
    public UserInfoVO getCurrentUser() {
        Long userId = SecurityUtil.getCurrentUserId();
        User user = this.getById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return BeanUtil.copyProperties(user, UserInfoVO.class);
    }

    @Override
    public void updateUserInfo(UserUpdateDTO dto) {
        Long userId = SecurityUtil.getCurrentUserId();
        User user = new User();
        user.setId(userId);
        BeanUtil.copyProperties(dto, user);
        this.updateById(user);
    }

    @Override
    public boolean checkUsername(String username) {
        return this.count(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, username)) > 0;
    }
}
