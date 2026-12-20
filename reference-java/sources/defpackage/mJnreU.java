package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class mJnreU {
    public static final mJnreU AAWjF6fH;
    public static final mJnreU ADIKda;
    public static final /* synthetic */ mJnreU[] QVd7WzeM;

    static {
        mJnreU mjnreu = new mJnreU("FIRST_PRO_ITEM", 0);
        ADIKda = mjnreu;
        mJnreU mjnreu2 = new mJnreU("LIST", 1);
        AAWjF6fH = mjnreu2;
        QVd7WzeM = new mJnreU[]{mjnreu, mjnreu2};
    }

    public static mJnreU valueOf(String str) {
        return (mJnreU) Enum.valueOf(mJnreU.class, str);
    }

    public static mJnreU[] values() {
        return (mJnreU[]) QVd7WzeM.clone();
    }
}
