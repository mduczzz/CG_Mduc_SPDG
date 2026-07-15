package com.codegym.repository;

import com.codegym.model.SanPham;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Long> {

    @Query("SELECT s FROM SanPham s WHERE " +
            "(:name IS NULL OR s.name LIKE %:name%) AND " +
            "(:price IS NULL OR s.price >= :price) AND " +
            "(:loaiSpId IS NULL OR s.loaiSanPham.id = :loaiSpId)")
    Page<SanPham> searchProducts(@Param("name") String name,
                                 @Param("price") Double price,
                                 @Param("loaiSpId") Long loaiSpId,
                                 Pageable pageable);
}