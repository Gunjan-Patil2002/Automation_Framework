
package GenricUtilities;

import java.util.Random;

public class RandomDataUtility {

	
	Random rand = new Random();
	
	public String randomString() {
		
		
		String character = "QWERTYUIOPASDFGHJKLZXCVBNM";
		StringBuilder sb = new StringBuilder();
		
		for(int i =0;i<10 ; i++) {
			sb.append(character.charAt(rand.nextInt(character.length())));
		}
		return sb.toString();
	}
	
	public String randomNumber() {
		
		
		String number = "0123456789";
		StringBuilder sb = new StringBuilder();
		
		for(int i =0;i<6 ; i++) {
			sb.append(number.charAt(rand.nextInt(number.length())));
		}
		return sb.toString();
	}
}
