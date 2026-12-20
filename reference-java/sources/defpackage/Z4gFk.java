package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Z4gFk {
    public static final Z4gFk AAWjF6fH;
    public static final Z4gFk ADIKda;
    public static final /* synthetic */ Z4gFk[] QVd7WzeM;

    static {
        Z4gFk z4gFk = new Z4gFk("LINEAR", 0);
        ADIKda = z4gFk;
        Z4gFk z4gFk2 = new Z4gFk("RADIAL", 1);
        AAWjF6fH = z4gFk2;
        QVd7WzeM = new Z4gFk[]{z4gFk, z4gFk2};
    }

    public static Z4gFk valueOf(String str) {
        return (Z4gFk) Enum.valueOf(Z4gFk.class, str);
    }

    public static Z4gFk[] values() {
        return (Z4gFk[]) QVd7WzeM.clone();
    }
}
