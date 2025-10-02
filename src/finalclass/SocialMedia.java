package finalclass;

public class SocialMedia {
    String name;

    final public void display() {
        System.out.println("This is a social media platform: " + name);
    }
}

final class Facebook extends SocialMedia {
    // @Override
    // public void display() {
    // System.out.println("This is Facebook");
    // }
}

// class FakeFacebook extends Facebook {

// }