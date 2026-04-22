public class Main {
    public static void main(String[] args) {
        Bank bankUmum = new Bank();
        BankBNI bni = new BankBNI();
        BankBCA bca = new BankBCA();

        System.out.println("=== Uji Method Overloading (Kelas Bank) ===");
        bankUmum.transferUang(100000, "12345678");
        bankUmum.transferUang(250000, "87654321", "Mandiri");
        bankUmum.transferUang(500000, "11223344", "BRI", "Bayar Kost");
        bankUmum.sukuBunga();

        System.out.println("\n=== Uji Method Overriding (Bank BNI & BCA) ===");
        bni.sukuBunga();
        bni.transferUang(150000, "998877", ""); // Otomatis set bank tujuan ke BNI
        
        bca.sukuBunga();
        bca.transferUang(300000, "556644", ""); // Otomatis set bank tujuan ke BCA
    }
}