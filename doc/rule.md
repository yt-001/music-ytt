# 代码风格规范

## 一、SQL 规范

### 1. 命名规范

| 类型 | 规范 | 示例 |
|------|------|------|
| 数据库名 | 小写，下划线分隔 | `music_db` |
| 表名 | 小写，下划线分隔，单数形式 | `user`, `song_list` |
| 字段名 | 小写，下划线分隔 | `create_time`, `user_id` |
| 索引名 | `idx_字段名` / `uk_字段名`（唯一索引） | `uk_username` |

### 2. 主键设计

- **不使用物理外键**，统一使用逻辑外键（在应用层维护关联关系）
- **ID 生成规则**：8 位雪花算法，范围 `10000000 ~ 99999999`
- 不使用 `AUTO_INCREMENT`，由应用层生成 ID

```sql
-- 示例
CREATE TABLE `user` (
  `id` bigint NOT NULL COMMENT '主键ID（8位雪花算法）',
  -- ...
  PRIMARY KEY (`id`)
) ENGINE=InnoDB;
```

### 3. 必备字段

每张表必须包含以下字段：

| 字段 | 类型 | 说明 |
|------|------|------|
| `id` | bigint | 主键 |
| `create_time` | datetime | 创建时间，默认 `CURRENT_TIMESTAMP` |
| `update_time` | datetime | 更新时间，自动更新 `ON UPDATE CURRENT_TIMESTAMP` |
| `is_deleted` | tinyint | 逻辑删除标识，0-未删除 1-已删除 |

### 4. 字段注释

- 所有字段必须添加 `COMMENT` 注释
- 枚举类型字段需注明各值含义

```sql
`gender` tinyint DEFAULT 0 COMMENT '性别：0-未知 1-男 2-女',
`status` tinyint DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
```

### 5. 索引规范

- 主键：`PRIMARY KEY`
- 唯一索引：`UNIQUE KEY uk_字段名`
- 普通索引：`KEY idx_字段名`
- 联合索引：`KEY idx_字段1_字段2`

### 6. 逻辑删除规范（重要）

**统一使用 `is_deleted` 字段实现逻辑删除**，禁止物理删除数据。

#### 6.1 字段定义

```sql
`is_deleted` tinyint NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除 1-已删除'
```

#### 6.2 为什么使用逻辑删除

| 优势 | 说明 |
|------|------|
| 数据恢复 | 误删数据可恢复 |
| 审计追踪 | 保留数据历史记录 |
| 数据一致性 | 关联数据不会丢失 |
| 合规要求 | 满足数据保留法规 |

#### 6.3 MyBatis-Plus 配置

```java
// Entity 实体类
@TableLogic
private Integer isDeleted;

// application.yml 配置
mybatis-plus:
  global-config:
    db-config:
      logic-delete-field: isDeleted
      logic-delete-value: 1
      logic-not-delete-value: 0
```

#### 6.4 使用示例

```java
// 调用 deleteById 时，自动执行 UPDATE SET is_deleted = 1
userMapper.deleteById(1L);

// 查询时自动过滤已删除数据
userMapper.selectList(null);  // WHERE is_deleted = 0
```

### 7. 外键规范（重要）

**禁止使用物理外键**，统一使用逻辑外键。

#### 7.1 为什么禁止物理外键

| 问题 | 说明 |
|------|------|
| 性能影响 | 插入/删除时需检查外键约束，降低性能 |
| 死锁风险 | 高并发下容易产生死锁 |
| 扩展困难 | 分库分表时外键无法跨库 |
| 维护成本 | 删表需考虑依赖关系，操作复杂 |

#### 7.2 逻辑外键实现方式

