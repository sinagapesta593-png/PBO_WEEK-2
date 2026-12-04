/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.exception;

/**
 *
 * @author ADVAN
 */

public class ToysRentException extends Exception {
    // Kode unik error untuk memudahkan identifikasi jenis pelanggaran aturan bisnis
    private final String kodeError;

    public ToysRentException(String kodeError, String message) {
        super(message);
        this.kodeError = kodeError;
    }

    public String getKodeError() {
        return kodeError;
    }
}