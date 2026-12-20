package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lrIgohtC {
    public static final /* synthetic */ lrIgohtC[] AAWjF6fH;
    public static final lrIgohtC ADIKda;

    static {
        lrIgohtC lrigohtc = new lrIgohtC("Dismissed", 0);
        ADIKda = lrigohtc;
        AAWjF6fH = new lrIgohtC[]{lrigohtc, new lrIgohtC("ActionPerformed", 1)};
    }

    public static lrIgohtC valueOf(String str) {
        return (lrIgohtC) Enum.valueOf(lrIgohtC.class, str);
    }

    public static lrIgohtC[] values() {
        return (lrIgohtC[]) AAWjF6fH.clone();
    }
}
