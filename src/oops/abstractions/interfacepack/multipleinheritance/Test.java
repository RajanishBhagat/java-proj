package oops.abstractions.interfacepack.multipleinheritance;

public class Test
{
    public static void main(String args[])
    {
        SmartPhone phone = new SmartPhone();
         phone.playMusic();
         phone.stopMusic();
         phone.takePhoto();
         phone.takeVedio();
         phone.makeCall(1234567890);
         phone.endCall();
    }
}
