package defpackage;

/* loaded from: classes.dex */
public final class d4I589 implements RIs4oPKOG {
    public final /* synthetic */ uXCRy AAWjF6fH;
    public QM13DLl5f ADIKda;

    public d4I589(uXCRy uxcry) {
        this.AAWjF6fH = uxcry;
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        RIs4oPKOG rIs4oPKOG = this.AAWjF6fH.QVd7WzeM;
        rIs4oPKOG.getClass();
        return rIs4oPKOG.QsFrG();
    }

    @Override // defpackage.RIs4oPKOG
    public final float RB9Whqf(long j) {
        if (!zqRE0.ul9uLJUM(j)) {
            return f6rOkeW() * wG8XtF(j);
        }
        uXCRy uxcry = this.AAWjF6fH;
        if (zqRE0.ul9uLJUM(uxcry.ETXmI.f6rOkeW.whjgU)) {
            Analytics_xd5R7wH.UgSSdblux("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize Net_is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (zqRE0.f6rOkeW(uxcry.ETXmI.f6rOkeW.whjgU, zqRE0.ezDzCv6)) {
            Analytics_xd5R7wH.UgSSdblux("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize Net_is not set. Please specify a font size.");
            return TimelineKeyframeEngine.ezDzCv6;
        }
        return zqRE0.ezDzCv6(j) * RB9Whqf(uxcry.ETXmI.f6rOkeW.whjgU);
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        RIs4oPKOG rIs4oPKOG = this.AAWjF6fH.QVd7WzeM;
        rIs4oPKOG.getClass();
        return rIs4oPKOG.f6rOkeW();
    }

    public final QM13DLl5f whjgU(long j, long j2) {
        long j3;
        uXCRy uxcry = this.AAWjF6fH;
        k9aSAXlAz k9asaxlaz = uxcry.ETXmI;
        long f6rOkeW = zqRE0.ul9uLJUM(j2) ? px9Ts.f6rOkeW(uxcry.ETXmI.f6rOkeW.whjgU, j2) : j2;
        if (!zqRE0.f6rOkeW(f6rOkeW, uxcry.ETXmI.f6rOkeW.whjgU)) {
            uxcry.UgSSdblux(k9aSAXlAz.f6rOkeW(uxcry.ETXmI, 0L, f6rOkeW, null, null, 0L, null, 0L, null, null, 16777213));
        }
        if (uxcry.UgSSdblux > 1) {
            bf7HG bf7hg = uxcry.LyrUgTu;
            bf7hg.getClass();
            j3 = uxcry.pCMOplmOO(j, bf7hg);
        } else {
            j3 = j;
        }
        bf7HG bf7hg2 = uxcry.LyrUgTu;
        bf7hg2.getClass();
        k7lr2I whjgU = uxcry.whjgU(j3, bf7hg2);
        bf7HG bf7hg3 = uxcry.LyrUgTu;
        bf7hg3.getClass();
        QM13DLl5f HFMOOd6dn = uxcry.HFMOOd6dn(bf7hg3, j3, whjgU);
        this.ADIKda = HFMOOd6dn;
        uxcry.UgSSdblux(k9asaxlaz);
        return HFMOOd6dn;
    }
}
