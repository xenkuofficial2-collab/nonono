package defpackage;

/* loaded from: classes2.dex */
public final class bb extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final bb zzh;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        bb bbVar = new bb();
        zzh = bbVar;
        en1.rGxYDgGQl(bb.class, bbVar);
    }

    public static ab efpUr() {
        return (ab) zzh.K9OlLG();
    }

    public final void YjE2wtb2(int i) {
        this.zzd |= 2;
        this.zzf = i;
    }

    public final void nccOKIk2y(int i) {
        this.zzd |= 4;
        this.zzg = i;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (YjE2wtb2 == 3) {
            return new bb();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new ab(zzh);
    }

    public final void wG8XtF(int i) {
        this.zzd |= 1;
        this.zze = i;
    }
}
