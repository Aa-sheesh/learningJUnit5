package com.xzeno;

public class reverseString {
    public String ReverseString(String str){
        char [] charArray=str.toCharArray();
        int l=0;
        int r=charArray.length-1;

        while(l<r){
            char temp=charArray[l];
            charArray[l]=charArray[r];
            charArray[r]=temp;

            l++;
            r--;
        }
        return new String(charArray);
    }
}
