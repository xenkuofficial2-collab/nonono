package defpackage;

/* loaded from: classes2.dex */
public final class h5 extends en1 {
    private static final h5 zze;
    private int zza;
    private long zzb;
    private String zzc = "";
    private pm1 zzd = pm1.AAWjF6fH;

    static {
        h5 h5Var = new h5();
        zze = h5Var;
        en1.rGxYDgGQl(h5.class, h5Var);
    }

    public static h5 rDKpR1() {
        return zze;
    }

    public final pm1 JDp16() {
        return this.zzd;
    }

    public final String YjE2wtb2() {
        return this.zzc;
    }

    public final long efpUr() {
        return this.zzb;
    }

    public final boolean nccOKIk2y() {
        return (this.zza & 1) != 0;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zze, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (YjE2wtb2 == 3) {
            return new h5();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new d3(zze);
    }

    public final boolean wDcZsq() {
        return (this.zza & 4) != 0;
    }

    public final boolean wG8XtF() {
        return (this.zza & 2) != 0;
    }
}
