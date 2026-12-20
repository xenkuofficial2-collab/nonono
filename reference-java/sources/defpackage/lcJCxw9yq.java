package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lcJCxw9yq implements Mxjmjm2sz {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public lcJCxw9yq(Mxjmjm2sz mxjmjm2sz) {
        this.ADIKda = 1;
        this.AAWjF6fH = mxjmjm2sz;
        this.QVd7WzeM = new dFMsijD(4, false);
    }

    @Override // defpackage.URTwCe9Pt
    public final Object AAWjF6fH(HZG6iE9 hZG6iE9, Object obj) {
        switch (this.ADIKda) {
        }
        return hZG6iE9.invoke(obj, this);
    }

    @Override // defpackage.URTwCe9Pt
    public final qXZ6b O6GpiiET(uv2HvE uv2hve) {
        switch (this.ADIKda) {
        }
        return EffectDef_P7QN3tBz.LjzdkTaiR(this, uv2hve);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (r9 == r2) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    @Override // defpackage.Mxjmjm2sz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object QVd7WzeM(dLG4I dlg4i, Skjdi skjdi) {
        Hmvyq1 hmvyq1;
        cHVQD chvqd;
        int i;
        boolean Ads_z;
        Object VqSO4Lt;
        Object QVd7WzeM;
        switch (this.ADIKda) {
            case 0:
                XAZyRP xAZyRP = (XAZyRP) this.QVd7WzeM;
                PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
                fphcpxco.rj2oTU();
                lKyJKk lkyjkk = new lKyJKk(fphcpxco, this, dlg4i);
                if (EffectDef_kpF3wsvz.efpUr(xAZyRP.QVd7WzeM, (Choreographer) this.AAWjF6fH)) {
                    synchronized (xAZyRP.yzolvGg) {
                        xAZyRP.wZgCypW.add(lkyjkk);
                        if (!xAZyRP.qLct9R1Ik) {
                            xAZyRP.qLct9R1Ik = true;
                            xAZyRP.QVd7WzeM.postFrameCallback(xAZyRP.rj2oTU);
                        }
                    }
                    fphcpxco.O6GpiiET(new PoseTrack_SFHymAY(xAZyRP, 5, lkyjkk));
                } else {
                    ((Choreographer) this.AAWjF6fH).postFrameCallback(lkyjkk);
                    fphcpxco.O6GpiiET(new PoseTrack_SFHymAY(this, 6, lkyjkk));
                }
                return fphcpxco.VqSO4Lt();
            default:
                if (skjdi instanceof Hmvyq1) {
                    hmvyq1 = (Hmvyq1) skjdi;
                    int i2 = hmvyq1.ETXmI;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        hmvyq1.ETXmI = i2 - Integer.MIN_VALUE;
                        Object obj = hmvyq1.AAWjF6fH;
                        chvqd = cHVQD.ADIKda;
                        i = hmvyq1.ETXmI;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            dFMsijD dfmsijd = (dFMsijD) this.QVd7WzeM;
                            hmvyq1.ADIKda = dlg4i;
                            hmvyq1.ETXmI = 1;
                            synchronized (dfmsijd.AAWjF6fH) {
                                Ads_z = dfmsijd.ADIKda;
                            }
                            if (!Ads_z) {
                                PoseTrack_fPHcPXCO fphcpxco2 = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(hmvyq1));
                                fphcpxco2.rj2oTU();
                                synchronized (dfmsijd.AAWjF6fH) {
                                    ((ArrayList) dfmsijd.ETXmI).add(fphcpxco2);
                                }
                                fphcpxco2.O6GpiiET(new XEMW9VXbz(dfmsijd, 9, fphcpxco2));
                                VqSO4Lt = fphcpxco2.VqSO4Lt();
                                if (VqSO4Lt != chvqd) {
                                    VqSO4Lt = RHta768t.f6rOkeW;
                                    break;
                                }
                            } else {
                                VqSO4Lt = RHta768t.f6rOkeW;
                                break;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    return obj;
                                }
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            dlg4i = hmvyq1.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                        Mxjmjm2sz mxjmjm2sz = (Mxjmjm2sz) this.AAWjF6fH;
                        hmvyq1.ADIKda = null;
                        hmvyq1.ETXmI = 2;
                        QVd7WzeM = mxjmjm2sz.QVd7WzeM(dlg4i, hmvyq1);
                        if (QVd7WzeM != chvqd) {
                            return QVd7WzeM;
                        }
                        return chvqd;
                    }
                }
                hmvyq1 = new Hmvyq1(this, skjdi);
                Object obj2 = hmvyq1.AAWjF6fH;
                chvqd = cHVQD.ADIKda;
                i = hmvyq1.ETXmI;
                if (i != 0) {
                }
                Mxjmjm2sz mxjmjm2sz2 = (Mxjmjm2sz) this.AAWjF6fH;
                hmvyq1.ADIKda = null;
                hmvyq1.ETXmI = 2;
                QVd7WzeM = mxjmjm2sz2.QVd7WzeM(dlg4i, hmvyq1);
                if (QVd7WzeM != chvqd) {
                }
                return chvqd;
        }
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt rGxYDgGQl(URTwCe9Pt uRTwCe9Pt) {
        switch (this.ADIKda) {
        }
        return EffectDef_P7QN3tBz.IexGxNR(this, uRTwCe9Pt);
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt yzolvGg(uv2HvE uv2hve) {
        switch (this.ADIKda) {
        }
        return EffectDef_P7QN3tBz.wDcZsq(this, uv2hve);
    }

    public lcJCxw9yq(Choreographer choreographer, XAZyRP xAZyRP) {
        this.ADIKda = 0;
        this.AAWjF6fH = choreographer;
        this.QVd7WzeM = xAZyRP;
    }
}
