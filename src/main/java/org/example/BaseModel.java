package org.example;

// Class yang akan di Extend
public class BaseModel {
    // Method
    public void mulaiTesting() {
        System.out.println("Memulai Testing Website...");
    }
    // Abstract Class
    abstract class TestPlan {
        abstract void buatTestCase();
    }
    // Interface
    interface Reportable {
        void kirimLaporan();
    }
}
