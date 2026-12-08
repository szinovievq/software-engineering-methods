package lab3.variant2;

public class Client {
    private final String film;
    private AudioTrack audioTrack;
    private Subtitles subtitles;

    public Client(String film, AbstractFactory factory) {
        this.film = film;
        changeLanguage(factory);
    }

    public void changeLanguage(AbstractFactory factory) {
        audioTrack = factory.createAudioTrack();
        subtitles = factory.createSubtitles();
    }

    public String describe() {
        return "Фильм " + film + ": звуковая дорожка - " + audioTrack.getLanguage()
                + ", субтитры - " + subtitles.getLanguage();
    }

    public static void main(String[] args) {
        Client order = new Client("Матрица", new RussianFactory());
        System.out.println("Заказ: " + order.describe());

        System.out.println("Пользователь меняет язык звуковой дорожки на английский");
        order.changeLanguage(new EnglishFactory());
        System.out.println(order.describe());

        System.out.println("Пользователь меняет язык субтитров на русский");
        order.changeLanguage(new RussianFactory());
        System.out.println(order.describe());

    }
}
