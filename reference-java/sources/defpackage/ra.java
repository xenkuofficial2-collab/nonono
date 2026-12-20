package defpackage;

import java.util.ArrayList;
import java.util.RandomAccess;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class ra extends en1 {
    private static final ra zzG;
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final jn1 zzx = new PoseTrack_SidGeT8(25);
    private int zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private long zzF;
    private int zzn;
    private long zzo;
    private int zzp;
    private long zzu;
    private long zzv;
    private in1 zzw = fn1.yzolvGg;
    private oa zzy;
    private int zzz;

    static {
        ra raVar = new ra();
        zzG = raVar;
        en1.rGxYDgGQl(ra.class, raVar);
    }

    public static ra nxY6Wnl(byte[] bArr) {
        ra raVar = zzG;
        int length = bArr.length;
        xm1 xm1Var = xm1.f6rOkeW;
        int i = jm1.f6rOkeW;
        en1 kYyJL6z = en1.kYyJL6z(raVar, bArr, length, xm1.whjgU);
        en1.u7AVZt5(kYyJL6z);
        return (ra) kYyJL6z;
    }

    public static qa vnhhF08tq() {
        return (qa) zzG.K9OlLG();
    }

    public final void BeCsUfuE(ta taVar) {
        this.zzE = taVar.ADIKda;
        this.zzn |= 1024;
    }

    public final int DeqBrqJkz() {
        int i = this.zzp;
        int i2 = i != 0 ? i != 1 ? i != 1000 ? 0 : 3 : 2 : 1;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final long HyZdy() {
        return this.zzo;
    }

    public final void IexGxNR(int i) {
        this.zzD = cJndfciT.ADIKda(i);
        this.zzn |= 512;
    }

    public final void JDp16(oa oaVar) {
        this.zzy = oaVar;
        this.zzn |= 16;
    }

    public final void Nz1TwXGk(int i) {
        this.zzn |= 256;
        this.zzC = i;
    }

    public final void YjE2wtb2(long j) {
        this.zzn |= 8;
        this.zzv = j;
    }

    public final void efpUr(int i) {
        this.zzp = cJndfciT.ADIKda(i);
        this.zzn |= 2;
    }

    public final void j8bBm6Bc(int i) {
        this.zzB = cJndfciT.ADIKda(i);
        this.zzn |= Token.CATCH;
    }

    public final void jFnKp(long j) {
        this.zzn |= 2048;
        this.zzF = j;
    }

    public final void lfEweIeJ(int i) {
        this.zzA = cJndfciT.ADIKda(i);
        this.zzn |= 64;
    }

    public final void nccOKIk2y(long j) {
        this.zzn |= 1;
        this.zzo = j;
    }

    public final void rDKpR1(int i) {
        this.zzz = cJndfciT.ADIKda(i);
        this.zzn |= 32;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            b3 b3Var = b3.u7AVZt5;
            return new do1(zzG, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\Ads_b᠌\u0006\t᠌\u0007\nင\Ads_b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzn", "zzo", "zzp", b3Var, "zzu", "zzv", "zzw", b3.LjzdkTaiR, "zzy", "zzz", b3Var, "zzA", b3Var, "zzB", b3Var, "zzC", "zzD", b3Var, "zzE", b3.rGxYDgGQl, "zzF"});
        }
        if (YjE2wtb2 == 3) {
            return new ra();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new qa(zzG);
    }

    public final void wDcZsq(ArrayList arrayList) {
        RandomAccess randomAccess = this.zzw;
        if (!((im1) randomAccess).ADIKda) {
            fn1 fn1Var = (fn1) randomAccess;
            int i = fn1Var.QVd7WzeM;
            this.zzw = fn1Var.YjE2wtb2(i + i);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((fn1) this.zzw).ETXmI(((wb) obj).ADIKda);
        }
    }

    public final void wG8XtF(long j) {
        this.zzn |= 4;
        this.zzu = j;
    }
}
