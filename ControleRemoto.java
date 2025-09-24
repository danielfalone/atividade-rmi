import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ControleRemoto extends Remote{
   boolean ligar(boolean ligar) throws RemoteException;
   boolean Desligar(boolean Desligar) throws RemoteException;
   void aumentarVolume() throws RemoteException;
   void diminuirVolume() throws RemoteException;
   void mudarCanal() throws RemoteException;
} 
    

