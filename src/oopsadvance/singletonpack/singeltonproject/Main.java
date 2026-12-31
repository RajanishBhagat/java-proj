package oopsadvance.singletonpack.singeltonproject;

public class Main
{
    public static void main(String[] args) {

        AccountService accountService = new AccountService();
        PaymentService paymentService = new PaymentService();

        accountService.displayDatabaseInfo();
        paymentService.displayDatabaseInfo();

        ConfigurationManager c1 = ConfigurationManager.getInstance();
        ConfigurationManager c2 = ConfigurationManager.getInstance();

        System.out.println(c1 == c2);
    }
}

/**
 * Output :
 *     Loading configuration...
 *     Account Service DB URL: jdbc:mysql://localhost:3306/bankdb
 *     Payment Service DB User: admin
 *     true
 *
 * Interview Explanation :
 * In a banking application, configuration values such as database URL, API endpoints, Kafka topics,
 * and environment settings should be loaded only once. A Singleton Configuration Manager ensures that
 * all modules access the same configuration object, reducing memory usage and maintaining consistency
 * across the application.
 *
 */