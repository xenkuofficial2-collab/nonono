package defpackage;

import android.os.SystemClock;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.Ads_io.DataOutputStream;
import java.Ads_io.IOException;
import java.lang.reflect.Constructor;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PoseTrack_SidGeT8 implements e7PLrfMc0, i21ic6U, Lavgh, BGai3, B1IL0ID, u0Vq0, t21, j6nyh6tU, E0X4tp5e, jn1, rq, NVwYL {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ PoseTrack_SidGeT8 AAWjF6fH = new PoseTrack_SidGeT8(20);
    public static final /* synthetic */ PoseTrack_SidGeT8 QVd7WzeM = new PoseTrack_SidGeT8(21);
    public static final /* synthetic */ PoseTrack_SidGeT8 ETXmI = new PoseTrack_SidGeT8(22);

    public /* synthetic */ PoseTrack_SidGeT8(int i) {
        this.ADIKda = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [SDn1yRQ] */
    public static g6 AAWjF6fH(XrrhSesa xrrhSesa, wOJTLwT4 wojtlwt4, int i) {
        wOJTLwT4 wojtlwt42 = wojtlwt4;
        if ((i & 2) != 0) {
            wojtlwt42 = xrrhSesa instanceof XGFSgmi3i ? ((XGFSgmi3i) xrrhSesa).f6rOkeW() : wOJTLwT4.AAWjF6fH;
        }
        mlZNjql ezDzCv6 = xrrhSesa instanceof XGFSgmi3i ? ((XGFSgmi3i) xrrhSesa).ezDzCv6() : voenq.whjgU;
        wojtlwt42.getClass();
        ezDzCv6.getClass();
        return new g6(xrrhSesa.ul9uLJUM(), wojtlwt42, ezDzCv6);
    }

    public static final dcU7yW HFMOOd6dn(int i, String str) {
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        return new dcU7yW(new tyxIXOtqM(0, 0, 0, 0), str);
    }

    public static UI_gvdXcGa4 LjzdkTaiR(q0 q0Var, Map map) {
        String str = q0Var.QVd7WzeM;
        HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.putAll(q0Var.l844Z());
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int i = q0Var.rGxYDgGQl.whjgU;
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        boolean Ads_z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        url.getProtocol();
        try {
            for (String str2 : hashMap.keySet()) {
                httpURLConnection.setRequestProperty(str2, (String) hashMap.get(str2));
            }
            if (q0Var.AAWjF6fH != 0) {
                httpURLConnection.setRequestMethod("POST");
                byte[] UgSSdblux = q0Var.UgSSdblux();
                if (UgSSdblux != null) {
                    httpURLConnection.setDoOutput(true);
                    if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(UgSSdblux);
                    dataOutputStream.close();
                }
            } else {
                httpURLConnection.setRequestMethod("GET");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                UI_gvdXcGa4 gvdxcga4 = new UI_gvdXcGa4(responseCode, kYyJL6z(httpURLConnection.getHeaderFields()), -1, (Net_a1) null);
                httpURLConnection.disconnect();
                return gvdxcga4;
            }
            try {
                return new UI_gvdXcGa4(responseCode, kYyJL6z(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new Net_a1(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                Ads_z = true;
                if (!Ads_z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static UI_DVH0zZ LyrUgTu(PoseTrack_A9wpCYS a9wpCYS) {
        UI_DVH0zZ dVH0zZ;
        View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new UI_DVH0zZ(view);
                    weakHashMap.put(view, obj);
                }
                dVH0zZ = (UI_DVH0zZ) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean ADIKda = a9wpCYS.ADIKda(dVH0zZ) | a9wpCYS.ADIKda(view);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new UI_IPoyhj8j(dVH0zZ, 2, view);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(dVH0zZ, (dLG4I) NypfFTf, a9wpCYS);
        return dVH0zZ;
    }

    public static final int UgSSdblux(int i, long j) {
        int i2 = ExeSif1.whjgU;
        return ((int) (j >> (i * 15))) & 32767;
    }

    public static HbXNwAu VqSO4Lt(int i, int i2, boolean Ads_z, boolean z2, boolean z3) {
        if (i2 >= i) {
            return HbXNwAu.AAWjF6fH;
        }
        HbXNwAu hbXNwAu = HbXNwAu.ETXmI;
        return Ads_z ? hbXNwAu : (i2 != 0 || z2 || z3) ? HbXNwAu.QVd7WzeM : hbXNwAu;
    }

    public static final float ezDzCv6(float f, float[] fArr) {
        int[] iArr = e6dch.l844Z;
        return fArr[(int) ((EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 1024.0f) + 0.5f)];
    }

    public static ArrayList kYyJL6z(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new i0((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static final XL5x2G8 l844Z(int i, String str) {
        WeakHashMap weakHashMap = UI_DVH0zZ.v1apS;
        return new XL5x2G8(i, str);
    }

    public static float pCMOplmOO(int i, int i2) {
        float f = (((i >> 16) & 255) - ((i2 >> 16) & 255)) / 255.0f;
        float f2 = (((i >> 8) & 255) - ((i2 >> 8) & 255)) / 255.0f;
        float f3 = ((i & 255) - (i2 & 255)) / 255.0f;
        return (f3 * f3) + (f2 * f2) + (f * f);
    }

    public static boolean qLct9R1Ik(boolean Ads_z, boolean z2) {
        return Ads_z && !z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0183, code lost:
    
        if (r5 != 5) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0185, code lost:
    
        r5 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019e, code lost:
    
        if (r5 != 5) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eC5MrvfRh rGxYDgGQl(wrznDVW wrzndvw, hykPaUvU hykpauvu, long j, Timeline_DK9QFO dk9qfo) {
        long j2;
        float f;
        float f2;
        float f3;
        String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
        String str = wrzndvw.whjgU;
        String str2 = wrzndvw.f6rOkeW;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        boolean Ads_z = bR5hKZl9 instanceof dqe5KkZ;
        Object obj = null;
        if (Ads_z || (bR5hKZl9 instanceof I3SCFW)) {
            BR5hKZl9 bR5hKZl92 = (BR5hKZl9) new PoseTrack_IBowIUW(hykpauvu, 2, obj).invoke(wrzndvw, Long.valueOf(j));
            bR5hKZl92.getClass();
            str.getClass();
            str2.getClass();
            vIMA6 whjgU = Graphics_negxZ5q.whjgU(bR5hKZl92, str, str2, j);
            if (whjgU != null) {
                if (bR5hKZl92 instanceof dqe5KkZ) {
                    dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl92;
                    j2 = dqe5kkz.whjgU;
                    if (((j2 >>> 24) & 255) == 0) {
                        j2 = dqe5kkz.ezDzCv6;
                    }
                } else if (bR5hKZl92 instanceof I3SCFW) {
                    I3SCFW i3scfw = (I3SCFW) bR5hKZl92;
                    j2 = i3scfw.ul9uLJUM;
                    if (((j2 >>> 24) & 255) == 0) {
                        j2 = i3scfw.l844Z;
                    }
                }
                if (Ads_z) {
                    f = ((dqe5KkZ) bR5hKZl9).l844Z;
                } else if (bR5hKZl9 instanceof I3SCFW) {
                    f = ((I3SCFW) bR5hKZl9).whjgU;
                }
                float f4 = f;
                if (Ads_z) {
                    f2 = ((dqe5KkZ) bR5hKZl9).UgSSdblux;
                } else if (bR5hKZl9 instanceof I3SCFW) {
                    f2 = ((I3SCFW) bR5hKZl9).ezDzCv6;
                }
                float f5 = f2;
                m9fuUr HyZdy = Timeline_t78RT.HyZdy(hykpauvu, str2, j, dk9qfo);
                float f6 = (f4 - whjgU.f6rOkeW) * HyZdy.HFMOOd6dn;
                float UI_f7 = (f5 - whjgU.whjgU) * HyZdy.pCMOplmOO;
                ArrayList whjgU2 = whjgU.whjgU();
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(whjgU2, 10));
                int size = whjgU2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = whjgU2.get(i);
                    i++;
                    float[] fArr = (float[]) obj2;
                    int length = fArr.length;
                    String str3 = str;
                    float[] fArr2 = new float[length];
                    ArrayList arrayList2 = whjgU2;
                    for (int i2 = 0; i2 < length; i2++) {
                        fArr2[i2] = fArr[i2] + (i2 % 2 == 0 ? f6 : UI_f7);
                    }
                    arrayList.add(fArr2);
                    str = str3;
                    whjgU2 = arrayList2;
                }
                String str4 = str;
                long j3 = j2;
                vIMA6 vima6 = new vIMA6(arrayList, whjgU.f6rOkeW, whjgU.whjgU, whjgU.ezDzCv6, whjgU.ul9uLJUM, whjgU.l844Z, whjgU.UgSSdblux, whjgU.HFMOOd6dn, FrFCZD.DVehOvVpO(256, str2), j, true, false, null, 63488);
                Da39ps ezDzCv6 = PiPCnBQ.ezDzCv6();
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ezDzCv6, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (Object obj3 : ezDzCv6) {
                    PiPCnBQ piPCnBQ = (PiPCnBQ) obj3;
                    Float HFMOOd6dn = hykpauvu.HFMOOd6dn(str2, piPCnBQ);
                    if (HFMOOd6dn != null) {
                        f3 = HFMOOd6dn.floatValue();
                    } else {
                        if (piPCnBQ == PiPCnBQ.SCALE_Y) {
                            Float HFMOOd6dn2 = hykpauvu.HFMOOd6dn(str2, PiPCnBQ.SCALE_X);
                            if (HFMOOd6dn2 != null) {
                                f3 = HFMOOd6dn2.floatValue();
                            } else {
                                int i3 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                                if (i3 != 1 && i3 != 2) {
                                    if (i3 != 3) {
                                        if (i3 != 4) {
                                        }
                                        f3 = 0.5f;
                                    }
                                    f3 = 1.0f;
                                }
                                f3 = 100.0f;
                            }
                        } else {
                            int i4 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                            if (i4 != 1 && i4 != 2) {
                                if (i4 != 3) {
                                    if (i4 != 4) {
                                    }
                                    f3 = 0.5f;
                                }
                                f3 = 1.0f;
                            }
                            f3 = 100.0f;
                        }
                        linkedHashMap.put(obj3, Float.valueOf(f3));
                    }
                    linkedHashMap.put(obj3, Float.valueOf(f3));
                }
                return new eC5MrvfRh(str2, wrznDVW.whjgU(wrzndvw, UhKhm3qDn, v9PYFr2V.AAWjF6fH(str4, " 3D"), rMiNPd.MODEL3D, new uPkbNEF(PoseTrack_gUo9vfan.f6rOkeW(Timeline_an1.VqSO4Lt(vima6, j3, EffectDef_yk.UhKhm3qDn()), null, f4, f5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217535)), null, null, 0L, 0L, null, null, true, false, false, iSrlW8ZYG.ADIKda, null, null, null, null, false, null, 2078672), linkedHashMap);
            }
        }
        return null;
    }

    public static long rj2oTU(int i, int i2, int i3, int i4) {
        return ((i2 & 32767) << 15) | (i & 32767) | ((i3 & 32767) << 30) | ((i4 & 32767) << 45) | Long.MIN_VALUE;
    }

    public static float v1apS(float f) {
        return f > TimelineKeyframeEngine.ezDzCv6 ? f + ((float) Math.log(((float) Math.exp(-f)) + 1.0f)) : (float) Math.log(((float) Math.exp(f)) + 1.0f);
    }

    @Override // defpackage.e7PLrfMc0
    public int ADIKda() {
        return 8;
    }

    @Override // defpackage.e7PLrfMc0
    public void ETXmI(MKA2OqNGg mKA2OqNGg, long j, G0TDE g0tde, int i, boolean Ads_z) {
        wCoRN wcorn = mKA2OqNGg.HyZdy;
        S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
        qSOxjOR2 qsoxjor2 = S5IhT.NypfFTf;
        ((S5IhT) wcorn.yzolvGg).f14kZkD(S5IhT.ABtCvv, s5IhT.eqTAAq9U7(j), g0tde, 1, Ads_z);
    }

    @Override // defpackage.e7PLrfMc0
    public boolean K9OlLG(MKA2OqNGg mKA2OqNGg) {
        ve0l8Zy8R kYyJL6z = mKA2OqNGg.kYyJL6z();
        boolean Ads_z = false;
        if (kYyJL6z != null && kYyJL6z.ETXmI) {
            Ads_z = true;
        }
        return !Ads_z;
    }

    public void O6GpiiET(PoseTrack_T9qRd t9qRd, int i, int i2) {
    }

    @Override // defpackage.Lavgh
    public long QVd7WzeM() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Constructor mo308f6rOkeW() {
        int[] iArr = gnvYXV.QVd7WzeM;
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(A0HM74MYr.class).getConstructor(null);
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
        cqCa4kJ.AAWjF6fH.l844Z(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
    }

    public String toString() {
        switch (this.ADIKda) {
            case 10:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.e7PLrfMc0
    public boolean ul9uLJUM(WPeoRG wPeoRG) {
        return false;
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public void mo303wZgCypW(Object obj) {
        s90.f6rOkeW("Ending javascript session.");
        bj bjVar = (bj) ((xi) obj);
        HashSet hashSet = bjVar.AAWjF6fH;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractMap.SimpleEntry simpleEntry = (AbstractMap.SimpleEntry) it.next();
            s90.f6rOkeW("Unregistering eventhandler: ".concat(String.valueOf(((yg) simpleEntry.getValue()).toString())));
            bjVar.ADIKda.l844Z((String) simpleEntry.getKey(), (yg) simpleEntry.getValue());
        }
        hashSet.clear();
    }

    @Override // defpackage.i21ic6U
    public y8Gazsl whjgU(QU1NFV qu1nfv, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        int i = 1;
        yvIgG yvigg = jSONObject.has("session") ? new yvIgG(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), i) : new yvIgG(new JSONObject().optInt("max_custom_exception_events", 8), i);
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new y8Gazsl(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), yvigg, new cl5Ig7uSJ(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // defpackage.BGai3
    public int yzolvGg(int i) {
        return i;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        int i = xpYz2u.f6rOkeW;
        try {
            return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
        } catch (Exception e) {
            Analytics_BvM6dqV.ADIKda(e);
            return null;
        }
    }
}
