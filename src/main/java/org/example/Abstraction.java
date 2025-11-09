package org.example;
// Abstraction
public class Abstraction extends BaseModel {
    // Implementasi method abstrak
    void executeTestCase() {
        System.out.println("Execute Testcase Berdasarkan Requirement Document");
        String[] module = {"Login", "Checkout", "Payment"};
        for (int i = 0; i < module.length; i++) {
            System.out.println(i+1 +". Execute Testcase Pada Module: " + module[i]);
        }
    }
    // Implementasi interface
    void kirimLaporan() {
        System.out.println("Mengirimkan Laporan Hasil Testing ke tim PM");
    }
    public static void main(String[] args) {
        Abstraction qa = new Abstraction();
        qa.executeTestCase();
        qa.kirimLaporan();
    }
}
