package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import java.Ads_io.IOException;
import java.Ads_io.Reader;
import java.Ads_io.StringReader;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class PoseTrack_BwRocq implements ydArgQww, ZSskfUko, nz, XixKA, y71, ia, m32 {
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public PoseTrack_BwRocq(JsonReader jsonReader, Bundle bundle) {
        this.ETXmI = bundle;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && bundle != null) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            bundle.putLong("server-response-parse-start", System.currentTimeMillis());
        }
        ?? r0 = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        bn0 bn0Var = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if ("responses".equals(nextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(nextName2)) {
                        r0 = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            r0.add(new zm0(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (nextName2.equals("common")) {
                        bn0Var = new bn0(jsonReader);
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Oniv55y)).booleanValue() && bundle != null) {
                            bundle.putLong("normalize-ad-response-start", bn0Var.rj2oTU);
                            bundle.putLong("normalize-ad-response-end", bn0Var.rGxYDgGQl);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.endArray();
            } else if (nextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String str = null;
                    JSONObject jSONObject = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        if ("name".equals(nextName3)) {
                            str = jsonReader.nextString();
                        } else if ("info".equals(nextName3)) {
                            jSONObject = EffectShapeDefinitions.u7AVZt5(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (str != null) {
                        arrayList.add(new en0(str, jSONObject));
                    }
                    jsonReader.endObject();
                }
                jsonReader.endArray();
            }
        }
        this.QVd7WzeM = arrayList;
        this.ADIKda = r0;
        this.AAWjF6fH = bn0Var == null ? new bn0(new JsonReader(new StringReader("{}"))) : bn0Var;
    }

    public static PoseTrack_BwRocq ETXmI(Reader reader, Bundle bundle) {
        try {
            try {
                return new PoseTrack_BwRocq(new JsonReader(reader), bundle);
            } finally {
                EffectDef_vg0.v1apS(reader);
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e) {
            throw new cn0("unable to parse ServerResponse", e);
        }
    }

    public static final boolean LjzdkTaiR(Context context) {
        if (((Boolean) ge.ezDzCv6.udFZ2CUi()).booleanValue()) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return UI_d22.j8bBm6Bc(context).AAWjF6fH.toLowerCase(Locale.ROOT).equals("ru");
    }

    @Override // defpackage.XixKA
    public void A05T2PMh(Bundle bundle) {
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.ETXmI;
        if (Log.isLoggable("HsdpShimActivity", 4)) {
            boolean Ads_z = hsdpShimActivity.AAWjF6fH;
        }
        boolean z2 = bundle.getBoolean("dldpRedirect", false);
        if (hsdpShimActivity.AAWjF6fH || z2) {
            hsdpShimActivity.ADIKda = null;
            hsdpShimActivity.finish();
        }
    }

    public void AAWjF6fH(String str) {
        Bundle bundle = new Bundle();
        synchronized (this.ADIKda) {
            try {
                try {
                    ((kZqi2gTL) ((chSjDiT) this.AAWjF6fH)).rinpGNjq6((n3M2wu) this.QVd7WzeM, str, bundle);
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    @Override // defpackage.ZSskfUko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l51 ADIKda(int i, b9 b9Var, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        b9 b9Var2 = b9Var;
        Point point2 = (Point) this.ETXmI;
        int Ads_i8 = ((int[]) this.QVd7WzeM)[i];
        MLInfer_Ov0u16d9 ov0u16d9 = (MLInfer_Ov0u16d9) this.ADIKda;
        int UI_i9 = point2 != null ? point2.x : ov0u16d9.l844Z;
        int i10 = point2 != null ? point2.y : ov0u16d9.UgSSdblux;
        boolean Ads_z = ov0u16d9.pCMOplmOO;
        if (UI_i9 == Integer.MAX_VALUE || i10 == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < b9Var2.f6rOkeW; i12++) {
                i42 i42Var = b9Var2.ul9uLJUM[i12];
                int i13 = i42Var.v1apS;
                if (i13 > 0 && (i4 = i42Var.LjzdkTaiR) > 0) {
                    if (Ads_z) {
                        if ((i13 > i4) != (UI_i9 > i10)) {
                            i6 = i10;
                            i5 = UI_i9;
                            if (i13 * i5 < i4 * i6) {
                                String str = to0.f6rOkeW;
                                point = new Point(i6, ((r12 + i13) - 1) / i13);
                            } else {
                                String str2 = to0.f6rOkeW;
                                point = new Point(((r11 + i4) - 1) / i4, i5);
                            }
                            i7 = i13 * i4;
                            if (i13 >= ((int) (point.x * 0.98f)) && i4 >= ((int) (point.y * 0.98f)) && i7 < i11) {
                                i11 = i7;
                            }
                        }
                    }
                    i5 = i10;
                    i6 = UI_i9;
                    if (i13 * i5 < i4 * i6) {
                    }
                    i7 = i13 * i4;
                    if (i13 >= ((int) (point.x * 0.98f))) {
                        i11 = i7;
                    }
                }
            }
            i2 = i11;
        }
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i14 = 0;
        int i15 = 0;
        while (i14 < b9Var2.f6rOkeW) {
            i42 i42Var2 = b9Var2.ul9uLJUM[i14];
            int i16 = i42Var2.v1apS;
            int i17 = (i16 == -1 || (i3 = i42Var2.LjzdkTaiR) == -1) ? -1 : i16 * i3;
            OIeBFceXL oIeBFceXL = new OIeBFceXL(i, b9Var2, i14, ov0u16d9, iArr[i14], (String) this.AAWjF6fH, i2 == Integer.MAX_VALUE || (i17 != -1 && i17 <= i2));
            int length = objArr.length;
            int i18 = i15 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i18);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i15] = oIeBFceXL;
            i14++;
            i15 = i18;
            b9Var2 = b9Var;
        }
        return h41.LjzdkTaiR(i15, objArr);
    }

    @Override // defpackage.XixKA
    public void BeCsUfuE(Bundle bundle) {
        String.valueOf(bundle);
        String str = (String) this.ADIKda;
        String str2 = (String) this.AAWjF6fH;
        Map map = (Map) this.QVd7WzeM;
        HsdpShimActivity hsdpShimActivity = (HsdpShimActivity) this.ETXmI;
        hsdpShimActivity.startActivityForResult(EffectDef_lpDEzQ097.A05T2PMh(str, str2, map), 0);
        hsdpShimActivity.ADIKda = null;
        hsdpShimActivity.AAWjF6fH = false;
        hsdpShimActivity.finish();
    }

    @Override // defpackage.XixKA
    public void DeqBrqJkz(Bundle bundle) {
        ((HsdpShimActivity) this.ETXmI).AAWjF6fH = true;
    }

    public void HFMOOd6dn(N1Z5V n1z5v, Object obj, pEvXpIS1 pevxpis1) {
        fwbU16SnD fwbu16snd = (fwbU16SnD) ((HashMap) this.ADIKda).get(n1z5v);
        if (fwbu16snd == null) {
            ((fwbU16SnD) this.QVd7WzeM).getClass();
            n1z5v.f6rOkeW(obj, pevxpis1);
        } else {
            switch (fwbu16snd.f6rOkeW) {
                case 0:
                    break;
                default:
                    n1z5v.f6rOkeW(obj, pevxpis1);
                    break;
            }
        }
    }

    public FSKUaP K9OlLG(pt ptVar) {
        int i;
        String str;
        ce280h ce280hVar = (ce280h) this.QVd7WzeM;
        Ads_nv nvVar = (Ads_nv) this.ETXmI;
        int i2 = ptVar.f6rOkeW;
        ce280hVar.whjgU.edit().putBoolean("is_pub_misconfigured", i2 == 8).commit();
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        int i4 = 3;
        switch (i3) {
            case 1:
            case 2:
            case 3:
                i = 3;
                break;
            case 4:
                i = 2;
                break;
            case 5:
                i = 1;
                break;
            case 6:
                throw new ft0(1, "Invalid response from server: ".concat(String.valueOf((String) ptVar.l844Z)));
            case 7:
                throw new ft0(3, "Publisher misconfiguration: ".concat(String.valueOf((String) ptVar.l844Z)));
            default:
                throw new ft0(1, "Invalid response from server.");
        }
        int i5 = ptVar.whjgU;
        int i6 = i5 - 1;
        if (i5 == 0) {
            throw null;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new ft0(1, "Invalid response from server.");
            }
            i4 = 2;
        }
        String str2 = (String) ptVar.ezDzCv6;
        nh nhVar = str2 == null ? null : new nh((String) ptVar.ul9uLJUM, str2);
        nvVar.f6rOkeW.set((String) ptVar.UgSSdblux);
        ce280hVar.whjgU.edit().putStringSet("stored_info", new HashSet((List) ptVar.HFMOOd6dn)).commit();
        for (at atVar : (List) ptVar.pCMOplmOO) {
            int i7 = atVar.whjgU;
            int Ads_i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (Ads_i8 == 0) {
                str = null;
            } else if (Ads_i8 == 1) {
                str = "write";
            } else {
                if (Ads_i8 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                m90 m90Var = (m90) this.ADIKda;
                String str3 = atVar.f6rOkeW;
                nz[] nzVarArr = {(PoseTrack_BwRocq) this.AAWjF6fH};
                m90Var.getClass();
                m90Var.f6rOkeW.execute(new WorkMgr_Kbtp3P(11, str, str3, nzVarArr));
            }
        }
        return new FSKUaP(i, i4, nhVar);
    }

    public s71 LyrUgTu(Object obj, Bundle bundle) {
        hp0 pCMOplmOO = hp0.pCMOplmOO((Context) this.ADIKda, 8);
        pCMOplmOO.f6rOkeW();
        Set<rk0> set = (Set) this.AAWjF6fH;
        ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        qc qcVar = PoseTrack_tc.djPnsU3;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (!((String) scVar.f6rOkeW(qcVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) scVar2.f6rOkeW(qcVar)).split(","));
        }
        Bundle bundle2 = new Bundle();
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && bundle != null) {
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (obj instanceof Bundle) {
                bundle.putLong("client-signals-start", currentTimeMillis);
            } else {
                bundle.putLong("gms-signals-start", currentTimeMillis);
            }
        }
        for (rk0 rk0Var : set) {
            if (!arrayList2.contains(String.valueOf(rk0Var.ul9uLJUM()))) {
                h32.YjE2wtb2.QVd7WzeM.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                h2YQEP f6rOkeW = rk0Var.f6rOkeW();
                PoseTrack_BwRocq bwRocq = this;
                f6rOkeW.l844Z(new bs(bwRocq, elapsedRealtime, rk0Var, bundle2), kq.pCMOplmOO);
                arrayList.add(f6rOkeW);
                this = bwRocq;
            }
        }
        PoseTrack_BwRocq bwRocq2 = this;
        s71 rj2oTU = PoseTrack_fr1.NypfFTf(arrayList).rj2oTU(new UI_z60(arrayList, obj, bundle, bundle2, 2), (Executor) bwRocq2.QVd7WzeM);
        if (lp0.f6rOkeW()) {
            EffectDef_s4NUsDJA4.jFnKp(rj2oTU, (kp0) bwRocq2.ETXmI, pCMOplmOO, false);
        }
        return rj2oTU;
    }

    public ga1 O6GpiiET() {
        Integer num = (Integer) this.ADIKda;
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("Key size Net_is not set");
            return null;
        }
        if (((Integer) this.AAWjF6fH) == null) {
            Analytics_BvM6dqV.QVd7WzeM("IV size Net_is not set");
            return null;
        }
        if (((Integer) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Tag size Net_is not set");
            return null;
        }
        int intValue = num.intValue();
        ((Integer) this.AAWjF6fH).getClass();
        ((Integer) this.QVd7WzeM).getClass();
        return new ga1(intValue, (fa1) this.ETXmI);
    }

    public void QVd7WzeM(tWQNJN twqnjn) {
        Graphics_gSRIzyH7 gsrizyh7 = new Graphics_gSRIzyH7(this, 24, twqnjn);
        synchronized (this.QVd7WzeM) {
        }
        ((Handler) ((GLRender_qv0) this.ADIKda).ADIKda).postDelayed(gsrizyh7, 5400000L);
    }

    public otdHhCrB UgSSdblux(zSwqAfXe zswqafxe, String str) {
        otdHhCrB otdhhcrb;
        boolean isInstance;
        otdHhCrB whjgU;
        synchronized (((PoseTrack_SidGeT8) this.ETXmI)) {
            try {
                aL9tOwuD al9towud = (aL9tOwuD) this.ADIKda;
                al9towud.getClass();
                otdhhcrb = (otdHhCrB) al9towud.f6rOkeW.get(str);
                Class cls = zswqafxe.f6rOkeW;
                cls.getClass();
                Map map = zSwqAfXe.whjgU;
                map.getClass();
                Integer num = (Integer) map.get(cls);
                if (num != null) {
                    isInstance = GLRender_Nah0nt.Nz1TwXGk(num.intValue(), otdhhcrb);
                } else {
                    if (cls.isPrimitive()) {
                        cls = EffectDef_s4.QsFrG(DHsPDwe.f6rOkeW(cls));
                    }
                    isInstance = cls.isInstance(otdhhcrb);
                }
                if (isInstance) {
                    SDn1yRQ sDn1yRQ = (SDn1yRQ) this.AAWjF6fH;
                    if (sDn1yRQ instanceof gisf3) {
                        gisf3 gisf3Var = (gisf3) sDn1yRQ;
                        otdhhcrb.getClass();
                        jS1gP9Y js1gp9y = gisf3Var.ETXmI;
                        if (js1gp9y != null) {
                            MediaCodec_y40 y40Var = gisf3Var.yzolvGg;
                            y40Var.getClass();
                            EffectDef_rFNUJbAal.LyrUgTu(otdhhcrb, y40Var, js1gp9y);
                        }
                    }
                    otdhhcrb.getClass();
                } else {
                    Xvwkk4D xvwkk4D = new Xvwkk4D((mlZNjql) this.QVd7WzeM);
                    xvwkk4D.f6rOkeW.put(g6.QVd7WzeM, str);
                    SDn1yRQ sDn1yRQ2 = (SDn1yRQ) this.AAWjF6fH;
                    try {
                        try {
                            whjgU = sDn1yRQ2.AAWjF6fH(zswqafxe, xvwkk4D);
                        } catch (AbstractMethodError unused) {
                            Class cls2 = zswqafxe.f6rOkeW;
                            cls2.getClass();
                            whjgU = sDn1yRQ2.whjgU(cls2);
                        }
                    } catch (AbstractMethodError unused2) {
                        Class cls3 = zswqafxe.f6rOkeW;
                        cls3.getClass();
                        whjgU = sDn1yRQ2.ul9uLJUM(cls3, xvwkk4D);
                    }
                    otdhhcrb = whjgU;
                    aL9tOwuD al9towud2 = (aL9tOwuD) this.ADIKda;
                    al9towud2.getClass();
                    otdhhcrb.getClass();
                    otdHhCrB otdhhcrb2 = (otdHhCrB) al9towud2.f6rOkeW.put(str, otdhhcrb);
                    if (otdhhcrb2 != null) {
                        otdhhcrb2.f6rOkeW();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return otdhhcrb;
    }

    public ej VqSO4Lt(Context context, vQk05GH vqk05gh, lp0 lp0Var) {
        ej ejVar;
        String str;
        synchronized (this.ADIKda) {
            try {
                if (((ej) this.QVd7WzeM) == null) {
                    if (LjzdkTaiR(context)) {
                        str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ezDzCv6);
                    } else if (((Boolean) ge.pCMOplmOO.udFZ2CUi()).booleanValue()) {
                        str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.f6rOkeW);
                    } else {
                        str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.whjgU);
                    }
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    this.QVd7WzeM = new ej(context, vqk05gh, str, lp0Var);
                }
                ejVar = (ej) this.QVd7WzeM;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ejVar;
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        String valueOf = String.valueOf((Uri) this.QVd7WzeM);
        int i = s90.whjgU;
        s90.HFMOOd6dn("Failed to parse gmsg params for: ".concat(valueOf));
    }

    @Override // defpackage.ia
    public void ezDzCv6(fc fcVar) {
        la laVar = (la) ((gc) fcVar.AAWjF6fH).wG8XtF().VqSO4Lt();
        ka kaVar = (ka) this.ADIKda;
        laVar.whjgU();
        ((ma) laVar.AAWjF6fH).efpUr(kaVar);
        fcVar.whjgU();
        ((gc) fcVar.AAWjF6fH).lfEweIeJ((ma) laVar.ezDzCv6());
        cc ccVar = (cc) ((gc) fcVar.AAWjF6fH).nccOKIk2y().VqSO4Lt();
        String str = (String) this.AAWjF6fH;
        ccVar.whjgU();
        ((dc) ccVar.AAWjF6fH).efpUr(str);
        bb bbVar = (bb) this.QVd7WzeM;
        ccVar.whjgU();
        ((dc) ccVar.AAWjF6fH).wG8XtF(bbVar);
        fcVar.whjgU();
        ((gc) fcVar.AAWjF6fH).rDKpR1((dc) ccVar.ezDzCv6());
        String str2 = (String) this.ETXmI;
        fcVar.whjgU();
        ((gc) fcVar.AAWjF6fH).efpUr(str2);
    }

    @Override // defpackage.nz
    /* renamed from: f6rOkeW */
    public Executor mo9f6rOkeW() {
        return (Executor) this.ETXmI;
    }

    public void l844Z(tWQNJN twqnjn) {
        Runnable runnable;
        twqnjn.getClass();
        synchronized (this.QVd7WzeM) {
            runnable = (Runnable) ((LinkedHashMap) this.ETXmI).remove(twqnjn);
        }
        if (runnable != null) {
            ((Handler) ((GLRender_qv0) this.ADIKda).ADIKda).removeCallbacks(runnable);
        }
    }

    public void pCMOplmOO(N1Z5V n1z5v, Iterator it, pEvXpIS1 pevxpis1) {
        BiPF2Kn biPF2Kn = (BiPF2Kn) this.ETXmI;
        BiPF2Kn biPF2Kn2 = (BiPF2Kn) ((HashMap) this.AAWjF6fH).get(n1z5v);
        if (biPF2Kn2 != null) {
            switch (biPF2Kn2.f6rOkeW) {
                case 0:
                    break;
                default:
                    n1z5v.whjgU(it, pevxpis1);
                    break;
            }
            return;
        }
        if (biPF2Kn != null && !((HashMap) this.ADIKda).containsKey(n1z5v)) {
            n1z5v.whjgU(it, pevxpis1);
        } else {
            while (it.hasNext()) {
                HFMOOd6dn(n1z5v, it.next(), pevxpis1);
            }
        }
    }

    public void qLct9R1Ik() {
        this.AAWjF6fH = 12;
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        List list = (List) this.ADIKda;
        String str = (String) this.AAWjF6fH;
        ((Graphics_xt) this.ETXmI).rDKpR1(str, list, (Map) obj);
    }

    public void rj2oTU() {
        this.QVd7WzeM = 16;
    }

    @Override // defpackage.o32
    public /* bridge */ /* synthetic */ Object ul9uLJUM() {
        return new rs1((ce280h) ((l32) this.ADIKda).ul9uLJUM(), ((Net_bTOPMZH) this.AAWjF6fH).ul9uLJUM(), (sg) ((l32) this.QVd7WzeM).ul9uLJUM(), (Ads_nv) ((l32) this.ETXmI).ul9uLJUM());
    }

    public aj1 v1apS() {
        z81 z81Var = z81.QVd7WzeM;
        f91 f91Var = (f91) this.ADIKda;
        if (f91Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("signature encoding Net_is not set");
            return null;
        }
        zi1 zi1Var = (zi1) this.AAWjF6fH;
        if (zi1Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("EC curve type Net_is not set");
            return null;
        }
        z81 z81Var2 = (z81) this.QVd7WzeM;
        if (z81Var2 == null) {
            Analytics_BvM6dqV.QVd7WzeM("hash type Net_is not set");
            return null;
        }
        g91 g91Var = (g91) this.ETXmI;
        if (zi1Var == zi1.ezDzCv6 && z81Var2 != z81.ADIKda) {
            Analytics_BvM6dqV.QVd7WzeM("NIST_P256 requires SHA256");
            return null;
        }
        if (zi1Var == zi1.ul9uLJUM && z81Var2 != z81.AAWjF6fH && z81Var2 != z81Var) {
            Analytics_BvM6dqV.QVd7WzeM("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (zi1Var != zi1.l844Z || z81Var2 == z81Var) {
            return new aj1(f91Var, zi1Var, z81Var2, g91Var);
        }
        Analytics_BvM6dqV.QVd7WzeM("NIST_P521 requires SHA512");
        return null;
    }

    public void wZgCypW(int i) {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.ADIKda = Integer.valueOf(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:72:0x01e5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0266  */
    @Override // defpackage.nz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean whjgU(String str, JSONObject jSONObject) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        String str2;
        String str3;
        String str4;
        int intValue;
        String str5;
        Integer num;
        Object obj;
        Object obj2;
        ce280h ce280hVar = (ce280h) this.AAWjF6fH;
        Application application = (Application) this.ADIKda;
        int hashCode = str.hashCode();
        boolean Ads_z = false;
        int i = 1;
        if (hashCode == 94746189) {
            if (!str.equals("clear")) {
                return false;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("keys");
            if (optJSONArray == null || optJSONArray.length() == 0) {
                "Action[clear]: wrong args.".concat(String.valueOf(jSONObject.toString()));
                return true;
            }
            HashSet hashSet = new HashSet();
            int length = optJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String optString = optJSONArray.optString(i2);
                if (!TextUtils.isEmpty(optString)) {
                    hashSet.add(optString);
                }
            }
            PoseTrack_ex exVar = new PoseTrack_ex(application);
            Iterator it = hashSet.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = exVar.ezDzCv6;
                if (!hasNext) {
                    break;
                }
                String str6 = (String) it.next();
                pw rj2oTU = EffectDef_z3JbSK.rj2oTU(application, str6);
                if (rj2oTU == null) {
                    "clearKeys: unable to process key: ".concat(String.valueOf(str6));
                } else {
                    String str7 = rj2oTU.ADIKda;
                    if (!hashMap.containsKey(str7)) {
                        hashMap.put(str7, exVar.whjgU.getSharedPreferences(str7, 0).edit());
                    }
                    ((SharedPreferences.Editor) hashMap.get(str7)).remove(rj2oTU.AAWjF6fH);
                }
            }
            Iterator it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                ((SharedPreferences.Editor) it2.next()).commit();
            }
            return true;
        }
        if (hashCode != 113399775 || !str.equals("write")) {
            return false;
        }
        PoseTrack_ex exVar2 = new PoseTrack_ex(application);
        Iterator<String> keys = jSONObject.keys();
        while (true) {
            boolean hasNext2 = keys.hasNext();
            hashMap2 = exVar2.ezDzCv6;
            hashMap3 = exVar2.f6rOkeW;
            if (!hasNext2) {
                break;
            }
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            String.valueOf(opt);
            Context context = exVar2.whjgU;
            pw rj2oTU2 = EffectDef_z3JbSK.rj2oTU(context, next);
            if (rj2oTU2 != null) {
                String str8 = rj2oTU2.AAWjF6fH;
                String str9 = rj2oTU2.ADIKda;
                if (!hashMap2.containsKey(str9)) {
                    hashMap2.put(str9, context.getSharedPreferences(str9, 0).edit());
                }
                SharedPreferences.Editor editor = (SharedPreferences.Editor) hashMap2.get(str9);
                if (opt instanceof Integer) {
                    Integer num2 = (Integer) opt;
                    editor.putInt(str8, num2.intValue());
                    if (PoseTrack_ex.ul9uLJUM.contains(str8)) {
                        hashMap3.put(str8, num2);
                    }
                } else if (opt instanceof Long) {
                    editor.putLong(str8, ((Long) opt).longValue());
                } else if (opt instanceof Double) {
                    editor.putFloat(str8, ((Double) opt).floatValue());
                } else if (opt instanceof Float) {
                    editor.putFloat(str8, ((Float) opt).floatValue());
                } else if (opt instanceof Boolean) {
                    editor.putBoolean(str8, ((Boolean) opt).booleanValue());
                } else if (opt instanceof String) {
                    editor.putString(str8, (String) opt);
                }
                ce280hVar.ezDzCv6.add(next);
            }
            "Failed writing key: ".concat(String.valueOf(next));
        }
        ce280hVar.whjgU.edit().putStringSet("written_values", ce280hVar.ezDzCv6).commit();
        Iterator it3 = hashMap2.values().iterator();
        while (it3.hasNext()) {
            ((SharedPreferences.Editor) it3.next()).commit();
        }
        if (hashMap3.size() <= 1) {
            return true;
        }
        mv1 mv1Var = (mv1) this.QVd7WzeM;
        BnPzBA bnPzBA = mv1Var.f6rOkeW;
        AtomicReference atomicReference = bnPzBA.HFMOOd6dn;
        AtomicReference atomicReference2 = bnPzBA.UgSSdblux;
        AtomicReference atomicReference3 = bnPzBA.l844Z;
        AtomicReference atomicReference4 = bnPzBA.ul9uLJUM;
        AtomicReference atomicReference5 = bnPzBA.ezDzCv6;
        AtomicReference atomicReference6 = bnPzBA.whjgU;
        if (atomicReference.get() != null) {
            Ads_z = ((Boolean) atomicReference.get()).booleanValue();
        } else {
            Context context2 = bnPzBA.f6rOkeW;
            if (context2 == null) {
                atomicReference.set(Boolean.FALSE);
            } else {
                try {
                    Class<?> cls = Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                    atomicReference6.set(cls.getDeclaredMethod("getInstance", Context.class).invoke(null, context2));
                    atomicReference5.set(cls.getDeclaredMethod("setConsent", Map.class));
                    Class<?> cls2 = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentStatus");
                    Class<?> cls3 = Class.forName("com.google.firebase.analytics.FirebaseAnalytics$ConsentType");
                    Method declaredMethod = cls2.getDeclaredMethod("valueOf", String.class);
                    Method declaredMethod2 = cls3.getDeclaredMethod("valueOf", String.class);
                    atomicReference4.set(declaredMethod);
                    atomicReference3.set(declaredMethod2);
                    atomicReference.set(Boolean.TRUE);
                    Ads_z = true;
                } catch (Exception unused) {
                    atomicReference.set(Boolean.FALSE);
                    Ads_z = false;
                }
            }
        }
        if (Ads_z) {
            Context context3 = mv1Var.whjgU;
            if (atomicReference2.get() == null) {
                try {
                    atomicReference2.set(F2hTx.f6rOkeW(context3).whjgU(Token.CATCH, context3.getPackageName()).metaData);
                } catch (PackageManager.NameNotFoundException | NullPointerException unused2) {
                }
            }
            String str10 = "IABTCF_gdprApplies";
            Integer num3 = (Integer) hashMap3.get("IABTCF_gdprApplies");
            HashMap hashMap4 = new HashMap();
            for (String str11 : hashMap3.keySet()) {
                if (!str11.equals(str10)) {
                    switch (str11.hashCode()) {
                        case -1926457382:
                            if (str11.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_personalization_signals";
                                str3 = "AD_PERSONALIZATION";
                                intValue = ((Integer) hashMap3.get(str11)).intValue();
                                str5 = str10;
                                if (intValue == i) {
                                    num = num3;
                                    if (intValue == 2) {
                                        hashMap4.put(str3, "DENIED");
                                    } else if (intValue == 5) {
                                        if (atomicReference2.get() != null && (obj2 = ((Bundle) atomicReference2.get()).get(str2)) != null) {
                                            if (obj2 instanceof Boolean) {
                                                obj = (Boolean) obj2;
                                            } else if (obj2 instanceof String) {
                                                obj = (String) obj2;
                                            }
                                            if (obj != null) {
                                                if (obj instanceof Boolean) {
                                                    hashMap4.put(str3, true != ((Boolean) obj).booleanValue() ? "DENIED" : "GRANTED");
                                                } else if ((obj instanceof String) && obj.equals("eu_consent_policy") && ((str3.equals("AD_PERSONALIZATION") || str3.equals("AD_USER_DATA")) && num != null)) {
                                                    hashMap4.put(str3, num.intValue() == 1 ? "DENIED" : "GRANTED");
                                                }
                                            }
                                        }
                                        obj = null;
                                        if (obj != null) {
                                        }
                                    }
                                    str10 = str5;
                                    num3 = num;
                                    break;
                                } else {
                                    hashMap4.put(str3, "GRANTED");
                                    str10 = str5;
                                    break;
                                }
                            }
                            str5 = str10;
                            num = num3;
                            str10 = str5;
                            num3 = num;
                            break;
                        case -142866440:
                            if (str11.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_analytics_storage";
                                str4 = "ANALYTICS_STORAGE";
                                str3 = str4;
                                intValue = ((Integer) hashMap3.get(str11)).intValue();
                                str5 = str10;
                                if (intValue == i) {
                                }
                            }
                            str5 = str10;
                            num = num3;
                            str10 = str5;
                            num3 = num;
                            break;
                        case 1068702385:
                            if (str11.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_storage";
                                str4 = "AD_STORAGE";
                                str3 = str4;
                                intValue = ((Integer) hashMap3.get(str11)).intValue();
                                str5 = str10;
                                if (intValue == i) {
                                }
                            }
                            str5 = str10;
                            num = num3;
                            str10 = str5;
                            num3 = num;
                            break;
                        case 1479307131:
                            if (str11.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                str2 = "google_analytics_default_allow_ad_user_data";
                                str3 = "AD_USER_DATA";
                                intValue = ((Integer) hashMap3.get(str11)).intValue();
                                str5 = str10;
                                if (intValue == i) {
                                }
                            }
                            str5 = str10;
                            num = num3;
                            str10 = str5;
                            num3 = num;
                            break;
                        default:
                            str5 = str10;
                            num = num3;
                            str10 = str5;
                            num3 = num;
                            break;
                    }
                    i = 1;
                }
            }
            "Update Firebase: ".concat(hashMap4.toString());
            HashMap hashMap5 = new HashMap();
            for (String str12 : hashMap4.keySet()) {
                try {
                    try {
                        hashMap5.put((Enum) ((Method) atomicReference3.get()).invoke(null, str12), (Enum) ((Method) atomicReference4.get()).invoke(null, hashMap4.get(str12)));
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
            }
            if (atomicReference5.get() != null && !hashMap5.isEmpty()) {
                try {
                    ((Method) atomicReference5.get()).invoke(atomicReference6.get(), hashMap5);
                } catch (Exception unused5) {
                }
            }
        }
        hashMap3.clear();
        return true;
    }

    public ej yzolvGg(Context context, vQk05GH vqk05gh, lp0 lp0Var) {
        ej ejVar;
        String str;
        synchronized (this.AAWjF6fH) {
            try {
                if (((ej) this.ETXmI) == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    if (LjzdkTaiR(context)) {
                        str = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ezDzCv6);
                    } else {
                        str = (String) EffectDef_ZbzY8.l844Z.udFZ2CUi();
                    }
                    this.ETXmI = new ej(applicationContext, vqk05gh, str, lp0Var);
                }
                ejVar = (ej) this.ETXmI;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ejVar;
    }

    public PoseTrack_BwRocq(Context context, jq jqVar, Set set, kp0 kp0Var) {
        this.ADIKda = context;
        this.QVd7WzeM = jqVar;
        this.AAWjF6fH = set;
        this.ETXmI = kp0Var;
    }

    public /* synthetic */ PoseTrack_BwRocq(Object obj, Object obj2, Object obj3, Object obj4) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
    }

    public /* synthetic */ PoseTrack_BwRocq(Object obj, Object obj2, Object obj3, Object obj4, boolean Ads_z) {
        this.ADIKda = obj2;
        this.AAWjF6fH = obj3;
        this.QVd7WzeM = obj4;
        this.ETXmI = obj;
    }

    public PoseTrack_BwRocq(int i) {
        switch (i) {
            case 22:
                this.ADIKda = null;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = fa1.yzolvGg;
                break;
            case 23:
                this.ADIKda = null;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = g91.qLct9R1Ik;
                break;
            default:
                this.ADIKda = new Object();
                this.AAWjF6fH = new Object();
                break;
        }
    }

    public PoseTrack_BwRocq(l51 l51Var, AssetMgmt_rZXh6A5 rzxh6a5, Analytics_xm xmVar, MediaCodec_y40 y40Var) {
        Object obj;
        if (l51Var != null) {
            obj = h41.O6GpiiET(l51Var);
        } else {
            d41 d41Var = h41.AAWjF6fH;
            obj = l51.yzolvGg;
        }
        this.ADIKda = obj;
        this.AAWjF6fH = rzxh6a5;
        this.QVd7WzeM = xmVar;
        this.ETXmI = y40Var;
    }

    public PoseTrack_BwRocq(aL9tOwuD al9towud, SDn1yRQ sDn1yRQ, mlZNjql mlznjql) {
        al9towud.getClass();
        mlznjql.getClass();
        this.ADIKda = al9towud;
        this.AAWjF6fH = sDn1yRQ;
        this.QVd7WzeM = mlznjql;
        this.ETXmI = new PoseTrack_SidGeT8(11);
    }

    public PoseTrack_BwRocq(List list, List list2, List list3, m9fuUr m9fuur) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.ADIKda = list;
        this.AAWjF6fH = list2;
        this.QVd7WzeM = list3;
        this.ETXmI = m9fuur;
    }
}
