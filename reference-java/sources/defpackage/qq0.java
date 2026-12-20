package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class qq0 {
    public final UI_c6 ADIKda;
    public final kn0 HFMOOd6dn;
    public final jn0 UgSSdblux;
    public final String ezDzCv6;
    public final ag0 f6rOkeW;
    public final Context l844Z;
    public final W5H5um5N pCMOplmOO;
    public final String ul9uLJUM;
    public final String whjgU;

    public qq0(ag0 ag0Var, vQk05GH vqk05gh, String str, String str2, Context context, jn0 jn0Var, kn0 kn0Var, W5H5um5N w5H5um5N, UI_c6 c6Var) {
        this.f6rOkeW = ag0Var;
        this.whjgU = vqk05gh.ADIKda;
        this.ezDzCv6 = str;
        this.ul9uLJUM = str2;
        this.l844Z = context;
        this.UgSSdblux = jn0Var;
        this.HFMOOd6dn = kn0Var;
        this.pCMOplmOO = w5H5um5N;
        this.ADIKda = c6Var;
    }

    public static String whjgU(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final ArrayList f6rOkeW(in0 in0Var, zm0 zm0Var, boolean Ads_z, String str, String str2, List list, q00 q00Var, C9ZOf8Kr8 c9ZOf8Kr8) {
        String str3;
        long j;
        zm0 zm0Var2 = zm0Var;
        q00 q00Var2 = q00Var;
        String str4 = "1";
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String whjgU = whjgU(whjgU(whjgU((String) it.next(), "@gw_adlocid@", ((mn0) in0Var.f6rOkeW.AAWjF6fH).HFMOOd6dn), "@gw_adnetrefresh@", true != Ads_z ? "0" : str4), "@gw_sdkver@", this.whjgU);
            if (zm0Var2 != null) {
                String whjgU2 = whjgU(whjgU(whjgU(whjgU, "@gw_qdata@", zm0Var2.u7AVZt5), "@gw_adnetid@", zm0Var2.kYyJL6z), "@gw_allocid@", zm0Var2.LjzdkTaiR);
                Context context = this.l844Z;
                whjgU = Graphics_ucfY3hUbt.rDKpR1(whjgU2, context, zm0Var2.A05T2PMh, zm0Var2.rhcemTaC);
                qc qcVar = PoseTrack_tc.oQpyb;
                g5 g5Var = g5.l844Z;
                str3 = str4;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && zm0Var2.l844Z == 4) {
                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                    whjgU = whjgU(whjgU, "@gw_aps@", true != UI_d22.HFMOOd6dn(context) ? "0" : str3);
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.OnwhP)).booleanValue() && c9ZOf8Kr8 != null) {
                    int i = c9ZOf8Kr8.f6rOkeW;
                    String whjgU3 = whjgU(whjgU, "@gw_is@", i >= 0 ? Integer.toString(i) : "");
                    int i2 = c9ZOf8Kr8.whjgU;
                    String whjgU4 = whjgU(whjgU3, "@gw_fis@", i2 >= 0 ? Integer.toString(i2) : "");
                    int i3 = c9ZOf8Kr8.ezDzCv6;
                    whjgU = whjgU(whjgU4, "@gw_sfis@", i3 >= 0 ? Integer.toString(i3) : "");
                }
            } else {
                str3 = str4;
            }
            ag0 ag0Var = this.f6rOkeW;
            String whjgU5 = whjgU(whjgU, "@gw_adnetstatus@", ag0Var.ul9uLJUM());
            synchronized (ag0Var) {
                j = ag0Var.pCMOplmOO;
            }
            String whjgU6 = whjgU(whjgU(whjgU(whjgU5, "@gw_ttr@", Long.toString(j, 10)), "@gw_seqnum@", this.ezDzCv6), "@gw_sessid@", this.ul9uLJUM);
            qc qcVar2 = PoseTrack_tc.DbGQX10CH;
            g5 g5Var2 = g5.l844Z;
            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                if (q00Var2 != null) {
                    AtomicLong atomicLong = q00Var2.f6rOkeW;
                    if (atomicLong.get() > 0) {
                        whjgU6 = whjgU(whjgU6, "@gw_placement_id@", Long.toString(atomicLong.get(), 10));
                    }
                }
                whjgU6 = whjgU(whjgU6, "@gw_placement_id@", "");
            }
            boolean z2 = false;
            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.MlWa5Jurj)).booleanValue() && !TextUtils.isEmpty(str)) {
                z2 = true;
            }
            boolean isEmpty = TextUtils.isEmpty(str2);
            boolean z3 = !isEmpty;
            if (!z2) {
                if (!isEmpty) {
                    z3 = true;
                }
                arrayList.add(whjgU6);
                zm0Var2 = zm0Var;
                q00Var2 = q00Var;
                str4 = str3;
            }
            if (this.ADIKda.f6rOkeW(Uri.parse(whjgU6))) {
                Uri.Builder buildUpon = Uri.parse(whjgU6).buildUpon();
                if (z2) {
                    buildUpon = buildUpon.appendQueryParameter("ms", str);
                }
                if (z3) {
                    buildUpon = buildUpon.appendQueryParameter("attok", str2);
                }
                whjgU6 = buildUpon.build().toString();
                arrayList.add(whjgU6);
                zm0Var2 = zm0Var;
                q00Var2 = q00Var;
                str4 = str3;
            }
            arrayList.add(whjgU6);
            zm0Var2 = zm0Var;
            q00Var2 = q00Var;
            str4 = str3;
        }
        return arrayList;
    }
}
