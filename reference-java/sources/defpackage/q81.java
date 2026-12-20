package defpackage;

/* loaded from: classes2.dex */
public final class q81 extends en1 {
    private static final q81 zzd;
    private int zza;
    private long zzb;
    private int zzc;

    static {
        q81 q81Var = new q81();
        zzd = q81Var;
        en1.rGxYDgGQl(q81.class, q81Var);
    }

    public static p81 nccOKIk2y() {
        return (p81) zzd.K9OlLG();
    }

    public final /* synthetic */ void efpUr(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", b3.wDcZsq});
        }
        if (YjE2wtb2 == 3) {
            return new q81();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new p81(zzd);
    }

    public final /* synthetic */ void wG8XtF(int i) {
        this.zzc = i - 1;
        this.zza |= 2;
    }
}
