package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class YumGXjehA {
    public static final YumGXjehA AAWjF6fH;
    public static final YumGXjehA ADIKda;
    public static final /* synthetic */ YumGXjehA[] QVd7WzeM;

    static {
        YumGXjehA yumGXjehA = new YumGXjehA("MAIN", 0);
        ADIKda = yumGXjehA;
        YumGXjehA yumGXjehA2 = new YumGXjehA("POLE", 1);
        AAWjF6fH = yumGXjehA2;
        QVd7WzeM = new YumGXjehA[]{yumGXjehA, yumGXjehA2};
    }

    public static YumGXjehA valueOf(String str) {
        return (YumGXjehA) Enum.valueOf(YumGXjehA.class, str);
    }

    public static YumGXjehA[] values() {
        return (YumGXjehA[]) QVd7WzeM.clone();
    }
}
