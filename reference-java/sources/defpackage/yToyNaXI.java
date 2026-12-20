package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yToyNaXI {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ yToyNaXI[] $VALUES;
    public static final yToyNaXI ARC;
    public static final yToyNaXI ARROW;
    public static final yToyNaXI BLOB;
    public static final yToyNaXI CROSS;
    public static final yToyNaXI DIAMOND;
    public static final yToyNaXI ELLIPSE;
    public static final yToyNaXI FLOWER;
    public static final yToyNaXI GEAR;
    public static final yToyNaXI HEART;
    public static final yToyNaXI LIGHTNING;
    public static final yToyNaXI LINE;
    public static final yToyNaXI PARALLELOGRAM;
    public static final yToyNaXI PIE;
    public static final yToyNaXI POLYGON;
    public static final yToyNaXI RECTANGLE;
    public static final yToyNaXI RING;
    public static final yToyNaXI ROUNDED_RECTANGLE;
    public static final yToyNaXI SEAL;
    public static final yToyNaXI SPEECH_BUBBLE;
    public static final yToyNaXI STAR;
    public static final yToyNaXI TRAPEZOID;
    public static final yToyNaXI TRIANGLE;
    public static final yToyNaXI WAVE;
    private final String displayName;

    static {
        yToyNaXI ytoynaxi = new yToyNaXI("RECTANGLE", 0, "Rectangle");
        RECTANGLE = ytoynaxi;
        yToyNaXI ytoynaxi2 = new yToyNaXI("ELLIPSE", 1, "Ellipse");
        ELLIPSE = ytoynaxi2;
        yToyNaXI ytoynaxi3 = new yToyNaXI("TRIANGLE", 2, "Triangle");
        TRIANGLE = ytoynaxi3;
        yToyNaXI ytoynaxi4 = new yToyNaXI("POLYGON", 3, "Polygon");
        POLYGON = ytoynaxi4;
        yToyNaXI ytoynaxi5 = new yToyNaXI("LINE", 4, "Line");
        LINE = ytoynaxi5;
        yToyNaXI ytoynaxi6 = new yToyNaXI("STAR", 5, "Star");
        STAR = ytoynaxi6;
        yToyNaXI ytoynaxi7 = new yToyNaXI("DIAMOND", 6, "Diamond");
        DIAMOND = ytoynaxi7;
        yToyNaXI ytoynaxi8 = new yToyNaXI("ARROW", 7, "Arrow");
        ARROW = ytoynaxi8;
        yToyNaXI ytoynaxi9 = new yToyNaXI("CROSS", 8, "Cross");
        CROSS = ytoynaxi9;
        yToyNaXI ytoynaxi10 = new yToyNaXI("HEART", 9, "Heart");
        HEART = ytoynaxi10;
        yToyNaXI ytoynaxi11 = new yToyNaXI("ROUNDED_RECTANGLE", 10, "Rounded Rect");
        ROUNDED_RECTANGLE = ytoynaxi11;
        yToyNaXI ytoynaxi12 = new yToyNaXI("RING", 11, "Ring");
        RING = ytoynaxi12;
        yToyNaXI ytoynaxi13 = new yToyNaXI("TRAPEZOID", 12, "Trapezoid");
        TRAPEZOID = ytoynaxi13;
        yToyNaXI ytoynaxi14 = new yToyNaXI("PARALLELOGRAM", 13, "Parallelogram");
        PARALLELOGRAM = ytoynaxi14;
        yToyNaXI ytoynaxi15 = new yToyNaXI("GEAR", 14, "Gear");
        GEAR = ytoynaxi15;
        yToyNaXI ytoynaxi16 = new yToyNaXI("FLOWER", 15, "Flower");
        FLOWER = ytoynaxi16;
        yToyNaXI ytoynaxi17 = new yToyNaXI("SEAL", 16, "Seal");
        SEAL = ytoynaxi17;
        yToyNaXI ytoynaxi18 = new yToyNaXI("PIE", 17, "Pie");
        PIE = ytoynaxi18;
        yToyNaXI ytoynaxi19 = new yToyNaXI("ARC", 18, "Arc");
        ARC = ytoynaxi19;
        yToyNaXI ytoynaxi20 = new yToyNaXI("SPEECH_BUBBLE", 19, "Bubble");
        SPEECH_BUBBLE = ytoynaxi20;
        yToyNaXI ytoynaxi21 = new yToyNaXI("LIGHTNING", 20, "Bolt");
        LIGHTNING = ytoynaxi21;
        yToyNaXI ytoynaxi22 = new yToyNaXI("WAVE", 21, "Wave");
        WAVE = ytoynaxi22;
        yToyNaXI ytoynaxi23 = new yToyNaXI("BLOB", 22, "Blob");
        BLOB = ytoynaxi23;
        yToyNaXI[] ytoynaxiArr = {ytoynaxi, ytoynaxi2, ytoynaxi3, ytoynaxi4, ytoynaxi5, ytoynaxi6, ytoynaxi7, ytoynaxi8, ytoynaxi9, ytoynaxi10, ytoynaxi11, ytoynaxi12, ytoynaxi13, ytoynaxi14, ytoynaxi15, ytoynaxi16, ytoynaxi17, ytoynaxi18, ytoynaxi19, ytoynaxi20, ytoynaxi21, ytoynaxi22, ytoynaxi23};
        $VALUES = ytoynaxiArr;
        $ENTRIES = new OymPr(ytoynaxiArr);
    }

    public yToyNaXI(String str, int i, String str2) {
        this.displayName = str2;
    }

    public static yToyNaXI valueOf(String str) {
        return (yToyNaXI) Enum.valueOf(yToyNaXI.class, str);
    }

    public static yToyNaXI[] values() {
        return (yToyNaXI[]) $VALUES.clone();
    }

    public static Da39ps whjgU() {
        return $ENTRIES;
    }

    public final String f6rOkeW() {
        return this.displayName;
    }
}
