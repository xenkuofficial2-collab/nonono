package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class MediaCodec_q20 implements zt, y71, dd0, UI_jt0, n71, rh0, s21, t21, ga0, m32, s42 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public MediaCodec_q20(int i) {
        this.ADIKda = i;
        switch (i) {
            case 11:
                this.AAWjF6fH = new AtomicBoolean(false);
                break;
        }
    }

    private final void K9OlLG(Throwable th) {
    }

    private final void VqSO4Lt() {
    }

    public static MediaCodec_q20 qLct9R1Ik(int i) {
        return new MediaCodec_q20(12, ol1.f6rOkeW(td1.f6rOkeW(i)));
    }

    @Override // defpackage.rh0
    public void AAWjF6fH(xy xyVar) {
        Ads_xm0 xm0Var = (Ads_xm0) this.AAWjF6fH;
        h80 h80Var = (h80) xyVar;
        synchronized (xm0Var) {
            try {
                xm0Var.ETXmI = h80Var;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.g190Ew0u)).booleanValue()) {
                    h80Var.O6GpiiET.f6rOkeW = xm0Var.QVd7WzeM;
                }
                xm0Var.ETXmI.f6rOkeW();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s42
    public void ADIKda(Bundle bundle) {
        ((MediaCodec) this.AAWjF6fH).setParameters(bundle);
    }

    @Override // defpackage.s42
    public void ETXmI(int i, int i2, int i3, long j) {
        ((MediaCodec) this.AAWjF6fH).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.dd0
    public h2YQEP HFMOOd6dn(pn pnVar) {
        wc0 wc0Var = (wc0) ((UI_SfPYoFu) this.AAWjF6fH).QVd7WzeM;
        String str = pnVar.K9OlLG;
        synchronized (wc0Var.AAWjF6fH) {
            try {
                int i = wc0Var.K9OlLG;
                if (i != 1 && i != 3) {
                    return PoseTrack_fr1.j8bBm6Bc(new bd0(2));
                }
                if (wc0Var.QVd7WzeM) {
                    return wc0Var.ADIKda;
                }
                wc0Var.K9OlLG = 3;
                wc0Var.QVd7WzeM = true;
                wc0Var.wZgCypW = str;
                wc0Var.LyrUgTu.yzolvGg();
                pq pqVar = wc0Var.ADIKda;
                pqVar.ADIKda.l844Z(new vc0(wc0Var, 0), kq.pCMOplmOO);
                return pqVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s42
    public void LyrUgTu(int i, MediaCodec_ks1 ks1Var, long j, int i2) {
        ((MediaCodec) this.AAWjF6fH).queueSecureInputBuffer(i, 0, ks1Var.ADIKda, j, i2);
    }

    @Override // defpackage.s21
    public Iterator QVd7WzeM(JFQRMx jFQRMx, CharSequence charSequence) {
        return new p21(jFQRMx, charSequence, new UI_kt(((DataModel_i21) this.AAWjF6fH).AAWjF6fH.matcher(charSequence)), 1);
    }

    @Override // defpackage.UI_jt0
    /* renamed from: UgSSdblux */
    public synchronized void mo10UgSSdblux() {
        UI_jt0 jt0Var = (UI_jt0) this.AAWjF6fH;
        if (jt0Var != null) {
            jt0Var.mo10UgSSdblux();
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 2:
                synchronized (this) {
                    Ads_eb0 eb0Var = (Ads_eb0) this.AAWjF6fH;
                    eb0Var.ezDzCv6 = true;
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    eb0Var.ul9uLJUM((int) (SystemClock.elapsedRealtime() - eb0Var.ul9uLJUM), "com.google.android.gms.ads.MobileAds", "Internal Error.", false);
                    eb0Var.l844Z.whjgU(new Exception());
                }
                return;
            case 3:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue()) {
                    Matcher matcher = mc0.pCMOplmOO.matcher(th.getMessage());
                    if (matcher.matches()) {
                        String group = matcher.group(1);
                        mc0 mc0Var = (mc0) this.AAWjF6fH;
                        int parseInt = Integer.parseInt(group);
                        td0 td0Var = mc0Var.l844Z;
                        synchronized (td0Var.HFMOOd6dn) {
                            td0Var.whjgU = parseInt;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.s42
    public void ezDzCv6() {
    }

    @Override // defpackage.n71
    public h2YQEP f6rOkeW() {
        Bundle bundle;
        String str;
        HashMap hashMap;
        r51 f6rOkeW;
        lk0 lk0Var = (lk0) this.AAWjF6fH;
        qc qcVar = PoseTrack_tc.CCFXPF0;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        String str2 = lk0Var.l844Z.HFMOOd6dn;
        if (booleanValue) {
            str2 = str2.toLowerCase(Locale.ROOT);
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ywkS2)).booleanValue()) {
            gb0 gb0Var = lk0Var.pCMOplmOO;
            synchronized (gb0Var) {
                bundle = new Bundle(gb0Var.ADIKda);
            }
        } else {
            bundle = new Bundle();
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.V6BxoNN8m)).booleanValue()) {
            cq LyrUgTu = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu();
            str = (TextUtils.isEmpty(LyrUgTu.l844Z) || LyrUgTu.HFMOOd6dn == null) ? "EMPTY" : LyrUgTu.whjgU() ? "VALID" : "INVALID";
        } else {
            str = "";
        }
        String str3 = str;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = lk0Var.l844Z.LjzdkTaiR;
        if (jSONArray != null) {
            HashMap hashMap2 = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String str4 = "";
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        str4 = optJSONArray.getString(0);
                    }
                    String str5 = str4;
                    if (!TextUtils.isEmpty(str5)) {
                        JSONObject optJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle2 = new Bundle();
                        if (optJSONObject != null) {
                            Iterator<String> keys = optJSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                bundle2.putString(next, optJSONObject.optString(next, ""));
                            }
                        }
                        hashMap2.put(str5, new bh0(str5, true, true, false, bundle2));
                    }
                } catch (JSONException unused) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("RecursiveRtbAdapterMap.parseAdapters", new JSONException("Malformed RTB adapter config."));
                    s90.whjgU();
                }
            }
            lk0Var.whjgU(arrayList, hashMap2);
        } else {
            boolean booleanValue2 = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.TgaWQ)).booleanValue();
            yg0 yg0Var = lk0Var.ezDzCv6;
            String str6 = lk0Var.ADIKda;
            if (booleanValue2) {
                synchronized (yg0Var) {
                    try {
                        r51 f6rOkeW2 = yg0Var.f6rOkeW(str6, str2);
                        r51 ADIKda = yg0Var.ADIKda(str2);
                        hashMap = new HashMap();
                        Iterator it = f6rOkeW2.entrySet().iterator();
                        while (true) {
                            x21 x21Var = (x21) it;
                            if (!x21Var.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) x21Var.next();
                            String str7 = (String) entry.getKey();
                            if (ADIKda.containsKey(str7)) {
                                bh0 bh0Var = (bh0) ADIKda.get(str7);
                                List list = (List) entry.getValue();
                                hashMap.put(str7, new bh0(str7, bh0Var.whjgU, bh0Var.ezDzCv6, bh0Var.ul9uLJUM, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                            }
                        }
                        YVf3er l844Z = ADIKda.entrySet().l844Z();
                        while (true) {
                            x21 x21Var2 = (x21) l844Z;
                            if (!x21Var2.hasNext()) {
                                break;
                            }
                            Map.Entry entry2 = (Map.Entry) x21Var2.next();
                            String str8 = (String) entry2.getKey();
                            if (!hashMap.containsKey(str8) && ((bh0) entry2.getValue()).ul9uLJUM) {
                                hashMap.put(str8, (bh0) entry2.getValue());
                            }
                        }
                    } finally {
                    }
                }
                lk0Var.whjgU(arrayList, hashMap);
            } else {
                Iterator it2 = yg0Var.f6rOkeW(str6, str2).entrySet().iterator();
                while (true) {
                    x21 x21Var3 = (x21) it2;
                    if (!x21Var3.hasNext()) {
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) x21Var3.next();
                    String str9 = (String) entry3.getKey();
                    List list2 = (List) entry3.getValue();
                    Bundle bundle3 = lk0Var.l844Z.ul9uLJUM.O6GpiiET;
                    arrayList.add(lk0Var.ezDzCv6(str9, list2, bundle3 != null ? bundle3.getBundle(str9) : null, true, true));
                }
                synchronized (yg0Var) {
                    f6rOkeW = TextUtils.isEmpty(h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z) ? r51.ETXmI : r51.f6rOkeW(yg0Var.whjgU);
                }
                lk0Var.whjgU(arrayList, f6rOkeW);
            }
        }
        return PoseTrack_fr1.NypfFTf(arrayList).rj2oTU(new UI_Vf3bI(9, arrayList, bundle, str3), lk0Var.f6rOkeW);
    }

    @Override // defpackage.s42
    public void l844Z() {
    }

    @Override // defpackage.zt
    public void pCMOplmOO(int i, String str, String str2, boolean Ads_z) {
        fa faVar = (fa) this.AAWjF6fH;
        if (Ads_z) {
            faVar.ezDzCv6();
            return;
        }
        int length = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 58 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb.append("Image Web View failed to load. Error code: ");
        sb.append(i);
        sb.append(", Description: ");
        sb.append(str);
        faVar.whjgU(new dg0(1, H6OWkXZ5h.rGxYDgGQl(", Failing URL: ", str2, sb)));
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 2:
                String str = (String) obj;
                synchronized (this) {
                    Ads_eb0 eb0Var = (Ads_eb0) this.AAWjF6fH;
                    eb0Var.ezDzCv6 = true;
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    eb0Var.ul9uLJUM((int) (SystemClock.elapsedRealtime() - eb0Var.ul9uLJUM), "com.google.android.gms.ads.MobileAds", "", true);
                    eb0Var.ADIKda.execute(new UI_ut(this, 11, str));
                }
                return;
            case 3:
                in0 in0Var = (in0) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue()) {
                    mc0 mc0Var = (mc0) this.AAWjF6fH;
                    bn0 bn0Var = (bn0) in0Var.whjgU.AAWjF6fH;
                    td0 td0Var = mc0Var.l844Z;
                    int i = bn0Var.UgSSdblux;
                    synchronized (td0Var.HFMOOd6dn) {
                        td0Var.whjgU = i;
                    }
                    td0 td0Var2 = mc0Var.l844Z;
                    long j = bn0Var.HFMOOd6dn;
                    synchronized (td0Var2.pCMOplmOO) {
                        td0Var2.ezDzCv6 = j;
                    }
                    return;
                }
                return;
            default:
                ((hp0) this.AAWjF6fH).f6rOkeW();
                return;
        }
    }

    @Override // defpackage.UI_jt0
    /* renamed from: ul9uLJUM, reason: collision with other method in class */
    public synchronized void mo309ul9uLJUM() {
        UI_jt0 jt0Var = (UI_jt0) this.AAWjF6fH;
        if (jt0Var != null) {
            jt0Var.mo309ul9uLJUM();
        }
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 14:
                int i = MLInfer_gw1.OR3ZV9Ue;
                ((w3) obj).Je7HgT(((dy1) this.AAWjF6fH).l844Z);
                break;
            default:
                ((wy1) obj).f6rOkeW((i42) this.AAWjF6fH);
                break;
        }
    }

    @Override // defpackage.s42
    public void whjgU() {
    }

    @Override // defpackage.UI_jt0
    public synchronized void yzolvGg(View view) {
        UI_jt0 jt0Var = (UI_jt0) this.AAWjF6fH;
        if (jt0Var != null) {
            jt0Var.yzolvGg(view);
        }
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        return this.AAWjF6fH;
    }

    public /* synthetic */ MediaCodec_q20(ty1 ty1Var, i42 i42Var, dt1 dt1Var) {
        this.ADIKda = 16;
        this.AAWjF6fH = i42Var;
    }

    public /* synthetic */ MediaCodec_q20(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public MediaCodec_q20(Ads_eb0 eb0Var) {
        this.ADIKda = 2;
        Objects.requireNonNull(eb0Var);
        this.AAWjF6fH = eb0Var;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public /* synthetic */ Object mo308f6rOkeW() {
        int i = gu1.efpUr;
        return (js) this.AAWjF6fH;
    }

    @Override // defpackage.rh0
    /* renamed from: f6rOkeW */
    public void mo11f6rOkeW() {
        switch (this.ADIKda) {
            case 7:
                Ads_xm0 xm0Var = (Ads_xm0) this.AAWjF6fH;
                synchronized (xm0Var) {
                    xm0Var.ETXmI = null;
                }
                return;
            default:
                return;
        }
    }
}
