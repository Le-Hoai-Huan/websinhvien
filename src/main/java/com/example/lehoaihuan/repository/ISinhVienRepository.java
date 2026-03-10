package com.example.lehoaihuan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.lehoaihuan.entity.SinhVien;

@Repository
public interface ISinhVienRepository extends JpaRepository<SinhVien, String> {
    @Query("SELECT sv FROM SinhVien sv WHERE sv.hoTen LIKE %:keyword% OR sv.mssv LIKE %:keyword% OR sv.email LIKE %:keyword%")
    List<SinhVien> searchSinhVien(@Param("keyword") String keyword);
}
