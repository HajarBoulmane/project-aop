package net.hajar.spring_aop_tp.service;

import net.hajar.spring_aop_tp.aspects.Log;
import net.hajar.spring_aop_tp.aspects.SecuredByAspect;
import org.springframework.stereotype.Service;

@Service
public class MetierImpl implements IMetier {
    @Log
    @SecuredByAspect(roles = {"USER", "ADMIN"})
    public void process() {
        System.out.println("Business process");
    }

    @Log
    @SecuredByAspect(roles = {"ADMIN"})
    public double compute() {
        double data = 80;
        System.out.println("Business computing");
        return data;
    }
}