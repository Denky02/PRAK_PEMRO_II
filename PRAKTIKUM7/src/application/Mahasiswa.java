package application;

public class Mahasiswa {

    private int idMahasiswa;
    private String nama;
    private String nim;

    public Mahasiswa(int idMahasiswa, String nama, String nim) {
        this.idMahasiswa = idMahasiswa;
        this.nama = nama;
        this.nim = nim;
    }

    public int getIdMahasiswa() {
        return idMahasiswa;
    }

    public void setIdMahasiswa(int idMahasiswa) {
        this.idMahasiswa = idMahasiswa;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }
}