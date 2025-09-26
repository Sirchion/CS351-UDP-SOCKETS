import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class QOTDClient {
    public static void main(String[] args) throws UnknownHostException {
        String host = InetAddress.getLocalHost().getHostAddress();
        int port = 8888;

        try (DatagramSocket socket = new DatagramSocket()) {
            System.out.println("Client connected to " + host + ":" + port);
            byte[] empty = new byte[0];
            DatagramPacket request = new DatagramPacket(empty, 0, InetAddress.getByName(host), port);
            socket.send(request);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String quote = new String(response.getData(), 0, response.getLength());
            System.out.println("Quote of the Day: " + quote);

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
