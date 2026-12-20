package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class YYByktSmx {
    public static final YYByktSmx AAWjF6fH;
    public static final YYByktSmx ADIKda;
    public static final /* synthetic */ YYByktSmx[] QVd7WzeM;

    static {
        YYByktSmx yYByktSmx = new YYByktSmx("INTERPOLATE", 0);
        ADIKda = yYByktSmx;
        YYByktSmx yYByktSmx2 = new YYByktSmx("HOLD", 1);
        AAWjF6fH = yYByktSmx2;
        QVd7WzeM = new YYByktSmx[]{yYByktSmx, yYByktSmx2};
    }

    public static YYByktSmx valueOf(String str) {
        return (YYByktSmx) Enum.valueOf(YYByktSmx.class, str);
    }

    public static YYByktSmx[] values() {
        return (YYByktSmx[]) QVd7WzeM.clone();
    }
}
