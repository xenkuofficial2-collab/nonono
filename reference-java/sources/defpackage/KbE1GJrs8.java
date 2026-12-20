package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class KbE1GJrs8 {
    public static final KbE1GJrs8 AAWjF6fH;
    public static final KbE1GJrs8 ADIKda;
    public static final /* synthetic */ KbE1GJrs8[] QVd7WzeM;

    static {
        KbE1GJrs8 kbE1GJrs8 = new KbE1GJrs8("VIEW_APPEAR", 0);
        ADIKda = kbE1GJrs8;
        KbE1GJrs8 kbE1GJrs82 = new KbE1GJrs8("VIEW_DISAPPEAR", 1);
        AAWjF6fH = kbE1GJrs82;
        QVd7WzeM = new KbE1GJrs8[]{kbE1GJrs8, kbE1GJrs82};
    }

    public static KbE1GJrs8 valueOf(String str) {
        return (KbE1GJrs8) Enum.valueOf(KbE1GJrs8.class, str);
    }

    public static KbE1GJrs8[] values() {
        return (KbE1GJrs8[]) QVd7WzeM.clone();
    }
}
