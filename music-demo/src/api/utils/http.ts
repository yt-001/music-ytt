import axios, {
  type AxiosInstance,
  type AxiosRequestConfig,
  type AxiosResponse,
  type InternalAxiosRequestConfig
} from 'axios'
import type { ApiResponse } from '../types'

/** 请求配置 */
const config: AxiosRequestConfig = {
  baseURL: import.meta.env.VITE_API_BASE_URL || '/api',
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json;charset=UTF-8'
  }
}

/** 创建 axios 实例 */
const service: AxiosInstance = axios.create(config)

/** 请求拦截器 */
service.interceptors.request.use(
  (config: InternalAxiosRequestConfig) => {
    // 从 localStorage 获取 token
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

/** 响应拦截器 */
service.interceptors.response.use(
  (response: AxiosResponse<ApiResponse>) => {
    const { data } = response

    // 根据业务状态码处理
    if (data.code === 200) {
      return data.data
    }

    // 处理业务错误
    handleBusinessError(data.code, data.message)
    return Promise.reject(new Error(data.message))
  },
  (error) => {
    // 处理 HTTP 错误
    handleHttpError(error)
    return Promise.reject(error)
  }
)

/** 处理业务错误 */
function handleBusinessError(code: number, message: string): void {
  switch (code) {
    case 401:
      // 未授权，跳转登录
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      window.location.href = '/login'
      break
    case 403:
      console.error('没有权限访问')
      break
    case 500:
      console.error('服务器内部错误')
      break
    default:
      console.error(`业务错误: ${code} - ${message}`)
  }
}

/** 处理 HTTP 错误 */
function handleHttpError(error: any): void {
  if (error.response) {
    const status = error.response.status
    switch (status) {
      case 400:
        console.error('请求参数错误')
        break
      case 401:
        console.error('未授权，请登录')
        break
      case 403:
        console.error('拒绝访问')
        break
      case 404:
        console.error('请求地址不存在')
        break
      case 500:
        console.error('服务器内部错误')
        break
      default:
        console.error(`HTTP错误: ${status}`)
    }
  } else if (error.message.includes('timeout')) {
    console.error('请求超时')
  } else {
    console.error('网络错误，请检查网络连接')
  }
}

/** 通用请求方法封装 */
const http = {
  /** GET 请求 */
  get<T = any>(url: string, params?: object): Promise<T> {
    return service.get(url, { params })
  },

  /** POST 请求 */
  post<T = any>(url: string, data?: object): Promise<T> {
    return service.post(url, data)
  },

  /** PUT 请求 */
  put<T = any>(url: string, data?: object): Promise<T> {
    return service.put(url, data)
  },

  /** DELETE 请求 */
  delete<T = any>(url: string, params?: object): Promise<T> {
    return service.delete(url, { params })
  },

  /** 上传文件 */
  upload<T = any>(url: string, file: File, onProgress?: (percent: number) => void): Promise<T> {
    const formData = new FormData()
    formData.append('file', file)

    return service.post(url, formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      },
      onUploadProgress: (progressEvent) => {
        if (progressEvent.total && onProgress) {
          const percent = Math.round((progressEvent.loaded * 100) / progressEvent.total)
          onProgress(percent)
        }
      }
    })
  }
}

export default http
