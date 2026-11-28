package gr.uop;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Random;

public class Client {
    public static void main(String[] args) {
        // orizw stathera num
        int num = 5;
        Random rnd = new Random();

        try {
        // Syndeomai ston Server (localhost, thira 28000)
        Socket socket = new Socket("localhost", 28000);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        // stelnw num
        out.writeInt(num);// stelnw ton arithmo se duadikh morfh sto Stream
        out.flush();// adeiazw buffer kai stelnv amesws dedomena

        int response = 0;

        // Epanalambanw thn diadikasia mexri o server na apanthsei me 2
        while (response != 2) {
        // dhmiourgw tuxaio arithmo sto diasthma [0, 2 * num)
            int randomNum = rnd.nextInt(2 * num);

            System.out.println("Client: Στέλνω τον αριθμό " + randomNum);
            out.writeInt(randomNum);
            out.flush();

            // apanthsh server
            response = in.readInt();
            System.out.println("Client: Πήρα απάντηση " + response);
        }

        // pairnw to taxinomhmeno string
        // ektypwnw to string
        String finalResult = in.readUTF();//diabazwto string se duadikh morfh sto stream 
        System.out.println("\nΤελικό αποτέλεσμα: ");
        System.out.println(finalResult);

        // Kleisimo porwn
        socket.close();

        } catch (IOException e) {
            e.printStackTrace();//emfanizei analutika stoixeia gia ena sfalma
        }
    }
}