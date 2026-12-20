package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class et8I6 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ et8I6[] $VALUES;
    public static final et8I6 ADD;
    public static final et8I6 DARKEN;
    public static final et8I6 LIGHTEN;
    public static final et8I6 MULTIPLY;
    public static final et8I6 NORMAL;
    public static final et8I6 OVERLAY;
    public static final et8I6 SCREEN;
    private final String displayName;

    static {
        et8I6 et8i6 = new et8I6("NORMAL", 0, "Normal");
        NORMAL = et8i6;
        et8I6 et8i62 = new et8I6("MULTIPLY", 1, "Multiply");
        MULTIPLY = et8i62;
        et8I6 et8i63 = new et8I6("SCREEN", 2, "Screen");
        SCREEN = et8i63;
        et8I6 et8i64 = new et8I6("OVERLAY", 3, "Overlay");
        OVERLAY = et8i64;
        et8I6 et8i65 = new et8I6("ADD", 4, "Add");
        ADD = et8i65;
        et8I6 et8i66 = new et8I6("DARKEN", 5, "Darken");
        DARKEN = et8i66;
        et8I6 et8i67 = new et8I6("LIGHTEN", 6, "Lighten");
        LIGHTEN = et8i67;
        et8I6[] et8i6Arr = {et8i6, et8i62, et8i63, et8i64, et8i65, et8i66, et8i67};
        $VALUES = et8i6Arr;
        $ENTRIES = new OymPr(et8i6Arr);
    }

    public et8I6(String str, int i, String str2) {
        this.displayName = str2;
    }

    public static et8I6 valueOf(String str) {
        return (et8I6) Enum.valueOf(et8I6.class, str);
    }

    public static et8I6[] values() {
        return (et8I6[]) $VALUES.clone();
    }
}
