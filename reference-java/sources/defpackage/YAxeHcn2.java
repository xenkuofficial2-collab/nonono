package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class YAxeHcn2 {
    public static final YAxeHcn2 AAWjF6fH;
    public static final YAxeHcn2 ADIKda;
    public static final YAxeHcn2 ETXmI;
    public static final /* synthetic */ YAxeHcn2[] LyrUgTu;
    public static final YAxeHcn2 QVd7WzeM;
    public static final YAxeHcn2 yzolvGg;

    static {
        YAxeHcn2 yAxeHcn2 = new YAxeHcn2("COMPOSITED", 0);
        ADIKda = yAxeHcn2;
        YAxeHcn2 yAxeHcn22 = new YAxeHcn2("INCOMPLETE", 1);
        AAWjF6fH = yAxeHcn22;
        YAxeHcn2 yAxeHcn23 = new YAxeHcn2("VERIFIED", 2);
        QVd7WzeM = yAxeHcn23;
        YAxeHcn2 yAxeHcn24 = new YAxeHcn2("SKIPPED", 3);
        ETXmI = yAxeHcn24;
        YAxeHcn2 yAxeHcn25 = new YAxeHcn2("PARKED", 4);
        yzolvGg = yAxeHcn25;
        LyrUgTu = new YAxeHcn2[]{yAxeHcn2, yAxeHcn22, yAxeHcn23, yAxeHcn24, yAxeHcn25};
    }

    public static YAxeHcn2 valueOf(String str) {
        return (YAxeHcn2) Enum.valueOf(YAxeHcn2.class, str);
    }

    public static YAxeHcn2[] values() {
        return (YAxeHcn2[]) LyrUgTu.clone();
    }
}
