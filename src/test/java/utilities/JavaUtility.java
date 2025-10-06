package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	// Generate random number up to a limit
	public int getRandomNumber(int limit) {
		Random rand = new Random();
		int randomnum= rand.nextInt(limit);
		return randomnum;
	}
	
	// Get current system date in dd-MM-yyyy format
	public String getSystemDate() {
		Date dateobj = new Date();
		String date=dateobj.toString();
		return date.replace(" ", "_").replace(":", "_");
	}
	
	// Get current date and time in a custom format
	public String getSystemDateInFormat() {
		Date dateobj=new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss");
		String date=sdf.format(dateobj);
		return date;
		
	}
	public static void main(String args[]) {
		JavaUtility jva=new JavaUtility();
		System.out.println(jva.getRandomNumber(100));
		System.out.println(jva.getSystemDate());
		System.out.println(jva.getSystemDateInFormat());
		
	}
	
	
	
}
