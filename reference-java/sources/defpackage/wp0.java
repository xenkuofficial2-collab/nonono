package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class wp0 extends en1 {
    private static final wp0 zzi;
    private long zzb;
    private long zzc;
    private boolean zzd;
    private long zze;
    private long zzf;
    private int zzh;
    private String zza = "";
    private String zzg = "";

    static {
        wp0 wp0Var = new wp0();
        zzi = wp0Var;
        en1.rGxYDgGQl(wp0.class, wp0Var);
    }

    public static vp0 nccOKIk2y() {
        return (vp0) zzi.K9OlLG();
    }

    public final /* synthetic */ void JDp16(long j) {
        this.zze = j;
    }

    public final /* synthetic */ void YjE2wtb2(long j) {
        this.zzc = j;
    }

    public final /* synthetic */ void efpUr(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void j8bBm6Bc(int i) {
        this.zzh = i - 2;
    }

    public final /* synthetic */ void lfEweIeJ(String str) {
        Objects.requireNonNull(str);
        this.zzg = str;
    }

    public final /* synthetic */ void rDKpR1(long j) {
        this.zzf = j;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzi, "\u0004\Ads_b\u0000\u0000\u0001\Ads_b\Ads_b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007\u0005\u0002\u0006\u0002\u0007Ȉ\Ads_b\f", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (YjE2wtb2 == 3) {
            return new wp0();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new vp0(zzi);
    }

    public final /* synthetic */ void wDcZsq(boolean Ads_z) {
        this.zzd = Ads_z;
    }

    public final /* synthetic */ void wG8XtF(long j) {
        this.zzb = j;
    }
}
