package defpackage;

/* loaded from: classes2.dex */
public final class xp0 extends en1 {
    private static final xp0 zzc;
    private String zza = "";
    private int zzb;

    static {
        xp0 xp0Var = new xp0();
        zzc = xp0Var;
        en1.rGxYDgGQl(xp0.class, xp0Var);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"zza", "zzb"});
        }
        if (YjE2wtb2 == 3) {
            return new xp0();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new pb(zzc);
    }
}
