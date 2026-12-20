package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class wvdViqo9 {
    public static final wvdViqo9 AAWjF6fH;
    public static final wvdViqo9 ADIKda;
    public static final /* synthetic */ wvdViqo9[] ETXmI;
    public static final wvdViqo9 QVd7WzeM;

    static {
        wvdViqo9 wvdviqo9 = new wvdViqo9("ContinueTraversal", 0);
        ADIKda = wvdviqo9;
        wvdViqo9 wvdviqo92 = new wvdViqo9("SkipSubtreeAndContinueTraversal", 1);
        AAWjF6fH = wvdviqo92;
        wvdViqo9 wvdviqo93 = new wvdViqo9("CancelTraversal", 2);
        QVd7WzeM = wvdviqo93;
        ETXmI = new wvdViqo9[]{wvdviqo9, wvdviqo92, wvdviqo93};
    }

    public static wvdViqo9 valueOf(String str) {
        return (wvdViqo9) Enum.valueOf(wvdViqo9.class, str);
    }

    public static wvdViqo9[] values() {
        return (wvdViqo9[]) ETXmI.clone();
    }
}
