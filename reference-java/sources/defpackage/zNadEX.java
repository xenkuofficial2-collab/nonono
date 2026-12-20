package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class zNadEX {
    public static final zNadEX AAWjF6fH;
    public static final zNadEX ADIKda;
    public static final zNadEX ETXmI;
    public static final zNadEX QVd7WzeM;
    public static final /* synthetic */ zNadEX[] yzolvGg;

    static {
        zNadEX znadex = new zNadEX("DRAG_VERTEX", 0);
        ADIKda = znadex;
        zNadEX znadex2 = new zNadEX("DRAG_HANDLE", 1);
        AAWjF6fH = znadex2;
        zNadEX znadex3 = new zNadEX("PEN_ADD", 2);
        QVd7WzeM = znadex3;
        zNadEX znadex4 = new zNadEX("PAN", 3);
        ETXmI = znadex4;
        yzolvGg = new zNadEX[]{znadex, znadex2, znadex3, znadex4};
    }

    public static zNadEX valueOf(String str) {
        return (zNadEX) Enum.valueOf(zNadEX.class, str);
    }

    public static zNadEX[] values() {
        return (zNadEX[]) yzolvGg.clone();
    }
}
