package net.hajar.aspect;

public aspect FirstAspect {

    pointcut pc1():
        execution(* net.hajar.test.Application.main(..));

    void around(): pc1() {
        System.out.println("Before main");

        proceed();

        System.out.println("After main");
    }
}