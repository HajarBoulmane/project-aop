package net.hajar.spring_aop_tp.service;


public class SecurityContext {
    private static String[] roles = {};

    public static void authenticate(String u, String p, String[] r) {
        if (u.equals("root") && p.equals("1234")) roles = r;
        else throw new RuntimeException("Access denied");
    }

    public static boolean hasRole(String role) {
        for (String r : roles)
            if (r.equals(role)) return true;
        return false;
    }
}