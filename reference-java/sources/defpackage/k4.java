package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class k4 extends en1 {
    private static final k4 zzf;
    private int zza;
    private pm1 zzb;
    private pm1 zzc;
    private pm1 zzd;
    private pm1 zze;

    static {
        k4 k4Var = new k4();
        zzf = k4Var;
        en1.rGxYDgGQl(k4.class, k4Var);
    }

    public k4() {
        nm1 nm1Var = pm1.AAWjF6fH;
        this.zzb = nm1Var;
        this.zzc = nm1Var;
        this.zzd = nm1Var;
        this.zze = nm1Var;
    }

    public static j4 JDp16() {
        return (j4) zzf.K9OlLG();
    }

    public static k4 wDcZsq(byte[] bArr, xm1 xm1Var) {
        en1 kYyJL6z = en1.kYyJL6z(zzf, bArr, bArr.length, xm1Var);
        en1.u7AVZt5(kYyJL6z);
        return (k4) kYyJL6z;
    }

    public final /* synthetic */ void Nz1TwXGk(pm1 pm1Var) {
        Objects.requireNonNull(pm1Var);
        this.zza |= 8;
        this.zze = pm1Var;
    }

    public final pm1 YjE2wtb2() {
        return this.zze;
    }

    public final pm1 efpUr() {
        return this.zzc;
    }

    public final /* synthetic */ void j8bBm6Bc(pm1 pm1Var) {
        Objects.requireNonNull(pm1Var);
        this.zza |= 4;
        this.zzd = pm1Var;
    }

    public final /* synthetic */ void lfEweIeJ(pm1 pm1Var) {
        Objects.requireNonNull(pm1Var);
        this.zza |= 2;
        this.zzc = pm1Var;
    }

    public final pm1 nccOKIk2y() {
        return this.zzb;
    }

    public final /* synthetic */ void rDKpR1(pm1 pm1Var) {
        Objects.requireNonNull(pm1Var);
        this.zza |= 1;
        this.zzb = pm1Var;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (YjE2wtb2 == 3) {
            return new k4();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new j4(zzf);
    }

    public final pm1 wG8XtF() {
        return this.zzd;
    }
}
