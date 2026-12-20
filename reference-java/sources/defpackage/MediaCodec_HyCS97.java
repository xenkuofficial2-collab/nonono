package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaCodec_HyCS97 implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ MediaCodec_HyCS97(wipCQj wipcqj, ArrayList arrayList) {
        this.ADIKda = 20;
        this.QVd7WzeM = wipcqj;
        this.AAWjF6fH = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x062b: MOVE (r11 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:210:0x062b */
    /* JADX WARN: Type inference failed for: r11v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v4 */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        MediaExtractor mediaExtractor;
        MediaCodec mediaCodec;
        MediaFormat mediaFormat;
        Object[] objArr;
        String str;
        MediaCodec mediaCodec2;
        float f;
        m9fuUr l844Z;
        float f2 = 2.0f;
        long j = 4294967295L;
        int i = 0;
        MediaCodec mediaCodec3 = 0;
        HashMap hashMap = null;
        Object obj2 = null;
        mediaCodec3 = 0;
        MediaExtractor mediaExtractor2 = null;
        switch (this.ADIKda) {
            case 0:
                ArrayList arrayList = (ArrayList) this.AAWjF6fH;
                rEyZdt6 reyzdt6 = (rEyZdt6) this.QVd7WzeM;
                z8QOJ z8qoj = (z8QOJ) obj;
                z8qoj.getClass();
                z8QOJ.pCMOplmOO(z8qoj, (uOT3x3828) arrayList.get(EffectDef_p54LN8d.Nz1TwXGk(((Number) reyzdt6.whjgU.getValue()).intValue(), 0, arrayList.size() - 1)), 0, 0);
                return RHta768t.f6rOkeW;
            case 1:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.AAWjF6fH;
                Uu1AN uu1AN = (Uu1AN) this.QVd7WzeM;
                String str2 = (String) obj;
                str2.getClass();
                b8UgUGh7 b8ugugh7 = (b8UgUGh7) linkedHashMap.get(str2);
                if (b8ugugh7 != null) {
                    Ads_rg0 rg0Var = new Ads_rg0(3, false);
                    rg0Var.AAWjF6fH = b8ugugh7;
                    return rg0Var;
                }
                try {
                    mediaExtractor = new MediaExtractor();
                    try {
                        try {
                            mediaExtractor.setDataSource(str2);
                            int trackCount = mediaExtractor.getTrackCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 < trackCount) {
                                    mediaFormat = mediaExtractor.getTrackFormat(i2);
                                    mediaFormat.getClass();
                                    String string = mediaFormat.getString("mime");
                                    if (string == null || !string.startsWith("audio/")) {
                                        i2++;
                                    }
                                } else {
                                    i2 = -1;
                                    mediaFormat = null;
                                }
                            }
                            if (i2 >= 0 && mediaFormat != null) {
                                try {
                                    mediaExtractor.selectTrack(i2);
                                    String string2 = mediaFormat.getString("mime");
                                    string2.getClass();
                                    try {
                                        mediaCodec2 = MediaCodec.createDecoderByType(string2);
                                        try {
                                            mediaCodec2.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                                            mediaCodec2.start();
                                            MediaCodec_aZAOrU azaoru = new MediaCodec_aZAOrU(str2, mediaExtractor, mediaCodec2, string2, uu1AN);
                                            if (MediaCodec_aZAOrU.f6rOkeW(azaoru)) {
                                                return azaoru;
                                            }
                                            azaoru.close();
                                            return null;
                                        } catch (Exception e) {
                                            e = e;
                                            str = string2;
                                            if (e instanceof CancellationException) {
                                                throw e;
                                            }
                                            if (mediaCodec2 != null) {
                                                try {
                                                    mediaCodec2.release();
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            throw new BFYLDn("Ads_no " + str + " decoder: " + e.getClass().getSimpleName(), e);
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        str = string2;
                                        mediaCodec2 = null;
                                    }
                                } catch (CancellationException e3) {
                                    e = e3;
                                    mediaCodec3 = objArr;
                                    if (mediaCodec3 != 0) {
                                        try {
                                            mediaCodec3.stop();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    if (mediaCodec3 != 0) {
                                        try {
                                            mediaCodec3.release();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (mediaExtractor == null) {
                                        throw e;
                                    }
                                    try {
                                        mediaExtractor.release();
                                        throw e;
                                    } catch (Throwable unused4) {
                                        throw e;
                                    }
                                } catch (Exception unused5) {
                                    if (mediaCodec != null) {
                                        try {
                                            mediaCodec.release();
                                        } catch (Throwable unused6) {
                                        }
                                    }
                                    if (mediaExtractor == null) {
                                        return null;
                                    }
                                    try {
                                        mediaExtractor.release();
                                        return null;
                                    } catch (Throwable unused7) {
                                        return null;
                                    }
                                }
                            }
                            mediaExtractor.release();
                            return null;
                        } catch (BFYLDn e4) {
                            e = e4;
                            mediaExtractor2 = mediaExtractor;
                            e.getMessage();
                            if (mediaExtractor2 != null) {
                                try {
                                    mediaExtractor2.release();
                                } catch (Throwable unused8) {
                                }
                            }
                            throw e;
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                    } catch (Exception unused9) {
                        mediaCodec = null;
                    }
                } catch (BFYLDn PoseTrack_e6) {
                    e = PoseTrack_e6;
                } catch (CancellationException e7) {
                    e = e7;
                    mediaExtractor = null;
                } catch (Exception unused10) {
                    mediaExtractor = null;
                    mediaCodec = null;
                }
                break;
            case 2:
                TYxuuP tYxuuP = (TYxuuP) this.AAWjF6fH;
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                TYxuuP tYxuuP2 = (TYxuuP) obj;
                if (!EffectDef_kpF3wsvz.efpUr(tYxuuP, tYxuuP2)) {
                    dlg4i.invoke(tYxuuP2);
                }
                return RHta768t.f6rOkeW;
            case 3:
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.AAWjF6fH, null, null, new YxwFqnhGZ((EuNWYEeI) obj, (Y1pAmPwcu) this.QVd7WzeM, mediaCodec3, 6), 3);
                return RHta768t.f6rOkeW;
            case 4:
                OEaAD oEaAD = (OEaAD) this.AAWjF6fH;
                GzURhGOF gzURhGOF = (GzURhGOF) this.QVd7WzeM;
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.whjgU();
                GH189hEdB.tGbU5au(t77yt68, oEaAD, gzURhGOF, TimelineKeyframeEngine.ezDzCv6, null, 60);
                return RHta768t.f6rOkeW;
            case 5:
                esWKYGPM eswkygpm = (esWKYGPM) this.AAWjF6fH;
                GzURhGOF gzURhGOF2 = (GzURhGOF) this.QVd7WzeM;
                T77YT68 t77yt682 = (T77YT68) obj;
                t77yt682.whjgU();
                GH189hEdB.tGbU5au(t77yt682, eswkygpm.LyrUgTu, gzURhGOF2, TimelineKeyframeEngine.ezDzCv6, null, 60);
                return RHta768t.f6rOkeW;
            case 6:
                ((vu2EyTO) ((g6) this.AAWjF6fH).AAWjF6fH).ETXmI((uwbHlO) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 7:
                List list = (List) this.AAWjF6fH;
                clnTCv2M clntcv2m = (clnTCv2M) this.QVd7WzeM;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                grf9ddm.rinpGNjq6(list.size(), null, new FywltTJoz(list, 0), new PoseTrack_I5TUgJER(new PoseTrack_JfKRQcd(list, clntcv2m, i), true, 802480018));
                return RHta768t.f6rOkeW;
            case 8:
                DXIEHE dxiehe = (DXIEHE) this.AAWjF6fH;
                M0XVtR m0XVtR = (M0XVtR) this.QVd7WzeM;
                long j2 = ((S38d2qAmg) obj).f6rOkeW;
                long ADIKda = m0XVtR.HyZdy ? GXIrryl0.ADIKda(j2, -1.0f) : GXIrryl0.ADIKda(j2, 1.0f);
                m2OfPOg7 m2ofpog7 = m0XVtR.Nz1TwXGk;
                jL8WRDF jl8wrdf = PoseTrack_l4BnaIu.f6rOkeW;
                float intBitsToFloat = Float.intBitsToFloat((int) (m2ofpog7 == m2OfPOg7.ADIKda ? ADIKda & 4294967295L : ADIKda >> 32));
                switch (dxiehe.f6rOkeW) {
                    case 0:
                        WorkMgr_xPpWBp xppwbp = (WorkMgr_xPpWBp) dxiehe.whjgU;
                        QG0kz0.f6rOkeW((QG0kz0) xppwbp.LyrUgTu, xppwbp.K9OlLG(intBitsToFloat));
                        break;
                    case 1:
                        ((GW6fhQPL) dxiehe.whjgU).f6rOkeW.invoke(Float.valueOf(intBitsToFloat));
                        break;
                    default:
                        ((jQluvKfRB) dxiehe.whjgU).whjgU(intBitsToFloat);
                        break;
                }
                return RHta768t.f6rOkeW;
            case 9:
                jpJVk jpjvk = (jpJVk) this.AAWjF6fH;
                FPKWETiy fPKWETiy = (FPKWETiy) this.QVd7WzeM;
                d24Zke d24zke = (d24Zke) obj;
                d24zke.getClass();
                if (d24zke != s8sQG1.ul9uLJUM(jpjvk)) {
                    dLG4I dlg4i2 = fPKWETiy.whjgU;
                    jpJVk.f6rOkeW.getClass();
                    dlg4i2.invoke(UWR1GYI6.f6rOkeW(d24zke));
                }
                return RHta768t.f6rOkeW;
            case 10:
                ((DataModel_rDGEZzxE) this.QVd7WzeM).ADIKda(EffectDef_p54LN8d.IexGxNR(((Integer) obj).intValue(), (yLL1s) this.AAWjF6fH));
                return RHta768t.f6rOkeW;
            case 11:
                ((dLG4I) this.AAWjF6fH).invoke(Integer.valueOf(EffectDef_p54LN8d.IexGxNR(((Integer) obj).intValue(), (yLL1s) this.QVd7WzeM)));
                return RHta768t.f6rOkeW;
            case 12:
                hwENHFgmw hwenhfgmw = (hwENHFgmw) this.AAWjF6fH;
                dLG4I dlg4i3 = (dLG4I) this.QVd7WzeM;
                int intValue = ((Integer) obj).intValue();
                if (intValue != 0) {
                    float f3 = intValue;
                    a6JIQ8tgD whjgU = hwenhfgmw.whjgU();
                    if (whjgU != null && f3 != TimelineKeyframeEngine.ezDzCv6 && f3 != whjgU.whjgU) {
                        DataModel_yluye v1apS = whjgU.ezDzCv6.v1apS(whjgU.f6rOkeW, f3);
                        Model3D_eCfmV ecfmv = (Model3D_eCfmV) v1apS.ADIKda;
                        hwenhfgmw.f6rOkeW.setValue((a6JIQ8tgD) v1apS.AAWjF6fH);
                        dlg4i3.invoke(ecfmv);
                    }
                }
                return RHta768t.f6rOkeW;
            case 13:
                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) this.AAWjF6fH;
                PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) this.QVd7WzeM;
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) obj;
                ecfmv2.getClass();
                String str3 = yF7Lw.f6rOkeW;
                float f4 = xt3f2.f6rOkeW;
                str3.getClass();
                Iterator it = ecfmv2.ul9uLJUM.kYyJL6z.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) next).f6rOkeW, str3)) {
                            obj2 = next;
                        }
                    }
                }
                PoseTrack_YF7Lw yF7Lw2 = (PoseTrack_YF7Lw) obj2;
                if (yF7Lw2 == null) {
                    return ecfmv2;
                }
                List list2 = yF7Lw2.UgSSdblux;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list2) {
                    if (Math.abs(((PoseTrack_Xt3f2) obj3).f6rOkeW - f4) >= 1.0E-4f) {
                        arrayList2.add(obj3);
                    }
                }
                return arrayList2.size() == list2.size() ? ecfmv2 : ecfmv2.mGCpGuKJ(PoseTrack_YF7Lw.f6rOkeW(yF7Lw2, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList2, 31));
            case 14:
                dLG4I dlg4i4 = (dLG4I) this.AAWjF6fH;
                EAtHAUGGw eAtHAUGGw = (EAtHAUGGw) this.QVd7WzeM;
                ((HSWWpyqj) obj).getClass();
                dlg4i4.invoke(eAtHAUGGw.LjzdkTaiR);
                return new tG95z(11, eAtHAUGGw);
            case 15:
                ((dLG4I) this.AAWjF6fH).invoke(new zoc2E(((RIs4oPKOG) this.QVd7WzeM).A05T2PMh(((Float) obj).floatValue())));
                return RHta768t.f6rOkeW;
            case 16:
                List list3 = (List) this.AAWjF6fH;
                VflyhM vflyhM = (VflyhM) this.QVd7WzeM;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) - gH189hEdB.JYycKj(12.0f);
                for (VpoRol vpoRol : BVWVeKmIb.pKfbhz1(list3, new Z7Ehm3(22))) {
                    long j3 = j;
                    long pCMOplmOO = GXIrryl0.pCMOplmOO(gH189hEdB.K54fJgGL(), (Float.floatToRawIntBits(vpoRol.ezDzCv6 * intBitsToFloat2) << 32) | (Float.floatToRawIntBits(vpoRol.ul9uLJUM * intBitsToFloat2) & j3));
                    long ezDzCv6 = FLGa5.ezDzCv6(vpoRol.whjgU, vpoRol.l844Z < TimelineKeyframeEngine.ezDzCv6 ? 0.55f : 1.0f);
                    if (vpoRol.UgSSdblux) {
                        GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv6, gH189hEdB.K54fJgGL(), pCMOplmOO, gH189hEdB.JYycKj(f2), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.nRQYckxJL(gH189hEdB, ezDzCv6, gH189hEdB.JYycKj(9.0f), pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        QM13DLl5f f6rOkeW = VflyhM.f6rOkeW(vflyhM, vpoRol.f6rOkeW, new k9aSAXlAz(XcKdE5p6S.ADIKda, EffectDef_swMCD5Wa.kYyJL6z(10), ZSYDwg6.K9OlLG, null, null, null, 0L, 0, 0L, null, 16777208), 0L, 1020);
                        long j4 = f6rOkeW.ezDzCv6;
                        f = f2;
                        gH189hEdB = gH189hEdB;
                        EffectDef_lpDEzQ097.v1apS(gH189hEdB, f6rOkeW, 0L, GXIrryl0.HFMOOd6dn(pCMOplmOO, (Float.floatToRawIntBits(((int) (j4 & j3)) / f) & j3) | (Float.floatToRawIntBits(((int) (j4 >> 32)) / f) << 32)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                    } else {
                        f = f2;
                        GH189hEdB.nRQYckxJL(gH189hEdB, ezDzCv6, gH189hEdB.JYycKj(9.0f) * 0.8f, pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    }
                    f2 = f;
                    j = j3;
                }
                return RHta768t.f6rOkeW;
            case 17:
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                j7erpf.ADIKda(((Float) obj).floatValue());
                bcoboemnl.setValue(Boolean.FALSE);
                return RHta768t.f6rOkeW;
            case 18:
                lxAbHO9 lxabho9 = (lxAbHO9) this.AAWjF6fH;
                DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) this.QVd7WzeM;
                HCC68jVF hCC68jVF = (HCC68jVF) obj;
                hCC68jVF.getClass();
                j7erpf2.ADIKda((((int) (4294967295L & hCC68jVF.K9OlLG())) / 2.0f) + Float.intBitsToFloat((int) (hCC68jVF.rj2oTU(0L) & 4294967295L)));
                lxabho9.ezDzCv6.setValue(new GXIrryl0(hCC68jVF.w1oFEcp8(0L)));
                return RHta768t.f6rOkeW;
            case 19:
                lxAbHO9 lxabho92 = (lxAbHO9) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.QVd7WzeM;
                String str4 = (String) obj;
                str4.getClass();
                lxabho92.f6rOkeW.setValue(str4);
                bcoboemnl2.setValue(3);
                return RHta768t.f6rOkeW;
            case 20:
                wipCQj wipcqj = (wipCQj) this.QVd7WzeM;
                nJNxgV8z njnxgv8z = (nJNxgV8z) ((ArrayList) this.AAWjF6fH).get(((Integer) obj).intValue());
                njnxgv8z.getClass();
                wipcqj.UgSSdblux.setValue(njnxgv8z);
                return RHta768t.f6rOkeW;
            case 21:
                trRDpaY trrdpay = (trRDpaY) this.AAWjF6fH;
                DataModel_j7erPF j7erpf3 = (DataModel_j7erPF) this.QVd7WzeM;
                qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
                qsoxjor2.getClass();
                float floatValue = ((Number) trrdpay.ul9uLJUM()).floatValue();
                float HFMOOd6dn = j7erpf3.HFMOOd6dn();
                qsoxjor2.whjgU(floatValue);
                float f5 = (floatValue * 0.1f) + 0.9f;
                qsoxjor2.wZgCypW(f5);
                qsoxjor2.K9OlLG(f5);
                qsoxjor2.LjzdkTaiR(PoseTrack_uoUWWh.ul9uLJUM((Float.isNaN(HFMOOd6dn) || Float.intBitsToFloat((int) (qsoxjor2.u7AVZt5 >> 32)) <= TimelineKeyframeEngine.ezDzCv6) ? 0.5f : EffectDef_p54LN8d.j8bBm6Bc(HFMOOd6dn / Float.intBitsToFloat((int) (qsoxjor2.u7AVZt5 >> 32)), TimelineKeyframeEngine.ezDzCv6, 1.0f), 1.0f));
                return RHta768t.f6rOkeW;
            case 22:
                Context context = (Context) this.AAWjF6fH;
                Graphics_NMJWMwF nMJWMwF = (Graphics_NMJWMwF) this.QVd7WzeM;
                ((HSWWpyqj) obj).getClass();
                XeCXH5 xeCXH5 = new XeCXH5(i, nMJWMwF);
                context.registerComponentCallbacks(xeCXH5);
                return new UI_fnUWUq(context, 2, xeCXH5);
            case 23:
                dLG4I dlg4i5 = (dLG4I) this.AAWjF6fH;
                Set<String> set = (Set) this.QVd7WzeM;
                Long l = (Long) obj;
                l.getClass();
                Map map = (Map) dlg4i5.invoke(l);
                map.getClass();
                if (set.isEmpty()) {
                    return map;
                }
                for (String str5 : set) {
                    m9fuUr m9fuur = (m9fuUr) map.get(str5);
                    if (m9fuur != null && (l844Z = EffectShapeDefinitions.l844Z(m9fuur)) != m9fuur) {
                        if (hashMap == null) {
                            hashMap = new HashMap(map);
                        }
                        hashMap.put(str5, l844Z);
                    }
                }
                return hashMap != null ? hashMap : map;
            case 24:
                clnTCv2M clntcv2m2 = (clnTCv2M) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.QVd7WzeM;
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r, clntcv2m2.hyZPcE() + ". " + clntcv2m2.Yr06rg());
                ve0l8zy8r.ETXmI(cSlMYE7u.whjgU, new mVN6m5(null, new VOBpJf(bcoboemnl3, 26)));
                return RHta768t.f6rOkeW;
            case 25:
                ((OeH2scV0n) this.AAWjF6fH).f6rOkeW();
                ((dLG4I) this.QVd7WzeM).invoke((String) obj);
                return RHta768t.f6rOkeW;
            case 26:
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.AAWjF6fH;
                DataModel_cC6426 cc6426 = (DataModel_cC6426) this.QVd7WzeM;
                long longValue = ((Long) obj).longValue();
                if (((Boolean) bcoboemnl4.getValue()).booleanValue()) {
                    cc6426.ADIKda(longValue);
                }
                return RHta768t.f6rOkeW;
            case 27:
                de0C1i de0c1i = (de0C1i) this.AAWjF6fH;
                de0C1i de0c1i2 = (de0C1i) this.QVd7WzeM;
                String str6 = (String) obj;
                str6.getClass();
                return Timeline_G5BExk.YaynioL8(de0c1i, de0c1i2, str6);
            case 28:
                BiWD0 biWD0 = (BiWD0) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                String str8 = (String) obj;
                str8.getClass();
                return biWD0.ADIKda(str7, str8);
            default:
                BiWD0 biWD02 = (BiWD0) this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) this.QVd7WzeM;
                String str9 = (String) obj;
                str9.getClass();
                return biWD02.ADIKda(wrzndvw.f6rOkeW, str9);
        }
    }

    public /* synthetic */ MediaCodec_HyCS97(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
