package defpackage;

/* loaded from: classes2.dex */
public final class t3 extends en1 {
    private static final t3 zze;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;
    private int zzd = 1000;

    static {
        t3 t3Var = new t3();
        zze = t3Var;
        en1.rGxYDgGQl(t3.class, t3Var);
    }

    public static s3 nccOKIk2y() {
        return (s3) zze.K9OlLG();
    }

    public final void YjE2wtb2(int i) {
        this.zzd = cJndfciT.HFMOOd6dn(i);
        this.zza |= 4;
    }

    public final /* synthetic */ void efpUr(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            b3 b3Var = b3.LyrUgTu;
            return new do1(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zza", "zzb", "zzc", b3Var, "zzd", b3Var});
        }
        if (YjE2wtb2 == 3) {
            return new t3();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new s3(zze);
    }

    public final void wG8XtF(int i) {
        this.zzc = cJndfciT.HFMOOd6dn(i);
        this.zza |= 2;
    }
}
