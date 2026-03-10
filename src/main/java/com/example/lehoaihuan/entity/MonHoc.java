package com.example.lehoaihuan.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
@Entity(name = "MonHoc")
@Table(name = "MonHoc")
public class MonHoc {

    @Id
    @Column(name = "MaMon")
    @Size(min = 1,max = 10,message = "Mã môn học phải từ 1 đến 10 ký tự")
    private String maMon;

    @Column(name = "TenMonHoc", length = 50)
    @Size(min = 5,max = 50,message = "Tên môn học phải đủ từ 5 đến 50 kí tự")
    private String tenMonHoc;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "SinhVien_MonHoc",
            joinColumns = {@JoinColumn(name = "MaMon")},
            inverseJoinColumns = {@JoinColumn(name = "MSSV")}
    )
    private Set<SinhVien> sinhViens;

}
