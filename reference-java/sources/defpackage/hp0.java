package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public interface hp0 {
    static hp0 ADIKda(Context context, int i, int i2, sw1 sw1Var) {
        boolean matches;
        hp0 pCMOplmOO = pCMOplmOO(context, i);
        if (pCMOplmOO instanceof ip0) {
            ip0 ip0Var = (ip0) pCMOplmOO;
            ip0Var.wZgCypW();
            ip0Var.ETXmI(i2);
            ip0Var.v1apS(EffectDef_swMCD5Wa.jFnKp(sw1Var.O6GpiiET));
            String str = sw1Var.kYyJL6z;
            if (TextUtils.isEmpty(str)) {
                matches = false;
            } else {
                matches = Pattern.matches((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qRyk3wvH), str);
            }
            if (matches) {
                ip0Var.ezDzCv6(str);
            }
        }
        return pCMOplmOO;
    }

    static hp0 pCMOplmOO(Context context, int i) {
        boolean booleanValue;
        if (lp0.f6rOkeW()) {
            int i2 = i - 2;
            if (i2 == 20 || i2 == 21) {
                booleanValue = ((Boolean) vd.l844Z.udFZ2CUi()).booleanValue();
            } else if (i2 != 110) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        booleanValue = ((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        booleanValue = ((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue();
                        break;
                    case 5:
                        booleanValue = ((Boolean) vd.whjgU.udFZ2CUi()).booleanValue();
                        break;
                }
            } else {
                booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UPqvNMx)).booleanValue();
            }
            if (booleanValue) {
                return new ip0(context, i);
            }
        }
        return new zp0();
    }

    hp0 AAWjF6fH(Ads_q90 q90Var);

    hp0 ETXmI(int i);

    hp0 HFMOOd6dn(PoseTrack_BwRocq bwRocq);

    hp0 LyrUgTu(String str);

    boolean QVd7WzeM();

    hp0 UgSSdblux();

    hp0 ezDzCv6(String str);

    hp0 f6rOkeW();

    hp0 l844Z(Throwable th);

    boolean ul9uLJUM();

    hp0 v1apS(int i);

    hp0 vnhhF08tq(String str);

    hp0 whjgU(boolean Ads_z);

    jp0 yzolvGg();
}
