package helpers;

public enum BrowserType {
    CHROME,
    YANDEX,
    UNKNOWN;

    public static BrowserType from(String property) {
        if (property == null) {
            return UNKNOWN;
        }
        for(BrowserType browserType : values()) {
            if(browserType.name().equalsIgnoreCase(property)) {
                return browserType;
            }
        }
        return UNKNOWN;
    }
}
