package io.progressoft;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private String defaultFontStyle;
    private String defaultFontSize;
    private String defaultPageSize;

    private ConfigurationManager() {
        this.defaultFontStyle = "Arial";
        this.defaultFontSize = "10";
        this.defaultPageSize = "A4";
    }

    public static synchronized ConfigurationManager getInstance() {

        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public String getDefaultFontStyle() {
        return defaultFontStyle;
    }

    public void setDefaultFontStyle(String defaultFontStyle) {
        this.defaultFontStyle = defaultFontStyle;
    }

    public String getDefaultPageSize() {
        return defaultPageSize;
    }

    public void setDefaultPageSize(String defaultPageSize) {
        this.defaultPageSize = defaultPageSize;
    }

    public void setDefaultFontSize(String defaultFontSize) {
        this.defaultFontSize = defaultFontSize;
    }

    public String getDefaultFontSize() {
        return defaultFontSize;
    }

    public static void setInstance(ConfigurationManager instance) {
        ConfigurationManager.instance = instance;
    }

}
