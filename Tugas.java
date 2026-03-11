import java.util.Arrays;
import java.util.Scanner;

public class Tugas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Masukkan angka:");
        String[] input = sc.nextLine().split("\\s+");
        
        int[] lolos = new int[input.length];
        int[] tidakLolos = new int[input.length];
        int i = 0, j = 0;

        for (String s : input) {
                int angka = Integer.parseInt(s);
                if (angka >= 28 && angka < 118) {
                    lolos[i++] = angka;
                } else {
                    tidakLolos[j++] = angka;
                }

        System.out.println("Lolos: " + Arrays.toString(Arrays.copyOf(lolos, i)));
        System.out.println("Tidak Lolos: " + Arrays.toString(Arrays.copyOf(tidakLolos, j)));
        
        sc.close();
        }
    }
}    