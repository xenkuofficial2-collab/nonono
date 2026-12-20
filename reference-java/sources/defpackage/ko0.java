package defpackage;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ko0 {
    public final HashMap f6rOkeW = new HashMap();

    public final jo0 f6rOkeW(do0 do0Var, Context context, yn0 yn0Var, yc0 yc0Var) {
        do0 do0Var2;
        eo0 eo0Var;
        eo0 eo0Var2;
        HashMap hashMap = this.f6rOkeW;
        jo0 jo0Var = (jo0) hashMap.get(do0Var);
        if (jo0Var != null) {
            return jo0Var;
        }
        if (do0Var == do0.ADIKda) {
            qc qcVar = PoseTrack_tc.bdA7A;
            Ads_sc scVar = g5.l844Z.ezDzCv6;
            int intValue = ((Integer) scVar.f6rOkeW(qcVar)).intValue();
            int intValue2 = ((Integer) scVar.f6rOkeW(PoseTrack_tc.utkEm)).intValue();
            int intValue3 = ((Integer) scVar.f6rOkeW(PoseTrack_tc.JkxGXwEG)).intValue();
            String str = (String) scVar.f6rOkeW(PoseTrack_tc.kVycTzp);
            String str2 = (String) scVar.f6rOkeW(PoseTrack_tc.eAB0G);
            eo0Var = new eo0(context, do0Var, intValue, intValue2, intValue3, str, str2);
            do0Var2 = do0Var;
        } else {
            do0Var2 = do0Var;
            if (do0Var2 == do0.AAWjF6fH) {
                qc qcVar2 = PoseTrack_tc.aHWSCITjA;
                Ads_sc scVar2 = g5.l844Z.ezDzCv6;
                int intValue4 = ((Integer) scVar2.f6rOkeW(qcVar2)).intValue();
                int intValue5 = ((Integer) scVar2.f6rOkeW(PoseTrack_tc.bJeSc)).intValue();
                int intValue6 = ((Integer) scVar2.f6rOkeW(PoseTrack_tc.G2tUMZUkZ)).intValue();
                String str3 = (String) scVar2.f6rOkeW(PoseTrack_tc.igkqwSB);
                String str4 = (String) scVar2.f6rOkeW(PoseTrack_tc.gmbw3u);
                eo0Var2 = new eo0(context, do0Var2, intValue4, intValue5, intValue6, str3, str4);
            } else if (do0Var2 == do0.QVd7WzeM) {
                qc qcVar3 = PoseTrack_tc.p2h5R;
                Ads_sc scVar3 = g5.l844Z.ezDzCv6;
                int intValue7 = ((Integer) scVar3.f6rOkeW(qcVar3)).intValue();
                int intValue8 = ((Integer) scVar3.f6rOkeW(PoseTrack_tc.SDm45RNKd)).intValue();
                int intValue9 = ((Integer) scVar3.f6rOkeW(PoseTrack_tc.fSrzx9T)).intValue();
                String str5 = (String) scVar3.f6rOkeW(PoseTrack_tc.rFqu1);
                String str6 = (String) scVar3.f6rOkeW(PoseTrack_tc.fInga0ew);
                eo0Var2 = new eo0(context, do0Var2, intValue7, intValue8, intValue9, str5, str6);
            } else {
                eo0Var = null;
            }
            eo0Var = eo0Var2;
        }
        UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(eo0Var);
        jo0 jo0Var2 = new jo0(sfPYoFu, new Graphics_o35Jb(sfPYoFu, yn0Var, yc0Var));
        hashMap.put(do0Var2, jo0Var2);
        return jo0Var2;
    }
}
