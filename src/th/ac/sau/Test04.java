package th.ac.sau;

import java.util.Scanner;

public class Test04 {
    public static void main(String[] args) {
        String fullName;
        int age;
        double gpa;

        Scanner wow = new Scanner(System.in);

        showPa();
        System.out.print("ป้อนชื่อ-สกุล :");
        fullName = wow.next();
        System.out.print("ป้อนอายุ :");
        age = wow.nextInt();
        System.out.print("ป้อน GPA :");
        gpa = wow.nextDouble();
        showPa();
        System.out.println("สวัสดี "+ fullName);
        System.out.println("คุณอายุ "+ age + "ปี");
        System.out.println("GPA : "+ gpa);
        showPa();
    }

    public static void  showPa() {
        System.out.println("--------------------------------");
    }
}
