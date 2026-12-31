package oops.abstractions.interfacepack.multipleinheritance;

public class SmartPhone implements Phone,Camera,MusicPlayer
{

    @Override
    public void takePhoto() {
        System.out.println("Take Photo");
    }

    @Override
    public void takeVedio() {
        System.out.println("Take Vedio");
    }

    @Override
    public void makeCall(int number) {
        System.out.println("Calling Number " + number);
    }

    @Override
    public void endCall() {
        System.out.println("End Call");
    }

    @Override
    public void playMusic() {
        System.out.println("Start Music");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stop Music");
    }
}
