package com.example.lehoaihuan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.lehoaihuan.entity.MonHoc;

@Repository
public interface IMonHocRepository extends JpaRepository<MonHoc, String> {
    @Query("SELECT mh FROM MonHoc mh WHERE mh.tenMonHoc LIKE %:keyword% OR mh.maMon LIKE %:keyword%")
    List<MonHoc> searchMonHoc(@Param("keyword") String keyword);
}
