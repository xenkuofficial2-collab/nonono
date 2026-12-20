package defpackage;

/* loaded from: classes2.dex */
public final class bi1 extends en1 {
    private static final bi1 zzb;
    private int zza;

    static {
        bi1 bi1Var = new bi1();
        zzb = bi1Var;
        en1.rGxYDgGQl(bi1.class, bi1Var);
    }

    public static ai1 efpUr() {
        return (ai1) zzb.K9OlLG();
    }

    public static bi1 wG8XtF() {
        return zzb;
    }

    public final /* synthetic */ void YjE2wtb2(qg1 qg1Var) {
        this.zza = qg1Var.f6rOkeW();
    }

    public final qg1 nccOKIk2y() {
        qg1 whjgU = qg1.whjgU(this.zza);
        return whjgU == null ? qg1.UNRECOGNIZED : whjgU;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (YjE2wtb2 == 3) {
            return new bi1();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new ai1(zzb);
    }
}
