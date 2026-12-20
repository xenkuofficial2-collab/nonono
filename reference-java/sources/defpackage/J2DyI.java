package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class J2DyI {
    public static final J2DyI AAWjF6fH;
    public static final J2DyI ADIKda;
    public static final /* synthetic */ J2DyI[] ETXmI;
    public static final J2DyI QVd7WzeM;

    static {
        J2DyI j2DyI = new J2DyI("BODY", 0);
        ADIKda = j2DyI;
        J2DyI j2DyI2 = new J2DyI("FINGER", 1);
        AAWjF6fH = j2DyI2;
        J2DyI j2DyI3 = new J2DyI("OTHER", 2);
        QVd7WzeM = j2DyI3;
        ETXmI = new J2DyI[]{j2DyI, j2DyI2, j2DyI3};
    }

    public static J2DyI valueOf(String str) {
        return (J2DyI) Enum.valueOf(J2DyI.class, str);
    }

    public static J2DyI[] values() {
        return (J2DyI[]) ETXmI.clone();
    }
}
