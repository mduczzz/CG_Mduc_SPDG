package com.codegym.service;

import com.codegym.model.LoaiSanPham;
import com.codegym.model.SanPham;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface SanPhamService {
    Page<SanPham> findAll(Pageable pageable);
    Page<SanPham> search(String name, Double price, Long loaiSpId, Pageable pageable);
    List<LoaiSanPham> findAllCategories();
    void save(SanPham sanPham);
    void deleteByIds(List<Long> ids);
    List<SanPham> findAllByIds(List<Long> ids);
}