
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c1, n1, c2, n2;
        double vu1, vu2, vt;
        c1 = Integer.parseInt(sc.nextLine());
        n1 = Integer.parseInt(sc.nextLine());
        vu1 = Double.parseDouble(sc.nextLine());
        c2 = Integer.parseInt(sc.nextLine());
        n2 = Integer.parseInt(sc.nextLine());
        vu2 = Double.parseDouble(sc.nextLine());
        vt = (n1 * vu1) + (n2 * vu2);
        System.out.println("VALOR TOTAL R$" + vt);

    }
}
