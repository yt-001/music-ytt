package com.music.musicdemob.common.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 分页返回数据
 */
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

    /**
     * 快速构造
     */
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
