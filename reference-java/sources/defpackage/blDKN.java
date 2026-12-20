package defpackage;

import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* loaded from: classes.dex */
public final class blDKN {
    public final Jl9j4PdX ezDzCv6;
    public final MKA2OqNGg f6rOkeW;
    public final V4v3QFHZ ul9uLJUM = new V4v3QFHZ(2);
    public final reLdlY whjgU;

    public blDKN(MKA2OqNGg mKA2OqNGg, reLdlY reldly, Gd97N gd97N) {
        this.f6rOkeW = mKA2OqNGg;
        this.whjgU = reldly;
        this.ezDzCv6 = gd97N;
    }

    public final fREUByvd f6rOkeW() {
        return new fREUByvd(this.whjgU, false, this.f6rOkeW, new ve0l8Zy8R());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(MKA2OqNGg mKA2OqNGg, ve0l8Zy8R ve0l8zy8r) {
        String str;
        boolean Ads_z;
        boolean z2;
        V4v3QFHZ v4v3QFHZ = this.ul9uLJUM;
        Object[] objArr = v4v3QFHZ.f6rOkeW;
        int i = v4v3QFHZ.whjgU;
        for (int i2 = 0; i2 < i; i2++) {
            c9yJgA c9yjga = (c9yJgA) objArr[i2];
            Graphics_x1Yof7A x1yof7a = c9yjga.ezDzCv6;
            UI_UCRH6ME ucrh6me = c9yjga.f6rOkeW;
            ve0l8Zy8R kYyJL6z = mKA2OqNGg.kYyJL6z();
            int i3 = mKA2OqNGg.AAWjF6fH;
            String str2 = null;
            if (ve0l8zy8r != null) {
                Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(bY4lO.wDcZsq);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = null;
                }
                Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) HFMOOd6dn;
                if (zmx3Uz2p != null) {
                    str = zmx3Uz2p.AAWjF6fH;
                    if (kYyJL6z != null) {
                        Object HFMOOd6dn2 = kYyJL6z.ADIKda.HFMOOd6dn(bY4lO.wDcZsq);
                        if (HFMOOd6dn2 == null) {
                            HFMOOd6dn2 = null;
                        }
                        Zmx3Uz2p zmx3Uz2p2 = (Zmx3Uz2p) HFMOOd6dn2;
                        if (zmx3Uz2p2 != null) {
                            str2 = zmx3Uz2p2.AAWjF6fH;
                        }
                    }
                    if (str != str2) {
                        if (str == null) {
                            ucrh6me.rGxYDgGQl(x1yof7a, i3, true);
                        } else if (str2 == null) {
                            ucrh6me.rGxYDgGQl(x1yof7a, i3, false);
                        } else if (EffectDef_kpF3wsvz.efpUr((eSRj9Unh) PoseTrack_ATPsxy9L.v1apS(kYyJL6z, bY4lO.qLct9R1Ik), Graphics_yhKfRoIU.QVd7WzeM)) {
                            ((AutofillManager) ucrh6me.AAWjF6fH).notifyValueChanged(x1yof7a, i3, AutofillValue.forText(str2.toString()));
                        }
                    }
                    Ads_z = ve0l8zy8r == null && ve0l8zy8r.ADIKda.whjgU(bY4lO.VqSO4Lt);
                    z2 = kYyJL6z == null && kYyJL6z.ADIKda.whjgU(bY4lO.VqSO4Lt);
                    if (Ads_z == z2) {
                        eQ19LYR eq19lyr = c9yjga.pCMOplmOO;
                        if (z2) {
                            eq19lyr.f6rOkeW(i3);
                        } else {
                            eq19lyr.l844Z(i3);
                        }
                    }
                }
            }
            str = null;
            if (kYyJL6z != null) {
            }
            if (str != str2) {
            }
            if (ve0l8zy8r == null) {
            }
            if (kYyJL6z == null) {
            }
            if (Ads_z == z2) {
            }
        }
    }
}
