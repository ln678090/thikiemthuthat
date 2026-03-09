package org.ln678090.service;

import org.ln678090.entity.SanPham;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> sanPhams = new ArrayList<>();
    public List<SanPham> getSanPhams() {
        return sanPhams;
    }
    public  SanPham addSanPham(SanPham sanPham){
        sanPhams.add(sanPham);
        return sanPham;
    }
    public  SanPham getSanPham(String ma){
        for (SanPham sanPham : sanPhams) if (sanPham.getMa().equals(ma)) return sanPham;
       throw new IllegalArgumentException("San Pham not found");

    }
}
