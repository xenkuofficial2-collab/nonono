package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class tkc1Zgxs3 {
    public static final /* synthetic */ tkc1Zgxs3[] AAWjF6fH;
    public static final tkc1Zgxs3 ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    tkc1Zgxs3 EF0;

    static {
        tkc1Zgxs3 tkc1zgxs3 = new tkc1Zgxs3("AsConic", 0);
        tkc1Zgxs3 tkc1zgxs32 = new tkc1Zgxs3("AsQuadratics", 1);
        ADIKda = tkc1zgxs32;
        AAWjF6fH = new tkc1Zgxs3[]{tkc1zgxs3, tkc1zgxs32};
    }

    public static tkc1Zgxs3 valueOf(String str) {
        return (tkc1Zgxs3) Enum.valueOf(tkc1Zgxs3.class, str);
    }

    public static tkc1Zgxs3[] values() {
        return (tkc1Zgxs3[]) AAWjF6fH.clone();
    }
}