```sql
-- ❌ 错误示例：使用物理外键
CREATE TABLE `playlist` (
  `id` bigint NOT NULL,
  `user_id` bigint NOT NULL,
  -- ...
  CONSTRAINT `fk_user_id` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
);

-- ✅ 正确示例：使用逻辑外键
CREATE TABLE `playlist` (
  `id` bigint NOT NULL COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '用户ID（逻辑外键，关联 user.id）',
  -- ...
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`)  -- 仅建立索引，不建立外键约束
);
```

#### 7.3 逻辑外键命名规范

- 外键字段命名：`关联表名_id`，如 `user_id`、`song_id`
- 字段注释必须注明关联关系：`COMMENT '用户ID（逻辑外键，关联 user.id）'`
- 建立普通索引提升查询性能：`KEY idx_外键字段名`

#### 7.4 应用层维护关联

关联关系在 Service 层维护，而非数据库层：

```java
// 删除用户时，手动处理关联数据
@Override
public void deleteUser(Long userId) {
    // 1. 删除用户
    userMapper.deleteById(userId);
    // 2. 删除用户歌单
    playlistMapper.deleteByUserId(userId);
    // 3. 删除用户收藏
    favoriteMapper.deleteByUserId(userId);
}
```

---

## 二、前端 API 规范

### 1. 目录结构

```
src/api/
├── index.ts              # 统一导出入口
├── modules/              # API 模块（按业务划分）
│   ├── index.ts
│   ├── user.ts           # 用户相关
│   ├── song.ts           # 歌曲相关
│   └── playlist.ts       # 歌单相关
├── types/                # 类型定义
│   ├── index.ts
│   ├── response.ts       # 统一返回类型
│   ├── user.ts           # 用户类型
│   └── song.ts           # 歌曲类型
└── utils/                # 工具函数
    ├── index.ts
    └── http.ts           # axios 封装
```

### 2. 类型定义规范

#### 2.1 统一返回类型

```typescript
// types/response.ts
export interface ApiResponse<T = any> {
  code: number
  message: string
  data: T
}

export interface PageResult<T> {
  list: T[]
  total: number
  pageNum: number
  pageSize: number
}
```

#### 2.2 实体类型

```typescript
// types/user.ts
export interface UserInfo {
  id: number
  username: string
  nickname: string
  // ...
}

/** 请求参数使用 Params 后缀 */
export interface LoginParams {
  username: string
  password: string
}

/** 更新参数使用 UpdateParams 后缀 */
export interface UserUpdateParams {
  nickname?: string
  avatar?: string
}

/** 返回数据使用 Result 后缀 */
export interface LoginResult {
  token: string
  userInfo: UserInfo
}
```

### 3. HTTP 封装规范

```typescript
// utils/http.ts
import axios from 'axios'
import type { ApiResponse } from '../types'

const service = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL,
  timeout: 15000
})

// 请求拦截器：自动注入 Token
service.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// 响应拦截器：统一处理返回
service.interceptors.response.use(response => {
  const { data } = response
  if (data.code === 200) {
    return data.data  // 直接返回 data 部分
  }
  // 业务错误处理
  return Promise.reject(new Error(data.message))
})

// 请求方法
const http = {
  get<T>(url: string, params?: object): Promise<T> { ... },
  post<T>(url: string, data?: object): Promise<T> { ... },
  put<T>(url: string, data?: object): Promise<T> { ... },
  delete<T>(url: string, params?: object): Promise<T> { ... }
}
```

### 4. API 模块规范

```typescript
// modules/user.ts
import http from '../utils/http'
import type { LoginParams, LoginResult, UserInfo } from '../types'

const API_PREFIX = '/user'

const userApi = {
  /** 用户登录 */
  login(params: LoginParams): Promise<LoginResult> {
    return http.post<LoginResult>(`${API_PREFIX}/login`, params)
  },

  /** 获取用户信息 */
  getUserInfo(): Promise<UserInfo> {
    return http.get<UserInfo>(`${API_PREFIX}/info`)
  }
}

export default userApi
```

### 5. 使用规范

```typescript
// 在组件或 Store 中使用
import { userApi } from '@/api'

