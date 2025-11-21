interface Mobile {
    void takePhoto();
    void playMusic();
}

class SmartPhone implements Mobile {
    public void takePhoto() {
        System.out.println("SmartPhone is taking a photo.");
    }

    public void playMusic() {
        System.out.println("SmartPhone is playing music.");
    }
}
public class MultipleInheritance {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.playMusic();
    }
}
