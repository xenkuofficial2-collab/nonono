package defpackage;

/* loaded from: classes2.dex */
public final class gh1 extends en1 {
    private static final gh1 zzf;
    private int zza;
    private ah1 zzb;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        gh1 gh1Var = new gh1();
        zzf = gh1Var;
        en1.rGxYDgGQl(gh1.class, gh1Var);
    }

    public static fh1 wG8XtF() {
        return (fh1) zzf.K9OlLG();
    }

    public final int JDp16() {
        int i = this.zzc;
        int i2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? 0 : 5 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final /* synthetic */ void YjE2wtb2(ah1 ah1Var) {
        this.zzb = ah1Var;
        this.zza |= 1;
    }

    public final int efpUr() {
        return this.zzd;
    }

    public final /* synthetic */ void j8bBm6Bc(int i) {
        this.zze = i - 2;
    }

    public final void lfEweIeJ(int i) {
        if (i != 1) {
            this.zzc = i - 2;
        } else {
            mn1.f6rOkeW();
            throw null;
        }
    }

    public final ah1 nccOKIk2y() {
        ah1 ah1Var = this.zzb;
        return ah1Var == null ? ah1.YjE2wtb2() : ah1Var;
    }

    public final int rDKpR1() {
        int rj2oTU = EffectDef_t4HKSl2w.rj2oTU(this.zze);
        if (rj2oTU == 0) {
            return 1;
        }
        return rj2oTU;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzf, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (YjE2wtb2 == 3) {
            return new gh1();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new fh1(zzf);
    }

    public final /* synthetic */ void wDcZsq(int i) {
        this.zzd = i;
    }
}
