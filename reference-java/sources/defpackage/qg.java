package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public final class qg implements yg {
    public static final Pattern f6rOkeW = Pattern.compile("^[a-zA-Z]([a-zA-Z0-9]|:|-|_)*$");
    public static final Pattern whjgU = Pattern.compile("^[0-9]*(,[0-9]*)*$");

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        UI_zs zsVar = (UI_zs) obj;
        String str = (String) map.get("action");
        boolean equals = "tick".equals(str);
        Pattern pattern = f6rOkeW;
        if (!equals) {
            if ("experiment".equals(str)) {
                String str2 = (String) map.get(ES6Iterator.VALUE_PROPERTY);
                if (TextUtils.isEmpty(str2)) {
                    int i = s90.whjgU;
                    s90.HFMOOd6dn("No value given for CSI experiment.");
                    return;
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZgcfN)).booleanValue() || whjgU.matcher(str2).matches()) {
                    ((bd) zsVar.LyrUgTu().QVd7WzeM).ezDzCv6("e", str2);
                    return;
                } else {
                    int i2 = s90.whjgU;
                    s90.ezDzCv6("Invalid value given for CSI experiment. Should be a comma separated list Ads_of numbers.");
                    return;
                }
            }
            if ("extra".equals(str)) {
                String str3 = (String) map.get("name");
                String str4 = (String) map.get(ES6Iterator.VALUE_PROPERTY);
                if (TextUtils.isEmpty(str4)) {
                    int i3 = s90.whjgU;
                    s90.HFMOOd6dn("No value given for CSI extra.");
                    return;
                }
                if (TextUtils.isEmpty(str3)) {
                    int i4 = s90.whjgU;
                    s90.HFMOOd6dn("No name given for CSI extra.");
                    return;
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZgcfN)).booleanValue() || pattern.matcher(str3).matches()) {
                    ((bd) zsVar.LyrUgTu().QVd7WzeM).ezDzCv6(str3, str4);
                    return;
                } else {
                    int i5 = s90.whjgU;
                    s90.ezDzCv6("Invalid name given for CSI extra. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                    return;
                }
            }
            return;
        }
        String str5 = (String) map.get("label");
        String str6 = (String) map.get("start_label");
        String str7 = (String) map.get("timestamp");
        if (TextUtils.isEmpty(str5)) {
            int i6 = s90.whjgU;
            s90.HFMOOd6dn("No label given for CSI tick.");
            return;
        }
        qc qcVar = PoseTrack_tc.ZgcfN;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && !pattern.matcher(str5).matches()) {
            int i7 = s90.whjgU;
            s90.ezDzCv6("Invalid label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
            return;
        }
        if (TextUtils.isEmpty(str7)) {
            int Ads_i8 = s90.whjgU;
            s90.HFMOOd6dn("No timestamp given for CSI tick.");
            return;
        }
        try {
            long parseLong = Long.parseLong(str7);
            h32 h32Var = h32.YjE2wtb2;
            h32Var.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            h32Var.QVd7WzeM.getClass();
            long elapsedRealtime = (parseLong - currentTimeMillis) + SystemClock.elapsedRealtime();
            if (true == TextUtils.isEmpty(str6)) {
                str6 = "native:view_load";
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && !pattern.matcher(str6).matches()) {
                int UI_i9 = s90.whjgU;
                s90.ezDzCv6("Invalid start label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                return;
            }
            WorkMgr_kKz4q LyrUgTu = zsVar.LyrUgTu();
            HashMap hashMap = (HashMap) LyrUgTu.AAWjF6fH;
            zc zcVar = (zc) hashMap.get(str6);
            String[] strArr = {str5};
            if (zcVar != null) {
                ((bd) LyrUgTu.QVd7WzeM).f6rOkeW(zcVar, elapsedRealtime, strArr);
            }
            hashMap.put(str5, new zc(elapsedRealtime, null, null));
        } catch (NumberFormatException unused) {
            int i10 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }
}
