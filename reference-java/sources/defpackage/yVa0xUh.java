package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yVa0xUh {
    public static final yVa0xUh ETXmI;
    public static final /* synthetic */ OymPr LyrUgTu;
    public static final QU1NFV QVd7WzeM;
    public static final /* synthetic */ yVa0xUh[] yzolvGg;
    public final Float AAWjF6fH;
    public final String ADIKda;

    static {
        yVa0xUh yva0xuh = new yVa0xUh("SMALLER", 0, "smaller", Float.valueOf(0.7f));
        yVa0xUh yva0xuh2 = new yVa0xUh("SMALL", 1, "small", Float.valueOf(0.85f));
        yVa0xUh yva0xuh3 = new yVa0xUh("AUTO", 2, "auto", Float.valueOf(1.0f));
        yVa0xUh[] yva0xuhArr = {yva0xuh, yva0xuh2, yva0xuh3, new yVa0xUh("LARGE", 3, "large", Float.valueOf(1.15f)), new yVa0xUh("LARGER", 4, "larger", Float.valueOf(1.3f)), new yVa0xUh("SYSTEM", 5, "system", null)};
        yzolvGg = yva0xuhArr;
        LyrUgTu = new OymPr(yva0xuhArr);
        QVd7WzeM = new QU1NFV(13);
        ETXmI = yva0xuh3;
    }

    public yVa0xUh(String str, int i, String str2, Float f) {
        this.ADIKda = str2;
        this.AAWjF6fH = f;
    }

    public static yVa0xUh valueOf(String str) {
        return (yVa0xUh) Enum.valueOf(yVa0xUh.class, str);
    }

    public static yVa0xUh[] values() {
        return (yVa0xUh[]) yzolvGg.clone();
    }
}
