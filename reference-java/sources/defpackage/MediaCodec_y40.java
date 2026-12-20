package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_y40 implements xN5HsWy5r, INDktqpx, qq, dPByL, y71, xe, r40, ga0 {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    public MediaCodec_y40(Ads_cv cvVar, Context context, String str) {
        this.ADIKda = 19;
        qr1 f6rOkeW = qr1.f6rOkeW(context);
        or1 or1Var = cvVar.s58UT5AXy;
        im0 im0Var = new im0(f6rOkeW, or1Var, cvVar.f8UnRI8, 1);
        or1 f6rOkeW2 = or1.f6rOkeW(new kj0(or1Var, 11));
        or1 f6rOkeW3 = or1.f6rOkeW(EffectDef_s4.lfEweIeJ);
        or1 f6rOkeW4 = or1.f6rOkeW(new tw(f6rOkeW, cvVar.ezDzCv6, cvVar.IexGxNR, im0Var, f6rOkeW2, f6rOkeW3));
        this.AAWjF6fH = or1.f6rOkeW(new fp(f6rOkeW4, f6rOkeW2, f6rOkeW3, 29));
        this.QVd7WzeM = or1.f6rOkeW(new e60(qr1.whjgU(str), f6rOkeW4, f6rOkeW, f6rOkeW2, f6rOkeW3, cvVar.pCMOplmOO, cvVar.BeCsUfuE, cvVar.yzolvGg));
    }

    @Override // defpackage.r40
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        on0 on0Var;
        try {
            vn0 vn0Var = (vn0) ((re0) this.AAWjF6fH).whjgU;
            vn0Var.whjgU(Ads_z);
            try {
                vn0Var.f6rOkeW.y3OWt(new Pb4JcqXq(context));
            } finally {
            }
        } catch (on0 e) {
            throw new q40(e.getCause());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CctBackendFactory ADIKda(String str) {
        Bundle bundle;
        Map map;
        PackageManager packageManager;
        ServiceInfo serviceInfo;
        if (((Map) this.QVd7WzeM) == null) {
            Context context = (Context) this.AAWjF6fH;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), Token.CATCH)) != null) {
                bundle = serviceInfo.metaData;
                if (bundle != null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap hashMap = new HashMap();
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        if ((obj instanceof String) && str2.startsWith("backend:")) {
                            for (String str3 : ((String) obj).split(",", -1)) {
                                String trim = str3.trim();
                                if (!trim.isEmpty()) {
                                    hashMap.put(trim, str2.substring(8));
                                }
                            }
                        }
                    }
                    map = hashMap;
                }
                this.QVd7WzeM = map;
            }
            bundle = null;
            if (bundle != null) {
            }
            this.QVd7WzeM = map;
        }
        String str4 = (String) ((Map) this.QVd7WzeM).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" Net_is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    @Override // defpackage.xe
    public JSONObject ETXmI() {
        return ((UI_r60) this.AAWjF6fH).qLct9R1Ik();
    }

    public TYxuuP HFMOOd6dn(List list) {
        IMuYOR86 iMuYOR86;
        Exception e;
        IMuYOR86 iMuYOR862;
        try {
            int size = list.size();
            int i = 0;
            iMuYOR86 = null;
            while (i < size) {
                try {
                    iMuYOR862 = (IMuYOR86) list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    iMuYOR862.f6rOkeW((MediaCodec_CMVPZf8S) this.QVd7WzeM);
                    i++;
                    iMuYOR86 = iMuYOR862;
                } catch (Exception e3) {
                    e = e3;
                    iMuYOR86 = iMuYOR862;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((UI_gvdXcGa4) ((MediaCodec_CMVPZf8S) this.QVd7WzeM).LyrUgTu).ezDzCv6());
                    sb2.append(", composition=");
                    sb2.append(((MediaCodec_CMVPZf8S) this.QVd7WzeM).QVd7WzeM());
                    sb2.append(", selection=");
                    MediaCodec_CMVPZf8S cMVPZf8S = (MediaCodec_CMVPZf8S) this.QVd7WzeM;
                    sb2.append((Object) daAp3zg.pCMOplmOO(PoseTrack_ATPsxy9L.HFMOOd6dn(cMVPZf8S.AAWjF6fH, cMVPZf8S.QVd7WzeM)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    BVWVeKmIb.hnbcH(list, sb, new Graphics_EvuP78JL3(iMuYOR86, this), 60);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            MediaCodec_CMVPZf8S cMVPZf8S2 = (MediaCodec_CMVPZf8S) this.QVd7WzeM;
            cMVPZf8S2.getClass();
            Zmx3Uz2p zmx3Uz2p = new Zmx3Uz2p(((UI_gvdXcGa4) cMVPZf8S2.LyrUgTu).toString());
            MediaCodec_CMVPZf8S cMVPZf8S3 = (MediaCodec_CMVPZf8S) this.QVd7WzeM;
            long HFMOOd6dn = PoseTrack_ATPsxy9L.HFMOOd6dn(cMVPZf8S3.AAWjF6fH, cMVPZf8S3.QVd7WzeM);
            daAp3zg daap3zg = daAp3zg.HFMOOd6dn(((TYxuuP) this.AAWjF6fH).whjgU) ? null : new daAp3zg(HFMOOd6dn);
            TYxuuP tYxuuP = new TYxuuP(zmx3Uz2p, daap3zg != null ? daap3zg.f6rOkeW : PoseTrack_ATPsxy9L.HFMOOd6dn(daAp3zg.l844Z(HFMOOd6dn), daAp3zg.UgSSdblux(HFMOOd6dn)), ((MediaCodec_CMVPZf8S) this.QVd7WzeM).QVd7WzeM());
            this.AAWjF6fH = tYxuuP;
            return tYxuuP;
        } catch (Exception e4) {
            iMuYOR86 = null;
            e = e4;
        }
    }

    public AutofillId K9OlLG(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return UI_AbvFo.fOimT(MediaCodec_glQZ3n.VqSO4Lt(this.AAWjF6fH), ((View) this.QVd7WzeM).getAutofillId(), j);
        }
        return null;
    }

    public oQdCu LyrUgTu() {
        oQdCu oqdcu;
        UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) this.AAWjF6fH;
        synchronized (((QU1NFV) fuAjQFs3g.UgSSdblux)) {
            Iterator it = ((LinkedHashMap) fuAjQFs3g.HFMOOd6dn).entrySet().iterator();
            do {
                oqdcu = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                oQdCu oqdcu2 = (oQdCu) entry.getValue();
                if (EffectDef_kpF3wsvz.efpUr(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    oqdcu = oqdcu2;
                }
            } while (oqdcu == null);
        }
        return oqdcu;
    }

    public BrWb7v QVd7WzeM() {
        return (BrWb7v) ((DataModel_V5wTnZ) this.QVd7WzeM).getValue();
    }

    @Override // defpackage.xe
    public JSONObject UgSSdblux() {
        return ((UI_r60) this.AAWjF6fH).K9OlLG();
    }

    public void VqSO4Lt(String str, oQdCu oqdcu) {
        oqdcu.getClass();
        UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) this.AAWjF6fH;
        synchronized (((QU1NFV) fuAjQFs3g.UgSSdblux)) {
            if (((LinkedHashMap) fuAjQFs3g.HFMOOd6dn).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key Net_is already registered");
            }
            ((LinkedHashMap) fuAjQFs3g.HFMOOd6dn).put(str, oqdcu);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        ez ezVar = (ez) this.QVd7WzeM;
        ezVar.getClass();
        kq.UgSSdblux.execute(new Net_uc(24, ezVar));
        ((Graphics_VfGLH9F) this.AAWjF6fH).efpUr(th);
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        switch (this.ADIKda) {
            case 12:
                return new l9r0jK(((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH, (oJID90Wrz) ((VEpzW) this.QVd7WzeM).ezDzCv6());
            default:
                int i = 18;
                return new uMYi5kesC((l9r0jK) ((VEpzW) this.AAWjF6fH).ezDzCv6(), new VEpzW(new Ads_rg0(i, (N8df0) this.QVd7WzeM)));
        }
    }

    @Override // defpackage.qq
    /* renamed from: f6rOkeW */
    public void mo4f6rOkeW() {
        switch (this.ADIKda) {
            case 17:
                s90.f6rOkeW("callJs > getEngine: Promise rejected");
                ((pq) this.AAWjF6fH).whjgU(new GWv0u("Unable to obtain a JavascriptEngine.", 10));
                ((vi) this.QVd7WzeM).VqSO4Lt();
                break;
            default:
                l51 l51Var = Graphics_b60.kYyJL6z;
                UI_r60 r60Var = (UI_r60) this.AAWjF6fH;
                Map AAWjF6fH = r60Var.AAWjF6fH();
                if (AAWjF6fH != null) {
                    int i = l51Var.ETXmI;
                    int i2 = 0;
                    while (i2 < i) {
                        Object obj = AAWjF6fH.get((String) l51Var.get(i2));
                        i2++;
                        if (obj != null) {
                            r60Var.onClick((ViewGroup) this.QVd7WzeM);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new Analytics_Os0hQh((hCgRkHszV) ((J64n9) this.AAWjF6fH).get(), (URTwCe9Pt) ((UGWua6aB9) this.QVd7WzeM).ADIKda);
    }

    public void l844Z(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.AAWjF6fH).add(lwH0w.LyrUgTu(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public Bundle pCMOplmOO(String str) {
        UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) this.AAWjF6fH;
        if (!fuAjQFs3g.whjgU) {
            Analytics_xd5R7wH.UgSSdblux("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = (Bundle) fuAjQFs3g.pCMOplmOO;
        if (bundle == null) {
            return null;
        }
        Bundle JDp16 = bundle.containsKey(str) ? EffectDef_L2rF0s4.JDp16(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            fuAjQFs3g.pCMOplmOO = null;
        }
        return JDp16;
    }

    public void qLct9R1Ik() {
        if (!((UI_FuAjQFs3g) this.AAWjF6fH).ezDzCv6) {
            Analytics_xd5R7wH.UgSSdblux("Can not perform this action after onSaveInstanceState");
            return;
        }
        TbfQgAqzL tbfQgAqzL = (TbfQgAqzL) this.QVd7WzeM;
        if (tbfQgAqzL == null) {
            tbfQgAqzL = new TbfQgAqzL(this);
        }
        this.QVd7WzeM = tbfQgAqzL;
        try {
            DsQe2b8Il.class.getDeclaredConstructor(null);
            TbfQgAqzL tbfQgAqzL2 = (TbfQgAqzL) this.QVd7WzeM;
            if (tbfQgAqzL2 != null) {
                tbfQgAqzL2.f6rOkeW.add(DsQe2b8Il.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + DsQe2b8Il.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        ez ezVar = (ez) this.QVd7WzeM;
        ezVar.getClass();
        kq.UgSSdblux.execute(new Net_uc(24, ezVar));
        ((Graphics_VfGLH9F) this.AAWjF6fH).mo311rGxYDgGQl((xy) obj);
    }

    public String toString() {
        switch (this.ADIKda) {
            case 7:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.QVd7WzeM.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.AAWjF6fH;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.QVd7WzeM;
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

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo305wZgCypW(Object obj) {
        ((wy1) obj).QVd7WzeM((ty1) this.AAWjF6fH, (mhYgwG) this.QVd7WzeM);
    }

    @Override // defpackage.xe
    public void whjgU(MotionEvent motionEvent) {
        ((UI_r60) this.AAWjF6fH).onTouch(null, motionEvent);
    }

    public xMFYJ yzolvGg() {
        return (xMFYJ) this.AAWjF6fH;
    }

    public /* synthetic */ MediaCodec_y40(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    public /* synthetic */ MediaCodec_y40(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ MediaCodec_y40(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }

    public /* synthetic */ MediaCodec_y40(MediaCodec.CryptoInfo cryptoInfo) {
        this.ADIKda = 27;
        this.AAWjF6fH = cryptoInfo;
        this.QVd7WzeM = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public /* synthetic */ MediaCodec_y40(Object obj) {
        this.ADIKda = 7;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = new ArrayList();
    }

    public /* synthetic */ MediaCodec_y40(int i) {
        this.ADIKda = i;
    }

    public MediaCodec_y40(ez ezVar, Graphics_VfGLH9F vfGLH9F) {
        this.ADIKda = 20;
        this.AAWjF6fH = vfGLH9F;
        Objects.requireNonNull(ezVar);
        this.QVd7WzeM = ezVar;
    }

    public MediaCodec_y40(l51 l51Var, int[] iArr) {
        this.ADIKda = 26;
        this.AAWjF6fH = h41.O6GpiiET(l51Var);
        this.QVd7WzeM = iArr;
    }

    public MediaCodec_y40(UI_FuAjQFs3g fuAjQFs3g) {
        this.ADIKda = 10;
        this.AAWjF6fH = fuAjQFs3g;
    }

    public MediaCodec_y40(MKA2OqNGg mKA2OqNGg, BrWb7v brWb7v) {
        this.ADIKda = 5;
        this.AAWjF6fH = mKA2OqNGg;
        this.QVd7WzeM = EffectDef_lpDEzQ097.Nz1TwXGk(brWb7v);
    }

    public MediaCodec_y40(Context context) {
        this.ADIKda = 6;
        this.QVd7WzeM = null;
        this.AAWjF6fH = context;
    }

    public MediaCodec_y40() {
        this.ADIKda = 11;
        this.AAWjF6fH = new Graphics_eUIIUBuip(11);
        this.QVd7WzeM = new aTQs3(16);
    }
}
