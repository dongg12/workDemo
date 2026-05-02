package cn.wd.entity;

import lombok.Data;

@Data
public class Monitor {
    /**
     * 应用名称
     */
    private String applicationName;

    /**
     * cpu
     */
    private Integer cpu;

    /**
     * 内存
     */
    private Integer memory;
}
