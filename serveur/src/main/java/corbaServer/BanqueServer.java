
package corbaServer;

import org.omg.CORBA.ORB;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import service.Banqueimpl;

public class BanqueServer {

    public static void main(String[] args) {
        try {
            // Initialisation de CORBA avec localhost et le port 900
            java.util.Properties props = new java.util.Properties();
            props.put("org.omg.CORBA.ORBInitialHost", "localhost");
            props.put("org.omg.CORBA.ORBInitialPort", "900");

            ORB orb = ORB.init(args, props);

            // Récupération du RootPOA
            POA rootPOA = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA")
            );

            rootPOA.the_POAManager().activate();

            // Création du serveur bancaire
            Banqueimpl banque = new Banqueimpl();

            org.omg.CORBA.Object ref =
                    rootPOA.servant_to_reference(banque);

            // Connexion à l'annuaire CORBA
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            // Enregistrement de l'objet distant
            NameComponent[] path = ncRef.to_name("banque");
            ncRef.rebind(path, ref);

            System.out.println("Objet 'banque' enregistré dans l'annuaire.");
            System.out.println("Serveur CORBA Banque démarré...");

            orb.run();

        } catch (Exception e) {
            System.err.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
