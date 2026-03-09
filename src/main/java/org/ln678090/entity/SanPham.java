package org.ln678090.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SanPham {
    private String ma;
    private String ten;
    private int namBaoHanh;
    private float gia;
    private int soLuong;
    private String danhMuc;
}
//Tạo class SanPham gồm các thuộc tính ma - String , ten - String ,
//namBaoHanh - int, gia - float, soLuong - int, danhMuc - String