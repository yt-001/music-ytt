package com.music.musicdemob.common.base;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分页请求参数
 */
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

    /**
     * 添加最大限制检查
     */
    public void setPageSize(int pageSize) {
        this.pageSize = Math.min(pageSize, 201);
    }
}
