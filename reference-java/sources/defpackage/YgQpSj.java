package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class YgQpSj {
    public final Model3D_eCfmV f6rOkeW;
    public final AQxJ86p36 whjgU;

    public YgQpSj(Model3D_eCfmV ecfmv, AQxJ86p36 aQxJ86p36) {
        ecfmv.getClass();
        aQxJ86p36.getClass();
        this.f6rOkeW = ecfmv;
        this.whjgU = aQxJ86p36;
    }

    public final YgQpSj UgSSdblux(Model3D_eCfmV ecfmv) {
        return ecfmv == this.f6rOkeW ? this : new YgQpSj(ecfmv, this.whjgU);
    }

    public final PoseTrack_Wceabcfl ezDzCv6() {
        Model3D_eCfmV ecfmv = this.f6rOkeW;
        return new PoseTrack_Wceabcfl(ecfmv.f6rOkeW, ecfmv.HFMOOd6dn());
    }

    public final boolean f6rOkeW(String str) {
        str.getClass();
        if (str.length() > 0) {
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else if (this.whjgU.whjgU.containsKey(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final YgQpSj l844Z(dLG4I dlg4i) {
        dlg4i.getClass();
        return UgSSdblux((Model3D_eCfmV) dlg4i.invoke(this.f6rOkeW));
    }

    public final YgQpSj ul9uLJUM(String str) {
        str.getClass();
        if (!f6rOkeW(str)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(3);
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            arrayList.add(EffectDef_ts0.WfEYtijf(str, "xyz".charAt(i2)));
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (!whjgU((String) obj)) {
                    return this;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(3);
        for (int i4 = 0; i4 < 3; i4++) {
            arrayList2.add(EffectDef_ts0.WfEYtijf(str, "xyz".charAt(i4)));
        }
        boolean isEmpty = arrayList2.isEmpty();
        Model3D_eCfmV ecfmv = this.f6rOkeW;
        if (!isEmpty) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                if (!ecfmv.A05T2PMh((String) obj2)) {
                    return !f6rOkeW(str) ? this : UgSSdblux(ecfmv.f6rOkeW(str));
                }
            }
        }
        return !f6rOkeW(str) ? this : UgSSdblux(ecfmv.WfEYtijf(ecfmv.ezDzCv6, str));
    }

    public final boolean whjgU(String str) {
        String str2;
        str.getClass();
        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str);
        return vm8bbaTX != null && (str2 = (String) vm8bbaTX.ADIKda) != null && f6rOkeW(str2) && this.f6rOkeW.DeqBrqJkz(str);
    }
}
