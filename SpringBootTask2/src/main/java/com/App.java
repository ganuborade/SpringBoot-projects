package com;

public class App 
{
    public static void main( String[] args )
    {
        A a=new ABuilder().
        setA(10).
        setB(5).build();
        
        System.out.println(a);
        A aa=new A();
        aa.setA(3);
        aa.setB(2);
        
        System.out.println(aa);
    }
    
    
}
