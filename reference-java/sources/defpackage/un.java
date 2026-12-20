package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.os.StrictMode;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class un implements h30, HdeySEA1b, cj, wy, zl0, m32, y71, zMWLs, t21, w81, od1, id1 {
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ un AAWjF6fH = new un(4);
    public static final /* synthetic */ un QVd7WzeM = new un(5);
    public static final /* synthetic */ un ETXmI = new un(6);
    public static final /* synthetic */ un yzolvGg = new un(7);
    public static final /* synthetic */ un LyrUgTu = new un(8);
    public static final /* synthetic */ un wZgCypW = new un(9);
    public static final /* synthetic */ un K9OlLG = new un(10);
    public static final /* synthetic */ un VqSO4Lt = new un(11);
    public static final /* synthetic */ un qLct9R1Ik = new un(12);
    public static final /* synthetic */ un rj2oTU = new un(13);
    public static final /* synthetic */ un rGxYDgGQl = new un(14);
    public static final /* synthetic */ un O6GpiiET = new un(15);
    public static final /* synthetic */ un v1apS = new un(18);
    public static final /* synthetic */ un LjzdkTaiR = new un(19);
    public static final /* synthetic */ un kYyJL6z = new un(20);
    public static final /* synthetic */ un u7AVZt5 = new un(23);
    public static final /* synthetic */ un nccOKIk2y = new un(27);
    public static final /* synthetic */ un efpUr = new un(28);
    public static final /* synthetic */ un wG8XtF = new un(29);

    public /* synthetic */ un(int i) {
        this.ADIKda = i;
    }

    public static final UI_zs pCMOplmOO(final Context context, final C9ZOf8Kr8 c9ZOf8Kr8, final String str, final boolean Ads_z, final boolean z2, final UI_c6 c6Var, final jd jdVar, final vQk05GH vqk05gh, final gUgBW1mY gugbw1my, final MediaCodec_y40 y40Var, final ja jaVar, final zm0 zm0Var, final bn0 bn0Var, final Graphics_he0 he0Var, final UI_nn0 nn0Var, final da0 da0Var) {
        PoseTrack_tc.f6rOkeW(context);
        try {
            t21 t21Var = new t21() { // from class: gt
                @Override // defpackage.t21
                /* renamed from: f6rOkeW */
                public final Object mo308f6rOkeW() {
                    C9ZOf8Kr8 c9ZOf8Kr82 = c9ZOf8Kr8;
                    String str2 = str;
                    boolean z3 = Ads_z;
                    boolean Ads_z4 = z2;
                    Graphics_he0 he0Var2 = he0Var;
                    da0 da0Var2 = da0Var;
                    cy1 cy1Var = gugbw1my;
                    MediaCodec_y40 y40Var2 = y40Var;
                    ja jaVar2 = jaVar;
                    zm0 zm0Var2 = zm0Var;
                    bn0 bn0Var2 = bn0Var;
                    UI_nn0 nn0Var2 = nn0Var;
                    UI_c6 c6Var2 = c6Var;
                    jd jdVar2 = jdVar;
                    vQk05GH vqk05gh2 = vqk05gh;
                    Context context2 = context;
                    try {
                        TrafficStats.setThreadStatsTag(264);
                        int i = Graphics_st.nATouEU;
                        gu guVar = new gu(context2);
                        guVar.setBaseContext(context2);
                        UI_lt ltVar = new UI_lt(new Graphics_st(guVar, c9ZOf8Kr82, str2, z3, c6Var2, jdVar2, vqk05gh2, cy1Var, y40Var2, jaVar2, zm0Var2, bn0Var2, nn0Var2), da0Var2);
                        h32.YjE2wtb2.UgSSdblux.getClass();
                        ltVar.setWebViewClient(new Graphics_xt(ltVar, jaVar2, Ads_z4, new nl(ltVar, ltVar.tGbU5au(), new lc(ltVar.getContext(), 0)), he0Var2));
                        ltVar.setWebChromeClient(new UI_ys(ltVar));
                        return ltVar;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                Object mo308f6rOkeW = t21Var.mo308f6rOkeW();
                StrictMode.setThreadPolicy(threadPolicy);
                return (UI_zs) mo308f6rOkeW;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (Throwable th2) {
            throw new ht("Webview initialization failed.", th2);
        }
    }

    @Override // defpackage.zMWLs
    public /* synthetic */ Object HFMOOd6dn(w42 w42Var) {
        return new Boolean(w42Var.AAWjF6fH());
    }

    @Override // defpackage.od1, defpackage.rc1
    public Object UgSSdblux(EffectDef_L2rF0s4 l2rF0s4) {
        switch (this.ADIKda) {
            case 27:
                da1 da1Var = (da1) l2rF0s4;
                da1Var.getClass();
                return new vb1(((ol1) da1Var.LyrUgTu.AAWjF6fH).whjgU(), da1Var.wZgCypW);
            default:
                tc1 tc1Var = qa1.f6rOkeW;
                c91.f6rOkeW(((ua1) l2rF0s4).yzolvGg.whjgU);
                throw null;
        }
    }

    @Override // defpackage.HdeySEA1b
    public Object apply(Object obj) {
        return ((gv1) obj).whjgU();
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        s90.f6rOkeW("Notification Ads_of cache hit failed.");
    }

    @Override // defpackage.w81
    public Object ezDzCv6(WorkMgr_kKz4q kkz4q, Class cls) {
        if (cls == v81.class) {
            return cls.cast(EffectDef_FnJjO.LjzdkTaiR(kkz4q, MLInfer_cn.efpUr));
        }
        Analytics_BvM6dqV.QVd7WzeM("AeadConfigurationV1 can only create AEADs");
        return null;
    }

    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    public /* synthetic */ Object mo308f6rOkeW() {
        switch (this.ADIKda) {
            case 24:
                return -1;
            default:
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
        }
    }

    @Override // defpackage.id1
    public Net_M1A8Hm7 l844Z(e91 e91Var) {
        sa1 sa1Var = (sa1) e91Var;
        hd1 hd1Var = ta1.f6rOkeW;
        g91 f6rOkeW = ta1.f6rOkeW(sa1Var.whjgU);
        oh1 wG8XtF2 = ph1.wG8XtF();
        String str = sa1Var.f6rOkeW;
        wG8XtF2.whjgU();
        ((ph1) wG8XtF2.AAWjF6fH).wDcZsq(str);
        return Net_M1A8Hm7.ezDzCv6("type.googleapis.com/google.crypto.tink.KmsAeadKey", f6rOkeW, ((ph1) wG8XtF2.ezDzCv6()).f6rOkeW());
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        s90.f6rOkeW("Notification Ads_of cache hit successful.");
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        oTeQW oteqw = yy.whjgU;
        PoseTrack_WFQv2VwP.wG8XtF(oteqw);
        return new m90(oteqw);
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public void mo5wZgCypW(Object obj) {
        int i;
        switch (this.ADIKda) {
            case 4:
                ((HgJy4y4c) obj).qKXwb9();
                return;
            case 5:
                ((h10) obj).efpUr();
                return;
            case 6:
                ((h10) obj).DeqBrqJkz();
                return;
            case 7:
                ((d12) obj).LJVHr();
                return;
            case 8:
                ((d12) obj).ubMtR();
                return;
            case 9:
                ((d12) obj).njk9p();
                return;
            case 10:
                UI_fh0 fh0Var = (UI_fh0) obj;
                synchronized (fh0Var) {
                    try {
                        if (!fh0Var.AAWjF6fH.ul9uLJUM()) {
                            UI_vl0 vl0Var = fh0Var.AAWjF6fH;
                            b30 b30Var = vl0Var.AAWjF6fH;
                            m20 m20Var = vl0Var.pCMOplmOO;
                            synchronized (b30Var) {
                                i = b30Var.ADIKda;
                            }
                            m20Var.zPZt4ZDH(i);
                            return;
                        }
                        ln0 ln0Var = fh0Var.LyrUgTu;
                        c12 c12Var = ln0Var.whjgU;
                        UI_yx yxVar = fh0Var.VqSO4Lt;
                        if (yxVar != null && ln0Var.VqSO4Lt) {
                            c12Var = EffectDef_b7ZaW2Sr.yzolvGg(fh0Var.ADIKda, Collections.singletonList(yxVar.wZgCypW));
                        }
                        synchronized (fh0Var) {
                            ln0 ln0Var2 = fh0Var.LyrUgTu;
                            ln0Var2.whjgU = c12Var;
                            ln0Var2.VqSO4Lt = fh0Var.yzolvGg.v1apS;
                            ln0Var.K9OlLG = true;
                            try {
                                fh0Var.kwUGX(ln0Var.f6rOkeW);
                            } catch (RemoteException unused) {
                                int i2 = s90.whjgU;
                                s90.HFMOOd6dn("Failed to refresh the banner ad.");
                            }
                            fh0Var.LyrUgTu.K9OlLG = false;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
            case 11:
                ((e30) obj).JDp16();
                return;
            case 12:
                ((r30) obj).ezDzCv6();
                return;
            case 13:
                ((u30) obj).wZgCypW();
                return;
            case 14:
                e40 e40Var = (e40) obj;
                if (e40Var.ul9uLJUM) {
                    return;
                }
                e40Var.whjgU.f6rOkeW(e40Var.f6rOkeW, e40Var.ezDzCv6);
                e40Var.ul9uLJUM = true;
                return;
            case 15:
                ((f80) obj).f6rOkeW();
                return;
            default:
                ((yc) obj).wZgCypW();
                return;
        }
    }

    @Override // defpackage.cj
    public /* synthetic */ Object whjgU(JSONObject jSONObject) {
        return new qn(jSONObject);
    }

    @Override // defpackage.wy
    public /* synthetic */ x90 f6rOkeW() {
        return null;
    }
}
