package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e92Mkzi {
    public static final e92Mkzi AAWjF6fH;
    public static final e92Mkzi ADIKda;
    public static final /* synthetic */ e92Mkzi[] QVd7WzeM;

    static {
        e92Mkzi e92mkzi = new e92Mkzi("SHOW_ORIGINAL", 0);
        ADIKda = e92mkzi;
        e92Mkzi e92mkzi2 = new e92Mkzi("SHOW_TRANSLATED", 1);
        AAWjF6fH = e92mkzi2;
        QVd7WzeM = new e92Mkzi[]{e92mkzi, e92mkzi2};
    }

    public static e92Mkzi valueOf(String str) {
        return (e92Mkzi) Enum.valueOf(e92Mkzi.class, str);
    }

    public static e92Mkzi[] values() {
        return (e92Mkzi[]) QVd7WzeM.clone();
    }
}
