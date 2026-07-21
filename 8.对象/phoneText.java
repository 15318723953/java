public class phoneText {
    public static void main(String[] args) {
        Phone phone = new Phone("小米14", 4999, "白色");
        System.out.println(phone.getColor());
        phone.price = 4999;
        phone.call(args);
        phone.sendMessage(args);
        phone.playGame(args);
    }
}
