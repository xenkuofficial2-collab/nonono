package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class taJn3pNC3 {
    public static final taJn3pNC3 AAWjF6fH;
    public static final taJn3pNC3 ADIKda;
    public static final taJn3pNC3 ETXmI;
    public static final /* synthetic */ taJn3pNC3[] LyrUgTu;
    public static final taJn3pNC3 QVd7WzeM;
    public static final taJn3pNC3 yzolvGg;

    static {
        taJn3pNC3 tajn3pnc3 = new taJn3pNC3("EMPTY_ARRAY", 0);
        ADIKda = tajn3pnc3;
        taJn3pNC3 tajn3pnc32 = new taJn3pNC3("NONEMPTY_ARRAY", 1);
        AAWjF6fH = tajn3pnc32;
        taJn3pNC3 tajn3pnc33 = new taJn3pNC3("EMPTY_OBJECT", 2);
        QVd7WzeM = tajn3pnc33;
        taJn3pNC3 tajn3pnc34 = new taJn3pNC3("DANGLING_KEY", 3);
        ETXmI = tajn3pnc34;
        taJn3pNC3 tajn3pnc35 = new taJn3pNC3("NONEMPTY_OBJECT", 4);
        yzolvGg = tajn3pnc35;
        LyrUgTu = new taJn3pNC3[]{tajn3pnc3, tajn3pnc32, tajn3pnc33, tajn3pnc34, tajn3pnc35, new taJn3pNC3("NULL", 5)};
    }

    public static taJn3pNC3 valueOf(String str) {
        return (taJn3pNC3) Enum.valueOf(taJn3pNC3.class, str);
    }

    public static taJn3pNC3[] values() {
        return (taJn3pNC3[]) LyrUgTu.clone();
    }
}
