package com.music.musicdemob.config;

import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.music.musicdemob.util.SnowflakeIdGenerator;
import org.springframework.stereotype.Component;

/**
 * 自定义ID生成器（8位雪花算法）
 */
@Component
public class CustomIdGenerator implements IdentifierGenerator {

    @Override
    public Number nextId(Object entity) {
        return SnowflakeIdGenerator.getInstance().nextId();
    }
}
