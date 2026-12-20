package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class mKzeS6D9 {
    public static final mKzeS6D9 AAWjF6fH;
    public static final mKzeS6D9 ADIKda;
    public static final mKzeS6D9 ETXmI;
    public static final /* synthetic */ mKzeS6D9[] LyrUgTu;
    public static final mKzeS6D9 QVd7WzeM;
    public static final mKzeS6D9 yzolvGg;

    static {
        mKzeS6D9 mkzes6d9 = new mKzeS6D9("DESTROYED", 0);
        ADIKda = mkzes6d9;
        mKzeS6D9 mkzes6d92 = new mKzeS6D9("INITIALIZED", 1);
        AAWjF6fH = mkzes6d92;
        mKzeS6D9 mkzes6d93 = new mKzeS6D9("CREATED", 2);
        QVd7WzeM = mkzes6d93;
        mKzeS6D9 mkzes6d94 = new mKzeS6D9("STARTED", 3);
        ETXmI = mkzes6d94;
        mKzeS6D9 mkzes6d95 = new mKzeS6D9("RESUMED", 4);
        yzolvGg = mkzes6d95;
        LyrUgTu = new mKzeS6D9[]{mkzes6d9, mkzes6d92, mkzes6d93, mkzes6d94, mkzes6d95};
    }

    public static mKzeS6D9 valueOf(String str) {
        return (mKzeS6D9) Enum.valueOf(mKzeS6D9.class, str);
    }

    public static mKzeS6D9[] values() {
        return (mKzeS6D9[]) LyrUgTu.clone();
    }
}
