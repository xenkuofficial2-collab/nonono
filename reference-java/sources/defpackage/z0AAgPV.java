package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class z0AAgPV {
    public static final z0AAgPV AAWjF6fH;
    public static final z0AAgPV ADIKda;
    public static final /* synthetic */ z0AAgPV[] QVd7WzeM;

    static {
        z0AAgPV z0aagpv = new z0AAgPV("FLOOR", 0);
        ADIKda = z0aagpv;
        z0AAgPV z0aagpv2 = new z0AAgPV("FOG", 1);
        AAWjF6fH = z0aagpv2;
        QVd7WzeM = new z0AAgPV[]{z0aagpv, z0aagpv2};
    }

    public static z0AAgPV valueOf(String str) {
        return (z0AAgPV) Enum.valueOf(z0AAgPV.class, str);
    }

    public static z0AAgPV[] values() {
        return (z0AAgPV[]) QVd7WzeM.clone();
    }
}
