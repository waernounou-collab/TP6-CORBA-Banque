
package corbaClient;

import corbaBanque.Compte;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

public class BanqueClient {

    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            org.omg.CORBA.Object ref = ncRef.resolve_str("banque");

            IBanqueRemote stub = IBanqueRemoteHelper.narrow(ref);

            System.out.println("=== Création des comptes ===");
            stub.creerCompte(new Compte(1, 1000f));
            stub.creerCompte(new Compte(2, 2500f));
            stub.creerCompte(new Compte(3, 300f));

            System.out.println("\n=== Versement de 500 sur le compte 1 ===");
            stub.verser(500f, 1);
            afficher(stub.getCompte(1));

            System.out.println("\n=== Retrait de 200 sur le compte 2 ===");
            stub.retirer(200f, 2);
            afficher(stub.getCompte(2));

            System.out.println("\n=== Consultation du compte 3 ===");
            afficher(stub.getCompte(3));

            System.out.println("\n=== Liste de tous les comptes ===");
            for (Compte c : stub.getComptes()) {
                afficher(c);
            }

            System.out.println("\n=== Conversion 100 EUR -> DT ===");
            System.out.println("100 EUR = " + stub.conversion(100f) + " DT");

            System.out.println("\n=== Test d'erreur : retrait trop important ===");
            try {
                stub.retirer(5000f, 3);
            } catch (org.omg.CORBA.SystemException e) {
                System.out.println("Exception reçue du serveur : " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void afficher(Compte c) {
        System.out.println("Compte n° " + c.code + " | solde = " + c.solde);
    }
}
