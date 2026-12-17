package wrapper_assigment;

public class q5 {
    public static void main(String[] args) {

        Integer limit = 0;
        Boolean email = false;
        Character channel = 'E';

        if (limit == null) {
            limit = 5;
        }

        if (email == null) {
            email = false;
        }

        if (channel == null) {
            channel = 'S';
        }

        System.out.println("Notification Limit: " + limit);
        System.out.println("Email Consent: " + email);
        System.out.println("Preferred Channel: " + channel);
    }
}


