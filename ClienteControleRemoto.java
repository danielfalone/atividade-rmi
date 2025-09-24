import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteControleRemoto {
    public static void main(String[] args) {
        try {
          Registry registry = LocateRegistry.getRegistry("localhost", 12348);
          ControleRemoto ctrl = (ControleRemoto) registry.lookup("ControleRemoto");

          System.out.println("Ligar"+ ctrl.ligar(true));
          System.out.println("Desligar"+ ctrl.Desligar(false));
          ctrl.aumentarVolume();
          ctrl.diminuirVolume();
          ctrl.mudarCanal();


        } catch (Exception exception) {
           exception.printStackTrace();
        }
   }
}
