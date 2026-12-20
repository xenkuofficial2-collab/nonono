package defpackage;

/* loaded from: classes2.dex */
public final class mb extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final mb zzh;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        mb mbVar = new mb();
        zzh = mbVar;
        en1.rGxYDgGQl(mb.class, mbVar);
    }

    public static lb efpUr() {
        return (lb) zzh.K9OlLG();
    }

    public final void YjE2wtb2(boolean Ads_z) {
        this.zzd |= 2;
        this.zzf = Ads_z;
    }

    public final void nccOKIk2y(int i) {
        this.zzd |= 4;
        this.zzg = i;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (YjE2wtb2 == 3) {
            return new mb();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new lb(zzh);
    }

    public final void wG8XtF(boolean Ads_z) {
        this.zzd |= 1;
        this.zze = Ads_z;
    }
}
