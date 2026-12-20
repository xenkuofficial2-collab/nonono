package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class St4UAfYYV {
    public static final QU1NFV ETXmI;
    public static final /* synthetic */ OymPr LyrUgTu;
    public static final /* synthetic */ St4UAfYYV[] yzolvGg;
    public final float AAWjF6fH;
    public final float ADIKda;
    public final float QVd7WzeM;

    static {
        St4UAfYYV[] st4UAfYYVArr = {new St4UAfYYV("LIGHT", 0, 50.0f, 45.0f, 15.0f), new St4UAfYYV("MEDIUM", 1, 40.0f, 60.0f, 40.0f), new St4UAfYYV("HEAVY", 2, 30.0f, 75.0f, 70.0f)};
        yzolvGg = st4UAfYYVArr;
        LyrUgTu = new OymPr(st4UAfYYVArr);
        ETXmI = new QU1NFV(0);
    }

    public St4UAfYYV(String str, int i, float f, float f2, float f3) {
        this.ADIKda = f;
        this.AAWjF6fH = f2;
        this.QVd7WzeM = f3;
    }

    public static St4UAfYYV valueOf(String str) {
        return (St4UAfYYV) Enum.valueOf(St4UAfYYV.class, str);
    }

    public static St4UAfYYV[] values() {
        return (St4UAfYYV[]) yzolvGg.clone();
    }
}
