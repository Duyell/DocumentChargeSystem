import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @author 53473
 */
public class Temp {
    public static void main(String[] args) throws UnknownHostException {
        String ip,hostname;
        InetAddress address = InetAddress.getLocalHost();
        ip = address.getHostAddress();
        hostname = address.getHostName();
        System.out.println("本机ip地址: " + ip);
        System.out.println("本机名字: " + hostname);
    }
}
