package io.progressoft;

public class Document implements CopyDocument {
    private final String title;
    private final String author;
    private final String content;
    private final String fontStyle;
    private final String fontSize;
    private final String pageSize;

    Document(String title, String author, String content, String fontStyle, String fontSize, String pageSize) {
        this.title = title;
        this.author = author;
        this.content = content;
        this.fontStyle = fontStyle;
        this.fontSize = fontSize;
        this.pageSize = pageSize;
    }

    Document(Document document) {
        this.title = document.title;
        this.author = document.author;
        this.content = document.content;
        this.fontStyle = document.fontStyle;
        this.fontSize = document.fontSize;
        this.pageSize = document.pageSize;
    }

    @Override
    public Document cloneDocument() {
        return new Document(this);
    }

    @Override
    public String toString() {
        return "Document{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", content='" + content + '\'' +
                ", fontStyle='" + fontStyle + '\'' +
                ", fontSize='" + fontSize + '\'' +
                ", pageSize='" + pageSize + '\'' +
                '}';
    }
}
