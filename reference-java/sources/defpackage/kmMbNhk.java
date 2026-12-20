package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class kmMbNhk {
    public static final /* synthetic */ kmMbNhk[] AAWjF6fH;
    public static final kmMbNhk ADIKda;

    static {
        kmMbNhk kmmbnhk = new kmMbNhk("Default", 0);
        ADIKda = kmmbnhk;
        AAWjF6fH = new kmMbNhk[]{kmmbnhk, new kmMbNhk("UserInput", 1), new kmMbNhk("PreventUserInput", 2)};
    }

    public static kmMbNhk valueOf(String str) {
        return (kmMbNhk) Enum.valueOf(kmMbNhk.class, str);
    }

    public static kmMbNhk[] values() {
        return (kmMbNhk[]) AAWjF6fH.clone();
    }
}
