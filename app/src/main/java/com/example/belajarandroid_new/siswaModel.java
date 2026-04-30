package com.example.belajarandroid_new;

public class siswaModel {
    public String nama;
    public String absen;
    public String alamat;
    public int imageUrl;
    public String detail;

    public siswaModel(String nama, String absen, String alamat, int imageUrl, String detail){
        this.nama=nama;
        this.absen=absen;
        this.alamat=alamat;
        this.imageUrl=imageUrl;
        this.detail=detail;
    }

    public String getNama() {
        return nama;
    }

    public String getAbsen() {
        return absen;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getImageUrl() {
        return imageUrl;
    }

    public String getDetail() {
        return detail;
    }
}
