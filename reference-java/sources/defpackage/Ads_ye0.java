package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* loaded from: classes2.dex */
public final class Ads_ye0 implements r40 {
    public final pq AAWjF6fH;
    public final vQk05GH ADIKda;
    public final UI_zs ETXmI;
    public final Graphics_he0 K9OlLG;
    public final ah LyrUgTu;
    public final zm0 QVd7WzeM;
    public final da0 VqSO4Lt;
    public final boolean wZgCypW;
    public final mn0 yzolvGg;

    public Ads_ye0(vQk05GH vqk05gh, pq pqVar, zm0 zm0Var, UI_zs zsVar, mn0 mn0Var, boolean Ads_z, ah ahVar, Graphics_he0 he0Var, da0 da0Var) {
        this.ADIKda = vqk05gh;
        this.AAWjF6fH = pqVar;
        this.QVd7WzeM = zm0Var;
        this.ETXmI = zsVar;
        this.yzolvGg = mn0Var;
        this.wZgCypW = Ads_z;
        this.LyrUgTu = ahVar;
        this.K9OlLG = he0Var;
        this.VqSO4Lt = da0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    @Override // defpackage.r40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        boolean z2;
        float f;
        int i;
        boolean z3;
        mn0 mn0Var = this.yzolvGg;
        ah ahVar = this.LyrUgTu;
        dv dvVar = (dv) PoseTrack_fr1.EdgpIq(this.AAWjF6fH);
        UI_zs zsVar = this.ETXmI;
        zsVar.eqTAAq9U7(true);
        boolean Ads_z4 = this.wZgCypW;
        boolean f6rOkeW = Ads_z4 ? ahVar.f6rOkeW(true) : true;
        boolean z5 = false;
        if (Ads_z4) {
            synchronized (ahVar) {
                z3 = ahVar.whjgU;
            }
            if (!z3) {
                z2 = false;
                z5 = true;
                if (z5) {
                    f = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    synchronized (ahVar) {
                        f = ahVar.ezDzCv6;
                    }
                }
                float f2 = f;
                zm0 zm0Var = this.QVd7WzeM;
                ov1 ov1Var = new ov1(f6rOkeW, true, z2, f2, Ads_z, zm0Var.nxY6Wnl, false);
                if (n10Var != null) {
                    n10Var.zPZt4ZDH();
                }
                Ads_wa1 wa1Var = h32.YjE2wtb2.whjgU;
                o40 o40Var = (o40) dvVar.lfEweIeJ.ul9uLJUM();
                i = zm0Var.udFZ2CUi;
                if (i == -1) {
                    k52 k52Var = mn0Var.QVd7WzeM;
                    if (k52Var != null) {
                        int i2 = k52Var.ADIKda;
                        if (i2 == 1) {
                            i = 7;
                        } else if (i2 == 2) {
                            i = 6;
                        }
                    }
                    int i3 = s90.whjgU;
                    s90.ezDzCv6("Error setting app open orientation; Ads_no targeting orientation available.");
                }
                vQk05GH vqk05gh = this.ADIKda;
                int i4 = i;
                String str = zm0Var.wG8XtF;
                dn0 dn0Var = zm0Var.rj2oTU;
                Ads_wa1.pCMOplmOO(context, new AdOverlayInfoParcel(o40Var, zsVar, i4, vqk05gh, str, ov1Var, dn0Var.whjgU, dn0Var.f6rOkeW, mn0Var.HFMOOd6dn, n10Var, !zm0Var.whjgU() ? this.K9OlLG : null, zsVar.K9OlLG()), true, this.VqSO4Lt);
            }
            z5 = true;
        }
        z2 = z5;
        if (z5) {
        }
        float f22 = f;
        zm0 zm0Var2 = this.QVd7WzeM;
        ov1 ov1Var2 = new ov1(f6rOkeW, true, z2, f22, Ads_z, zm0Var2.nxY6Wnl, false);
        if (n10Var != null) {
        }
        Ads_wa1 wa1Var2 = h32.YjE2wtb2.whjgU;
        o40 o40Var2 = (o40) dvVar.lfEweIeJ.ul9uLJUM();
        i = zm0Var2.udFZ2CUi;
        if (i == -1) {
        }
        vQk05GH vqk05gh2 = this.ADIKda;
        int i42 = i;
        String str2 = zm0Var2.wG8XtF;
        dn0 dn0Var2 = zm0Var2.rj2oTU;
        Ads_wa1.pCMOplmOO(context, new AdOverlayInfoParcel(o40Var2, zsVar, i42, vqk05gh2, str2, ov1Var2, dn0Var2.whjgU, dn0Var2.f6rOkeW, mn0Var.HFMOOd6dn, n10Var, !zm0Var2.whjgU() ? this.K9OlLG : null, zsVar.K9OlLG()), true, this.VqSO4Lt);
    }

    @Override // defpackage.r40
    public final zm0 ul9uLJUM() {
        return this.QVd7WzeM;
    }
}
