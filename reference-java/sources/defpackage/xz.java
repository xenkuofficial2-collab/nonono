package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class xz {
    public final Executor AAWjF6fH;
    public final zMKNSE0bB ADIKda;
    public final te0 ETXmI;
    public in0 HFMOOd6dn;
    public final zc0 QVd7WzeM;
    public final d30 UgSSdblux;
    public final yo0 ezDzCv6;
    public final pc0 f6rOkeW;
    public final eg0 l844Z;
    public final UI_SfPYoFu pCMOplmOO;
    public final v01 ul9uLJUM;
    public final mn0 whjgU;

    public xz(pc0 pc0Var, mn0 mn0Var, yo0 yo0Var, v01 v01Var, eg0 eg0Var, d30 d30Var, in0 in0Var, UI_SfPYoFu sfPYoFu, zMKNSE0bB zmknse0bb, jq jqVar, zc0 zc0Var, te0 te0Var) {
        this.f6rOkeW = pc0Var;
        this.whjgU = mn0Var;
        this.ezDzCv6 = yo0Var;
        this.ul9uLJUM = v01Var;
        this.l844Z = eg0Var;
        this.UgSSdblux = d30Var;
        this.HFMOOd6dn = in0Var;
        this.pCMOplmOO = sfPYoFu;
        this.ADIKda = zmknse0bb;
        this.AAWjF6fH = jqVar;
        this.QVd7WzeM = zc0Var;
        this.ETXmI = te0Var;
    }

    public final vo0 ezDzCv6(h2YQEP h2yqep) {
        t1 qLct9R1Ik = this.ezDzCv6.f6rOkeW(h2yqep, wo0.RENDERER).VqSO4Lt(new GLRender_qv0(this)).qLct9R1Ik(this.l844Z);
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LyM2S)).booleanValue()) {
            qLct9R1Ik = qLct9R1Ik.rj2oTU(((Integer) r0.ezDzCv6.f6rOkeW(PoseTrack_tc.rpGjxz)).intValue());
        }
        return qLct9R1Ik.rGxYDgGQl();
    }

    public final vo0 f6rOkeW(h2YQEP h2yqep) {
        if (this.HFMOOd6dn != null) {
            yo0 yo0Var = this.ezDzCv6;
            wo0 wo0Var = wo0.SERVER_TRANSACTION;
            Objects.requireNonNull(yo0Var);
            return new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) PoseTrack_fr1.YjE2wtb2(this.HFMOOd6dn)).rGxYDgGQl();
        }
        GLRender_OJUnVTXYQ oJUnVTXYQ = h32.YjE2wtb2.AAWjF6fH;
        oJUnVTXYQ.getClass();
        qc qcVar = PoseTrack_tc.HdAmwxkXH;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            synchronized (oJUnVTXYQ.QVd7WzeM) {
                try {
                    oJUnVTXYQ.LjzdkTaiR();
                    ScheduledFuture scheduledFuture = (ScheduledFuture) oJUnVTXYQ.ADIKda;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    oJUnVTXYQ.ADIKda = kq.ul9uLJUM.schedule((UI_Q0IZm) oJUnVTXYQ.AAWjF6fH, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Qk1PpbYtY)).longValue(), TimeUnit.MILLISECONDS);
                } finally {
                }
            }
        }
        return this.ezDzCv6.f6rOkeW(h2yqep, wo0.SERVER_TRANSACTION).qLct9R1Ik(new th(4, this.QVd7WzeM)).rGxYDgGQl();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0278 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0211 A[Catch: all -> 0x00fc, TryCatch #12 {all -> 0x00fc, blocks: (B:35:0x009a, B:37:0x00ba, B:40:0x00c2, B:42:0x00cf, B:44:0x00e7, B:45:0x0113, B:47:0x011e, B:49:0x0126, B:50:0x012c, B:54:0x0135, B:57:0x016d, B:60:0x0149, B:63:0x0158, B:65:0x0172, B:68:0x00ff, B:70:0x0186, B:74:0x01a5, B:78:0x01ad, B:80:0x01cf, B:82:0x01e5, B:84:0x0207, B:85:0x021c, B:88:0x0230, B:94:0x0243, B:95:0x0244, B:96:0x0251, B:99:0x0256, B:100:0x0257, B:106:0x026d, B:108:0x027e, B:113:0x0271, B:117:0x0274, B:121:0x0276, B:122:0x0277, B:125:0x027d, B:129:0x0291, B:130:0x0211, B:131:0x01f8, B:134:0x01bb, B:137:0x0194, B:138:0x0199, B:124:0x0278, B:102:0x0258, B:104:0x0262, B:90:0x0231, B:92:0x023b), top: B:34:0x009a, inners: #2, #4, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0207 A[Catch: all -> 0x00fc, TryCatch #12 {all -> 0x00fc, blocks: (B:35:0x009a, B:37:0x00ba, B:40:0x00c2, B:42:0x00cf, B:44:0x00e7, B:45:0x0113, B:47:0x011e, B:49:0x0126, B:50:0x012c, B:54:0x0135, B:57:0x016d, B:60:0x0149, B:63:0x0158, B:65:0x0172, B:68:0x00ff, B:70:0x0186, B:74:0x01a5, B:78:0x01ad, B:80:0x01cf, B:82:0x01e5, B:84:0x0207, B:85:0x021c, B:88:0x0230, B:94:0x0243, B:95:0x0244, B:96:0x0251, B:99:0x0256, B:100:0x0257, B:106:0x026d, B:108:0x027e, B:113:0x0271, B:117:0x0274, B:121:0x0276, B:122:0x0277, B:125:0x027d, B:129:0x0291, B:130:0x0211, B:131:0x01f8, B:134:0x01bb, B:137:0x0194, B:138:0x0199, B:124:0x0278, B:102:0x0258, B:104:0x0262, B:90:0x0231, B:92:0x023b), top: B:34:0x009a, inners: #2, #4, #6, #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vo0 whjgU() {
        z61 j8bBm6Bc;
        String str;
        int i;
        String str2;
        String str3;
        String string;
        mn0 mn0Var = this.whjgU;
        if (!mn0Var.v1apS) {
            sw1 sw1Var = mn0Var.ul9uLJUM;
            if (sw1Var.rDKpR1 != null || sw1Var.efpUr != null) {
                yo0 yo0Var = this.ezDzCv6;
                wo0 wo0Var = wo0.PRELOADED_LOADER;
                Objects.requireNonNull(yo0Var);
                pc0 pc0Var = this.f6rOkeW;
                qc qcVar = PoseTrack_tc.IeSHm;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    pc0Var.wZgCypW = pc0Var.ul9uLJUM.rGxYDgGQl;
                    cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, pc0Var.ADIKda, "scar-preloader-ready");
                }
                String str4 = pc0Var.ul9uLJUM.ul9uLJUM.rDKpR1;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = "";
                    try {
                        str5 = new JSONObject(str4).optString("request_id", "");
                    } catch (JSONException unused) {
                    }
                    qc qcVar2 = PoseTrack_tc.X3skV1y;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && str5.isEmpty()) {
                        int lastIndexOf = str4.lastIndexOf("&request_id=");
                        str5 = lastIndexOf != -1 ? str4.substring(lastIndexOf + 12) : "";
                    }
                    String str6 = str5;
                    if (TextUtils.isEmpty(str6)) {
                        j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(new dg0(15, "Invalid ad string."));
                    } else {
                        synchronized (pc0Var.ETXmI) {
                            try {
                                d02 d02Var = (d02) pc0Var.f6rOkeW.EdgpIq.ul9uLJUM();
                                ba0 ba0Var = pc0Var.ADIKda;
                                String f6rOkeW = d02Var.f6rOkeW(str6, ba0Var);
                                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && !TextUtils.isEmpty(f6rOkeW)) {
                                    try {
                                        JSONObject optJSONObject = new JSONObject(f6rOkeW).optJSONObject("extras");
                                        if (optJSONObject != null) {
                                            if ((((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.eLrjA)).booleanValue() ? Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Br5F9bqv)).split(",")) : Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.XjrT0j)).split(","))).contains(EffectDef_swMCD5Wa.Nz1TwXGk(optJSONObject.optString("query_info_type", "")))) {
                                                int lastIndexOf2 = str4.lastIndexOf("&");
                                                String substring = lastIndexOf2 != -1 ? str4.substring(0, lastIndexOf2) : null;
                                                if (!TextUtils.isEmpty(substring)) {
                                                    try {
                                                        byte[] decode = Base64.decode(substring, 11);
                                                        byte[] bytes = str6.getBytes(StandardCharsets.UTF_8);
                                                        if (!TextUtils.isEmpty(f6rOkeW)) {
                                                            try {
                                                                string = new JSONObject(f6rOkeW).getString("arek");
                                                            } catch (JSONException e) {
                                                                s90.f6rOkeW("Failed to get key from QueryJSONMap".concat(e.toString()));
                                                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CryptoUtils.getKeyFromQueryJsonMap", e);
                                                            }
                                                            str4 = qn0.f6rOkeW(decode, bytes, string, ba0Var);
                                                        }
                                                        string = null;
                                                        str4 = qn0.f6rOkeW(decode, bytes, string, ba0Var);
                                                    } catch (IllegalArgumentException e2) {
                                                        s90.f6rOkeW("Failed to decode the adResponse. ".concat(e2.toString()));
                                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PreloadedLoader.decryptAdResponseIfNecessary", e2);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (JSONException unused2) {
                                    }
                                }
                                if (TextUtils.isEmpty(str4)) {
                                    str = "";
                                } else {
                                    try {
                                        str = new JSONObject(str4).optString("render_id", "");
                                    } catch (JSONException unused3) {
                                        str = "";
                                    }
                                }
                                String str7 = str;
                                if (!TextUtils.isEmpty(str7)) {
                                    String str8 = "";
                                    try {
                                        str8 = new String(Base64.decode(str7, 0), StandardCharsets.UTF_8);
                                    } catch (IllegalArgumentException e3) {
                                        s90.f6rOkeW("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(str7)));
                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PreloadedLoader.decodeRenderId", e3);
                                    }
                                    List VqSO4Lt = JFQRMx.l844Z(new d21(':')).VqSO4Lt(str8);
                                    if (VqSO4Lt.size() == 2) {
                                        str2 = (String) VqSO4Lt.get(0);
                                        i = Integer.parseInt((String) VqSO4Lt.get(1));
                                        Pair pair = str2 == null ? new Pair(str2, Integer.valueOf(i)) : new Pair("", 0);
                                        str3 = (String) pair.first;
                                        int intValue = ((Integer) pair.second).intValue();
                                        if (!TextUtils.isEmpty(str3) && intValue > 0) {
                                            synchronized (d02Var) {
                                                try {
                                                    yy1 yy1Var = (yy1) d02Var.l844Z.get(str6);
                                                    if (yy1Var != null) {
                                                        if (yy1Var.ezDzCv6.contains(str3)) {
                                                            j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(new dg0(10, "The ad has already been shown."));
                                                        }
                                                    }
                                                    synchronized (d02Var) {
                                                        try {
                                                            yy1 yy1Var2 = (yy1) d02Var.l844Z.get(str6);
                                                            if (yy1Var2 != null) {
                                                                HashSet hashSet = yy1Var2.ezDzCv6;
                                                                hashSet.add(str3);
                                                                if (hashSet.size() < intValue) {
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    if (!TextUtils.isEmpty(f6rOkeW)) {
                                                        j8bBm6Bc = pc0Var.f6rOkeW(str4, pc0Var.ezDzCv6(f6rOkeW));
                                                    }
                                                } finally {
                                                }
                                            }
                                        }
                                        synchronized (d02Var) {
                                            d02Var.l844Z.remove(str6);
                                        }
                                        if (!TextUtils.isEmpty(f6rOkeW)) {
                                        }
                                    } else {
                                        s90.f6rOkeW("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(str7)));
                                    }
                                }
                                i = 0;
                                str2 = null;
                                if (str2 == null) {
                                }
                                str3 = (String) pair.first;
                                int intValue2 = ((Integer) pair.second).intValue();
                                if (!TextUtils.isEmpty(str3)) {
                                    synchronized (d02Var) {
                                    }
                                }
                                synchronized (d02Var) {
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) j8bBm6Bc).rGxYDgGQl();
                }
                bm bmVar = pc0Var.ul9uLJUM.ul9uLJUM.efpUr;
                if (bmVar != null) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RGOVY85)).booleanValue()) {
                        String str9 = bmVar.ADIKda;
                        String str10 = bmVar.AAWjF6fH;
                        String str11 = "";
                        try {
                            str11 = new JSONObject(str9).optString("request_id", "");
                        } catch (JSONException unused4) {
                        }
                        String str12 = "";
                        try {
                            str12 = new JSONObject(str10).optString("request_id", "");
                        } catch (JSONException unused5) {
                        }
                        if (TextUtils.isEmpty(str12) || !str11.equals(str12)) {
                            pc0Var.ADIKda.f6rOkeW.put("ridmm", "true");
                        } else {
                            d02 d02Var2 = (d02) pc0Var.f6rOkeW.EdgpIq.ul9uLJUM();
                            synchronized (d02Var2) {
                                d02Var2.l844Z.remove(str11);
                            }
                            pc0Var.ADIKda.f6rOkeW.put("request_id", str11);
                        }
                    }
                    j8bBm6Bc = pc0Var.f6rOkeW(bmVar.ADIKda, pc0Var.ezDzCv6(bmVar.AAWjF6fH));
                    return new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) j8bBm6Bc).rGxYDgGQl();
                }
                j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(new dg0(14, "Mismatch request IDs."));
                return new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, (h2YQEP) j8bBm6Bc).rGxYDgGQl();
            }
        }
        return f6rOkeW(this.ADIKda.UgSSdblux());
    }
}
