package Java_lab2_oop;

public enum Gender {
    MALE, FEMALE, UNKNOWN;

    public static Gender valueOfString(String name) {
        try {
            return Gender.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}