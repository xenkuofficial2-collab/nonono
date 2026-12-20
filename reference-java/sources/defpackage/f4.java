package defpackage;

/* loaded from: classes2.dex */
public final class f4 extends en1 {
    private static final f4 zzj;
    private int zza;
    private long zzb = -1;
    private long zzc = -1;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;

    static {
        f4 f4Var = new f4();
        zzj = f4Var;
        en1.rGxYDgGQl(f4.class, f4Var);
    }

    public static e4 nccOKIk2y() {
        return (e4) zzj.K9OlLG();
    }

    public final /* synthetic */ void JDp16(long j) {
        this.zza |= 32;
        this.zzg = j;
    }

    public final /* synthetic */ void YjE2wtb2(long j) {
        this.zza |= 8;
        this.zze = j;
    }

    public final /* synthetic */ void efpUr(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzj, "\u0001\Ads_b\u0000\u0001\u0001\Ads_b\Ads_b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (YjE2wtb2 == 3) {
            return new f4();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new e4(zzj);
    }

    public final /* synthetic */ void wDcZsq(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    public final /* synthetic */ void wG8XtF(long j) {
        this.zza |= 4;
        this.zzd = j;
    }
}
