package com.example.loginp.entity.common;

import javax.persistence.*;
import java.time.LocalDateTime;

@MappedSuperclass
public class BaseEntity {

    @Column(name = "insert_time", updatable = false)
    private LocalDateTime insertTime;

    @Column(name = "insert_user", updatable = false)
    private String insertUser;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @Column(name = "update_user")
    private String updateUser;

    @Column(name = "delete_time")
    private LocalDateTime deleteTime;

    @Column(name = "delete_user")
    private String deleteUser;

    @PrePersist
    protected void onCreate(){
        this.insertTime = LocalDateTime.now();
        this.insertUser = "SYSTEM_IN";
    }

    @PreUpdate
    protected void onUpdate(){
        this.updateTime = LocalDateTime.now();
        this.updateUser = "SYSTEM_UP";
    }

    @PreRemove
    protected void onDelete(){
        this.deleteTime = LocalDateTime.now();
        this.deleteUser = "SYSTEM_DE";
    }

}
