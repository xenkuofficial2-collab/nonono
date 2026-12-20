package defpackage;

/* loaded from: classes.dex */
public final class PoseTrack_mLnolHr {
    public int UgSSdblux;
    public dFMsijD ezDzCv6;
    public final dLG4I f6rOkeW;
    public final UI_un0 whjgU = new UI_un0(17);
    public int ul9uLJUM = -1;
    public int l844Z = -1;

    public PoseTrack_mLnolHr(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    public final WF91rOL2 f6rOkeW(int i, long j, boolean Ads_z, dLG4I dlg4i) {
        dFMsijD dfmsijd = this.ezDzCv6;
        if (dfmsijd == null) {
            return e7Y2ua2.f6rOkeW;
        }
        qUliFDI qulifdi = (qUliFDI) dfmsijd.ETXmI;
        boolean z2 = qulifdi instanceof PoseTrack_MwZD1f;
        PoseTrack_AOioOsi aOioOsi = new PoseTrack_AOioOsi(dfmsijd, i, this.whjgU, dlg4i);
        aOioOsi.ul9uLJUM = new uj7tU9(j);
        if (!z2) {
            qulifdi.f6rOkeW(aOioOsi);
        } else if (Ads_z) {
            PoseTrack_MwZD1f mwZD1f = (PoseTrack_MwZD1f) qulifdi;
            mwZD1f.AAWjF6fH.add(new o73CqbAF(1, aOioOsi));
            if (!mwZD1f.QVd7WzeM) {
                mwZD1f.QVd7WzeM = true;
                mwZD1f.ADIKda.post(mwZD1f);
            }
        } else {
            PoseTrack_MwZD1f mwZD1f2 = (PoseTrack_MwZD1f) qulifdi;
            mwZD1f2.AAWjF6fH.add(new o73CqbAF(0, aOioOsi));
            if (!mwZD1f2.QVd7WzeM) {
                mwZD1f2.QVd7WzeM = true;
                mwZD1f2.ADIKda.post(mwZD1f2);
            }
        }
        EffectDef_lr.UhKhm3qDn(i, "compose:lazy:schedule_prefetch:index");
        return aOioOsi;
    }
}
