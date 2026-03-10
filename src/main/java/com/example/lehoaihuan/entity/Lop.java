package com.example.lehoaihuan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
@Entity(name = "Lop")
@Table (name = "Lop")
public class Lop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaLop")
    private Integer maLop ;

    @Size(min = 1, max = 7,message = "Tên lớp phải từ 1 đén 7 kí tự")
    @NotNull(message = "Tên lớp không để trống ")
    @Column(name = "TenLop")
    private String tenLop;

    @OneToMany(mappedBy = "lop", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<SinhVien> sinhViens ;

}
