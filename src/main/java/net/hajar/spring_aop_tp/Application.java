package net.hajar.spring_aop_tp;

import net.hajar.service.IMetier;
import net.hajar.service.SecurityContext;
import org.springframework.context.annotation.*;

@ComponentScan("net.hajar")
@EnableAspectJAutoProxy
public class Application {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(Application.class)) {
            SecurityContext.authenticate("root", "1234", new String[]{"USER"});
            IMetier metier = ctx.getBean(IMetier.class);
            System.out.println(metier.getClass().getName());
            try {
                metier.process();
                System.out.println(metier.compute());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}