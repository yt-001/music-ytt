/**
 * 统一返回类型
 */
export interface ApiResponse<T = any> {
  /** 状态码 */
  code: number
  /** 返回消息 */
  message: string
  /** 返回数据 */
  data: T
}

/**
 * 排序方向
 */
export type SortDirection = 'asc' | 'desc'

/**
 * 通用查询父类，所有业务查询对象继承它
 */
export interface BaseQuery {
  /** 关键字模糊搜索 */
  keyword?: string
  /** 创建时间，格式：yyyy-MM-dd */
  createTime?: string
  /** 更新时间 */
  updateTime?: string
}

/**
 * 分页查询基础类（泛型）
 * @template T 查询条件类型，必须继承 BaseQuery
 */
export interface PageParam<T extends BaseQuery = BaseQuery> {
  /** 当前页码（从1开始） */
  pageNum: number
  /** 每页条数（默认10，最大200） */
  pageSize: number
  /** 排序字段 */
  sortField?: string
  /** 排序方向：asc-升序 desc-降序 */
  sortDirection?: SortDirection
  /** 业务查询条件 */
  query?: T
}

/**
 * 分页返回数据
 */
export interface PageBean<T> {
  /** 数据列表 */
  list: T[]
  /** 总记录数 */
  total: number
  /** 当前页码 */
  pageNum: number
  /** 每页条数 */
  pageSize: number
  /** 总页数 */
  pages: number
}

/**
 * 分页查询参数默认值
 */
export const DEFAULT_PAGE_NUM = 1
export const DEFAULT_PAGE_SIZE = 10
export const MAX_PAGE_SIZE = 200
export const DEFAULT_SORT_DIRECTION: SortDirection = 'desc'

/**
 * 创建默认分页参数
 */
export function createPageParam<T extends BaseQuery>(
  overrides?: Partial<PageParam<T>>
): PageParam<T> {
  return {
    pageNum: DEFAULT_PAGE_NUM,
    pageSize: DEFAULT_PAGE_SIZE,
    sortDirection: DEFAULT_SORT_DIRECTION,
    ...overrides,
  }
}

/**
 * 创建分页结果
 */
export function createPageBean<T>(
  list: T[],
  total: number,
  param: PageParam
): PageBean<T> {
  return {
    list,
    total,
    pageNum: param.pageNum,
    pageSize: param.pageSize,
    pages: Math.ceil(total / param.pageSize),
  }
}

/**
 * 校验并修正分页参数
 */
export function normalizePageParam<T extends BaseQuery>(
  param: Partial<PageParam<T>>
): PageParam<T> {
  const pageNum = Math.max(1, param.pageNum ?? DEFAULT_PAGE_NUM)
  const pageSize = Math.min(
    MAX_PAGE_SIZE,
    Math.max(1, param.pageSize ?? DEFAULT_PAGE_SIZE)
  )
  return {
    pageNum,
    pageSize,
    sortField: param.sortField,
    sortDirection: param.sortDirection ?? DEFAULT_SORT_DIRECTION,
    query: param.query,
  }
}

/** @deprecated 使用 PageParam 代替 */
export type PageQuery<T = any> = PageParam<T & BaseQuery>

/** @deprecated 使用 PageBean 代替 */
export type PageResult<T> = PageBean<T>
