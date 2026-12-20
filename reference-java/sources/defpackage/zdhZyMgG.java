package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class zdhZyMgG {
    public static final zdhZyMgG AAWjF6fH;
    public static final zdhZyMgG ADIKda;
    public static final /* synthetic */ zdhZyMgG[] QVd7WzeM;

    static {
        zdhZyMgG zdhzymgg = new zdhZyMgG("UNAVAILABLE", 0);
        ADIKda = zdhzymgg;
        zdhZyMgG zdhzymgg2 = new zdhZyMgG("FAILED", 1);
        AAWjF6fH = zdhzymgg2;
        QVd7WzeM = new zdhZyMgG[]{zdhzymgg, zdhzymgg2};
    }

    public static zdhZyMgG valueOf(String str) {
        return (zdhZyMgG) Enum.valueOf(zdhZyMgG.class, str);
    }

    public static zdhZyMgG[] values() {
        return (zdhZyMgG[]) QVd7WzeM.clone();
    }
}
