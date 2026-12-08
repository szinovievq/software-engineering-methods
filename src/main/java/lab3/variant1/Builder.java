package lab3.variant1;

public abstract class Builder {
    public abstract void buildTitle();

    public abstract void buildAuthors();

    public abstract void buildText();

    public abstract void buildHash();

    public abstract XmlDocument getResult();
}

