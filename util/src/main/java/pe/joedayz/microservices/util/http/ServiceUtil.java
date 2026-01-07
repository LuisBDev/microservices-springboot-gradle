package pe.joedayz.microservices.util.http;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * @author Luis Balarezo
 **/
@Component
public class ServiceUtil {

    public static final Logger logger = org.slf4j.LoggerFactory.getLogger(ServiceUtil.class);

    private final String port;

    private String serviceAddress = null;

    public ServiceUtil(@Value("${server.port}") String port) {
        this.port = port;
    }

    public String getServiceAddress() {

        if (serviceAddress == null) {
            serviceAddress = findHostName() + "/" + findMyIpAddress() + ":" + port;
        }
        return serviceAddress;
    }

    private String findMyIpAddress() {

        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            logger.warn("Unable to determine my IP address, defaulting to localhost", e);
            return "unknown IP address";
        }

    }

    private String findHostName() {

        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            logger.warn("Unable to determine my host name, defaulting to localhost", e);
            return "unknown host name";
        }

    }


}
