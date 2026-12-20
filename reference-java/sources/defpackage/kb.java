package defpackage;

/* loaded from: classes2.dex */
public final class kb extends en1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final kb zzf;
    private int zzc;
    private boolean zzd;
    private int zze;

    static {
        kb kbVar = new kb();
        zzf = kbVar;
        en1.rGxYDgGQl(kb.class, kbVar);
    }

    public static kb efpUr() {
        return zzf;
    }

    public static jb nccOKIk2y() {
        return (jb) zzf.K9OlLG();
    }

    public final void YjE2wtb2(int i) {
        this.zzc |= 2;
        this.zze = i;
    }

    @Override // defpackage.en1
    public final Object v1apS(int i, en1 en1Var) {
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 2) {
            return new do1(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (YjE2wtb2 == 3) {
            return new kb();
        }
        if (YjE2wtb2 != 4) {
            return null;
        }
        return new jb(zzf);
    }

    public final void wG8XtF(boolean Ads_z) {
        this.zzc |= 1;
        this.zzd = Ads_z;
    }
}
