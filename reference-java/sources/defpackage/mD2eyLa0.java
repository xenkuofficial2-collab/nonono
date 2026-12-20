package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class mD2eyLa0 {
    public static final mD2eyLa0 ETXmI;
    public static final /* synthetic */ OymPr K9OlLG;
    public static final mD2eyLa0 LyrUgTu;
    public static final mD2eyLa0 QVd7WzeM;
    public static final /* synthetic */ mD2eyLa0[] wZgCypW;
    public static final mD2eyLa0 yzolvGg;
    public final char AAWjF6fH;
    public final char ADIKda;

    static {
        mD2eyLa0 md2eyla0 = new mD2eyLa0("OBJ", 0, '{', '}');
        QVd7WzeM = md2eyla0;
        mD2eyLa0 md2eyla02 = new mD2eyLa0("LIST", 1, '[', ']');
        ETXmI = md2eyla02;
        mD2eyLa0 md2eyla03 = new mD2eyLa0("MAP", 2, '{', '}');
        yzolvGg = md2eyla03;
        mD2eyLa0 md2eyla04 = new mD2eyLa0("POLY_OBJ", 3, '[', ']');
        LyrUgTu = md2eyla04;
        mD2eyLa0[] md2eyla0Arr = {md2eyla0, md2eyla02, md2eyla03, md2eyla04};
        wZgCypW = md2eyla0Arr;
        K9OlLG = new OymPr(md2eyla0Arr);
    }

    public mD2eyLa0(String str, int i, char c, char c2) {
        this.ADIKda = c;
        this.AAWjF6fH = c2;
    }

    public static mD2eyLa0 valueOf(String str) {
        return (mD2eyLa0) Enum.valueOf(mD2eyLa0.class, str);
    }

    public static mD2eyLa0[] values() {
        return (mD2eyLa0[]) wZgCypW.clone();
    }
}
