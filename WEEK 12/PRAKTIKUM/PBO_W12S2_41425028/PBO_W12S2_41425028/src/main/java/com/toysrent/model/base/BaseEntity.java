/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.base;

/**
 *
 * @author ADVAN
 */
import java.time.LocalDateTime;
public abstract class BaseEntity {
    protected final String id;
    protected final LocalDateTime createdAt;

    protected BaseEntity(String id) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Metode abstrak yang wajib diimplementasikan subclass untuk ringkasan entitas.
     */
    public abstract String getSummary();
}
