import java.io.*; 
import java.net.*; 
import java.util.*; 
public final class ServidorWeb {
   public static void main(String argv[]) throws Exception {
      int puerto = 6789;
      ServerSocket socketEscucha = new ServerSocket(puerto);

      while(true){
         Socket conexion = socketEscucha.accept();
         SolicitudHttp solicitud = new SolicitudHttp(conexion);

         Thread hilo = new Thread(solicitud);
         hilo.start();
      }
   }
}

