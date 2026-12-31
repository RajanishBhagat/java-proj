package oopsadvance.enumpack.enumproject;

import oopsadvance.enumpack.enumproject.enums.MenuTypes;
import oopsadvance.enumpack.enumproject.enums.SubMenuTypes;

public class Account {

    //valueOf() method is used to convert a String into the corresponding enum constant.

    // When user navigates to submenu "Retail Customers" from menu "Customers"
    // @When("user navigates to submenu {string} from menu {string}")
    public void user_navigates_to_submenu_from_menu(String subMenu, String menu) throws InterruptedException {
        MenuTypes menuTypes = MenuTypes.valueOf(menu.replaceAll("\\s", "").trim().toUpperCase());
        SubMenuTypes subMenuTypes = SubMenuTypes.valueOf(subMenu.replaceAll("\\s", "").trim().toUpperCase());
        navigateTo(menuTypes, subMenuTypes);
    }

    void navigateTo(MenuTypes menuTypes, SubMenuTypes subMenuTypes) {
        switch (menuTypes) {
            case ACCOUNTTYPE -> {
                switch (subMenuTypes) {
                    case SAVINGS -> {
                        // call saving method
                    }
                    case CURRENT -> {
                        // call current method
                    }
                }
            }
            case ACCOUNTSTATUS -> {
                switch (subMenuTypes) {
                    case ACTIVE -> {
                        // call active account
                    }
                    case BLOCKED -> {
                        // call blocked account
                    }
                }
            }
            case CARDSSTATUS -> {
                switch (subMenuTypes) {
                    case CARDACTIVE -> {
                        // call card active method
                    }
                    case CARDCLOSED -> {
                        // call card closed method
                    }

                }
            }
        }
    }
}