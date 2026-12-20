package defpackage;

/* loaded from: classes2.dex */
public final class z7 extends en1 {
    private static final z7 zzc;
    private int zza;
    private a3 zzb;

    static {
        z7 z7Var = new z7();
        zzc = z7Var;
        en1.rGxYDgGQl(z7.class, z7Var);
    }

    public static y7 nccOKIk2y() {
        return (y7) zzc.K9OlLG();
    }

    public final /* synthetic */ void efpUr(a3 a3Var) {
        this.zzb = a3Var;
        this.zza |= 1;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012ဉ\u0000", new Object[]{"zza", "zzb"});
        }
        if (YjE2wtb2 == 3) {
            return new z7();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new y7(zzc);
    }
}
