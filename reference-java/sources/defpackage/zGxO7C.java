package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class zGxO7C {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ zGxO7C[] $VALUES;
    public static final zGxO7C AE;
    public static final zGxO7C EVO;

    static {
        zGxO7C zgxo7c = new zGxO7C("EVO", 0);
        EVO = zgxo7c;
        zGxO7C zgxo7c2 = new zGxO7C("AE", 1);
        AE = zgxo7c2;
        zGxO7C[] zgxo7cArr = {zgxo7c, zgxo7c2};
        $VALUES = zgxo7cArr;
        $ENTRIES = new OymPr(zgxo7cArr);
    }

    public static zGxO7C valueOf(String str) {
        return (zGxO7C) Enum.valueOf(zGxO7C.class, str);
    }

    public static zGxO7C[] values() {
        return (zGxO7C[]) $VALUES.clone();
    }
}
