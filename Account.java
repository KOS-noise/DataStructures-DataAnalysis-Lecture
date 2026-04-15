public class Account {
    private int balance;


    //생성자
    public Account(int balance) {
        this.balance = balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;     
    }

    public int getBalance() {
        return balance;
    }

    //예금
    public void deposit(int money) {
        balance = balance + money;

    }

    public void deposit(int [] bulk) {
        for(int i = 0; i<bulk.length; i++) {
            balance = balance + bulk[i];
        }
    }

    public int withdraw(int money) {
        if(balance < money) {
            int temp = balance;
            balance = 0;
            return temp;

        }
        else {
            balance -= money;
            return money;
        }
    }

    public static void main(String [] args) {
        Account a = new Account(100);
        a.deposit(5000);
        System.out.println("잔금은 " + a.getBalance() + "원 입니다.");

        int bulk[] = {100, 500, 200, 700};
        a.deposit(bulk);
        System.out.println("잔금은 " + a.getBalance() + "원 입니다.");

        int money = 1000;
        int wMoney = a.withdraw(money);

        if(wMoney < money) {
            System.out.println("원만 인출");
        }
        else {
            System.out.println(wMoney + "원만 인출");
        }

        System.out.println("잔금은 " + a.getBalance() + "원입니다.");
    }

}
