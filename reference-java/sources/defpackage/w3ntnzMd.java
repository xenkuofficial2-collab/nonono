package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class w3ntnzMd {
    public static final w3ntnzMd AAWjF6fH;
    public static final w3ntnzMd ADIKda;
    public static final /* synthetic */ w3ntnzMd[] ETXmI;
    public static final w3ntnzMd QVd7WzeM;

    static {
        w3ntnzMd w3ntnzmd = new w3ntnzMd("LOADING", 0);
        ADIKda = w3ntnzmd;
        w3ntnzMd w3ntnzmd2 = new w3ntnzMd("READY", 1);
        AAWjF6fH = w3ntnzmd2;
        w3ntnzMd w3ntnzmd3 = new w3ntnzMd("FAILED", 2);
        QVd7WzeM = w3ntnzmd3;
        ETXmI = new w3ntnzMd[]{w3ntnzmd, w3ntnzmd2, w3ntnzmd3};
    }

    public static w3ntnzMd valueOf(String str) {
        return (w3ntnzMd) Enum.valueOf(w3ntnzMd.class, str);
    }

    public static w3ntnzMd[] values() {
        return (w3ntnzMd[]) ETXmI.clone();
    }
}
