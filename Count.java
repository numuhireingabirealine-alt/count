/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.count;

/**
 *
 * @author PC
 */
public class Count {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 50; i++) {

            if (i % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}

