package Entities;

public class CurrencyConverter {
	public static double IOF = 0.06; 
	
	public static double DollarConverter(double dollarPrice, double amount) {
		return (dollarPrice * amount) + ((dollarPrice * amount) * IOF);
	}
	
}
