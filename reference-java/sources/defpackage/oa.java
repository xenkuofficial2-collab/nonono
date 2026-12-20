package defpackage;

/* loaded from: classes2.dex */
public final class oa extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final oa zzf;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        oa oaVar = new oa();
        zzf = oaVar;
        en1.rGxYDgGQl(oa.class, oaVar);
    }

    public static na nccOKIk2y() {
        return (na) zzf.K9OlLG();
    }

    public final void efpUr(int i) {
        this.zzd = v9PYFr2V.YjE2wtb2(i);
        this.zzc |= 1;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzc", "zzd", b3.rj2oTU, "zze", b3.qLct9R1Ik});
        }
        if (YjE2wtb2 == 3) {
            return new oa();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new na(zzf);
    }

    public final void wG8XtF(int i) {
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    throw null;
                }
            } else {
                i2 = 2;
            }
        }
        this.zze = i2;
        this.zzc |= 2;
    }
}
