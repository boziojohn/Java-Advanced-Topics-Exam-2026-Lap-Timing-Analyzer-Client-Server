package gr.uop;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(28000);
            System.out.println("Ο Server ξεκίνησε και περιμένει σύνδεση");

            Socket socket = serverSocket.accept();
            System.out.println("Ο Client συνδέθηκε");

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Pairnw arithmo num
            int num = in.readInt();
            System.out.println("Ο Server έλαβε num = " + num);

            ArrayList<Integer> receivedNumbers = new ArrayList<>();

            // Epanalambanw mexri na mazeutoun num diaforetikoi arithmoi
            while (receivedNumbers.size() < num) {
                // Pairnw tuxaio arithmo apo client
                int currentNum = in.readInt();

                // Elegxw an ton exei hdh labei
                if (receivedNumbers.contains(currentNum)) {
                    out.writeInt(0);
                    out.flush();
                    System.out.println("Ο Client έστειλε διπλό αριθμό: " + currentNum);
                } else {
                    receivedNumbers.add(currentNum);

                    // An ftasw to orio stelnw 2 alliws stelnw 1
                    if (receivedNumbers.size() == num) {
                        out.writeInt(2);
                    } else {
                        out.writeInt(1);
                    }
                    out.flush();
                    System.out.println("Ο Client έστειλε νέο αριθμό: " + currentNum);
                }
            }

            // taxinomhsh se fthinousa seira
            Collections.sort(receivedNumbers, Collections.reverseOrder());

            // dhmiourgia string me olous tous arithmous
            String result = "";
            for (int i = 0; i < receivedNumbers.size(); i++) {
                result = receivedNumbers.get(i) + result;

                if (i < receivedNumbers.size() - 1) {
                    result = ", " + result;
                }
            }

            // Stelnw string ston Client
            out.writeUTF(result);//grafw to string se duadikh morfh sto stream poy diabasa apo readUTF
            out.flush();
            System.out.println(result);
            System.out.flush();

            // Kleinw to socket
            System.out.println("Ο Server ολοκλήρωσε την εργασία");
            socket.close();
            serverSocket.close();
        } 


        catch (IOException e) {
            e.printStackTrace();// emfanizw analutika stoixeia gia ena sfalma
        }
    }
}

