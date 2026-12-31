package oopsadvance.singletonpack.singeltonproject;

public class AccountService
{
    public void displayDatabaseInfo() {

        ConfigurationManager config = ConfigurationManager.getInstance();


        System.out.println(
                "Account Service DB URL: "
                        + config.getProperty("db.url"));
    }
}
