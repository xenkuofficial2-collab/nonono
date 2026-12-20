package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ZoqPy801 {
    public static final /* synthetic */ ZoqPy801[] AAWjF6fH;
    public static final ZoqPy801 ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    ZoqPy801 EF0;

    static {
        ZoqPy801 zoqPy801 = new ZoqPy801("IMAGE", 0);
        ZoqPy801 zoqPy8012 = new ZoqPy801("VIDEO", 1);
        ZoqPy801 zoqPy8013 = new ZoqPy801("AUDIO", 2);
        ADIKda = zoqPy8013;
        AAWjF6fH = new ZoqPy801[]{zoqPy801, zoqPy8012, zoqPy8013};
    }

    public static ZoqPy801 valueOf(String str) {
        return (ZoqPy801) Enum.valueOf(ZoqPy801.class, str);
    }

    public static ZoqPy801[] values() {
        return (ZoqPy801[]) AAWjF6fH.clone();
    }
}
