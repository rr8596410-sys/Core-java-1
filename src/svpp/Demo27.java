package svpp;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String messgae){
		super(message);
	}
}
public class Demo27 {
	static void withdraw(int balance,int amount)throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException(
					"Insufficient balance");
			}
		System.out.println("Withdraw completed");
		}
	public static void main(String[] args) {
		int balance=2000;
		try {
			withdraw(balance,2000);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}

}
