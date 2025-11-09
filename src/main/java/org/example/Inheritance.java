package org.example;

// Contoh Inheritance dalam studi kasus QA
public class Inheritance extends BaseModel {
    String modul = "Login";
    int jumlahTestCase = 17;
    int testPass = 16;
    boolean resultTest = false;
    // Method Subclass
    public void jalankanTestCase() {
        System.out.println("Menjalankan Automated Testing pada Modul: " + modul);
        System.out.println("Jumlah Test Case : " + jumlahTestCase);
        if (testPass == jumlahTestCase) {
            resultTest = true;
        }
        if (resultTest == true ) {
            System.out.println("Result: PASS (Semua Testcase Berjalan Sesuai Ekspektasi)");
        } else {
            System.out.println("Result: FAIL (Terdapat Bug)");
        }
    }
    public static void main(String[] args) {
        Inheritance qaAutomation = new Inheritance();
        // method dari Parent dan Subclass
        qaAutomation.mulaiTesting();     // dari BaseModel
        qaAutomation.jalankanTestCase(); // dari Inheritance
    }
}
