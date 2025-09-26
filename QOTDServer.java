import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

public class QOTDServer {

    static int port = 8888;
    static String reply = "Banana Bread smell good";

    public static void main(String[] args) throws Exception{
        try (DatagramSocket socket = new DatagramSocket(port)) {
            System.out.println("QOTD Server running");

            byte[] buf = new byte[1024];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buf, buf.length);
                socket.receive(packet);

                byte[] response = reply.getBytes(StandardCharsets.UTF_8);

                DatagramPacket reply = new DatagramPacket(
                        response,
                        response.length,
                        packet.getAddress(),
                        packet.getPort()
                );
                socket.send(reply);
                System.out.println("Server replied to + " + packet.getAddress() + ":" + packet.getPort());
            }
        }
    }

}
