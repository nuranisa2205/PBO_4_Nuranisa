class BankBNI extends Bank {
    @Override
    public void sukuBunga() {
        System.out.println("Suku Bunga dari BNI adalah : 4%");
    }

    @Override
    public void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        // Overriding agar bankTujuan bernilai sesuai nama bank (BNI)
        super.transferUang(jumlah, rekeningTujuan, "BNI");
    }
}

