package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class PoseTrack_os9tLOAki implements cbGm3L {
    public float AAWjF6fH;
    public bf7HG ADIKda = bf7HG.AAWjF6fH;
    public final /* synthetic */ PoseTrack_U0mTbV ETXmI;
    public float QVd7WzeM;

    public PoseTrack_os9tLOAki(PoseTrack_U0mTbV u0mTbV) {
        this.ETXmI = u0mTbV;
    }

    @Override // defpackage.FcxfHPJn
    public final KxXy8CJtq ICM9sxe(int i, int i2, Map map, dLG4I dlg4i, dLG4I dlg4i2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            C7CkTP.whjgU("Size(" + i + " x " + i2 + ") Net_is out Ads_of range. Each dimension must be between 0 and 16777215.");
        }
        return new fa3uag(i, i2, map, dlg4i, this, this.ETXmI, dlg4i2);
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.g31EN
    public final bf7HG getLayoutDirection() {
        return this.ADIKda;
    }

    @Override // defpackage.cbGm3L
    public final List nccOKIk2y(HZG6iE9 hZG6iE9, Object obj) {
        PoseTrack_U0mTbV u0mTbV = this.ETXmI;
        u0mTbV.l844Z();
        MKA2OqNGg mKA2OqNGg = u0mTbV.ADIKda;
        GBHkDJm gBHkDJm = mKA2OqNGg.DeqBrqJkz.ul9uLJUM;
        GBHkDJm gBHkDJm2 = GBHkDJm.QVd7WzeM;
        GBHkDJm gBHkDJm3 = GBHkDJm.ADIKda;
        if (gBHkDJm != gBHkDJm3 && gBHkDJm != gBHkDJm2 && gBHkDJm != GBHkDJm.AAWjF6fH && gBHkDJm != GBHkDJm.ETXmI) {
            C7CkTP.whjgU("subcompose can only be used inside the measure or layout blocks");
        }
        J0ipPBO j0ipPBO = u0mTbV.wZgCypW;
        Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(obj);
        if (HFMOOd6dn == null) {
            HFMOOd6dn = (MKA2OqNGg) u0mTbV.qLct9R1Ik.QVd7WzeM(obj);
            if (HFMOOd6dn != null) {
                if (u0mTbV.LjzdkTaiR <= 0) {
                    C7CkTP.whjgU("Check failed.");
                }
                u0mTbV.LjzdkTaiR--;
            } else {
                HFMOOd6dn = u0mTbV.ADIKda(obj);
                if (HFMOOd6dn == null) {
                    int i = u0mTbV.ETXmI;
                    MKA2OqNGg mKA2OqNGg2 = new MKA2OqNGg(2);
                    mKA2OqNGg.kYyJL6z = true;
                    mKA2OqNGg.wG8XtF(i, mKA2OqNGg2);
                    mKA2OqNGg.kYyJL6z = false;
                    HFMOOd6dn = mKA2OqNGg2;
                }
            }
            j0ipPBO.yzolvGg(obj, HFMOOd6dn);
        }
        MKA2OqNGg mKA2OqNGg3 = (MKA2OqNGg) HFMOOd6dn;
        if (BVWVeKmIb.rhcemTaC(mKA2OqNGg.wZgCypW(), u0mTbV.ETXmI) != mKA2OqNGg3) {
            int QVd7WzeM = ((vu2EyTO) ((NKoo5yoFF) mKA2OqNGg.wZgCypW()).AAWjF6fH).QVd7WzeM(mKA2OqNGg3);
            if (QVd7WzeM < u0mTbV.ETXmI) {
                C7CkTP.f6rOkeW("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = u0mTbV.ETXmI;
            if (i2 != QVd7WzeM) {
                mKA2OqNGg.kYyJL6z = true;
                mKA2OqNGg.HyZdy(QVd7WzeM, i2, 1);
                mKA2OqNGg.kYyJL6z = false;
            }
        }
        u0mTbV.ETXmI++;
        u0mTbV.pCMOplmOO(mKA2OqNGg3, obj, false, hZG6iE9);
        return (gBHkDJm == gBHkDJm3 || gBHkDJm == gBHkDJm2) ? mKA2OqNGg3.yzolvGg() : mKA2OqNGg3.ETXmI();
    }

    @Override // defpackage.g31EN
    public final boolean oi1me3gJ() {
        GBHkDJm gBHkDJm = this.ETXmI.ADIKda.DeqBrqJkz.ul9uLJUM;
        return gBHkDJm == GBHkDJm.ETXmI || gBHkDJm == GBHkDJm.AAWjF6fH;
    }
}
