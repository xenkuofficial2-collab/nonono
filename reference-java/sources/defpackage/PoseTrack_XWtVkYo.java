package defpackage;

import android.graphics.drawable.Drawable;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_XWtVkYo implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_XWtVkYo(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object qTFpCLH;
        G47j96X tDwmhV29;
        int i = this.ADIKda;
        int i2 = 0;
        int i3 = 0;
        Object obj2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                lAMYYDs lamyyds = (lAMYYDs) obj2;
                String str = (String) obj;
                str.getClass();
                if (str.length() <= 1) {
                    return str;
                }
                if ((str.charAt(0) != '/' && !new File(str).isAbsolute()) || !((Boolean) lamyyds.invoke(str)).booleanValue()) {
                    return str;
                }
                String name = new File(str).getName();
                name.getClass();
                return "keyflow:/asset/".concat(name);
            case 1:
                File file = (File) obj2;
                String str2 = (String) obj;
                str2.getClass();
                try {
                    qTFpCLH = new File(str2).getCanonicalFile();
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                File file2 = (File) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                return Boolean.valueOf(file2 != null ? (file2.isFile() && EffectDef_kpF3wsvz.efpUr(file2.getParentFile(), file)) ? 1 : 0 : 0);
            case 2:
                u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
                u6rhncywh.getClass();
                return Boolean.valueOf(u6rhncywh.f6rOkeW.equals(((u6rhnCywH) obj2).f6rOkeW));
            case 3:
                ExaRCm exaRCm = (ExaRCm) obj2;
                q6SFg92 q6sfg92 = (q6SFg92) obj;
                q6sfg92.getClass();
                return q6SFg92.f6rOkeW(q6sfg92, false, null, exaRCm.f6rOkeW, exaRCm.whjgU, exaRCm.ezDzCv6, exaRCm.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 0, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 65295);
            case 4:
                itPK1 itpk1 = (itPK1) obj2;
                q6SFg92 q6sfg922 = (q6SFg92) obj;
                q6sfg922.getClass();
                return q6SFg92.f6rOkeW(q6sfg922, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, false, null, itpk1.f6rOkeW, itpk1.whjgU, itpk1.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 36863);
            case 5:
                q6SFg92 q6sfg923 = (q6SFg92) obj;
                q6sfg923.getClass();
                return q6SFg92.f6rOkeW(q6sfg923, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, false, (vuVu21O4x) obj2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 63487);
            case 6:
                ((PoseTrack_tjtcvTYgF) obj2).nccOKIk2y(obj);
                return RHta768t.f6rOkeW;
            case 7:
                PoseTrack_FyL4l fyL4l = (PoseTrack_FyL4l) obj2;
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th2);
                synchronized (fyL4l.whjgU) {
                    try {
                        lbPc7RGt0 lbpc7rgt0 = fyL4l.ezDzCv6;
                        if (lbpc7rgt0 != null) {
                            bW8tfPp bw8tfpp = fyL4l.rGxYDgGQl;
                            a8tcdL a8tcdl = a8tcdL.AAWjF6fH;
                            bw8tfpp.getClass();
                            bw8tfpp.AAWjF6fH(null, a8tcdl);
                            lbpc7rgt0.f6rOkeW(cancellationException);
                            fyL4l.VqSO4Lt = null;
                            lbpc7rgt0.ETXmI(new Graphics_HFC7p(fyL4l, r5, th2));
                        } else {
                            fyL4l.ul9uLJUM = cancellationException;
                            bW8tfPp bw8tfpp2 = fyL4l.rGxYDgGQl;
                            a8tcdL a8tcdl2 = a8tcdL.ADIKda;
                            bw8tfpp2.getClass();
                            bw8tfpp2.AAWjF6fH(null, a8tcdl2);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return RHta768t.f6rOkeW;
            case 8:
                ((BOjgn) obj2).f6rOkeW((IMuYOR86) obj);
                return RHta768t.f6rOkeW;
            case 9:
                fGWhN fgwhn = (fGWhN) obj;
                fgwhn.getClass();
                return fGWhN.f6rOkeW(fgwhn, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (bKEGyCLGE) obj2, null, null, 223);
            case 10:
                return fGWhN.f6rOkeW((fGWhN) obj, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, (d5WrvaYu) obj2, null, 191);
            case 11:
                sV0X9q sv0x9q = (sV0X9q) obj2;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                return wrzndvw.rj2oTU == null ? wrzndvw : wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, sv0x9q, false, null, 1835007);
            case 12:
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                return wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, (eCD0vO1o) obj2, null, null, false, null, 2031615);
            case 13:
                g6fCUgsZt g6fcugszt = (g6fCUgsZt) obj2;
                eCD0vO1o ecd0vo1o = (eCD0vO1o) obj;
                ecd0vo1o.getClass();
                List list = ecd0vo1o.whjgU;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (!((Zk6Q0Gjpq) obj3).f6rOkeW.equals(g6fcugszt.whjgU.f6rOkeW)) {
                        arrayList.add(obj3);
                    }
                }
                return eCD0vO1o.f6rOkeW(ecd0vo1o, null, arrayList, 1);
            case 14:
                return PoseTrack_HQZUzW.rj2oTU(((Integer) obj).intValue(), ((ZBJonTSW) obj2).QVd7WzeM);
            case 15:
                fGWhN fgwhn2 = (fGWhN) obj;
                fgwhn2.getClass();
                return fGWhN.f6rOkeW(fgwhn2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, (eLs9D) obj2, Token.WITH);
            case 16:
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                FibivntCh fibivntCh = wrzndvw3.qLct9R1Ik;
                HashSet hashSet = (HashSet) ((UI_un0) obj2).QVd7WzeM;
                if (fibivntCh != null) {
                    List<kQodHQ> list2 = fibivntCh.f6rOkeW;
                    if (!hashSet.isEmpty() && (list2 == null || !list2.isEmpty())) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                List list3 = ((kQodHQ) it.next()).UgSSdblux;
                                if (!list3.isEmpty()) {
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        if (EffectDef_z3JbSK.qLct9R1Ik(hashSet, (fHqyRIS) it2.next())) {
                                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                            for (kQodHQ kqodhq : list2) {
                                                List list4 = kqodhq.UgSSdblux;
                                                if (!list4.isEmpty()) {
                                                    Iterator it3 = list4.iterator();
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            break;
                                                        }
                                                        if (EffectDef_z3JbSK.qLct9R1Ik(hashSet, (fHqyRIS) it3.next())) {
                                                            List<fHqyRIS> list5 = kqodhq.UgSSdblux;
                                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                                                            for (fHqyRIS fhqyris : list5) {
                                                                if (EffectDef_z3JbSK.qLct9R1Ik(hashSet, fhqyris)) {
                                                                    fhqyris = fHqyRIS.f6rOkeW(fhqyris, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, P70L5.nRQYckxJL(fhqyris.ADIKda, hashSet), 255);
                                                                }
                                                                arrayList3.add(fhqyris);
                                                            }
                                                            kqodhq = kQodHQ.f6rOkeW(kqodhq, null, null, arrayList3, 31);
                                                        }
                                                    }
                                                }
                                                arrayList2.add(kqodhq);
                                            }
                                            fibivntCh = FibivntCh.f6rOkeW(fibivntCh, arrayList2, null, 2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return wrznDVW.whjgU(wrzndvw3, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, null, false, null, 1966079);
            case 17:
                WnMok wnMok = (WnMok) obj2;
                FibivntCh fibivntCh2 = (FibivntCh) obj;
                fibivntCh2.getClass();
                List list6 = fibivntCh2.whjgU;
                list6.getClass();
                Iterator it4 = list6.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        i3 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((WnMok) it4.next()).f6rOkeW, wnMok.f6rOkeW)) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    ArrayList arrayList4 = new ArrayList(list6);
                    arrayList4.set(i3, wnMok);
                    list6 = arrayList4;
                } else if (list6.size() < 4) {
                    list6 = BVWVeKmIb.Iae6nVod2(list6, wnMok);
                }
                return FibivntCh.f6rOkeW(fibivntCh2, null, list6, 1);
            case 18:
                dihi0xo dihi0xoVar = (dihi0xo) obj2;
                EXaioM eXaioM = (EXaioM) obj;
                eXaioM.getClass();
                dihi0xoVar.getClass();
                return EXaioM.whjgU(eXaioM, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, dihi0xoVar, 31);
            case 19:
                ((HSWWpyqj) obj).getClass();
                return new tG95z(26, (B4gjIPEOo) obj2);
            case 20:
                DPe15PS dPe15PS = ((Qm9nea) obj2).QVd7WzeM;
                return Boolean.valueOf(dPe15PS != null ? dPe15PS.ezDzCv6(obj) : true);
            case 21:
                GLRender_bc9lbTAx bc9lbtax = (GLRender_bc9lbTAx) obj2;
                XsqtT4 xsqtT4 = (XsqtT4) obj;
                xsqtT4.getClass();
                ArrayList UwABhz = BVWVeKmIb.UwABhz(new llr8e(0, xsqtT4.ul9uLJUM), BVWVeKmIb.UwABhz(new llr8e(0, xsqtT4.whjgU), new llr8e(0, xsqtT4.f6rOkeW)));
                ArrayList arrayList5 = new ArrayList();
                int size = UwABhz.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj4 = UwABhz.get(i4);
                    i4++;
                    if (((Number) obj4).intValue() != 0) {
                        arrayList5.add(obj4);
                    }
                }
                zwBsJ4Ra zwbsj4ra = bc9lbtax.ul9uLJUM;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj5 = arrayList5.get(i2);
                    i2++;
                    zwbsj4ra.invoke(obj5);
                }
                return RHta768t.f6rOkeW;
            case 22:
                PgWMtC pgWMtC = ((PoseTrack_LdR6VJ) obj2).nxY6Wnl;
                pgWMtC.wG8XtF = (HCC68jVF) obj;
                if (pgWMtC.wDcZsq && (tDwmhV29 = pgWMtC.tDwmhV29()) != null && !pgWMtC.MknLd6D(tDwmhV29, pgWMtC.JDp16)) {
                    pgWMtC.YjE2wtb2 = true;
                    pgWMtC.GzHHoVv();
                }
                pgWMtC.wDcZsq = false;
                return RHta768t.f6rOkeW;
            case 23:
                PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) obj2;
                return new GXIrryl0(j2kBrMUc2.ezDzCv6(j2kBrMUc2.QVd7WzeM, ((GXIrryl0) obj).f6rOkeW, j2kBrMUc2.AAWjF6fH));
            case 24:
                return Boolean.valueOf(EffectDef_kpF3wsvz.efpUr(((bn8UgRMj) obj).f6rOkeW, (xwLV3Abo9) obj2));
            case 25:
                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj2;
                if (obj instanceof DjU2dy5) {
                    ((DjU2dy5) obj).ul9uLJUM(4);
                }
                kbp5XgXS7.f6rOkeW(obj);
                return RHta768t.f6rOkeW;
            case 26:
                PoseTrack_wEPXO wepxo = (PoseTrack_wEPXO) obj2;
                synchronized (wepxo.HFMOOd6dn) {
                    rKDzJOU rkdzjou = wepxo.ADIKda;
                    rkdzjou.getClass();
                    Object obj6 = rkdzjou.whjgU;
                    obj6.getClass();
                    int i5 = rkdzjou.ul9uLJUM;
                    MnV6U717 mnV6U717 = rkdzjou.ezDzCv6;
                    if (mnV6U717 == null) {
                        mnV6U717 = new MnV6U717();
                        rkdzjou.ezDzCv6 = mnV6U717;
                        rkdzjou.UgSSdblux.yzolvGg(obj6, mnV6U717);
                    }
                    rkdzjou.ezDzCv6(obj, i5, obj6, mnV6U717);
                }
                return RHta768t.f6rOkeW;
            case 27:
                QardIN qardIN = (QardIN) obj;
                qardIN.getClass();
                return QardIN.f6rOkeW(qardIN, null, null, null, (QnTFb4O) obj2, false, null, false, null, 991);
            case 28:
                QardIN qardIN2 = (QardIN) obj;
                qardIN2.getClass();
                return QardIN.f6rOkeW(qardIN2, null, null, (shc8cS) obj2, null, false, null, false, null, 1007);
            default:
                Drawable drawable = (Drawable) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), (int) Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                drawable.draw(Graphics_Huh3c.f6rOkeW(rGxYDgGQl));
                return RHta768t.f6rOkeW;
        }
    }
}
