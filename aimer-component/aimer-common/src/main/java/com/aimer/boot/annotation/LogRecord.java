package com.aimer.boot.annotation;

import java.lang.annotation.*;

/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 13:45
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogRecord {

    /**
     * 操作描述
     */
    String des() default "";

    /**
     * 操作类型
     */
    OperationType type() default OperationType.OTHER;

    /**
     * 操作模块
     */
    String module() default "";

    /**
     * 是否记录请求参数
     */
    boolean recordParams() default true;

    /**
     * 是否记录异常信息
     */
    boolean recordException() default false;

    /**
     * 操作类型枚举
     */
    enum OperationType {
        /**
         * 查询操作
         */
        SELECT("查询"),

        /**
         * 新增操作
         */
        INSERT("新增"),

        /**
         * 更新操作
         */
        UPDATE("更新"),

        /**
         * 删除操作
         */
        DELETE("删除"),

        /**
         * 登录操作
         */
        LOGIN("登录"),

        /**
         * 登出操作
         */
        LOGOUT("登出"),

        /**
         * 其他操作
         */
        OTHER("其他");

        private final String description;

        OperationType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
