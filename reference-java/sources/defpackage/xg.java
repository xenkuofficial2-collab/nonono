package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class xg {
    public static final UI_rg f6rOkeW = new UI_rg(12);
    public static final UI_rg whjgU = new UI_rg(13);
    public static final UI_rg ezDzCv6 = new UI_rg(14);
    public static final UI_rg ul9uLJUM = new UI_rg(15);
    public static final UI_rg l844Z = new UI_rg(16);
    public static final UI_rg UgSSdblux = new UI_rg(17);
    public static final tr HFMOOd6dn = new tr();
    public static final UI_rg pCMOplmOO = new UI_rg(25);
    public static final qg ADIKda = new qg();
    public static final PoseTrack_vg AAWjF6fH = new PoseTrack_vg();
    public static final UI_rg QVd7WzeM = new UI_rg(18);
    public static final UI_rg ETXmI = new UI_rg(19);
    public static final UI_rg yzolvGg = new UI_rg(0);
    public static final UI_rg LyrUgTu = new UI_rg(1);
    public static final UI_rg wZgCypW = new UI_rg(2);
    public static final UI_rg K9OlLG = new UI_rg(3);
    public static final UI_rg VqSO4Lt = new UI_rg(4);
    public static final UI_rg qLct9R1Ik = new UI_rg(5);
    public static final UI_rg rj2oTU = new UI_rg(6);
    public static final UI_rg rGxYDgGQl = new UI_rg(7);
    public static final UI_rg O6GpiiET = new UI_rg(8);
    public static final UI_rg v1apS = new UI_rg(9);
    public static final UI_rg LjzdkTaiR = new UI_rg(10);
    public static final UI_rg kYyJL6z = new UI_rg(11);

    public static h2YQEP f6rOkeW(UI_zs zsVar, String str) {
        String str2;
        Uri parse = Uri.parse(str);
        try {
            UI_c6 hRCPsn = zsVar.hRCPsn();
            UI_nn0 M2b6zB = zsVar.M2b6zB();
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zNSx0E)).booleanValue() || M2b6zB == null) {
                if (hRCPsn != null && hRCPsn.f6rOkeW(parse)) {
                    parse = hRCPsn.whjgU(parse, zsVar.getContext(), zsVar.EdgpIq(), zsVar.pCMOplmOO());
                }
            } else if (hRCPsn != null && hRCPsn.f6rOkeW(parse)) {
                parse = M2b6zB.f6rOkeW(parse, zsVar.getContext(), zsVar.EdgpIq(), zsVar.pCMOplmOO());
            }
        } catch (d6 unused) {
            String concat = "Unable to append parameter to URL: ".concat(str);
            int i = s90.whjgU;
            s90.HFMOOd6dn(concat);
        }
        HashMap hashMap = new HashMap();
        if (zsVar.IexGxNR() != null) {
            hashMap = zsVar.IexGxNR().rhcemTaC;
        }
        Context context = zsVar.getContext();
        Analytics_lp lpVar = h32.YjE2wtb2.u7AVZt5;
        if (lpVar.f6rOkeW(context)) {
            String ul9uLJUM2 = lpVar.ul9uLJUM(context);
            if (ul9uLJUM2 == null) {
                str2 = parse.toString();
            } else {
                qc qcVar = PoseTrack_tc.mGCpGuKJ;
                Ads_sc scVar = g5.l844Z.ezDzCv6;
                String str3 = (String) scVar.f6rOkeW(qcVar);
                String uri = parse.toString();
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.WAs82OgJ)).booleanValue() && uri.contains(str3)) {
                    lpVar.pCMOplmOO(context, "_ac", ul9uLJUM2, Analytics_lp.UgSSdblux((Map) hashMap.get("_ac")));
                    str2 = Graphics_ucfY3hUbt.jFnKp(context, uri).replace(str3, ul9uLJUM2);
                } else if (!TextUtils.isEmpty(parse.getQueryParameter("fbs_aeid")) || ((Boolean) scVar.f6rOkeW(PoseTrack_tc.xBmcM)).booleanValue()) {
                    str2 = uri;
                } else {
                    String uri2 = Graphics_ucfY3hUbt.Nz1TwXGk(Graphics_ucfY3hUbt.jFnKp(context, uri), "fbs_aeid", ul9uLJUM2).toString();
                    lpVar.pCMOplmOO(context, "_ac", ul9uLJUM2, Analytics_lp.UgSSdblux((Map) hashMap.get("_ac")));
                    str2 = uri2;
                }
            }
        } else {
            str2 = parse.toString();
        }
        long longValue = ((Long) zd.l844Z.udFZ2CUi()).longValue();
        if (longValue <= 0 || longValue > 263305000) {
            return PoseTrack_fr1.YjE2wtb2(str2);
        }
        v71 rj2oTU2 = v71.rj2oTU(zsVar.UhKhm3qDn());
        xUr1Qlpx xur1qlpx = xUr1Qlpx.ul9uLJUM;
        jq jqVar = kq.pCMOplmOO;
        return PoseTrack_fr1.jFnKp(PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.jFnKp(rj2oTU2, Throwable.class, xur1qlpx, jqVar), new ug(str2, 0), jqVar), Throwable.class, new ug(str2, 1), jqVar);
    }

    public static void whjgU(Map map, c40 c40Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.IhgDfIcZE)).booleanValue() && map.containsKey("Ads_sc") && ((String) map.get("Ads_sc")).equals("1") && c40Var != null) {
            c40Var.jaf6vzc1U();
        }
    }
}
