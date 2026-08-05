package com.java.basics;
class Amount{
	void payment()
	{
		System.out.println("Amount Payed");
	}
}
class CreditCard extends Amount {
	@Override
	void payment()
	{
		System.out.println("Amount Payed Using Credit Card");
	}
}
class UPI extends Amount{
	@Override
	void payment()
	{
		System.out.println("Amount Payed Using UPI");
	}
}
class NetBanking extends Amount{
	@Override
	void payment()
	{
		System.out.println("Amount Payed Using Net Banking");
	}
}
class Wallet extends CreditCard{
	@Override
	void payment()
	{
		System.out.println("Amount Payed Using Wallet");
	}
}

public class Override_Poly_Payment {

	public static void main(String[] args) {
		Amount a;
		
		a=new CreditCard();
		a.payment();
		
		a=new UPI();
		a.payment();
		
		a=new NetBanking();
		a.payment();
		
		a=new Wallet();
		a.payment();

	}

}
