package defpackage;

/* loaded from: classes2.dex */
public final class e8 extends en1 {
    private static final e8 zzd;
    private int zza;
    private j8 zzb;
    private pm1 zzc = pm1.AAWjF6fH;

    static {
        e8 e8Var = new e8();
        zzd = e8Var;
        en1.rGxYDgGQl(e8.class, e8Var);
    }

    public static e8 wDcZsq() {
        return zzd;
    }

    public final pm1 YjE2wtb2() {
        return this.zzc;
    }

    public final j8 efpUr() {
        j8 j8Var = this.zzb;
        return j8Var == null ? j8.YjE2wtb2() : j8Var;
    }

    public final boolean nccOKIk2y() {
        return (this.zza & 1) != 0;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (YjE2wtb2 == 3) {
            return new e8();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new d3(zzd);
    }

    public final boolean wG8XtF() {
        return (this.zza & 2) != 0;
    }
}
