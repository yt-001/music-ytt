# 项目代码规范

## 项目结构

本项目为音乐平台，包含前端和后端两个子项目：
- `music-demo/` - 前端（Vue 3 + TypeScript）
- `music-demo-b/` - 后端（Spring Boot + MyBatis-Plus）

---

## 代码风格

### 前端规范

1. **类型定义**：使用 TypeScript interface，每个字段添加 JSDoc 注释
2. **文件命名**：小写 kebab-case，如 `user-info.ts`
3. **导出方式**：使用 `export interface`，统一在 `index.ts` 中导出

```typescript
/**
 * 用户信息
 */
export interface UserInfo {
  /** 用户ID */
  id: number
  /** 用户名 */
  username: string
}
```

### 后端规范

1. **类设计**：使用 Lombok 注解（`@Getter`、`@Setter`、`@NoArgsConstructor`、`@AllArgsConstructor`、`@ToString`）
2. **序列化**：实现 `Serializable`，添加 `serialVersionUID`
3. **API 文档**：使用 Swagger 注解 `@Schema(description = "xxx")`
4. **注释风格**：字段使用 `/** 注释 */` 格式

```java
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "用户信息")
public class UserInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    @Schema(description = "用户ID")
    private Long id;
}
```

---

## 分页与查询设计

详见 [page-query.md](page-query.md)
