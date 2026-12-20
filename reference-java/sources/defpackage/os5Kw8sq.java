package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class os5Kw8sq implements HZG6iE9 {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ os5Kw8sq(de0C1i de0c1i, de0C1i de0c1i2, r6tv99dhV r6tv99dhv, NVU1I76T nvu1i76t, Timeline_DK9QFO dk9qfo, long j, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, N1fObMQ n1fObMQ, t5tKsKVF0 t5tkskvf0) {
        this.QVd7WzeM = de0c1i;
        this.ETXmI = de0c1i2;
        this.yzolvGg = r6tv99dhv;
        this.LyrUgTu = nvu1i76t;
        this.wZgCypW = dk9qfo;
        this.AAWjF6fH = j;
        this.K9OlLG = ku1ncc8j;
        this.VqSO4Lt = biWD0;
        this.qLct9R1Ik = n1fObMQ;
        this.rj2oTU = t5tkskvf0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x03fa, code lost:
    
        if (r13 == null) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x030c A[Catch: all -> 0x01db, TryCatch #1 {all -> 0x01db, blocks: (B:51:0x01e8, B:53:0x01ee, B:54:0x01f8, B:56:0x01fe, B:68:0x0206, B:58:0x020e, B:61:0x021f, B:70:0x022f, B:71:0x023f, B:73:0x0245, B:75:0x0258, B:80:0x025e, B:81:0x0267, B:83:0x0275, B:85:0x0286, B:87:0x0294, B:89:0x029a, B:93:0x02b7, B:100:0x02fa, B:104:0x0306, B:106:0x030c, B:108:0x0316, B:109:0x0318, B:111:0x0346, B:113:0x034c, B:114:0x0372, B:124:0x0358, B:126:0x0364, B:127:0x036d, B:138:0x01d1), top: B:137:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034c A[Catch: all -> 0x01db, TryCatch #1 {all -> 0x01db, blocks: (B:51:0x01e8, B:53:0x01ee, B:54:0x01f8, B:56:0x01fe, B:68:0x0206, B:58:0x020e, B:61:0x021f, B:70:0x022f, B:71:0x023f, B:73:0x0245, B:75:0x0258, B:80:0x025e, B:81:0x0267, B:83:0x0275, B:85:0x0286, B:87:0x0294, B:89:0x029a, B:93:0x02b7, B:100:0x02fa, B:104:0x0306, B:106:0x030c, B:108:0x0316, B:109:0x0318, B:111:0x0346, B:113:0x034c, B:114:0x0372, B:124:0x0358, B:126:0x0364, B:127:0x036d, B:138:0x01d1), top: B:137:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0358 A[Catch: all -> 0x01db, TryCatch #1 {all -> 0x01db, blocks: (B:51:0x01e8, B:53:0x01ee, B:54:0x01f8, B:56:0x01fe, B:68:0x0206, B:58:0x020e, B:61:0x021f, B:70:0x022f, B:71:0x023f, B:73:0x0245, B:75:0x0258, B:80:0x025e, B:81:0x0267, B:83:0x0275, B:85:0x0286, B:87:0x0294, B:89:0x029a, B:93:0x02b7, B:100:0x02fa, B:104:0x0306, B:106:0x030c, B:108:0x0316, B:109:0x0318, B:111:0x0346, B:113:0x034c, B:114:0x0372, B:124:0x0358, B:126:0x0364, B:127:0x036d, B:138:0x01d1), top: B:137:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ee A[Catch: all -> 0x01db, TryCatch #1 {all -> 0x01db, blocks: (B:51:0x01e8, B:53:0x01ee, B:54:0x01f8, B:56:0x01fe, B:68:0x0206, B:58:0x020e, B:61:0x021f, B:70:0x022f, B:71:0x023f, B:73:0x0245, B:75:0x0258, B:80:0x025e, B:81:0x0267, B:83:0x0275, B:85:0x0286, B:87:0x0294, B:89:0x029a, B:93:0x02b7, B:100:0x02fa, B:104:0x0306, B:106:0x030c, B:108:0x0316, B:109:0x0318, B:111:0x0346, B:113:0x034c, B:114:0x0372, B:124:0x0358, B:126:0x0364, B:127:0x036d, B:138:0x01d1), top: B:137:0x01d1 }] */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        m9fuUr m9fuur;
        List list;
        Object obj3;
        int i;
        Long l;
        Map map;
        Map map2;
        List list2;
        long j;
        Map map3;
        Map map4;
        Map map5;
        Map map6;
        ixiNe YOD5Gbn6z;
        List list3;
        Map map7;
        wrznDVW wrzndvw;
        Collection collection;
        long j2;
        Map map8;
        Map map9;
        Map map10;
        List list4;
        Map map11;
        DSuqhX f6rOkeW;
        long j3;
        Map map12;
        float[] fArr;
        List list5;
        GLRender_JSgGb7 jSgGb7;
        Map map13;
        Map map14;
        GLRender_JSgGb7 jSgGb72;
        xuhRWx0Hg xuhrwx0hg;
        Map map15;
        long j4;
        Map map16;
        Map map17;
        Map map18;
        wrznDVW wrzndvw2;
        GLRender_JSgGb7 jSgGb73;
        DSuqhX f6rOkeW2;
        GLRender_JSgGb7 jSgGb74;
        long j5;
        Map map19;
        float[] fArr2;
        Map map20;
        List list6;
        Map map21;
        Map map22;
        Iterator it;
        boolean Ads_z;
        long j6;
        Map map23;
        Map map24;
        Map map25;
        Xke4AdRM xke4AdRM;
        Map map26;
        switch (this.ADIKda) {
            case 0:
                de0C1i de0c1i = (de0C1i) this.QVd7WzeM;
                de0C1i de0c1i2 = (de0C1i) this.ETXmI;
                r6tv99dhV r6tv99dhv = (r6tv99dhV) this.yzolvGg;
                NVU1I76T nvu1i76t = (NVU1I76T) this.LyrUgTu;
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) this.wZgCypW;
                long j7 = this.AAWjF6fH;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.K9OlLG;
                BiWD0 biWD0 = (BiWD0) this.VqSO4Lt;
                N1fObMQ n1fObMQ = (N1fObMQ) this.qLct9R1Ik;
                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) this.rj2oTU;
                String str = (String) obj;
                float floatValue = ((Float) obj2).floatValue();
                str.getClass();
                gxyqcTMAJ YaynioL8 = Timeline_G5BExk.YaynioL8(de0c1i, de0c1i2, str);
                float f = (YaynioL8 == null || (m9fuur = YaynioL8.f6rOkeW) == null) ? 0.0f : m9fuur.l844Z;
                PiPCnBQ piPCnBQ = PiPCnBQ.ROTATION;
                float f2 = floatValue - f;
                fHqyRIS rHZZw = Timeline_G5BExk.rHZZw(r6tv99dhv, nvu1i76t, dk9qfo, de0c1i, str);
                Timeline_G5BExk.mTwSo6MX3(nvu1i76t, j7, ku1ncc8j, biWD0, r6tv99dhv, dk9qfo, n1fObMQ, t5tkskvf0, str, new DataModel_yluye(piPCnBQ, Float.valueOf(f2 - (rHZZw != null ? rHZZw.ezDzCv6 : 0.0f))));
                return RHta768t.f6rOkeW;
            default:
                List list7 = (List) this.QVd7WzeM;
                GLRender_JSgGb7 jSgGb75 = (GLRender_JSgGb7) this.ETXmI;
                wrznDVW wrzndvw3 = (wrznDVW) this.yzolvGg;
                Map map27 = (Map) this.LyrUgTu;
                long j8 = this.AAWjF6fH;
                Map map28 = (Map) this.wZgCypW;
                Map map29 = (Map) this.K9OlLG;
                Map map30 = (Map) this.VqSO4Lt;
                float[] fArr3 = (float[]) this.qLct9R1Ik;
                List list8 = (List) this.rj2oTU;
                Long l2 = (Long) obj;
                long longValue = l2.longValue();
                int intValue = ((Integer) obj2).intValue();
                Collection collection2 = iSrlW8ZYG.ADIKda;
                List u7AVZt5 = PoseTrack_hIZMnwM.u7AVZt5(list7, longValue, jSgGb75.ezDzCv6.wZgCypW);
                Iterator it2 = u7AVZt5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj3 = it2.next();
                        list = list8;
                        if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, wrzndvw3.f6rOkeW)) {
                            list8 = list;
                        }
                    } else {
                        list = list8;
                        obj3 = null;
                    }
                }
                wrznDVW wrzndvw4 = (wrznDVW) obj3;
                wrznDVW wrzndvw5 = wrzndvw4 == null ? wrzndvw3 : wrzndvw4;
                dLG4I dlg4i = jSgGb75.ezDzCv6.BeCsUfuE;
                Map map31 = (dlg4i == null || (map26 = (Map) dlg4i.invoke(l2)) == null) ? map27 : map26;
                boolean LyrUgTu = Timeline_vOY1MgJ.LyrUgTu(u7AVZt5);
                List list9 = (List) map27.get(wrzndvw3.f6rOkeW);
                boolean efpUr = EffectDef_kpF3wsvz.efpUr((list9 == null || (xke4AdRM = (Xke4AdRM) BVWVeKmIb.rhcemTaC(list9, intValue)) == null) ? null : xke4AdRM.f6rOkeW, "posterize_time");
                map28.getClass();
                map29.getClass();
                if (efpUr) {
                    dLG4I dlg4i2 = jSgGb75.ezDzCv6.LyrUgTu;
                    if (dlg4i2 == null || (map25 = (Map) dlg4i2.invoke(l2)) == null) {
                        l = l2;
                        j6 = longValue;
                        map23 = map29;
                        map24 = map30;
                        i = intValue;
                    } else {
                        l = l2;
                        j6 = longValue;
                        map23 = map29;
                        i = intValue;
                        Map u7AVZt52 = jSgGb75.u7AVZt5(map25, j6, map23, map30, map31, j8);
                        map24 = map30;
                        j8 = j8;
                        if (u7AVZt52 != null) {
                            list2 = u7AVZt5;
                            map = map28;
                            map4 = map23;
                            j = j6;
                            map5 = u7AVZt52;
                            map3 = map31;
                            map2 = map24;
                        }
                    }
                    list2 = u7AVZt5;
                    map = map28;
                    map3 = map31;
                    map4 = map23;
                    map2 = map24;
                    j = j6;
                    map5 = map;
                } else {
                    i = intValue;
                    l = l2;
                    Map map32 = map31;
                    Map HumColm = jSgGb75.HumColm(longValue, j8, u7AVZt5, map28, map29, map30, map32);
                    map = map28;
                    map2 = map30;
                    list2 = u7AVZt5;
                    j8 = j8;
                    j = longValue;
                    map3 = map32;
                    map4 = map29;
                    map5 = HumColm;
                }
                if (efpUr) {
                    long j9 = j;
                    List list10 = list2;
                    long j10 = j8;
                    Map map33 = map5;
                    xuhRWx0Hg xuhrwx0hg2 = jSgGb75.ezDzCv6;
                    if (xuhrwx0hg2.w1oFEcp8 == 0) {
                        ixiNe ul9uLJUM = xuhrwx0hg2.ul9uLJUM(list10, map33, j9, j10, map4);
                        map5 = map33;
                        list3 = list10;
                        j = j9;
                        j8 = j10;
                        YOD5Gbn6z = ul9uLJUM;
                        map6 = map3;
                        xuhRWx0Hg xuhrwx0hg3 = jSgGb75.ezDzCv6;
                        if (YOD5Gbn6z != null || YOD5Gbn6z.equals(xuhrwx0hg3.whjgU)) {
                            long j11 = j;
                            Map map34 = map6;
                            map7 = map5;
                            Long l3 = l;
                            Map map35 = map2;
                            wrzndvw = wrzndvw5;
                            List list11 = list;
                            String str2 = wrzndvw3.f6rOkeW;
                            collection = (List) map34.get(str2);
                            if (collection == null) {
                                collection = collection2;
                            }
                            Map rinpGNjq6 = P70L5.rinpGNjq6(map34, new DataModel_yluye(str2, BVWVeKmIb.tDwmhV29(collection, i)));
                            List list12 = list3;
                            Map map36 = map35;
                            long j12 = j8;
                            Map map37 = map4;
                            jSgGb75.UgSSdblux.BeCsUfuE(fArr3, j11, j12, list12, map7, map37, map36, rinpGNjq6);
                            Map map38 = rinpGNjq6;
                            float[] fArr4 = fArr3;
                            long j13 = j12;
                            List list13 = list12;
                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                if (!LyrUgTu && !efpUr) {
                                    dLG4I dlg4i3 = jSgGb75.ezDzCv6.LyrUgTu;
                                    if (dlg4i3 != null && (map10 = (Map) dlg4i3.invoke(l3)) != null) {
                                        j2 = j11;
                                        map8 = map37;
                                        map9 = jSgGb75.u7AVZt5(map10, j2, map8, map36, map34, j13);
                                        j13 = j13;
                                        break;
                                    }
                                } else {
                                    j2 = j11;
                                    map8 = map37;
                                    map9 = map7;
                                }
                                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    ArrayList arrayList = new ArrayList();
                                    boolean z2 = false;
                                    for (Object obj4 : list13) {
                                        List list14 = list11;
                                        if (z2) {
                                            arrayList.add(obj4);
                                            map14 = map38;
                                            jSgGb72 = jSgGb75;
                                        } else {
                                            map14 = map38;
                                            jSgGb72 = jSgGb75;
                                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj4).f6rOkeW, wrzndvw3.f6rOkeW)) {
                                                arrayList.add(obj4);
                                                list11 = list14;
                                                map38 = map14;
                                                jSgGb75 = jSgGb72;
                                                z2 = true;
                                            }
                                        }
                                        list11 = list14;
                                        map38 = map14;
                                        jSgGb75 = jSgGb72;
                                    }
                                    list4 = list11;
                                    map11 = map38;
                                    GLRender_JSgGb7 jSgGb76 = jSgGb75;
                                    List ICM9sxe = BVWVeKmIb.ICM9sxe(arrayList, 1);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj5 : ICM9sxe) {
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj5).AAWjF6fH, wrzndvw3.AAWjF6fH)) {
                                            arrayList2.add(obj5);
                                        }
                                    }
                                    Iterator it3 = new lfRFENUDn(arrayList2).iterator();
                                    while (true) {
                                        rjm8YnxOG rjm8ynxog = (rjm8YnxOG) it3;
                                        if (((ListIterator) rjm8ynxog.AAWjF6fH).hasPrevious()) {
                                            wrznDVW wrzndvw6 = (wrznDVW) ((ListIterator) rjm8ynxog.AAWjF6fH).previous();
                                            if (!wrzndvw6.K9OlLG(j2, j13) || EffectDef_kpF3wsvz.efpUr(map8.get(wrzndvw6.f6rOkeW), Boolean.FALSE)) {
                                                j3 = j2;
                                                map12 = map9;
                                                fArr = fArr4;
                                                list5 = list13;
                                                jSgGb7 = jSgGb76;
                                                map13 = map8;
                                            } else if (wrzndvw6.ul9uLJUM instanceof WqvhZ9) {
                                                long j14 = j13;
                                                float[] fArr5 = fArr4;
                                                Map map39 = map8;
                                                long j15 = j2;
                                                fArr = fArr5;
                                                jSgGb7 = jSgGb76;
                                                List list15 = list13;
                                                jSgGb7.IexGxNR(wrzndvw6, 0, fArr, j15, j14, list15, map9, map39, map36, map34, null);
                                                j3 = j15;
                                                j13 = j14;
                                                list5 = list15;
                                                map12 = map9;
                                                map13 = map39;
                                            } else {
                                                long j16 = j2;
                                                map12 = map9;
                                                float[] fArr6 = fArr4;
                                                Map map40 = map36;
                                                list5 = list13;
                                                jSgGb7 = jSgGb76;
                                                map13 = map8;
                                                jSgGb7.nRQYckxJL(wrzndvw6, fArr6, j16, j13, list5, map12, map13, map40, -1L, -1, map34, null, null);
                                                fArr = fArr6;
                                                j3 = j16;
                                                map36 = map40;
                                            }
                                            jSgGb76 = jSgGb7;
                                            fArr4 = fArr;
                                            list13 = list5;
                                            map8 = map13;
                                            j2 = j3;
                                            map9 = map12;
                                        } else {
                                            jSgGb75 = jSgGb76;
                                        }
                                    }
                                } else {
                                    list4 = list11;
                                    map11 = map38;
                                }
                                long j17 = j2;
                                Map map41 = map9;
                                float[] fArr7 = fArr4;
                                List list16 = list13;
                                Map map42 = map8;
                                Map map43 = (!efpUr || (wrzndvw.ul9uLJUM instanceof uPkbNEF)) ? map7 : map;
                                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    String str3 = wrzndvw3.f6rOkeW;
                                    m9fuUr m9fuur2 = (m9fuUr) map43.get(str3);
                                    if (m9fuur2 == null) {
                                        m9fuur2 = wrzndvw3.l844Z;
                                    }
                                    map43 = P70L5.rinpGNjq6(map41, new DataModel_yluye(str3, m9fuUr.f6rOkeW(m9fuur2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015)));
                                }
                                Map map44 = map43;
                                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    f6rOkeW = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                                } else {
                                    DSuqhX dSuqhX = (DSuqhX) map36.get(wrzndvw3.f6rOkeW);
                                    if (dSuqhX == null) {
                                        dSuqhX = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                                    }
                                    f6rOkeW = DSuqhX.f6rOkeW(dSuqhX, 2);
                                }
                                jSgGb75.vm8bbaTX(wrzndvw, fArr7, j17, j13, list16, map44, map42, P70L5.rinpGNjq6(map36, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW)), -1L, -1, map11, list4);
                            }
                            j2 = j11;
                            map8 = map37;
                            map9 = map;
                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                            }
                            long j172 = j2;
                            Map map412 = map9;
                            float[] fArr72 = fArr4;
                            List list162 = list13;
                            Map map422 = map8;
                            if (efpUr) {
                            }
                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                            }
                            Map map442 = map43;
                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                            }
                            jSgGb75.vm8bbaTX(wrzndvw, fArr72, j172, j13, list162, map442, map422, P70L5.rinpGNjq6(map36, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW)), -1L, -1, map11, list4);
                        } else {
                            ixiNe ixine = xuhrwx0hg3.whjgU;
                            xuhrwx0hg3.whjgU = YOD5Gbn6z;
                            try {
                                String str4 = wrzndvw3.f6rOkeW;
                                Collection collection3 = (List) map6.get(str4);
                                try {
                                    Map rinpGNjq62 = P70L5.rinpGNjq6(map6, new DataModel_yluye(str4, BVWVeKmIb.tDwmhV29(collection3 == null ? collection2 : collection3, i)));
                                    Long l4 = l;
                                    Map map45 = map4;
                                    Map map46 = map5;
                                    List list17 = list3;
                                    long j18 = j8;
                                    long j19 = j;
                                    Map map47 = map2;
                                    jSgGb75.UgSSdblux.BeCsUfuE(fArr3, j19, j18, list17, map46, map45, map47, rinpGNjq62);
                                    float[] fArr8 = fArr3;
                                    long j20 = j18;
                                    List list18 = list17;
                                    if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                        if (LyrUgTu || efpUr) {
                                            map15 = map6;
                                            j4 = j19;
                                            map16 = map45;
                                            xuhrwx0hg = xuhrwx0hg3;
                                            map17 = map46;
                                        } else {
                                            dLG4I dlg4i4 = jSgGb75.ezDzCv6.LyrUgTu;
                                            if (dlg4i4 != null) {
                                                Map map48 = (Map) dlg4i4.invoke(l4);
                                                if (map48 != null) {
                                                    j4 = j19;
                                                    map16 = map45;
                                                    Map map49 = map6;
                                                    xuhrwx0hg = xuhrwx0hg3;
                                                    try {
                                                        map17 = jSgGb75.u7AVZt5(map48, j4, map16, map47, map49, j20);
                                                        map15 = map49;
                                                        j20 = j20;
                                                        if (map17 == null) {
                                                            map17 = map;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        xuhrwx0hg.qLct9R1Ik(ixine);
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                        if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                            ArrayList arrayList3 = new ArrayList();
                                            Iterator it4 = list18.iterator();
                                            boolean z3 = false;
                                            while (it4.hasNext()) {
                                                GLRender_JSgGb7 jSgGb77 = jSgGb75;
                                                Object next = it4.next();
                                                if (z3) {
                                                    arrayList3.add(next);
                                                    it = it4;
                                                    Ads_z = z3;
                                                } else {
                                                    it = it4;
                                                    Ads_z = z3;
                                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, wrzndvw3.f6rOkeW)) {
                                                        arrayList3.add(next);
                                                        jSgGb75 = jSgGb77;
                                                        it4 = it;
                                                        z3 = true;
                                                    }
                                                }
                                                jSgGb75 = jSgGb77;
                                                it4 = it;
                                                z3 = Ads_z;
                                            }
                                            GLRender_JSgGb7 jSgGb78 = jSgGb75;
                                            List ICM9sxe2 = BVWVeKmIb.ICM9sxe(arrayList3, 1);
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator it5 = ICM9sxe2.iterator();
                                            while (it5.hasNext()) {
                                                Object next2 = it5.next();
                                                Iterator it6 = it5;
                                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next2).AAWjF6fH, wrzndvw3.AAWjF6fH)) {
                                                    arrayList4.add(next2);
                                                }
                                                it5 = it6;
                                            }
                                            Iterator it7 = new lfRFENUDn(arrayList4).iterator();
                                            while (true) {
                                                rjm8YnxOG rjm8ynxog2 = (rjm8YnxOG) it7;
                                                if (((ListIterator) rjm8ynxog2.AAWjF6fH).hasPrevious()) {
                                                    wrznDVW wrzndvw7 = (wrznDVW) ((ListIterator) rjm8ynxog2.AAWjF6fH).previous();
                                                    if (!wrzndvw7.K9OlLG(j4, j20) || EffectDef_kpF3wsvz.efpUr(map16.get(wrzndvw7.f6rOkeW), Boolean.FALSE)) {
                                                        jSgGb74 = jSgGb78;
                                                        j5 = j4;
                                                        map19 = map17;
                                                        fArr2 = fArr8;
                                                        map20 = map47;
                                                        list6 = list18;
                                                        map21 = map16;
                                                    } else if (wrzndvw7.ul9uLJUM instanceof WqvhZ9) {
                                                        long DataModel_j21 = j20;
                                                        float[] fArr9 = fArr8;
                                                        Map map50 = map16;
                                                        long j22 = j4;
                                                        fArr2 = fArr9;
                                                        jSgGb74 = jSgGb78;
                                                        List list19 = list18;
                                                        jSgGb74.IexGxNR(wrzndvw7, 0, fArr2, j22, DataModel_j21, list19, map17, map50, map47, map15, null);
                                                        j5 = j22;
                                                        j20 = DataModel_j21;
                                                        list6 = list19;
                                                        map19 = map17;
                                                        map21 = map50;
                                                        map20 = map47;
                                                    } else {
                                                        jSgGb74 = jSgGb78;
                                                        map19 = map17;
                                                        list6 = list18;
                                                        map21 = map16;
                                                        long j23 = j4;
                                                        float[] fArr10 = fArr8;
                                                        map20 = map47;
                                                        jSgGb74.nRQYckxJL(wrzndvw7, fArr10, j23, j20, list6, map19, map21, map20, -1L, -1, map15, null, null);
                                                        fArr2 = fArr10;
                                                        j5 = j23;
                                                        map22 = map15;
                                                        jSgGb78 = jSgGb74;
                                                        map15 = map22;
                                                        list18 = list6;
                                                        map16 = map21;
                                                        map47 = map20;
                                                        fArr8 = fArr2;
                                                        map17 = map19;
                                                        j4 = j5;
                                                    }
                                                    map22 = map15;
                                                    jSgGb78 = jSgGb74;
                                                    map15 = map22;
                                                    list18 = list6;
                                                    map16 = map21;
                                                    map47 = map20;
                                                    fArr8 = fArr2;
                                                    map17 = map19;
                                                    j4 = j5;
                                                } else {
                                                    jSgGb75 = jSgGb78;
                                                }
                                            }
                                        }
                                        long j24 = j4;
                                        Map map51 = map17;
                                        float[] fArr11 = fArr8;
                                        Map map52 = map47;
                                        List list20 = list18;
                                        Map map53 = map16;
                                        if (!efpUr && !(wrzndvw5.ul9uLJUM instanceof uPkbNEF)) {
                                            map18 = map;
                                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                                wrzndvw2 = wrzndvw5;
                                            } else {
                                                String str5 = wrzndvw3.f6rOkeW;
                                                m9fuUr m9fuur3 = (m9fuUr) map18.get(str5);
                                                if (m9fuur3 == null) {
                                                    m9fuur3 = wrzndvw3.l844Z;
                                                }
                                                wrzndvw2 = wrzndvw5;
                                                map18 = P70L5.rinpGNjq6(map51, new DataModel_yluye(str5, m9fuUr.f6rOkeW(m9fuur3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015)));
                                            }
                                            Map map54 = map18;
                                            if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                                jSgGb73 = jSgGb75;
                                                DSuqhX dSuqhX2 = (DSuqhX) map52.get(wrzndvw3.f6rOkeW);
                                                if (dSuqhX2 == null) {
                                                    dSuqhX2 = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                                                }
                                                f6rOkeW2 = DSuqhX.f6rOkeW(dSuqhX2, 2);
                                            } else {
                                                jSgGb73 = jSgGb75;
                                                f6rOkeW2 = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                                            }
                                            jSgGb73.vm8bbaTX(wrzndvw2, fArr11, j24, j20, list20, map54, map53, P70L5.rinpGNjq6(map52, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW2)), -1L, -1, rinpGNjq62, list);
                                            xuhrwx0hg.qLct9R1Ik(ixine);
                                        }
                                        map18 = map46;
                                        if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                        }
                                        Map map542 = map18;
                                        if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                        }
                                        jSgGb73.vm8bbaTX(wrzndvw2, fArr11, j24, j20, list20, map542, map53, P70L5.rinpGNjq6(map52, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW2)), -1L, -1, rinpGNjq62, list);
                                        xuhrwx0hg.qLct9R1Ik(ixine);
                                    }
                                    map15 = map6;
                                    j4 = j19;
                                    map16 = map45;
                                    xuhrwx0hg = xuhrwx0hg3;
                                    map17 = map;
                                    if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    }
                                    long j242 = j4;
                                    Map map512 = map17;
                                    float[] fArr112 = fArr8;
                                    Map map522 = map47;
                                    List list202 = list18;
                                    Map map532 = map16;
                                    if (!efpUr) {
                                        map18 = map;
                                        if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                        }
                                        Map map5422 = map18;
                                        if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                        }
                                        jSgGb73.vm8bbaTX(wrzndvw2, fArr112, j242, j20, list202, map5422, map532, P70L5.rinpGNjq6(map522, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW2)), -1L, -1, rinpGNjq62, list);
                                        xuhrwx0hg.qLct9R1Ik(ixine);
                                    }
                                    map18 = map46;
                                    if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    }
                                    Map map54222 = map18;
                                    if (pE6DD.VqSO4Lt(wrzndvw3)) {
                                    }
                                    jSgGb73.vm8bbaTX(wrzndvw2, fArr112, j242, j20, list202, map54222, map532, P70L5.rinpGNjq6(map522, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW2)), -1L, -1, rinpGNjq62, list);
                                    xuhrwx0hg.qLct9R1Ik(ixine);
                                } catch (Throwable th2) {
                                    th = th2;
                                    xuhrwx0hg = xuhrwx0hg3;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                xuhrwx0hg = xuhrwx0hg3;
                            }
                        }
                        return RHta768t.f6rOkeW;
                    }
                    map5 = map33;
                    list2 = list10;
                    j = j9;
                    j8 = j10;
                }
                map6 = map3;
                List list21 = list2;
                Map map55 = map4;
                YOD5Gbn6z = jSgGb75.YOD5Gbn6z(list21, map5, j, j8, map55);
                map4 = map55;
                list3 = list21;
                xuhRWx0Hg xuhrwx0hg32 = jSgGb75.ezDzCv6;
                if (YOD5Gbn6z != null) {
                }
                long j112 = j;
                Map map342 = map6;
                map7 = map5;
                Long l32 = l;
                Map map352 = map2;
                wrzndvw = wrzndvw5;
                List list112 = list;
                String str22 = wrzndvw3.f6rOkeW;
                collection = (List) map342.get(str22);
                if (collection == null) {
                }
                Map rinpGNjq63 = P70L5.rinpGNjq6(map342, new DataModel_yluye(str22, BVWVeKmIb.tDwmhV29(collection, i)));
                List list122 = list3;
                Map map362 = map352;
                long j122 = j8;
                Map map372 = map4;
                jSgGb75.UgSSdblux.BeCsUfuE(fArr3, j112, j122, list122, map7, map372, map362, rinpGNjq63);
                Map map382 = rinpGNjq63;
                float[] fArr42 = fArr3;
                long j132 = j122;
                List list132 = list122;
                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                }
                j2 = j112;
                map8 = map372;
                map9 = map;
                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                }
                long j1722 = j2;
                Map map4122 = map9;
                float[] fArr722 = fArr42;
                List list1622 = list132;
                Map map4222 = map8;
                if (efpUr) {
                }
                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                }
                Map map4422 = map43;
                if (pE6DD.VqSO4Lt(wrzndvw3)) {
                }
                jSgGb75.vm8bbaTX(wrzndvw, fArr722, j1722, j132, list1622, map4422, map4222, P70L5.rinpGNjq6(map362, new DataModel_yluye(wrzndvw3.f6rOkeW, f6rOkeW)), -1L, -1, map11, list4);
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ os5Kw8sq(List list, GLRender_JSgGb7 jSgGb7, wrznDVW wrzndvw, Map map, long j, Map map2, Map map3, Map map4, float[] fArr, List list2) {
        this.QVd7WzeM = list;
        this.ETXmI = jSgGb7;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = map;
        this.AAWjF6fH = j;
        this.wZgCypW = map2;
        this.K9OlLG = map3;
        this.VqSO4Lt = map4;
        this.qLct9R1Ik = fArr;
        this.rj2oTU = list2;
    }
}
