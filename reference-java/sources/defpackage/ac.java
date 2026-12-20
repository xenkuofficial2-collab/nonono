package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ac extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final ac zzl;
    private int zzf;
    private String zzg = "";
    private ln1 zzh = co1.yzolvGg;
    private int zzi = 1000;
    private int zzj = 1000;
    private int zzk = 1000;

    static {
        ac acVar = new ac();
        zzl = acVar;
        en1.rGxYDgGQl(ac.class, acVar);
    }

    public static ac nccOKIk2y() {
        return zzl;
    }

    public final void efpUr(String str) {
        Objects.requireNonNull(str);
        this.zzf |= 1;
        this.zzg = str;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            b3 b3Var = b3.u7AVZt5;
            return new do1(zzl, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzf", "zzg", "zzh", xb.class, "zzi", b3Var, "zzj", b3Var, "zzk", b3Var});
        }
        if (YjE2wtb2 == 3) {
            return new ac();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new zb(zzl);
    }
}
