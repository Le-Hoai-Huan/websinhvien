package com.example.lehoaihuan.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.lehoaihuan.entity.MonHoc;
import com.example.lehoaihuan.repository.IMonHocRepository;

@Service
public class MonHocService {

    @Autowired
    private IMonHocRepository monHocRepository;

    public Page<MonHoc> getAllMonHoc(Pageable pageable) {
        return monHocRepository.findAll(pageable);
    }

    public List<MonHoc> getAllMonHoc() {
        return monHocRepository.findAll();
    }

    public MonHoc getMonHocById(String maMon) {
        return monHocRepository.findById(maMon).orElse(null);
    }

    public MonHoc addMonHoc(MonHoc monHoc) {
        return monHocRepository.save(monHoc);
    }

    public void updateMonHoc(MonHoc monHoc) {
        monHocRepository.save(monHoc);
    }

    public void deleteMonHoc(String maMon) {
        monHocRepository.deleteById(maMon);
    }

    public Page<MonHoc> searchMonHoc(String keyword, Pageable pageable) {
        List<MonHoc> searchResults = monHocRepository.searchMonHoc(keyword);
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

