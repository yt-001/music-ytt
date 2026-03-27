import http from '../utils/http'
import type {
  UserInfo,
  LoginParams,
  LoginResult,
  RegisterParams,
  UserUpdateParams
} from '../types'

/** API 路径前缀 */
const API_PREFIX = '/user'

const userApi = {
  /** 用户登录 */
  login(params: LoginParams): Promise<LoginResult> {
    return http.post<LoginResult>(`${API_PREFIX}/login`, params)
  },

  /** 用户注册 */
  register(params: RegisterParams): Promise<void> {
    return http.post(`${API_PREFIX}/register`, params)
  },

  /** 用户退出登录 */
  logout(): Promise<void> {
    return http.post(`${API_PREFIX}/logout`)
  },

  /** 获取当前用户信息 */
  getUserInfo(): Promise<UserInfo> {
    return http.get<UserInfo>(`${API_PREFIX}/info`)
  },

  /** 更新用户信息 */
  updateUserInfo(params: UserUpdateParams): Promise<void> {
    return http.put(`${API_PREFIX}/info`, params)
  },

  /** 更新用户头像 */
  updateAvatar(file: File, onProgress?: (percent: number) => void): Promise<string> {
    return http.upload<string>(`${API_PREFIX}/avatar`, file, onProgress)
  },

  /** 修改密码 */
  updatePassword(oldPassword: string, newPassword: string): Promise<void> {
    return http.put(`${API_PREFIX}/password`, { oldPassword, newPassword })
  },

  /** 检查用户名是否存在 */
  checkUsername(username: string): Promise<boolean> {
    return http.get<boolean>(`${API_PREFIX}/check-username`, { username })
  }
}

export default userApi
