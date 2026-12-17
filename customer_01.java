package wrapper_assigment;

public class customer_01 {
	

	    public static void main(String[] args) {

	        System.out.println("Customer Onboarding");

	 Long customerId = 9876543210L;
	 Integer age = 27;
	 Double balance = 2450.75;
	 Boolean member = true;
	 Character tier = 'g';
	 Byte riskScore = 12;
	 Short rewardPoints = 1500;
	 Float rating = 4.5f;

	     
	        tier = Character.toUpperCase(tier);

	        System.out.println("Customer ID: " + customerId);
	        System.out.println("Age: " + age);
	        System.out.println("Wallet balance: " + balance);
	        System.out.println("Premium member: " + member);
	        System.out.println("Tier: " + tier);
	        System.out.println("Risk score: " + riskScore);
	        System.out.println("Reward points: " + rewardPoints);
	        System.out.println("Rating: " + rating);
	    }
	}



