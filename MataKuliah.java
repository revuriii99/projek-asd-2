public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String periode; 
    private CustomLinkedList<MataKuliah> daftarPrasyarat;

    public MataKuliah(String kode, String nama, int sks, int semester, String periode) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.periode = periode;
        this.daftarPrasyarat = new CustomLinkedList<>();
    }

    public void tambahPrasyarat(MataKuliah prasyarat) {
        if (!daftarPrasyarat.contains(prasyarat)) {
            daftarPrasyarat.add(prasyarat);
        }
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getPeriode() {
        return periode;
    }

    public CustomLinkedList<MataKuliah> getDaftarPrasyarat() {
        return daftarPrasyarat;
    }
}