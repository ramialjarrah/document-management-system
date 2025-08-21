package io.progressoft;

public class DocumentBuilder {
    private String title;
    private String author;
    private String content;
    private String fontStyle;
    private String fontSize;
    private String pageSize;

    public DocumentBuilder setTitle(String title) {
        this.title = title;
        return this;
    }

    public DocumentBuilder setAuthor(String author) {
        this.author = author;
        return this;
    }

    public DocumentBuilder setContent(String content) {
        this.content = content;
        return this;
    }

    public DocumentBuilder setFontStyle(String fontStyle) {
        this.fontStyle = fontStyle;
        return this;
    }

    public DocumentBuilder setFontSize(String fontSize) {
        this.fontSize = fontSize;
        return this;
    }

    public DocumentBuilder setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Document build() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        String finalFontStyle = (fontStyle != null) ? fontStyle : config.getDefaultFontStyle();
        String finalFontSize = (fontSize != null) ? fontSize : config.getDefaultPageSize();
        String finalPageSize = (pageSize != null) ? pageSize : config.getDefaultPageSize();


        return new Document(title, author, content, fontStyle, fontSize, pageSize);
    }
}
