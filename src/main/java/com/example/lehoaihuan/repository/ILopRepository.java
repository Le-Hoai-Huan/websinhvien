package com.example.lehoaihuan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.lehoaihuan.entity.Lop;

@Repository
public interface ILopRepository extends JpaRepository<Lop, Integer> {
    @Query("SELECT l FROM Lop l WHERE l.tenLop LIKE %:keyword%")
    List<Lop> searchLop(@Param("keyword") String keyword);
}
