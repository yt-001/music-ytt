/**
 * 用户相关类型定义
 */

/** 用户信息 */
export interface UserInfo {
  id: number
  username: string
  nickname: string
  avatar: string
  email: string
  phone: string
  gender: number
  birthday: string
  signature: string
  createTime: string
  updateTime: string
}

/** 登录请求参数 */
export interface LoginParams {
  username: string
  password: string
}

/** 登录返回数据 */
export interface LoginResult {
  token: string
  userInfo: UserInfo
}

/** 注册请求参数 */
export interface RegisterParams {
  username: string
  password: string
  email?: string
  phone?: string
}

/** 用户更新参数 */
export interface UserUpdateParams {
  nickname?: string
  avatar?: string
  email?: string
  phone?: string
  gender?: number
  birthday?: string
  signature?: string
}
