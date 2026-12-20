package defpackage;

import android.R;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class XtY40Oh6S implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ XtY40Oh6S(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0908  */
    /* JADX WARN: Type inference failed for: r4v12, types: [TYxuuP] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Map map;
        int i;
        yVubfW yvubfw;
        List list;
        float f;
        JA4Hu jA4Hu;
        EMVySC3 eMVySC3;
        Integer ul9uLJUM;
        Integer l844Z;
        Integer l844Z2;
        Integer ul9uLJUM2;
        QM13DLl5f qM13DLl5f;
        QM13DLl5f qM13DLl5f2;
        Op8KtroR op8KtroR;
        Op8KtroR op8KtroR2;
        Integer ul9uLJUM3;
        Integer l844Z3;
        Integer l844Z4;
        Integer ul9uLJUM4;
        QM13DLl5f qM13DLl5f3;
        QM13DLl5f qM13DLl5f4;
        Op8KtroR op8KtroR3;
        Op8KtroR op8KtroR4;
        v01 v01Var;
        hLW7qcz hlw7qcz;
        int i2 = this.ADIKda;
        int i3 = 19;
        final int i4 = 2;
        Skjdi skjdi = null;
        TYxuuP tYxuuP = null;
        skjdi = null;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        final int i5 = 0;
        UI_r6 = false;
        UI_r6 = false;
        boolean Ads_z = false;
        i5 = 0;
        i5 = 0;
        i5 = 0;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.AAWjF6fH;
        final int i6 = 1;
        switch (i2) {
            case 0:
                o9bWH9am o9bwh9am = (o9bWH9am) obj2;
                ((Object[]) obj).getClass();
                Scriptable newObject = ((Context) obj4).newObject((Scriptable) obj3);
                Double valueOf = Double.valueOf(0.0d);
                ScriptableObject.putProperty(newObject, "top", valueOf);
                ScriptableObject.putProperty(newObject, "left", valueOf);
                ScriptableObject.putProperty(newObject, "width", Double.valueOf(o9bwh9am.UgSSdblux));
                ScriptableObject.putProperty(newObject, "height", Double.valueOf(o9bwh9am.HFMOOd6dn));
                break;
            case 1:
                Map map2 = (Map) obj4;
                Integer num = (Integer) obj3;
                Integer num2 = (Integer) obj2;
                fHqyRIS fhqyris = (fHqyRIS) obj;
                fhqyris.getClass();
                List list2 = fhqyris.pCMOplmOO;
                Map map3 = fhqyris.HFMOOd6dn;
                if (fhqyris.whjgU()) {
                    break;
                } else {
                    boolean isEmpty = map3.isEmpty();
                    float f2 = TimelineKeyframeEngine.ezDzCv6;
                    if (isEmpty) {
                        map = map3;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            String str = (String) entry.getKey();
                            yVubfW yvubfw2 = (yVubfW) entry.getValue();
                            String str2 = (String) map2.get(str);
                            if (str2 != null) {
                                str = str2;
                            }
                            yVubfW yvubfw3 = (yVubfW) linkedHashMap.get(str);
                            if (yvubfw3 == null) {
                                float f3 = yvubfw2.f6rOkeW;
                                yvubfw = new yVubfW(f3 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : -f3, yvubfw2.whjgU);
                                i = i4;
                            } else {
                                i = i4;
                                yvubfw = new yVubfW(yvubfw3.f6rOkeW - yvubfw2.f6rOkeW, yvubfw3.whjgU + yvubfw2.whjgU);
                            }
                            linkedHashMap.put(str, yvubfw);
                            i4 = i;
                        }
                        map = linkedHashMap;
                    }
                    boolean isEmpty2 = list2.isEmpty();
                    List list3 = list2;
                    if (!isEmpty2) {
                        if (num != null && num2 != null) {
                            int intValue = num.intValue();
                            int intValue2 = num2.intValue();
                            Float valueOf2 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
                            int max = Math.max(1, intValue);
                            int i7 = max + 1;
                            int max2 = Math.max(1, intValue2) + 1;
                            ArrayList arrayList = new ArrayList(i7 * 2 * max2);
                            for (int Ads_i8 = 0; Ads_i8 < max2; Ads_i8++) {
                                for (int UI_i9 = 0; UI_i9 < i7; UI_i9++) {
                                    int i10 = ((max - UI_i9) + (Ads_i8 * i7)) * 2;
                                    float floatValue = ((Number) ((i10 < 0 || i10 >= list2.size()) ? valueOf2 : list2.get(i10))).floatValue();
                                    arrayList.add(Float.valueOf(floatValue == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : -floatValue));
                                    int i11 = i10 + 1;
                                    arrayList.add((i11 < 0 || i11 >= list2.size()) ? valueOf2 : list2.get(i11));
                                }
                            }
                            list = arrayList;
                            float f4 = fhqyris.f6rOkeW;
                            float f5 = f4 != TimelineKeyframeEngine.ezDzCv6 ? 0.0f : -f4;
                            f = fhqyris.ezDzCv6;
                            if (f != TimelineKeyframeEngine.ezDzCv6) {
                                f2 = -f;
                            }
                            break;
                        } else {
                            list3 = iSrlW8ZYG.ADIKda;
                        }
                    }
                    list = list3;
                    float f42 = fhqyris.f6rOkeW;
                    if (f42 != TimelineKeyframeEngine.ezDzCv6) {
                    }
                    f = fhqyris.ezDzCv6;
                    if (f != TimelineKeyframeEngine.ezDzCv6) {
                    }
                }
                break;
            case 2:
                EXaioM eXaioM = (EXaioM) obj4;
                dLG4I dlg4i = (dLG4I) obj3;
                String str3 = (String) obj2;
                l7wYZH l7wyzh = (l7wYZH) obj;
                l7wyzh.getClass();
                EXaioM eXaioM2 = l7wyzh.pCMOplmOO;
                if (eXaioM2 != null && Graphics_lc1.pCMOplmOO(eXaioM, eXaioM2)) {
                    break;
                }
                break;
            case 3:
                Qm9nea qm9nea = (Qm9nea) obj4;
                GGOyJa gGOyJa = (GGOyJa) obj2;
                J0ipPBO j0ipPBO = qm9nea.AAWjF6fH;
                if (j0ipPBO.whjgU(obj3)) {
                    Analytics_BvM6dqV.UgSSdblux(obj3, " was used multiple times ", "Key ");
                    break;
                } else {
                    qm9nea.ADIKda.remove(obj3);
                    j0ipPBO.yzolvGg(obj3, gGOyJa);
                    break;
                }
            case 4:
                JFQRMx jFQRMx = (JFQRMx) obj4;
                MLInfer_w0AmcI w0amci = (MLInfer_w0AmcI) obj3;
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) obj2;
                NwW454 nwW454 = (NwW454) obj;
                long j = nwW454.ezDzCv6;
                FfwSpBk ffwSpBk = (FfwSpBk) jFQRMx.ETXmI;
                if (ffwSpBk.AAWjF6fH() && ffwSpBk.yzolvGg().f6rOkeW.AAWjF6fH.length() != 0 && (jA4Hu = ffwSpBk.ul9uLJUM) != null && jA4Hu.ul9uLJUM() != null) {
                    jFQRMx.ul9uLJUM(ffwSpBk.yzolvGg(), j, false, w0amci);
                    i5 = 1;
                }
                if (i5 != 0) {
                    nwW454.f6rOkeW();
                    tXEfk3.ADIKda = true;
                    break;
                }
                break;
            case 5:
                DataModel_TXEfk3 tXEfk32 = (DataModel_TXEfk3) obj4;
                EMVySC3 eMVySC32 = (EMVySC3) obj3;
                lgwbZ1J lgwbz1j = (lgwbZ1J) obj2;
                EMVySC3 eMVySC33 = (EMVySC3) obj;
                if (tXEfk32.ADIKda) {
                    Object obj5 = eMVySC33.f6rOkeW;
                    int i12 = eMVySC33.ezDzCv6;
                    int i13 = eMVySC33.whjgU;
                    if ((obj5 instanceof lgwbZ1J) && i13 == eMVySC32.whjgU && i12 == eMVySC32.ezDzCv6) {
                        if (lgwbz1j == null) {
                            lgwbz1j = new lgwbZ1J(0L, 0L, (ZSYDwg6) null, (guTeYB) null, (WBBd5wyS) null, (lCFmWy0v) null, (String) null, 0L, (eCyatNGFH) null, (ecOudK) null, (A92Mc) null, 0L, (YTBtfvRE4) null, (PjpjxCns) null, 65535);
                        }
                        eMVySC3 = new EMVySC3(lgwbz1j, i13, i12);
                        tXEfk32.ADIKda = eMVySC32.equals(eMVySC33);
                        break;
                    }
                }
                eMVySC3 = eMVySC33;
                tXEfk32.ADIKda = eMVySC32.equals(eMVySC33);
                break;
            case 6:
                float[] fArr = (float[]) obj3;
                float[] fArr2 = (float[]) obj2;
                int intValue3 = ((Integer) obj).intValue();
                if (((float[]) obj4)[intValue3] >= 0.5f && fArr[intValue3] >= 0.01f && fArr2[intValue3] >= 0.01f) {
                    Ads_z = true;
                }
                break;
            case 7:
                dLG4I dlg4i2 = (dLG4I) obj3;
                IgWn7pu igWn7pu = (IgWn7pu) ((DataModel_EyVXRY) obj2).ADIKda;
                TYxuuP HFMOOd6dn = ((MediaCodec_y40) obj4).HFMOOd6dn((List) obj);
                if (igWn7pu != null) {
                    igWn7pu.f6rOkeW(null, HFMOOd6dn);
                }
                dlg4i2.invoke(HFMOOd6dn);
                break;
            case 8:
                Qxa4ZEgas qxa4ZEgas = (Qxa4ZEgas) obj3;
                DataModel_TXEfk3 tXEfk33 = (DataModel_TXEfk3) obj2;
                VaAjn vaAjn = (VaAjn) obj;
                int i14 = 12;
                switch (ZOI6xrOBe.f6rOkeW[((cyc7ehmu) obj4).ordinal()]) {
                    case 1:
                        qxa4ZEgas.whjgU.ul9uLJUM(false);
                        break;
                    case 2:
                        qxa4ZEgas.whjgU.wZgCypW();
                        break;
                    case 3:
                        qxa4ZEgas.whjgU.UgSSdblux();
                        break;
                    case 4:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (daAp3zg.ezDzCv6(vaAjn.UgSSdblux)) {
                                vaAjn.ADIKda();
                                break;
                            } else {
                                boolean UgSSdblux = vaAjn.UgSSdblux();
                                long j2 = vaAjn.UgSSdblux;
                                if (UgSSdblux) {
                                    int UgSSdblux2 = daAp3zg.UgSSdblux(j2);
                                    vaAjn.VqSO4Lt(UgSSdblux2, UgSSdblux2);
                                    break;
                                } else {
                                    int l844Z5 = daAp3zg.l844Z(j2);
                                    vaAjn.VqSO4Lt(l844Z5, l844Z5);
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (daAp3zg.ezDzCv6(vaAjn.UgSSdblux)) {
                                vaAjn.yzolvGg();
                                break;
                            } else {
                                boolean UgSSdblux3 = vaAjn.UgSSdblux();
                                long j3 = vaAjn.UgSSdblux;
                                if (UgSSdblux3) {
                                    int l844Z6 = daAp3zg.l844Z(j3);
                                    vaAjn.VqSO4Lt(l844Z6, l844Z6);
                                    break;
                                } else {
                                    int UgSSdblux4 = daAp3zg.UgSSdblux(j3);
                                    vaAjn.VqSO4Lt(UgSSdblux4, UgSSdblux4);
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        PegnbfUs pegnbfUs = vaAjn.l844Z;
                        pegnbfUs.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p = vaAjn.HFMOOd6dn;
                        String str4 = zmx3Uz2p.AAWjF6fH;
                        String str5 = zmx3Uz2p.AAWjF6fH;
                        if (str4.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                pegnbfUs.f6rOkeW = null;
                                if (str5.length() > 0 && (l844Z = vaAjn.l844Z()) != null) {
                                    int intValue4 = l844Z.intValue();
                                    vaAjn.VqSO4Lt(intValue4, intValue4);
                                    break;
                                }
                            } else {
                                pegnbfUs.f6rOkeW = null;
                                if (str5.length() > 0 && (ul9uLJUM = vaAjn.ul9uLJUM()) != null) {
                                    int intValue5 = ul9uLJUM.intValue();
                                    vaAjn.VqSO4Lt(intValue5, intValue5);
                                    break;
                                }
                            }
                        }
                        break;
                    case 7:
                        PegnbfUs pegnbfUs2 = vaAjn.l844Z;
                        pegnbfUs2.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p2 = vaAjn.HFMOOd6dn;
                        String str6 = zmx3Uz2p2.AAWjF6fH;
                        String str7 = zmx3Uz2p2.AAWjF6fH;
                        if (str6.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                pegnbfUs2.f6rOkeW = null;
                                if (str7.length() > 0 && (ul9uLJUM2 = vaAjn.ul9uLJUM()) != null) {
                                    int intValue6 = ul9uLJUM2.intValue();
                                    vaAjn.VqSO4Lt(intValue6, intValue6);
                                    break;
                                }
                            } else {
                                pegnbfUs2.f6rOkeW = null;
                                if (str7.length() > 0 && (l844Z2 = vaAjn.l844Z()) != null) {
                                    int intValue7 = l844Z2.intValue();
                                    vaAjn.VqSO4Lt(intValue7, intValue7);
                                    break;
                                }
                            }
                        }
                        break;
                    case 8:
                        vaAjn.ETXmI();
                        break;
                    case 9:
                        vaAjn.AAWjF6fH();
                        break;
                    case 10:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (qM13DLl5f = vaAjn.ezDzCv6) != null) {
                            int HFMOOd6dn2 = vaAjn.HFMOOd6dn(qM13DLl5f, -1);
                            vaAjn.VqSO4Lt(HFMOOd6dn2, HFMOOd6dn2);
                            break;
                        }
                        break;
                    case 11:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (qM13DLl5f2 = vaAjn.ezDzCv6) != null) {
                            int HFMOOd6dn3 = vaAjn.HFMOOd6dn(qM13DLl5f2, 1);
                            vaAjn.VqSO4Lt(HFMOOd6dn3, HFMOOd6dn3);
                            break;
                        }
                        break;
                    case 12:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (op8KtroR = vaAjn.ADIKda) != null) {
                            int pCMOplmOO = vaAjn.pCMOplmOO(op8KtroR, -1);
                            vaAjn.VqSO4Lt(pCMOplmOO, pCMOplmOO);
                            break;
                        }
                        break;
                    case 13:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (op8KtroR2 = vaAjn.ADIKda) != null) {
                            int pCMOplmOO2 = vaAjn.pCMOplmOO(op8KtroR2, 1);
                            vaAjn.VqSO4Lt(pCMOplmOO2, pCMOplmOO2);
                            break;
                        }
                        break;
                    case 14:
                        vaAjn.wZgCypW();
                        break;
                    case 15:
                        vaAjn.LyrUgTu();
                        break;
                    case 16:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                vaAjn.wZgCypW();
                                break;
                            } else {
                                vaAjn.LyrUgTu();
                                break;
                            }
                        }
                        break;
                    case 17:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                vaAjn.LyrUgTu();
                                break;
                            } else {
                                vaAjn.wZgCypW();
                                break;
                            }
                        }
                        break;
                    case 18:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            vaAjn.VqSO4Lt(0, 0);
                            break;
                        }
                        break;
                    case 19:
                        vaAjn.l844Z.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p3 = vaAjn.HFMOOd6dn;
                        if (zmx3Uz2p3.AAWjF6fH.length() > 0) {
                            int length = zmx3Uz2p3.AAWjF6fH.length();
                            vaAjn.VqSO4Lt(length, length);
                            break;
                        }
                        break;
                    case 20:
                        List f6rOkeW = vaAjn.f6rOkeW(new nPYtsYGf(i3));
                        if (f6rOkeW != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW);
                            break;
                        }
                        break;
                    case 21:
                        List f6rOkeW2 = vaAjn.f6rOkeW(new nPYtsYGf(20));
                        if (f6rOkeW2 != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW2);
                            break;
                        }
                        break;
                    case 22:
                        List f6rOkeW3 = vaAjn.f6rOkeW(new nPYtsYGf(21));
                        if (f6rOkeW3 != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW3);
                            break;
                        }
                        break;
                    case 23:
                        List f6rOkeW4 = vaAjn.f6rOkeW(new nPYtsYGf(22));
                        if (f6rOkeW4 != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW4);
                            break;
                        }
                        break;
                    case 24:
                        List f6rOkeW5 = vaAjn.f6rOkeW(new nPYtsYGf(23));
                        if (f6rOkeW5 != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW5);
                            break;
                        }
                        break;
                    case 25:
                        List f6rOkeW6 = vaAjn.f6rOkeW(new nPYtsYGf(24));
                        if (f6rOkeW6 != null) {
                            qxa4ZEgas.f6rOkeW(f6rOkeW6);
                            break;
                        }
                        break;
                    case 26:
                        if (qxa4ZEgas.l844Z) {
                            tXEfk33.ADIKda = qxa4ZEgas.f6rOkeW.kYyJL6z.AAWjF6fH.qLct9R1Ik.whjgU(qxa4ZEgas.ETXmI);
                            break;
                        } else {
                            qxa4ZEgas.f6rOkeW(Timeline_xc1.LjzdkTaiR(new ovfyZe("\n", 1)));
                            break;
                        }
                    case 27:
                        if (qxa4ZEgas.l844Z) {
                            tXEfk33.ADIKda = false;
                            break;
                        } else {
                            qxa4ZEgas.f6rOkeW(Timeline_xc1.LjzdkTaiR(new ovfyZe("\t", 1)));
                            break;
                        }
                    case 28:
                        vaAjn.l844Z.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p4 = vaAjn.HFMOOd6dn;
                        if (zmx3Uz2p4.AAWjF6fH.length() > 0) {
                            vaAjn.VqSO4Lt(0, zmx3Uz2p4.AAWjF6fH.length());
                            break;
                        }
                        break;
                    case 29:
                        vaAjn.ADIKda();
                        vaAjn.K9OlLG();
                        break;
                    case Token.NEW /* 30 */:
                        vaAjn.yzolvGg();
                        vaAjn.K9OlLG();
                        break;
                    case Token.DELPROP /* 31 */:
                        PegnbfUs pegnbfUs3 = vaAjn.l844Z;
                        pegnbfUs3.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p5 = vaAjn.HFMOOd6dn;
                        String str8 = zmx3Uz2p5.AAWjF6fH;
                        String str9 = zmx3Uz2p5.AAWjF6fH;
                        if (str8.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                pegnbfUs3.f6rOkeW = null;
                                if (str9.length() > 0 && (l844Z3 = vaAjn.l844Z()) != null) {
                                    int intValue8 = l844Z3.intValue();
                                    vaAjn.VqSO4Lt(intValue8, intValue8);
                                }
                            } else {
                                pegnbfUs3.f6rOkeW = null;
                                if (str9.length() > 0 && (ul9uLJUM3 = vaAjn.ul9uLJUM()) != null) {
                                    int intValue9 = ul9uLJUM3.intValue();
                                    vaAjn.VqSO4Lt(intValue9, intValue9);
                                }
                            }
                        }
                        vaAjn.K9OlLG();
                        break;
                    case 32:
                        PegnbfUs pegnbfUs4 = vaAjn.l844Z;
                        pegnbfUs4.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p6 = vaAjn.HFMOOd6dn;
                        String str10 = zmx3Uz2p6.AAWjF6fH;
                        String str11 = zmx3Uz2p6.AAWjF6fH;
                        if (str10.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                pegnbfUs4.f6rOkeW = null;
                                if (str11.length() > 0 && (ul9uLJUM4 = vaAjn.ul9uLJUM()) != null) {
                                    int intValue10 = ul9uLJUM4.intValue();
                                    vaAjn.VqSO4Lt(intValue10, intValue10);
                                }
                            } else {
                                pegnbfUs4.f6rOkeW = null;
                                if (str11.length() > 0 && (l844Z4 = vaAjn.l844Z()) != null) {
                                    int intValue11 = l844Z4.intValue();
                                    vaAjn.VqSO4Lt(intValue11, intValue11);
                                }
                            }
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.GETPROP /* 33 */:
                        vaAjn.ETXmI();
                        vaAjn.K9OlLG();
                        break;
                    case Token.GETPROPNOWARN /* 34 */:
                        vaAjn.AAWjF6fH();
                        vaAjn.K9OlLG();
                        break;
                    case Token.SETPROP /* 35 */:
                        vaAjn.wZgCypW();
                        vaAjn.K9OlLG();
                        break;
                    case Token.GETELEM /* 36 */:
                        vaAjn.LyrUgTu();
                        vaAjn.K9OlLG();
                        break;
                    case Token.SETELEM /* 37 */:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                vaAjn.wZgCypW();
                            } else {
                                vaAjn.LyrUgTu();
                            }
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.CALL /* 38 */:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            if (vaAjn.UgSSdblux()) {
                                vaAjn.LyrUgTu();
                            } else {
                                vaAjn.wZgCypW();
                            }
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.NAME /* 39 */:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (qM13DLl5f3 = vaAjn.ezDzCv6) != null) {
                            int HFMOOd6dn4 = vaAjn.HFMOOd6dn(qM13DLl5f3, -1);
                            vaAjn.VqSO4Lt(HFMOOd6dn4, HFMOOd6dn4);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.NUMBER /* 40 */:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (qM13DLl5f4 = vaAjn.ezDzCv6) != null) {
                            int HFMOOd6dn5 = vaAjn.HFMOOd6dn(qM13DLl5f4, 1);
                            vaAjn.VqSO4Lt(HFMOOd6dn5, HFMOOd6dn5);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.STRING /* 41 */:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (op8KtroR3 = vaAjn.ADIKda) != null) {
                            int pCMOplmOO3 = vaAjn.pCMOplmOO(op8KtroR3, -1);
                            vaAjn.VqSO4Lt(pCMOplmOO3, pCMOplmOO3);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.NULL /* 42 */:
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0 && (op8KtroR4 = vaAjn.ADIKda) != null) {
                            int pCMOplmOO4 = vaAjn.pCMOplmOO(op8KtroR4, 1);
                            vaAjn.VqSO4Lt(pCMOplmOO4, pCMOplmOO4);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.THIS /* 43 */:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            vaAjn.VqSO4Lt(0, 0);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case Token.FALSE /* 44 */:
                        vaAjn.l844Z.f6rOkeW = null;
                        Zmx3Uz2p zmx3Uz2p7 = vaAjn.HFMOOd6dn;
                        if (zmx3Uz2p7.AAWjF6fH.length() > 0) {
                            int length2 = zmx3Uz2p7.AAWjF6fH.length();
                            vaAjn.VqSO4Lt(length2, length2);
                        }
                        vaAjn.K9OlLG();
                        break;
                    case 45:
                        vaAjn.l844Z.f6rOkeW = null;
                        if (vaAjn.HFMOOd6dn.AAWjF6fH.length() > 0) {
                            long j4 = vaAjn.UgSSdblux;
                            int i15 = daAp3zg.ezDzCv6;
                            int i16 = (int) (j4 & 4294967295L);
                            vaAjn.VqSO4Lt(i16, i16);
                            break;
                        }
                        break;
                    case Token.SHEQ /* 46 */:
                        QBBDZ qbbdz = qxa4ZEgas.pCMOplmOO;
                        if (qbbdz != null) {
                            qbbdz.f6rOkeW(TYxuuP.f6rOkeW(vaAjn.pCMOplmOO, vaAjn.HFMOOd6dn, vaAjn.UgSSdblux, 4));
                        }
                        QBBDZ qbbdz2 = qxa4ZEgas.pCMOplmOO;
                        if (qbbdz2 != null) {
                            v01 v01Var2 = qbbdz2.f6rOkeW;
                            if (v01Var2 != null && (v01Var = (v01) v01Var2.AAWjF6fH) != null) {
                                qbbdz2.f6rOkeW = v01Var;
                                qbbdz2.ezDzCv6 -= ((TYxuuP) v01Var2.QVd7WzeM).f6rOkeW.AAWjF6fH.length();
                                qbbdz2.whjgU = new v01(qbbdz2.whjgU, i14, (TYxuuP) v01Var2.QVd7WzeM);
                                skjdi = (TYxuuP) v01Var.QVd7WzeM;
                            }
                            if (skjdi != null) {
                                qxa4ZEgas.QVd7WzeM.invoke(skjdi);
                                break;
                            }
                        }
                        break;
                    case Token.SHNE /* 47 */:
                        QBBDZ qbbdz3 = qxa4ZEgas.pCMOplmOO;
                        if (qbbdz3 != null) {
                            v01 v01Var3 = qbbdz3.whjgU;
                            if (v01Var3 != null) {
                                qbbdz3.whjgU = (v01) v01Var3.AAWjF6fH;
                                TYxuuP tYxuuP2 = (TYxuuP) v01Var3.QVd7WzeM;
                                qbbdz3.f6rOkeW = new v01(qbbdz3.f6rOkeW, i14, tYxuuP2);
                                qbbdz3.ezDzCv6 = tYxuuP2.f6rOkeW.AAWjF6fH.length() + qbbdz3.ezDzCv6;
                                tYxuuP = (TYxuuP) v01Var3.QVd7WzeM;
                            }
                            if (tYxuuP != null) {
                                qxa4ZEgas.QVd7WzeM.invoke(tYxuuP);
                                break;
                            }
                        }
                        break;
                    case Token.REGEXP /* 48 */:
                    case Token.BINDNAME /* 49 */:
                        break;
                    default:
                        Analytics_hLre3N.ADIKda();
                        break;
                }
                break;
            case 9:
                final FfwSpBk ffwSpBk2 = (FfwSpBk) obj4;
                umLoksz umloksz = (umLoksz) obj3;
                android.content.Context context = (android.content.Context) obj2;
                QQ2dl qQ2dl = (QQ2dl) obj;
                V4v3QFHZ v4v3QFHZ = qQ2dl.f6rOkeW;
                V4v3QFHZ v4v3QFHZ2 = qQ2dl.f6rOkeW;
                pF8d9X7 pf8d9x7 = pF8d9X7.whjgU;
                v4v3QFHZ.f6rOkeW(pf8d9x7);
                GsFVlkG[] gsFVlkGArr = GsFVlkG.AAWjF6fH;
                boolean z2 = !daAp3zg.ezDzCv6(ffwSpBk2.yzolvGg().whjgU) && ((Boolean) ffwSpBk2.ETXmI.getValue()).booleanValue();
                NjTMcn njTMcn = new NjTMcn(umloksz, i3, new QlyeMVX8a(ffwSpBk2, skjdi, i6));
                Resources resources = context.getResources();
                mpl9R mpl9r = new mpl9R(njTMcn, null, 1);
                if (z2) {
                    v4v3QFHZ2.f6rOkeW(new IBgmF(EffectDef_t4.UgSSdblux, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, mpl9r));
                }
                GsFVlkG[] gsFVlkGArr2 = GsFVlkG.AAWjF6fH;
                boolean ezDzCv6 = daAp3zg.ezDzCv6(ffwSpBk2.yzolvGg().whjgU);
                NjTMcn njTMcn2 = new NjTMcn(umloksz, i3, new QlyeMVX8a(ffwSpBk2, skjdi, i4));
                Resources resources2 = context.getResources();
                mpl9R mpl9r2 = new mpl9R(njTMcn2, null, 1);
                if (!ezDzCv6) {
                    v4v3QFHZ2.f6rOkeW(new IBgmF(EffectDef_t4.HFMOOd6dn, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, mpl9r2));
                }
                GsFVlkG[] gsFVlkGArr3 = GsFVlkG.AAWjF6fH;
                boolean z3 = ((Boolean) ffwSpBk2.ETXmI.getValue()).booleanValue() && (hlw7qcz = (hLW7qcz) ffwSpBk2.LjzdkTaiR.getValue()) != null && hlw7qcz.f6rOkeW.getDescription().hasMimeType("text/*");
                NjTMcn njTMcn3 = new NjTMcn(umloksz, i3, new QlyeMVX8a(ffwSpBk2, skjdi, 3));
                Resources resources3 = context.getResources();
                mpl9R mpl9r3 = new mpl9R(njTMcn3, null, 1);
                if (z3) {
                    v4v3QFHZ2.f6rOkeW(new IBgmF(EffectDef_t4.pCMOplmOO, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, mpl9r3));
                }
                GsFVlkG[] gsFVlkGArr4 = GsFVlkG.AAWjF6fH;
                boolean Ads_z4 = daAp3zg.ul9uLJUM(ffwSpBk2.yzolvGg().whjgU) != ffwSpBk2.yzolvGg().f6rOkeW.AAWjF6fH.length();
                OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: cMNMwBUot
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i17 = i5;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        FfwSpBk ffwSpBk3 = ffwSpBk2;
                        switch (i17) {
                            case 0:
                                break;
                            case 1:
                                TYxuuP l844Z7 = FfwSpBk.l844Z(ffwSpBk3.yzolvGg().f6rOkeW, PoseTrack_ATPsxy9L.HFMOOd6dn(0, ffwSpBk3.yzolvGg().f6rOkeW.AAWjF6fH.length()));
                                ffwSpBk3.ezDzCv6.invoke(l844Z7);
                                long j5 = l844Z7.whjgU;
                                ffwSpBk3.v1apS = new daAp3zg(j5);
                                ffwSpBk3.rGxYDgGQl = TYxuuP.f6rOkeW(ffwSpBk3.rGxYDgGQl, null, j5, 5);
                                ffwSpBk3.pCMOplmOO(true);
                                break;
                            default:
                                OeH2scV0n oeH2scV0n2 = ffwSpBk3.UgSSdblux;
                                if (oeH2scV0n2 != null) {
                                    oeH2scV0n2.f6rOkeW();
                                    break;
                                }
                                break;
                        }
                        return rHta768t2;
                    }
                };
                OeH2scV0n oeH2scV0n2 = new OeH2scV0n() { // from class: cMNMwBUot
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i17 = i6;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        FfwSpBk ffwSpBk3 = ffwSpBk2;
                        switch (i17) {
                            case 0:
                                break;
                            case 1:
                                TYxuuP l844Z7 = FfwSpBk.l844Z(ffwSpBk3.yzolvGg().f6rOkeW, PoseTrack_ATPsxy9L.HFMOOd6dn(0, ffwSpBk3.yzolvGg().f6rOkeW.AAWjF6fH.length()));
                                ffwSpBk3.ezDzCv6.invoke(l844Z7);
                                long j5 = l844Z7.whjgU;
                                ffwSpBk3.v1apS = new daAp3zg(j5);
                                ffwSpBk3.rGxYDgGQl = TYxuuP.f6rOkeW(ffwSpBk3.rGxYDgGQl, null, j5, 5);
                                ffwSpBk3.pCMOplmOO(true);
                                break;
                            default:
                                OeH2scV0n oeH2scV0n22 = ffwSpBk3.UgSSdblux;
                                if (oeH2scV0n22 != null) {
                                    oeH2scV0n22.f6rOkeW();
                                    break;
                                }
                                break;
                        }
                        return rHta768t2;
                    }
                };
                Resources resources4 = context.getResources();
                mpl9R mpl9r4 = new mpl9R(oeH2scV0n2, oeH2scV0n, 1);
                if (Ads_z4) {
                    v4v3QFHZ2.f6rOkeW(new IBgmF(EffectDef_t4.ADIKda, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, mpl9r4));
                }
                GsFVlkG[] gsFVlkGArr5 = GsFVlkG.AAWjF6fH;
                boolean z5 = ((Boolean) ffwSpBk2.ETXmI.getValue()).booleanValue() && daAp3zg.ezDzCv6(ffwSpBk2.yzolvGg().whjgU);
                OeH2scV0n oeH2scV0n3 = new OeH2scV0n() { // from class: cMNMwBUot
                    @Override // defpackage.OeH2scV0n
                    public final Object f6rOkeW() {
                        int i17 = i4;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        FfwSpBk ffwSpBk3 = ffwSpBk2;
                        switch (i17) {
                            case 0:
                                break;
                            case 1:
                                TYxuuP l844Z7 = FfwSpBk.l844Z(ffwSpBk3.yzolvGg().f6rOkeW, PoseTrack_ATPsxy9L.HFMOOd6dn(0, ffwSpBk3.yzolvGg().f6rOkeW.AAWjF6fH.length()));
                                ffwSpBk3.ezDzCv6.invoke(l844Z7);
                                long j5 = l844Z7.whjgU;
                                ffwSpBk3.v1apS = new daAp3zg(j5);
                                ffwSpBk3.rGxYDgGQl = TYxuuP.f6rOkeW(ffwSpBk3.rGxYDgGQl, null, j5, 5);
                                ffwSpBk3.pCMOplmOO(true);
                                break;
                            default:
                                OeH2scV0n oeH2scV0n22 = ffwSpBk3.UgSSdblux;
                                if (oeH2scV0n22 != null) {
                                    oeH2scV0n22.f6rOkeW();
                                    break;
                                }
                                break;
                        }
                        return rHta768t2;
                    }
                };
                Resources resources5 = context.getResources();
                mpl9R mpl9r5 = new mpl9R(oeH2scV0n3, null, 1);
                if (z5) {
                    v4v3QFHZ2.f6rOkeW(new IBgmF(EffectDef_t4.AAWjF6fH, resources5.getString(R.string.autofill), 0, mpl9r5));
                }
                v4v3QFHZ2.f6rOkeW(pf8d9x7);
                break;
            case 10:
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj4;
                s1O9w6Ua s1o9w6ua = (s1O9w6Ua) obj3;
                String str12 = (String) obj;
                str12.getClass();
                ((bcOBOeMNL) obj2).setValue(null);
                if (!FrFCZD.M2b6zB(str12)) {
                    hZG6iE9.invoke(s1o9w6ua, FrFCZD.KGq6Kc274(str12).toString());
                    break;
                }
                break;
            default:
                dLG4I dlg4i3 = (dLG4I) obj4;
                List list4 = (List) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                int intValue12 = ((Integer) obj).intValue();
                bcoboemnl.setValue(Boolean.valueOf(intValue12 == 2));
                dlg4i3.invoke(list4.get(intValue12));
                break;
        }
        return rHta768t;
    }
}
