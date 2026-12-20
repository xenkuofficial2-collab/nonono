package defpackage;

/* loaded from: classes2.dex */
public final class hq0 extends en1 {
    private static final hq0 zze;
    private int zza;
    private int zzc;
    private String zzb = "";
    private String zzd = "";

    static {
        hq0 hq0Var = new hq0();
        zze = hq0Var;
        en1.rGxYDgGQl(hq0.class, hq0Var);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zze, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (YjE2wtb2 == 3) {
            return new hq0();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new pb(zze);
    }
}
