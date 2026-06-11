package com.exceptionpkg;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

public class FinallySample {
    public static void main(String[] args) throws NumberFormatException, IOException {
      // this whole code is a old version thing so lets try implementing the new version
        int num = 0;
        BufferedReader br = null;
        try{
            //Scanner sc = new Scanner(System.in);
            InputStreamReader in = new InputStreamReader(System.in);
            br = new BufferedReader(in);
            num = Integer.parseInt(br.readLine());
            System.out.println(num);

        } finally {
            br.close();
        }

        // new implementation
        // we can create obj and close that obj in the try only

        try(BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in))){
            num = Integer.parseInt(br1.readLine());
            System.out.println(num);
        }

    }
}
