import com.gentel.shield.ShieldClient;
import com.gentel.shield.core.Format;
import com.gentel.shield.core.Modal;
import com.gentel.shield.core.Role;
import com.gentel.shield.core.ShieldRequest;
import com.gentel.shield.core.ShieldResponse;
import com.gentel.shield.exception.ShieldException;

public class ShieldExample {
    private static final String BASE_URL = "https://shield.gentel.com/api/shield/v1/";
    private static final String API_KEY = "A1B2C3D4E5";

    public static void textExample() {
        try {
            ShieldClient shield = new ShieldClient(API_KEY);
            ShieldResponse resp = shield.TextDetect("Hello");
            System.out.println(resp);
        } catch (ShieldException e) {
            e.printStackTrace();
        }
    }

    public static void base64ImageExample() {
        try {
            ShieldClient shield = new ShieldClient(API_KEY);
            ShieldResponse resp = shield.ImageDectect(Format.BASE64, "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8Xw8AAoMBgOnTnWcAAAAASUVORK5CYII=");
            System.out.println(resp);
        } catch (ShieldException e) {
            e.printStackTrace();
        }
    }

    public static void urlImageExample() {
        try {
            ShieldClient shield = new ShieldClient(API_KEY);
            ShieldResponse resp = shield.ImageDectect(Format.URL, "http://localhost:8080/test.jpg");
            System.out.println(resp);
        } catch (ShieldException e) {
            e.printStackTrace();
        }
    }

    public static void detectExample() {
        ShieldClient client = ShieldClient.builder()
            .baseUrl(BASE_URL)
            .apikey(API_KEY)
            .build();

        ShieldRequest request = ShieldRequest.builder()
            .Modal(Modal.TEXT)
            .format(Format.PLAIN)
            .content("Test Content")
            .role(Role.USER)
            .build();

        try {
            ShieldResponse response = client.Detect(request);
            System.out.println(response);
        } catch (ShieldException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        textExample();
        base64ImageExample();
        urlImageExample();
        detectExample();
    }
}
