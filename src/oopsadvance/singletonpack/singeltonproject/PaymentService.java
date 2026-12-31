package oopsadvance.singletonpack.singeltonproject;

public class PaymentService
{
    public void displayDatabaseInfo() {

        ConfigurationManager config =
                ConfigurationManager.getInstance();

        System.out.println(
                "Payment Service DB User: "
                        + config.getProperty("db.user"));
    }
}
