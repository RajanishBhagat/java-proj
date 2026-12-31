package oops.polymorphism.overriding;

interface Payment {

    void pay();

}


class UPI implements Payment {

    public void pay(){

        System.out.println("UPI Payment");

    }

}


class Card implements Payment {

    public void pay(){

        System.out.println("Card Payment");

    }

}
public class PaymentDemo
{
    public static void main(String args[])
    {
        UPI upi = new UPI();
          upi.pay();

        Card card = new Card();
           card.pay();
    }
}
