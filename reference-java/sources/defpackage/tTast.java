package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class tTast implements DzgBfVgY {
    public final String AAWjF6fH;
    public final boolean ADIKda;
    public final boolean ETXmI;
    public final ZD4P9q HFMOOd6dn;
    public final /* synthetic */ N1fObMQ K9OlLG;
    public final /* synthetic */ u6rhnCywH LyrUgTu;
    public final ToI0c9rWw QVd7WzeM;
    public final int UgSSdblux;
    public final /* synthetic */ bfH7b6 VqSO4Lt;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final yLL1s l844Z;
    public final boolean pCMOplmOO;
    public final /* synthetic */ HZG6iE9 qLct9R1Ik;
    public final /* synthetic */ HZG6iE9 rj2oTU;
    public final String ul9uLJUM;
    public final /* synthetic */ clnTCv2M wZgCypW;
    public final String whjgU;
    public final /* synthetic */ boolean yzolvGg;

    public tTast(boolean Ads_z, u6rhnCywH u6rhncywh, clnTCv2M clntcv2m, N1fObMQ n1fObMQ, bfH7b6 bfh7b6, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92) {
        this.yzolvGg = Ads_z;
        this.LyrUgTu = u6rhncywh;
        this.wZgCypW = clntcv2m;
        this.K9OlLG = n1fObMQ;
        this.VqSO4Lt = bfh7b6;
        this.qLct9R1Ik = hZG6iE9;
        this.rj2oTU = hZG6iE92;
        String str = u6rhncywh.f6rOkeW;
        String VqSO4Lt = Ads_z ? H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x") : H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y");
        this.f6rOkeW = VqSO4Lt;
        this.whjgU = VqSO4Lt;
        this.ezDzCv6 = Ads_z ? clntcv2m.sLftYO() : clntcv2m.vaAlQLFWD();
        this.ul9uLJUM = u6rhncywh.whjgU;
        this.l844Z = new yLL1s(-1000000, 1000000, 1);
        this.UgSSdblux = 1;
        this.HFMOOd6dn = ZD4P9q.l844Z;
        this.pCMOplmOO = true;
        this.ADIKda = true;
        this.AAWjF6fH = H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos");
        this.QVd7WzeM = new ToI0c9rWw(28);
        this.ETXmI = true;
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        bfH7b6 bfh7b6 = this.VqSO4Lt;
        RVPYx rVPYx = bfh7b6.whjgU;
        return ModelVideoImportPipeline.JYycKj(Graphics_yhKfRoIU.VqSO4Lt(rVPYx.f6rOkeW, bfh7b6.f6rOkeW, this.LyrUgTu, this.yzolvGg, j, rVPYx.whjgU) * 10.0f);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return this.ul9uLJUM;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        PoseTrack_aFXv5A YjE2wtb2;
        String str = this.LyrUgTu.f6rOkeW;
        bfH7b6 bfh7b6 = this.VqSO4Lt;
        RVPYx rVPYx = bfh7b6.whjgU;
        u6rhnCywH O6GpiiET = bfh7b6.O6GpiiET(str);
        if (O6GpiiET == null) {
            return;
        }
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
            try {
                EffectDef_lr.w1oFEcp8(new WejB6I9(bfh7b6, 3), new jM48x(bfh7b6, 0), str, rVPYx.UgSSdblux.HFMOOd6dn(), rVPYx.wZgCypW, new e4fqkR(bfh7b6, O6GpiiET, str, 1));
                pXEiAqk.VqSO4Lt(AAWjF6fH);
                YjE2wtb2.LjzdkTaiR().wZgCypW();
                YjE2wtb2.ezDzCv6();
                rVPYx.whjgU(UgSSdblux);
            } catch (Throwable th) {
                pXEiAqk.VqSO4Lt(AAWjF6fH);
                throw th;
            }
        } finally {
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.qLct9R1Ik.invoke(this.f6rOkeW, this.LyrUgTu.whjgU + " · " + this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        String str = this.LyrUgTu.f6rOkeW;
        bfH7b6 bfh7b6 = this.VqSO4Lt;
        RVPYx rVPYx = bfh7b6.whjgU;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x"), H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y"));
        if (w1oFEcp8.isEmpty()) {
            return true;
        }
        Iterator it = w1oFEcp8.iterator();
        while (it.hasNext()) {
            if (DepthMeshTextureRenderer.jFnKp(j, rVPYx.wZgCypW, rVPYx.ETXmI.ADIKda(bfh7b6.f6rOkeW, (String) it.next())) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return this.ETXmI;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        String str = this.LyrUgTu.f6rOkeW;
        boolean Ads_z = this.yzolvGg;
        bfH7b6 bfh7b6 = this.VqSO4Lt;
        Float valueOf = Float.valueOf(i / 10.0f);
        if (Ads_z) {
            bfh7b6.lfEweIeJ(str, valueOf, null);
        } else {
            bfh7b6.lfEweIeJ(str, null, valueOf);
        }
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        z55NQeg whjgU;
        bfH7b6 bfh7b6 = this.VqSO4Lt;
        String str = bfh7b6.f6rOkeW;
        String str2 = this.f6rOkeW;
        N1fObMQ n1fObMQ = this.K9OlLG;
        z55NQeg whjgU2 = n1fObMQ.whjgU(str, str2);
        return (whjgU2 != null && whjgU2.ezDzCv6()) || ((whjgU = n1fObMQ.whjgU(bfh7b6.f6rOkeW, this.AAWjF6fH)) != null && whjgU.ezDzCv6());
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return this.VqSO4Lt.LyrUgTu(this.LyrUgTu.f6rOkeW);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.l844Z;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        this.VqSO4Lt.kYyJL6z(this.LyrUgTu.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r0.ezDzCv6() == true) goto L8;
     */
    @Override // defpackage.DzgBfVgY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM() {
        String str = this.VqSO4Lt.f6rOkeW;
        N1fObMQ n1fObMQ = this.K9OlLG;
        String str2 = this.f6rOkeW;
        z55NQeg whjgU = n1fObMQ.whjgU(str, str2);
        boolean Ads_z = whjgU != null;
        u6rhnCywH u6rhncywh = this.LyrUgTu;
        HZG6iE9 hZG6iE9 = this.rj2oTU;
        if (!Ads_z) {
            clnTCv2M clntcv2m = this.wZgCypW;
            String str3 = this.AAWjF6fH;
            hZG6iE9.invoke(str3, PoseTrack_Q0RgxZDQx.wZgCypW(u6rhncywh, str3, clntcv2m));
        } else {
            hZG6iE9.invoke(str2, u6rhncywh.whjgU + " · " + this.ezDzCv6);
        }
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return this.UgSSdblux;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
