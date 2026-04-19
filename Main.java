import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<NilaiMahasiswa> daftarMahasiswa = new ArrayList<>();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n--- Input Mahasiswa ke-" + (i + 1) + " ---");
            System.out.print("NIM   : ");
            String nim = sc.nextLine();

            System.out.print("Nama  : ");
            String nama = sc.nextLine();

            int nilai = -1;
            while (true) {
                System.out.print("Nilai : ");
                nilai = sc.nextInt();
                sc.nextLine();
                if (nilai < 0 || nilai > 100) {
                    System.out.println("Input nilai anda salah! Masukkan nilai antara 0 - 100.");
                } else {
                    break;
                }
            }

            NilaiMahasiswa mhs = new NilaiMahasiswa(nim, nama, nilai);
            daftarMahasiswa.add(mhs);
        }

        System.out.println("\n========================================");
        System.out.println("        DATA NILAI MAHASISWA            ");
        System.out.println("========================================");

        for (NilaiMahasiswa mhs : daftarMahasiswa) {
            mhs.tampilkan();
        }

        ArrayList<String> lulusList      = new ArrayList<>();
        ArrayList<String> tidakLulusList = new ArrayList<>();
        ArrayList<String> gradeA         = new ArrayList<>();
        ArrayList<String> gradeB         = new ArrayList<>();
        ArrayList<String> gradeC         = new ArrayList<>();
        ArrayList<String> gradeD         = new ArrayList<>();
        ArrayList<String> gradeE         = new ArrayList<>();
        int totalNilai = 0;

        for (NilaiMahasiswa mhs : daftarMahasiswa) {
            totalNilai += mhs.getNilai();
            if (mhs.isLulus()) lulusList.add(mhs.getNama());
            else tidakLulusList.add(mhs.getNama());

            switch (mhs.getGrade()) {
                case "A": gradeA.add(mhs.getNama()); break;
                case "B": gradeB.add(mhs.getNama()); break;
                case "C": gradeC.add(mhs.getNama()); break;
                case "D": gradeD.add(mhs.getNama()); break;
                case "E": gradeE.add(mhs.getNama()); break;
            }
        }

        double rata2 = (double) totalNilai / daftarMahasiswa.size();

        System.out.println("Jumlah Mahasiswa : " + daftarMahasiswa.size());
        System.out.println("Jumlah Mahasiswa yg Lulus : " + lulusList.size()
                + (lulusList.isEmpty() ? "" : " yaitu " + String.join(", ", lulusList)));
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + tidakLulusList.size()
                + (tidakLulusList.isEmpty() ? "" : " yaitu " + String.join(", ", tidakLulusList)));

        if (!gradeA.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai A = " + gradeA.size() + " yaitu " + String.join(", ", gradeA));
        if (!gradeB.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai B = " + gradeB.size() + " yaitu " + String.join(", ", gradeB));
        if (!gradeC.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai C = " + gradeC.size() + " yaitu " + String.join(", ", gradeC));
        if (!gradeD.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai D = " + gradeD.size() + " yaitu " + String.join(", ", gradeD));
        if (!gradeE.isEmpty()) System.out.println("Jumlah Mahasiswa dengan Nilai E = " + gradeE.size() + " yaitu " + String.join(", ", gradeE));

        StringBuilder formula = new StringBuilder();
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            formula.append(daftarMahasiswa.get(i).getNilai());
            if (i < daftarMahasiswa.size() - 1) formula.append("+");
        }
        System.out.printf("Rata-rata nilai mahasiswa adalah : %s / %d = %.2f%n",
                formula.toString(), daftarMahasiswa.size(), rata2);

        sc.close();
    }
}
