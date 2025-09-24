import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServerControleRemoto extends UnicastRemoteObject implements ControleRemoto{

    private int volume = 20;

    public ServerControleRemoto() throws RemoteException{
        super();
    }

    @Override
    public boolean ligar(boolean ligar) throws RemoteException {
        System.out.println("Ligando");
        return true;
    }

    @Override
    public boolean Desligar(boolean Desligar) throws RemoteException {
        System.out.println("Desligando");
        return false;
    }


    @Override
    public void aumentarVolume() throws RemoteException {
        this.volume++;
        System.out.println("Volume: " + this.volume);
    }

    @Override

    public void diminuirVolume() throws RemoteException {
        this.volume--;
        System.out.println("Volume: "+ this.volume);
    }

    @Override
    public void mudarCanal() throws RemoteException {
        System.out.println("Trocando de canal...");
    }


    public static void main(String[] args) {
        try {
            try {
              LocateRegistry.createRegistry(12348);
              System.out.println("RMI Registry iniciado na porta 12348.");
            } catch (RemoteException exception){
                System.out.println("RMI Registry já estava em execução.");
            }

            ServerControleRemoto obj = new ServerControleRemoto();
            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("ControleRemoto", obj);

            System.out.println("Servidor do Controle Remoto pronto.");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e);
            e.printStackTrace();
        }

    }

    

}

