package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class XD4qzL8 {
    public static final XD4qzL8 AAWjF6fH;
    public static final XD4qzL8 ADIKda;
    public static final XD4qzL8 ETXmI;
    public static final /* synthetic */ XD4qzL8[] K9OlLG;
    public static final XD4qzL8 LyrUgTu;
    public static final XD4qzL8 QVd7WzeM;
    public static final XD4qzL8 wZgCypW;
    public static final XD4qzL8 yzolvGg;

    static {
        XD4qzL8 xD4qzL8 = new XD4qzL8("NOT_PSD", 0);
        ADIKda = xD4qzL8;
        XD4qzL8 xD4qzL82 = new XD4qzL8("PSB", 1);
        AAWjF6fH = xD4qzL82;
        XD4qzL8 xD4qzL83 = new XD4qzL8("BIT_DEPTH", 2);
        QVd7WzeM = xD4qzL83;
        XD4qzL8 xD4qzL84 = new XD4qzL8("COLOR_MODE", 3);
        ETXmI = xD4qzL84;
        XD4qzL8 xD4qzL85 = new XD4qzL8("ZIP", 4);
        yzolvGg = xD4qzL85;
        XD4qzL8 xD4qzL86 = new XD4qzL8("TOO_LARGE", 5);
        LyrUgTu = xD4qzL86;
        XD4qzL8 xD4qzL87 = new XD4qzL8("CORRUPT", 6);
        wZgCypW = xD4qzL87;
        K9OlLG = new XD4qzL8[]{xD4qzL8, xD4qzL82, xD4qzL83, xD4qzL84, xD4qzL85, xD4qzL86, xD4qzL87};
    }

    public static XD4qzL8 valueOf(String str) {
        return (XD4qzL8) Enum.valueOf(XD4qzL8.class, str);
    }

    public static XD4qzL8[] values() {
        return (XD4qzL8[]) K9OlLG.clone();
    }
}
