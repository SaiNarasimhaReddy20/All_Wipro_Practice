package com.demo.Aop;

import java.beans.beancontext.BeanContext;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc=new Scanner(System.in);
    	ApplicationContext context = new AnnotationConfigApplicationContext(beanConfig.class);
    	ShoppingCart cart = context.getBean(ShoppingCart.class);
    	String inp=sc.next();
    	String result = cart.checkout(inp);
    	
    }
}
