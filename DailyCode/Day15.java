//import java.io.*;
import java.util.*;

public class Day15 {
    public static void main(String[] args) /* throws IOException */ {
        // Low level input handling

        /* int x = System.in.read();
        char c = (char) x;

        System.out.println(x + c); */

        // BufferedReader Archietecture

        /* InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr); */

        /* BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));

        String n = br1.readLine();
        int a = Integer.parseInt(n);

        System.out.println(n);
        System.err.println(a); */

        // Utility Input
        Scanner sc = new Scanner(System.in);

        String n = sc.nextLine();
        int x = sc.nextInt();
        boolean b = sc.nextBoolean();

        System.out.println(n + x + b);
        sc.close();

    }
}
