package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class uxoGxbTU {
    public static final uxoGxbTU AAWjF6fH;
    public static final uxoGxbTU ADIKda;
    public static final /* synthetic */ uxoGxbTU[] QVd7WzeM;

    static {
        uxoGxbTU uxogxbtu = new uxoGxbTU("MOVE", 0);
        ADIKda = uxogxbtu;
        uxoGxbTU uxogxbtu2 = new uxoGxbTU("ROTATE", 1);
        AAWjF6fH = uxogxbtu2;
        QVd7WzeM = new uxoGxbTU[]{uxogxbtu, uxogxbtu2};
    }

    public static uxoGxbTU valueOf(String str) {
        return (uxoGxbTU) Enum.valueOf(uxoGxbTU.class, str);
    }

    public static uxoGxbTU[] values() {
        return (uxoGxbTU[]) QVd7WzeM.clone();
    }
}
