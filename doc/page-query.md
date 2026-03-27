# 分页与查询类设计示例

## 设计思路

- `BaseQuery`：基础查询类，包含通用查询字段
- `PageParam<T>`：分页请求参数，泛型 T 继承 BaseQuery
- `PageBean<T>`：分页返回数据

---

## 后端实现

### BaseQuery.java - 基础查询类

```java
package com.music.musicdemob.common.base;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "通用查询父类，所有业务查询对象继承它")
public class BaseQuery implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "关键字模糊搜索")
    private String keyword;

    @Schema(description = "创建时间，格式：yyyy-MM-dd")
    private String createTime;

    @Schema(description = "更新时间")
    private String updateTime;
}
```

### SortDirection.java - 排序方向枚举

```java
package com.music.musicdemob.common.base;

public enum SortDirection {
    ASC,
    DESC
}
```

### PageParam.java - 分页请求参数

```java
package com.music.musicdemob.common.base;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "分页请求参数")
public class PageParam<T extends BaseQuery> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /*---------- 分页必备 ----------*/
    @Schema(description = "第几页（从1开始）")
    private int pageNum = 1;

    @Schema(description = "每页条数")
    private int pageSize = 10;

    /*---------- 排序 ----------*/
    @Schema(description = "排序字段")
    private String sortField;

    @Schema(description = "排序方向")
    private SortDirection sortDirection = SortDirection.DESC;

    /*---------- 业务条件 ----------*/
    @Schema(description = "业务查询条件")
    private T query;

    public void setPageSize(int pageSize) {
        this.pageSize = Math.min(pageSize, 201);
    }
}
```

### PageBean.java - 分页返回数据

```java
package com.music.musicdemob.common.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PageBean<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 总记录数 */
    private long total;

    /** 当前页数据 */
    private List<T> list;

    /** 当前页码 */
    private int pageNum;

    /** 每页条数 */
    private int pageSize;

    /** 总页数 */
    private int pages;

    public static <T> PageBean<T> of(List<T> list, long total, PageParam<?> param) {
        PageBean<T> pb = new PageBean<>();
        pb.setList(list);
        pb.setTotal(total);
        pb.setPageNum(param.getPageNum());
        pb.setPageSize(param.getPageSize());
        pb.setPages((int) Math.ceil((double) total / param.getPageSize()));
        return pb;
    }
}
```

### UserQuery.java - 业务查询类示例

```java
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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "用户查询条件")
public class UserQuery extends BaseQuery {

    @Schema(description = "用户名")
    @Size(max = 50, message = "用户名长度不能超过50个字符")
    @Pattern(regexp = "^[a-zA-Z0-9_]*$", message = "用户名只能包含字母、数字、下划线")
    private String username;

    @Schema(description = "昵称")
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    private String nickname;

    @Schema(description = "状态：0-禁用 1-正常")
    @Pattern(regexp = "^[01]$", message = "状态值只能为0或1")
    private String status;

    @Schema(description = "开始时间")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}( \\d{2}:\\d{2}:\\d{2})?$", message = "开始时间格式不正确")
    private String startTime;

    @Schema(description = "结束时间")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}( \\d{2}:\\d{2}:\\d{2})?$", message = "结束时间格式不正确")
    private String endTime;
}
```

---

## 前端实现

### common.ts - 类型定义

```typescript
/**
 * 通用类型定义
 */

/** 排序方向 */
export type SortDirection = 'asc' | 'desc'

/** 基础查询类（所有业务查询对象的父类） */
export interface BaseQuery {
  /** 关键字模糊搜索 */
  keyword?: string
  /** 创建时间，格式：yyyy-MM-dd */
  createTime?: string
  /** 更新时间 */
  updateTime?: string
}

/** 分页请求参数 */
export interface PageParam<T extends BaseQuery = BaseQuery> {
  /** 第几页（从1开始） */
  pageNum: number
  /** 每页条数 */
  pageSize: number
  /** 排序字段 */
  sortField?: string
  /** 排序方向 */
  sortDirection?: SortDirection
  /** 业务查询条件 */
  query?: T
}

/** 分页返回数据 */
export interface PageBean<T> {
  /** 总记录数 */
  total: number
  /** 当前页数据 */
  list: T[]
  /** 当前页码 */
  pageNum: number
  /** 每页条数 */
  pageSize: number
  /** 总页数 */
  pages: number
}
```

---

## 使用示例

### 后端 Controller

```java
@PostMapping("/page")
public Result<PageBean<UserVO>> page(@RequestBody PageParam<UserQuery> param) {
    PageBean<UserVO> result = userService.queryPage(param);
    return Result.success(result);
}
```

### 前端调用

```typescript
// 定义用户查询类型
interface UserQuery extends BaseQuery {
  username?: string
  nickname?: string
  status?: string
}

// 调用接口
const param: PageParam<UserQuery> = {
  pageNum: 1,
  pageSize: 10,
  sortField: 'createTime',
  sortDirection: 'desc',
  query: { username: 'admin' }
}

const res = await http.post<PageBean<UserInfo>>('/user/page', param)
```
