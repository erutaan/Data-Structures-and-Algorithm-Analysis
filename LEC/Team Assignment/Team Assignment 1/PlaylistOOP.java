
import java.util.ArrayList;
import java.util.Scanner;

class Lagu {

    // Encapsulation: atribut private hanya dapat diakses langsung dalam class Lagu
    private String judul;
    private String artis;
    private double durasi;

    // ArrayList: menyimpan kumpulan object Lagu secara dinamis
    ArrayList<Lagu> daftarLagu = new ArrayList<>();

    // Constructor tanpa parameter untuk membuat object Lagu
    public Lagu() {
    }

    public void addLagu(Scanner input) {
        boolean exitaddLagu = false;
        // Perulangan untuk penambahan lebih dari satu lagu
        while (exitaddLagu == false) {

            System.out.println("Masukan judul lagu : ");
            String inputJudul = input.nextLine();

            System.out.println("Masukan nama artis : ");
            String inputArtis = input.nextLine();

            System.out.println("Masukan durasi lagu dalam menit: ");
            double inputDurasi = input.nextDouble();

            // Membuat object Lagu baru dan mengisi atribut melalui setter
            Lagu laguBaru = new Lagu();
            laguBaru.setJudul(inputJudul);
            laguBaru.setArtis(inputArtis);
            laguBaru.setDurasi(inputDurasi);

            // Menambahkan object laguBaru ke dalam ArrayList
            daftarLagu.add(laguBaru);
            System.out.println("Lagu berhasil ditambahkan!");

            System.out.println("Apakah kamu ingin menginput lagu kembali? (Y/N)");
            input.nextLine();
            String conf = input.nextLine();

            while (!conf.equals("Y") && !conf.equals("N")) {
                System.out.println("Salah input");
                System.out.println("Apakah kamu ingin menginput lagu kembali? (Y/N)");
                conf = input.nextLine();
            }
            if (conf.equals("N")) {
                exitaddLagu = true;
            }
        }
    }

    // Setter: mengubah nilai atribut private pada object Lagu
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Getter: mengambil nilai atribut private pada object Lagu
    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    // Method untuk menampilkan daftar lagu, jumlah lagu, serta rata-rata durasi lagu
    public void tampilkanInfo() {
        int jumlahlagu = 0;
        double jumlahdurasi = 0, avgdurasi;
        System.out.println("======= DAFTAR LAGU =======");
        for (Lagu lagu : daftarLagu) {
            jumlahdurasi += lagu.getDurasi();
            System.out.println("Judul  : " + lagu.getJudul());
            System.out.println("Artis  : " + lagu.getArtis());
            System.out.println("Durasi : " + lagu.getDurasi());
            System.out.println("--------------------------");
            jumlahlagu++;
        }
        if (jumlahlagu == 0) {
            System.out.println("Belum ada lagu yang tersimpan");
        } else {
            avgdurasi = jumlahdurasi / jumlahlagu;
            System.out.println("Jumlah lagu dalam playlist : " + jumlahlagu);
            System.out.println("Rata-rata durasi lagu : " + avgdurasi + " menit");
        }

    }

    //Lagu yang sudah ada diplaylist sebelumnya (ini optional saja).
    public void standardDatabase() {
        Lagu lagu1 = new Lagu();
        lagu1.setJudul("Melodies of Life");
        lagu1.setArtis("Emiko Shiratori");
        lagu1.setDurasi(5.32);

        Lagu lagu2 = new Lagu();
        lagu2.setJudul("Eyes on Me");
        lagu2.setArtis("Faye Wong");
        lagu2.setDurasi(5.38);

        Lagu lagu3 = new Lagu();
        lagu3.setJudul("Suteki Da Ne");
        lagu3.setArtis("RIKKI");
        lagu3.setDurasi(5.34);

        Lagu lagu4 = new Lagu();
        lagu4.setJudul("1000 Words");
        lagu4.setArtis("Jade Villalon");
        lagu4.setDurasi(5.57);

        Lagu lagu5 = new Lagu();
        lagu5.setJudul("Kiss Me Good-Bye");
        lagu5.setArtis("Angela Aki");
        lagu5.setDurasi(5.14);

        Lagu[] lagu = {lagu1, lagu2, lagu3, lagu4, lagu5};

        // Memindahkan seluruh object dari Array ke ArrayList
        for (int i = 0; i < lagu.length; i++) {
            daftarLagu.add(lagu[i]);
        }
    }
}

// Parent class untuk Admin dan Member
class User {
    public void tampilkanAkses(Lagu dataLagu, Scanner input) {
        System.out.println("----THIS LINE WILL NEVER BE APPEAR ON TERMINAL----");
    }
}

// Inheritance: Admin merupakan subclass dari User
class Admin extends User {

    // Polymorphism (Method Overriding): akses khusus Admin
    @Override
    public void tampilkanAkses(Lagu dataLagu, Scanner input) {
        System.out.println("--------Admin Page-------");
        System.out.println("-------Tambah Lagu-------");
        dataLagu.addLagu(input);
    }
}

