package com.example.URLShortner.codeGenerator;

public class Base62Encoder {
    private static final String BASE62="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int MIN_LENGTH = 4;

    public static String encode(long num){
        StringBuilder sb=new StringBuilder();

        while(num>0){
            int rem=(int)(num%62);
            sb.append(BASE62.charAt(rem));
            num=num/62;
        }
        String encoded = sb.reverse().toString();
        // 🔥 Ensure minimum length = 4
        while(encoded.length()<MIN_LENGTH){
            encoded = "a" + encoded;
        }
        return encoded;
    }
}
