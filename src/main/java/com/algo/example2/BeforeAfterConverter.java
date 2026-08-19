package com.algo.example2;

import java.io.*;

public class BeforeAfterConverter {
    public static void main(String[] args) {
        String inputFile = "C:\\Users\\user\\Documents\\before.txt";
        String outputFile = "C:\\Users\\user\\Documents\\after.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                // "key : value" 형태 분리
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();

                    // 생략 조건: null, 빈 문자열, 0, []
                    if (value.equalsIgnoreCase("null") || value.isEmpty()
                            || value.equals("0") || value.equals("[]")) {
                        continue; // 이 줄은 건너뛰기
                    }

                    // 메서드 이름: set + Key (첫 글자 대문자)
                    String methodName = "set" + capitalizeFirstLetter(key);

                    // 결과 작성
                    bw.write(methodName + "(\"" + value + "\");");
                    bw.newLine();
                }
            }

            System.out.println("변환 완료! 결과는 " + outputFile + "에 저장되었습니다.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // key의 첫 글자를 대문자로 변환
    private static String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
