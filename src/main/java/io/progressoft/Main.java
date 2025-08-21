package io.progressoft;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ConfigurationManager config = ConfigurationManager.getInstance();
        config.setDefaultFontStyle("Times New Roman");
        config.setDefaultPageSize("Letter");


        Document report = new DocumentBuilder()
                .setTitle("Annual Report")
                .setAuthor("Rami")
                .setContent("This is the official annual financial report.")
                .build();

        System.out.println("Original Report:");
        System.out.println(report);


        Document draft = report.cloneDocument();

        System.out.println("\nCloned Draft:");
        System.out.println(draft);

    }
}