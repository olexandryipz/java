package Java_lab2_oop;

public enum Location {
    KYIV,
    ZHYTOMYR,
    VINNYTSYA,
    RIVNE,
    UNKNOWN;

    public static Location valueOfString(String name) {
        try {
            return Location.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}