// Inheritance: Member merupakan subclass dari User
class Member extends User {

    // Polymorphism (Method Overriding): akses khusus Member
    @Override
    public void tampilkanAkses(Lagu dataLagu, Scanner input) {
        System.out.println("--------Member Page-------");

        boolean menu = true;
        String inputjudul;
        while (menu == true) {
            int inputmenu = 0;
            System.out.println("1. Lihat daftar Lagu");
            System.out.println("2. Cari lagu berdasarkan judul");
            System.out.println("3. Kembali ke menu utama");
            inputmenu = input.nextInt();
            while (inputmenu < 1 || inputmenu > 3) {
                System.out.println("Input salah, mohon masukan akses kembali.");
                System.out.println("1. Lihat daftar Lagu");
                System.out.println("2. Cari lagu berdasarkan judul");
                System.out.println("3. Kembali ke menu utama");
                inputmenu = input.nextInt();
            }

            input.nextLine();
            if (inputmenu == 1) {
                dataLagu.tampilkanInfo();
            } 
            else if(inputmenu == 2){
                boolean statusCari = false;
                System.out.println("Silahkan masukan judul lagu yang dicari : ");
                inputjudul = input.nextLine();

                // Linear Search: mencari judul lagu dengan memeriksa elemen ArrayList satu per satu
                // Downside search ini adalah judul harus benar benar sama dengan yang ada didalam array karena tidak menggunakan alphabet
                for (int i = 0; i < dataLagu.daftarLagu.size(); i++) {
                    if (dataLagu.daftarLagu.get(i).getJudul().equalsIgnoreCase(inputjudul)) { // Membandingkan judul tanpa membedakan huruf besar dan kecil.
                        statusCari = true;
                        System.out.println("----Lagu ditemukan----");
                        System.out.println("Judul  : " + dataLagu.daftarLagu.get(i).getJudul());
                        System.out.println("Artis  : " + dataLagu.daftarLagu.get(i).getArtis());
                        System.out.println("Durasi : " + dataLagu.daftarLagu.get(i).getDurasi() + " menit");
                        //sebenarnya bisa ditambahkan break, tapi ada kemungkinan ada judul lain yang sama. 
                    }
                }
                if (statusCari == false) {
                    System.out.println("Judul lagu tidak ditemukan.");
                }
            }
            else {
                break;
            }
        System.out.println("");    
        }
    }
}

public class PlaylistOOP {
    public static void main(String[] args) {
        System.out.println("----Data Structures and Algorithm Analysis----");
        System.out.println("---------Group Assignment 1 - Group 1---------");
        System.out.println("------NADHILA MIZAYA ASRIEL - 2802658212------");
        System.out.println("------GALANG BILAL FARCHAN - 3002967006-------");
        System.out.println("----------RIZKY DARMAWAN - 2702500643---------");
        System.out.println("-----------VANESSA LEE - 2902839812-----------");
        System.out.println("---------ADITIA MAULANA - 2902839371----------");

        System.out.println("");

        // Membuat satu Scanner untuk digunakan oleh seluruh program
        Scanner input = new Scanner(System.in);

        Lagu dataLagu = new Lagu(); // Object Lagu yang digunakan sebagai penyimpanan
        Admin admin = new Admin(); // Membuat object Admin
        Member member = new Member(); // Membuat object Member

        dataLagu.standardDatabase(); //Lagu yang sudah ada diplaylist sebelumnya (ini optional saja). pemanggilan method dapat dihapus jika ingin mencoba blank playlist.

        boolean menu = true;
        while (menu == true) {
            int inputmenu = 0;
            System.out.println("Pilih akses yang kamu inginkan");
            System.out.println("1. Admin");
            System.out.println("2. Member");
            System.out.println("3. Keluar Program");
            inputmenu = input.nextInt();
            while (inputmenu < 1 || inputmenu > 3) {
                System.out.println("Input salah, mohon masukan akses kembali.");
                System.out.println("Pilih akses yang kamu inginkan");
                System.out.println("1. Admin");
                System.out.println("2. Member");
                System.out.println("3. Keluar Program");
                inputmenu = input.nextInt();
            }

            input.nextLine();
            if (inputmenu == 1) {
                admin.tampilkanAkses(dataLagu, input); //ke menu admin
            } else if (inputmenu == 2) {
                member.tampilkanAkses(dataLagu, input); //ke menu member
            } else {
                System.out.println("Apakah kamu ingin keluar dari program ini? (Y/N)"); //keluar dari program
                String conf = input.nextLine();

                while (!conf.equals("Y") && !conf.equals("N")) {
                    System.out.println("Salah input");
                    System.out.println("Apakah kamu ingin keluar dari program ini? (Y/N)");
                    conf = input.nextLine();
                }
                if (conf.equals("Y")) {
                    System.out.println("Terima kasih sudah menggunakan program ini");
                    menu = false;
                }
            }
        }
    }
}
