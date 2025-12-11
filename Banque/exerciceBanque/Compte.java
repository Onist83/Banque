package exerciceBanque;
/*
import static exerciceBanque.Creation.scanner;

public class Compte extends ScannerUtilisateur {
    public double solde;

    public Compte(double solde) {
        this.solde = 0;
    }

    public double getSolde() {
        return solde;
    }


    {
        boolean run = true;
        while (run)
            switch (choice) {
                case 1:
                    System.out.println("Consulter solde");
                    System.out.println("Votre solde est de: " + solde);
                    affichageMenu2();
                    choice = scanner.nextInt();
                    break;
                case 2:
                    System.out.println("Retirer");
                    System.out.println("Combien voulez vous retirer?");
                    System.out.println("Veuillez indiquer le montant: ");
                    Double retirer = scanner.nextDouble();
                    if (solde >= retirer) {
                        solde -= retirer;
                        System.out.println("Votre nouveau solde est de : " + solde);
                    } else {
                        System.out.println("Votre solde est insuffisant");
                    }
                    affichageMenu2();
                    choice = scanner.nextInt();
                    break;
                case 3:
                    System.out.println("Déposer");
                    System.out.println("Combien voulez vous déposer?");
                    System.out.println("Veuillez indiquer le montant: ");
                    Double deposer = scanner.nextDouble();
                    solde += deposer;
                    System.out.println("Votre nouveau solde est de " + solde);
                    affichageMenu2();
                    choice = scanner.nextInt();
                    break;
                case 4:
                    System.out.println("Virement");
                    System.out.println("Quel montant voulez vous transférer?");
                    System.out.println("Veuillez indiquer le montant: ");
                    Double transfert = scanner.nextDouble();
                    if (solde >= transfert) {
                        solde -= transfert;
                        System.out.println("Votre nouveau solde sera de : " + solde);
                    } else {
                        System.out.println("Votre solde est insuffisant");
                    }
                    System.out.println("Qui est le bénéficiaire?");
                    System.out.println("Veuillez entrer son adress Mail: ");
                    String adressMail = scanner.toString();
                    if (!adressMail.equals(adressMail)) { // Verif
                        System.out.println("No Valid");
                        System.out.println("Veuillez entrer une adress mail valid: ");
                        adressMail = scanner.toString();
                    } else {
                        System.out.println("Transfert Valid");
                    }
                    choice = scanner.nextInt();
                    break;
                case 5:
                    System.out.println("Acceuil");
                    affichageMenu1();
                    choice = scanner.nextInt();
                    run = false;
                    break;
                default:
                    System.out.println("Choix non valide");
                    affichageMenu1();
                    choice = scanner.nextInt();
                    break;
            }
    }

    int nextInt() {
        int choice2 = scanner.nextInt();
        return choice2;

    }
}
*/