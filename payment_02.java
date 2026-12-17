package wrapper_assigment;

public class payment_02 {


    public static void main(String[] args) {

        System.out.println("Payment Gateway Validation");

        Long id = 9000000001L;
        Byte retry = 127;
        Short code = 32767;
        Double amount = 1299.50;

        if (id >= Long.MIN_VALUE && id <= Long.MAX_VALUE) {
            System.out.println("Transaction ID: VALID");
        } else {
            System.out.println("Transaction ID: INVALID");
        }

        if (retry >= -128 && retry <= 127) {
            System.out.println("Retry count: VALID");
        } else {
            System.out.println("Retry count: INVALID");
        }

        if (code >= -32768 && code <= 32767) {
            System.out.println("Terminal code: VALID");
        } else {
            System.out.println("Terminal code: INVALID");
        }

        if (amount > 0 && Double.isFinite(amount)) {
            System.out.println("Amount: VALID");
        } else {
            System.out.println("Amount: INVALID");
        }
    }
}

