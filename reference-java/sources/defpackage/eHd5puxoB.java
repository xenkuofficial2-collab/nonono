package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class eHd5puxoB {
    public static final /* synthetic */ eHd5puxoB[] AAWjF6fH;
    public static final eHd5puxoB ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    eHd5puxoB EF0;

    static {
        eHd5puxoB ehd5puxob = new eHd5puxoB("UNKNOWN", 0);
        eHd5puxoB ehd5puxob2 = new eHd5puxoB("ANDROID_FIREBASE", 1);
        ADIKda = ehd5puxob2;
        AAWjF6fH = new eHd5puxoB[]{ehd5puxob, ehd5puxob2};
    }

    public static eHd5puxoB valueOf(String str) {
        return (eHd5puxoB) Enum.valueOf(eHd5puxoB.class, str);
    }

    public static eHd5puxoB[] values() {
        return (eHd5puxoB[]) AAWjF6fH.clone();
    }
}
