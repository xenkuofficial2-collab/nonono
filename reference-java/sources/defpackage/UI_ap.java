package defpackage;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class UI_ap implements SyYIMECNS, y71, h30, ioOCTPw, zl0, w81, od1, rc1 {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ UI_ap AAWjF6fH = new UI_ap(2);
    public static final /* synthetic */ UI_ap QVd7WzeM = new UI_ap(4);
    public static final /* synthetic */ UI_ap ETXmI = new UI_ap(5);
    public static final /* synthetic */ UI_ap yzolvGg = new UI_ap(6);
    public static final /* synthetic */ UI_ap LyrUgTu = new UI_ap(7);
    public static final /* synthetic */ UI_ap wZgCypW = new UI_ap(8);
    public static final /* synthetic */ UI_ap K9OlLG = new UI_ap(9);
    public static final /* synthetic */ UI_ap VqSO4Lt = new UI_ap(10);
    public static final /* synthetic */ UI_ap qLct9R1Ik = new UI_ap(12);
    public static final /* synthetic */ UI_ap rj2oTU = new UI_ap(13);
    public static final /* synthetic */ UI_ap rGxYDgGQl = new UI_ap(14);
    public static final /* synthetic */ UI_ap O6GpiiET = new UI_ap(15);
    public static final /* synthetic */ UI_ap v1apS = new UI_ap(17);
    public static final /* synthetic */ UI_ap LjzdkTaiR = new UI_ap(19);
    public static final /* synthetic */ UI_ap kYyJL6z = new UI_ap(20);
    public static final /* synthetic */ UI_ap u7AVZt5 = new UI_ap(21);
    public static final /* synthetic */ UI_ap nccOKIk2y = new UI_ap(22);
    public static final /* synthetic */ UI_ap efpUr = new UI_ap(26);
    public static final /* synthetic */ UI_ap wG8XtF = new UI_ap(27);
    public static final /* synthetic */ UI_ap YjE2wtb2 = new UI_ap(28);
    public static final /* synthetic */ UI_ap wDcZsq = new UI_ap(29);

    public /* synthetic */ UI_ap(int i) {
        this.ADIKda = i;
    }

    public static void AAWjF6fH(MLInfer_pr0 pr0Var, View view) {
        VqSO4Lt(new UI_ut(pr0Var, 14, view));
    }

    public static vr0 ETXmI(String str) {
        return "native".equals(str) ? vr0.NATIVE : "javascript".equals(str) ? vr0.JAVASCRIPT : vr0.NONE;
    }

    public static String HFMOOd6dn() {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue()) {
            return "a.1.6.9-google_20260729";
        }
        return null;
    }

    public static final Object K9OlLG(je0 je0Var) {
        try {
            return je0Var.f6rOkeW();
        } catch (RuntimeException e) {
            h32.YjE2wtb2.pCMOplmOO.l844Z("omid exception", e);
            return null;
        }
    }

    public static rr0 LyrUgTu(String str) {
        int hashCode = str.hashCode();
        if (hashCode == -382745961) {
            if (str.equals("htmlDisplay")) {
                return rr0.HTML_DISPLAY;
            }
            return null;
        }
        if (hashCode == 112202875) {
            if (str.equals("video")) {
                return rr0.VIDEO;
            }
            return null;
        }
        if (hashCode == 714893483 && str.equals("nativeDisplay")) {
            return rr0.NATIVE_DISPLAY;
        }
        return null;
    }

    public static final le0 QVd7WzeM(int i, int i2, WebView webView, String str, String str2, String str3) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue() && Timeline_xc1.pCMOplmOO.AAWjF6fH) {
            return (le0) K9OlLG(new h3kLAdYFg(i2, i, webView, str, str2, str3));
        }
        return null;
    }

    public static final void VqSO4Lt(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            h32.YjE2wtb2.pCMOplmOO.l844Z("omid exception", e);
        }
    }

    public static void pCMOplmOO(MLInfer_pr0 pr0Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue() && Timeline_xc1.pCMOplmOO.AAWjF6fH) {
            VqSO4Lt(new ie0(pr0Var, 0));
        }
    }

    public static boolean ul9uLJUM(Context context) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue()) {
            Boolean bool = (Boolean) K9OlLG(new xPgZWIjS(context, 5));
            return bool != null && bool.booleanValue();
        }
        int i = s90.whjgU;
        s90.HFMOOd6dn("Omid flag Net_is disabled");
        return false;
    }

    public static tr0 yzolvGg(String str) {
        int hashCode = str.hashCode();
        if (hashCode != -1104128070) {
            if (hashCode != 1318088141) {
                if (hashCode == 1988248512 && str.equals("onePixel")) {
                    return tr0.ONE_PIXEL;
                }
            } else if (str.equals("definedByJavascript")) {
                return tr0.DEFINED_BY_JAVASCRIPT;
            }
        } else if (str.equals("beginToRender")) {
            return tr0.BEGIN_TO_RENDER;
        }
        return tr0.UNSPECIFIED;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Graphics_VfGLH9F UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        g91 g91Var;
        switch (this.ADIKda) {
            case 28:
                ra1 ra1Var = (ra1) l2rF0s4;
                hd1 hd1Var = ta1.f6rOkeW;
                mh1 YjE2wtb22 = nh1.YjE2wtb2();
                oh1 wG8XtF2 = ph1.wG8XtF();
                String str = ra1Var.yzolvGg.f6rOkeW;
                wG8XtF2.whjgU();
                ((ph1) wG8XtF2.AAWjF6fH).wDcZsq(str);
                ph1 ph1Var = (ph1) wG8XtF2.ezDzCv6();
                YjE2wtb22.whjgU();
                ((nh1) YjE2wtb22.AAWjF6fH).wDcZsq(ph1Var);
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((nh1) YjE2wtb22.ezDzCv6()).f6rOkeW(), f91.wZgCypW, ta1.f6rOkeW(ra1Var.yzolvGg.whjgU), ra1Var.wZgCypW);
            default:
                ua1 ua1Var = (ua1) l2rF0s4;
                hd1 hd1Var2 = ya1.f6rOkeW;
                qh1 YjE2wtb23 = rh1.YjE2wtb2();
                vh1 f6rOkeW = ya1.f6rOkeW(ua1Var.yzolvGg);
                YjE2wtb23.whjgU();
                ((rh1) YjE2wtb23.AAWjF6fH).wDcZsq(f6rOkeW);
                nm1 f6rOkeW2 = ((rh1) YjE2wtb23.ezDzCv6()).f6rOkeW();
                f91 f91Var = f91.wZgCypW;
                w91 w91Var = ua1Var.yzolvGg.f6rOkeW;
                if (w91.K9OlLG == w91Var) {
                    g91Var = g91.ul9uLJUM;
                } else {
                    if (w91.VqSO4Lt != w91Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(w91Var)));
                    }
                    g91Var = g91.UgSSdblux;
                }
                return Graphics_VfGLH9F.qLct9R1Ik("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", f6rOkeW2, f91Var, g91Var, ua1Var.wZgCypW);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
    }

    @Override // defpackage.w81
    public Object ezDzCv6(WorkMgr_kKz4q kkz4q, Class cls) {
        qd1 qd1Var = (qd1) cd1.whjgU.f6rOkeW.get();
        HashMap hashMap = qd1Var.whjgU;
        if (!hashMap.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
        }
        sd1 sd1Var = (sd1) hashMap.get(cls);
        return sd1Var.whjgU(kkz4q, new v01(qd1Var, 28, sd1Var));
    }

    @Override // defpackage.SyYIMECNS
    /* renamed from: f6rOkeW */
    public /* synthetic */ A0HM74MYr[] mo12f6rOkeW() {
        AtomicInteger atomicInteger = rs.YjE2wtb2;
        return new A0HM74MYr[]{new yuAHD(), new ATyKvngka()};
    }

    @Override // defpackage.ioOCTPw
    public /* synthetic */ void l844Z(to toVar) {
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        ((xy) obj).yzolvGg();
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 4:
                ((o10) obj).ul9uLJUM(PoseTrack_qaKvrPKX.BeCsUfuE(11, null, null));
                break;
            case 5:
                ((h10) obj).whjgU();
                break;
            case 6:
                ((zX5Xkbz) obj).wZgCypW();
                break;
            case 7:
                ((d12) obj).WAs82OgJ();
                break;
            case 8:
                ((d12) obj).ofb4fG();
                break;
            case 9:
                ((k20) obj).ADIKda();
                break;
            case 10:
                ((z20) obj).wZgCypW();
                break;
            case 11:
                ((r30) obj).lfEweIeJ("MalformedJson");
                break;
            case 12:
                ((s30) obj).HFMOOd6dn();
                break;
            case 13:
                ((c40) obj).vm8bbaTX();
                break;
            case 14:
                ((lh) obj).wZgCypW();
                break;
            case 15:
                ((f80) obj).f6rOkeW();
                break;
            case 16:
            case 17:
            case 18:
            default:
                ((zX5Xkbz) obj).wZgCypW();
                break;
            case 19:
                ((m9) obj).AAWjF6fH();
                break;
            case 20:
                ((ar0) obj).f6rOkeW();
                break;
            case 21:
                ((d12) obj).ZcicS();
                break;
        }
    }

    public C9ZOf8Kr8 whjgU(Context context, CBP0K cbp0k) {
        C9ZOf8Kr8 c9ZOf8Kr8 = new C9ZOf8Kr8();
        c9ZOf8Kr8.f6rOkeW = 0;
        c9ZOf8Kr8.whjgU = 0;
        c9ZOf8Kr8.ezDzCv6 = 0;
        int pCMOplmOO = cbp0k.pCMOplmOO(context, true);
        c9ZOf8Kr8.whjgU = pCMOplmOO;
        if (pCMOplmOO != 0) {
            c9ZOf8Kr8.ezDzCv6 = 1;
            return c9ZOf8Kr8;
        }
        int ul9uLJUM = cbp0k.ul9uLJUM(context);
        c9ZOf8Kr8.f6rOkeW = ul9uLJUM;
        if (ul9uLJUM != 0) {
            c9ZOf8Kr8.ezDzCv6 = -1;
        }
        return c9ZOf8Kr8;
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 26:
                return el1.f6rOkeW((r91) l2rF0s4);
            default:
                ma1 ma1Var = (ma1) l2rF0s4;
                md1 md1Var = na1.f6rOkeW;
                try {
                    qb1.f6rOkeW();
                    return new qb1(((ol1) ma1Var.LyrUgTu.AAWjF6fH).whjgU(), ma1Var.wZgCypW.whjgU(), qb1.f6rOkeW().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new vb1(2, ((ol1) ma1Var.LyrUgTu.AAWjF6fH).whjgU(), ma1Var.wZgCypW.whjgU());
                }
        }
    }
}
