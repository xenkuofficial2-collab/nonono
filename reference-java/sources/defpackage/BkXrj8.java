package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BkXrj8 {
    public static final BkXrj8 AAWjF6fH;
    public static final BkXrj8 ADIKda;
    public static final BkXrj8 ETXmI;
    public static final /* synthetic */ BkXrj8[] LyrUgTu;
    public static final BkXrj8 QVd7WzeM;
    public static final BkXrj8 yzolvGg;

    static {
        BkXrj8 bkXrj8 = new BkXrj8("DISABLED", 0);
        ADIKda = bkXrj8;
        BkXrj8 bkXrj82 = new BkXrj8("LOADING", 1);
        AAWjF6fH = bkXrj82;
        BkXrj8 bkXrj83 = new BkXrj8("READY", 2);
        QVd7WzeM = bkXrj83;
        BkXrj8 bkXrj84 = new BkXrj8("LIMITED", 3);
        ETXmI = bkXrj84;
        BkXrj8 bkXrj85 = new BkXrj8("FAILED", 4);
        yzolvGg = bkXrj85;
        LyrUgTu = new BkXrj8[]{bkXrj8, bkXrj82, bkXrj83, bkXrj84, bkXrj85};
    }

    public static BkXrj8 valueOf(String str) {
        return (BkXrj8) Enum.valueOf(BkXrj8.class, str);
    }

    public static BkXrj8[] values() {
        return (BkXrj8[]) LyrUgTu.clone();
    }
}
