package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class dJXlO9avQ implements dLG4I {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ dJXlO9avQ(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        List list;
        FibivntCh fibivntCh;
        int i = this.ADIKda;
        r2 = null;
        FibivntCh fibivntCh2 = null;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
                List list2 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
                List list3 = iSrlW8ZYG.ADIKda;
                if (list2 == null) {
                    list2 = list3;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (!EffectDef_kpF3wsvz.efpUr(((fGWhN) obj2).f6rOkeW, str)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    fGWhN fgwhn = (fGWhN) obj3;
                    eLs9D els9d = fgwhn.pCMOplmOO;
                    if (els9d != null && ((list = els9d.whjgU) == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (EffectDef_kpF3wsvz.efpUr(((eNP8ABdjK) it.next()).whjgU, str)) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj4 : list) {
                                    if (!EffectDef_kpF3wsvz.efpUr(((eNP8ABdjK) obj4).whjgU, str)) {
                                        arrayList3.add(obj4);
                                    }
                                }
                                fgwhn = fGWhN.f6rOkeW(fgwhn, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, eLs9D.f6rOkeW(els9d, false, arrayList3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 29), Token.WITH);
                            }
                        }
                    }
                    arrayList2.add(fgwhn);
                }
                List list4 = ecd0vo1o != null ? ecd0vo1o.whjgU : null;
                if (list4 != null) {
                    list3 = list4;
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list3) {
                    Zk6Q0Gjpq zk6Q0Gjpq = (Zk6Q0Gjpq) obj5;
                    if (!EffectDef_kpF3wsvz.efpUr(zk6Q0Gjpq.whjgU, str) && !EffectDef_kpF3wsvz.efpUr(zk6Q0Gjpq.ezDzCv6, str)) {
                        arrayList4.add(obj5);
                    }
                }
                break;
            case 1:
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                FibivntCh fibivntCh3 = wrzndvw2.qLct9R1Ik;
                str.getClass();
                if (fibivntCh3 != null) {
                    List list5 = fibivntCh3.whjgU;
                    List list6 = fibivntCh3.f6rOkeW;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : list6) {
                        kQodHQ kqodhq = (kQodHQ) obj6;
                        if (!EffectDef_kpF3wsvz.efpUr(kqodhq.whjgU, str) && !EffectDef_kpF3wsvz.efpUr(kqodhq.ul9uLJUM, str)) {
                            arrayList5.add(obj6);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj7 : list5) {
                        if (!EffectDef_kpF3wsvz.efpUr(((WnMok) obj7).f6rOkeW, str)) {
                            arrayList6.add(obj7);
                        }
                    }
                    if (!arrayList5.isEmpty() || !arrayList6.isEmpty()) {
                        if (arrayList5.size() == list6.size() && arrayList6.size() == list5.size()) {
                            fibivntCh = fibivntCh3;
                            break;
                        } else {
                            fibivntCh2 = new FibivntCh(arrayList5, arrayList6);
                        }
                    }
                }
                fibivntCh = fibivntCh2;
                break;
            case 2:
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r, str);
                break;
            case 3:
                ve0l8Zy8R ve0l8zy8r2 = (ve0l8Zy8R) obj;
                ve0l8zy8r2.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r2, str);
                break;
            case 4:
                ve0l8Zy8R ve0l8zy8r3 = (ve0l8Zy8R) obj;
                ve0l8zy8r3.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r3, str);
                break;
            case 5:
                ve0l8Zy8R ve0l8zy8r4 = (ve0l8Zy8R) obj;
                ve0l8zy8r4.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r4, str);
                break;
            case 6:
                ve0l8Zy8R ve0l8zy8r5 = (ve0l8Zy8R) obj;
                ve0l8zy8r5.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r5, str);
                break;
            case 7:
                ve0l8Zy8R ve0l8zy8r6 = (ve0l8Zy8R) obj;
                ve0l8zy8r6.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r6, str);
                break;
            case 8:
                ve0l8Zy8R ve0l8zy8r7 = (ve0l8Zy8R) obj;
                ve0l8zy8r7.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r7, str);
                break;
            case 9:
                QardIN qardIN = (QardIN) obj;
                qardIN.getClass();
                break;
            case 10:
                QardIN qardIN2 = (QardIN) obj;
                qardIN2.getClass();
                break;
            case 11:
                VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                ((ve0l8Zy8R) obj).ETXmI(bY4lO.BeCsUfuE, str);
                break;
            case 12:
                ve0l8Zy8R ve0l8zy8r8 = (ve0l8Zy8R) obj;
                ve0l8zy8r8.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r8, str);
                break;
            case 13:
                ve0l8Zy8R ve0l8zy8r9 = (ve0l8Zy8R) obj;
                ve0l8zy8r9.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r9, str);
                break;
            case 14:
                ve0l8Zy8R ve0l8zy8r10 = (ve0l8Zy8R) obj;
                ve0l8zy8r10.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r10, str);
                break;
            case 15:
                ve0l8Zy8R ve0l8zy8r11 = (ve0l8Zy8R) obj;
                ve0l8zy8r11.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r11, str);
                break;
            case 16:
                ve0l8Zy8R ve0l8zy8r12 = (ve0l8Zy8R) obj;
                ve0l8zy8r12.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r12, str);
                break;
            default:
                ve0l8Zy8R ve0l8zy8r13 = (ve0l8Zy8R) obj;
                ve0l8zy8r13.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r13, str);
                break;
        }
        return rHta768t;
    }
}
