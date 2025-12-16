import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class URLSpaceDemo {
    public static void main(String[] args) {
        String query = "";

       
        String[] params = query.split("&");

        System.out.println("");
        for (String param : params) {
            String[] keyValue = param.split("=");
            String key = keyValue[0];
            String value = URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8);
            System.out.println(key + ": " + value);
        }
    }
}
