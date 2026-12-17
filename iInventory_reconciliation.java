package wrapper_assigment;

public class iInventory_reconciliation {

	


    public static void main(String[] args) {

        Integer a = 450;
        Integer b = 600;

        if (a.equals(b)) {
            System.out.println("Status: MATCH");
        }
        else {
            System.out.println("Status: MISMATCH");
        }

        int difference = Math.abs(a - b);

        System.out.println("Difference: " + difference);

        if (a > b) {
            System.out.println("Higher stock: A");
        }
        else if (b > a) {
            System.out.println("Higher stock: B");
        }
        else {
            System.out.println("Higher stock: NONE");
        }
    



	}

}
