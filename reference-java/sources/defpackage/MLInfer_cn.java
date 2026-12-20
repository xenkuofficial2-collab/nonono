package defpackage;

import android.content.Context;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class MLInfer_cn implements dn, SyYIMECNS, h30, qo0, rqIh4a2, zl0, CBP0K, ns0, t21, rd1, od1, pc1 {
    public static final /* synthetic */ MLInfer_cn AAWjF6fH;
    public static final /* synthetic */ MLInfer_cn ETXmI;
    public static final /* synthetic */ MLInfer_cn K9OlLG;
    public static final /* synthetic */ MLInfer_cn LjzdkTaiR;
    public static final /* synthetic */ MLInfer_cn LyrUgTu;
    public static final /* synthetic */ MLInfer_cn O6GpiiET;
    public static final /* synthetic */ MLInfer_cn QVd7WzeM;
    public static final /* synthetic */ MLInfer_cn VqSO4Lt;
    public static final /* synthetic */ MLInfer_cn YjE2wtb2;
    public static final /* synthetic */ MLInfer_cn efpUr;
    public static final /* synthetic */ MLInfer_cn kYyJL6z;
    public static final /* synthetic */ MLInfer_cn nccOKIk2y;
    public static final /* synthetic */ MLInfer_cn qLct9R1Ik;
    public static final /* synthetic */ MLInfer_cn rGxYDgGQl;
    public static final /* synthetic */ MLInfer_cn rj2oTU;
    public static final /* synthetic */ MLInfer_cn u7AVZt5;
    public static final /* synthetic */ MLInfer_cn v1apS;
    public static final /* synthetic */ MLInfer_cn wDcZsq;
    public static final /* synthetic */ MLInfer_cn wG8XtF;
    public static final /* synthetic */ MLInfer_cn wZgCypW;
    public static final /* synthetic */ MLInfer_cn yzolvGg;
    public final /* synthetic */ int ADIKda;

    static {
        byte Ads_b = 0;
        AAWjF6fH = new MLInfer_cn(3, Ads_b);
        QVd7WzeM = new MLInfer_cn(5, Ads_b);
        ETXmI = new MLInfer_cn(6, Ads_b);
        yzolvGg = new MLInfer_cn(7, Ads_b);
        LyrUgTu = new MLInfer_cn(8, Ads_b);
        wZgCypW = new MLInfer_cn(9, Ads_b);
        K9OlLG = new MLInfer_cn(10, Ads_b);
        VqSO4Lt = new MLInfer_cn(11, Ads_b);
        qLct9R1Ik = new MLInfer_cn(12, Ads_b);
        rj2oTU = new MLInfer_cn(13, Ads_b);
        rGxYDgGQl = new MLInfer_cn(14, Ads_b);
        O6GpiiET = new MLInfer_cn(15, Ads_b);
        v1apS = new MLInfer_cn(16, Ads_b);
        LjzdkTaiR = new MLInfer_cn(18, Ads_b);
        kYyJL6z = new MLInfer_cn(20, Ads_b);
        u7AVZt5 = new MLInfer_cn(22, Ads_b);
        nccOKIk2y = new MLInfer_cn(24, Ads_b);
        efpUr = new MLInfer_cn(26, Ads_b);
        wG8XtF = new MLInfer_cn(27, Ads_b);
        YjE2wtb2 = new MLInfer_cn(28, Ads_b);
        wDcZsq = new MLInfer_cn(29, Ads_b);
    }

    public MLInfer_cn() {
        this.ADIKda = 4;
        lwH0w.yzolvGg("UID: [", "]  PID: [", Process.myUid(), "] ", Process.myPid()).concat("PhoneskyVerificationUtils");
    }

    public static final Set LyrUgTu(na0 na0Var, Executor executor) {
        return ((Boolean) ce.f6rOkeW.udFZ2CUi()).booleanValue() ? Collections.singleton(new y30(na0Var, executor)) : Collections.EMPTY_SET;
    }

    @Override // defpackage.dn
    public void AAWjF6fH(String str, Throwable th) {
    }

    @Override // defpackage.rd1
    public Object ETXmI(b91 b91Var) {
        EffectDef_L2rF0s4 l2rF0s4 = b91Var.f6rOkeW;
        if (l2rF0s4 instanceof r91) {
            return el1.f6rOkeW((r91) l2rF0s4);
        }
        if (l2rF0s4 instanceof da1) {
            da1 da1Var = (da1) l2rF0s4;
            return new vb1(((ol1) da1Var.LyrUgTu.AAWjF6fH).whjgU(), da1Var.wZgCypW);
        }
        if (l2rF0s4 instanceof ha1) {
            return cc1.f6rOkeW((ha1) l2rF0s4);
        }
        if (l2rF0s4 instanceof z91) {
            return al1.f6rOkeW((z91) l2rF0s4);
        }
        if (l2rF0s4 instanceof ma1) {
            ma1 ma1Var = (ma1) l2rF0s4;
            ol1 ol1Var = ma1Var.wZgCypW;
            MediaCodec_q20 q20Var = ma1Var.LyrUgTu;
            try {
                qb1.f6rOkeW();
                return new qb1(((ol1) q20Var.AAWjF6fH).whjgU(), ol1Var.whjgU(), qb1.f6rOkeW().getProvider());
            } catch (GeneralSecurityException unused) {
                return new vb1(2, ((ol1) q20Var.AAWjF6fH).whjgU(), ol1Var.whjgU());
            }
        }
        if (!(l2rF0s4 instanceof eb1)) {
            if (!(l2rF0s4 instanceof ab1)) {
                throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(l2rF0s4.getClass())));
            }
            ab1 ab1Var = (ab1) l2rF0s4;
            return new yb1(((ol1) ab1Var.LyrUgTu.AAWjF6fH).whjgU(), ab1Var.wZgCypW, ab1Var.yzolvGg.whjgU);
        }
        eb1 eb1Var = (eb1) l2rF0s4;
        ol1 ol1Var2 = eb1Var.wZgCypW;
        MediaCodec_q20 q20Var2 = eb1Var.LyrUgTu;
        try {
            qb1.f6rOkeW();
            return new ac1(((ol1) q20Var2.AAWjF6fH).whjgU(), ol1Var2.whjgU(), qb1.f6rOkeW().getProvider());
        } catch (GeneralSecurityException unused2) {
            return new vb1(3, ((ol1) q20Var2.AAWjF6fH).whjgU(), ol1Var2.whjgU());
        }
    }

    @Override // defpackage.ns0
    public void HFMOOd6dn(String str, JSONObject jSONObject) {
        if ("attest".equals(str)) {
            try {
                String string = jSONObject.getString("mechanism");
                String string2 = jSONObject.getString(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
                JSONObject jSONObject2 = jSONObject.getJSONObject("attestationArgs");
                ExecutorService executorService = vs0.f6rOkeW;
                try {
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        Object obj = jSONObject2.get(next);
                        if (obj instanceof String) {
                            hashMap.put(next, (String) obj);
                        }
                    }
                    hashMap.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, string2);
                    EffectDef_QiFiuoIc.ETXmI(js0.AAWjF6fH.ADIKda.getApplicationContext(), string, new yc0(hashMap));
                } catch (Exception e) {
                    throw new RuntimeException("Failed to parse JSON to Map", e);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.dn
    public void QVd7WzeM(Throwable th, String str, float f) {
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 27:
                return al1.f6rOkeW((z91) l2rF0s4);
            default:
                md1 md1Var = pa1.f6rOkeW;
                c91.f6rOkeW(((ra1) l2rF0s4).yzolvGg.f6rOkeW);
                throw null;
        }
    }

    @Override // defpackage.pc1
    public EffectDef_L2rF0s4 ezDzCv6(Graphics_VfGLH9F vfGLH9F) {
        f91 f91Var;
        hd1 hd1Var = ta1.f6rOkeW;
        if (!((String) vfGLH9F.AAWjF6fH).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            Analytics_hLre3N.wZgCypW("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            pm1 pm1Var = (pm1) vfGLH9F.QVd7WzeM;
            xm1 xm1Var = xm1.f6rOkeW;
            int i = jm1.f6rOkeW;
            nh1 wG8XtF2 = nh1.wG8XtF(pm1Var, xm1.whjgU);
            if (wG8XtF2.nccOKIk2y() != 0) {
                String valueOf = String.valueOf(wG8XtF2);
                StringBuilder sb = new StringBuilder(valueOf.length() + 49);
                sb.append("KmsAeadKey are only accepted with version 0, got ");
                sb.append(valueOf);
                throw new GeneralSecurityException(sb.toString());
            }
            String nccOKIk2y2 = wG8XtF2.efpUr().nccOKIk2y();
            g91 g91Var = (g91) vfGLH9F.yzolvGg;
            if (g91Var == g91.ul9uLJUM) {
                f91Var = f91.K9OlLG;
            } else {
                if (g91Var != g91.UgSSdblux) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
                }
                f91Var = f91.VqSO4Lt;
            }
            return ra1.nxY6Wnl(new sa1(nccOKIk2y2, f91Var), (Integer) vfGLH9F.LyrUgTu);
        } catch (pn1 e) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
        }
    }

    @Override // defpackage.SyYIMECNS
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public A0HM74MYr[] mo12f6rOkeW() {
        AtomicInteger atomicInteger = rs.YjE2wtb2;
        return new A0HM74MYr[]{new yuAHD(), new ATyKvngka(), new wWhYZlND(RqQtPn.HFMOOd6dn, 32, l51.yzolvGg)};
    }

    @Override // defpackage.ns0
    public String l844Z() {
        return "omidJsAttestationListener";
    }

    @Override // defpackage.CBP0K
    public int pCMOplmOO(Context context, boolean Ads_z) {
        return Ads_KmKHK.ul9uLJUM(context, Ads_z);
    }

    @Override // defpackage.CBP0K
    public int ul9uLJUM(Context context) {
        return Ads_KmKHK.f6rOkeW(context);
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public void mo5wZgCypW(Object obj) {
        int i;
        Ads_ha0 ha0Var = null;
        switch (this.ADIKda) {
            case 5:
                ((q10) obj).mGCpGuKJ();
                return;
            case 6:
                ((h10) obj).ezDzCv6();
                return;
            case 7:
                ((f20) obj).QVd7WzeM();
                return;
            case 8:
                ((d12) obj).ZcicS();
                return;
            case 9:
                ((d12) obj).i7GiwZz();
                return;
            case 10:
                UI_fh0 fh0Var = (UI_fh0) obj;
                synchronized (fh0Var) {
                    UI_vl0 vl0Var = fh0Var.AAWjF6fH;
                    if (vl0Var.ul9uLJUM()) {
                        vl0Var.ezDzCv6();
                        return;
                    }
                    b30 b30Var = vl0Var.AAWjF6fH;
                    m20 m20Var = vl0Var.pCMOplmOO;
                    synchronized (b30Var) {
                        i = b30Var.AAWjF6fH;
                    }
                    m20Var.A18VK(i);
                    return;
                }
            case 11:
                ((z20) obj).JDp16();
                return;
            case 12:
                ((r30) obj).whjgU();
                return;
            case 13:
                ((u30) obj).wG8XtF();
                return;
            case 14:
                ((c40) obj).jaf6vzc1U();
                return;
            case 15:
                x90 qLct9R1Ik2 = ((f80) obj).f6rOkeW.qLct9R1Ik();
                if (qLct9R1Ik2 != null) {
                    try {
                        ha0Var = qLct9R1Ik2.qLct9R1Ik();
                    } catch (RemoteException unused) {
                    }
                }
                if (ha0Var == null) {
                    return;
                }
                try {
                    ha0Var.HFMOOd6dn();
                    return;
                } catch (RemoteException unused2) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    return;
                }
            case 16:
                x90 qLct9R1Ik3 = ((f80) obj).f6rOkeW.qLct9R1Ik();
                if (qLct9R1Ik3 != null) {
                    try {
                        ha0Var = qLct9R1Ik3.qLct9R1Ik();
                    } catch (RemoteException unused3) {
                    }
                }
                if (ha0Var == null) {
                    return;
                }
                try {
                    ha0Var.l844Z();
                    return;
                } catch (RemoteException unused4) {
                    int i3 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    return;
                }
            case 17:
            case 18:
            case 19:
            default:
                ((d12) obj).ubMtR();
                return;
            case 20:
                ((m9) obj).wZgCypW();
                return;
        }
    }

    @Override // defpackage.ns0
    public void whjgU() {
    }

    public void yzolvGg(String str) {
        Log.isLoggable("PlayCore", 5);
    }

    public /* synthetic */ MLInfer_cn(int i, byte Ads_b) {
        this.ADIKda = i;
    }

    public MLInfer_cn(int i) {
        this.ADIKda = 25;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        return -1;
    }

    @Override // defpackage.qo0
    public /* synthetic */ Object wZgCypW(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        s90.f6rOkeW("Ad request signals:");
        s90.f6rOkeW(jSONObject.toString(2));
        return jSONObject;
    }
}
