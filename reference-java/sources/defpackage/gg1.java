package defpackage;

/* loaded from: classes2.dex */
public final class gg1 extends en1 {
    private static final gg1 zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        gg1 gg1Var = new gg1();
        zzd = gg1Var;
        en1.rGxYDgGQl(gg1.class, gg1Var);
    }

    public static fg1 efpUr() {
        return (fg1) zzd.K9OlLG();
    }

    public static gg1 wG8XtF() {
        return zzd;
    }

    public final int JDp16() {
        int i = this.zzc;
        int i2 = i != 0 ? i != 1 ? i != 2 ? 0 : 4 : 3 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final /* synthetic */ void YjE2wtb2(qg1 qg1Var) {
        this.zza = qg1Var.f6rOkeW();
    }

    public final /* synthetic */ void lfEweIeJ(int i) {
        this.zzc = i - 2;
    }

    public final qg1 nccOKIk2y() {
        qg1 whjgU = qg1.whjgU(this.zza);
        return whjgU == null ? qg1.UNRECOGNIZED : whjgU;
    }

    public final /* synthetic */ void rDKpR1(int i) {
        this.zzb = i - 2;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (YjE2wtb2 == 3) {
            return new gg1();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new fg1(zzd);
    }

    public final int wDcZsq() {
        int i = this.zzb;
        int i2 = i != 0 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? 0 : 7 : 6 : 5 : 4 : 2;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}
