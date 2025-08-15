package com.crm.vtiger.genericutility;

import java.time.LocalDateTime;
import java.util.Random;
/**
 * @author Satya
 */
public class JavaUtility {
	/**
	 * This method will return CURRENT SYSTEM DATE AND TIME in string format
	 * @return
	 */
	public String GetSystemTime() {
		return LocalDateTime.now().toString().replace(":", "-");
	}
	/**
	 * This method will return RANDOM NUMBER within 1000
	 * @return
	 */
	public int GetRandomNumber() {
		Random ran= new Random();
		return ran.nextInt(1000);
	}
	
}
