package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class x7 extends en1 {
    private static final x7 zzd;
    private int zza;
    private e8 zzb;
    private in1 zzc = fn1.yzolvGg;

    static {
        x7 x7Var = new x7();
        zzd = x7Var;
        en1.rGxYDgGQl(x7.class, x7Var);
    }

    public static x7 wG8XtF(byte[] bArr, xm1 xm1Var) {
        en1 kYyJL6z = en1.kYyJL6z(zzd, bArr, bArr.length, xm1Var);
        en1.u7AVZt5(kYyJL6z);
        return (x7) kYyJL6z;
    }

    public final List efpUr() {
        return this.zzc;
    }

    public final e8 nccOKIk2y() {
        e8 e8Var = this.zzb;
        return e8Var == null ? e8.wDcZsq() : e8Var;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (YjE2wtb2 == 3) {
            return new x7();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new d3(zzd);
    }
}
