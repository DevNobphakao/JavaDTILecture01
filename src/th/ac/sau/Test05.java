package th.ac.sau;

import java.util.Scanner;

public class Test05 {
    public static void main(String[] args) {
        int scoer;
        String result;

        Scanner scanner = new Scanner(System.in);

        System.out.print("ป้อนคะแนน :");
        scoer = scanner.nextInt();
        System.out.println("----------------------------------");

        result = scoer >= 50 ? "ผ่าน" : "ไม่ผ่าน";

        System.out.println("ผลคะแนนคือ :" + result);
    }
}
