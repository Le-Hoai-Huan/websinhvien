package com.example.lehoaihuan.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.lehoaihuan.entity.Lop;
import com.example.lehoaihuan.repository.ILopRepository;

@Service
public class LopService {
    @Autowired
    private ILopRepository lopRepository;

    public Page<Lop> getAllLop(Pageable pageable) {
        return lopRepository.findAll(pageable);
    }

    public List<Lop> getAllLop() {
        return lopRepository.findAll();
    }

    public Lop getLopById(Integer maLop) {
        return lopRepository.findById(maLop).orElse(null);
    }

    public Lop addLop(Lop lop) {
        return lopRepository.save(lop);
    }

    public void deleteLop(Integer maLop) {
        lopRepository.deleteById(maLop);
    }

    public void updateLop(Lop lop) {
        lopRepository.save(lop);
    }

    public Page<Lop> searchLop(String keyword, Pageable pageable) {
        List<Lop> searchResults = lopRepository.searchLop(keyword);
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

