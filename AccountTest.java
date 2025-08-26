public class AccountTest {
    public static void main(String[] args) {
        
        System.out.println("=== Banking si imOeT ===");
        System.out.println();

        SavingsAccount sa1 = new SavingsAccount();
        sa1.name = "Grisli";
        sa1.balance = 1000;
        sa1.interestRate = 0.03; // 3% per tahun

        sa1.displayCustomer();
        sa1.deposit(500);
        sa1.withdraw(700);
        sa1.calcInterest(); // tambahkan bunga

        System.out.println();

        SavingsAccount sa2 = new SavingsAccount();
        sa2.name = "Raihan";
        sa2.balance = 2350;
        sa2.interestRate = 0.7; // 7% per tahun

        sa2.displayCustomer();
        sa2.deposit(300);
        sa2.withdraw(150);
        sa2.calcInterest(); // tambahkan bunga


        Bond b1 = new Bond();
        b1.name = "Obligasi Bank - Grisli";
        b1.balance = 5000;
        b1.setTermandRate(24);

        System.out.println("=== INFO BOND ===");
        System.out.println("Name ; "+b1.name);
        System.out.println("Saldo Awal ; $"+b1.balance);
        System.out.println("Rate ; "+b1.rate);
        System.out.println("Term ; "+b1.term+" bulan");

        System.out.println();
        b1.earnInterest();
        System.out.println();
        b1.earnInterest();

        System.out.println();
        System.out.println("=== Selamat Bertemu di lain kesempatan ===");

    }
}