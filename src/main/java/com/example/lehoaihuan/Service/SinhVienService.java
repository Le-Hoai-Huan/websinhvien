package com.example.lehoaihuan.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.lehoaihuan.entity.SinhVien;
import com.example.lehoaihuan.repository.ISinhVienRepository;

@Service
public class SinhVienService {

    @Autowired
    private ISinhVienRepository sinhVienRepository;

    public Page<SinhVien> getAllSinhVien(Pageable pageable) {
        return sinhVienRepository.findAll(pageable);
    }

    public List<SinhVien> getAllSinhVien() {
        return sinhVienRepository.findAll();
    }

    public SinhVien getSinhVienById(String mssv) {
        return sinhVienRepository.findById(mssv).orElse(null);
    }

    public SinhVien addSinhVien(SinhVien sinhVien) {
        return sinhVienRepository.save(sinhVien);
    }

    public void updateSinhVien(SinhVien sinhVien) {
        sinhVienRepository.save(sinhVien);
    }

    public void deleteSinhVien(String mssv) {
        sinhVienRepository.deleteById(mssv);
    }

    public Page<SinhVien> searchSinhVien(String keyword, Pageable pageable) {
        List<SinhVien> searchResults = sinhVienRepository.searchSinhVien(keyword);
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), searchResults.size());
        
        if (start > searchResults.size()) {
            return Page.empty(pageable);
        }
        
        return new org.springframework.data.domain.PageImpl<>(
            searchResults.subList(start, end),
            pageable,
            searchResults.size()
        );
    }
}
