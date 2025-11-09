package org.example;

// Polymorphism dalam studi kasus QA
public class Polymorphism extends BaseModel {

    // Overriding: Mengubah perilaku method dari BaseModel
    @Override
    public void mulaiTesting() {
        System.out.println("Execute Automated Testing Menggunakan Selenium");
    }

    // Overloading 1
    public static void testing(String module) {
        System.out.println("Menjalankan Functional Testing Pada Modul: " + module);
    }

    // Overloading 2
    public static void testing(String module, int jumlahCase) {
        System.out.println("\nMenjalankan Regression Testing Pada Modul: " + module);
        System.out.println("Total Test Case: " + jumlahCase);

        for (int i = 1; i <= jumlahCase; i++) {
            System.out.println("  → Execute Test Case ke-" + i);
        }

        boolean result = true;
        if (result == true) {
            System.out.println("Result: PASS (Semua Testcase berjalan sesuai ekspektasi)\n");
        } else {
            System.out.println("Result: FAIL (Terdapat Bug)\n");
        }
    }

    public static void main(String[] args) {
        Polymorphism qaAuto = new Polymorphism();
        // Overriding
        qaAuto.mulaiTesting();
        // Overloading
        testing("Login");
        testing("Login", 3);
    }
}