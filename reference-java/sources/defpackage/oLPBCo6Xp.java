package defpackage;

/* loaded from: classes.dex */
public final class oLPBCo6Xp extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ rT80ec7U QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ oLPBCo6Xp(rT80ec7U rt80ec7u, long j, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = rt80ec7u;
        this.ETXmI = j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long j;
        int ordinal;
        int i = this.AAWjF6fH;
        rT80ec7U rt80ec7u = this.QVd7WzeM;
        switch (i) {
            case 0:
                int ordinal2 = ((swH9a) obj).ordinal();
                long j2 = this.ETXmI;
                if (ordinal2 == 0) {
                    I6KWHTJ1j i6KWHTJ1j = rt80ec7u.efpUr.f6rOkeW.whjgU;
                    if (i6KWHTJ1j != null) {
                        j2 = ((YycEtMW9G) i6KWHTJ1j.whjgU.invoke(new YycEtMW9G(j2))).f6rOkeW;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    I6KWHTJ1j i6KWHTJ1j2 = rt80ec7u.wG8XtF.f6rOkeW.whjgU;
                    if (i6KWHTJ1j2 != null) {
                        j2 = ((YycEtMW9G) i6KWHTJ1j2.whjgU.invoke(new YycEtMW9G(j2))).f6rOkeW;
                    }
                }
                return new YycEtMW9G(j2);
            default:
                swH9a swh9a = (swH9a) obj;
                if (rt80ec7u.rDKpR1 != null && rt80ec7u.MknLd6D() != null && !EffectDef_kpF3wsvz.efpUr(rt80ec7u.rDKpR1, rt80ec7u.MknLd6D()) && (ordinal = swh9a.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    I6KWHTJ1j i6KWHTJ1j3 = rt80ec7u.wG8XtF.f6rOkeW.whjgU;
                    if (i6KWHTJ1j3 != null) {
                        dLG4I dlg4i = i6KWHTJ1j3.whjgU;
                        long j3 = this.ETXmI;
                        long j4 = ((YycEtMW9G) dlg4i.invoke(new YycEtMW9G(j3))).f6rOkeW;
                        nLLrn971 MknLd6D = rt80ec7u.MknLd6D();
                        MknLd6D.getClass();
                        bf7HG bf7hg = bf7HG.ADIKda;
                        long f6rOkeW = ((dJrprtRJ) MknLd6D).f6rOkeW(j3, j4, bf7hg);
                        nLLrn971 nllrn971 = rt80ec7u.rDKpR1;
                        nllrn971.getClass();
                        j = Lk9JHt1hY.whjgU(f6rOkeW, nllrn971.f6rOkeW(j3, j4, bf7hg));
                        return new Lk9JHt1hY(j);
                    }
                }
                j = 0;
                return new Lk9JHt1hY(j);
        }
    }
}
