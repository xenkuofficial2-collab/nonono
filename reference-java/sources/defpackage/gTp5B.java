package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class gTp5B {
    public static final gTp5B ETXmI;
    public static final /* synthetic */ OymPr LyrUgTu;
    public static final gTp5B QVd7WzeM;
    public static final /* synthetic */ gTp5B[] yzolvGg;
    public final String AAWjF6fH;
    public final String ADIKda;

    static {
        gTp5B gtp5b = new gTp5B("ENGLISH", "en", 0, "English");
        QVd7WzeM = gtp5b;
        gTp5B gtp5b2 = new gTp5B("INDONESIAN", "id", 1, "Bahasa Indonesia");
        ETXmI = gtp5b2;
        gTp5B[] gtp5bArr = {gtp5b, gtp5b2};
        yzolvGg = gtp5bArr;
        LyrUgTu = new OymPr(gtp5bArr);
    }

    public gTp5B(String str, String str2, int i, String str3) {
        this.ADIKda = str2;
        this.AAWjF6fH = str3;
    }

    public static gTp5B valueOf(String str) {
        return (gTp5B) Enum.valueOf(gTp5B.class, str);
    }

    public static gTp5B[] values() {
        return (gTp5B[]) yzolvGg.clone();
    }
}
