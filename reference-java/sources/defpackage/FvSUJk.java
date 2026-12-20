package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FvSUJk {
    public static final /* synthetic */ FvSUJk[] AAWjF6fH;
    public static final FvSUJk ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    FvSUJk EF0;

    static {
        FvSUJk fvSUJk = new FvSUJk("NONE", 0);
        FvSUJk fvSUJk2 = new FvSUJk("ALL_JSON_OBJECTS", 1);
        FvSUJk fvSUJk3 = new FvSUJk("POLYMORPHIC", 2);
        ADIKda = fvSUJk3;
        AAWjF6fH = new FvSUJk[]{fvSUJk, fvSUJk2, fvSUJk3};
    }

    public static FvSUJk valueOf(String str) {
        return (FvSUJk) Enum.valueOf(FvSUJk.class, str);
    }

    public static FvSUJk[] values() {
        return (FvSUJk[]) AAWjF6fH.clone();
    }
}
