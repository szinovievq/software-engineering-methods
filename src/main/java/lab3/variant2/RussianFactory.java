package lab3.variant2;

public class RussianFactory extends AbstractFactory {
    @Override
    public AudioTrack createAudioTrack() {
        return new RussianAudioTrack();
    }

    @Override
    public Subtitles createSubtitles() {
        return new RussianSubtitles();
    }
}
