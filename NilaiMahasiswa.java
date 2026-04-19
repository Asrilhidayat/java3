public class NilaiMahasiswa extends Mahasiswa {

    public NilaiMahasiswa(String nim, String nama, int nilai) {
        super(nim, nama, nilai);
    }

    public String getGrade() {
        if (nilai >= 80 && nilai <= 100) return "A";
        else if (nilai >= 70 && nilai <= 79) return "B";
        else if (nilai >= 60 && nilai <= 69) return "C";
        else if (nilai >= 50 && nilai <= 59) return "D";
        else if (nilai >= 0 && nilai < 50)   return "E";
        else return "INVALID";
    }

    public boolean isLulus() {
        String grade = getGrade();
        return grade.equals("A") || grade.equals("B") || grade.equals("C");
    }

    public void tampilkan() {
        System.out.println("NIM   : " + nim);
        System.out.println("Nama  : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Grade : " + getGrade());
        System.out.println("========================================");
    }
}