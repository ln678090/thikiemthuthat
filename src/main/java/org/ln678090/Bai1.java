package org.ln678090;

public class Bai1 {
    public  int  sum(int []arr){
        int sum=0;
        for (int j : arr) if (j % 2 != 0) sum += j;
        return sum;
    }
}
