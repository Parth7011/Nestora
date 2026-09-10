package Service;

public class MailTest {
    public static void main(String[] args) {

        EmailService.sendEmail(
                "prthprvt@gmail.com",
                "Nestora Email Test",
                "Hello!\n\nThis is a test email from my Nestora project."
        );

    }
}