package form;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Form> former = new ArrayList<Form>();

        boolean run = true;

        while (run) {

            System.out.println("\nMeny");
            System.out.println("1. Skriv ut listan");
            System.out.println("2. Lägg till rektangel");
            System.out.println("3. Lägg till triangel");
            System.out.println("4. Lägg till cirkel");
            System.out.println("0. Avsluta");
            System.out.print("Val: ");

            int val = in.nextInt();

            switch (val) {

                case 1:
                    if (former.size() == 0) {
                        System.out.println("Listan är tom.");
                    } else {
                        for (int i = 0; i < former.size(); i++) {
                            Form f = former.get(i);
                            System.out.println(f.whatAmI()
                                    + " area: " + f.getArea());
                        }
                    }
                    break;

                case 2:
                    System.out.println("Skapar rektangel");
                    System.out.print("X: ");
                    int rx = in.nextInt();
                    System.out.print("Y: ");
                    int ry = in.nextInt();
                    System.out.print("Bas: ");
                    int bas = in.nextInt();
                    System.out.print("Höjd: ");
                    int hojd = in.nextInt();

                    Rektangel r = new Rektangel(rx, ry, bas, hojd, true);
                    former.add(r);
                    break;

                case 3:
                    System.out.println("Skapar triangel");
                    System.out.print("X: ");
                    int tx = in.nextInt();
                    System.out.print("Y: ");
                    int ty = in.nextInt();
                    System.out.print("Bas: ");
                    int tbas = in.nextInt();
                    System.out.print("Höjd: ");
                    int thojd = in.nextInt();

                    Triangel t = new Triangel(tx, ty, tbas, thojd, true);
                    former.add(t);
                    break;

                case 4:
                    System.out.println("Skapar cirkel");
                    System.out.print("X: ");
                    int cx = in.nextInt();
                    System.out.print("Y: ");
                    int cy = in.nextInt();
                    System.out.print("Radie: ");
                    int radie = in.nextInt();

                    Cirkel c = new Cirkel(cx, cy, radie, true);
                    former.add(c);
                    break;

                case 0:
                    run = false;
                    break;

                default:
                    System.out.println("Fel val");
            }
        }

        in.close();
    }
}
