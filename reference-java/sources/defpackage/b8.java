package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class b8 extends en1 {
    private static final b8 zzd;
    private int zza;
    private ln1 zzb = co1.yzolvGg;
    private u7 zzc;

    static {
        b8 b8Var = new b8();
        zzd = b8Var;
        en1.rGxYDgGQl(b8.class, b8Var);
    }

    public static a8 nccOKIk2y() {
        return (a8) zzd.K9OlLG();
    }

    public final void efpUr(z7 z7Var) {
        ln1 ln1Var = this.zzb;
        if (!((im1) ln1Var).ADIKda) {
            int size = ln1Var.size();
            this.zzb = ln1Var.YjE2wtb2(size + size);
        }
        this.zzb.add(z7Var);
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", z7.class, "zzc"});
        }
        if (YjE2wtb2 == 3) {
            return new b8();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new a8(zzd);
    }

    public final /* synthetic */ void wG8XtF(u7 u7Var) {
        Objects.requireNonNull(u7Var);
        this.zzc = u7Var;
        this.zza |= 1;
    }
}
