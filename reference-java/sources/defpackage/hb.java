package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class hb extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final hb zzh;
    private int zzd;
    private int zze;
    private kb zzf;
    private mb zzg;

    static {
        hb hbVar = new hb();
        zzh = hbVar;
        en1.rGxYDgGQl(hb.class, hbVar);
    }

    public static gb efpUr() {
        return (gb) zzh.K9OlLG();
    }

    public final void YjE2wtb2(kb kbVar) {
        Objects.requireNonNull(kbVar);
        this.zzf = kbVar;
        this.zzd |= 2;
    }

    public final void nccOKIk2y(mb mbVar) {
        this.zzg = mbVar;
        this.zzd |= 4;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", b3.v1apS, "zzf", "zzg"});
        }
        if (YjE2wtb2 == 3) {
            return new hb();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new gb(zzh);
    }

    public final void wG8XtF() {
        this.zze = v9PYFr2V.YjE2wtb2(2);
        this.zzd |= 1;
    }
}
