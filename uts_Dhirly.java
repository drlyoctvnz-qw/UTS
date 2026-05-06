import java.util.Scanner;
public class uts_Dhirly {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] nomor = new int[100];
        int[] nilai = new int[100];

        int pilihan = 0;
        int n = 0;

        do {
            System.out.println("---------Menu----------");
            System.out.println("1. Masukan Jumlah Data dan Nomor? ");
            System.out.println("2. Masukan Nilai? ");
            System.out.println("3. Perbandingan Nilai Tertinggi ");
            System.out.print("Pilih Menu Diatas\n");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    
                    System.out.println("Masukan Jumlah Data?");
                    n = input.nextInt();
                    input.nextLine();

                    System.out.println("Masukan Nomor ?");
                    for (int i = 0; i < n ; i++) {
                        System.out.println("\nNomor Ke- " + (i+1) + " = ");
                        nomor[i] = input.nextInt();

                    }
                    break;

                case 2:
                    System.out.println("Masukan Nilai");
                    for (int i = 0; i < n; i++) {
                        System.out.println("\nNilai dari Nomor Ke- " + (i+1) + " = ");
                        nilai[i] = input.nextInt();
                    }
                    break;

                case 3:
                    System.out.println("Perbandingan Nilai Dan Hasil\n");
                   

                    int max = nilai[0];
                    int indexMax = 0;

                    for (int i = 0; i < n; i++) {
                        if (nilai[i] > max) {
                            max = nilai[i];
                            indexMax = i;
                        }
                    }

                    System.out.println("Nilai Tertinggi Adalah = " + max);
                    System.out.println("Terdapat pada nomor = " + nomor[indexMax]);
                    input.nextLine();
                    
                    break;
            }
        } while (pilihan <= 3);
        input.nextLine();
        input.close();
    }
}
