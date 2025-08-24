import com.resend.*;
import static spark.Spark.*;

public class ContactServer {
    public static void main(String[] args) {
        port(8080);

        post("/sendMail", (req, res) -> {
            res.type("application/json");

            String body = req.body();

            // साधं parsing (production मध्ये Gson वापर)
            String name = body.contains("name") ? body.split("\"name\":\"")[1].split("\"")[0] : "";
            String email = body.contains("email") ? body.split("\"email\":\"")[1].split("\"")[0] : "";
            String message = body.contains("message") ? body.split("\"message\":\"")[1].split("\"")[0] : "";

            Resend resend = new Resend("re_3NKMfWcp_FvM6NvUk2KocVLKtR9RKAhkb");

            SendEmailRequest sendEmailRequest = SendEmailRequest.builder()
                .from("onboarding@resend.dev")
                .to("krushi9651@gmail.com")
                .subject("📩 New Contact Form Message from " + name)
                .html("<p><b>Email:</b> " + email + "</p><p><b>Message:</b> " + message + "</p>")
                .build();

            resend.emails().send(sendEmailRequest);

            return "✅ Email Sent Successfully!";
        });
    }
}
