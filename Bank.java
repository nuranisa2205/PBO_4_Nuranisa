public class Bank {
    
    // Method Overloading 1: Transfer ke rekening lain
    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke rekening " + rekeningTujuan + " berhasil.");
    }

    // Method Overloading 2: Transfer ke bank berbeda
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        int biayaAdmin = hitungBiayaAdmin(bankTujuan);
        System.out.println("Transfer sebesar Rp" + jumlah + " ke " + bankTujuan + " (" + rekeningTujuan + ") berhasil. Biaya admin: Rp" + biayaAdmin);
    }

    // Method Overloading 3: Transfer dengan tambahan berita
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan, String berita) {
        System.out.println("Transfer sebesar Rp" + jumlah + " ke " + bankTujuan + " (" + rekeningTujuan + ") dengan pesan: '" + berita + "' berhasil.");
    }

    public void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    // Bonus Challenge: Fitur menghitung biaya transfer berdasarkan bank tujuan
    protected int hitungBiayaAdmin(String bankTujuan) {
        if (bankTujuan.equalsIgnoreCase("BNI") || bankTujuan.equalsIgnoreCase("BCA")) {
            return 6500; // Contoh biaya admin antar bank
        }
        return 0;
    }
}