package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class l8 extends en1 {
    private static final l8 zzg;
    private int zza;
    private String zzb = "";
    private String zzc = "";
    private long zzd;
    private long zze;
    private long zzf;

    static {
        l8 l8Var = new l8();
        zzg = l8Var;
        en1.rGxYDgGQl(l8.class, l8Var);
    }

    public static l8 JDp16(nm1 nm1Var) {
        l8 l8Var = zzg;
        xm1 xm1Var = xm1.f6rOkeW;
        int i = jm1.f6rOkeW;
        en1 yzolvGg = en1.yzolvGg(l8Var, nm1Var, xm1.whjgU);
        en1.u7AVZt5(yzolvGg);
        return (l8) yzolvGg;
    }

    public static l8 j8bBm6Bc() {
        return zzg;
    }

    public static k8 lfEweIeJ() {
        return (k8) zzg.K9OlLG();
    }

    public static l8 rDKpR1(nm1 nm1Var, xm1 xm1Var) {
        return (l8) en1.yzolvGg(zzg, nm1Var, xm1Var);
    }

    public final /* synthetic */ void BeCsUfuE(long j) {
        this.zza |= 4;
        this.zzd = j;
    }

    public final /* synthetic */ void HyZdy(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    public final /* synthetic */ void IexGxNR(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void Nz1TwXGk(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    public final long YjE2wtb2() {
        return this.zze;
    }

    public final String efpUr() {
        return this.zzc;
    }

    public final /* synthetic */ void jFnKp(long j) {
        this.zza |= 8;
        this.zze = j;
    }

    public final String nccOKIk2y() {
        return this.zzb;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzg, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (YjE2wtb2 == 3) {
            return new l8();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new k8(zzg);
    }

    public final long wDcZsq() {
        return this.zzf;
    }

    public final long wG8XtF() {
        return this.zzd;
    }
}
