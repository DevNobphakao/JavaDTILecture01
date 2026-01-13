package com.dti.thai;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;

public class Test03 {
    public static void main(String[] args) throws IOException {
        String fullName;
        int age;
        double gpa;

        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        showPa();
        System.out.print("ป้อนชื่อ-สกุล :");
        fullName = reader.readLine();
        System.out.print("ป้อนอายุ :");
        age = Integer.parseInt(reader.readLine());
        System.out.print("ป้อน GPA :");
        gpa = Double.parseDouble( reader.readLine());
        showPa();
        System.out.println("สวัสดี "+ fullName);
        System.out.println("คุณอายุ "+ age + "ปี");
        System.out.println("GPA : "+ gpa);
        showPa();
    }
    public static void  showPa(){
        System.out.println("--------------------------------");
    }
}
