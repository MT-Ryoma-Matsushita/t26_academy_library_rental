package jp.co.metateam.library.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jp.co.metateam.library.model.RentalManage;

public interface RentalManageRepository
        //このEntityを見ることでテーブル・カラムを理解する
        extends JpaRepository<RentalManage, Long> {

    @Query(value = """
            SELECT COUNT(*)
            FROM rental_manage
            WHERE stock_id = ?1  
            AND lending_start_at <= ?3
            AND return_due_at >= ?2
            AND status IN (0,1)
            """,
            nativeQuery = true)
    int countOverlapRental(
            String stockId,
            LocalDate rentalOn,
            LocalDate returnOn);
}
