package lab3.variant1;

public class Director {
    private final Builder builder;

    public Director(Builder builder) {
        this.builder = builder;
    }

    public void construct() {
        builder.buildTitle();
        builder.buildAuthors();
        builder.buildText();
        builder.buildHash();
    }
}
