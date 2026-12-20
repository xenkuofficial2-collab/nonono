package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_ySJ5HDW implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_ySJ5HDW(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        String HFMOOd6dn;
        String jFnKp;
        String str;
        String str2;
        String rj2oTU;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                SLvc5Mh sLvc5Mh = (SLvc5Mh) obj;
                jKCVpB2J jkcvpb2j = AndroidCompositionLocals_androidKt.whjgU;
                sLvc5Mh.getClass();
                if (!((Context) EffectDef_IbZHUkiv.WfEYtijf(sLvc5Mh, jkcvpb2j)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    Pis48.f6rOkeW.getClass();
                    break;
                } else {
                    break;
                }
            case 3:
                E4sIsMJ e4sIsMJ = (E4sIsMJ) obj;
                e4sIsMJ.getClass();
                if (!(e4sIsMJ instanceof up247)) {
                    if (!(e4sIsMJ instanceof oOxiq)) {
                        if (!(e4sIsMJ instanceof FukqocW5q)) {
                            if (!(e4sIsMJ instanceof M5E9jh)) {
                                if (!(e4sIsMJ instanceof oKLLT)) {
                                    Analytics_hLre3N.ADIKda();
                                    break;
                                } else {
                                    oKLLT okllt = (oKLLT) e4sIsMJ;
                                    HFMOOd6dn = EffectDef_VVuLd.HFMOOd6dn(okllt.whjgU);
                                    jFnKp = EffectDef_VVuLd.jFnKp(okllt.f6rOkeW);
                                    str = "step:on=";
                                    str2 = ",fps=";
                                }
                            } else {
                                M5E9jh m5E9jh = (M5E9jh) e4sIsMJ;
                                HFMOOd6dn = EffectDef_VVuLd.HFMOOd6dn(m5E9jh.whjgU);
                                jFnKp = m5E9jh.f6rOkeW.ADIKda;
                                str = "loop:on=";
                                str2 = ",k=";
                            }
                            break;
                        } else {
                            FukqocW5q fukqocW5q = (FukqocW5q) e4sIsMJ;
                            String HFMOOd6dn2 = EffectDef_VVuLd.HFMOOd6dn(fukqocW5q.l844Z);
                            String jFnKp2 = EffectDef_VVuLd.jFnKp(fukqocW5q.f6rOkeW);
                            String jFnKp3 = EffectDef_VVuLd.jFnKp(fukqocW5q.whjgU);
                            String jFnKp4 = EffectDef_VVuLd.jFnKp(fukqocW5q.ezDzCv6);
                            int i2 = fukqocW5q.ul9uLJUM;
                            StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("osc:on=", HFMOOd6dn2, ",a=", jFnKp2, ",f=");
                            x81uH1X.O6GpiiET(kYyJL6z, jFnKp3, ",ph=", jFnKp4, ",ax=");
                            kYyJL6z.append(i2);
                            break;
                        }
                    } else {
                        oOxiq ooxiq = (oOxiq) e4sIsMJ;
                        String HFMOOd6dn3 = EffectDef_VVuLd.HFMOOd6dn(ooxiq.l844Z);
                        String jFnKp5 = EffectDef_VVuLd.jFnKp(ooxiq.f6rOkeW);
                        String jFnKp6 = EffectDef_VVuLd.jFnKp(ooxiq.whjgU);
                        int i3 = ooxiq.ezDzCv6;
                        int i4 = ooxiq.ul9uLJUM;
                        StringBuilder kYyJL6z2 = H6OWkXZ5h.kYyJL6z("noise:on=", HFMOOd6dn3, ",f=", jFnKp5, ",a=");
                        kYyJL6z2.append(jFnKp6);
                        kYyJL6z2.append(",s=");
                        kYyJL6z2.append(i3);
                        kYyJL6z2.append(",ax=");
                        kYyJL6z2.append(i4);
                        break;
                    }
                } else {
                    up247 up247Var = (up247) e4sIsMJ;
                    v88DkvF v88dkvf = up247Var.ezDzCv6;
                    if (!(v88dkvf instanceof fX7wcA)) {
                        if (!(v88dkvf instanceof DmcF5ROt)) {
                            Analytics_hLre3N.ADIKda();
                            break;
                        } else {
                            DmcF5ROt dmcF5ROt = (DmcF5ROt) v88dkvf;
                            rj2oTU = H6OWkXZ5h.rj2oTU("src=e,fx=", EffectDef_VVuLd.O6GpiiET(dmcF5ROt.f6rOkeW), ",p=", EffectDef_VVuLd.O6GpiiET(dmcF5ROt.whjgU));
                        }
                    } else {
                        fX7wcA fx7wca = (fX7wcA) v88dkvf;
                        rj2oTU = "src=t,g=" + EffectDef_VVuLd.O6GpiiET(fx7wca.f6rOkeW) + ",c=" + fx7wca.whjgU;
                    }
                    String HFMOOd6dn4 = EffectDef_VVuLd.HFMOOd6dn(up247Var.wZgCypW);
                    String O6GpiiET = EffectDef_VVuLd.O6GpiiET(up247Var.f6rOkeW);
                    String O6GpiiET2 = EffectDef_VVuLd.O6GpiiET(up247Var.whjgU);
                    String str3 = up247Var.ul9uLJUM == YDUwz.AAWjF6fH ? "a" : "r";
                    int i5 = up247Var.l844Z;
                    String jFnKp7 = EffectDef_VVuLd.jFnKp(up247Var.UgSSdblux);
                    String jFnKp8 = EffectDef_VVuLd.jFnKp(up247Var.HFMOOd6dn);
                    String HFMOOd6dn5 = EffectDef_VVuLd.HFMOOd6dn(up247Var.pCMOplmOO);
                    String jFnKp9 = EffectDef_VVuLd.jFnKp(up247Var.ADIKda);
                    String jFnKp10 = EffectDef_VVuLd.jFnKp(up247Var.AAWjF6fH);
                    String jFnKp11 = EffectDef_VVuLd.jFnKp(up247Var.QVd7WzeM);
                    String jFnKp12 = EffectDef_VVuLd.jFnKp(up247Var.ETXmI);
                    String HFMOOd6dn6 = EffectDef_VVuLd.HFMOOd6dn(up247Var.yzolvGg);
                    String jFnKp13 = EffectDef_VVuLd.jFnKp(up247Var.LyrUgTu);
                    StringBuilder kYyJL6z3 = H6OWkXZ5h.kYyJL6z("link:on=", HFMOOd6dn4, ",id=", O6GpiiET, ",Ads_nm=");
                    x81uH1X.O6GpiiET(kYyJL6z3, O6GpiiET2, ",", rj2oTU, ",md=");
                    kYyJL6z3.append(str3);
                    kYyJL6z3.append(",ax=");
                    kYyJL6z3.append(i5);
                    kYyJL6z3.append(",mul=");
                    x81uH1X.O6GpiiET(kYyJL6z3, jFnKp7, ",off=", jFnKp8, ",UI_rg=");
                    x81uH1X.O6GpiiET(kYyJL6z3, HFMOOd6dn5, ",i0=", jFnKp9, ",i1=");
                    x81uH1X.O6GpiiET(kYyJL6z3, jFnKp10, ",o0=", jFnKp11, ",o1=");
                    x81uH1X.O6GpiiET(kYyJL6z3, jFnKp12, ",cl=", HFMOOd6dn6, ",dl=");
                    kYyJL6z3.append(jFnKp13);
                    break;
                }
            case 4:
                PoseTrack_OftZSR.l844Z((ve0l8Zy8R) obj, 0);
                break;
            case 5:
                ((Float) obj).getClass();
                break;
            case 6:
                Float f = (Float) obj;
                f.floatValue();
                Map singletonMap = Collections.singletonMap("completion", f);
                singletonMap.getClass();
                break;
            case 7:
                break;
            case 8:
                dKlOwe dklowe = (dKlOwe) obj;
                dklowe.getClass();
                Wmv8ZlS9u wmv8ZlS9u = (Wmv8ZlS9u) dklowe;
                wmv8ZlS9u.kYyJL6z = false;
                PoseTrack_uoUWWh.QVd7WzeM(wmv8ZlS9u);
                break;
            case 9:
                PoseTrack_OftZSR.l844Z((ve0l8Zy8R) obj, 1);
                break;
            case 10:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                EffectDef_mkhcLAB.lfEweIeJ(gH189hEdB, gH189hEdB.JYycKj(6.0f));
                break;
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                break;
            case 12:
                K0nzAmpx k0nzAmpx = (K0nzAmpx) obj;
                k0nzAmpx.getClass();
                break;
            case 13:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                break;
            case 14:
                K0nzAmpx k0nzAmpx2 = (K0nzAmpx) obj;
                k0nzAmpx2.getClass();
                break;
            case 15:
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                break;
            case 16:
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                break;
            case 17:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                break;
            case 18:
                ((List) obj).getClass();
                break;
            case 19:
                break;
            case 20:
                qXZ6b qxz6b = (qXZ6b) obj;
                if (qxz6b instanceof FNuV1kd) {
                    break;
                }
                break;
            case 21:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                break;
            case 22:
                PoseTrack_OftZSR.HFMOOd6dn((ve0l8Zy8R) obj);
                break;
            case 23:
                Byte Ads_b = (Byte) obj;
                Ads_b.byteValue();
                break;
            case 24:
                Map singletonMap2 = Collections.singletonMap("amount", Float.valueOf(((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 2.2f) - 1.1f));
                singletonMap2.getClass();
                break;
            case 25:
                Map singletonMap3 = Collections.singletonMap("foldPositionX", Float.valueOf(1.09f - ((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 0.65f)));
                singletonMap3.getClass();
                break;
            case 26:
                Map singletonMap4 = Collections.singletonMap("bend", Float.valueOf((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 40.0f));
                singletonMap4.getClass();
                break;
            case 27:
                Map singletonMap5 = Collections.singletonMap("curl", Float.valueOf((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 0.45f));
                singletonMap5.getClass();
                break;
            case 28:
                float f2 = StY3WZPBH.f6rOkeW;
                break;
            default:
                float f3 = StY3WZPBH.f6rOkeW;
                break;
        }
        return rHta768t;
    }
}
