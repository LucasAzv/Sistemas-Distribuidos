package alg_server;

import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.Instant;




public class Servidor {

    public static void main(String[] args) {
    	//Porta utilizada na nossa comunicação
        int porta = 3030;
        boolean rodando = true;
        
 //Aqui abrimos a conexão do servidor e identificamos a sua porta, que vai receber uma requisição do cliente.
        try (ServerSocket servidor = new ServerSocket(porta)) {
            System.out.println("Servidor rodando na porta " + porta);
            
            	//Nesse caso colocamos a condição true para o servidor ficar rodando uma vez iniciado e ficar recebendo requisições.
            while (rodando) {
            	//Aqui identificamos que a conexão do cliente é para ser aceita
                Socket cliente = servidor.accept();
                
                //Aqui criamos um canal de saida de dados para o cliente
                DataOutputStream out = new DataOutputStream(cliente.getOutputStream());

                //Aqui enviamos o tempo do servidor no exato momento da execução
                long tempoServidor = Instant.now().toEpochMilli();

                //Aqui enviamos o tempo do servidor para o cliente
                out.writeLong(tempoServidor);

                //Aqui fechamos a conexão com o cliente
                cliente.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}