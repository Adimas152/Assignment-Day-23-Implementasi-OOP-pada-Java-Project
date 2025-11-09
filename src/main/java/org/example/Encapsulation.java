package org.example;

// Contoh Encapsulation
public class Encapsulation {
    // Private
    private String namaModule;
    private String hasilTest;
    // Setter
    public void setNamaModule (String namaModule){
        this.namaModule = namaModule;
    }
    public void setHasilTest(String hasilTest) {
        this.hasilTest = hasilTest;
    }
    // Getter
    public String getNamaModule() {
        return namaModule;
    }
    public String getHasilTest() {
        return hasilTest;
    }
    public static void main(String[] args) {
        Encapsulation qa = new Encapsulation();

        // Simulasi pengujian QA
        qa.setNamaModule("Fitur Login");
        qa.setHasilTest("PASS (Semua Testcase Berjalan Sesuai Requirement)");

        System.out.println("++ Hasil Pengujian ++");
        System.out.println("Nama Module   : " + qa.getNamaModule());
        System.out.println("Status Test  : " + qa.getHasilTest());
    }
}
