package com.music.musicdemob.modules.user.controller;

import com.music.musicdemob.common.Result;
import com.music.musicdemob.modules.user.dto.LoginDTO;
import com.music.musicdemob.modules.user.dto.RegisterDTO;
import com.music.musicdemob.modules.user.dto.UserUpdateDTO;
import com.music.musicdemob.modules.user.query.UserQuery;
import com.music.musicdemob.modules.user.vo.LoginVO;
import com.music.musicdemob.modules.user.vo.UserInfoVO;
import com.music.musicdemob.modules.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 */
@Tag(name = "用户管理")
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService userService;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterDTO dto) {
        userService.register(dto);
        return Result.success();
    }

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/info")
    public Result<UserInfoVO> getUserInfo() {
        return Result.success(userService.getCurrentUser());
    }

    @Operation(summary = "更新用户信息")
    @PutMapping("/info")
    public Result<Void> updateUserInfo(@Valid @RequestBody UserUpdateDTO dto) {
        userService.updateUserInfo(dto);
        return Result.success();
    }

    @Operation(summary = "检查用户名是否存在")
    @GetMapping("/check-username")
    public Result<Boolean> checkUsername(@NotBlank(message = "用户名不能为空") @RequestParam String username) {
        return Result.success(userService.checkUsername(username));
    }

    @Operation(summary = "用户列表查询")
    @PostMapping("/list")
    public Result<Void> list(@Valid @RequestBody UserQuery query) {
        // TODO: 实现分页查询
        return Result.success();
    }
}
