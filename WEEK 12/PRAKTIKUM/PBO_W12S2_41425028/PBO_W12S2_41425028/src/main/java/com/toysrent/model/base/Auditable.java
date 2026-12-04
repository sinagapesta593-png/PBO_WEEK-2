/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.toysrent.model.base;

/**
 *
 * @author ADVAN
 */
public interface Auditable {
    void runAuditChecklist();
    String getAuditSummary();
    
}
