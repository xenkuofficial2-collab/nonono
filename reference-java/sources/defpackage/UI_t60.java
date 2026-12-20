package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_t60 implements UI_x50, z20 {
    public final p10 AAWjF6fH;
    public final zj ADIKda;
    public final f10 ETXmI;
    public final vQk05GH K9OlLG;
    public final Context LyrUgTu;
    public final wj O6GpiiET;
    public final j20 QVd7WzeM;
    public final mn0 VqSO4Lt;
    public final xj v1apS;
    public final zm0 wZgCypW;
    public final b40 yzolvGg;
    public boolean qLct9R1Ik = false;
    public boolean rj2oTU = false;
    public boolean rGxYDgGQl = true;

    public UI_t60(wj wjVar, xj xjVar, zj zjVar, p10 p10Var, j20 j20Var, f10 f10Var, b40 b40Var, Context context, zm0 zm0Var, vQk05GH vqk05gh, mn0 mn0Var) {
        this.O6GpiiET = wjVar;
        this.v1apS = xjVar;
        this.ADIKda = zjVar;
        this.AAWjF6fH = p10Var;
        this.QVd7WzeM = j20Var;
        this.ETXmI = f10Var;
        this.yzolvGg = b40Var;
        this.LyrUgTu = context;
        this.wZgCypW = zm0Var;
        this.K9OlLG = vqk05gh;
        this.VqSO4Lt = mn0Var;
    }

    public static final HashMap LjzdkTaiR(Map map) {
        HashMap hashMap = new HashMap();
        if (map == null) {
            return hashMap;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        hashMap.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    @Override // defpackage.UI_x50
    public final void AAWjF6fH(View view) {
        try {
            Pb4JcqXq pb4JcqXq = new Pb4JcqXq(view);
            zj zjVar = this.ADIKda;
            if (zjVar != null) {
                zjVar.hI1BdXh(pb4JcqXq);
                return;
            }
            wj wjVar = this.O6GpiiET;
            if (wjVar != null) {
                Parcel ZcicS = wjVar.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                wjVar.WAs82OgJ(ZcicS, 16);
            } else {
                xj xjVar = this.v1apS;
                if (xjVar != null) {
                    Parcel ZcicS2 = xjVar.ZcicS();
                    o8.l844Z(ZcicS2, pb4JcqXq);
                    xjVar.WAs82OgJ(ZcicS2, 14);
                }
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_x50
    public final void ADIKda() {
    }

    @Override // defpackage.UI_x50
    public final JSONObject ETXmI(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // defpackage.UI_x50
    public final boolean HFMOOd6dn() {
        return this.wZgCypW.jFnKp;
    }

    @Override // defpackage.z20
    public final void JDp16() {
        try {
            zj zjVar = this.ADIKda;
            if (zjVar == null || !zjVar.HyZdy()) {
                return;
            }
            zm0 zm0Var = this.wZgCypW;
            if (zm0Var.l844Z == 4 || zm0Var.KGq6Kc274) {
                zjVar.Jtx7w0m();
                this.AAWjF6fH.wZgCypW();
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_x50
    public final void K9OlLG() {
    }

    @Override // defpackage.UI_x50
    public final void LyrUgTu() {
    }

    @Override // defpackage.UI_x50
    public final boolean Nz1TwXGk() {
        return true;
    }

    @Override // defpackage.UI_x50
    public final boolean O6GpiiET(Bundle bundle) {
        return false;
    }

    @Override // defpackage.UI_x50
    public final void QVd7WzeM(fg fgVar) {
    }

    @Override // defpackage.UI_x50
    public final void UgSSdblux(sz szVar) {
        int i = s90.whjgU;
        s90.HFMOOd6dn("Mute This Ad Net_is not supported for 3rd party ads");
    }

    @Override // defpackage.UI_x50
    public final void VqSO4Lt(Bundle bundle) {
    }

    @Override // defpackage.UI_x50
    public final JSONObject ezDzCv6(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // defpackage.UI_x50
    public final void f6rOkeW(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        PXDHu LyrUgTu;
        try {
            Pb4JcqXq pb4JcqXq = new Pb4JcqXq(view);
            JSONObject jSONObject = this.wZgCypW.OR3ZV9Ue;
            boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZvcCxQJ)).booleanValue();
            xj xjVar = this.v1apS;
            wj wjVar = this.O6GpiiET;
            zj zjVar = this.ADIKda;
            boolean Ads_z = true;
            if (booleanValue && jSONObject.length() != 0) {
                Map hashMap = map == null ? new HashMap() : map;
                Map hashMap2 = map2 == null ? new HashMap() : map2;
                HashMap hashMap3 = new HashMap();
                hashMap3.putAll(hashMap);
                hashMap3.putAll(hashMap2);
                Iterator<String> keys = jSONObject.keys();
                loop0: while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    if (optJSONArray != null) {
                        WeakReference weakReference = (WeakReference) hashMap3.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JYMJURE)).booleanValue() && next.equals("3010")) {
                                Object obj2 = null;
                                if (zjVar != null) {
                                    try {
                                        LyrUgTu = zjVar.LyrUgTu();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    LyrUgTu = wjVar != null ? wjVar.ubMtR() : xjVar != null ? xjVar.u7AVZt5() : null;
                                }
                                if (LyrUgTu != null) {
                                    obj2 = Pb4JcqXq.VyNX2(LyrUgTu);
                                }
                                if (obj2 != null) {
                                    cls = obj2.getClass();
                                }
                            }
                            try {
                                ArrayList arrayList = new ArrayList();
                                EffectShapeDefinitions.rj2oTU(optJSONArray, arrayList);
                                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                                ClassLoader classLoader = this.LyrUgTu.getClassLoader();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj3 = arrayList.get(i);
                                    i++;
                                    if (Class.forName((String) obj3, false, classLoader).isAssignableFrom(cls)) {
                                        break;
                                    }
                                }
                            } catch (JSONException unused2) {
                                continue;
                            }
                        }
                        Ads_z = false;
                        break loop0;
                    }
                }
            }
            this.rGxYDgGQl = Ads_z;
            HashMap LjzdkTaiR = LjzdkTaiR(map);
            HashMap LjzdkTaiR2 = LjzdkTaiR(map2);
            if (zjVar != null) {
                zjVar.Iae6nVod2(pb4JcqXq, new Pb4JcqXq(LjzdkTaiR), new Pb4JcqXq(LjzdkTaiR2));
                return;
            }
            if (wjVar != null) {
                Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(LjzdkTaiR);
                Pb4JcqXq pb4JcqXq3 = new Pb4JcqXq(LjzdkTaiR2);
                Parcel ZcicS = wjVar.ZcicS();
                o8.l844Z(ZcicS, pb4JcqXq);
                o8.l844Z(ZcicS, pb4JcqXq2);
                o8.l844Z(ZcicS, pb4JcqXq3);
                wjVar.WAs82OgJ(ZcicS, 22);
                Parcel ZcicS2 = wjVar.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq);
                wjVar.WAs82OgJ(ZcicS2, 12);
                return;
            }
            if (xjVar != null) {
                Pb4JcqXq pb4JcqXq4 = new Pb4JcqXq(LjzdkTaiR);
                Pb4JcqXq pb4JcqXq5 = new Pb4JcqXq(LjzdkTaiR2);
                Parcel ZcicS3 = xjVar.ZcicS();
                o8.l844Z(ZcicS3, pb4JcqXq);
                o8.l844Z(ZcicS3, pb4JcqXq4);
                o8.l844Z(ZcicS3, pb4JcqXq5);
                xjVar.WAs82OgJ(ZcicS3, 22);
                Parcel ZcicS4 = xjVar.ZcicS();
                o8.l844Z(ZcicS4, pb4JcqXq);
                xjVar.WAs82OgJ(ZcicS4, 10);
            }
        } catch (RemoteException unused3) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_x50
    public final void jFnKp() {
        try {
            zj zjVar = this.ADIKda;
            if (zjVar != null) {
                zjVar.wq7KCH8();
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    public final void kYyJL6z(View view) {
        try {
            zj zjVar = this.ADIKda;
            b40 b40Var = this.yzolvGg;
            f10 f10Var = this.ETXmI;
            if (zjVar != null && !zjVar.soZGydHlB()) {
                zjVar.OR3ZV9Ue(new Pb4JcqXq(view));
                f10Var.qKXwb9();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue()) {
                    b40Var.jaf6vzc1U();
                    return;
                }
                return;
            }
            wj wjVar = this.O6GpiiET;
            if (wjVar != null) {
                Parcel ofb4fG = wjVar.ofb4fG(wjVar.ZcicS(), 14);
                ClassLoader classLoader = o8.f6rOkeW;
                boolean Ads_z = ofb4fG.readInt() != 0;
                ofb4fG.recycle();
                if (!Ads_z) {
                    Pb4JcqXq pb4JcqXq = new Pb4JcqXq(view);
                    Parcel ZcicS = wjVar.ZcicS();
                    o8.l844Z(ZcicS, pb4JcqXq);
                    wjVar.WAs82OgJ(ZcicS, 11);
                    f10Var.qKXwb9();
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue()) {
                        b40Var.jaf6vzc1U();
                        return;
                    }
                    return;
                }
            }
            xj xjVar = this.v1apS;
            if (xjVar != null) {
                Parcel ofb4fG2 = xjVar.ofb4fG(xjVar.ZcicS(), 12);
                ClassLoader classLoader2 = o8.f6rOkeW;
                boolean z2 = ofb4fG2.readInt() != 0;
                ofb4fG2.recycle();
                if (z2) {
                    return;
                }
                Pb4JcqXq pb4JcqXq2 = new Pb4JcqXq(view);
                Parcel ZcicS2 = xjVar.ZcicS();
                o8.l844Z(ZcicS2, pb4JcqXq2);
                xjVar.WAs82OgJ(ZcicS2, 9);
                f10Var.qKXwb9();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VV7AWSP)).booleanValue()) {
                    b40Var.jaf6vzc1U();
                }
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_x50
    public final void l844Z() {
        this.rj2oTU = true;
    }

    @Override // defpackage.UI_x50
    public final void lfEweIeJ(String str) {
    }

    @Override // defpackage.UI_x50
    public final void pCMOplmOO(View view, View view2, Map map, Map map2, boolean Ads_z, ImageView.ScaleType scaleType) {
        if (this.rj2oTU && this.wZgCypW.jFnKp) {
            return;
        }
        kYyJL6z(view);
    }

    @Override // defpackage.UI_x50
    public final void qLct9R1Ik(e20 e20Var) {
        int i = s90.whjgU;
        s90.HFMOOd6dn("Mute This Ad Net_is not supported for 3rd party ads");
    }

    @Override // defpackage.UI_x50
    public final void rGxYDgGQl(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            boolean Ads_z = this.qLct9R1Ik;
            zm0 zm0Var = this.wZgCypW;
            if (!Ads_z) {
                this.qLct9R1Ik = h32.YjE2wtb2.wZgCypW.ul9uLJUM(this.LyrUgTu, this.K9OlLG.ADIKda, zm0Var.YjE2wtb2.toString(), this.VqSO4Lt.HFMOOd6dn);
            }
            if (this.rGxYDgGQl) {
                zj zjVar = this.ADIKda;
                p10 p10Var = this.AAWjF6fH;
                if (zjVar != null) {
                    if (zm0Var.KGq6Kc274) {
                        if (zjVar.HyZdy()) {
                            return;
                        }
                        zjVar.Jtx7w0m();
                        p10Var.wZgCypW();
                        return;
                    }
                    if (zjVar.HyZdy() && zm0Var.l844Z == 4) {
                        this.QVd7WzeM.wZgCypW();
                        return;
                    } else {
                        zjVar.Jtx7w0m();
                        p10Var.wZgCypW();
                        return;
                    }
                }
                wj wjVar = this.O6GpiiET;
                if (wjVar != null) {
                    Parcel ofb4fG = wjVar.ofb4fG(wjVar.ZcicS(), 13);
                    ClassLoader classLoader = o8.f6rOkeW;
                    boolean z2 = ofb4fG.readInt() != 0;
                    ofb4fG.recycle();
                    if (!z2) {
                        wjVar.WAs82OgJ(wjVar.ZcicS(), 10);
                        p10Var.wZgCypW();
                        return;
                    }
                }
                xj xjVar = this.v1apS;
                if (xjVar != null) {
                    Parcel ofb4fG2 = xjVar.ofb4fG(xjVar.ZcicS(), 11);
                    ClassLoader classLoader2 = o8.f6rOkeW;
                    boolean z3 = ofb4fG2.readInt() != 0;
                    ofb4fG2.recycle();
                    if (z3) {
                        return;
                    }
                    xjVar.WAs82OgJ(xjVar.ZcicS(), 8);
                    p10Var.wZgCypW();
                }
            }
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.UI_x50
    public final void rj2oTU(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
    }

    @Override // defpackage.UI_x50
    public final int u7AVZt5() {
        return 0;
    }

    @Override // defpackage.UI_x50
    public final void ul9uLJUM(Bundle bundle) {
    }

    @Override // defpackage.UI_x50
    public final void v1apS(View view, MotionEvent motionEvent) {
    }

    @Override // defpackage.z20
    public final void wZgCypW() {
    }

    @Override // defpackage.UI_x50
    public final void whjgU(View view) {
    }

    @Override // defpackage.UI_x50
    public final void yzolvGg(View view, View view2, Map map, Map map2, boolean Ads_z, ImageView.ScaleType scaleType, int i) {
        if (!this.rj2oTU) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Custom click reporting for 3p ads failed. enableCustomClickGesture Net_is not set.");
        } else if (this.wZgCypW.jFnKp) {
            kYyJL6z(view2);
        } else {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }
}
