package defpackage;

/* loaded from: classes.dex */
public final class nhXp2mb extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public double ADIKda;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ bfH7b6 LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ PquFic3D wZgCypW;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public nhXp2mb(long j, bfH7b6 bfh7b6, PquFic3D pquFic3D, long j2, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = j;
        this.LyrUgTu = bfh7b6;
        this.wZgCypW = pquFic3D;
        this.K9OlLG = j2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        nhXp2mb nhxp2mb = new nhXp2mb(this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
        nhxp2mb.ETXmI = obj;
        return nhxp2mb;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((nhXp2mb) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
    
        if (r2 == r11) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0085, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (r2 == r11) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0083 -> B:6:0x0086). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        double d;
        Object QVd7WzeM;
        long longValue;
        nhXp2mb nhxp2mb = this;
        umLoksz umloksz = (umLoksz) nhxp2mb.ETXmI;
        int i = nhxp2mb.QVd7WzeM;
        long j = nhxp2mb.K9OlLG;
        PquFic3D pquFic3D = nhxp2mb.wZgCypW;
        long j2 = nhxp2mb.yzolvGg;
        int i2 = 2;
        bfH7b6 bfh7b6 = nhxp2mb.LyrUgTu;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            d = j2;
            ToI0c9rWw toI0c9rWw = new ToI0c9rWw(10);
            nhxp2mb.ETXmI = umloksz;
            nhxp2mb.ADIKda = d;
            nhxp2mb.QVd7WzeM = 1;
            QVd7WzeM = EffectDef_gFtJR2g0.A05T2PMh(nhxp2mb.getContext()).QVd7WzeM(toI0c9rWw, nhxp2mb);
        } else if (i == 1) {
            d = nhxp2mb.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            QVd7WzeM = obj;
        } else {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = nhxp2mb.AAWjF6fH;
            d = nhxp2mb.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            Object QVd7WzeM2 = obj;
            longValue = ((Number) QVd7WzeM2).longValue();
            double HFMOOd6dn = (((longValue - j3) / 1000000.0d) * bfh7b6.K9OlLG.HFMOOd6dn()) + d;
            double d2 = j;
            d = HFMOOd6dn > d2 ? d2 : HFMOOd6dn;
            RVPYx rVPYx = bfh7b6.whjgU;
            long j4 = (long) d;
            rVPYx.UgSSdblux.ETXmI(j4, ((Number) rVPYx.HFMOOd6dn.getValue()).longValue());
            bfH7b6.whjgU(bfh7b6, pquFic3D, j4);
            i2 = 2;
            nhxp2mb = this;
            umloksz = umloksz;
            j3 = longValue;
            if (EffectDef_VVuLd.JDp16(umloksz) || d >= j) {
                return RHta768t.f6rOkeW;
            }
            ToI0c9rWw toI0c9rWw2 = new ToI0c9rWw(11);
            nhxp2mb.ETXmI = umloksz;
            nhxp2mb.ADIKda = d;
            nhxp2mb.AAWjF6fH = j3;
            nhxp2mb.QVd7WzeM = i2;
            QVd7WzeM2 = EffectDef_gFtJR2g0.A05T2PMh(nhxp2mb.getContext()).QVd7WzeM(toI0c9rWw2, nhxp2mb);
        }
        longValue = ((Number) QVd7WzeM).longValue();
        bfH7b6.whjgU(bfh7b6, pquFic3D, j2);
        j3 = longValue;
        if (EffectDef_VVuLd.JDp16(umloksz)) {
        }
        return RHta768t.f6rOkeW;
    }
}
