class BankAccount {
    private int saldo = 0; // saldo bersifat private dan tidak bisa diubah secara langsung. contoh rekening.saldo = 500000

    public int getSaldo() {
        return saldo;
    }

    public void setor(int jumlah) { // method untuk setor
        if (jumlah <= 0) {
            System.out.println("Mohon agar memasukan saldo dengan nominal positif!");
        }
        else {
            saldo += jumlah;
        }
    }

    public void tarik (int jumlah) { // method untuk tarik
        if (jumlah <= 0) {
            System.out.println("Mohon agar memasukan saldo dengan nominal positif!");
        }
        else if (jumlah > 0 && jumlah <= saldo) {
            saldo -= jumlah;
        }
        else {
            System.out.println("Anda tidak mempunyai cukup saldo!");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount rekening = new BankAccount();

        System.out.println("Saldo anda sekarang adalah : Rp " + rekening.getSaldo()); // rekening awal

        rekening.setor(50000);
        System.out.println("Saldo anda bertambah menjadi : Rp " + rekening.getSaldo()); // jumlah rekening setelah setor

        rekening.tarik(50000);
        System.out.println("Saldo anda menjadi : Rp " + rekening.getSaldo()); // jumlah rekening setelah tarik
    }
}