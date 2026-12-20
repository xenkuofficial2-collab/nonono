package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Insets;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.WindowInsetsAnimation;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.common.api.Status;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class WorkMgr_UtE8I3HR0 implements jnxg7gG, xN5HsWy5r, hNSQ3YVwM, j0, ujfDy, dPByL, y71, uo0, qe1 {
    public static WorkMgr_UtE8I3HR0 ETXmI;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_UtE8I3HR0(int i) {
        this(new Net_M1A8Hm7(22), 28, new long[10]);
        this.ADIKda = i;
        switch (i) {
            case 7:
                this.AAWjF6fH = new yhE6U(0);
                this.QVd7WzeM = new yhE6U(0);
                break;
            case 10:
                break;
            case 12:
                this.AAWjF6fH = new Object();
                this.QVd7WzeM = new LinkedHashMap();
                break;
            case 15:
                this.AAWjF6fH = Collections.synchronizedMap(new WeakHashMap());
                this.QVd7WzeM = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 28:
                break;
            default:
                UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
                Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                this.QVd7WzeM = new G4tDHF71Z(uXKMcjV, valueOf, (Dr4CJZP) uXKMcjV.f6rOkeW.invoke(valueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
        }
    }

    private final void LjzdkTaiR(Object obj) {
    }

    public static void O6GpiiET(WorkMgr_UtE8I3HR0 utE8I3HR0, MediaCodec_khwFzL khwfzl) {
        Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) khwfzl.AAWjF6fH;
        Net_M1A8Hm7 m1A8Hm72 = (Net_M1A8Hm7) utE8I3HR0.AAWjF6fH;
        long[] jArr = (long[]) m1A8Hm72.QVd7WzeM;
        long[] jArr2 = (long[]) m1A8Hm7.QVd7WzeM;
        long[] jArr3 = (long[]) khwfzl.QVd7WzeM;
        EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) m1A8Hm72.ETXmI;
        long[] jArr5 = (long[]) m1A8Hm7.ETXmI;
        long[] jArr6 = (long[]) m1A8Hm7.AAWjF6fH;
        EffectDef_q6Jrxn.BeCsUfuE(jArr4, jArr5, jArr6);
        EffectDef_q6Jrxn.BeCsUfuE((long[]) m1A8Hm72.AAWjF6fH, jArr6, jArr3);
        EffectDef_q6Jrxn.BeCsUfuE((long[]) utE8I3HR0.QVd7WzeM, jArr2, jArr5);
    }

    private final void rj2oTU(Throwable th) {
    }

    public void AAWjF6fH(f77t8IELi f77t8ieli) {
        WorkDatabase workDatabase = (WorkDatabase) this.AAWjF6fH;
        workDatabase.whjgU();
        workDatabase.ezDzCv6();
        try {
            ((WorkMgr_SxV8nZO) this.QVd7WzeM).l844Z(f77t8ieli);
            workDatabase.wZgCypW();
        } finally {
            workDatabase.QVd7WzeM();
        }
    }

    public Long ADIKda(String str) {
        WorkDatabase workDatabase = (WorkDatabase) this.AAWjF6fH;
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT long_value FROM Preference where `key`=?");
        ezDzCv6.l844Z(1, str);
        workDatabase.whjgU();
        Cursor yzolvGg = workDatabase.yzolvGg(ezDzCv6);
        try {
            Long l = null;
            if (yzolvGg.moveToFirst() && !yzolvGg.isNull(0)) {
                l = Long.valueOf(yzolvGg.getLong(0));
            }
            return l;
        } finally {
            yzolvGg.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    public tWQNJN ETXmI(eXpGV3HnN expgv3hnn) {
        tWQNJN twqnjn;
        synchronized (this.AAWjF6fH) {
            twqnjn = (tWQNJN) ((LinkedHashMap) this.QVd7WzeM).remove(expgv3hnn);
        }
        return twqnjn;
    }

    @Override // defpackage.ujfDy
    public void HFMOOd6dn(p7 p7Var) {
        p7Var.f6rOkeW((Activity) this.AAWjF6fH, (v93Itrtl) this.QVd7WzeM);
    }

    public void K9OlLG(boolean Ads_z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.AAWjF6fH)) {
            hashMap = new HashMap((Map) this.AAWjF6fH);
        }
        synchronized (((Map) this.QVd7WzeM)) {
            hashMap2 = new HashMap((Map) this.QVd7WzeM);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (Ads_z || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                Analytics_hLre3N.K9OlLG();
                return;
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (Ads_z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((pvwaZB) entry2.getKey()).whjgU(new TXjpR0(status));
            }
        }
    }

    public tWQNJN LyrUgTu(eXpGV3HnN expgv3hnn) {
        tWQNJN twqnjn;
        synchronized (this.AAWjF6fH) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.QVd7WzeM;
                Object obj = linkedHashMap.get(expgv3hnn);
                if (obj == null) {
                    obj = new tWQNJN(expgv3hnn);
                    linkedHashMap.put(expgv3hnn, obj);
                }
                twqnjn = (tWQNJN) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return twqnjn;
    }

    public void QVd7WzeM(BSw04AUW7 bSw04AUW7) {
        wQbYB0Rfh wqbyb0rfh = (wQbYB0Rfh) this.QVd7WzeM;
        WorkMgr_ODfsaj oDfsaj = (WorkMgr_ODfsaj) this.AAWjF6fH;
        int i = bSw04AUW7.whjgU;
        if (i != 0) {
            wqbyb0rfh.execute(new UI_Xmx261(oDfsaj, i));
        } else {
            wqbyb0rfh.execute(new Graphics_d10(oDfsaj, 1, bSw04AUW7.f6rOkeW));
        }
    }

    public boolean UgSSdblux(eXpGV3HnN expgv3hnn) {
        boolean containsKey;
        synchronized (this.AAWjF6fH) {
            containsKey = ((LinkedHashMap) this.QVd7WzeM).containsKey(expgv3hnn);
        }
        return containsKey;
    }

    public A0HM74MYr VqSO4Lt(Object... objArr) {
        Constructor f6rOkeW;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.QVd7WzeM;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                try {
                    f6rOkeW = ((j6nyh6tU) this.AAWjF6fH).f6rOkeW();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.QVd7WzeM).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            f6rOkeW = null;
        }
        if (f6rOkeW == null) {
            return null;
        }
        try {
            return (A0HM74MYr) f6rOkeW.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 20:
                ((qq) this.QVd7WzeM).mo4f6rOkeW();
                break;
            case 23:
                break;
            default:
                hp0 hp0Var = (hp0) this.QVd7WzeM;
                hp0Var.l844Z(th);
                hp0Var.whjgU(false);
                ((kp0) this.AAWjF6fH).f6rOkeW(hp0Var);
                break;
        }
    }

    @Override // defpackage.hNSQ3YVwM
    public Object ezDzCv6() {
        nhEnV nhenv = (nhEnV) this.AAWjF6fH;
        Bundle bundle = (Bundle) this.QVd7WzeM;
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.TRUE;
        }
        HashMap hashMap = nhenv.ezDzCv6;
        Integer valueOf = Integer.valueOf(i);
        if (!hashMap.containsKey(valueOf)) {
            return Boolean.TRUE;
        }
        if (((AydeUOdMD) nhenv.ezDzCv6.get(valueOf)).ezDzCv6.ezDzCv6 == 6) {
            return Boolean.FALSE;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new iBvBx("Session without pack received.");
        }
        return Boolean.valueOf(!EffectDef_z3JbSK.l844Z(r0.ezDzCv6.ezDzCv6, bundle.getInt(EffectDef_kkE67MZZm.HFMOOd6dn("status", stringArrayList.get(0)))));
    }

    @Override // defpackage.uo0
    /* renamed from: f6rOkeW */
    public void mo310f6rOkeW() {
        UI_if0 if0Var = (UI_if0) this.AAWjF6fH;
        UI_cd cdVar = (UI_cd) this.QVd7WzeM;
        dd ddVar = (dd) if0Var.ul9uLJUM;
        Parcel ZcicS = ddVar.ZcicS();
        o8.l844Z(ZcicS, cdVar);
        ddVar.WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new pTk0s0((XtwijCz6z) ((J64n9) this.AAWjF6fH).get(), (uw7CYgKW) ((J64n9) this.QVd7WzeM).get());
    }

    public Set kYyJL6z(o00 o00Var) {
        return Collections.singleton(new y30(o00Var, kq.pCMOplmOO));
    }

    @Override // defpackage.jnxg7gG
    public void l844Z() {
        Activity activity = (Activity) this.AAWjF6fH;
        v93Itrtl v93itrtl = new v93Itrtl((PoseTrack_fPHcPXCO) this.QVd7WzeM);
        MLInfer_uJAF4F wZgCypW = MLInfer_uJAF4F.wZgCypW(activity);
        if (((rs1) ((l32) wZgCypW.VqSO4Lt).ul9uLJUM()).f6rOkeW()) {
            v93itrtl.f6rOkeW();
            return;
        }
        ((Queue) ((Ads_nv) ((l32) wZgCypW.K9OlLG).ul9uLJUM()).ADIKda.get()).add(Long.valueOf(System.currentTimeMillis()));
        sg sgVar = (sg) ((l32) wZgCypW.LyrUgTu).ul9uLJUM();
        yy.f6rOkeW();
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(activity, 18, v93itrtl);
        UI_UCRH6ME ucrh6me = new UI_UCRH6ME(24, v93itrtl);
        sgVar.getClass();
        yy.f6rOkeW();
        nh nhVar = (nh) sgVar.ezDzCv6.get();
        if (nhVar == null) {
            ucrh6me.K9OlLG(new ft0(3, "No available form can be built.").f6rOkeW());
            return;
        }
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) ((Ads_rg0) sgVar.f6rOkeW.ul9uLJUM()).AAWjF6fH;
        l32 f6rOkeW = l32.f6rOkeW(new Billing_jm(0, (MediaCodec_q20) ujaf4f.QVd7WzeM));
        MediaCodec_q20 q20Var = new MediaCodec_q20(17, nhVar);
        UI_kt ktVar = new UI_kt();
        MediaCodec_q20 q20Var2 = (MediaCodec_q20) ujaf4f.QVd7WzeM;
        l32 l32Var = (l32) ujaf4f.wZgCypW;
        QMPlca qMPlca = (QMPlca) ujaf4f.qLct9R1Ik;
        l32 l32Var2 = (l32) ujaf4f.ETXmI;
        l32 f6rOkeW2 = l32.f6rOkeW(new Ads_VXsn68o(q20Var2, (l32) ujaf4f.yzolvGg, f6rOkeW, l32Var2, q20Var, new v01(f6rOkeW, 19, new t1(q20Var2, f6rOkeW, l32Var, qMPlca, ktVar, l32Var2)), (l32) ujaf4f.K9OlLG));
        if (((l32) ktVar.AAWjF6fH) != null) {
            Analytics_xd5R7wH.ADIKda();
            return;
        }
        ktVar.AAWjF6fH = f6rOkeW2;
        p7 p7Var = (p7) ktVar.ul9uLJUM();
        p7Var.LyrUgTu = true;
        p7Var.whjgU(utE8I3HR0, ucrh6me);
    }

    public void nccOKIk2y(String str) {
        if (((SharedPreferences) this.QVd7WzeM).edit().remove(str).commit()) {
            return;
        }
        String str2 = (String) this.AAWjF6fH;
        Analytics_hLre3N.ETXmI(x81uH1X.wZgCypW(new StringBuilder(str.length() + 26 + String.valueOf(str2).length()), "Failed to remove ", str, " for app ", str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: JSONException -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00a9, blocks: (B:5:0x0013, B:7:0x002a, B:8:0x0033, B:13:0x004d, B:22:0x0063, B:24:0x006c, B:26:0x0076, B:28:0x007a, B:30:0x0091, B:31:0x0098, B:34:0x0099, B:35:0x00a0, B:37:0x00a1, B:38:0x00a8), top: B:4:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[Catch: JSONException -> 0x00a9, TryCatch #1 {JSONException -> 0x00a9, blocks: (B:5:0x0013, B:7:0x002a, B:8:0x0033, B:13:0x004d, B:22:0x0063, B:24:0x006c, B:26:0x0076, B:28:0x007a, B:30:0x0091, B:31:0x0098, B:34:0x0099, B:35:0x00a0, B:37:0x00a1, B:38:0x00a8), top: B:4:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gKPYI pCMOplmOO(ilvUW61U ilvuw61u) {
        String string;
        JSONArray jSONArray = ilvuw61u.HFMOOd6dn;
        long j = ilvuw61u.UgSSdblux;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("rolloutId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray2.length() > 1) {
                    String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2);
                }
                String optString = jSONArray2.optString(0, "");
                ilvUW61U ezDzCv6 = ((Ynvd67L) this.AAWjF6fH).ezDzCv6();
                String str = null;
                if (ezDzCv6 != null) {
                    try {
                        string = ezDzCv6.whjgU.getString(optString);
                    } catch (JSONException unused) {
                    }
                    if (string == null) {
                        ilvUW61U ezDzCv62 = ((Ynvd67L) this.QVd7WzeM).ezDzCv6();
                        if (ezDzCv62 != null) {
                            try {
                                str = ezDzCv62.whjgU.getString(optString);
                            } catch (JSONException unused2) {
                            }
                        }
                        string = str != null ? str : "";
                    }
                    int i2 = c8rb4gT.f6rOkeW;
                    rF1fL rf1fl = new rF1fL();
                    if (string2 != null) {
                        throw new NullPointerException("Null rolloutId");
                    }
                    rf1fl.f6rOkeW = string2;
                    String string3 = jSONObject.getString("variantId");
                    if (string3 == null) {
                        throw new NullPointerException("Null variantId");
                    }
                    rf1fl.whjgU = string3;
                    if (optString == null) {
                        throw new NullPointerException("Null parameterKey");
                    }
                    rf1fl.ezDzCv6 = optString;
                    rf1fl.ul9uLJUM = string;
                    rf1fl.l844Z = j;
                    rf1fl.UgSSdblux = (byte) (rf1fl.UgSSdblux | 1);
                    hashSet.add(rf1fl.f6rOkeW());
                }
                string = null;
                if (string == null) {
                }
                int i22 = c8rb4gT.f6rOkeW;
                rF1fL rf1fl2 = new rF1fL();
                if (string2 != null) {
                }
            } catch (JSONException e) {
                throw new NuDET4P(e, "Exception parsing rollouts metadata to create RolloutsState.");
            }
        }
        return new gKPYI(hashSet);
    }

    public void qLct9R1Ik(qo0 qo0Var) {
        PoseTrack_e6 e6Var = new PoseTrack_e6(7, (rd0) this.AAWjF6fH);
        jq jqVar = (jq) this.QVd7WzeM;
        h2YQEP whjgU = jqVar.whjgU(e6Var);
        whjgU.l844Z(new Ads_z71(whjgU, 0, new yc0(this, qo0Var)), jqVar);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 20:
                ((rq) this.AAWjF6fH).mo303wZgCypW(obj);
                break;
            case 23:
                ((UI_zs) obj).Nz1TwXGk((String) this.AAWjF6fH, (yg) this.QVd7WzeM);
                break;
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 13:
                return "Bounds{lower=" + ((SZfC1kKe) this.AAWjF6fH) + " upper=" + ((SZfC1kKe) this.QVd7WzeM) + "}";
            default:
                return super.toString();
        }
    }

    public Set u7AVZt5(o00 o00Var) {
        return Collections.singleton(new y30(o00Var, kq.pCMOplmOO));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0267 A[LOOP:0: B:2:0x0012->B:59:0x0267, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0287 A[EDGE_INSN: B:60:0x0287->B:61:0x0287 BREAK  A[LOOP:0: B:2:0x0012->B:59:0x0267], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01db  */
    @Override // defpackage.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m0 ul9uLJUM(q0 q0Var) {
        long j;
        UI_gvdXcGa4 gvdxcga4;
        byte[] bArr;
        Throwable l0Var;
        String str;
        int i;
        int i2;
        Map map;
        byte[] bArr2;
        WorkMgr_w0 w0Var;
        d1 d1Var;
        byte[] bArr3;
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this;
        String str2 = q0Var.QVd7WzeM;
        tmR69jjw0 tmr69jjw0 = q0Var.rGxYDgGQl;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            try {
                f0 f0Var = q0Var.qLct9R1Ik;
                if (f0Var == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap hashMap = new HashMap();
                    String str3 = f0Var.whjgU;
                    if (str3 != null) {
                        hashMap.put("If-None-Match", str3);
                    }
                    long j2 = f0Var.ul9uLJUM;
                    if (j2 > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                        hashMap.put("If-Modified-Since", simpleDateFormat.format(new Date(j2)));
                    }
                    map = hashMap;
                }
                ((PoseTrack_SidGeT8) utE8I3HR0.AAWjF6fH).getClass();
                gvdxcga4 = PoseTrack_SidGeT8.LjzdkTaiR(q0Var, map);
                try {
                    int i3 = gvdxcga4.whjgU;
                    List unmodifiableList = Collections.unmodifiableList((ArrayList) gvdxcga4.ul9uLJUM);
                    try {
                        if (i3 == 304) {
                            SystemClock.elapsedRealtime();
                            f0 f0Var2 = q0Var.qLct9R1Ik;
                            if (f0Var2 == null) {
                                return new m0(304, (byte[]) null, true, unmodifiableList);
                            }
                            TreeSet treeSet = new TreeSet(comparator);
                            if (!unmodifiableList.isEmpty()) {
                                Iterator it = unmodifiableList.iterator();
                                while (it.hasNext()) {
                                    treeSet.add(((i0) it.next()).f6rOkeW);
                                }
                            }
                            ArrayList arrayList = new ArrayList(unmodifiableList);
                            List list = f0Var2.pCMOplmOO;
                            if (list != null) {
                                if (!list.isEmpty()) {
                                    for (i0 i0Var : f0Var2.pCMOplmOO) {
                                        if (!treeSet.contains(i0Var.f6rOkeW)) {
                                            arrayList.add(i0Var);
                                        }
                                    }
                                }
                            } else if (!f0Var2.HFMOOd6dn.isEmpty()) {
                                for (Map.Entry entry : f0Var2.HFMOOd6dn.entrySet()) {
                                    if (!treeSet.contains(entry.getKey())) {
                                        long j3 = elapsedRealtime;
                                        arrayList.add(new i0((String) entry.getKey(), (String) entry.getValue()));
                                        elapsedRealtime = j3;
                                    }
                                }
                            }
                            return new m0(304, f0Var2.f6rOkeW, true, (List) arrayList);
                        }
                        j = elapsedRealtime;
                        InputStream inputStream = (InputStream) gvdxcga4.l844Z;
                        if (inputStream == null) {
                            inputStream = null;
                        }
                        if (inputStream != null) {
                            int i4 = gvdxcga4.ezDzCv6;
                            w0Var = (WorkMgr_w0) utE8I3HR0.QVd7WzeM;
                            d1Var = new d1(w0Var, i4);
                            try {
                                bArr3 = w0Var.IexGxNR(1024);
                                while (true) {
                                    try {
                                        int read = inputStream.read(bArr3);
                                        if (read == -1) {
                                            break;
                                        }
                                        d1Var.write(bArr3, 0, read);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            inputStream.close();
                                            break;
                                        } catch (IOException unused) {
                                            v0.f6rOkeW("Error occurred when closing InputStream", new Object[0]);
                                        }
                                        w0Var.DeqBrqJkz(bArr3);
                                        d1Var.close();
                                        throw th;
                                    }
                                }
                                bArr2 = d1Var.toByteArray();
                                try {
                                    inputStream.close();
                                } catch (IOException unused2) {
                                    v0.f6rOkeW("Error occurred when closing InputStream", new Object[0]);
                                }
                                w0Var.DeqBrqJkz(bArr3);
                                d1Var.close();
                            } catch (Throwable th2) {
                                th = th2;
                                bArr3 = null;
                            }
                        } else {
                            bArr2 = new byte[0];
                        }
                        bArr = bArr2;
                        try {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                            if (v0.f6rOkeW || elapsedRealtime2 > 3000) {
                                v0.whjgU("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", q0Var, Long.valueOf(elapsedRealtime2), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i3), Integer.valueOf(tmr69jjw0.ezDzCv6));
                            }
                            if (i3 < 200 || i3 > 299) {
                                throw new IOException();
                            }
                            SystemClock.elapsedRealtime();
                            return new m0(i3, bArr, false, unmodifiableList);
                        } catch (IOException e) {
                            e = e;
                            if (!(e instanceof SocketTimeoutException)) {
                            }
                            i = tmr69jjw0.whjgU;
                            try {
                                i2 = tmr69jjw0.ezDzCv6 + 1;
                                tmr69jjw0.ezDzCv6 = i2;
                                tmr69jjw0.whjgU = i + i;
                                if (i2 <= 1) {
                                }
                            } catch (s0 e2) {
                                q0Var.f6rOkeW(str + "-timeout-giveup [timeout=" + i + "]");
                                throw e2;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bArr = null;
                        if (!(e instanceof SocketTimeoutException)) {
                            l0Var = new l0();
                            str = "socket";
                        } else {
                            if (e instanceof MalformedURLException) {
                                MLInfer_w0AmcI.yzolvGg("Bad URL ".concat(String.valueOf(str2)), e);
                                return null;
                            }
                            if (gvdxcga4 == null) {
                                throw new n0(e);
                            }
                            int i5 = gvdxcga4.whjgU;
                            v0.whjgU("Unexpected response code %d for %s", Integer.valueOf(i5), str2);
                            if (bArr != null) {
                                List<i0> unmodifiableList2 = Collections.unmodifiableList((ArrayList) gvdxcga4.ul9uLJUM);
                                SystemClock.elapsedRealtime();
                                if (unmodifiableList2 != null) {
                                    if (unmodifiableList2.isEmpty()) {
                                        Map map2 = Collections.EMPTY_MAP;
                                    } else {
                                        TreeMap treeMap = new TreeMap(comparator);
                                        for (i0 i0Var2 : unmodifiableList2) {
                                            treeMap.put(i0Var2.f6rOkeW, i0Var2.whjgU);
                                        }
                                    }
                                }
                                if (unmodifiableList2 != null) {
                                    Collections.unmodifiableList(unmodifiableList2);
                                }
                                if (i5 != 401 && i5 != 403) {
                                    if (i5 < 400 || i5 > 499) {
                                        throw new l0();
                                    }
                                    throw new h0();
                                }
                                l0Var = new e0();
                                str = "auth";
                            } else {
                                l0Var = new l0();
                                str = "network";
                            }
                        }
                        i = tmr69jjw0.whjgU;
                        i2 = tmr69jjw0.ezDzCv6 + 1;
                        tmr69jjw0.ezDzCv6 = i2;
                        tmr69jjw0.whjgU = i + i;
                        if (i2 <= 1) {
                            throw l0Var;
                        }
                        q0Var.f6rOkeW(str + "-retry [timeout=" + i + "]");
                        utE8I3HR0 = this;
                        elapsedRealtime = j;
                    }
                } catch (IOException e4) {
                    e = e4;
                    j = elapsedRealtime;
                }
            } catch (IOException e5) {
                e = e5;
                j = elapsedRealtime;
                gvdxcga4 = null;
            }
            q0Var.f6rOkeW(str + "-retry [timeout=" + i + "]");
            utE8I3HR0 = this;
            elapsedRealtime = j;
        }
        w0Var.DeqBrqJkz(bArr3);
        d1Var.close();
        throw th;
    }

    public void v1apS(Object obj, String str) {
        boolean commit;
        String str2 = (String) this.AAWjF6fH;
        SharedPreferences sharedPreferences = (SharedPreferences) this.QVd7WzeM;
        if (obj instanceof String) {
            commit = sharedPreferences.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            commit = sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            commit = sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else {
            if (!(obj instanceof Integer)) {
                new StringBuilder(String.valueOf(obj.getClass()).length() + 33 + String.valueOf(str2).length());
                Analytics_hLre3N.ETXmI(x81uH1X.wZgCypW(new StringBuilder(str.length() + 25 + String.valueOf(str2).length()), "Failed to store ", str, " for app ", str2));
            }
            commit = sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).commit();
        }
        if (commit) {
            return;
        }
        Analytics_hLre3N.ETXmI(x81uH1X.wZgCypW(new StringBuilder(str.length() + 25 + String.valueOf(str2).length()), "Failed to store ", str, " for app ", str2));
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            String canonicalName = ((Ads_ek) this.QVd7WzeM).ADIKda.getClass().getCanonicalName();
            int i = kyvkgun.AAWjF6fH;
            String str = (String) kyvkgun.QVd7WzeM;
            String str2 = (String) kyvkgun.ETXmI;
            StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(i).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb.append(canonicalName);
            sb.append("failed to load mediation ad: ErrorCode = ");
            sb.append(i);
            sb.append(". ErrorMessage = ");
            sb.append(str);
            sb.append(". ErrorDomain = ");
            sb.append(str2);
            s90.ezDzCv6(sb.toString());
            uj ujVar = (uj) this.AAWjF6fH;
            ujVar.aAVitH(kyvkgun.UgSSdblux());
            ujVar.LhNpRwR(i, str);
            ujVar.JYycKj(i);
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void wZgCypW(float f, RIs4oPKOG rIs4oPKOG, umLoksz umloksz) {
        if (f <= rIs4oPKOG.JYycKj(1.0f)) {
            return;
        }
        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
        Skjdi skjdi = null;
        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
        try {
            float floatValue = ((Number) ((G4tDHF71Z) this.QVd7WzeM).AAWjF6fH.getValue()).floatValue();
            gmEdy1 gmedy1 = (gmEdy1) this.AAWjF6fH;
            if (gmedy1 != null) {
                gmedy1.f6rOkeW(null);
            }
            G4tDHF71Z g4tDHF71Z = (G4tDHF71Z) this.QVd7WzeM;
            if (g4tDHF71Z.LyrUgTu) {
                this.QVd7WzeM = EffectDef_ts0.nxY6Wnl(g4tDHF71Z, floatValue - f, TimelineKeyframeEngine.ezDzCv6, 30);
            } else {
                this.QVd7WzeM = new G4tDHF71Z(EffectDef_uz.HFMOOd6dn, Float.valueOf(-f), null, 60);
            }
            this.AAWjF6fH = EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new WorkMgr_EZX81a(this, skjdi, 7), 3);
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
        } catch (Throwable th) {
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            throw th;
        }
    }

    @Override // defpackage.qe1
    public byte[] whjgU(int i, byte[] bArr) {
        return bArr.length <= 64 ? ((te1) this.AAWjF6fH).whjgU(i, bArr) : ((WorkMgr_kKz4q) this.QVd7WzeM).whjgU(i, bArr);
    }

    public List yzolvGg(String str) {
        List ChGta;
        str.getClass();
        synchronized (this.AAWjF6fH) {
            try {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.QVd7WzeM;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (EffectDef_kpF3wsvz.efpUr(((eXpGV3HnN) entry.getKey()).f6rOkeW, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    ((LinkedHashMap) this.QVd7WzeM).remove((eXpGV3HnN) it.next());
                }
                ChGta = BVWVeKmIb.ChGta(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return ChGta;
    }

    public WorkMgr_UtE8I3HR0(DRR6J drr6j, rq rqVar, qq qqVar) {
        this.ADIKda = 20;
        this.AAWjF6fH = rqVar;
        this.QVd7WzeM = qqVar;
    }

    public WorkMgr_UtE8I3HR0(PoseTrack_SidGeT8 sidGeT8) {
        this.ADIKda = 17;
        WorkMgr_w0 w0Var = new WorkMgr_w0(0, (byte) 0);
        this.AAWjF6fH = sidGeT8;
        this.QVd7WzeM = w0Var;
    }

    public WorkMgr_UtE8I3HR0(Context context) {
        this.ADIKda = 27;
        this.AAWjF6fH = context.getPackageName();
        this.QVd7WzeM = context.getSharedPreferences("paid_storage_sp", 0);
    }

    public WorkMgr_UtE8I3HR0(j6nyh6tU j6nyh6tu) {
        this.ADIKda = 16;
        this.AAWjF6fH = j6nyh6tu;
        this.QVd7WzeM = new AtomicBoolean(false);
    }

    public WorkMgr_UtE8I3HR0(Ads_ek ekVar, uj ujVar) {
        this.ADIKda = 19;
        this.AAWjF6fH = ujVar;
        this.QVd7WzeM = ekVar;
    }

    public WorkMgr_UtE8I3HR0(b80 b80Var, String str, yg ygVar) {
        this.ADIKda = 23;
        this.AAWjF6fH = str;
        this.QVd7WzeM = ygVar;
        Objects.requireNonNull(b80Var);
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public WorkMgr_UtE8I3HR0(MediaCodec_khwFzL khwfzl) {
        this(28);
        this.ADIKda = 28;
        O6GpiiET(this, khwfzl);
    }

    public WorkMgr_UtE8I3HR0(WorkDatabase workDatabase) {
        this.ADIKda = 0;
        this.AAWjF6fH = workDatabase;
        this.QVd7WzeM = new WorkMgr_SxV8nZO(workDatabase);
    }

    public WorkMgr_UtE8I3HR0(LZbDahwo4 lZbDahwo4, PoseTrack_VBxM8JI vBxM8JI, EdyC2 edyC2) {
        this.ADIKda = 8;
        this.AAWjF6fH = lZbDahwo4;
        this.QVd7WzeM = vBxM8JI;
    }

    public /* synthetic */ WorkMgr_UtE8I3HR0(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public WorkMgr_UtE8I3HR0(ArrayList arrayList, ArrayList arrayList2) {
        this.ADIKda = 5;
        int size = arrayList.size();
        this.AAWjF6fH = new int[size];
        this.QVd7WzeM = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.AAWjF6fH)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.QVd7WzeM)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public WorkMgr_UtE8I3HR0(int i, int i2) {
        this.ADIKda = 5;
        this.AAWjF6fH = new int[]{i, i2};
        this.QVd7WzeM = new float[]{TimelineKeyframeEngine.ezDzCv6, 1.0f};
    }

    public WorkMgr_UtE8I3HR0(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        this.ADIKda = 13;
        lowerBound = bounds.getLowerBound();
        this.AAWjF6fH = SZfC1kKe.ezDzCv6(lowerBound);
        upperBound = bounds.getUpperBound();
        this.QVd7WzeM = SZfC1kKe.ezDzCv6(upperBound);
    }

    public WorkMgr_UtE8I3HR0(int i, int i2, int i3) {
        this.ADIKda = 5;
        this.AAWjF6fH = new int[]{i, i2, i3};
        this.QVd7WzeM = new float[]{TimelineKeyframeEngine.ezDzCv6, 0.5f, 1.0f};
    }
}
