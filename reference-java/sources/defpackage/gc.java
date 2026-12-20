package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class gc extends en1 {
    private static final gc zzF;
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private oa zzA;
    private ma zzB;
    private ua zzC;
    private vb zzD;
    private nb zzE;
    private int zzn;
    private int zzo;
    private int zzu;
    private bb zzw;
    private dc zzy;
    private ec zzz;
    private String zzp = "";
    private int zzv = 1000;
    private kn1 zzx = un1.yzolvGg;

    static {
        gc gcVar = new gc();
        zzF = gcVar;
        en1.rGxYDgGQl(gc.class, gcVar);
    }

    public static fc BeCsUfuE() {
        return (fc) zzF.K9OlLG();
    }

    public final String IexGxNR() {
        return this.zzp;
    }

    public final void JDp16() {
        this.zzx = un1.yzolvGg;
    }

    public final void Nz1TwXGk(vb vbVar) {
        this.zzD = vbVar;
        this.zzn |= 1024;
    }

    public final void YjE2wtb2(nb nbVar) {
        this.zzE = nbVar;
        this.zzn |= 2048;
    }

    public final void efpUr(String str) {
        Objects.requireNonNull(str);
        this.zzn |= 2;
        this.zzp = str;
    }

    public final void j8bBm6Bc(ua uaVar) {
        this.zzC = uaVar;
        this.zzn |= 512;
    }

    public final void lfEweIeJ(ma maVar) {
        this.zzB = maVar;
        this.zzn |= 256;
    }

    public final dc nccOKIk2y() {
        dc dcVar = this.zzy;
        return dcVar == null ? dc.nccOKIk2y() : dcVar;
    }

    public final void rDKpR1(dc dcVar) {
        this.zzy = dcVar;
        this.zzn |= 32;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzF, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\Ads_b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzn", "zzo", "zzp", "zzu", "zzv", b3.u7AVZt5, "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE"});
        }
        if (YjE2wtb2 == 3) {
            return new gc();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new fc(zzF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wDcZsq(ArrayList arrayList) {
        kn1 kn1Var = this.zzx;
        if (!((im1) kn1Var).ADIKda) {
            this.zzx = en1.QVd7WzeM(kn1Var);
        }
        hm1.l844Z(arrayList, this.zzx);
    }

    public final ma wG8XtF() {
        ma maVar = this.zzB;
        return maVar == null ? ma.nccOKIk2y() : maVar;
    }
}
