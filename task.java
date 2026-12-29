public class task {
    public static void main(String[]args)
    {
        System.out.println("=== System Activated ===");
        FoodWallet w1 = new FoodWallet("Rahim", 200.0);
        FoodWallet w2 = new FoodWallet("Karim", 150.0);
        System.out.println("---------- A ----------");
        w1.placeOrder(80.0);
        w1.showWalletInfo();
        w1.placeOrder(130.0);
        System.out.println("---------- B ----------");
        w2.addMoney(50.0);
        w2.showWalletInfo();
        System.out.println("========== REPORT ==========");
    }
}
