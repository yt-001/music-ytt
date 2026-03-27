package com.music.musicdemob.modules.user.query;

import com.music.musicdemob.common.base.BaseQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 用户查询条件
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "用户查询条件")
public class UserQuery extends BaseQuery {

    /** 用户名 */
    @Schema(description = "用户名")
    @Size(max = 50, message = "用户名长度不能超过50个字符")
    @Pattern(regexp = "^[a-zA-Z0-9_]*$", message = "用户名只能包含字母、数字、下划线")
    private String username;

    /** 昵称 */
    @Schema(description = "昵称")
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    private String nickname;

    /** 状态：0-禁用 1-正常 */
    @Schema(description = "状态：0-禁用 1-正常")
    @Pattern(regexp = "^[01]$", message = "状态值只能为0或1")
    private String status;

    /** 性别：0-未知 1-男 2-女 */
    @Schema(description = "性别：0-未知 1-男 2-女")
    @Pattern(regexp = "^[012]$", message = "性别值只能为0、1或2")
    private String gender;

    /** 开始时间 */
    @Schema(description = "开始时间")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}( \\d{2}:\\d{2}:\\d{2})?$", message = "开始时间格式不正确")
    private String startTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}( \\d{2}:\\d{2}:\\d{2})?$", message = "结束时间格式不正确")
    private String endTime;
}