// 登录
const handleLogin = async () => {
  const result = await userApi.login({ username, password })
  localStorage.setItem('token', result.token)
  console.log(result.userInfo)
}

// 获取用户信息
const userInfo = await userApi.getUserInfo()
```

### 6. 命名约定

| 类型 | 命名规则 | 示例 |
|------|----------|------|
| 接口类型 | PascalCase | `UserInfo`, `LoginParams` |
| API 模块 | camelCase + Api | `userApi`, `songApi` |
| 方法名 | camelCase，语义化 | `getUserInfo`, `updateAvatar` |
| 文件名 | kebab-case | `user.ts`, `song-list.ts` |

---

## 三、后端规范

### 1. 包结构

```
com.music.musicdemob
├── MusicDemoBApplication.java    # 启动类
├── common/                       # 通用模块
│   ├── base/                     # 基础类
│   │   ├── BaseEntity.java       # 基础实体类
│   │   ├── BaseQuery.java        # 基础查询类
│   │   ├── PageParam.java        # 分页请求参数（泛型）
│   │   ├── PageBean.java         # 分页返回数据
│   │   └── SortDirection.java    # 排序方向枚举
│   ├── Result.java               # 统一返回结果
│   └── ResultCode.java           # 返回状态码枚举
├── config/                       # 配置模块
├── exception/                    # 全局异常处理
├── util/                         # 工具类
└── modules/                      # 业务模块目录
    └── user/                     # 用户模块
        ├── controller/           # 控制器
        ├── service/              # 服务接口
        │   └── impl/             # 服务实现
        ├── mapper/               # MyBatis Mapper
        ├── entity/               # 实体类（对应数据库表）
        ├── dto/                  # 数据传输对象（请求参数）
        ├── vo/                   # 视图对象（返回数据）
        └── query/                # 查询参数（继承 BaseQuery）
```

### 2. 模块划分规则

| 模块类型 | 说明 | 示例 |
|----------|------|------|
| 业务模块 | 实体类的增删改查 | `modules/user/`、`modules/song/` |
| 功能模块 | 非实体类功能 | `modules/search/`、`modules/upload/` |
| 认证模块 | 登录、权限相关 | `modules/auth/` |

### 3. 命名规范

| 层级 | 后缀 | 包路径 | 示例 |
|------|------|--------|------|
| Controller | Controller | modules.{module}.controller | `UserController` |
| Service | Service / Impl | modules.{module}.service | `UserService` / `UserServiceImpl` |
| Mapper | Mapper | modules.{module}.mapper | `UserMapper` |
| Entity | 无 | modules.{module}.entity | `User` |
| DTO | DTO | modules.{module}.dto | `LoginDTO`, `UserUpdateDTO` |
| Query | Query | modules.{module}.query | `UserQuery` |
| VO | VO | modules.{module}.vo | `UserInfoVO`, `LoginVO` |

### 4. 基础类继承关系

```
BaseQuery (common.base) - 基础查询类，包含 keyword、createTime、updateTime
    └── UserQuery (modules.user.query) - 业务查询类，扩展业务字段

PageParam<T extends BaseQuery> (common.base) - 分页请求参数
    └── query 字段存放查询条件

PageBean<T> (common.base) - 分页返回数据
```

**查询类设计：**

```java
// 业务查询类直接继承 BaseQuery
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "用户查询条件")
public class UserQuery extends BaseQuery {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "状态：0-禁用 1-正常")
    private String status;
}
```

**使用方式：**

```java
// Controller
@PostMapping("/page")
public Result<PageBean<UserVO>> page(@RequestBody PageParam<UserQuery> param) {
    PageBean<UserVO> result = userService.queryPage(param);
    return Result.success(result);
}

// 构建分页结果
PageBean<UserVO> pageBean = PageBean.of(list, total, param);
```

### 4. Result 返回类

支持多种返回形式：

```java
// 成功返回
Result.success()                           // 无数据
Result.success(data)                       // 有数据
Result.success("自定义消息", data)          // 自定义消息

