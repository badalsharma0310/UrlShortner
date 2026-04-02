package com.example.URLShortner.codeGenerator;

public class Base62Encoder {
    private static final String BASE62="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int MIN_LENGTH = 4;

    public static String encode(long num){
        StringBuilder builder = new StringBuilder();
        while (num-- != 0) {
            int character = (int) (Math.random() * BASE62.length());
            builder.append(BASE62.charAt(character));
        }
        return builder.toString();
    }
}
