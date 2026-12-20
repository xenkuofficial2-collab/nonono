package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class to implements qq, h30, y71, ioOCTPw, dj, zl0, f5, s21, od1, gd1 {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ to AAWjF6fH = new to(4);
    public static final /* synthetic */ to QVd7WzeM = new to(5);
    public static final /* synthetic */ to ETXmI = new to(6);
    public static final /* synthetic */ to yzolvGg = new to(7);
    public static final /* synthetic */ to LyrUgTu = new to(8);
    public static final /* synthetic */ to wZgCypW = new to(9);
    public static final /* synthetic */ to K9OlLG = new to(10);
    public static final /* synthetic */ to VqSO4Lt = new to(11);
    public static final /* synthetic */ to qLct9R1Ik = new to(12);
    public static final /* synthetic */ to rj2oTU = new to(13);
    public static final /* synthetic */ to rGxYDgGQl = new to(14);
    public static final /* synthetic */ to O6GpiiET = new to(15);
    public static final /* synthetic */ to v1apS = new to(17);
    public static final /* synthetic */ to LjzdkTaiR = new to(19);
    public static final /* synthetic */ to kYyJL6z = new to(20);
    public static final /* synthetic */ to u7AVZt5 = new to(21);
    public static final /* synthetic */ to nccOKIk2y = new to(22);
    public static final /* synthetic */ to efpUr = new to(26);
    public static final /* synthetic */ to wG8XtF = new to(27);
    public static final /* synthetic */ to YjE2wtb2 = new to(28);
    public static final /* synthetic */ to wDcZsq = new to(29);

    public /* synthetic */ to(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.s21
    public Iterator QVd7WzeM(JFQRMx jFQRMx, CharSequence charSequence) {
        return new q21(jFQRMx, charSequence);
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 26:
                vc1 vc1Var = (vc1) l2rF0s4;
                Graphics_VfGLH9F vfGLH9F = vc1Var.yzolvGg;
                Object obj = vfGLH9F.ETXmI;
                return new vb1((v81) nc1.ul9uLJUM.whjgU(v81.class, (String) vfGLH9F.AAWjF6fH).f6rOkeW((pm1) vfGLH9F.QVd7WzeM), EffectDef_sTjtLM2WD.jFnKp((g91) vfGLH9F.yzolvGg, (Integer) vc1Var.yzolvGg.LyrUgTu).whjgU());
            default:
                return cc1.f6rOkeW((ha1) l2rF0s4);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
    }

    @Override // defpackage.qq
    /* renamed from: f6rOkeW */
    public void mo4f6rOkeW() {
    }

    @Override // defpackage.ioOCTPw
    public /* synthetic */ void l844Z(to toVar) {
    }

    @Override // defpackage.dj
    public JSONObject rGxYDgGQl(Object obj) {
        jd0 jd0Var = (jd0) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.s9nJrm)).booleanValue()) {
            qn qnVar = jd0Var.ezDzCv6;
            jSONObject2.put("ad_request_url", qnVar.UgSSdblux);
            jSONObject2.put("ad_request_post_body", qnVar.ezDzCv6);
        }
        qn qnVar2 = jd0Var.ezDzCv6;
        jSONObject2.put("base_url", qnVar2.whjgU);
        jSONObject2.put("signals", jd0Var.whjgU);
        nd0 nd0Var = jd0Var.f6rOkeW;
        jSONObject3.put("body", nd0Var.ezDzCv6);
        jSONObject3.put("headers", Ads_k3.HFMOOd6dn.f6rOkeW.QVd7WzeM(nd0Var.whjgU));
        jSONObject3.put("response_code", nd0Var.f6rOkeW);
        jSONObject3.put("latency", nd0Var.ul9uLJUM);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", qnVar2.pCMOplmOO);
        return jSONObject;
    }

    @Override // defpackage.gd1
    public e91 ul9uLJUM(Net_M1A8Hm7 m1A8Hm7) {
        f91 f91Var;
        switch (this.ADIKda) {
            case 28:
                hd1 hd1Var = ta1.f6rOkeW;
                String str = (String) m1A8Hm7.QVd7WzeM;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
                    return null;
                }
                try {
                    pm1 pm1Var = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i = jm1.f6rOkeW;
                    String nccOKIk2y2 = ph1.efpUr(pm1Var, xm1.whjgU).nccOKIk2y();
                    g91 g91Var = (g91) m1A8Hm7.ETXmI;
                    if (g91Var == g91.ul9uLJUM) {
                        f91Var = f91.K9OlLG;
                    } else {
                        if (g91Var != g91.UgSSdblux) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(g91Var.whjgU));
                        }
                        f91Var = f91.VqSO4Lt;
                    }
                    return new sa1(nccOKIk2y2, f91Var);
                } catch (pn1 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                }
            default:
                hd1 hd1Var2 = ya1.f6rOkeW;
                String str2 = (String) m1A8Hm7.QVd7WzeM;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    Analytics_hLre3N.wZgCypW("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(str2)));
                    return null;
                }
                try {
                    pm1 pm1Var2 = (pm1) m1A8Hm7.AAWjF6fH;
                    xm1 xm1Var2 = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    return ya1.whjgU(vh1.wG8XtF(pm1Var2, xm1.whjgU), (g91) m1A8Hm7.ETXmI);
                } catch (pn1 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
                }
        }
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 4:
                ((k10) obj).whjgU();
                break;
            case 5:
                ((h10) obj).rDKpR1();
                break;
            case 6:
                ((y10) obj).l844Z();
                break;
            case 7:
                ((d12) obj).oi1me3gJ();
                break;
            case 8:
                ((d12) obj).owLafKR();
                break;
            case 9:
                ((d12) obj).HFMOOd6dn();
                break;
            case 10:
                ((w20) obj).wZgCypW();
                break;
            case 11:
                ((g30) obj).wZgCypW();
                break;
            case 12:
                ((s30) obj).l844Z();
                break;
            case 13:
                ((x30) obj).AAWjF6fH();
                break;
            case 14:
                ((lh) obj).rDKpR1();
                break;
            case 15:
                ((f80) obj).getClass();
                break;
            case 16:
            case 17:
            case 18:
            default:
                ((mo) obj).ADIKda();
                break;
            case 19:
                ((m9) obj).whjgU();
                break;
            case 20:
                ((yv) obj).rDKpR1();
                break;
            case 21:
                ((f20) obj).QVd7WzeM();
                break;
        }
    }

    @Override // defpackage.f5
    public Object whjgU(IBinder iBinder) {
        int i = w4.AAWjF6fH;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHpoaService");
        return queryLocalInterface instanceof am ? (am) queryLocalInterface : new nAvv74nk(iBinder, "com.google.android.play.core.hsdp.protocol.IHpoaService", 2);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl, reason: collision with other method in class */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        ((UI_zs) obj).destroy();
    }
}
