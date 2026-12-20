package defpackage;

/* loaded from: classes2.dex */
public final class i4 extends en1 {
    private static final i4 zzc;
    private kn1 zza;
    private kn1 zzb;

    static {
        i4 i4Var = new i4();
        zzc = i4Var;
        en1.rGxYDgGQl(i4.class, i4Var);
    }

    public i4() {
        un1 un1Var = un1.yzolvGg;
        this.zza = un1Var;
        this.zzb = un1Var;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001%\u0002%", new Object[]{"zza", "zzb"});
        }
        if (YjE2wtb2 == 3) {
            return new i4();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new d3(zzc);
    }
}
