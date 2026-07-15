package com.codegym.service.impl;

import com.codegym.model.LoaiSanPham;
import com.codegym.model.SanPham;
import com.codegym.repository.LoaiSanPhamRepository;
import com.codegym.repository.SanPhamRepository;
import com.codegym.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SanPhamServiceImpl implements SanPhamService {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    private LoaiSanPhamRepository loaiSanPhamRepository;

    @Override
    public Page<SanPham> findAll(Pageable pageable) { return sanPhamRepository.findAll(pageable); }

    @Override
    public Page<SanPham> search(String name, Double price, Long loaiSpId, Pageable pageable) {
        String searchName = (name == null || name.trim().isEmpty()) ? null : name.trim();
        Long searchLoaiId = (loaiSpId == null || loaiSpId == 0) ? null : loaiSpId;
        return sanPhamRepository.searchProducts(searchName, price, searchLoaiId, pageable);
    }

    @Override
    public List<LoaiSanPham> findAllCategories() { return loaiSanPhamRepository.findAll(); }

    @Override
    public void save(SanPham sanPham) { sanPhamRepository.save(sanPham); }

    @Override
    public void deleteByIds(List<Long> ids) { sanPhamRepository.deleteAllById(ids); }

    @Override
    public List<SanPham> findAllByIds(List<Long> ids) { return sanPhamRepository.findAllById(ids); }
}