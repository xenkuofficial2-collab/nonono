package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IcGbmWj0B {
    public static final IcGbmWj0B AAWjF6fH;
    public static final /* synthetic */ OymPr ETXmI;
    public static final /* synthetic */ IcGbmWj0B[] QVd7WzeM;
    public final String ADIKda;

    static {
        IcGbmWj0B icGbmWj0B = new IcGbmWj0B("CYCLE", 0, "cycle");
        AAWjF6fH = icGbmWj0B;
        IcGbmWj0B[] icGbmWj0BArr = {icGbmWj0B, new IcGbmWj0B("PINGPONG", 1, "pingpong"), new IcGbmWj0B("OFFSET", 2, "offset"), new IcGbmWj0B("CONTINUE", 3, "continue")};
        QVd7WzeM = icGbmWj0BArr;
        ETXmI = new OymPr(icGbmWj0BArr);
    }

    public IcGbmWj0B(String str, int i, String str2) {
        this.ADIKda = str2;
    }

    public static IcGbmWj0B valueOf(String str) {
        return (IcGbmWj0B) Enum.valueOf(IcGbmWj0B.class, str);
    }

    public static IcGbmWj0B[] values() {
        return (IcGbmWj0B[]) QVd7WzeM.clone();
    }
}
