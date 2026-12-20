package defpackage;

/* loaded from: classes2.dex */
public final class dc extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final dc zzv;
    private int zzi;
    private za zzk;
    private int zzl;
    private bb zzm;
    private int zzn;
    private String zzj = "";
    private int zzo = 1000;
    private int zzp = 1000;
    private int zzu = 1000;

    static {
        dc dcVar = new dc();
        zzv = dcVar;
        en1.rGxYDgGQl(dc.class, dcVar);
    }

    public static dc nccOKIk2y() {
        return zzv;
    }

    public final void efpUr(String str) {
        this.zzi |= 1;
        this.zzj = str;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            b3 b3Var = b3.u7AVZt5;
            return new do1(zzv, "\u0004\Ads_b\u0000\u0001\u0001\Ads_b\Ads_b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\Ads_b᠌\u0007", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", b3Var, "zzp", b3Var, "zzu", b3Var});
        }
        if (YjE2wtb2 == 3) {
            return new dc();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new cc(zzv);
    }

    public final void wG8XtF(bb bbVar) {
        this.zzm = bbVar;
        this.zzi |= 8;
    }
}
