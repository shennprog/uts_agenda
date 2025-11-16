package uts_agenda;

public class Agenda {

    private String tanggal;
    private String kegiatan;
    private String lokasi;

    public Agenda(String tanggal, String kegiatan, String lokasi) {
        this.tanggal = tanggal;
        this.kegiatan = kegiatan;
        this.lokasi = lokasi;
    }

    public String getTanggal() { return tanggal; }
    public String getKegiatan() { return kegiatan; }
    public String getLokasi() { return lokasi; }

    public void setTanggal(String t) { tanggal = t; }
    public void setKegiatan(String k) { kegiatan = k; }
    public void setLokasi(String l) { lokasi = l; }

    @Override
    public String toString() {
        return tanggal + " | " + kegiatan + " | " + lokasi;
    }
}
