package lab3.variant2;

public class EnglishFactory extends AbstractFactory {
    @Override
    public AudioTrack createAudioTrack() {
        return new EnglishAudioTrack();
    }

    @Override
    public Subtitles createSubtitles() {
        return new EnglishSubtitles();
    }
}
