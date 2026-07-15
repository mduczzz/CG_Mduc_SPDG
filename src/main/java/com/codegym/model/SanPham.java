package com.codegym.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "san_pham")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 5, max = 50, message = "Tên sản phẩm phải từ 5 đến 50 ký tự")
    private String name;

    @NotNull(message = "Giá bắt đầu không được để trống")
    @Min(value = 100000, message = "Giá bắt đầu thấp nhất phải là 100.000 VND")
    private Double price;

    @NotBlank(message = "Trạng thái không được để trống")
    private String status = "Chờ duyệt";

    @ManyToOne
    @JoinColumn(name = "id_loai_sp", nullable = false)
    @NotNull(message = "Vui lòng chọn loại sản phẩm")
    private LoaiSanPham loaiSanPham;

    public SanPham() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LoaiSanPham getLoaiSanPham() { return loaiSanPham; }
    public void setLoaiSanPham(LoaiSanPham loaiSanPham) { this.loaiSanPham = loaiSanPham; }
}