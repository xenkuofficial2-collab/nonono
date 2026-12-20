package defpackage;

/* loaded from: classes2.dex */
public final class d8 extends en1 {
    private static final d8 zze;
    private int zza;
    private l8 zzb;
    private pm1 zzc;
    private pm1 zzd;

    static {
        d8 d8Var = new d8();
        zze = d8Var;
        en1.rGxYDgGQl(d8.class, d8Var);
    }

    public d8() {
        nm1 nm1Var = pm1.AAWjF6fH;
        this.zzc = nm1Var;
        this.zzd = nm1Var;
    }

    public static d8 YjE2wtb2(nm1 nm1Var, xm1 xm1Var) {
        return (d8) en1.yzolvGg(zze, nm1Var, xm1Var);
    }

    public static d8 wDcZsq(byte[] bArr, xm1 xm1Var) {
        en1 kYyJL6z = en1.kYyJL6z(zze, bArr, bArr.length, xm1Var);
        en1.u7AVZt5(kYyJL6z);
        return (d8) kYyJL6z;
    }

    public final pm1 efpUr() {
        return this.zzc;
    }

    public final l8 nccOKIk2y() {
        l8 l8Var = this.zzb;
        return l8Var == null ? l8.j8bBm6Bc() : l8Var;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (YjE2wtb2 == 3) {
            return new d8();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new d3(zze);
    }

    public final pm1 wG8XtF() {
        return this.zzd;
    }
}
