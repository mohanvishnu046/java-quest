package org.example.concepts;

public class Blocks {

    int count;
    {
        System.out.print(count+"-");
    }
    {
        count++;
    }
    public Blocks(){
        count=4;
        System.out.print(2+"-");
    }

    public static void main(String[] args) {
        System.out.print(7+"-");
        Blocks s = new Blocks();
        System.out.print(s.count+"-");
    }
}
