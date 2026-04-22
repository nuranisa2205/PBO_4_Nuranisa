class BankBCA extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BCA adalah : 4.5%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Overriding agar bankTujuan bernilai sesuai nama bank (BCA)
        super.transferUang(jumlah, rekeningTujuan, "BCA");
    }
}
