package com.sky.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.sky.context.BaseContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 公共字段自动填充，由Spring容器管理
 */
@Component
@Slf4j
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入时填充 createTime、updateTime、createUser、updateUser
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("开始进行公共字段自动填充[insert]...");
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        Long currentId = BaseContext.getCurrentId();
        if (currentId != null) {
            this.strictInsertFill(metaObject, "createUser", Long.class, currentId);
            this.strictInsertFill(metaObject, "updateUser", Long.class, currentId);
        }
    }

    /**
     * 更新时填充 updateTime、updateUser
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("开始进行公共字段自动填充[update]...");
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
        Long currentId = BaseContext.getCurrentId();
        if (currentId != null) {
            this.strictUpdateFill(metaObject, "updateUser", Long.class, currentId);
        }
    }
}
