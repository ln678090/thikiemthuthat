package org.ln678090.service;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.ln678090.entity.SanPham;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
private SanPhamService sanPhamService;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getSanPhams() {
    }

    @Test
    void addSanPham1() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 1, "Dien Thoai");

       sanPhamService.addSanPham(sanPham);

               assertEquals(1, sanPhamService.getSanPhams().size());
               assertEquals(1, sanPhamService.getSanPham("SP01").getSoLuong());
    } @Test
    void addSanPham2() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 10, "Dien Thoai");

       sanPhamService.addSanPham(sanPham);

               assertEquals(1, sanPhamService.getSanPhams().size());
               assertEquals(10, sanPhamService.getSanPham("SP01").getSoLuong());
    } @Test
    void addSanPham3() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 14, "Dien Thoai");

       sanPhamService.addSanPham(sanPham);

               assertEquals(1, sanPhamService.getSanPhams().size());
               assertEquals(14, sanPhamService.getSanPham("SP01").getSoLuong());
    } @Test
    void addSanPham4() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 90, "Dien Thoai");

       sanPhamService.addSanPham(sanPham);

               assertEquals(1, sanPhamService.getSanPhams().size());
               assertEquals(90, sanPhamService.getSanPham("SP01").getSoLuong());
    } @Test
    void addSanPham5() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 100, "Dien Thoai");

       sanPhamService.addSanPham(sanPham);

               assertEquals(1, sanPhamService.getSanPhams().size());
               assertEquals(100, sanPhamService.getSanPham("SP01").getSoLuong());
    }
    @Test
    void addSanPhamvalidate() {
        SanPham sanPham = new SanPham("SP01", "Iphone 14", 2023, 15000000, 10, "Dien Thoai");
       sanPhamService.addSanPham(sanPham);
      String message = assertThrows(IllegalArgumentException.class, () -> {
sanPhamService.getSanPham("SP01wr34");
        }).getMessage();
        assertEquals("San Pham not found", message);

    }
}