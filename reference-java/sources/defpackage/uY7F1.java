package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class uY7F1 {
    public static final uY7F1 AAWjF6fH;
    public static final uY7F1 ADIKda;
    public static final /* synthetic */ uY7F1[] QVd7WzeM;

    static {
        uY7F1 uy7f1 = new uY7F1("A", 0);
        ADIKda = uy7f1;
        uY7F1 uy7f12 = new uY7F1("B", 1);
        AAWjF6fH = uy7f12;
        QVd7WzeM = new uY7F1[]{uy7f1, uy7f12};
    }

    public static uY7F1 valueOf(String str) {
        return (uY7F1) Enum.valueOf(uY7F1.class, str);
    }

    public static uY7F1[] values() {
        return (uY7F1[]) QVd7WzeM.clone();
    }
}
