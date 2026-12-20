package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d24Zke {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ d24Zke[] $VALUES;
    public static final d24Zke BEZIER;
    public static final d24Zke BOUNCE;
    public static final d24Zke EASE_IN;
    public static final d24Zke EASE_OUT;
    public static final d24Zke ELASTIC;
    public static final d24Zke HOLD;
    public static final d24Zke LINEAR;
    public static final d24Zke OSCILLATE;
    public static final d24Zke STEPS;
    public static final d24Zke WAVE;
    private final String displayName;

    static {
        d24Zke d24zke = new d24Zke("LINEAR", 0, "Linear");
        LINEAR = d24zke;
        d24Zke d24zke2 = new d24Zke("BEZIER", 1, "Bezier");
        BEZIER = d24zke2;
        d24Zke d24zke3 = new d24Zke("HOLD", 2, "Hold");
        HOLD = d24zke3;
        d24Zke d24zke4 = new d24Zke("EASE_IN", 3, "Ease In");
        EASE_IN = d24zke4;
        d24Zke d24zke5 = new d24Zke("EASE_OUT", 4, "Ease Out");
        EASE_OUT = d24zke5;
        d24Zke d24zke6 = new d24Zke("ELASTIC", 5, "Elastic");
        ELASTIC = d24zke6;
        d24Zke d24zke7 = new d24Zke("BOUNCE", 6, "Bounce");
        BOUNCE = d24zke7;
        d24Zke d24zke8 = new d24Zke("WAVE", 7, "Wave (classic)");
        WAVE = d24zke8;
        d24Zke d24zke9 = new d24Zke("STEPS", 8, "Steps");
        STEPS = d24zke9;
        d24Zke d24zke10 = new d24Zke("OSCILLATE", 9, "Wave");
        OSCILLATE = d24zke10;
        d24Zke[] d24zkeArr = {d24zke, d24zke2, d24zke3, d24zke4, d24zke5, d24zke6, d24zke7, d24zke8, d24zke9, d24zke10};
        $VALUES = d24zkeArr;
        $ENTRIES = new OymPr(d24zkeArr);
    }

    public d24Zke(String str, int i, String str2) {
        this.displayName = str2;
    }

    public static d24Zke valueOf(String str) {
        return (d24Zke) Enum.valueOf(d24Zke.class, str);
    }

    public static d24Zke[] values() {
        return (d24Zke[]) $VALUES.clone();
    }
}
