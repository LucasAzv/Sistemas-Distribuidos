package alg_server;


import java.io.DataInputStream;
import java.net.Socket;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;


//No nosso exemplo assumimos que o tempo de (ida = volta), 
//mas aplicado em um cenario real com diversas maquinas ele pode acabar variando por causa de instabilidade da rede por exemplo.
public class Cliente {

    public static void main(String[] args) {
        String host = "localhost";//Como o servidor e cliente estão na mesma maquina.
        int porta = 3030;

        try {
        	//Aqui é o tempo da requisição do cliente
            long t0 = System.currentTimeMillis();
            //Aqui fazemos a conexão com o servidor pela porta criada
            Socket socket = new Socket(host, porta);
            DataInputStream in = new DataInputStream(socket.getInputStream());

            long tempoServidor = in.readLong();// momento que o cliente recebe o tempo do servidor
            long t1 = System.currentTimeMillis();//Resposta do servidor para o cliente, volta da mensagem
            socket.close();//fechamos a conexão
            //Medimos o tempo de ida e volta da mensagem RTT
            long idaVolta = t1 - t0;
         // Ajusta o tempo do servidor somando metade do RTT (estimativa do tempo de ida da mensagem)
            long tempoAjustado = tempoServidor + (idaVolta / 2);

         // Define o formato de exibição da hora (hora:minuto:segundo.milissegundo)
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
            
            //Aqui formatamos as horas do servidor,cliente e A hora ajustada.
            String horaLocal = converte(t0, formatter);//Envio da mensagem
            String horaServidor = converte(tempoServidor, formatter);//Recebimento da mensagem
            String horaAjustada = converte(tempoAjustado, formatter);//Algoritmo Christian

            System.out.println("Hora local: " + horaLocal);//Tempo do cliente enviando a requisição
            System.out.println("Hora do servidor: " + horaServidor);//Quando o servidor respondeu
            System.out.println("Tempo RTT: " + idaVolta + " ms"); //Tempo de ida e volta da mensagem
            System.out.println("Hora ajustada: " + horaAjustada); //Tempo corrigido usando o algoritmo de Christian

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public static String converte(long tempo, DateTimeFormatter formatter) {
        return LocalDateTime.ofInstant(
                Instant.ofEpochMilli(tempo),
                ZoneId.systemDefault()// Usa o fuso horário do sistema para converter o tempo UTC,(Epoch) para a hora local.
        ).format(formatter);
    }
}