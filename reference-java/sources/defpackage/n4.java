package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class n4 extends en1 {
    private static final n4 zzi;
    private int zza;
    private long zzd;
    private long zzf;
    private long zzg;
    private String zzb = "";
    private String zzc = "";
    private String zze = "D";
    private String zzh = "";

    static {
        n4 n4Var = new n4();
        zzi = n4Var;
        en1.rGxYDgGQl(n4.class, n4Var);
    }

    public static m4 nccOKIk2y() {
        return (m4) zzi.K9OlLG();
    }

    public final /* synthetic */ void JDp16(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    public final /* synthetic */ void YjE2wtb2(long j) {
        this.zza |= 4;
        this.zzd = j;
    }

    public final /* synthetic */ void efpUr(String str) {
        this.zza |= 1;
        this.zzb = str;
    }

    public final /* synthetic */ void lfEweIeJ(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzh = str;
    }

    public final /* synthetic */ void rDKpR1(long j) {
        this.zza |= 32;
        this.zzg = j;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzi, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (YjE2wtb2 == 3) {
            return new n4();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new m4(zzi);
    }

    public final /* synthetic */ void wDcZsq(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    public final /* synthetic */ void wG8XtF(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }
}
