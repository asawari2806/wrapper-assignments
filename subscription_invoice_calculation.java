package wrapper_assigment;

public class subscription_invoice_calculation {

	public static void main(String[] args) {



 

  Double price = 500.0;
  Integer seats = 4;
  Double discount = 10.0;
  Boolean tax = true;
  
        
        
        
        
  Double total = price * seats;
  Double dis = total * discount / 100;
  Double net = total - dis;

        Double gst = 0.0;

        
        
        
        
        
        if (tax) {
            gst = net * 18 / 100;
        }

        Double finalAmount = net + gst;

        System.out.println("Subtotal: " + total);
        System.out.println("Discount: " + dis);
        System.out.println("Net Amount: " + net);
        System.out.println("Tax: " + gst);
        System.out.println("Final Payable: " + finalAmount);
    }

	}


