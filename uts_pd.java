import java.util.Scanner;
public class uts_pd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);;

        String [] Program = new String[100];
        int [] jumlahData = new int[100];
        int [] nomor = new int[100];
        int [] nilai = new int[100];

        int pilihan = 0;
        int n = 0;

        do {
            System.out.println("--Masukan Program Yang Diinginkan-");
            System.out.println("1. Input Jumlah data dan Nomor");
            System.out.println("2. Input Nilai");
            System.out.println("3. Perbandingan Nilai Tertinggi");
            System.out.print("Pilih Menu Di atas :\n");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Masukan Jumlah Data?");
                    n = input.nextInt();
                    input.nextLine();

                    System.out.println("Masukan Nomor Nilai ? ");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nomor ke-" + (i+1));
                        nomor[i] = input.nextInt();
                        input.nextLine();
                    }

                    break;
            
                case 2:
                    System.out.println("Masukan Nilai");
                    for (int i = 0; i < n; i++) {
                        System.out.println("Masukan nilai nomor ke-" + (i+1) + " : ");
                        nilai[i] = input.nextInt();
                    }
                    break;

                case 3:
                    System.out.println("Perbandingan Nilai");
                    int max = nilai[0];
                    int indexMax = 0;
                    for (int i = 0; i < n; i++) {
                        
                    if (nilai[i] > max) {
                    max = nilai[i];
                    indexMax = i;

                    }

                    System.out.println("Nilai tertinggi adalah: " + max);
                    System.out.println("Terdapat pada nomor: " + nomor[indexMax]);

                    break;

               
            }




        } while (pilihan >= 3) {
            
        }

    } 

    }

}

