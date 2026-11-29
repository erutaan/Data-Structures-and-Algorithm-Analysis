import java.util.Scanner;

class Calculation {

    private double result; //Encapsulation

    public void setResult(double result) {
        this.result = result; //untuk mengakses value result karena result diprivate
    }

    public double getResult() {
        return result; //untuk mengambil value result. tidak digunakan untuk saat ini
    }

    public void add(double input1, double input2) {
        setResult(input1 + input2);
    }

    public void sub(double input1, double input2) {
        setResult(input1 - input2);
    }

    public void mul(double input1, double input2) {
        setResult(input1 * input2);
    }

    public void div(double input1, double input2) {
        setResult(input1 / input2);
    }
}

class Calculation3Number extends Calculation { //Inheritance & Polymorphism - Overloading Method
    public void add(double input1, double input2, double input3) {
        setResult(input1 + input2 + input3);
    }

    public void sub(double input1, double input2, double input3) {
        setResult(input1 - input2 - input3);
    }

    public void mul(double input1, double input2, double input3) {
        setResult(input1 * input2 * input3);
    }

    public void div(double input1, double input2, double input3) {
        setResult(input1 / input2 / input3);
    }
}

public class Calculator {

    public static void main(String[] args) {
        System.out.println("--------Java Coding Practice-------");
        System.out.println("----Aditia Maulana - 2902839371----");
        System.out.println("-----------For Binus Forum---------");
        
        Scanner input = new Scanner(System.in);
        Boolean exit = false;
        
        while (exit == false) {
            Boolean angka3status = false;
            double input3 = 0;

            System.out.println("Masukan angka pertama : ");
            double input1 = input.nextDouble();

            System.out.println("Masukan angka kedua : ");
            double input2 = input.nextDouble();
            
            input.nextLine();
            System.out.println("Apakah kamu ingin memakai 3 angka? (Y/N)");
            String angka3s = input.nextLine();
            while (!angka3s.equals("Y") && !angka3s.equals("N")) {
                System.out.println("Salah input");
                System.out.println("Apakah kamu ingin memakai 3 angka? (Y/N)");
                angka3s = input.nextLine();
            }
            if (angka3s.equals("Y")) {
                System.out.println("Masukan angka ketiga : ");
                input3 = input.nextDouble();
                angka3status = true;
            }

            System.out.println("1. Tambah");
            System.out.println("2. Kurang");
            System.out.println("3. Kali");
            System.out.println("4. Bagi");
            System.out.println("Masukan operator matematika yang kamu inginkan : ");
            int inputmenu = input.nextInt();

            while (inputmenu < 1 || inputmenu > 4) {
                System.out.println("Salah input.");
                System.out.println("1. Tambah");
                System.out.println("2. Kurang");
                System.out.println("3. Kali");
                System.out.println("4. Bagi");
                System.out.println("Masukan operator matematika yang kamu inginkan : ");
                inputmenu = input.nextInt();
            }

            if (inputmenu == 1) {
                if (angka3status == true) {
                    Calculation3Number hitung = new Calculation3Number();
                    hitung.add(input1, input2, input3);

                    System.out.println("Hasil penjumlahan adalah : " + hitung.getResult());
                } else {
                    Calculation hitung = new Calculation();
                    hitung.add(input1, input2);

                    System.out.println("Hasil penjumlahan adalah : " + hitung.getResult());
                }

            } else if (inputmenu == 2) {
                if (angka3status == true) {
                    Calculation3Number hitung = new Calculation3Number();
                    hitung.sub(input1, input2, input3);

                    System.out.println("Hasil pengurangan adalah : " + hitung.getResult());
                } else {
                    Calculation hitung = new Calculation();
                    hitung.sub(input1, input2);

                    System.out.println("Hasil pengurangan adalah : " + hitung.getResult());
                }

            } else if (inputmenu == 3) {
                if (angka3status == true) {
                    Calculation3Number hitung = new Calculation3Number();
                    hitung.mul(input1, input2, input3);

                    System.out.println("Hasil perkalian adalah : " + hitung.getResult());
                } else {
                    Calculation hitung = new Calculation();
                    hitung.mul(input1, input2);

                    System.out.println("Hasil perkalian adalah : " + hitung.getResult());
                }

            } else {
                if (angka3status == true) {
                    Calculation3Number hitung = new Calculation3Number();
                    if (input2 == 0 || input3 == 0) {
                        System.out.println("Pembagian tidak dapat dibagi oleh angka 0");
                    } else {
                        hitung.div(input1, input2, input3);
                        System.out.println("Hasil pembagian adalah : " + hitung.getResult());
                    }
                } else {
                    Calculation hitung = new Calculation();
                    if (input2 == 0) {
                        System.out.println("Pembagian tidak dapat dibagi oleh angka 0");
                    } else {
                        hitung.div(input1, input2);
                        System.out.println("Hasil pembagian adalah : " + hitung.getResult());
                    }
                }
            }

            System.out.println("Apakah kamu ingin memakai kalkulatornya kembali? (Y/N)");
            input.nextLine();
            String conf = input.nextLine();
            while (!conf.equals("Y") && !conf.equals("N")) {
                System.out.println("Salah input");
                System.out.println("Apakah kamu ingin memakai kalkulatornya kembali? (Y/N)");
                conf = input.nextLine();
            }
            if (conf.equals("N")) {
                exit = true;
            }
        }
        input.close();
    }
}
