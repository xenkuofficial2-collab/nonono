package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.alluka.keyflawx.ui.MoveStyleManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import com.alluka.keyflawx.ui.TransformMovePanelCompose;
import java.Ads_io.IOException;
import java.Ads_io.StringReader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_WFQv2VwP {
    public static PKZt48 f6rOkeW;

    public static final Object AAWjF6fH(w42 w42Var, I5G0Y i5g0y) {
        if (!w42Var.ADIKda()) {
            PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(i5g0y));
            fphcpxco.rj2oTU();
            w42Var.whjgU.HFMOOd6dn(new y41(YX9p0MOML.AAWjF6fH, new GLRender_qv0(fphcpxco)));
            w42Var.VqSO4Lt();
            return fphcpxco.VqSO4Lt();
        }
        Exception HFMOOd6dn = w42Var.HFMOOd6dn();
        if (HFMOOd6dn != null) {
            throw HFMOOd6dn;
        }
        if (!w42Var.ul9uLJUM) {
            return w42Var.pCMOplmOO();
        }
        throw new CancellationException("Task " + w42Var + " was cancelled normally.");
    }

    public static final boolean ADIKda(long j) {
        return !Lk9JHt1hY.f6rOkeW(j, 9223372034707292159L);
    }

    public static boolean BeCsUfuE(String str) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        Nz1TwXGk("No EGL display.", !eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        Nz1TwXGk("Error in eglInitialize.", EGL14.eglInitialize(eglGetDisplay, new int[1], 0, new int[1], 0));
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            String eglQueryString = EGL14.eglQueryString(eglGetDisplay, 12373);
            return eglQueryString != null && eglQueryString.contains(str);
        }
        throw new j80("Error in getDefaultEglDisplay, error code: 0x".concat(String.valueOf(Integer.toHexString(eglGetError))), h41.VqSO4Lt(Integer.valueOf(eglGetError)));
    }

    public static final QM13DLl5f ETXmI(ve0l8Zy8R ve0l8zy8r) {
        dLG4I dlg4i;
        ArrayList arrayList = new ArrayList();
        Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(cSlMYE7u.f6rOkeW);
        if (HFMOOd6dn == null) {
            HFMOOd6dn = null;
        }
        mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn;
        if (mvn6m5 == null || (dlg4i = (dLG4I) mvn6m5.whjgU) == null || !((Boolean) dlg4i.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (QM13DLl5f) arrayList.get(0);
    }

    public static final keVpa HFMOOd6dn(final List list, final boolean Ads_z, clnTCv2M clntcv2m, final List list2, boolean z2, boolean z3, boolean Ads_z4, OeH2scV0n oeH2scV0n, dLG4I dlg4i, int i, bcOBOeMNL bcoboemnl, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, final boolean z5, final dLG4I dlg4i2, final dLG4I dlg4i3, final PiPCnBQ piPCnBQ) {
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        final int i2 = 1;
        if (list.contains(piPCnBQ)) {
            yzolvGg.add(new NEY1uf(Ads_z ? clntcv2m.c2PS2zw() : clntcv2m.TPBS1O(), true, new e1Xlh(4, oeH2scV0n)));
            if (!Ads_z) {
                yzolvGg.add(new NEY1uf(clntcv2m.xSiwlC(), true, new wZ5b4S(dlg4i, list, i, bcoboemnl, 2)));
            }
        } else if (list2.contains(piPCnBQ) && z2) {
            yzolvGg.add(new NEY1uf(z3 ? clntcv2m.c2PS2zw() : clntcv2m.TPBS1O(), true, new e1Xlh(5, oeH2scV0n2)));
        } else if (piPCnBQ == PiPCnBQ.SCALE_X || piPCnBQ == PiPCnBQ.SCALE_Y) {
            yzolvGg.add(new NEY1uf(Ads_z4 ? clntcv2m.il98Vj() : clntcv2m.siofMb7(), true, new e1Xlh(6, oeH2scV0n3)));
        }
        yzolvGg.add(new NEY1uf(clntcv2m.EcTE43QjJ(), true, new OeH2scV0n() { // from class: M7teA
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                List list3 = list;
                PiPCnBQ piPCnBQ2 = piPCnBQ;
                if (!list3.contains(piPCnBQ2) || Ads_z) {
                    list3 = list2;
                    if (!list3.contains(piPCnBQ2) || !z5) {
                        list3 = Timeline_xc1.LjzdkTaiR(piPCnBQ2);
                    }
                }
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    dlg4i2.invoke((PiPCnBQ) it.next());
                }
                return RHta768t.f6rOkeW;
            }
        }));
        final int i3 = 0;
        yzolvGg.add(new NEY1uf(clntcv2m.qOF2OzAL(), true, new OeH2scV0n() { // from class: AGHdSArSn
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i4 = i3;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                PiPCnBQ piPCnBQ2 = piPCnBQ;
                dLG4I dlg4i4 = dlg4i3;
                switch (i4) {
                    case 0:
                        dlg4i4.invoke(piPCnBQ2);
                        break;
                    default:
                        tDnLZ.f6rOkeW.setValue(Boolean.TRUE);
                        dlg4i4.invoke(piPCnBQ2);
                        break;
                }
                return rHta768t;
            }
        }));
        yzolvGg.add(new NEY1uf(clntcv2m.aAzyXjY(), true, new OeH2scV0n() { // from class: AGHdSArSn
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i4 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                PiPCnBQ piPCnBQ2 = piPCnBQ;
                dLG4I dlg4i4 = dlg4i3;
                switch (i4) {
                    case 0:
                        dlg4i4.invoke(piPCnBQ2);
                        break;
                    default:
                        tDnLZ.f6rOkeW.setValue(Boolean.TRUE);
                        dlg4i4.invoke(piPCnBQ2);
                        break;
                }
                return rHta768t;
            }
        }));
        return Timeline_xc1.AAWjF6fH(yzolvGg);
    }

    public static double IexGxNR(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | (65280 & (r0[2] << 8))) | (r0[3] & 255)) / 1.073741824E9d;
    }

    public static sl1 JDp16(String str) {
        try {
            return Graphics_lc1.wG8XtF(new fm1(new StringReader(str)));
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    public static final p8Co9j K9OlLG(List list, float[] fArr) {
        return ((p8Co9j) list.get(0)).HFMOOd6dn(fArr[0]).UgSSdblux(((p8Co9j) list.get(1)).HFMOOd6dn(fArr[1])).UgSSdblux(((p8Co9j) list.get(2)).HFMOOd6dn(fArr[2])).l844Z();
    }

    public static final double[] LjzdkTaiR(p8Co9j p8co9j) {
        return new double[]{p8co9j.f6rOkeW, p8co9j.whjgU, p8co9j.ezDzCv6};
    }

    public static final GXIrryl0 LyrUgTu(b8EGQqp b8egqqp, p8Co9j p8co9j, long j, p8Co9j p8co9j2) {
        GXIrryl0 whjgU = b8egqqp.whjgU(p8co9j.UgSSdblux(p8co9j2.HFMOOd6dn(1.0f)));
        GXIrryl0 whjgU2 = b8egqqp.whjgU(p8co9j.ul9uLJUM(p8co9j2.HFMOOd6dn(1.0f)));
        if (whjgU != null && whjgU2 != null) {
            return new GXIrryl0(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(whjgU.f6rOkeW, whjgU2.f6rOkeW), 2.0f));
        }
        if (whjgU != null) {
            return new GXIrryl0(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(whjgU.f6rOkeW, j), 1.0f));
        }
        if (whjgU2 != null) {
            return new GXIrryl0(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(j, whjgU2.f6rOkeW), 1.0f));
        }
        return null;
    }

    public static void Nz1TwXGk(String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        d41 d41Var = h41.AAWjF6fH;
        throw new j80(str, l51.yzolvGg);
    }

    public static final void O6GpiiET(Spannable spannable, A92Mc a92Mc, int i, int i2) {
        if (a92Mc != null) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(a92Mc, 10));
            Iterator it = a92Mc.ADIKda.iterator();
            while (it.hasNext()) {
                arrayList.add(((eW4MH2i) it.next()).f6rOkeW);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s1O9w6Ua QVd7WzeM(Gs0LuPN gs0LuPN) {
        String str;
        int length;
        int i;
        GaJFt2E gaJFt2E;
        float ETXmI;
        int length2;
        int i2;
        float f;
        Zp39t zp39t;
        dJBiaVVI djbiavvi;
        int length3;
        int i3;
        dJBiaVVI djbiavvi2;
        dJBiaVVI djbiavvi3;
        float ETXmI2;
        int length4;
        int i4;
        dwPVNkpZ3 dwpvnkpz3;
        Gs0LuPN wZgCypW;
        L5V0TO3 l5v0to3;
        XIAeQ xIAeQ;
        XIAeQ xIAeQ2;
        int i5;
        String rj2oTU = gs0LuPN.rj2oTU("id", "");
        String str2 = rj2oTU.length() > 0 ? rj2oTU : null;
        if (str2 == null) {
            return null;
        }
        String rj2oTU2 = gs0LuPN.rj2oTU("name", "");
        if (gs0LuPN.f6rOkeW.containsKey("fontFamily")) {
            String rj2oTU3 = gs0LuPN.rj2oTU("fontFamily", "");
            if (rj2oTU3.length() > 0) {
                str = rj2oTU3;
                BigI2PrZs bigI2PrZs = gchGcLaB.Companion;
                int yzolvGg = gs0LuPN.yzolvGg(400, "fontWeight");
                bigI2PrZs.getClass();
                gchGcLaB f6rOkeW2 = BigI2PrZs.f6rOkeW(yzolvGg);
                String rj2oTU4 = gs0LuPN.rj2oTU("fontStyle", "");
                GaJFt2E gaJFt2E2 = GaJFt2E.NORMAL;
                GaJFt2E[] values = GaJFt2E.values();
                length = values.length;
                i = 0;
                while (true) {
                    if (i < length) {
                        gaJFt2E = null;
                        break;
                    }
                    gaJFt2E = values[i];
                    if (EffectDef_kpF3wsvz.efpUr(gaJFt2E.name(), rj2oTU4)) {
                        break;
                    }
                    i++;
                }
                GaJFt2E gaJFt2E3 = gaJFt2E != null ? gaJFt2E2 : gaJFt2E;
                long VqSO4Lt = gs0LuPN.VqSO4Lt(4294967295L, "color");
                long VqSO4Lt2 = gs0LuPN.VqSO4Lt(0L, "strokeColor");
                ETXmI = (float) gs0LuPN.ETXmI("strokeWidth", 0.0d);
                if (Math.abs(ETXmI) > Float.MAX_VALUE) {
                    ETXmI = 0.0f;
                }
                if (ETXmI < TimelineKeyframeEngine.ezDzCv6) {
                    ETXmI = 0.0f;
                }
                String rj2oTU5 = gs0LuPN.rj2oTU("strokePosition", "");
                Zp39t zp39t2 = Zp39t.OUTSIDE;
                Zp39t[] values2 = Zp39t.values();
                length2 = values2.length;
                i2 = 0;
                while (true) {
                    if (i2 < length2) {
                        f = ETXmI;
                        zp39t = null;
                        break;
                    }
                    zp39t = values2[i2];
                    f = ETXmI;
                    if (EffectDef_kpF3wsvz.efpUr(zp39t.name(), rj2oTU5)) {
                        break;
                    }
                    i2++;
                    ETXmI = f;
                }
                if (zp39t != null) {
                    zp39t2 = zp39t;
                }
                String rj2oTU6 = gs0LuPN.rj2oTU("strokeJoin", "");
                djbiavvi = dJBiaVVI.ROUND;
                dJBiaVVI[] values3 = dJBiaVVI.values();
                length3 = values3.length;
                i3 = 0;
                while (true) {
                    if (i3 < length3) {
                        djbiavvi2 = djbiavvi;
                        djbiavvi3 = null;
                        break;
                    }
                    djbiavvi3 = values3[i3];
                    djbiavvi2 = djbiavvi;
                    if (EffectDef_kpF3wsvz.efpUr(djbiavvi3.name(), rj2oTU6)) {
                        break;
                    }
                    i3++;
                    djbiavvi = djbiavvi2;
                }
                dJBiaVVI djbiavvi4 = djbiavvi3 != null ? djbiavvi2 : djbiavvi3;
                ETXmI2 = (float) gs0LuPN.ETXmI("letterSpacing", 0.0d);
                if (Math.abs(ETXmI2) > Float.MAX_VALUE) {
                    ETXmI2 = 0.0f;
                }
                String rj2oTU7 = gs0LuPN.rj2oTU("textCase", "");
                dwPVNkpZ3 dwpvnkpz32 = dwPVNkpZ3.AS_TYPED;
                dwPVNkpZ3[] values4 = dwPVNkpZ3.values();
                length4 = values4.length;
                float f2 = ETXmI2;
                i4 = 0;
                while (true) {
                    if (i4 < length4) {
                        dwpvnkpz3 = null;
                        break;
                    }
                    dwpvnkpz3 = values4[i4];
                    i5 = i4;
                    if (EffectDef_kpF3wsvz.efpUr(dwpvnkpz3.name(), rj2oTU7)) {
                        break;
                    }
                    i4 = i5 + 1;
                }
                if (dwpvnkpz3 != null) {
                    dwpvnkpz32 = dwpvnkpz3;
                }
                wZgCypW = gs0LuPN.wZgCypW("background");
                if (wZgCypW == null) {
                    boolean QVd7WzeM = wZgCypW.QVd7WzeM("enabled", true);
                    long VqSO4Lt3 = wZgCypW.VqSO4Lt(4294956554L, "color");
                    List list = s1O9w6Ua.K9OlLG;
                    String rj2oTU8 = wZgCypW.rj2oTU("mode", "");
                    XIAeQ xIAeQ3 = XIAeQ.LINE;
                    XIAeQ[] values5 = XIAeQ.values();
                    int length5 = values5.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length5) {
                            xIAeQ = xIAeQ3;
                            xIAeQ2 = null;
                            break;
                        }
                        XIAeQ xIAeQ4 = values5[i6];
                        xIAeQ = xIAeQ3;
                        if (EffectDef_kpF3wsvz.efpUr(xIAeQ4.name(), rj2oTU8)) {
                            xIAeQ2 = xIAeQ4;
                            break;
                        }
                        i6++;
                        xIAeQ3 = xIAeQ;
                    }
                    XIAeQ xIAeQ5 = xIAeQ2 == null ? xIAeQ : xIAeQ2;
                    float ETXmI3 = (float) wZgCypW.ETXmI("padding", 12.0d);
                    if (Math.abs(ETXmI3) > Float.MAX_VALUE) {
                        ETXmI3 = 12.0f;
                    } else if (ETXmI3 < TimelineKeyframeEngine.ezDzCv6) {
                        ETXmI3 = 0.0f;
                    }
                    float f3 = ETXmI3;
                    float ETXmI4 = (float) wZgCypW.ETXmI("cornerRadius", 8.0d);
                    l5v0to3 = new L5V0TO3(QVd7WzeM, VqSO4Lt3, xIAeQ5, f3, Math.abs(ETXmI4) <= Float.MAX_VALUE ? ETXmI4 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : ETXmI4 : 8.0f);
                } else {
                    l5v0to3 = null;
                }
                DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
                return new s1O9w6Ua(str2, rj2oTU2, str, f6rOkeW2, gaJFt2E3, VqSO4Lt, VqSO4Lt2, f, zp39t2, djbiavvi4, f2, dwpvnkpz32, l5v0to3, Timeline_NnFHqt.yzolvGg(gs0LuPN.wZgCypW("gradient")), 4);
            }
        }
        str = null;
        BigI2PrZs bigI2PrZs2 = gchGcLaB.Companion;
        int yzolvGg2 = gs0LuPN.yzolvGg(400, "fontWeight");
        bigI2PrZs2.getClass();
        gchGcLaB f6rOkeW22 = BigI2PrZs.f6rOkeW(yzolvGg2);
        String rj2oTU42 = gs0LuPN.rj2oTU("fontStyle", "");
        GaJFt2E gaJFt2E22 = GaJFt2E.NORMAL;
        GaJFt2E[] values6 = GaJFt2E.values();
        length = values6.length;
        i = 0;
        while (true) {
            if (i < length) {
            }
            i++;
        }
        if (gaJFt2E != null) {
        }
        long VqSO4Lt4 = gs0LuPN.VqSO4Lt(4294967295L, "color");
        long VqSO4Lt22 = gs0LuPN.VqSO4Lt(0L, "strokeColor");
        ETXmI = (float) gs0LuPN.ETXmI("strokeWidth", 0.0d);
        if (Math.abs(ETXmI) > Float.MAX_VALUE) {
        }
        if (ETXmI < TimelineKeyframeEngine.ezDzCv6) {
        }
        String rj2oTU52 = gs0LuPN.rj2oTU("strokePosition", "");
        Zp39t zp39t22 = Zp39t.OUTSIDE;
        Zp39t[] values22 = Zp39t.values();
        length2 = values22.length;
        i2 = 0;
        while (true) {
            if (i2 < length2) {
            }
            i2++;
            ETXmI = f;
        }
        if (zp39t != null) {
        }
        String rj2oTU62 = gs0LuPN.rj2oTU("strokeJoin", "");
        djbiavvi = dJBiaVVI.ROUND;
        dJBiaVVI[] values32 = dJBiaVVI.values();
        length3 = values32.length;
        i3 = 0;
        while (true) {
            if (i3 < length3) {
            }
            i3++;
            djbiavvi = djbiavvi2;
        }
        if (djbiavvi3 != null) {
        }
        ETXmI2 = (float) gs0LuPN.ETXmI("letterSpacing", 0.0d);
        if (Math.abs(ETXmI2) > Float.MAX_VALUE) {
        }
        String rj2oTU72 = gs0LuPN.rj2oTU("textCase", "");
        dwPVNkpZ3 dwpvnkpz322 = dwPVNkpZ3.AS_TYPED;
        dwPVNkpZ3[] values42 = dwPVNkpZ3.values();
        length4 = values42.length;
        float f22 = ETXmI2;
        i4 = 0;
        while (true) {
            if (i4 < length4) {
            }
            i4 = i5 + 1;
        }
        if (dwpvnkpz3 != null) {
        }
        wZgCypW = gs0LuPN.wZgCypW("background");
        if (wZgCypW == null) {
        }
        DataModel_eQlr9C eqlr9c2 = Timeline_NnFHqt.f6rOkeW;
        return new s1O9w6Ua(str2, rj2oTU2, str, f6rOkeW22, gaJFt2E3, VqSO4Lt4, VqSO4Lt22, f, zp39t22, djbiavvi4, f22, dwpvnkpz322, l5v0to3, Timeline_NnFHqt.yzolvGg(gs0LuPN.wZgCypW("gradient")), 4);
    }

    public static final boolean UgSSdblux(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static float VqSO4Lt(long j, long j2, long j3) {
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j3, j2);
        float UgSSdblux = GXIrryl0.UgSSdblux(HFMOOd6dn);
        if (UgSSdblux < 1.0E-12f) {
            return GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, j2));
        }
        return GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, GXIrryl0.pCMOplmOO(j2, GXIrryl0.ADIKda(HFMOOd6dn, EffectDef_p54LN8d.j8bBm6Bc(((Float.intBitsToFloat((int) (4294967295L & HFMOOd6dn)) * (Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L)))) + (Float.intBitsToFloat((int) (HFMOOd6dn >> 32)) * (Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32))))) / UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f)))));
    }

    public static void YjE2wtb2(Object obj, Object obj2) {
        if (obj == null) {
            Analytics_hLre3N.HFMOOd6dn("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            String obj3 = obj.toString();
            Analytics_hLre3N.HFMOOd6dn(lwH0w.LyrUgTu("null value in entry: ", obj3, "=null", new StringBuilder(obj3.length() + 26)));
        }
    }

    public static /* synthetic */ String efpUr(int i, String str) {
        return str + i;
    }

    public static final void ezDzCv6(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        d1j8kzvbl v1apS;
        rZUCQ rzucq;
        wcEWMG.getClass();
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(1425558963);
        int i2 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            vGids f6rOkeW2 = gkvO8DQb.f6rOkeW();
            if (f6rOkeW2 == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 13);
                    v1apS.ul9uLJUM = rzucq;
                }
                return;
            }
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(wcEWMG, a9wpCYS);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.ADIKda(f6rOkeW2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_cGuGna(nxY6Wnl, f6rOkeW2, (Skjdi) null, 12);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, f6rOkeW2);
        } else {
            a9wpCYS.VIhQS3();
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 14);
            v1apS.ul9uLJUM = rzucq;
        }
    }

    public static final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(983673702);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(Ag92vGOx1.f6rOkeW, 36.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15);
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new dJXlO9avQ(str, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(PoseTrack_JJERC.f6rOkeW(HFMOOd6dn, false, (dLG4I) NypfFTf), 12.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, Ads_z ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, i3 | 1597440, 0, 262058);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IaxyP(str, Ads_z, oeH2scV0n, i, 5, (byte) 0);
        }
    }

    public static double j8bBm6Bc(ByteBuffer byteBuffer) {
        byteBuffer.get(new byte[4]);
        return (((((r0[0] << 24) & (-16777216)) | ((r0[1] << 16) & 16711680)) | (65280 & (r0[2] << 8))) | (r0[3] & 255)) / 65536.0d;
    }

    public static final double kYyJL6z(double[] dArr, double[] dArr2) {
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:468:0x12a3, code lost:
    
        if (r4 == r3) goto L538;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x137d, code lost:
    
        if (r4 == r3) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x1451, code lost:
    
        if (r4 == r3) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0ca8, code lost:
    
        if (UI_r6 == r5) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x0d5c, code lost:
    
        if (UI_r6 == r5) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0e18, code lost:
    
        if (UI_r6 == r5) goto L381;
     */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0f8a  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x1052  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x06f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(List list, boolean Ads_z, final dLG4I dlg4i, final List list2, boolean z2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, boolean z3, clnTCv2M clntcv2m, final int i, PiPCnBQ piPCnBQ, final dLG4I dlg4i2, int i2, dLG4I dlg4i3, yLL1s yll1s, Set set, Set set2, Set set3, Set set4, int i3, dLG4I dlg4i4, int i4, dLG4I dlg4i5, boolean Ads_z4, int i5, dLG4I dlg4i6, int i6, dLG4I dlg4i7, int i7, boolean z5, boolean z6, final List list3, final int Ads_i8, List list4, dLG4I dlg4i8, int UI_i9, dLG4I dlg4i9, int i10, dLG4I dlg4i10, float f, dLG4I dlg4i11, String str, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, dLG4I dlg4i12, float f2, dLG4I dlg4i13, float f3, dLG4I dlg4i14, final HZG6iE9 hZG6iE9, final HZG6iE9 hZG6iE92, PoseTrack_jmuqr jmuqrVar, PoseTrack_A9wpCYS a9wpCYS, int i11) {
        xxxBs8 UgSSdblux;
        Ag92vGOx1 ag92vGOx1;
        ss1 ss1Var;
        ss1 ss1Var2;
        PoseTrack_A9wpCYS a9wpCYS2;
        ss1 ss1Var3;
        int i12;
        ss1 ss1Var4;
        ss1 ss1Var5;
        boolean z7;
        ss1 ss1Var6;
        PoseTrack_A9wpCYS a9wpCYS3;
        ss1 ss1Var7;
        int i13;
        int i14;
        ss1 ss1Var8;
        int i15;
        ss1 ss1Var9;
        boolean z8;
        Set set5;
        boolean z9;
        int i16;
        boolean z10;
        boolean z11;
        ss1 ss1Var10;
        boolean HFMOOd6dn;
        Object NypfFTf;
        boolean HFMOOd6dn2;
        Object NypfFTf2;
        boolean z12;
        ss1 ss1Var11;
        boolean HFMOOd6dn3;
        Object NypfFTf3;
        ss1 ss1Var12;
        boolean HFMOOd6dn4;
        Object NypfFTf4;
        boolean z13;
        boolean z14;
        int i17;
        boolean z15;
        final dLG4I dlg4i15;
        boolean z16;
        xxxBs8 UgSSdblux2;
        Float f4;
        gLNyYS glnyys;
        Float f5;
        Float f6;
        Ag92vGOx1 ag92vGOx12;
        Rn7KVJ rn7KVJ;
        NcUaWNd ncUaWNd;
        int i18;
        ss1 ss1Var13;
        int i19;
        boolean HFMOOd6dn5;
        Object NypfFTf5;
        boolean HFMOOd6dn6;
        Object NypfFTf6;
        ss1 ss1Var14;
        int i20;
        xxxBs8 UgSSdblux3;
        xxxBs8 UgSSdblux4;
        xxxBs8 ezDzCv6;
        xxxBs8 ezDzCv62;
        xxxBs8 ezDzCv63;
        xxxBs8 UgSSdblux5;
        xxxBs8 ezDzCv64;
        xxxBs8 ezDzCv65;
        xxxBs8 ezDzCv66;
        String str2;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        gLNyYS glnyys2 = EffectDef_kpF3wsvz.ezDzCv6;
        Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.rGxYDgGQl;
        NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.LjzdkTaiR;
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.5f);
        Float valueOf3 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        jmuqrVar.getClass();
        byte Ads_b = 0;
        if (!a9wpCYS4.EdgpIq(i11 & 1, (i11 & 17) != 16)) {
            a9wpCYS.VIhQS3();
            return;
        }
        boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
        ss1 ss1Var15 = FIgRr.f6rOkeW;
        if (booleanValue) {
            a9wpCYS4.rinpGNjq6(1870377094);
            Set O6GpiiET = (UgSSdblux(bcoboemnl2) && Ads_z) ? MediaCodec_L8WylxF6.O6GpiiET(2) : MediaCodec_L8WylxF6.v1apS(0, 1);
            boolean HFMOOd6dn7 = a9wpCYS4.HFMOOd6dn(dlg4i) | a9wpCYS4.ADIKda(list2);
            Object NypfFTf7 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf7 == ss1Var15) {
                NypfFTf7 = new XtY40Oh6S(11, dlg4i, list2, bcoboemnl2);
                a9wpCYS4.IlzY9q(NypfFTf7);
            }
            dLG4I dlg4i16 = (dLG4I) NypfFTf7;
            boolean booleanValue2 = ((Boolean) bcoboemnl3.getValue()).booleanValue();
            Object NypfFTf8 = a9wpCYS4.NypfFTf();
            if (NypfFTf8 == ss1Var15) {
                NypfFTf8 = new SLcHJ8(bcoboemnl3, 2);
                a9wpCYS4.IlzY9q(NypfFTf8);
            }
            EffectDef_dw.ETXmI(list, O6GpiiET, dlg4i16, booleanValue2, (OeH2scV0n) NypfFTf8, TimelineKeyframeEngine.ezDzCv6, null, a9wpCYS4, 24576);
            a9wpCYS4.O6GpiiET();
            return;
        }
        int DataModel_i21 = 11;
        int intValue = ((Number) bcoboemnl4.getValue()).intValue();
        Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
        if (intValue != 0 && !z2) {
            a9wpCYS4.rinpGNjq6(1888200451);
            xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
            UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd2, a9wpCYS4, 6);
            int hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
            SLvc5Mh efpUr = a9wpCYS4.efpUr();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
            KJ6awnFR5 QVd7WzeM = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS4);
            if (a9wpCYS4.JDp16()) {
                a9wpCYS4.ETXmI(QVd7WzeM);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO = H6OWkXZ5h.pCMOplmOO(a9wpCYS4, f6rOkeW2, a9wpCYS4, efpUr);
            if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, pCMOplmOO);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH);
            if (MoveStyleManager.observeIsTransformStyle()) {
                a9wpCYS4.rinpGNjq6(1672082689);
                glnyys = glnyys2;
                rn7KVJ = rn7KVJ2;
                ncUaWNd = ncUaWNd2;
                f6 = valueOf;
                f4 = valueOf2;
                f5 = valueOf3;
                ag92vGOx12 = ag92vGOx13;
                ss1Var14 = ss1Var15;
                i18 = 9;
                i20 = 11;
                TransformMovePanelCompose.renderAnchor(f2, dlg4i13, f3, dlg4i14, hZG6iE9, i7, i5, i6, set, set2, dlg4i, a9wpCYS4);
                a9wpCYS4.VqSO4Lt(false);
            } else {
                a9wpCYS4.rinpGNjq6(1672082690);
                String whjgU = clntcv2m.whjgU();
                int round = Math.round(f2 * 100.0f);
                boolean HFMOOd6dn8 = a9wpCYS4.HFMOOd6dn(dlg4i13);
                Object NypfFTf9 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn8 || NypfFTf9 == ss1Var15) {
                    NypfFTf9 = new kk20T(dlg4i13, 10);
                    a9wpCYS4.IlzY9q(NypfFTf9);
                }
                dLG4I dlg4i17 = (dLG4I) NypfFTf9;
                PiPCnBQ piPCnBQ2 = PiPCnBQ.ANCHOR_X;
                yLL1s whjgU2 = piPCnBQ2.whjgU();
                boolean z17 = piPCnBQ == piPCnBQ2;
                boolean contains = set.contains(piPCnBQ2);
                boolean contains2 = set2.contains(piPCnBQ2);
                boolean HFMOOd6dn9 = a9wpCYS4.HFMOOd6dn(dlg4i);
                Object NypfFTf10 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn9 || NypfFTf10 == ss1Var15) {
                    NypfFTf10 = new D8TBvZC(dlg4i, 21);
                    a9wpCYS4.IlzY9q(NypfFTf10);
                }
                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf10;
                boolean contains3 = set3.contains(piPCnBQ2);
                boolean contains4 = set4.contains(piPCnBQ2);
                boolean HFMOOd6dn10 = a9wpCYS4.HFMOOd6dn(dlg4i2);
                Object NypfFTf11 = a9wpCYS4.NypfFTf();
                if (HFMOOd6dn10 || NypfFTf11 == ss1Var15) {
                    NypfFTf11 = new D8TBvZC(dlg4i2, 22);
                    a9wpCYS4.IlzY9q(NypfFTf11);
                }
                f4 = valueOf2;
                glnyys = glnyys2;
                f5 = valueOf3;
                f6 = valueOf;
                ag92vGOx12 = ag92vGOx13;
                rn7KVJ = rn7KVJ2;
                ncUaWNd = ncUaWNd2;
                i18 = 9;
                PoseTrack_uQ1bq0.ul9uLJUM(whjgU, round, dlg4i17, whjgU2, z17, contains, contains2, oeH2scV0n4, null, 0, false, null, contains3, contains4, (OeH2scV0n) NypfFTf11, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ2), a9wpCYS, 0, 0, 3840);
                String UgSSdblux6 = clntcv2m.UgSSdblux();
                int round2 = Math.round(100.0f * f3);
                boolean HFMOOd6dn11 = a9wpCYS.HFMOOd6dn(dlg4i14);
                Object NypfFTf12 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn11) {
                    ss1Var13 = ss1Var15;
                } else {
                    ss1Var13 = ss1Var15;
                    if (NypfFTf12 != ss1Var13) {
                        i19 = 11;
                        dLG4I dlg4i18 = (dLG4I) NypfFTf12;
                        PiPCnBQ piPCnBQ3 = PiPCnBQ.ANCHOR_Y;
                        yLL1s whjgU3 = piPCnBQ3.whjgU();
                        boolean z18 = piPCnBQ != piPCnBQ3;
                        boolean contains5 = set.contains(piPCnBQ3);
                        boolean contains6 = set2.contains(piPCnBQ3);
                        HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(dlg4i);
                        NypfFTf5 = a9wpCYS.NypfFTf();
                        if (!HFMOOd6dn5 || NypfFTf5 == ss1Var13) {
                            NypfFTf5 = new D8TBvZC(dlg4i, 23);
                            a9wpCYS.IlzY9q(NypfFTf5);
                        }
                        OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf5;
                        boolean contains7 = set3.contains(piPCnBQ3);
                        boolean contains8 = set4.contains(piPCnBQ3);
                        HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(dlg4i2);
                        NypfFTf6 = a9wpCYS.NypfFTf();
                        if (!HFMOOd6dn6 || NypfFTf6 == ss1Var13) {
                            NypfFTf6 = new D8TBvZC(dlg4i2, 24);
                            a9wpCYS.IlzY9q(NypfFTf6);
                        }
                        ss1Var14 = ss1Var13;
                        i20 = i19;
                        PoseTrack_uQ1bq0.ul9uLJUM(UgSSdblux6, round2, dlg4i18, whjgU3, z18, contains5, contains6, oeH2scV0n5, null, 0, false, null, contains7, contains8, (OeH2scV0n) NypfFTf6, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ3), a9wpCYS, 0, 0, 3840);
                        a9wpCYS4 = a9wpCYS;
                        a9wpCYS4.VqSO4Lt(false);
                    }
                }
                i19 = 11;
                NypfFTf12 = new kk20T(dlg4i14, i19);
                a9wpCYS.IlzY9q(NypfFTf12);
                dLG4I dlg4i182 = (dLG4I) NypfFTf12;
                PiPCnBQ piPCnBQ32 = PiPCnBQ.ANCHOR_Y;
                yLL1s whjgU32 = piPCnBQ32.whjgU();
                if (piPCnBQ != piPCnBQ32) {
                }
                boolean contains52 = set.contains(piPCnBQ32);
                boolean contains62 = set2.contains(piPCnBQ32);
                HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(dlg4i);
                NypfFTf5 = a9wpCYS.NypfFTf();
                if (!HFMOOd6dn5) {
                }
                NypfFTf5 = new D8TBvZC(dlg4i, 23);
                a9wpCYS.IlzY9q(NypfFTf5);
                OeH2scV0n oeH2scV0n52 = (OeH2scV0n) NypfFTf5;
                boolean contains72 = set3.contains(piPCnBQ32);
                boolean contains82 = set4.contains(piPCnBQ32);
                HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(dlg4i2);
                NypfFTf6 = a9wpCYS.NypfFTf();
                if (!HFMOOd6dn6) {
                }
                NypfFTf6 = new D8TBvZC(dlg4i2, 24);
                a9wpCYS.IlzY9q(NypfFTf6);
                ss1Var14 = ss1Var13;
                i20 = i19;
                PoseTrack_uQ1bq0.ul9uLJUM(UgSSdblux6, round2, dlg4i182, whjgU32, z18, contains52, contains62, oeH2scV0n52, null, 0, false, null, contains72, contains82, (OeH2scV0n) NypfFTf6, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ32), a9wpCYS, 0, 0, 3840);
                a9wpCYS4 = a9wpCYS;
                a9wpCYS4.VqSO4Lt(false);
            }
            Ag92vGOx1 ag92vGOx14 = ag92vGOx12;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx14, 2.0f));
            UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
            int i22 = 3;
            xxxBs8 v1apS = K1RHrz.v1apS(UgSSdblux3, 3);
            byte b2 = 0;
            Rn7KVJ rn7KVJ3 = rn7KVJ;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(12.0f, true, new EffectDef_bnwYWoiN(i22, b2)), rn7KVJ3, a9wpCYS4, 6);
            int hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
            SLvc5Mh efpUr2 = a9wpCYS4.efpUr();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, v1apS);
            KJ6awnFR5 f6rOkeW4 = aeKBw8qF.f6rOkeW();
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.JDp16()) {
                a9wpCYS4.ETXmI(f6rOkeW4);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH = H6OWkXZ5h.AAWjF6fH(a9wpCYS4, f6rOkeW3, a9wpCYS4, efpUr2);
            if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS4, hashCode2, AAWjF6fH);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH2);
            xxxBs8 rj2oTU = K1RHrz.rj2oTU(ag92vGOx14, 146.0f);
            gLNyYS glnyys3 = glnyys;
            NcUaWNd ncUaWNd3 = ncUaWNd;
            uTZMx f6rOkeW5 = f5wae.f6rOkeW(glnyys3, ncUaWNd3, a9wpCYS4, 0);
            int hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
            SLvc5Mh efpUr3 = a9wpCYS4.efpUr();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, rj2oTU);
            KJ6awnFR5 f6rOkeW6 = aeKBw8qF.f6rOkeW();
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.JDp16()) {
                a9wpCYS4.ETXmI(f6rOkeW6);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO2 = H6OWkXZ5h.pCMOplmOO(a9wpCYS4, f6rOkeW5, a9wpCYS4, efpUr3);
            if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS4, hashCode3, pCMOplmOO2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH3);
            String ODEvvs = clntcv2m.ODEvvs();
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            long yzolvGg = XcKdE5p6S.yzolvGg();
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(i18);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
            PoseTrack_SOH0xex.whjgU(ODEvvs, null, yzolvGg, kYyJL6z, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597824, 0, 262058);
            float UI_f7 = 4.0f;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS4, K1RHrz.pCMOplmOO(ag92vGOx14, 4.0f));
            uTZMx f6rOkeW7 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(i22, b2)), ncUaWNd3, a9wpCYS4, 6);
            int hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
            SLvc5Mh efpUr4 = a9wpCYS4.efpUr();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx14);
            KJ6awnFR5 f6rOkeW8 = aeKBw8qF.f6rOkeW();
            a9wpCYS4.WfEYtijf();
            if (a9wpCYS4.JDp16()) {
                a9wpCYS4.ETXmI(f6rOkeW8);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO3 = H6OWkXZ5h.pCMOplmOO(a9wpCYS4, f6rOkeW7, a9wpCYS4, efpUr4);
            if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, pCMOplmOO3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH4);
            Float f8 = f5;
            Float Ads_f9 = f4;
            Float f10 = f6;
            boolean z19 = true;
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(oq9Xze3p.w1oFEcp8(MediaCodec_L8WylxF6.LjzdkTaiR(f8, f8), MediaCodec_L8WylxF6.LjzdkTaiR(Ads_f9, f8), MediaCodec_L8WylxF6.LjzdkTaiR(f10, f8)), oq9Xze3p.w1oFEcp8(MediaCodec_L8WylxF6.LjzdkTaiR(f8, Ads_f9), MediaCodec_L8WylxF6.LjzdkTaiR(Ads_f9, Ads_f9), MediaCodec_L8WylxF6.LjzdkTaiR(f10, Ads_f9)), oq9Xze3p.w1oFEcp8(MediaCodec_L8WylxF6.LjzdkTaiR(f8, f10), MediaCodec_L8WylxF6.LjzdkTaiR(Ads_f9, f10), MediaCodec_L8WylxF6.LjzdkTaiR(f10, f10)));
            a9wpCYS4.rinpGNjq6(1275432563);
            Iterator it = w1oFEcp8.iterator();
            while (true) {
                float f11 = 30.0f;
                if (!it.hasNext()) {
                    break;
                }
                List<DataModel_yluye> list5 = (List) it.next();
                wf0ukyY f6rOkeW9 = CLSlJ9DB.f6rOkeW(new xCKivj(UI_f7, z19, new EffectDef_bnwYWoiN(i22, b2)), rn7KVJ3, a9wpCYS4, 6);
                int hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
                SLvc5Mh efpUr5 = a9wpCYS4.efpUr();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ag92vGOx14);
                KJ6awnFR5 QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS4);
                if (a9wpCYS4.JDp16()) {
                    a9wpCYS4.ETXmI(QVd7WzeM2);
                } else {
                    a9wpCYS4.tbvUv();
                }
                PoseTrack_B4nhmkOZi AAWjF6fH2 = H6OWkXZ5h.AAWjF6fH(a9wpCYS4, f6rOkeW9, a9wpCYS4, efpUr5);
                if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode5))) {
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS4, hashCode5, AAWjF6fH2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH5);
                a9wpCYS4.rinpGNjq6(-1583224955);
                for (DataModel_yluye yluyeVar : list5) {
                    final float floatValue = ((Number) yluyeVar.f6rOkeW()).floatValue();
                    final float floatValue2 = ((Number) yluyeVar.whjgU()).floatValue();
                    byte b3 = (f2 == floatValue && f3 == floatValue2) ? (byte) 1 : b2;
                    xxxBs8 K9OlLG = K1RHrz.K9OlLG(ag92vGOx14, 46.0f, f11);
                    DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                    byte b4 = b3;
                    xxxBs8 whjgU4 = MediaCodec_X5PRUel.whjgU(K9OlLG, XcKdE5p6S.AAWjF6fH(), kw71SC.whjgU(UI_f7));
                    boolean HFMOOd6dn12 = a9wpCYS4.HFMOOd6dn(hZG6iE9) | a9wpCYS4.ul9uLJUM(floatValue) | a9wpCYS4.ul9uLJUM(floatValue2);
                    Object NypfFTf13 = a9wpCYS4.NypfFTf();
                    if (HFMOOd6dn12 || NypfFTf13 == ss1Var14) {
                        NypfFTf13 = new OeH2scV0n() { // from class: v7uhj0
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                HZG6iE9.this.invoke(Float.valueOf(floatValue), Float.valueOf(floatValue2));
                                return RHta768t.f6rOkeW;
                            }
                        };
                        a9wpCYS4.IlzY9q(NypfFTf13);
                    }
                    xxxBs8 HFMOOd6dn13 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU4, false, null, null, (OeH2scV0n) NypfFTf13, 15);
                    BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
                    int hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
                    SLvc5Mh efpUr6 = a9wpCYS4.efpUr();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, HFMOOd6dn13);
                    KJ6awnFR5 QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS4);
                    if (a9wpCYS4.JDp16()) {
                        a9wpCYS4.ETXmI(QVd7WzeM3);
                    } else {
                        a9wpCYS4.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi ADIKda = H6OWkXZ5h.ADIKda(a9wpCYS4, ul9uLJUM, a9wpCYS4, efpUr6);
                    if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS4, hashCode6, ADIKda);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH6);
                    if (floatValue == TimelineKeyframeEngine.ezDzCv6 && floatValue2 == TimelineKeyframeEngine.ezDzCv6) {
                        str2 = "TL";
                    } else if (floatValue == 0.5f && floatValue2 == TimelineKeyframeEngine.ezDzCv6) {
                        str2 = "TC";
                    } else {
                        str2 = (floatValue == 1.0f && floatValue2 == TimelineKeyframeEngine.ezDzCv6) ? "TR" : (floatValue == TimelineKeyframeEngine.ezDzCv6 && floatValue2 == 0.5f) ? "ML" : (floatValue == 0.5f && floatValue2 == 0.5f) ? "C" : (floatValue == 1.0f && floatValue2 == 0.5f) ? "MR" : (floatValue == TimelineKeyframeEngine.ezDzCv6 && floatValue2 == 1.0f) ? "BL" : (floatValue == 0.5f && floatValue2 == 1.0f) ? "BC" : "BR";
                        long f6rOkeW10 = b4 == 0 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.yzolvGg();
                        long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(i20);
                        ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                        PoseTrack_SOH0xex.whjgU(str2, null, f6rOkeW10, kYyJL6z2, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597440, 0, 262058);
                        a9wpCYS4.rGxYDgGQl();
                        f11 = 30.0f;
                        b2 = 0;
                        UI_f7 = 4.0f;
                    }
                    if (b4 == 0) {
                    }
                    long kYyJL6z22 = EffectDef_swMCD5Wa.kYyJL6z(i20);
                    ZSYDwg6 zSYDwg622 = ZSYDwg6.AAWjF6fH;
                    PoseTrack_SOH0xex.whjgU(str2, null, f6rOkeW10, kYyJL6z22, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597440, 0, 262058);
                    a9wpCYS4.rGxYDgGQl();
                    f11 = 30.0f;
                    b2 = 0;
                    UI_f7 = 4.0f;
                }
                a9wpCYS4.O6GpiiET();
                a9wpCYS4.rGxYDgGQl();
                z19 = true;
                i22 = 3;
                b2 = 0;
                UI_f7 = 4.0f;
            }
            a9wpCYS4.O6GpiiET();
            a9wpCYS4.rGxYDgGQl();
            a9wpCYS4.rGxYDgGQl();
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx f6rOkeW11 = f5wae.f6rOkeW(glnyys3, ncUaWNd3, a9wpCYS4, 0);
            int hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
            SLvc5Mh efpUr7 = a9wpCYS4.efpUr();
            xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, layoutWeightElement);
            KJ6awnFR5 QVd7WzeM4 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS4);
            if (a9wpCYS4.JDp16()) {
                a9wpCYS4.ETXmI(QVd7WzeM4);
            } else {
                a9wpCYS4.tbvUv();
            }
            PoseTrack_B4nhmkOZi pCMOplmOO4 = H6OWkXZ5h.pCMOplmOO(a9wpCYS4, f6rOkeW11, a9wpCYS4, efpUr7);
            if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode7))) {
                v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS4, hashCode7, pCMOplmOO4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH7);
            String eipP52h = clntcv2m.eipP52h();
            DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
            long yzolvGg2 = XcKdE5p6S.yzolvGg();
            long kYyJL6z3 = EffectDef_swMCD5Wa.kYyJL6z(i18);
            ZSYDwg6 zSYDwg63 = ZSYDwg6.AAWjF6fH;
            PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
            PoseTrack_SOH0xex.whjgU(eipP52h, null, yzolvGg2, kYyJL6z3, null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 1597824, 0, 262058);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.pCMOplmOO(ag92vGOx14, 4.0f));
            xCKivj xckivj2 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
            UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
            xxxBs8 pCMOplmOO5 = K1RHrz.pCMOplmOO(UgSSdblux4, 30.0f);
            wf0ukyY f6rOkeW12 = CLSlJ9DB.f6rOkeW(xckivj2, rn7KVJ3, a9wpCYS5, 6);
            int hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
            SLvc5Mh efpUr8 = a9wpCYS5.efpUr();
            xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, pCMOplmOO5);
            KJ6awnFR5 f6rOkeW13 = aeKBw8qF.f6rOkeW();
            a9wpCYS5.WfEYtijf();
            if (a9wpCYS5.JDp16()) {
                a9wpCYS5.ETXmI(f6rOkeW13);
            } else {
                a9wpCYS5.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH3 = H6OWkXZ5h.AAWjF6fH(a9wpCYS5, f6rOkeW12, a9wpCYS5, efpUr8);
            if (a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode8))) {
                v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS5, hashCode8, AAWjF6fH3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH8);
            boolean HFMOOd6dn14 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf14 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn14 || NypfFTf14 == ss1Var14) {
                final int i23 = 0;
                NypfFTf14 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i24 = i23;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i24) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf14);
            }
            OeH2scV0n oeH2scV0n6 = (OeH2scV0n) NypfFTf14;
            PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
            ezDzCv6 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf15 = a9wpCYS5.NypfFTf();
            if (NypfFTf15 == ss1Var14) {
                NypfFTf15 = new jIrlR(12);
                a9wpCYS5.IlzY9q(NypfFTf15);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n6, ezDzCv6, (dLG4I) NypfFTf15, a9wpCYS5, 384);
            boolean HFMOOd6dn15 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf16 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn15 || NypfFTf16 == ss1Var14) {
                final int i24 = 1;
                NypfFTf16 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i242 = i24;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i242) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf16);
            }
            OeH2scV0n oeH2scV0n7 = (OeH2scV0n) NypfFTf16;
            ezDzCv62 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf17 = a9wpCYS5.NypfFTf();
            if (NypfFTf17 == ss1Var14) {
                NypfFTf17 = new jIrlR(13);
                a9wpCYS5.IlzY9q(NypfFTf17);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n7, ezDzCv62, (dLG4I) NypfFTf17, a9wpCYS5, 384);
            boolean HFMOOd6dn16 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf18 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn16 || NypfFTf18 == ss1Var14) {
                final int i25 = 2;
                NypfFTf18 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i242 = i25;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i242) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf18);
            }
            OeH2scV0n oeH2scV0n8 = (OeH2scV0n) NypfFTf18;
            ezDzCv63 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf19 = a9wpCYS5.NypfFTf();
            if (NypfFTf19 == ss1Var14) {
                NypfFTf19 = new jIrlR(14);
                a9wpCYS5.IlzY9q(NypfFTf19);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n8, ezDzCv63, (dLG4I) NypfFTf19, a9wpCYS5, 384);
            a9wpCYS5.rGxYDgGQl();
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, K1RHrz.pCMOplmOO(ag92vGOx14, 4.0f));
            xCKivj xckivj3 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
            UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx14, 1.0f);
            xxxBs8 pCMOplmOO6 = K1RHrz.pCMOplmOO(UgSSdblux5, 30.0f);
            wf0ukyY f6rOkeW14 = CLSlJ9DB.f6rOkeW(xckivj3, rn7KVJ3, a9wpCYS5, 6);
            int hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
            SLvc5Mh efpUr9 = a9wpCYS5.efpUr();
            xxxBs8 hnbcH9 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, pCMOplmOO6);
            KJ6awnFR5 f6rOkeW15 = aeKBw8qF.f6rOkeW();
            a9wpCYS5.WfEYtijf();
            if (a9wpCYS5.JDp16()) {
                a9wpCYS5.ETXmI(f6rOkeW15);
            } else {
                a9wpCYS5.tbvUv();
            }
            PoseTrack_B4nhmkOZi AAWjF6fH4 = H6OWkXZ5h.AAWjF6fH(a9wpCYS5, f6rOkeW14, a9wpCYS5, efpUr9);
            if (a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode9))) {
                v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS5, hashCode9, AAWjF6fH4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH9);
            boolean HFMOOd6dn17 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf20 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn17 || NypfFTf20 == ss1Var14) {
                final int i26 = 3;
                NypfFTf20 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i242 = i26;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i242) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf20);
            }
            OeH2scV0n oeH2scV0n9 = (OeH2scV0n) NypfFTf20;
            ezDzCv64 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf21 = a9wpCYS5.NypfFTf();
            if (NypfFTf21 == ss1Var14) {
                NypfFTf21 = new jIrlR(15);
                a9wpCYS5.IlzY9q(NypfFTf21);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n9, ezDzCv64, (dLG4I) NypfFTf21, a9wpCYS5, 384);
            boolean HFMOOd6dn18 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf22 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn18 || NypfFTf22 == ss1Var14) {
                final int i27 = 4;
                NypfFTf22 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i242 = i27;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i242) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf22);
            }
            OeH2scV0n oeH2scV0n10 = (OeH2scV0n) NypfFTf22;
            ezDzCv65 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf23 = a9wpCYS5.NypfFTf();
            if (NypfFTf23 == ss1Var14) {
                NypfFTf23 = new jIrlR(16);
                a9wpCYS5.IlzY9q(NypfFTf23);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n10, ezDzCv65, (dLG4I) NypfFTf23, a9wpCYS5, 384);
            boolean HFMOOd6dn19 = a9wpCYS5.HFMOOd6dn(hZG6iE92);
            Object NypfFTf24 = a9wpCYS5.NypfFTf();
            if (HFMOOd6dn19 || NypfFTf24 == ss1Var14) {
                final int i28 = 5;
                NypfFTf24 = new OeH2scV0n() { // from class: w5A48K
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i242 = i28;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        HZG6iE9 hZG6iE93 = hZG6iE92;
                        switch (i242) {
                            case 0:
                                hZG6iE93.invoke(-1, null);
                                break;
                            case 1:
                                hZG6iE93.invoke(0, null);
                                break;
                            case 2:
                                hZG6iE93.invoke(1, null);
                                break;
                            case 3:
                                hZG6iE93.invoke(null, -1);
                                break;
                            case 4:
                                hZG6iE93.invoke(null, 0);
                                break;
                            default:
                                hZG6iE93.invoke(null, 1);
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS5.IlzY9q(NypfFTf24);
            }
            OeH2scV0n oeH2scV0n11 = (OeH2scV0n) NypfFTf24;
            ezDzCv66 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
            Object NypfFTf25 = a9wpCYS5.NypfFTf();
            if (NypfFTf25 == ss1Var14) {
                NypfFTf25 = new jIrlR(17);
                a9wpCYS5.IlzY9q(NypfFTf25);
            }
            EffectDef_rFNUJbAal.f6rOkeW(oeH2scV0n11, ezDzCv66, (dLG4I) NypfFTf25, a9wpCYS5, 384);
            a9wpCYS5.rGxYDgGQl();
            a9wpCYS5.rGxYDgGQl();
            a9wpCYS5.rGxYDgGQl();
            a9wpCYS5.rGxYDgGQl();
            a9wpCYS5.O6GpiiET();
            return;
        }
        if (MoveStyleManager.observeIsTransformStyle()) {
            TransformMovePanelCompose.render(Ads_z, z2, Ads_z4, piPCnBQ, dlg4i, i2, dlg4i3, i3, dlg4i4, i4, dlg4i5, i5, dlg4i6, i6, dlg4i7, oeH2scV0n3, i7, dlg4i8, UI_i9, dlg4i9, i10, dlg4i10, f, dlg4i11, set, set2, a9wpCYS);
            return;
        }
        a9wpCYS4.rinpGNjq6(1871487886);
        xCKivj xckivj4 = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
        UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
        uTZMx f6rOkeW16 = f5wae.f6rOkeW(xckivj4, ncUaWNd2, a9wpCYS4, 6);
        int hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
        SLvc5Mh efpUr10 = a9wpCYS4.efpUr();
        xxxBs8 hnbcH10 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux);
        KJ6awnFR5 QVd7WzeM5 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS4);
        if (a9wpCYS4.JDp16()) {
            a9wpCYS4.ETXmI(QVd7WzeM5);
        } else {
            a9wpCYS4.tbvUv();
        }
        PoseTrack_B4nhmkOZi pCMOplmOO7 = H6OWkXZ5h.pCMOplmOO(a9wpCYS4, f6rOkeW16, a9wpCYS4, efpUr10);
        if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode10))) {
            v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS4, hashCode10, pCMOplmOO7);
        }
        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH10);
        if (z3) {
            ag92vGOx1 = ag92vGOx13;
            a9wpCYS4.rinpGNjq6(-1159143463);
            String EqMcJppq = clntcv2m.EqMcJppq();
            PiPCnBQ piPCnBQ4 = PiPCnBQ.POSITION_X;
            boolean z20 = piPCnBQ == piPCnBQ4;
            boolean contains9 = set.contains(piPCnBQ4);
            boolean contains10 = set2.contains(piPCnBQ4);
            boolean HFMOOd6dn20 = a9wpCYS4.HFMOOd6dn(dlg4i);
            Object NypfFTf26 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn20) {
                ss1Var = ss1Var15;
            } else {
                ss1Var = ss1Var15;
            }
            NypfFTf26 = new D8TBvZC(dlg4i, 25);
            a9wpCYS4.IlzY9q(NypfFTf26);
            OeH2scV0n oeH2scV0n12 = (OeH2scV0n) NypfFTf26;
            boolean contains11 = set3.contains(piPCnBQ4);
            boolean contains12 = set4.contains(piPCnBQ4);
            boolean HFMOOd6dn21 = a9wpCYS4.HFMOOd6dn(dlg4i2);
            Object NypfFTf27 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn21 || NypfFTf27 == ss1Var) {
                NypfFTf27 = new D8TBvZC(dlg4i2, 26);
                a9wpCYS4.IlzY9q(NypfFTf27);
            }
            ss1 ss1Var16 = ss1Var;
            PoseTrack_uQ1bq0.ul9uLJUM(EqMcJppq, i2, dlg4i3, yll1s, z20, contains9, contains10, oeH2scV0n12, null, 0, false, null, contains11, contains12, (OeH2scV0n) NypfFTf27, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ4), a9wpCYS, 0, 0, 3840);
            String oPX98s = clntcv2m.oPX98s();
            PiPCnBQ piPCnBQ5 = PiPCnBQ.POSITION_Y;
            boolean z21 = piPCnBQ == piPCnBQ5;
            boolean contains13 = set.contains(piPCnBQ5);
            boolean contains14 = set2.contains(piPCnBQ5);
            boolean HFMOOd6dn22 = a9wpCYS.HFMOOd6dn(dlg4i);
            Object NypfFTf28 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn22) {
                ss1Var2 = ss1Var16;
            } else {
                ss1Var2 = ss1Var16;
            }
            NypfFTf28 = new D8TBvZC(dlg4i, 27);
            a9wpCYS.IlzY9q(NypfFTf28);
            OeH2scV0n oeH2scV0n13 = (OeH2scV0n) NypfFTf28;
            boolean contains15 = set3.contains(piPCnBQ5);
            boolean contains16 = set4.contains(piPCnBQ5);
            boolean HFMOOd6dn23 = a9wpCYS.HFMOOd6dn(dlg4i2);
            Object NypfFTf29 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn23 || NypfFTf29 == ss1Var2) {
                NypfFTf29 = new D8TBvZC(dlg4i2, 28);
                a9wpCYS.IlzY9q(NypfFTf29);
            }
            ss1 ss1Var17 = ss1Var2;
            PoseTrack_uQ1bq0.ul9uLJUM(oPX98s, i3, dlg4i4, yll1s, z21, contains13, contains14, oeH2scV0n13, null, 0, false, null, contains15, contains16, (OeH2scV0n) NypfFTf29, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ5), a9wpCYS, 0, 0, 3840);
            a9wpCYS2 = a9wpCYS;
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(-1156998108);
                String IIsICox = clntcv2m.IIsICox();
                PiPCnBQ piPCnBQ6 = PiPCnBQ.POSITION_Z;
                boolean z22 = piPCnBQ == piPCnBQ6;
                boolean contains17 = set.contains(piPCnBQ6);
                boolean contains18 = set2.contains(piPCnBQ6);
                boolean HFMOOd6dn24 = a9wpCYS2.HFMOOd6dn(dlg4i);
                Object NypfFTf30 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn24) {
                    ss1Var4 = ss1Var17;
                } else {
                    ss1Var4 = ss1Var17;
                }
                NypfFTf30 = new D8TBvZC(dlg4i, 29);
                a9wpCYS2.IlzY9q(NypfFTf30);
                OeH2scV0n oeH2scV0n14 = (OeH2scV0n) NypfFTf30;
                boolean contains19 = set3.contains(piPCnBQ6);
                boolean contains20 = set4.contains(piPCnBQ6);
                boolean HFMOOd6dn25 = a9wpCYS2.HFMOOd6dn(dlg4i2);
                Object NypfFTf31 = a9wpCYS2.NypfFTf();
                if (HFMOOd6dn25 || NypfFTf31 == ss1Var4) {
                    NypfFTf31 = new D8TBvZC(dlg4i2, 8);
                    a9wpCYS2.IlzY9q(NypfFTf31);
                }
                ss1Var3 = ss1Var4;
                PoseTrack_uQ1bq0.ul9uLJUM(IIsICox, i4, dlg4i5, yll1s, z22, contains17, contains18, oeH2scV0n14, null, 0, false, null, contains19, contains20, (OeH2scV0n) NypfFTf31, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ6), a9wpCYS, 0, 0, 3840);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.O6GpiiET();
                i12 = -1175287085;
            } else {
                ss1Var3 = ss1Var17;
                i12 = -1175287085;
                a9wpCYS2.rinpGNjq6(-1175287085);
                a9wpCYS2.O6GpiiET();
            }
            a9wpCYS2.O6GpiiET();
        } else {
            a9wpCYS4.rinpGNjq6(-1160834234);
            String position = clntcv2m.getPosition();
            boolean HFMOOd6dn26 = a9wpCYS4.HFMOOd6dn(dlg4i) | a9wpCYS4.ADIKda(list2);
            Object NypfFTf32 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn26 || NypfFTf32 == ss1Var15) {
                NypfFTf32 = new Ubrh8(DataModel_i21, dlg4i, list2);
                a9wpCYS4.IlzY9q(NypfFTf32);
            }
            dLG4I dlg4i19 = (dLG4I) NypfFTf32;
            boolean contains21 = list2.contains(piPCnBQ);
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (set.contains((PiPCnBQ) it2.next())) {
                        z13 = true;
                        break;
                    }
                }
            }
            z13 = false;
            if (!list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (set2.contains((PiPCnBQ) it3.next())) {
                        z14 = true;
                        break;
                    }
                }
            }
            z14 = false;
            if (list2.isEmpty()) {
                i17 = 0;
            } else {
                Iterator it4 = list2.iterator();
                i17 = 0;
                while (it4.hasNext()) {
                    if (set2.contains((PiPCnBQ) it4.next()) && (i17 = i17 + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            boolean z23 = 1 <= i17 && i17 < list2.size();
            boolean HFMOOd6dn27 = a9wpCYS4.HFMOOd6dn(dlg4i) | a9wpCYS4.ADIKda(list2) | a9wpCYS4.l844Z(i);
            Object NypfFTf33 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn27 || NypfFTf33 == ss1Var15) {
                final int i29 = 2;
                NypfFTf33 = new OeH2scV0n() { // from class: X1gCJ
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i30 = i29;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        int i31 = i;
                        List list6 = list2;
                        dLG4I dlg4i20 = dlg4i;
                        switch (i30) {
                            case 0:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            case 1:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            case 2:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            default:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS4.IlzY9q(NypfFTf33);
            }
            OeH2scV0n oeH2scV0n15 = (OeH2scV0n) NypfFTf33;
            if (!list2.isEmpty()) {
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    if (set3.contains((PiPCnBQ) it5.next())) {
                        z15 = true;
                        break;
                    }
                }
            }
            z15 = false;
            if (!list2.isEmpty()) {
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    if (set4.contains((PiPCnBQ) it6.next())) {
                        dlg4i15 = dlg4i2;
                        z16 = true;
                        break;
                    }
                }
            }
            dlg4i15 = dlg4i2;
            z16 = false;
            boolean HFMOOd6dn28 = a9wpCYS4.HFMOOd6dn(dlg4i15) | a9wpCYS4.ADIKda(list2) | a9wpCYS4.l844Z(i);
            Object NypfFTf34 = a9wpCYS4.NypfFTf();
            if (HFMOOd6dn28 || NypfFTf34 == ss1Var15) {
                final int i30 = 3;
                NypfFTf34 = new OeH2scV0n() { // from class: X1gCJ
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i302 = i30;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        int i31 = i;
                        List list6 = list2;
                        dLG4I dlg4i20 = dlg4i15;
                        switch (i302) {
                            case 0:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            case 1:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            case 2:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                            default:
                                dlg4i20.invoke(list6.get(i31));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS4.IlzY9q(NypfFTf34);
            }
            ag92vGOx1 = ag92vGOx13;
            PoseTrack_uQ1bq0.UgSSdblux(position, list, i, dlg4i19, contains21, z13, z14, z23, oeH2scV0n15, z15, z16, (OeH2scV0n) NypfFTf34, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i15, (PiPCnBQ) list2.get(i)), null, a9wpCYS, 0, 0, 8192);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.O6GpiiET();
            ss1Var3 = ss1Var15;
            i12 = -1175287085;
        }
        if (z2) {
            ss1Var5 = ss1Var3;
            a9wpCYS2.rinpGNjq6(i12);
        } else {
            a9wpCYS2.rinpGNjq6(-1155363509);
            String ScstmC7 = Ads_z4 ? clntcv2m.ScstmC7() : clntcv2m.ZgRwyff();
            PiPCnBQ piPCnBQ7 = PiPCnBQ.SCALE_X;
            yLL1s whjgU5 = piPCnBQ7.whjgU();
            boolean z24 = piPCnBQ == piPCnBQ7;
            boolean contains22 = set.contains(piPCnBQ7);
            boolean contains23 = set2.contains(piPCnBQ7);
            boolean HFMOOd6dn29 = a9wpCYS2.HFMOOd6dn(dlg4i);
            Object NypfFTf35 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn29) {
                ss1Var11 = ss1Var3;
            } else {
                ss1Var11 = ss1Var3;
                if (NypfFTf35 != ss1Var11) {
                    OeH2scV0n oeH2scV0n16 = (OeH2scV0n) NypfFTf35;
                    boolean contains24 = set3.contains(piPCnBQ7);
                    boolean contains25 = set4.contains(piPCnBQ7);
                    HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(dlg4i2);
                    NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn3 || NypfFTf3 == ss1Var11) {
                        NypfFTf3 = new D8TBvZC(dlg4i2, 10);
                        a9wpCYS2.IlzY9q(NypfFTf3);
                    }
                    ss1 ss1Var18 = ss1Var11;
                    PoseTrack_uQ1bq0.ul9uLJUM(ScstmC7, i5, dlg4i6, whjgU5, z24, contains22, contains23, oeH2scV0n16, null, 0, false, null, contains24, contains25, (OeH2scV0n) NypfFTf3, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ7), a9wpCYS, 0, 0, 3840);
                    a9wpCYS2 = a9wpCYS;
                    if (Ads_z4) {
                        a9wpCYS2.rinpGNjq6(-1153828389);
                        String sqfTN7h = clntcv2m.sqfTN7h();
                        PiPCnBQ piPCnBQ8 = PiPCnBQ.SCALE_Y;
                        yLL1s whjgU6 = piPCnBQ8.whjgU();
                        boolean z25 = piPCnBQ == piPCnBQ8;
                        boolean contains26 = set.contains(piPCnBQ8);
                        boolean contains27 = set2.contains(piPCnBQ8);
                        boolean HFMOOd6dn30 = a9wpCYS2.HFMOOd6dn(dlg4i);
                        Object NypfFTf36 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn30) {
                            ss1Var12 = ss1Var18;
                        } else {
                            ss1Var12 = ss1Var18;
                            if (NypfFTf36 != ss1Var12) {
                                OeH2scV0n oeH2scV0n17 = (OeH2scV0n) NypfFTf36;
                                boolean contains28 = set3.contains(piPCnBQ8);
                                boolean contains29 = set4.contains(piPCnBQ8);
                                HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i2);
                                NypfFTf4 = a9wpCYS2.NypfFTf();
                                if (!HFMOOd6dn4 || NypfFTf4 == ss1Var12) {
                                    NypfFTf4 = new D8TBvZC(dlg4i2, 12);
                                    a9wpCYS2.IlzY9q(NypfFTf4);
                                }
                                ss1Var5 = ss1Var12;
                                PoseTrack_uQ1bq0.ul9uLJUM(sqfTN7h, i6, dlg4i7, whjgU6, z25, contains26, contains27, oeH2scV0n17, null, 0, false, null, contains28, contains29, (OeH2scV0n) NypfFTf4, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ8), a9wpCYS, 0, 0, 3840);
                                a9wpCYS2 = a9wpCYS;
                                a9wpCYS2.O6GpiiET();
                            }
                        }
                        NypfFTf36 = new D8TBvZC(dlg4i, 11);
                        a9wpCYS2.IlzY9q(NypfFTf36);
                        OeH2scV0n oeH2scV0n172 = (OeH2scV0n) NypfFTf36;
                        boolean contains282 = set3.contains(piPCnBQ8);
                        boolean contains292 = set4.contains(piPCnBQ8);
                        HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i2);
                        NypfFTf4 = a9wpCYS2.NypfFTf();
                        if (!HFMOOd6dn4) {
                        }
                        NypfFTf4 = new D8TBvZC(dlg4i2, 12);
                        a9wpCYS2.IlzY9q(NypfFTf4);
                        ss1Var5 = ss1Var12;
                        PoseTrack_uQ1bq0.ul9uLJUM(sqfTN7h, i6, dlg4i7, whjgU6, z25, contains26, contains27, oeH2scV0n172, null, 0, false, null, contains282, contains292, (OeH2scV0n) NypfFTf4, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ8), a9wpCYS, 0, 0, 3840);
                        a9wpCYS2 = a9wpCYS;
                        a9wpCYS2.O6GpiiET();
                    } else {
                        ss1Var5 = ss1Var18;
                        a9wpCYS2.rinpGNjq6(-1175287085);
                        a9wpCYS2.O6GpiiET();
                    }
                }
            }
            NypfFTf35 = new D8TBvZC(dlg4i, 9);
            a9wpCYS2.IlzY9q(NypfFTf35);
            OeH2scV0n oeH2scV0n162 = (OeH2scV0n) NypfFTf35;
            boolean contains242 = set3.contains(piPCnBQ7);
            boolean contains252 = set4.contains(piPCnBQ7);
            HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(dlg4i2);
            NypfFTf3 = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn3) {
            }
            NypfFTf3 = new D8TBvZC(dlg4i2, 10);
            a9wpCYS2.IlzY9q(NypfFTf3);
            ss1 ss1Var182 = ss1Var11;
            PoseTrack_uQ1bq0.ul9uLJUM(ScstmC7, i5, dlg4i6, whjgU5, z24, contains22, contains23, oeH2scV0n162, null, 0, false, null, contains242, contains252, (OeH2scV0n) NypfFTf3, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ7), a9wpCYS, 0, 0, 3840);
            a9wpCYS2 = a9wpCYS;
            if (Ads_z4) {
            }
        }
        a9wpCYS2.O6GpiiET();
        int i31 = i7 / 360;
        if ((i7 ^ 360) < 0 && i31 * 360 != i7) {
            i31--;
        }
        String ul9uLJUM2 = (Ads_z && z5) ? clntcv2m.ul9uLJUM() : clntcv2m.getRotation();
        if (i31 != 0) {
            ul9uLJUM2 = clntcv2m.nntB6(i31, ul9uLJUM2);
        }
        String str3 = ul9uLJUM2;
        ZD4P9q zD4P9q = ZD4P9q.UgSSdblux;
        if (z6) {
            a9wpCYS2.rinpGNjq6(-1151678012);
            boolean contains30 = list3.contains(piPCnBQ);
            if (!list3.isEmpty()) {
                Iterator it7 = list3.iterator();
                while (it7.hasNext()) {
                    if (set.contains((PiPCnBQ) it7.next())) {
                        z8 = true;
                        break;
                    }
                }
            }
            z8 = false;
            if (!list3.isEmpty()) {
                Iterator it8 = list3.iterator();
                while (it8.hasNext()) {
                    set5 = set2;
                    if (set5.contains((PiPCnBQ) it8.next())) {
                        z9 = true;
                        break;
                    }
                }
            }
            set5 = set2;
            z9 = false;
            if (list3.isEmpty()) {
                i16 = 0;
            } else {
                Iterator it9 = list3.iterator();
                i16 = 0;
                while (it9.hasNext()) {
                    if (set5.contains((PiPCnBQ) it9.next()) && (i16 = i16 + 1) < 0) {
                        oq9Xze3p.VIhQS3();
                        throw null;
                    }
                }
            }
            boolean z26 = 1 <= i16 && i16 < list3.size();
            if (!list3.isEmpty()) {
                Iterator it10 = list3.iterator();
                while (it10.hasNext()) {
                    if (set3.contains((PiPCnBQ) it10.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!list3.isEmpty()) {
                Iterator it11 = list3.iterator();
                while (it11.hasNext()) {
                    if (set4.contains((PiPCnBQ) it11.next())) {
                        z11 = true;
                        break;
                    }
                }
            }
            z11 = false;
            keVpa HFMOOd6dn31 = HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, (PiPCnBQ) list3.get(Ads_i8));
            boolean HFMOOd6dn32 = a9wpCYS2.HFMOOd6dn(dlg4i) | a9wpCYS2.ADIKda(list3);
            Object NypfFTf37 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn32) {
                ss1Var10 = ss1Var5;
            } else {
                ss1Var10 = ss1Var5;
                if (NypfFTf37 != ss1Var10) {
                    dLG4I dlg4i20 = (dLG4I) NypfFTf37;
                    HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.l844Z(Ads_i8);
                    NypfFTf = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn || NypfFTf == ss1Var10) {
                        final int i32 = 0;
                        NypfFTf = new OeH2scV0n() { // from class: X1gCJ
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i302 = i32;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i312 = Ads_i8;
                                List list6 = list3;
                                dLG4I dlg4i202 = dlg4i;
                                switch (i302) {
                                    case 0:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    case 1:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    case 2:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    default:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    OeH2scV0n oeH2scV0n18 = (OeH2scV0n) NypfFTf;
                    HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i2) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.l844Z(Ads_i8);
                    NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (!HFMOOd6dn2 || NypfFTf2 == ss1Var10) {
                        z12 = true;
                        final char c = 1 == true ? 1 : 0;
                        NypfFTf2 = new OeH2scV0n() { // from class: X1gCJ
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i302 = c;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                int i312 = Ads_i8;
                                List list6 = list3;
                                dLG4I dlg4i202 = dlg4i2;
                                switch (i302) {
                                    case 0:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    case 1:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    case 2:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                    default:
                                        dlg4i202.invoke(list6.get(i312));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    } else {
                        z12 = true;
                    }
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS2;
                    z7 = z12;
                    PoseTrack_uQ1bq0.UgSSdblux(str3, list4, Ads_i8, dlg4i20, contains30, z8, z9, z26, oeH2scV0n18, z10, z11, (OeH2scV0n) NypfFTf2, HFMOOd6dn31, zD4P9q, a9wpCYS6, 0, 3072, 0);
                    a9wpCYS3 = a9wpCYS6;
                    a9wpCYS3.O6GpiiET();
                    ss1Var7 = ss1Var10;
                    i13 = -1175287085;
                    i14 = 10;
                }
            }
            NypfFTf37 = new Ubrh8(10, dlg4i, list3);
            a9wpCYS2.IlzY9q(NypfFTf37);
            dLG4I dlg4i202 = (dLG4I) NypfFTf37;
            HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.l844Z(Ads_i8);
            NypfFTf = a9wpCYS2.NypfFTf();
            if (!HFMOOd6dn) {
            }
            final int i322 = 0;
            NypfFTf = new OeH2scV0n() { // from class: X1gCJ
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    int i302 = i322;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i312 = Ads_i8;
                    List list6 = list3;
                    dLG4I dlg4i2022 = dlg4i;
                    switch (i302) {
                        case 0:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        case 1:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        case 2:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        default:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                    }
                    return rHta768t;
                }
            };
            a9wpCYS2.IlzY9q(NypfFTf);
            OeH2scV0n oeH2scV0n182 = (OeH2scV0n) NypfFTf;
            HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i2) | a9wpCYS2.ADIKda(list3) | a9wpCYS2.l844Z(Ads_i8);
            NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn2) {
            }
            z12 = true;
            final int c2 = 1 == true ? 1 : 0;
            NypfFTf2 = new OeH2scV0n() { // from class: X1gCJ
                @Override // defpackage.OeH2scV0n
                public final Object f6rOkeW() {
                    int i302 = c2;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i312 = Ads_i8;
                    List list6 = list3;
                    dLG4I dlg4i2022 = dlg4i2;
                    switch (i302) {
                        case 0:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        case 1:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        case 2:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                        default:
                            dlg4i2022.invoke(list6.get(i312));
                            break;
                    }
                    return rHta768t;
                }
            };
            a9wpCYS2.IlzY9q(NypfFTf2);
            PoseTrack_A9wpCYS a9wpCYS62 = a9wpCYS2;
            z7 = z12;
            PoseTrack_uQ1bq0.UgSSdblux(str3, list4, Ads_i8, dlg4i202, contains30, z8, z9, z26, oeH2scV0n182, z10, z11, (OeH2scV0n) NypfFTf2, HFMOOd6dn31, zD4P9q, a9wpCYS62, 0, 3072, 0);
            a9wpCYS3 = a9wpCYS62;
            a9wpCYS3.O6GpiiET();
            ss1Var7 = ss1Var10;
            i13 = -1175287085;
            i14 = 10;
        } else {
            ss1 ss1Var19 = ss1Var5;
            z7 = true;
            a9wpCYS2.rinpGNjq6(-1149996913);
            yLL1s yll1s2 = new yLL1s(-3600, 3600);
            PiPCnBQ piPCnBQ9 = PiPCnBQ.ROTATION;
            boolean z27 = piPCnBQ == piPCnBQ9;
            boolean contains31 = set.contains(piPCnBQ9);
            boolean contains32 = set2.contains(piPCnBQ9);
            boolean contains33 = set3.contains(piPCnBQ9);
            boolean contains34 = set4.contains(piPCnBQ9);
            keVpa HFMOOd6dn33 = HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ9);
            boolean HFMOOd6dn34 = a9wpCYS2.HFMOOd6dn(dlg4i);
            Object NypfFTf38 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn34) {
                ss1Var6 = ss1Var19;
            } else {
                ss1Var6 = ss1Var19;
            }
            NypfFTf38 = new D8TBvZC(dlg4i, 13);
            a9wpCYS2.IlzY9q(NypfFTf38);
            OeH2scV0n oeH2scV0n19 = (OeH2scV0n) NypfFTf38;
            Object NypfFTf39 = a9wpCYS2.NypfFTf();
            if (NypfFTf39 == ss1Var6) {
                NypfFTf39 = new jIrlR(9);
                a9wpCYS2.IlzY9q(NypfFTf39);
            }
            dLG4I dlg4i21 = (dLG4I) NypfFTf39;
            boolean HFMOOd6dn35 = a9wpCYS2.HFMOOd6dn(dlg4i2);
            Object NypfFTf40 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn35 || NypfFTf40 == ss1Var6) {
                NypfFTf40 = new D8TBvZC(dlg4i2, 14);
                a9wpCYS2.IlzY9q(NypfFTf40);
            }
            ss1 ss1Var20 = ss1Var6;
            PoseTrack_uQ1bq0.ul9uLJUM(str3, i7, dlg4i8, yll1s2, z27, contains31, contains32, oeH2scV0n19, dlg4i21, 0, false, zD4P9q, contains33, contains34, (OeH2scV0n) NypfFTf40, HFMOOd6dn33, a9wpCYS, 100663296, 48, 1536);
            a9wpCYS3 = a9wpCYS;
            if (Ads_z) {
                a9wpCYS3.rinpGNjq6(-1148703965);
                String l844Z = clntcv2m.l844Z();
                yLL1s yll1s3 = new yLL1s(-3600, 3600);
                PiPCnBQ piPCnBQ10 = PiPCnBQ.ROTATION_X;
                boolean z28 = piPCnBQ == piPCnBQ10;
                boolean contains35 = set.contains(piPCnBQ10);
                boolean contains36 = set2.contains(piPCnBQ10);
                boolean contains37 = set3.contains(piPCnBQ10);
                boolean contains38 = set4.contains(piPCnBQ10);
                keVpa HFMOOd6dn36 = HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ10);
                boolean HFMOOd6dn37 = a9wpCYS3.HFMOOd6dn(dlg4i);
                Object NypfFTf41 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn37) {
                    ss1Var8 = ss1Var20;
                } else {
                    ss1Var8 = ss1Var20;
                }
                NypfFTf41 = new D8TBvZC(dlg4i, 15);
                a9wpCYS3.IlzY9q(NypfFTf41);
                OeH2scV0n oeH2scV0n20 = (OeH2scV0n) NypfFTf41;
                Object NypfFTf42 = a9wpCYS3.NypfFTf();
                if (NypfFTf42 == ss1Var8) {
                    i15 = 10;
                    NypfFTf42 = new jIrlR(i15);
                    a9wpCYS3.IlzY9q(NypfFTf42);
                } else {
                    i15 = 10;
                }
                dLG4I dlg4i22 = (dLG4I) NypfFTf42;
                boolean HFMOOd6dn38 = a9wpCYS3.HFMOOd6dn(dlg4i2);
                Object NypfFTf43 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn38 || NypfFTf43 == ss1Var8) {
                    NypfFTf43 = new D8TBvZC(dlg4i2, 16);
                    a9wpCYS3.IlzY9q(NypfFTf43);
                }
                ss1 ss1Var21 = ss1Var8;
                i14 = i15;
                PoseTrack_uQ1bq0.ul9uLJUM(l844Z, UI_i9, dlg4i9, yll1s3, z28, contains35, contains36, oeH2scV0n20, dlg4i22, 0, false, zD4P9q, contains37, contains38, (OeH2scV0n) NypfFTf43, HFMOOd6dn36, a9wpCYS, 100663296, 48, 1536);
                String ezDzCv67 = clntcv2m.ezDzCv6();
                yLL1s yll1s4 = new yLL1s(-3600, 3600);
                PiPCnBQ piPCnBQ11 = PiPCnBQ.ROTATION_Y;
                boolean z29 = piPCnBQ == piPCnBQ11;
                boolean contains39 = set.contains(piPCnBQ11);
                boolean contains40 = set2.contains(piPCnBQ11);
                boolean contains41 = set3.contains(piPCnBQ11);
                boolean contains42 = set4.contains(piPCnBQ11);
                keVpa HFMOOd6dn39 = HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ11);
                boolean HFMOOd6dn40 = a9wpCYS.HFMOOd6dn(dlg4i);
                Object NypfFTf44 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn40) {
                    ss1Var9 = ss1Var21;
                } else {
                    ss1Var9 = ss1Var21;
                }
                NypfFTf44 = new D8TBvZC(dlg4i, 17);
                a9wpCYS.IlzY9q(NypfFTf44);
                OeH2scV0n oeH2scV0n21 = (OeH2scV0n) NypfFTf44;
                Object NypfFTf45 = a9wpCYS.NypfFTf();
                if (NypfFTf45 == ss1Var9) {
                    NypfFTf45 = new jIrlR(11);
                    a9wpCYS.IlzY9q(NypfFTf45);
                }
                dLG4I dlg4i23 = (dLG4I) NypfFTf45;
                boolean HFMOOd6dn41 = a9wpCYS.HFMOOd6dn(dlg4i2);
                Object NypfFTf46 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn41 || NypfFTf46 == ss1Var9) {
                    NypfFTf46 = new D8TBvZC(dlg4i2, 18);
                    a9wpCYS.IlzY9q(NypfFTf46);
                }
                ss1Var7 = ss1Var9;
                PoseTrack_uQ1bq0.ul9uLJUM(ezDzCv67, i10, dlg4i10, yll1s4, z29, contains39, contains40, oeH2scV0n21, dlg4i23, 0, false, zD4P9q, contains41, contains42, (OeH2scV0n) NypfFTf46, HFMOOd6dn39, a9wpCYS, 100663296, 48, 1536);
                a9wpCYS3 = a9wpCYS;
                a9wpCYS3.O6GpiiET();
                i13 = -1175287085;
            } else {
                ss1Var7 = ss1Var20;
                i13 = -1175287085;
                i14 = 10;
                a9wpCYS3.rinpGNjq6(-1175287085);
                a9wpCYS3.O6GpiiET();
            }
            a9wpCYS3.O6GpiiET();
        }
        if (z2) {
            a9wpCYS3.rinpGNjq6(i13);
        } else {
            a9wpCYS3.rinpGNjq6(-1145872735);
            String Nx6I69Okh = clntcv2m.Nx6I69Okh();
            int round3 = Math.round(f * 100.0f);
            boolean HFMOOd6dn42 = a9wpCYS3.HFMOOd6dn(dlg4i11);
            Object NypfFTf47 = a9wpCYS3.NypfFTf();
            ss1 ss1Var22 = ss1Var7;
            if (HFMOOd6dn42 || NypfFTf47 == ss1Var22) {
                NypfFTf47 = new kk20T(dlg4i11, 9);
                a9wpCYS3.IlzY9q(NypfFTf47);
            }
            dLG4I dlg4i24 = (dLG4I) NypfFTf47;
            yLL1s yll1s5 = new yLL1s(0, 100);
            PiPCnBQ piPCnBQ12 = PiPCnBQ.OPACITY;
            if (piPCnBQ != piPCnBQ12) {
                z7 = false;
            }
            boolean contains43 = set.contains(piPCnBQ12);
            boolean contains44 = set2.contains(piPCnBQ12);
            boolean HFMOOd6dn43 = a9wpCYS3.HFMOOd6dn(dlg4i);
            Object NypfFTf48 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn43 || NypfFTf48 == ss1Var22) {
                NypfFTf48 = new D8TBvZC(dlg4i, 19);
                a9wpCYS3.IlzY9q(NypfFTf48);
            }
            OeH2scV0n oeH2scV0n22 = (OeH2scV0n) NypfFTf48;
            boolean contains45 = set3.contains(piPCnBQ12);
            boolean contains46 = set4.contains(piPCnBQ12);
            boolean HFMOOd6dn44 = a9wpCYS3.HFMOOd6dn(dlg4i2);
            Object NypfFTf49 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn44 || NypfFTf49 == ss1Var22) {
                NypfFTf49 = new D8TBvZC(dlg4i2, 20);
                a9wpCYS3.IlzY9q(NypfFTf49);
            }
            PoseTrack_uQ1bq0.ul9uLJUM(Nx6I69Okh, round3, dlg4i24, yll1s5, z7, contains43, contains44, oeH2scV0n22, null, 0, false, null, contains45, contains46, (OeH2scV0n) NypfFTf49, HFMOOd6dn(list2, z3, clntcv2m, list3, Ads_z, z5, Ads_z4, oeH2scV0n, dlg4i, i, bcoboemnl, oeH2scV0n2, oeH2scV0n3, z6, dlg4i12, dlg4i2, piPCnBQ12), a9wpCYS3, 0, 0, 3840);
        }
        a9wpCYS3.O6GpiiET();
        if (str == null) {
            a9wpCYS3.rinpGNjq6(-1144615686);
            a9wpCYS3.O6GpiiET();
        } else {
            a9wpCYS3.rinpGNjq6(-1144615685);
            DataModel_V5wTnZ v5wTnZ4 = XcKdE5p6S.f6rOkeW;
            PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(ag92vGOx1, 4.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(i14), null, null, null, 0L, null, 0L, 2, false, 2, 0, null, null, a9wpCYS3, 25008, 24960, 241640);
            a9wpCYS.O6GpiiET();
        }
        a9wpCYS.rGxYDgGQl();
        a9wpCYS.O6GpiiET();
    }

    public static long lfEweIeJ(ByteBuffer byteBuffer) {
        long nccOKIk2y = nccOKIk2y(byteBuffer) << 32;
        if (nccOKIk2y >= 0) {
            return nccOKIk2y(byteBuffer) + nccOKIk2y;
        }
        MLInfer_w0AmcI.QVd7WzeM("I don't know how to deal with UInt64! long Net_is not sufficient and I don't want to use BigInt");
        return 0L;
    }

    public static long nccOKIk2y(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    public static final int pCMOplmOO(float[] fArr) {
        int i = 0;
        if (fArr.length < 16) {
            return 0;
        }
        int i2 = (fArr[0] == 1.0f && fArr[1] == TimelineKeyframeEngine.ezDzCv6 && fArr[2] == TimelineKeyframeEngine.ezDzCv6 && fArr[4] == TimelineKeyframeEngine.ezDzCv6 && fArr[5] == 1.0f && fArr[6] == TimelineKeyframeEngine.ezDzCv6 && fArr[8] == TimelineKeyframeEngine.ezDzCv6 && fArr[9] == TimelineKeyframeEngine.ezDzCv6 && fArr[10] == 1.0f) ? 1 : 0;
        if (fArr[12] == TimelineKeyframeEngine.ezDzCv6 && fArr[13] == TimelineKeyframeEngine.ezDzCv6 && fArr[14] == TimelineKeyframeEngine.ezDzCv6 && fArr[15] == 1.0f) {
            i = 1;
        }
        return (i2 << 1) | i;
    }

    public static final PoseTrack_NaYVBm qLct9R1Ik(Graphics_h389aFrbM h389afrbm, int i) {
        Object obj;
        Iterator<T> it = h389afrbm.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((MKA2OqNGg) ((Map.Entry) obj).getKey()).AAWjF6fH == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (PoseTrack_NaYVBm) entry.getValue();
        }
        return null;
    }

    public static void rDKpR1(int i, String str) {
        if (i >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 29 + String.valueOf(i).length());
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static final void rGxYDgGQl(Spannable spannable, long j, RIs4oPKOG rIs4oPKOG, int i, int i2) {
        long whjgU = zqRE0.whjgU(j);
        if (w7oyHK.f6rOkeW(whjgU, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(ModelVideoImportPipeline.JYycKj(rIs4oPKOG.RB9Whqf(j)), false), i, i2, 33);
        } else if (w7oyHK.f6rOkeW(whjgU, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(zqRE0.ezDzCv6(j)), i, i2, 33);
        }
    }

    public static final void rj2oTU(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(Timeline_an1.nRQYckxJL(j)), i, i2, 33);
        }
    }

    public static final String u7AVZt5(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static final void ul9uLJUM(final String str, final int i, final dLG4I dlg4i, final int i2, final dLG4I dlg4i2, final int i3, final dLG4I dlg4i3, final int i4, final dLG4I dlg4i4, final boolean Ads_z, final OeH2scV0n oeH2scV0n, final int i5, final dLG4I dlg4i5, final boolean z2, final OeH2scV0n oeH2scV0n2, final boolean z3, final OeH2scV0n oeH2scV0n3, final dLG4I dlg4i6, final boolean Ads_z4, final boolean z5, final int i6, final dLG4I dlg4i7, final int i7, final dLG4I dlg4i8, final int Ads_i8, final dLG4I dlg4i9, final float f, final dLG4I dlg4i10, final float f2, final dLG4I dlg4i11, final float f3, final dLG4I dlg4i12, final HZG6iE9 hZG6iE9, final OeH2scV0n oeH2scV0n4, final DzgBfVgY dzgBfVgY, final long j, final Set set, final Set set2, final Set set3, final Set set4, final dLG4I dlg4i13, final PiPCnBQ piPCnBQ, final dLG4I dlg4i14, final HZG6iE9 hZG6iE92, final String str2, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int UI_i9) {
        ss1 ss1Var;
        bcOBOeMNL bcoboemnl;
        boolean z6;
        yLL1s yll1s;
        int i10;
        List LjzdkTaiR;
        int i11;
        int i12;
        boolean z7;
        String str3;
        OeH2scV0n oeH2scV0n5;
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        dlg4i5.getClass();
        dlg4i10.getClass();
        dlg4i11.getClass();
        dlg4i12.getClass();
        oeH2scV0n4.getClass();
        a9wpCYS.tGbU5au(120766742);
        int i13 = UI_i9 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16);
        boolean ADIKda = a9wpCYS.ADIKda(dlg4i);
        int i14 = Token.CATCH;
        int i15 = i13 | (ADIKda ? 256 : 128) | (a9wpCYS.l844Z(i2) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192);
        boolean l844Z = a9wpCYS.l844Z(i3);
        int i16 = Parser.ARGC_LIMIT;
        int i17 = i15 | (l844Z ? 131072 : 65536) | (a9wpCYS.ADIKda(dlg4i3) ? 1048576 : 524288) | (a9wpCYS.l844Z(i4) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i4) ? 67108864 : 33554432) | (a9wpCYS.pCMOplmOO(Ads_z) ? 536870912 : 268435456);
        int i18 = (a9wpCYS.ADIKda(oeH2scV0n) ? (char) 4 : (char) 2) | (a9wpCYS.l844Z(i5) ? ' ' : (char) 16) | (a9wpCYS.ADIKda(dlg4i5) ? 256 : 128) | (a9wpCYS.pCMOplmOO(z2) ? 2048 : 1024) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 16384 : 8192) | (a9wpCYS.pCMOplmOO(z3) ? 131072 : 65536) | (a9wpCYS.ADIKda(oeH2scV0n3) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i6) ? 8388608 : 4194304) | (a9wpCYS.pCMOplmOO(Ads_z4) ? 67108864 : 33554432) | (a9wpCYS.pCMOplmOO(z5) ? 536870912 : 268435456);
        int i19 = (a9wpCYS.l844Z(i6) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(dlg4i7) ? ' ' : (char) 16) | (a9wpCYS.l844Z(i7) ? 256 : 128) | (a9wpCYS.ADIKda(dlg4i8) ? (char) 2048 : (char) 1024) | (a9wpCYS.l844Z(Ads_i8) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i9) ? 131072 : 65536) | (a9wpCYS.ul9uLJUM(f) ? 1048576 : 524288) | (a9wpCYS.ADIKda(dlg4i10) ? 8388608 : 4194304) | (a9wpCYS.ul9uLJUM(f2) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i11) ? 536870912 : 268435456);
        int i20 = 3072 | (a9wpCYS.ul9uLJUM(f3) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(dlg4i12) ? 32 : 16) | (a9wpCYS.ADIKda(hZG6iE9) ? 256 : 128) | (a9wpCYS.HFMOOd6dn(dzgBfVgY) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 131072 : 65536) | (a9wpCYS.ADIKda(set) ? (char) 0 : (char) 0) | (a9wpCYS.ADIKda(set2) ? (char) 0 : (char) 0) | (a9wpCYS.ADIKda(set3) ? (char) 0 : (char) 0);
        int DataModel_i21 = 3072 | (a9wpCYS.ADIKda(set4) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i13) ? 32 : 16);
        if (a9wpCYS.l844Z(piPCnBQ == null ? -1 : piPCnBQ.ordinal())) {
            i14 = 256;
        }
        int i22 = DataModel_i21 | i14 | (a9wpCYS.ADIKda(hZG6iE92) ? 16384 : 8192);
        if (a9wpCYS.HFMOOd6dn(str2)) {
            i16 = 131072;
        }
        int i23 = i22 | i16 | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i17 & 1, ((i17 & 306783379) == 306783378 && (i18 & 306783379) == 306783378 && (i19 & 306783379) == 306783378 && (i20 & 306783379) == 306783378 && (i23 & 599187) == 599186) ? false : true)) {
            a9wpCYS.nRQYckxJL();
            if ((UI_i9 & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var2 = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var2) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(0);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            boolean z8 = ((Number) bcoboemnl2.getValue()).intValue() == 1 && !z5;
            Boolean valueOf = Boolean.valueOf(z8);
            boolean pCMOplmOO = a9wpCYS.pCMOplmOO(z8);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (pCMOplmOO || NypfFTf2 == ss1Var2) {
                NypfFTf2 = new tWZdrgNAJ(23, z8);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(valueOf, (dLG4I) NypfFTf2, a9wpCYS);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var2) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == ss1Var2) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            final bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == ss1Var2) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) NypfFTf5;
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            if (NypfFTf6 == ss1Var2) {
                ss1Var = ss1Var2;
                NypfFTf6 = new IrrSe(bcoboemnl3, bcoboemnl5, skjdi, 3);
                a9wpCYS.IlzY9q(NypfFTf6);
            } else {
                ss1Var = ss1Var2;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf6, str);
            if (Ads_z4 || z5) {
                bcoboemnl = bcoboemnl5;
                z6 = true;
            } else {
                bcoboemnl = bcoboemnl5;
                z6 = false;
            }
            final List w1oFEcp8 = z6 ? oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y, PiPCnBQ.POSITION_Z) : oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y);
            yLL1s whjgU = PiPCnBQ.POSITION_X.whjgU();
            keVpa yzolvGg = Timeline_xc1.yzolvGg();
            final boolean z9 = z6;
            final bcOBOeMNL bcoboemnl6 = bcoboemnl;
            yzolvGg.add(new ViP2EXHg("X", i, whjgU, dlg4i));
            yzolvGg.add(new ViP2EXHg("Y", i2, whjgU, dlg4i2));
            if (z9) {
                yzolvGg.add(new ViP2EXHg("Z", i6, whjgU, dlg4i7));
            }
            final keVpa AAWjF6fH = Timeline_xc1.AAWjF6fH(yzolvGg);
            int indexOf = w1oFEcp8.indexOf(piPCnBQ);
            if (indexOf < 0) {
                indexOf = 0;
            }
            if (z9) {
                yll1s = whjgU;
                i10 = indexOf;
                LjzdkTaiR = oq9Xze3p.w1oFEcp8(PiPCnBQ.ROTATION_X, PiPCnBQ.ROTATION_Y, PiPCnBQ.ROTATION);
            } else {
                yll1s = whjgU;
                i10 = indexOf;
                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(PiPCnBQ.ROTATION);
            }
            keVpa yzolvGg2 = Timeline_xc1.yzolvGg();
            if (z9) {
                i11 = 3600;
                i12 = 1;
                yzolvGg2.add(new ViP2EXHg("X", i7, new yLL1s(-3600, 3600, 1), dlg4i8));
                yzolvGg2.add(new ViP2EXHg("Y", Ads_i8, new yLL1s(-3600, 3600, 1), dlg4i9));
            } else {
                i11 = 3600;
                i12 = 1;
            }
            yzolvGg2.add(new ViP2EXHg("Z", i5, new yLL1s(-3600, i11, i12), dlg4i5));
            final keVpa AAWjF6fH2 = Timeline_xc1.AAWjF6fH(yzolvGg2);
            int indexOf2 = LjzdkTaiR.indexOf(piPCnBQ);
            final int i24 = indexOf2 < 0 ? 0 : indexOf2;
            final boolean z10 = z9 && !z3;
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                z7 = w1oFEcp8.contains(piPCnBQ);
            } else {
                z7 = true;
                if (((Number) bcoboemnl2.getValue()).intValue() != 1 || z5 ? !(w1oFEcp8.contains(piPCnBQ) || LjzdkTaiR.contains(piPCnBQ) || (!z5 && (piPCnBQ == PiPCnBQ.OPACITY || piPCnBQ == PiPCnBQ.SCALE_X || (!Ads_z && piPCnBQ == PiPCnBQ.SCALE_Y)))) : !(piPCnBQ == PiPCnBQ.ANCHOR_X || piPCnBQ == PiPCnBQ.ANCHOR_Y)) {
                    z7 = false;
                }
            }
            String rotation = (!w1oFEcp8.contains(piPCnBQ) || z2) ? (LjzdkTaiR.contains(piPCnBQ) && z10) ? clntcv2m.getRotation() : dzgBfVgY != null ? dzgBfVgY.getLabel() : null : clntcv2m.getPosition();
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(2030991146, new PoseTrack_lAzwWBu5(clntcv2m, bcoboemnl2, 11), a9wpCYS);
            if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(-1409507816);
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                str3 = rotation;
                if (NypfFTf7 == ss1Var) {
                    NypfFTf7 = new SLcHJ8(bcoboemnl3, 3);
                    a9wpCYS.IlzY9q(NypfFTf7);
                }
                a9wpCYS.VqSO4Lt(false);
                oeH2scV0n5 = (OeH2scV0n) NypfFTf7;
            } else {
                str3 = rotation;
                a9wpCYS.rinpGNjq6(-1409481529);
                a9wpCYS.VqSO4Lt(false);
                oeH2scV0n5 = null;
            }
            final List list = LjzdkTaiR;
            final boolean z11 = z7;
            final String str4 = str3;
            final int i25 = i10;
            final boolean z12 = z10;
            final yLL1s yll1s2 = yll1s;
            Timeline_UIHeku9.whjgU(oeH2scV0n4, xxxbs8, oeH2scV0n5, EffectDef_ahYTF0COw.ABtCvv(2068364206, new GDlMcAC() { // from class: Arcr7h
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    PoseTrack_jmuqr jmuqrVar;
                    List list2;
                    PoseTrack_jmuqr jmuqrVar2 = (PoseTrack_jmuqr) obj;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    jmuqrVar2.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar2) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        Integer valueOf2 = Integer.valueOf(((Number) bcoboemnl2.getValue()).intValue());
                        bcOBOeMNL bcoboemnl7 = bcoboemnl3;
                        Boolean bool = (Boolean) bcoboemnl7.getValue();
                        bool.booleanValue();
                        boolean z13 = z2;
                        Boolean valueOf3 = Boolean.valueOf(z13);
                        boolean z14 = z3;
                        Boolean valueOf4 = Boolean.valueOf(z14);
                        boolean z15 = Ads_z;
                        Boolean valueOf5 = Boolean.valueOf(z15);
                        boolean z16 = z9;
                        Boolean valueOf6 = Boolean.valueOf(z16);
                        String str5 = str;
                        PiPCnBQ piPCnBQ2 = piPCnBQ;
                        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(str5, valueOf2, bool, piPCnBQ2, valueOf3, valueOf4, valueOf5, valueOf6);
                        boolean z17 = z11;
                        String str6 = z17 ? str4 : null;
                        if (z17) {
                            jmuqrVar = jmuqrVar2;
                            list2 = PoseTrack_WFQv2VwP.HFMOOd6dn(w1oFEcp8, z13, clntcv2m, list, z16, z14, z15, oeH2scV0n2, dlg4i14, i25, bcoboemnl7, oeH2scV0n3, oeH2scV0n, z12, dlg4i6, dlg4i13, piPCnBQ2);
                        } else {
                            jmuqrVar = jmuqrVar2;
                            list2 = iSrlW8ZYG.ADIKda;
                        }
                        PoseTrack_jmuqr jmuqrVar3 = jmuqrVar;
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar3, DzgBfVgY.this, j, 1L, w1oFEcp82, str6, list2, null, a9wpCYS2, intValue & 14, 64);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), (((Boolean) bcoboemnl3.getValue()).booleanValue() || z5) ? null : ABtCvv, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1152124937, new GDlMcAC() { // from class: vaV6i
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    int intValue = ((Integer) obj3).intValue();
                    PoseTrack_WFQv2VwP.l844Z(AAWjF6fH, z9, dlg4i14, w1oFEcp8, z5, bcoboemnl3, bcoboemnl6, bcoboemnl4, bcoboemnl2, z2, clntcv2m, i25, piPCnBQ, dlg4i13, i, dlg4i, yll1s2, set2, set, set3, set4, i2, dlg4i2, i6, dlg4i7, Ads_z, i3, dlg4i3, i4, dlg4i4, i5, z3, z10, list, i24, AAWjF6fH2, dlg4i5, i7, dlg4i8, Ads_i8, dlg4i9, f, dlg4i10, str2, oeH2scV0n2, oeH2scV0n3, oeH2scV0n, dlg4i6, f2, dlg4i11, f3, dlg4i12, hZG6iE9, hZG6iE92, (PoseTrack_jmuqr) obj, (PoseTrack_A9wpCYS) obj2, intValue);
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i23 >> 15) & Token.DOT), 224);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(str, i, dlg4i, i2, dlg4i2, i3, dlg4i3, i4, dlg4i4, Ads_z, oeH2scV0n, i5, dlg4i5, z2, oeH2scV0n2, z3, oeH2scV0n3, dlg4i6, Ads_z4, z5, i6, dlg4i7, i7, dlg4i8, Ads_i8, dlg4i9, f, dlg4i10, f2, dlg4i11, f3, dlg4i12, hZG6iE9, oeH2scV0n4, dzgBfVgY, j, set, set2, set3, set4, dlg4i13, piPCnBQ, dlg4i14, hZG6iE92, str2, xxxbs8, UI_i9) { // from class: B2WwYG
                public final /* synthetic */ dLG4I A05T2PMh;
                public final /* synthetic */ int AAWjF6fH;
                public final /* synthetic */ Set ABtCvv;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ float BeCsUfuE;
                public final /* synthetic */ dLG4I DeqBrqJkz;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ Set EdgpIq;
                public final /* synthetic */ float HyZdy;
                public final /* synthetic */ dLG4I IexGxNR;
                public final /* synthetic */ int JDp16;
                public final /* synthetic */ dLG4I Je7HgT;
                public final /* synthetic */ int K9OlLG;
                public final /* synthetic */ OeH2scV0n LjzdkTaiR;
                public final /* synthetic */ int LyrUgTu;
                public final /* synthetic */ long NypfFTf;
                public final /* synthetic */ float Nz1TwXGk;
                public final /* synthetic */ dLG4I O6GpiiET;
                public final /* synthetic */ dLG4I QVd7WzeM;
                public final /* synthetic */ xxxBs8 QsFrG;
                public final /* synthetic */ Set UhKhm3qDn;
                public final /* synthetic */ PiPCnBQ VIhQS3;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ int YjE2wtb2;
                public final /* synthetic */ boolean efpUr;
                public final /* synthetic */ dLG4I j8bBm6Bc;
                public final /* synthetic */ dLG4I jFnKp;
                public final /* synthetic */ boolean kYyJL6z;
                public final /* synthetic */ int lfEweIeJ;
                public final /* synthetic */ HZG6iE9 nRQYckxJL;
                public final /* synthetic */ dLG4I nccOKIk2y;
                public final /* synthetic */ HZG6iE9 nxY6Wnl;
                public final /* synthetic */ boolean qLct9R1Ik;
                public final /* synthetic */ dLG4I rDKpR1;
                public final /* synthetic */ int rGxYDgGQl;
                public final /* synthetic */ OeH2scV0n rj2oTU;
                public final /* synthetic */ OeH2scV0n u7AVZt5;
                public final /* synthetic */ DzgBfVgY udFZ2CUi;
                public final /* synthetic */ boolean v1apS;
                public final /* synthetic */ String vm8bbaTX;
                public final /* synthetic */ OeH2scV0n vnhhF08tq;
                public final /* synthetic */ Set w1oFEcp8;
                public final /* synthetic */ dLG4I wDcZsq;
                public final /* synthetic */ boolean wG8XtF;
                public final /* synthetic */ dLG4I wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    PoseTrack_WFQv2VwP.ul9uLJUM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final double[] v1apS(double[] dArr, double[] dArr2) {
        double d = dArr[1];
        double d2 = dArr2[2];
        double d3 = dArr[2];
        double d4 = dArr2[1];
        double d5 = dArr2[0];
        double d6 = dArr[0];
        return new double[]{(d * d2) - (d3 * d4), (d3 * d5) - (d2 * d6), (d6 * d4) - (d * d5)};
    }

    public static boolean wDcZsq(String str) {
        int length = str.length();
        int i = 0;
        while (i != length) {
            char charAt = str.charAt(i);
            int i2 = i + 1;
            if (!Character.isSurrogate(charAt)) {
                i = i2;
            } else {
                if (Character.isLowSurrogate(charAt) || i2 == length || !Character.isLowSurrogate(str.charAt(i2))) {
                    return false;
                }
                i += 2;
            }
        }
        return true;
    }

    public static void wG8XtF(Object obj) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final float wZgCypW(long j, float f, RIs4oPKOG rIs4oPKOG) {
        float ezDzCv6;
        long whjgU = zqRE0.whjgU(j);
        if (w7oyHK.f6rOkeW(whjgU, 4294967296L)) {
            if (rIs4oPKOG.QsFrG() <= 1.05d) {
                return rIs4oPKOG.RB9Whqf(j);
            }
            ezDzCv6 = zqRE0.ezDzCv6(j) / zqRE0.ezDzCv6(rIs4oPKOG.vnhhF08tq(f));
        } else {
            if (!w7oyHK.f6rOkeW(whjgU, 8589934592L)) {
                return Float.NaN;
            }
            ezDzCv6 = zqRE0.ezDzCv6(j);
        }
        return ezDzCv6 * f;
    }

    public static final void whjgU(final WcEWMG wcEWMG, final GkvO8DQb gkvO8DQb, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        WcEWMG wcEWMG2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        fGWhN fgwhn;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        bcOBOeMNL bcoboemnl;
        eCD0vO1o ecd0vo1o;
        eCD0vO1o ecd0vo1o2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        wcEWMG.getClass();
        gkvO8DQb.getClass();
        a9wpCYS2.tGbU5au(414036544);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS2.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            vGids f6rOkeW2 = gkvO8DQb.f6rOkeW();
            if (f6rOkeW2 == null) {
                v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    final int i3 = 0;
                    hZG6iE9 = new HZG6iE9(wcEWMG, gkvO8DQb, xxxbs8, i, i3) { // from class: kk6Hr
                        public final /* synthetic */ WcEWMG AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ xxxBs8 ETXmI;
                        public final /* synthetic */ GkvO8DQb QVd7WzeM;

                        {
                            this.ADIKda = i3;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj, Object obj2) {
                            int i4 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            xxxBs8 xxxbs82 = this.ETXmI;
                            GkvO8DQb gkvO8DQb2 = this.QVd7WzeM;
                            WcEWMG wcEWMG3 = this.AAWjF6fH;
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                            ((Integer) obj2).getClass();
                            switch (i4) {
                                case 0:
                                    PoseTrack_WFQv2VwP.whjgU(wcEWMG3, gkvO8DQb2, xxxbs82, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                                    break;
                                default:
                                    PoseTrack_WFQv2VwP.whjgU(wcEWMG3, gkvO8DQb2, xxxbs82, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            QoGMi UgSSdblux = wcEWMG.UgSSdblux();
            wrznDVW wrzndvw = (wrznDVW) UgSSdblux.whjgU.get(f6rOkeW2.whjgU);
            fGWhN ezDzCv6 = (wrzndvw == null || (ecd0vo1o2 = wrzndvw.VqSO4Lt) == null) ? null : ecd0vo1o2.ezDzCv6(f6rOkeW2.ezDzCv6);
            DataModel_yluye yluyeVar = (DataModel_yluye) f6rOkeW2.ETXmI.getValue();
            if (yluyeVar != null) {
                String str = (String) yluyeVar.ADIKda;
                String str2 = (String) yluyeVar.AAWjF6fH;
                wrznDVW wrzndvw2 = (wrznDVW) UgSSdblux.whjgU.get(str);
                fgwhn = (wrzndvw2 == null || (ecd0vo1o = wrzndvw2.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(str2);
            } else {
                fgwhn = null;
            }
            StringBuilder sb = new StringBuilder();
            String str3 = ezDzCv6 != null ? ezDzCv6.whjgU : null;
            if (str3 == null) {
                str3 = "";
            }
            sb.append(clntcv2m.G8oeKjbx(str3, PoseTrack_HQZUzW.efpUr(f6rOkeW2.ul9uLJUM)));
            if (fgwhn != null) {
                sb.append("  ×  " + fgwhn.whjgU + " = " + PoseTrack_HQZUzW.efpUr(f6rOkeW2.yzolvGg.HFMOOd6dn()));
            }
            String sb2 = sb.toString();
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(K1RHrz.O6GpiiET(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(xxxbs8, 8.0f, 8.0f, 8.0f, TimelineKeyframeEngine.ezDzCv6, 8), TimelineKeyframeEngine.ezDzCv6, 520.0f, 1), 1.0f), kw71SC.whjgU(12.0f));
            long ezDzCv62 = FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.94f);
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_merbN6e.K9OlLG(MediaCodec_X5PRUel.whjgU(kYyJL6z, ezDzCv62, tkgrjv)), 10.0f, 8.0f);
            fGWhN fgwhn2 = fgwhn;
            int i4 = 3;
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i4, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi4);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i4, Ads_b)), rn7KVJ, a9wpCYS2, 54);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 10.0f), kw71SC.f6rOkeW), XcKdE5p6S.efpUr, tkgrjv), a9wpCYS2, 0);
            long j = XcKdE5p6S.IexGxNR;
            long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(12);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            AudioDecodeAAC_Merged.pCMOplmOO(sb2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, kYyJL6z2, zSYDwg6, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 28032, 992);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                kJ6awnFR5 = kJ6awnFR52;
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                kJ6awnFR5 = kJ6awnFR52;
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW5);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                b4nhmkOZi = b4nhmkOZi4;
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi);
            } else {
                b4nhmkOZi = b4nhmkOZi4;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg4);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH4);
            String ETXmI = fgwhn2 != null ? lwH0w.ETXmI("× ", fgwhn2.whjgU) : clntcv2m.fYUvDJ();
            boolean Ads_z = fgwhn2 != null;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == obj) {
                bcoboemnl = bcoboemnl2;
                NypfFTf2 = new WLwdfdEN(bcoboemnl, 9);
                a9wpCYS2.IlzY9q(NypfFTf2);
            } else {
                bcoboemnl = bcoboemnl2;
            }
            f6rOkeW(384, a9wpCYS2, (OeH2scV0n) NypfFTf2, ETXmI, Ads_z);
            boolean booleanValue = ((Boolean) bcoboemnl.getValue()).booleanValue();
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == obj) {
                NypfFTf3 = new WLwdfdEN(bcoboemnl, 10);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bXf5na.f6rOkeW(booleanValue, (OeH2scV0n) NypfFTf3, null, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(-1400079676, new PoseTrack_UUMcju(UgSSdblux, f6rOkeW2, fgwhn2, wcEWMG, gkvO8DQb, clntcv2m, bcoboemnl), a9wpCYS2), a9wpCYS2, 48, 2044);
            a9wpCYS2.VqSO4Lt(true);
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            String FHhCT8TJV = clntcv2m.FHhCT8TJV();
            int i5 = i2 & 14;
            boolean ADIKda = a9wpCYS2.ADIKda(gkvO8DQb) | (i5 == 4);
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (ADIKda || NypfFTf4 == obj) {
                wcEWMG2 = wcEWMG;
                NypfFTf4 = new NjTMcn(wcEWMG2, 12, gkvO8DQb);
                a9wpCYS2.IlzY9q(NypfFTf4);
            } else {
                wcEWMG2 = wcEWMG;
            }
            f6rOkeW(48, a9wpCYS2, (OeH2scV0n) NypfFTf4, FHhCT8TJV, false);
            String EK0fh = clntcv2m.EK0fh();
            boolean ADIKda2 = a9wpCYS2.ADIKda(gkvO8DQb) | (i5 == 4) | a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf5 == obj) {
                NypfFTf5 = new GLRender_XMYt1(13, wcEWMG2, gkvO8DQb, clntcv2m);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            f6rOkeW(48, a9wpCYS2, (OeH2scV0n) NypfFTf5, EK0fh, true);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            wcEWMG2 = wcEWMG;
            a9wpCYS2.VIhQS3();
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i6 = 1;
            final WcEWMG wcEWMG3 = wcEWMG2;
            hZG6iE9 = new HZG6iE9(wcEWMG3, gkvO8DQb, xxxbs8, i, i6) { // from class: kk6Hr
                public final /* synthetic */ WcEWMG AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ xxxBs8 ETXmI;
                public final /* synthetic */ GkvO8DQb QVd7WzeM;

                {
                    this.ADIKda = i6;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj22) {
                    int i42 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    xxxBs8 xxxbs82 = this.ETXmI;
                    GkvO8DQb gkvO8DQb2 = this.QVd7WzeM;
                    WcEWMG wcEWMG32 = this.AAWjF6fH;
                    PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                    ((Integer) obj22).getClass();
                    switch (i42) {
                        case 0:
                            PoseTrack_WFQv2VwP.whjgU(wcEWMG32, gkvO8DQb2, xxxbs82, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                            break;
                        default:
                            PoseTrack_WFQv2VwP.whjgU(wcEWMG32, gkvO8DQb2, xxxbs82, a9wpCYS3, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static int yzolvGg(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }
}
