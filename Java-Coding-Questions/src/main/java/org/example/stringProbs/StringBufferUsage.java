package org.example.stringProbs;

public class StringBufferUsage {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        StringBuilder sb1 = new StringBuilder("OpenAI");// both as same use case
        // Append
        sb.append(" World");
        System.out.println("After append: " + sb);

        // Insert
        sb.insert(5, ",");
        System.out.println("After insert: " + sb);

        // Replace
        sb.replace(6, 11, " Java");
        System.out.println("After replace: " + sb);

        // Delete
        sb.delete(5, 6);
        System.out.println("After delete: " + sb);

        // Reverse
        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}
