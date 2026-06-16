package enums;

public enum TypeParcel {
    STANDARD,
    FRAGILE,
    PERISHABLE;

    public static boolean contains(String value) {
        for (TypeParcel typeParcel : TypeParcel.values()) {
            if (value.equals(typeParcel.name())) {
                return true;
            }
        }
        return false;
    }
}
