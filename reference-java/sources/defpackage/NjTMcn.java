package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Matcher;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

/* loaded from: classes.dex */
public final /* synthetic */ class NjTMcn implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ NjTMcn(PoseTrack_Q0Ig1 q0Ig1, EMVySC3 eMVySC3, cSqHlS8T csqhls8t) {
        this.ADIKda = 21;
        this.AAWjF6fH = eMVySC3;
        this.QVd7WzeM = csqhls8t;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        PoseTrack_aFXv5A YjE2wtb2;
        PoseTrack_tjtcvTYgF tjtcvtygf;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        long j;
        Op8KtroR ul9uLJUM;
        JA4Hu jA4Hu;
        Zmx3Uz2p zmx3Uz2p;
        Skjdi skjdi = null;
        switch (this.ADIKda) {
            case 0:
                DUAqSB1e dUAqSB1e = (DUAqSB1e) this.AAWjF6fH;
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
                    dUAqSB1e.QVd7WzeM.remove(dlg4i);
                    if (dUAqSB1e.QVd7WzeM.isEmpty() && dUAqSB1e.pCMOplmOO > 1) {
                        dUAqSB1e.pCMOplmOO = 1;
                    }
                }
                return RHta768t.f6rOkeW;
            case 1:
                bfH7b6 bfh7b6 = (bfH7b6) this.AAWjF6fH;
                ib3rYY ib3ryy = (ib3rYY) this.QVd7WzeM;
                boolean Ads_z = !(ib3ryy != null ? ib3ryy.f6rOkeW : true);
                RVPYx rVPYx = bfh7b6.whjgU;
                ib3rYY LjzdkTaiR = bfh7b6.LjzdkTaiR();
                if (LjzdkTaiR != null && LjzdkTaiR.f6rOkeW != Ads_z) {
                    Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
                    rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, Ads_z, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, null, null, 510));
                    rVPYx.whjgU(UgSSdblux);
                }
                return RHta768t.f6rOkeW;
            case 2:
                bfH7b6 bfh7b62 = (bfH7b6) this.AAWjF6fH;
                DataModel_rDGEZzxE rdgezzxe = bfh7b62.QVd7WzeM;
                ((bcOBOeMNL) this.QVd7WzeM).setValue(Boolean.FALSE);
                RVPYx rVPYx2 = bfh7b62.whjgU;
                ib3rYY LjzdkTaiR2 = bfh7b62.LjzdkTaiR();
                if (LjzdkTaiR2 != null) {
                    Zd3i3HDas UgSSdblux2 = rVPYx2.UgSSdblux();
                    bfh7b62.l844Z();
                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                    PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                    if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                        Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                        return null;
                    }
                    try {
                        pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                        try {
                            Iterator it = LjzdkTaiR2.pCMOplmOO.iterator();
                            while (it.hasNext()) {
                                bfh7b62.UgSSdblux(EffectDef_dw.LjzdkTaiR(((u6rhnCywH) it.next()).f6rOkeW));
                            }
                            rVPYx2.l844Z(null);
                            bfh7b62.ADIKda.clear();
                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                            YjE2wtb2.LjzdkTaiR().wZgCypW();
                            YjE2wtb2.ezDzCv6();
                            bfh7b62.ETXmI = null;
                            rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                            rVPYx2.whjgU(UgSSdblux2);
                        } catch (Throwable th) {
                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            YjE2wtb2.ezDzCv6();
                            throw th3;
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            case 3:
                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) this.AAWjF6fH;
                PoseTrack_tjtcvTYgF tjtcvtygf2 = (PoseTrack_tjtcvTYgF) this.QVd7WzeM;
                Object[] objArr = kbp5XgXS7.whjgU;
                long[] jArr = kbp5XgXS7.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j2 = jArr[i];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j2) < 128) {
                                    tjtcvtygf2.efpUr(objArr[(i << 3) + i3]);
                                }
                                j2 >>= 8;
                            }
                            if (i2 != 8) {
                            }
                        }
                        if (i != length) {
                            i++;
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            case 4:
                DataModel_eQlr9C eqlr9c = (DataModel_eQlr9C) this.AAWjF6fH;
                CharSequence charSequence = (CharSequence) this.QVd7WzeM;
                eqlr9c.getClass();
                charSequence.getClass();
                Matcher matcher = eqlr9c.ADIKda.matcher(charSequence);
                matcher.getClass();
                if (matcher.find(0)) {
                    return new R9L5E(matcher, charSequence);
                }
                return null;
            case 5:
                ((dLG4I) this.QVd7WzeM).invoke((eFZJSEJ) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 6:
                return Double.valueOf(nmrKhv7X2.K9OlLG((dLG4I) this.QVd7WzeM, ((mahuQU2fQ) this.AAWjF6fH).whjgU));
            case 7:
                Scriptable scriptable = (Scriptable) this.AAWjF6fH;
                o9bWH9am o9bwh9am = (o9bWH9am) this.QVd7WzeM;
                PtqBrJ ptqBrJ = new PtqBrJ();
                ptqBrJ.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
                ptqBrJ.setParentScope(scriptable);
                String str = o9bwh9am.ADIKda;
                if (str == null) {
                    str = "";
                }
                ScriptableObject.putProperty(ptqBrJ, "sourceText", str);
                return ptqBrJ;
            case 8:
                GkvO8DQb gkvO8DQb = (GkvO8DQb) this.AAWjF6fH;
                if (!((Boolean) ((bcOBOeMNL) this.QVd7WzeM).getValue()).booleanValue()) {
                    gkvO8DQb.whjgU(null);
                }
                return RHta768t.f6rOkeW;
            case 9:
                wrznDVW wrzndvw = (wrznDVW) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                bcoboemnl.setValue(d5WrvaYu.f6rOkeW((d5WrvaYu) bcoboemnl.getValue(), wrzndvw.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, 254));
                return RHta768t.f6rOkeW;
            case 10:
                AdiWBdA adiWBdA = (AdiWBdA) this.AAWjF6fH;
                g6fCUgsZt g6fcugszt = (g6fCUgsZt) this.QVd7WzeM;
                adiWBdA.K9OlLG(g6fcugszt.f6rOkeW.f6rOkeW, new PoseTrack_XWtVkYo(13, g6fcugszt));
                return RHta768t.f6rOkeW;
            case 11:
                ((dLG4I) this.QVd7WzeM).invoke((eNP8ABdjK) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 12:
                WcEWMG wcEWMG = (WcEWMG) this.AAWjF6fH;
                GkvO8DQb gkvO8DQb2 = (GkvO8DQb) this.QVd7WzeM;
                wcEWMG.getClass();
                gkvO8DQb2.getClass();
                vGids f6rOkeW = gkvO8DQb2.f6rOkeW();
                if (f6rOkeW != null) {
                    gkvO8DQb2.ul9uLJUM(null);
                    wcEWMG.l844Z(f6rOkeW.UgSSdblux);
                    wcEWMG.HFMOOd6dn(f6rOkeW.HFMOOd6dn);
                }
                return RHta768t.f6rOkeW;
            case 13:
                ((aM3NVof) this.AAWjF6fH).ADIKda.invoke((f7o8vsdkC) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 14:
                ((dLG4I) this.QVd7WzeM).invoke((QGSI6eA) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 15:
                ((dLG4I) this.QVd7WzeM).invoke((VlEiRPE) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 16:
                xwLV3Abo9 xwlv3abo9 = (xwLV3Abo9) this.AAWjF6fH;
                uMG50UU2B umg50uu2b = (uMG50UU2B) this.QVd7WzeM;
                if (!EffectDef_kpF3wsvz.efpUr(xwlv3abo9, umg50uu2b.f6rOkeW)) {
                    kD6XDyk.M2b6zB(umg50uu2b.whjgU, new PoseTrack_XWtVkYo(24, xwlv3abo9));
                    d1j8kzvbl d1j8kzvblVar = umg50uu2b.ezDzCv6;
                    if (d1j8kzvblVar != null && (tjtcvtygf = d1j8kzvblVar.f6rOkeW) != null) {
                        tjtcvtygf.rj2oTU(d1j8kzvblVar, null);
                    }
                }
                return RHta768t.f6rOkeW;
            case 17:
                HashMap hashMap = (HashMap) this.AAWjF6fH;
                GLRender_DwUssJk5 dwUssJk5 = (GLRender_DwUssJk5) this.QVd7WzeM;
                Collection<Integer> values = hashMap.values();
                values.getClass();
                for (Integer num : values) {
                    if (num == null || num.intValue() != 0) {
                        num.getClass();
                        dwUssJk5.ezDzCv6(num.intValue());
                    }
                }
                dwUssJk5.whjgU();
                return RHta768t.f6rOkeW;
            case 18:
                Context context = (Context) this.AAWjF6fH;
                TextClassification textClassification = (TextClassification) this.QVd7WzeM;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                        activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Objects.toString(activity);
                        e.toString();
                    }
                } else {
                    activity.send();
                }
                return RHta768t.f6rOkeW;
            case 19:
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.AAWjF6fH, null, Pi26iq7t.ETXmI, new WorkMgr_EZX81a((dLG4I) this.QVd7WzeM, skjdi, 22), 1);
                return RHta768t.f6rOkeW;
            case 20:
                FfwSpBk ffwSpBk = (FfwSpBk) this.AAWjF6fH;
                long j3 = ((YycEtMW9G) ((bcOBOeMNL) this.QVd7WzeM).getValue()).f6rOkeW;
                GXIrryl0 ADIKda = ffwSpBk.ADIKda();
                long j4 = 9205357640488583168L;
                if (ADIKda != null) {
                    long j5 = ADIKda.f6rOkeW;
                    Zmx3Uz2p ETXmI = ffwSpBk.ETXmI();
                    if (ETXmI != null && ETXmI.AAWjF6fH.length() != 0) {
                        FiT8uMoV fiT8uMoV = (FiT8uMoV) ffwSpBk.VqSO4Lt.getValue();
                        int i4 = fiT8uMoV == null ? -1 : DK6oSsh.f6rOkeW[fiT8uMoV.ordinal()];
                        if (i4 != -1) {
                            if (i4 == 1 || i4 == 2) {
                                long j6 = ffwSpBk.yzolvGg().whjgU;
                                int i5 = daAp3zg.ezDzCv6;
                                j = j6 >> 32;
                            } else {
                                if (i4 != 3) {
                                    Analytics_hLre3N.ADIKda();
                                    return null;
                                }
                                long j7 = ffwSpBk.yzolvGg().whjgU;
                                int i6 = daAp3zg.ezDzCv6;
                                j = j7 & 4294967295L;
                            }
                            int i7 = (int) j;
                            JA4Hu jA4Hu2 = ffwSpBk.ul9uLJUM;
                            if (jA4Hu2 != null && (ul9uLJUM = jA4Hu2.ul9uLJUM()) != null && (jA4Hu = ffwSpBk.ul9uLJUM) != null && (zmx3Uz2p = jA4Hu.f6rOkeW.f6rOkeW) != null) {
                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ffwSpBk.whjgU.rGxYDgGQl(i7), 0, zmx3Uz2p.AAWjF6fH.length());
                                float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM.ul9uLJUM(j5) >> 32));
                                QM13DLl5f qM13DLl5f = ul9uLJUM.f6rOkeW;
                                k7lr2I k7lr2i = qM13DLl5f.whjgU;
                                int ul9uLJUM2 = k7lr2i.ul9uLJUM(Nz1TwXGk);
                                float l844Z = qM13DLl5f.l844Z(ul9uLJUM2);
                                float UgSSdblux3 = qM13DLl5f.UgSSdblux(ul9uLJUM2);
                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, Math.min(l844Z, UgSSdblux3), Math.max(l844Z, UgSSdblux3));
                                if (YycEtMW9G.f6rOkeW(j3, 0L) || Math.abs(intBitsToFloat - j8bBm6Bc) <= ((int) (j3 >> 32)) / 2) {
                                    float UgSSdblux4 = k7lr2i.UgSSdblux(ul9uLJUM2);
                                    j4 = (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(((k7lr2i.whjgU(ul9uLJUM2) - UgSSdblux4) / 2.0f) + UgSSdblux4) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new GXIrryl0(j4);
            case 21:
                EMVySC3 eMVySC3 = (EMVySC3) this.AAWjF6fH;
                cSqHlS8T csqhls8t = (cSqHlS8T) this.QVd7WzeM;
                NQEN9 nqen9 = (NQEN9) eMVySC3.f6rOkeW;
                if (nqen9 instanceof DtLdCv) {
                    try {
                        csqhls8t.f6rOkeW(((DtLdCv) nqen9).f6rOkeW);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return RHta768t.f6rOkeW;
            case 22:
                s1O9w6Ua s1o9w6ua = (s1O9w6Ua) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.QVd7WzeM;
                if (!s1o9w6ua.ezDzCv6) {
                    bcoboemnl2.setValue(s1o9w6ua.f6rOkeW);
                }
                return RHta768t.f6rOkeW;
            case 23:
                ((dLG4I) this.QVd7WzeM).invoke((s1O9w6Ua) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 24:
                ((dLG4I) this.QVd7WzeM).invoke((FvyDl) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 25:
                ((dLG4I) this.QVd7WzeM).invoke((JvZsrb) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 26:
                return Boolean.valueOf(((q5Ppg) this.AAWjF6fH).ezDzCv6((RIs4oPKOG) this.QVd7WzeM) > 0);
            case 27:
                ((bcOBOeMNL) this.QVd7WzeM).setValue((o3fCpO) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
            case 28:
                ((dLG4I) this.QVd7WzeM).invoke(((okDHh40aW) this.AAWjF6fH).f6rOkeW);
                return RHta768t.f6rOkeW;
            default:
                ((bcOBOeMNL) this.QVd7WzeM).setValue((w0ntNMG) this.AAWjF6fH);
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ NjTMcn(int i, dLG4I dlg4i, Object obj) {
        this.ADIKda = i;
        this.QVd7WzeM = dlg4i;
        this.AAWjF6fH = obj;
    }

    public /* synthetic */ NjTMcn(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
