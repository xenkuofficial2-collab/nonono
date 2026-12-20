package defpackage;

/* loaded from: classes2.dex */
public final class nb extends en1 {
    public static final int zza = 1;
    private static final nb zzc;
    private ln1 zzb = co1.yzolvGg;

    static {
        nb nbVar = new nb();
        zzc = nbVar;
        en1.rGxYDgGQl(nb.class, nbVar);
    }

    public static ib nccOKIk2y() {
        return (ib) zzc.K9OlLG();
    }

    public final void efpUr(hb hbVar) {
        ln1 ln1Var = this.zzb;
        if (!((im1) ln1Var).ADIKda) {
            int size = ln1Var.size();
            this.zzb = ln1Var.YjE2wtb2(size + size);
        }
        this.zzb.add(hbVar);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", hb.class});
        }
        if (YjE2wtb2 == 3) {
            return new nb();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new ib(zzc);
    }
}
