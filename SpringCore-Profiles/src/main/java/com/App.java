package com;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext();
        
        context.getEnvironment().setActiveProfiles("prod");
        
        context.register(PaymentConfig.class);
        context.refresh();
        
        Payment bean = context.getBean(Payment.class);
        bean.paymentSercvice();
    }
}
