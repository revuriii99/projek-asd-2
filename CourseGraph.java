public class CourseGraph {
    private CustomLinkedList<MataKuliah> daftarMK;

    public CourseGraph() {
        this.daftarMK = new CustomLinkedList<>();
    }

    public void tambahMataKuliah(MataKuliah mk) {
        if (cariMataKuliah(mk.getKode()) == null) {
            daftarMK.add(mk);
        }
    }

    public MataKuliah cariMataKuliah(String kode) {
        for (int i = 0; i < daftarMK.size(); i++) {
            MataKuliah mk = daftarMK.get(i);
            if (mk.getKode().equalsIgnoreCase(kode.trim())) {
                return mk;
            }
        }
        return null;
    }

    public void tambahRelasiPrasyarat(String kodePrasyarat, String kodeTujuan) {
        MataKuliah mkPrasyarat = cariMataKuliah(kodePrasyarat);
        MataKuliah mkTujuan = cariMataKuliah(kodeTujuan);

        if (mkPrasyarat != null && mkTujuan != null) {
            mkTujuan.tambahPrasyarat(mkPrasyarat);
        }
    }
}