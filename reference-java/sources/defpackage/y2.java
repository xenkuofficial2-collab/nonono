package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class y2 extends en1 {
    private static final y2 zzj;
    private int zza;
    private int zzb;
    private boolean zze;
    private l3 zzg;
    private o3 zzh;
    private boolean zzi;
    private boolean zzc = true;
    private String zzd = "unknown_host";
    private boolean zzf = true;

    static {
        y2 y2Var = new y2();
        zzj = y2Var;
        en1.rGxYDgGQl(y2.class, y2Var);
    }

    public static x2 wDcZsq() {
        return (x2) zzj.K9OlLG();
    }

    public final /* synthetic */ void JDp16(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    public final void YjE2wtb2() {
        if (this.zzh == null) {
            int i = o3.f6rOkeW;
        }
    }

    public final boolean efpUr() {
        return this.zze;
    }

    public final String nccOKIk2y() {
        return this.zzd;
    }

    public final /* synthetic */ void rDKpR1(boolean Ads_z) {
        this.zza |= 8;
        this.zze = Ads_z;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzj, "\u0004\Ads_b\u0000\u0001\u0001\Ads_b\Ads_b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", b3.whjgU, "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (YjE2wtb2 == 3) {
            return new y2();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new x2(zzj);
    }

    public final l3 wG8XtF() {
        l3 l3Var = this.zzg;
        return l3Var == null ? l3.YjE2wtb2() : l3Var;
    }
}
