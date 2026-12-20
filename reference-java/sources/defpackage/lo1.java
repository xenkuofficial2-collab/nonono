package defpackage;

/* loaded from: classes2.dex */
public final class lo1 extends en1 {
    private static final lo1 zzc;
    private long zza;
    private int zzb;

    static {
        lo1 lo1Var = new lo1();
        zzc = lo1Var;
        en1.rGxYDgGQl(lo1.class, lo1Var);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (YjE2wtb2 == 3) {
            return new lo1();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new wh1(zzc);
    }
}
