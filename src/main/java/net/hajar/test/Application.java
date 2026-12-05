package net.hajar.test;


import java.util.Scanner;
import net.hajar.metier.*;

public class Application {
    public static void main(String[] args) {
        new Application().start();
    }

    private void start() {
        System.out.println("Demarrage de l'application");
        Scanner sc = new Scanner(System.in);
        System.out.print("Code du compte : ");
        Long code = sc.nextLong();
        System.out.print("Solde initial : ");
        double solde = sc.nextDouble();

        IMetierBanque metier = new MetierImpl();
        metier.addCompte(new Compte(code, solde));

        while (true) {
            try {
                System.out.print("Operation (versement/retrait/quitter) : ");
                String type = sc.next();
                if (type.equalsIgnoreCase("quitter")) break;
                System.out.print("Montant : ");
                double montant = sc.nextDouble();
                if (type.equalsIgnoreCase("versement")) metier.verser(code, montant);
                else if (type.equalsIgnoreCase("retrait")) metier.retirer(code, montant);
                System.out.println(metier.consulter(code));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Fin de l'application");
    }
}