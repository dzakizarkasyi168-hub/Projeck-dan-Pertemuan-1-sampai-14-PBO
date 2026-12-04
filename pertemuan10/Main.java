package pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Hewan hewan;

        System.out.println("=== DATA HEWAN ===");
        System.out.println("1. Bebek (Omnivora)");
        System.out.println("2. Sapi (Herbivora)");
        System.out.println("3. Kambing (Herbivora)");

        System.out.print("Pilih hewan: ");
        int pilih = input.nextInt();
        input.nextLine();

        System.out.print("Umur: ");
        int umur = input.nextInt();
        input.nextLine();

        System.out.print("Habitat: ");
        String habitat = input.nextLine();

        System.out.print("Keunikan: ");
        String unik = input.nextLine();

        System.out.print("Makanan: ");
        String makanan = input.nextLine();
        
        switch (pilih) {
            case 1:
                hewan = new Bebek(umur, habitat, unik, makanan);
                break;

            case 2:
                hewan = new Sapi(umur, habitat, unik, makanan);
                break;

            case 3:
                hewan = new Kambing(umur, habitat, unik, makanan);
                break;

            default:
                System.out.println("Pilihan salah!");
                input.close();
                return;
        }

        System.out.println("\n=== HASIL DATA ===");
        hewan.info();
        hewan.suara();

        input.close();
    }
}