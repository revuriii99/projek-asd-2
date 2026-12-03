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

    // Penelusuran Post-Order DFS untuk mengumpulkan seluruh rantai prasyarat yang belum lulus
    private void kumpulkanPrasyaratBelumLulus(
            MataKuliah mk,
            CustomLinkedList<String> sudahLulus,
            CustomLinkedList<String> visited,
            CustomLinkedList<String> hasilBelumLulus) {

        CustomLinkedList<MataKuliah> prasyaratList = mk.getDaftarPrasyarat();
        for (int i = 0; i < prasyaratList.size(); i++) {
            MataKuliah p = prasyaratList.get(i);
            String kodeP = p.getKode();

            if (!sudahLulus.contains(kodeP) && !visited.contains(kodeP)) {
                visited.add(kodeP);
                // Telusuri prasyarat dari p terlebih dahulu (ancestor dulu, baru prasyarat langsung)
                kumpulkanPrasyaratBelumLulus(p, sudahLulus, visited, hasilBelumLulus);
                hasilBelumLulus.add(kodeP);
            }
        }
    }

    private boolean sesuaiSemester(String periodeMK, String semesterBerikutnya) {
        return periodeMK.equalsIgnoreCase(semesterBerikutnya)
                || periodeMK.equalsIgnoreCase("Keduanya");
    }

    public void tampilkanRekomendasi(String semesterBerikutnya, CustomLinkedList<String> sudahLulus) {
        CustomLinkedList<MataKuliah> bisaDiambil = new CustomLinkedList<>();
        CustomLinkedList<String> belumBisaDiambil = new CustomLinkedList<>();

        for (int i = 0; i < daftarMK.size(); i++) {
            MataKuliah mk = daftarMK.get(i);

            // Lewati MK yang sudah lulus
            if (sudahLulus.contains(mk.getKode())) {
                continue;
            }

            // Hanya evaluasi MK yang ditawarkan di semester berikutnya
            if (!sesuaiSemester(mk.getPeriode(), semesterBerikutnya)) {
                continue;
            }

            CustomLinkedList<String> visited = new CustomLinkedList<>();
            CustomLinkedList<String> missingPrasyarat = new CustomLinkedList<>();
            kumpulkanPrasyaratBelumLulus(mk, sudahLulus, visited, missingPrasyarat);

            if (missingPrasyarat.isEmpty()) {
                bisaDiambil.add(mk);
            } else {
                StringBuilder alasan = new StringBuilder();
                alasan.append(mk.getKode()).append(": belum lulus ");
                for (int j = 0; j < missingPrasyarat.size(); j++) {
                    alasan.append(missingPrasyarat.get(j));
                    if (j < missingPrasyarat.size() - 1) {
                        alasan.append(", ");
                    }
                }
                belumBisaDiambil.add(alasan.toString());
            }
        }

        System.out.println("Daftar MK yang bisa diambil:");
        if (bisaDiambil.isEmpty()) {
            System.out.println("- Tidak ada mata kuliah yang dapat diambil.");
        } else {
            for (int i = 0; i < bisaDiambil.size(); i++) {
                MataKuliah mk = bisaDiambil.get(i);
                System.out.printf("%d. %-6s %-45s %d SKS%n",
                        (i + 1), mk.getKode(), mk.getNama(), mk.getSks());
            }
        }

        System.out.println("\nDaftar MK yang belum bisa diambil semester depan:");
        if (belumBisaDiambil.isEmpty()) {
            System.out.println("- Tidak ada (semua MK yang ditawarkan sudah memenuhi prasyarat).");
        } else {
            for (int i = 0; i < belumBisaDiambil.size(); i++) {
                System.out.println(belumBisaDiambil.get(i));
            }
        }
    }
}