// 失败返回
Result.fail()                              // 默认业务错误
Result.fail("错误消息")                     // 自定义消息
Result.fail(400, "参数错误")                // 自定义状态码
Result.fail(ResultCode.UNAUTHORIZED)       // 枚举状态码
Result.fail(ResultCode.LOGIN_ERROR, "账号或密码错误")  // 枚举+自定义消息

// 枚举返回
Result.of(ResultCode.SUCCESS, data)
Result.of(ResultCode.NOT_FOUND)

// 链式调用
Result.success(data).message("操作成功")
```

### 5. ResultCode 状态码枚举

| 状态码 | 枚举值 | 说明 |
|--------|--------|------|
| 200 | SUCCESS | 操作成功 |
| 400 | BAD_REQUEST | 请求参数错误 |
| 401 | UNAUTHORIZED | 未授权，请登录 |
| 403 | FORBIDDEN | 没有权限访问 |
| 404 | NOT_FOUND | 资源不存在 |
| 500 | INTERNAL_ERROR | 服务器内部错误 |
| 503 | SERVICE_UNAVAILABLE | 服务暂不可用 |
| 600 | BUSINESS_ERROR | 业务处理失败 |
| 601 | DATA_EXISTS | 数据已存在 |
| 602 | DATA_NOT_EXISTS | 数据不存在 |
| 603 | LOGIN_ERROR | 用户名或密码错误 |
| 604 | ACCOUNT_DISABLED | 账号已被禁用 |
| 605 | TOKEN_EXPIRED | Token已过期 |
| 606 | USERNAME_EXISTS | 用户名已存在 |

### 6. ID 生成

使用 8 位雪花算法，通过 MyBatis-Plus 自定义 ID 生成器：

```java
@TableId(type = IdType.ASSIGN_ID)
private Long id;
```

### 7. 公共基础类

前后端统一的公共类，确保接口对接一致性：

#### 7.1 分页请求参数 PageParam

| 字段 | 类型 | 说明 | 默认值 |
|------|------|------|--------|
| pageNum | int | 当前页码（从1开始） | 1 |
| pageSize | int | 每页条数（最大200） | 10 |
| sortField | String | 排序字段 | - |
| sortDirection | SortDirection | 排序方向 ASC/DESC | DESC |
| query | T extends BaseQuery | 业务查询条件 | - |

#### 7.2 分页返回结果 PageBean

| 字段 | 类型 | 说明 |
|------|------|------|
| total | long | 总记录数 |
| list | List\<T\> | 当前页数据 |
| pageNum | int | 当前页码 |
| pageSize | int | 每页条数 |
| pages | int | 总页数 |

#### 7.3 基础查询类 BaseQuery

| 字段 | 类型 | 说明 |
|------|------|------|
| keyword | String | 关键词模糊搜索 |
| createTime | String | 创建时间 |
| updateTime | String | 更新时间 |

#### 7.4 使用示例

**前端：**

```typescript
import type { PageParam, PageBean, BaseQuery, UserInfo } from '@/api/types'

// 定义业务查询类型
interface UserQuery extends BaseQuery {
  username?: string
  status?: string
}

// 分页查询
const param: PageParam<UserQuery> = {
  pageNum: 1,
  pageSize: 10,
  sortField: 'createTime',
  sortDirection: 'desc',
  query: { username: 'admin', status: '1' }
}
const result: PageBean<UserInfo> = await userApi.getUserList(param)
```

**后端：**

```java
@PostMapping("/page")
public Result<PageBean<UserInfoVO>> page(@RequestBody PageParam<UserQuery> param) {
    PageBean<UserInfoVO> result = userService.queryPage(param);
    return Result.success(result);
}

// 使用 MyBatis-Plus 分页
Page<User> page = new Page<>(param.getPageNum(), param.getPageSize());
userMapper.selectPage(page, wrapper);
return PageBean.of(page.getRecords(), page.getTotal(), param);
```

