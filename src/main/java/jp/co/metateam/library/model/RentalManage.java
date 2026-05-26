package jp.co.metateam.library.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rental_manage")
public class RentalManage {

    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "stock_id", nullable = false)
    private String stockId; //Javaで扱うため

    @Column(name = "employee_id", nullable = false)
    private String employeeId;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "lending_start_at", nullable = false)
    private LocalDateTime lendingStartAt;

    @Column(name = "return_due_at", nullable = false)
    private LocalDateTime returnDueAt;

    public Long getId() {
        return id;
    }

    public String getStockId() {
        return stockId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public Integer getStatus() {
        return status;
    }

    public LocalDateTime getLendingStartAt() {
        return lendingStartAt;
    }

    public LocalDateTime getReturnDueAt() {
        return returnDueAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setLendingStartAt(LocalDateTime lendingStartAt) {
        this.lendingStartAt = lendingStartAt;
    }

    public void setReturnDueAt(LocalDateTime returnDueAt) {
        this.returnDueAt = returnDueAt;
    }
}