package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final /* synthetic */ class g0gSAS22c implements zMWLs, Ko0TMs, F9alLhgA {
    public final /* synthetic */ Net_oej9VB3 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    public /* synthetic */ g0gSAS22c(Net_oej9VB3 oej9vb3, int i) {
        this.ADIKda = i;
        switch (i) {
        }
        String str = n6SIWY.f6rOkeW;
        this.AAWjF6fH = oej9vb3;
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        Net_oej9VB3 oej9vb3 = this.AAWjF6fH;
        w42 whjgU = oej9vb3.ezDzCv6.whjgU();
        w42 whjgU2 = oej9vb3.ul9uLJUM.whjgU();
        return PoseTrack_RG1xsfDXV.v1apS(whjgU, whjgU2).UgSSdblux(oej9vb3.whjgU, new Net_RFYrcIjg(3, oej9vb3, whjgU, whjgU2));
    }

    @Override // defpackage.F9alLhgA
    public void ADIKda(w42 w42Var) {
        int i = this.ADIKda;
        Net_oej9VB3 oej9vb3 = this.AAWjF6fH;
        switch (i) {
            case 2:
                String str = n6SIWY.f6rOkeW;
                w42Var.getClass();
                n6SIWY.f6rOkeW(oej9vb3);
                break;
            case 3:
                String str2 = n6SIWY.f6rOkeW;
                w42Var.getClass();
                n6SIWY.f6rOkeW(oej9vb3);
                HashSet hashSet = jsGAsd.f6rOkeW;
                int i2 = oej9vb3.ezDzCv6().f6rOkeW;
                jsGAsd.whjgU(null, i2 != -1 ? i2 != 1 ? i2 != 2 ? "none" : "throttled" : "failure" : "success", 5, null);
                break;
            default:
                String str3 = n6SIWY.f6rOkeW;
                w42Var.getClass();
                n6SIWY.f6rOkeW(oej9vb3);
                break;
        }
    }

    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        boolean Ads_z;
        Net_oej9VB3 oej9vb3 = this.AAWjF6fH;
        if (w42Var.AAWjF6fH()) {
            Ynvd67L ynvd67L = oej9vb3.ezDzCv6;
            synchronized (ynvd67L) {
                ynvd67L.ezDzCv6 = PoseTrack_RG1xsfDXV.wZgCypW(null);
            }
            uWiRe uwire = ynvd67L.whjgU;
            synchronized (uwire) {
                uwire.f6rOkeW.deleteFile(uwire.whjgU);
            }
            ilvUW61U ilvuw61u = (ilvUW61U) w42Var.pCMOplmOO();
            Ads_z = true;
            if (ilvuw61u != null) {
                JSONArray jSONArray = ilvuw61u.ul9uLJUM;
                ao9g51FtR ao9g51ftr = oej9vb3.f6rOkeW;
                if (ao9g51ftr != null) {
                    try {
                        ao9g51ftr.f6rOkeW(Net_oej9VB3.HFMOOd6dn(jSONArray));
                        throw null;
                    } catch (JSONException | rqZDUdo unused) {
                    }
                }
                UI_ktUO5n5xH ktuo5n5xh = oej9vb3.QVd7WzeM;
                try {
                    gKPYI pCMOplmOO = ((WorkMgr_UtE8I3HR0) ktuo5n5xh.QVd7WzeM).pCMOplmOO(ilvuw61u);
                    Iterator it = ((Set) ktuo5n5xh.yzolvGg).iterator();
                    while (it.hasNext()) {
                        ((Executor) ktuo5n5xh.ETXmI).execute(new p9QMDCG((DsgP5lr) it.next(), pCMOplmOO, 1));
                    }
                } catch (B0iq3dAE unused2) {
                }
            }
        } else {
            Ads_z = false;
        }
        return Boolean.valueOf(Ads_z);
    }

    public /* synthetic */ g0gSAS22c(Net_oej9VB3 oej9vb3, int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = oej9vb3;
    }
}
