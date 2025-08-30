package org.phoenix;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );

        ApplicationContext context =  new ClassPathXmlApplicationContext("spring.xml");
        Student std = context.getBean(Student.class);

        System.out.println(std.getLevel());
//        System.out.println(std.getLaptop());

        std.reading();
    }
}
