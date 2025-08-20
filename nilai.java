import java.util.Scanner;

public class nilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai Anda:");
        int nilai = input.nextInt();

        if (nilai >= 100 && nilai <= 95) {
            System.out.println("A+");
         } else if (nilai >= 94 && nilai <= 88) {
            System.out.println("A");
        }       else if (nilai >= 87 && nilai <= 80) {
            System.out.println("B+");
        }else{
            System.out.println("yekk, dibawah KKM");
}
}
}

