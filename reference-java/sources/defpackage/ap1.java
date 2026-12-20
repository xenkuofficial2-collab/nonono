package defpackage;

/* loaded from: classes2.dex */
public final class ap1 extends en1 {
    private static final ap1 zzc;
    private in1 zza;
    private in1 zzb;

    static {
        ap1 ap1Var = new ap1();
        zzc = ap1Var;
        en1.rGxYDgGQl(ap1.class, ap1Var);
    }

    public ap1() {
        fn1 fn1Var = fn1.yzolvGg;
        this.zza = fn1Var;
        this.zzb = fn1Var;
    }

    public static ap1 nccOKIk2y(byte[] bArr, xm1 xm1Var) {
        return (ap1) en1.LyrUgTu(zzc, bArr, xm1Var);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"zza", "zzb"});
        }
        if (YjE2wtb2 == 3) {
            return new ap1();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new wh1(zzc);
    }
}
