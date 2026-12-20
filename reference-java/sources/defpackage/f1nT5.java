package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final /* synthetic */ class f1nT5 implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ f1nT5(PgWMtC pgWMtC, Hf7UDa hf7UDa, lbPc7RGt0 lbpc7rgt0, UI_bo0vakW6 bo0vakw6) {
        this.ADIKda = 5;
        this.AAWjF6fH = pgWMtC;
        this.QVd7WzeM = lbpc7rgt0;
        this.ETXmI = bo0vakw6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ul9uLJUM(Object obj) {
        int i;
        DataModel_TXEfk3 tXEfk3;
        Model3D_eCfmV ecfmv;
        float f;
        String str;
        double d;
        List AAWjF6fH;
        String str2;
        String str3;
        Model3D_eCfmV ecfmv2;
        List list;
        List list2;
        UI_un0 un0Var;
        Long l;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList;
        Long l2;
        int i2;
        Long l3;
        Long l4;
        int i3;
        int i4;
        float f2;
        Long l5;
        AXn6vn2N aXn6vn2N;
        Float f3;
        int i5;
        String str4;
        long j;
        d24Zke d24zke;
        List list3;
        UI_un0 un0Var2;
        Long l6;
        LinkedHashMap linkedHashMap3;
        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) this.AAWjF6fH;
        PoseTrack_mbfFPq97 mbffpq97 = (PoseTrack_mbfFPq97) this.QVd7WzeM;
        DataModel_TXEfk3 tXEfk32 = (DataModel_TXEfk3) this.ETXmI;
        Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) obj;
        ecfmv3.getClass();
        String str5 = yF7Lw.f6rOkeW;
        float f4 = mbffpq97.f6rOkeW;
        long j2 = mbffpq97.whjgU;
        long j3 = mbffpq97.ezDzCv6;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        str5.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv3.ul9uLJUM;
        List list4 = guo9vfan.kYyJL6z;
        Map map = guo9vfan.rGxYDgGQl;
        Iterator it = list4.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it.next()).f6rOkeW, str5)) {
                break;
            }
            i6++;
        }
        if (i6 < 0) {
            tXEfk3 = tXEfk32;
            ecfmv = ecfmv3;
            i = 1;
        } else {
            PoseTrack_YF7Lw yF7Lw2 = (PoseTrack_YF7Lw) list4.get(i6);
            List list5 = yF7Lw2.UgSSdblux;
            int i7 = 1;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                kD6XDyk.rinpGNjq6(((PoseTrack_Xt3f2) it2.next()).whjgU.keySet(), arrayList2);
            }
            List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2));
            Iterator it3 = ChGta.iterator();
            Model3D_eCfmV ecfmv4 = ecfmv3;
            while (it3.hasNext()) {
                ecfmv4 = ecfmv4.QsFrG((String) it3.next());
                isrlw8zyg = isrlw8zyg;
            }
            iSrlW8ZYG isrlw8zyg2 = isrlw8zyg;
            int Ads_i8 = i6;
            if (!ChGta.isEmpty()) {
                Iterator it4 = ChGta.iterator();
                loop21: while (it4.hasNext()) {
                    String str6 = (String) it4.next();
                    Iterator it5 = it4;
                    if (ecfmv4.ul9uLJUM.rGxYDgGQl.containsKey(str6)) {
                        str6.getClass();
                        PoseTrack_YF7Lw yF7Lw3 = yF7Lw2;
                        ArrayList arrayList3 = new ArrayList(3);
                        List list6 = ChGta;
                        int UI_i9 = 0;
                        for (int i10 = 3; UI_i9 < i10; i10 = 3) {
                            arrayList3.add(EffectDef_ts0.WfEYtijf(str6, "xyz".charAt(UI_i9)));
                            UI_i9++;
                        }
                        if (!arrayList3.isEmpty()) {
                            int size = arrayList3.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj2 = arrayList3.get(i11);
                                i11++;
                                if (!ecfmv4.DeqBrqJkz((String) obj2)) {
                                }
                            }
                        }
                        it4 = it5;
                        yF7Lw2 = yF7Lw3;
                        ChGta = list6;
                    }
                    i = 1;
                    tXEfk3 = tXEfk32;
                    ecfmv = ecfmv3;
                }
            }
            PoseTrack_YF7Lw yF7Lw4 = yF7Lw2;
            List<String> list7 = ChGta;
            String rj2oTU = EffectDef_vg0.rj2oTU(str5);
            if (Math.abs(f4) > Float.MAX_VALUE || f4 <= TimelineKeyframeEngine.ezDzCv6) {
                f = Float.MAX_VALUE;
                str = "xyz";
                d = 30.0d;
            } else {
                f = Float.MAX_VALUE;
                str = "xyz";
                d = f4;
            }
            double d2 = 1000.0d / d;
            LinkedHashMap RB9Whqf = ecfmv3.RB9Whqf();
            List list8 = (List) RB9Whqf.get(str5);
            if (list8 == null) {
                list8 = isrlw8zyg2;
            }
            List DVehOvVpO = ecfmv3.DVehOvVpO(rj2oTU);
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = list8.iterator();
            while (it6.hasNext()) {
                kD6XDyk.rinpGNjq6(ecfmv3.DVehOvVpO((String) ((DataModel_yluye) it6.next()).ADIKda), arrayList4);
                RB9Whqf = RB9Whqf;
            }
            LinkedHashMap linkedHashMap4 = RB9Whqf;
            ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList4, DVehOvVpO);
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(UwABhz, 10));
            int size2 = UwABhz.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList5.add(Long.valueOf(((AXn6vn2N) UwABhz.get(i12)).AAWjF6fH));
                size2 = size2;
                UwABhz = UwABhz;
            }
            List kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList5);
            if (ecfmv3.DeqBrqJkz(rj2oTU)) {
                if (!list8.isEmpty()) {
                    Iterator it7 = list8.iterator();
                    while (it7.hasNext()) {
                        if (!ecfmv3.DeqBrqJkz((String) ((DataModel_yluye) it7.next()).ADIKda)) {
                        }
                    }
                }
                AAWjF6fH = !kpJ6UDC.isEmpty() ? BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(BVWVeKmIb.UwABhz(kpJ6UDC, Analytics_js1.AAWjF6fH(((Number) BVWVeKmIb.K54fJgGL(kpJ6UDC)).longValue(), ((Number) BVWVeKmIb.Kw4VCW3(kpJ6UDC)).longValue(), d2))))) : isrlw8zyg2;
                UI_un0 wDcZsq = ecfmv4.wDcZsq();
                List ICM9sxe = BVWVeKmIb.ICM9sxe(list4, Ads_i8 + 1);
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                Long l7 = (Long) BVWVeKmIb.Jtx7w0m(AAWjF6fH);
                Long l8 = (Long) BVWVeKmIb.NrZbcH(AAWjF6fH);
                Model3D_eCfmV ecfmv5 = ecfmv3;
                for (String str7 : list7) {
                    str7.getClass();
                    ArrayList arrayList6 = new ArrayList(3);
                    int i13 = 0;
                    for (int i14 = 3; i13 < i14; i14 = 3) {
                        arrayList6.add(EffectDef_ts0.WfEYtijf(str7, str.charAt(i13)));
                        i13++;
                        tXEfk32 = tXEfk32;
                    }
                    DataModel_TXEfk3 tXEfk33 = tXEfk32;
                    String str8 = str;
                    ArrayList arrayList7 = new ArrayList();
                    int size3 = arrayList6.size();
                    LinkedHashMap linkedHashMap6 = linkedHashMap5;
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList6.get(i15);
                        int i16 = i15 + 1;
                        List DVehOvVpO2 = ecfmv4.DVehOvVpO((String) obj3);
                        Model3D_eCfmV ecfmv6 = ecfmv5;
                        List list9 = ICM9sxe;
                        Model3D_eCfmV ecfmv7 = ecfmv3;
                        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(DVehOvVpO2, 10));
                        Iterator it8 = DVehOvVpO2.iterator();
                        while (it8.hasNext()) {
                            arrayList8.add(Long.valueOf(((AXn6vn2N) it8.next()).AAWjF6fH));
                        }
                        kD6XDyk.rinpGNjq6(arrayList8, arrayList7);
                        ecfmv5 = ecfmv6;
                        i15 = i16;
                        ICM9sxe = list9;
                        ecfmv3 = ecfmv7;
                    }
                    Model3D_eCfmV ecfmv8 = ecfmv5;
                    List list10 = ICM9sxe;
                    Model3D_eCfmV ecfmv9 = ecfmv3;
                    List ChGta2 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList7));
                    if (AAWjF6fH.isEmpty() && ChGta2.isEmpty()) {
                        H2ruV u7AVZt5 = ecfmv4.u7AVZt5(str7);
                        str3 = str5;
                        PoseTrack_YF7Lw yF7Lw5 = yF7Lw4;
                        ecfmv2 = ecfmv8;
                        LinkedHashMap linkedHashMap7 = linkedHashMap4;
                        ecfmv3 = ecfmv9;
                        Long l9 = l7;
                        H2ruV VqSO4Lt = Model3D_eCfmV.VqSO4Lt(linkedHashMap6, yF7Lw5, list10, ecfmv3, wDcZsq, linkedHashMap7, str7, u7AVZt5, null);
                        if (VqSO4Lt != null) {
                            float JYycKj = Graphics_k91.JYycKj(VqSO4Lt.f6rOkeW, u7AVZt5.f6rOkeW);
                            yF7Lw4 = yF7Lw5;
                            float JYycKj2 = Graphics_k91.JYycKj(VqSO4Lt.whjgU, u7AVZt5.whjgU);
                            float JYycKj3 = Graphics_k91.JYycKj(VqSO4Lt.ezDzCv6, u7AVZt5.ezDzCv6);
                            if (Math.abs(JYycKj) > f || Math.abs(JYycKj2) > f || Math.abs(JYycKj3) > f) {
                                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                return null;
                            }
                            if (map.containsKey(str7) || Math.abs(JYycKj) >= 0.001f || Math.abs(JYycKj2) >= 0.001f || Math.abs(JYycKj3) >= 0.001f) {
                                Model3D_eCfmV QsFrG = ecfmv2.QsFrG(str7);
                                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(JYycKj), Float.valueOf(JYycKj2), Float.valueOf(JYycKj3));
                                ArrayList arrayList9 = new ArrayList(3);
                                for (int i17 = 0; i17 < 3; i17++) {
                                    arrayList9.add(EffectDef_ts0.WfEYtijf(str7, str8.charAt(i17)));
                                }
                                Iterator it9 = BVWVeKmIb.PnSrZ3uQZ(arrayList9).iterator();
                                while (true) {
                                    BKDHLJ bkdhlj = (BKDHLJ) it9;
                                    if (!((Iterator) bkdhlj.QVd7WzeM).hasNext()) {
                                        break;
                                    }
                                    K0nzAmpx k0nzAmpx = (K0nzAmpx) bkdhlj.next();
                                    int i18 = k0nzAmpx.f6rOkeW;
                                    String str9 = (String) k0nzAmpx.whjgU;
                                    List list11 = Model3D_mH4x0fxI.f6rOkeW;
                                    QsFrG = Model3D_eCfmV.YjE2wtb2(QsFrG, 0L, Model3D_mH4x0fxI.yzolvGg(QsFrG.ul9uLJUM, QsFrG.tGbU5au(str9), ((Number) w1oFEcp8.get(i18)).floatValue()), P70L5.rinpGNjq6(QsFrG.l844Z, new DataModel_yluye(str9, w1oFEcp8.get(i18))), null, null, null, null, null, null, false, 131047);
                                    str8 = str8;
                                }
                                ecfmv5 = QsFrG;
                            } else {
                                ecfmv5 = ecfmv2;
                            }
                            str2 = str8;
                            list = AAWjF6fH;
                            list2 = list10;
                            un0Var = wDcZsq;
                            l4 = l9;
                            linkedHashMap = linkedHashMap7;
                            i3 = i7;
                            linkedHashMap2 = linkedHashMap6;
                        } else {
                            str2 = str8;
                            list = AAWjF6fH;
                            yF7Lw4 = yF7Lw5;
                            list2 = list10;
                            un0Var = wDcZsq;
                            l = l9;
                            linkedHashMap = linkedHashMap7;
                            linkedHashMap2 = linkedHashMap6;
                            ecfmv5 = ecfmv2;
                            l4 = l;
                            i3 = 1;
                        }
                    } else {
                        str2 = str8;
                        str3 = str5;
                        String str10 = str7;
                        LinkedHashMap linkedHashMap8 = linkedHashMap6;
                        ecfmv2 = ecfmv8;
                        List list12 = list10;
                        ecfmv3 = ecfmv9;
                        Long l10 = l7;
                        List kpJ6UDC2 = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(BVWVeKmIb.UwABhz(ChGta2, AAWjF6fH))));
                        ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(kpJ6UDC2, 10));
                        Iterator it10 = kpJ6UDC2.iterator();
                        H2ruV h2ruV = null;
                        while (it10.hasNext()) {
                            long longValue = ((Number) it10.next()).longValue();
                            Iterator it11 = it10;
                            ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                            int size4 = arrayList6.size();
                            int i19 = 0;
                            while (i19 < size4) {
                                Object obj4 = arrayList6.get(i19);
                                i19++;
                                int i20 = size4;
                                String str11 = (String) obj4;
                                List list13 = Model3D_mH4x0fxI.f6rOkeW;
                                arrayList11.add(Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(wDcZsq, ecfmv3.whjgU, ecfmv4.tGbU5au(str11), longValue, ecfmv3.K9OlLG)));
                                size4 = i20;
                                AAWjF6fH = AAWjF6fH;
                            }
                            List list14 = AAWjF6fH;
                            List list15 = ChGta2;
                            LinkedHashMap linkedHashMap9 = linkedHashMap8;
                            String str12 = str10;
                            PoseTrack_YF7Lw yF7Lw6 = yF7Lw4;
                            H2ruV h2ruV2 = new H2ruV(((Number) arrayList11.get(0)).floatValue(), ((Number) arrayList11.get(i7)).floatValue(), ((Number) arrayList11.get(2)).floatValue());
                            ArrayList arrayList12 = arrayList6;
                            LinkedHashMap linkedHashMap10 = linkedHashMap4;
                            H2ruV VqSO4Lt2 = Model3D_eCfmV.VqSO4Lt(linkedHashMap9, yF7Lw6, list12, ecfmv3, wDcZsq, linkedHashMap10, str12, h2ruV2, Long.valueOf(longValue));
                            if (VqSO4Lt2 != null) {
                                yF7Lw4 = yF7Lw6;
                                l6 = l10;
                                linkedHashMap3 = linkedHashMap9;
                                if (h2ruV != null) {
                                    if (!Model3D_eCfmV.qLct9R1Ik(l6, l8, longValue)) {
                                        h2ruV = null;
                                    }
                                    if (h2ruV != null) {
                                        h2ruV2 = h2ruV;
                                    }
                                }
                                longValue = longValue;
                                list3 = list12;
                                float JYycKj4 = Graphics_k91.JYycKj(VqSO4Lt2.f6rOkeW, h2ruV2.f6rOkeW);
                                un0Var2 = wDcZsq;
                                float JYycKj5 = Graphics_k91.JYycKj(VqSO4Lt2.whjgU, h2ruV2.whjgU);
                                float JYycKj6 = Graphics_k91.JYycKj(VqSO4Lt2.ezDzCv6, h2ruV2.ezDzCv6);
                                H2ruV h2ruV3 = new H2ruV(JYycKj4, JYycKj5, JYycKj6);
                                List w1oFEcp82 = oq9Xze3p.w1oFEcp8(Float.valueOf(JYycKj4), Float.valueOf(JYycKj5), Float.valueOf(JYycKj6));
                                if (!w1oFEcp82.isEmpty()) {
                                    Iterator it12 = w1oFEcp82.iterator();
                                    while (true) {
                                        if (!it12.hasNext()) {
                                            break;
                                        }
                                        if (Math.abs(((Number) it12.next()).floatValue()) > 720.0f) {
                                            h2ruV3 = null;
                                            break;
                                        }
                                    }
                                }
                                if (h2ruV3 != null) {
                                    VqSO4Lt2 = h2ruV3;
                                }
                            } else {
                                yF7Lw4 = yF7Lw6;
                                list3 = list12;
                                un0Var2 = wDcZsq;
                                l6 = l10;
                                linkedHashMap3 = linkedHashMap9;
                                VqSO4Lt2 = h2ruV2;
                            }
                            arrayList10.add(new DataModel_yluye(Long.valueOf(longValue), VqSO4Lt2));
                            linkedHashMap4 = linkedHashMap10;
                            str10 = str12;
                            linkedHashMap8 = linkedHashMap3;
                            wDcZsq = un0Var2;
                            ChGta2 = list15;
                            list12 = list3;
                            i7 = 1;
                            arrayList6 = arrayList12;
                            h2ruV = VqSO4Lt2;
                            l10 = l6;
                            it10 = it11;
                            AAWjF6fH = list14;
                        }
                        list = AAWjF6fH;
                        List list16 = ChGta2;
                        list2 = list12;
                        un0Var = wDcZsq;
                        ArrayList arrayList13 = arrayList6;
                        l = l10;
                        linkedHashMap = linkedHashMap4;
                        linkedHashMap2 = linkedHashMap8;
                        String str13 = str10;
                        if (!map.containsKey(str13) && list16.isEmpty()) {
                            if (!arrayList10.isEmpty()) {
                                int size5 = arrayList10.size();
                                int DataModel_i21 = 0;
                                while (DataModel_i21 < size5) {
                                    Object obj5 = arrayList10.get(DataModel_i21);
                                    DataModel_i21++;
                                    H2ruV h2ruV4 = (H2ruV) ((DataModel_yluye) obj5).AAWjF6fH;
                                    if (Math.abs(h2ruV4.f6rOkeW) < 0.001f && Math.abs(h2ruV4.whjgU) < 0.001f && Math.abs(h2ruV4.ezDzCv6) < 0.001f) {
                                    }
                                }
                            }
                            ecfmv5 = ecfmv2;
                            l4 = l;
                            i3 = 1;
                        }
                        if (arrayList10.size() <= 2) {
                            arrayList = arrayList13;
                            l2 = l;
                        } else {
                            ArrayList EdgpIq = oq9Xze3p.EdgpIq(BVWVeKmIb.K54fJgGL(arrayList10));
                            int size6 = arrayList10.size() - 1;
                            int i22 = 0;
                            int i23 = 1;
                            while (i23 < size6) {
                                int i24 = i23 + 1;
                                DataModel_yluye yluyeVar = (DataModel_yluye) arrayList10.get(i24);
                                int i25 = size6;
                                ArrayList arrayList14 = arrayList13;
                                Model3D_eCfmV ecfmv10 = ecfmv2;
                                long longValue2 = ((Long) ((DataModel_yluye) arrayList10.get(i23)).ADIKda).longValue();
                                if (!Model3D_eCfmV.qLct9R1Ik(l, l8, longValue2) || ((l != null && longValue2 == l.longValue()) || ((l8 != null && longValue2 == l8.longValue()) || i23 - i22 >= 256))) {
                                    i2 = i24;
                                    l3 = l;
                                } else {
                                    Iterable yll1s = new yLL1s(i22 + 1, i23, 1);
                                    if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                                        Iterator it13 = yll1s.iterator();
                                        while (true) {
                                            vga4y9f vga4y9fVar = (vga4y9f) it13;
                                            if (!vga4y9fVar.QVd7WzeM) {
                                                break;
                                            }
                                            int nextInt = vga4y9fVar.nextInt();
                                            DataModel_yluye yluyeVar2 = (DataModel_yluye) arrayList10.get(i22);
                                            DataModel_yluye yluyeVar3 = (DataModel_yluye) arrayList10.get(nextInt);
                                            Iterator it14 = it13;
                                            i2 = i24;
                                            Long l11 = l;
                                            float longValue3 = (((Number) yluyeVar3.ADIKda).longValue() - ((Number) yluyeVar2.ADIKda).longValue()) / (((Number) yluyeVar.ADIKda).longValue() - ((Number) yluyeVar2.ADIKda).longValue());
                                            H2ruV h2ruV5 = (H2ruV) yluyeVar2.AAWjF6fH;
                                            float f5 = h2ruV5.f6rOkeW;
                                            l3 = l11;
                                            H2ruV h2ruV6 = (H2ruV) yluyeVar.AAWjF6fH;
                                            int i26 = i22;
                                            float f6 = h2ruV6.f6rOkeW;
                                            H2ruV h2ruV7 = (H2ruV) yluyeVar3.AAWjF6fH;
                                            DataModel_yluye yluyeVar4 = yluyeVar;
                                            if (!Analytics_js1.K9OlLG(longValue3, f5, f6, h2ruV7.f6rOkeW) || !Analytics_js1.K9OlLG(longValue3, h2ruV5.whjgU, h2ruV6.whjgU, h2ruV7.whjgU) || !Analytics_js1.K9OlLG(longValue3, h2ruV5.ezDzCv6, h2ruV6.ezDzCv6, h2ruV7.ezDzCv6)) {
                                                break;
                                            }
                                            it13 = it14;
                                            l = l3;
                                            i22 = i26;
                                            i24 = i2;
                                            yluyeVar = yluyeVar4;
                                        }
                                    }
                                    i2 = i24;
                                    l3 = l;
                                    i22 = i22;
                                    ecfmv2 = ecfmv10;
                                    size6 = i25;
                                    arrayList13 = arrayList14;
                                    l = l3;
                                    i23 = i2;
                                }
                                EdgpIq.add(arrayList10.get(i23));
                                i22 = i23;
                                ecfmv2 = ecfmv10;
                                size6 = i25;
                                arrayList13 = arrayList14;
                                l = l3;
                                i23 = i2;
                            }
                            arrayList = arrayList13;
                            l2 = l;
                            EdgpIq.add(BVWVeKmIb.Kw4VCW3(arrayList10));
                            arrayList10 = EdgpIq;
                        }
                        Model3D_eCfmV QsFrG2 = ecfmv2.QsFrG(str13);
                        int size7 = arrayList.size();
                        int i27 = 0;
                        int i28 = 0;
                        while (i28 < size7) {
                            ArrayList arrayList15 = arrayList;
                            Object obj6 = arrayList15.get(i28);
                            int i29 = i28 + 1;
                            int i30 = i27 + 1;
                            if (i27 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            String str14 = (String) obj6;
                            List DVehOvVpO3 = QsFrG2.DVehOvVpO(str14);
                            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(DVehOvVpO3, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap11 = new LinkedHashMap(ABtCvv);
                            for (Object obj7 : DVehOvVpO3) {
                                linkedHashMap11.put(Long.valueOf(((AXn6vn2N) obj7).AAWjF6fH), obj7);
                                size7 = size7;
                                i29 = i29;
                                arrayList15 = arrayList15;
                            }
                            int i31 = size7;
                            int i32 = i29;
                            arrayList = arrayList15;
                            ArrayList arrayList16 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
                            int size8 = arrayList10.size();
                            int i33 = 0;
                            while (i33 < size8) {
                                Object obj8 = arrayList10.get(i33);
                                i33++;
                                DataModel_yluye yluyeVar5 = (DataModel_yluye) obj8;
                                int i34 = size8;
                                long longValue4 = ((Number) yluyeVar5.ADIKda).longValue();
                                H2ruV h2ruV8 = (H2ruV) yluyeVar5.AAWjF6fH;
                                if (i27 != 0) {
                                    i4 = i30;
                                    f2 = i27 != 1 ? h2ruV8.ezDzCv6 : h2ruV8.whjgU;
                                } else {
                                    i4 = i30;
                                    f2 = h2ruV8.f6rOkeW;
                                }
                                float UI_f7 = f2;
                                AXn6vn2N aXn6vn2N2 = (AXn6vn2N) linkedHashMap11.get(Long.valueOf(longValue4));
                                if (aXn6vn2N2 != null) {
                                    l5 = l2;
                                    if (Model3D_eCfmV.qLct9R1Ik(l5, l8, longValue4)) {
                                        d24zke = d24Zke.LINEAR;
                                        f3 = null;
                                        i5 = 2035;
                                        str4 = null;
                                        j = 0;
                                    } else {
                                        f3 = null;
                                        i5 = 2043;
                                        str4 = null;
                                        j = 0;
                                        d24zke = null;
                                    }
                                    aXn6vn2N = AXn6vn2N.f6rOkeW(aXn6vn2N2, str4, j, UI_f7, d24zke, null, null, 0, null, null, null, f3, i5);
                                } else {
                                    l5 = l2;
                                    aXn6vn2N = new AXn6vn2N(null, longValue4, UI_f7, null, null, null, 0, null, null, null, null, 2041);
                                }
                                arrayList16.add(aXn6vn2N);
                                l2 = l5;
                                size8 = i34;
                                i30 = i4;
                            }
                            QsFrG2 = QsFrG2.krCyMP(str14, arrayList16);
                            size7 = i31;
                            i28 = i32;
                            i27 = i30;
                        }
                        l4 = l2;
                        i3 = 1;
                        ecfmv5 = QsFrG2;
                    }
                    i7 = i3;
                    linkedHashMap4 = linkedHashMap;
                    l7 = l4;
                    tXEfk32 = tXEfk33;
                    linkedHashMap5 = linkedHashMap2;
                    wDcZsq = un0Var;
                    ICM9sxe = list2;
                    str5 = str3;
                    AAWjF6fH = list;
                    str = str2;
                }
                i = i7;
                tXEfk3 = tXEfk32;
                ecfmv = ecfmv5.JYycKj(str5);
            }
            AAWjF6fH = Analytics_js1.AAWjF6fH(Math.min(j2, j3), Math.max(j2, j3), d2);
            UI_un0 wDcZsq2 = ecfmv4.wDcZsq();
            List ICM9sxe2 = BVWVeKmIb.ICM9sxe(list4, Ads_i8 + 1);
            LinkedHashMap linkedHashMap52 = new LinkedHashMap();
            Long l72 = (Long) BVWVeKmIb.Jtx7w0m(AAWjF6fH);
            Long l82 = (Long) BVWVeKmIb.NrZbcH(AAWjF6fH);
            Model3D_eCfmV ecfmv52 = ecfmv3;
            while (r16.hasNext()) {
            }
            i = i7;
            tXEfk3 = tXEfk32;
            ecfmv = ecfmv52.JYycKj(str5);
        }
        tXEfk3.ADIKda = ecfmv == ecfmv3 ? i : 0;
        return ecfmv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        String str;
        aj7olK aj7olk;
        aj7olK aj7olk2;
        boolean Ads_z;
        List actions;
        PoseTrack_I5TUgJER i5TUgJER;
        boolean shouldShowIcon;
        AQxJ86p36 aQxJ86p36;
        LinkedHashMap linkedHashMap;
        int i = this.ADIKda;
        int i2 = 7;
        int i3 = 4;
        int i4 = 8;
        int i5 = 5;
        float f = TimelineKeyframeEngine.ezDzCv6;
        int i6 = 3;
        PoseTrack_I5TUgJER i5TUgJER2 = null;
        Object obj3 = null;
        Object obj4 = null;
        boolean z2 = false;
        int i7 = 0;
        switch (i) {
            case 0:
                qf9sQXl qf9sqxl = (qf9sQXl) this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) this.QVd7WzeM;
                Float f2 = (Float) this.ETXmI;
                long longValue = ((Long) obj).longValue();
                String str2 = wrzndvw.f6rOkeW;
                str2.getClass();
                return Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(qf9sqxl.UgSSdblux(str2, "audio:volume"), longValue, f2 != null ? f2.floatValue() : 1.0f), TimelineKeyframeEngine.ezDzCv6, 2.0f), TimelineKeyframeEngine.ezDzCv6, 4.0f));
            case 1:
                String str3 = (String) this.AAWjF6fH;
                b70gUx b70gux = new b70gUx((umLoksz) this.QVd7WzeM, i2, (Y1pAmPwcu) this.ETXmI);
                VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                ((ve0l8Zy8R) obj).ETXmI(cSlMYE7u.ezDzCv6, new mVN6m5(str3, b70gux));
                return RHta768t.f6rOkeW;
            case 2:
                ((dLG4I) this.AAWjF6fH).invoke(Qcmk62.f6rOkeW((Qcmk62) this.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, null, bGT0H10G.f6rOkeW((bGT0H10G) this.ETXmI, false, (String) obj, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 253), 3));
                return RHta768t.f6rOkeW;
            case 3:
                MmdAG0h6 mmdAG0h6 = (MmdAG0h6) this.AAWjF6fH;
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.QVd7WzeM;
                Map map = (Map) this.ETXmI;
                String str4 = (String) obj;
                str4.getClass();
                Iterator it = mmdAG0h6.f6rOkeW.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, str4)) {
                            obj2 = next;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj2;
                if (wrzndvw2 != null) {
                    m9fuUr m9fuur = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw2.f6rOkeW);
                    if (m9fuur == null) {
                        m9fuur = wrzndvw2.l844Z;
                    }
                    if (!(wrzndvw2.ul9uLJUM instanceof WqvhZ9)) {
                        k2Ltq f6rOkeW = wrzndvw2.f6rOkeW();
                        qcmlacwn.ezDzCv6.getClass();
                        float[] i7GiwZz = UI_s6jImW7A.LyrUgTu(wrzndvw2) ? qcmlacwn.JDp16.i7GiwZz(wrzndvw2, qcmlacwn.ezDzCv6.Je7HgT) : null;
                        String str5 = wrzndvw2.f6rOkeW;
                        if (i7GiwZz == null) {
                            return EffectDef_IbZHUkiv.oi1me3gJ(str5, 0, m9fuur, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), true);
                        }
                        float whjgU = f6rOkeW.whjgU();
                        float f6rOkeW2 = f6rOkeW.f6rOkeW();
                        float f3 = i7GiwZz[0];
                        float f4 = i7GiwZz[1];
                        float f5 = i7GiwZz[2] - f3;
                        float f6 = i7GiwZz[3] - f4;
                        str5.getClass();
                        m9fuur.getClass();
                        float UI_f7 = f5 + f3;
                        float f8 = f6 + f4;
                        return EffectDef_IbZHUkiv.CaRhJh1(str5, 0, m9fuur, m9fuur.HFMOOd6dn * whjgU, m9fuur.pCMOplmOO * f6rOkeW2, new float[]{f3, f4, UI_f7, f4, UI_f7, f8, f3, f8}, true);
                    }
                    List list = mmdAG0h6.f6rOkeW;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : list) {
                        int Ads_i8 = i3;
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj5).AAWjF6fH, wrzndvw2.f6rOkeW)) {
                            arrayList.add(obj5);
                        }
                        i3 = Ads_i8;
                    }
                    int UI_i9 = i3;
                    float[] y5Wb1RRUB = qcmlacwn.JDp16.y5Wb1RRUB(new lfRFENUDn(arrayList), mmdAG0h6.whjgU, mmdAG0h6.f6rOkeW, map, false);
                    if (y5Wb1RRUB != null) {
                        String str6 = wrzndvw2.f6rOkeW;
                        float AAWjF6fH = pE6DD.AAWjF6fH(wrzndvw2, y5Wb1RRUB, qcmlacwn.ezDzCv6.f6rOkeW.f6rOkeW / 2.0f);
                        float QVd7WzeM = pE6DD.QVd7WzeM(wrzndvw2, y5Wb1RRUB, qcmlacwn.ezDzCv6.f6rOkeW.whjgU / 2.0f);
                        float Ads_f9 = y5Wb1RRUB[0];
                        float f10 = y5Wb1RRUB[1];
                        float f11 = y5Wb1RRUB[2];
                        float f12 = y5Wb1RRUB[3];
                        float[] fArr = new float[8];
                        fArr[0] = Ads_f9;
                        fArr[1] = f10;
                        fArr[2] = f11;
                        fArr[3] = f10;
                        fArr[UI_i9] = f11;
                        fArr[5] = f12;
                        fArr[6] = Ads_f9;
                        fArr[7] = f12;
                        str6.getClass();
                        m9fuur.getClass();
                        float f13 = m9fuur.ezDzCv6;
                        float f14 = m9fuur.ul9uLJUM;
                        float[] rinpGNjq6 = EffectDef_IbZHUkiv.rinpGNjq6(m9fuur, (-f13) * AAWjF6fH, (-f14) * QVd7WzeM);
                        return new Uyu850x6(str6, 0, new float[]{m9fuur.f6rOkeW + AAWjF6fH + rinpGNjq6[0], m9fuur.whjgU + QVd7WzeM + rinpGNjq6[1], (-m9fuur.ADIKda) + rinpGNjq6[2]}, EffectDef_IbZHUkiv.rinpGNjq6(m9fuur, f13, TimelineKeyframeEngine.ezDzCv6), EffectDef_IbZHUkiv.rinpGNjq6(m9fuur, TimelineKeyframeEngine.ezDzCv6, f14), fArr, true);
                    }
                }
                return null;
            case 4:
                GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) this.AAWjF6fH;
                Map map2 = (Map) this.QVd7WzeM;
                Map map3 = (Map) this.ETXmI;
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                String str7 = wrzndvw3.f6rOkeW;
                DSuqhX dSuqhX = (DSuqhX) map2.get(str7);
                Collection<Xke4AdRM> collection = (List) map3.get(str7);
                if (collection == null) {
                    collection = iSrlW8ZYG.ADIKda;
                }
                if (dSuqhX == null || dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6) {
                    if (!collection.isEmpty()) {
                        for (Xke4AdRM xke4AdRM : collection) {
                            List list2 = EffectDef_X5eGk7w.f6rOkeW;
                            ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                            if ((whjgU2 != null ? whjgU2.qLct9R1Ik : null) == rNQUL1DZ.TEMPORAL) {
                                str = "temporal effect";
                            }
                        }
                    }
                    if (!collection.isEmpty()) {
                        Iterator it2 = collection.iterator();
                        while (it2.hasNext()) {
                            String str8 = ((Xke4AdRM) it2.next()).f6rOkeW;
                            if (!Timeline_an1.jFnKp(str8)) {
                                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                                if (!JmgJQgjg.ezDzCv6.contains(str8) && !str8.equals("motion_tile")) {
                                }
                            }
                            str = "effect moves the picture";
                        }
                    }
                    str = null;
                } else {
                    str = "blend mode";
                }
                if (str != null) {
                    qcmlacwn2.QsFrG.add(v9PYFr2V.ETXmI(str7, ":", str));
                }
                return Boolean.valueOf(str == null);
            case 5:
                PgWMtC pgWMtC = (PgWMtC) this.AAWjF6fH;
                lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) this.QVd7WzeM;
                UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.ETXmI;
                float floatValue = ((Float) obj).floatValue();
                float f15 = pgWMtC.u7AVZt5 ? 1.0f : -1.0f;
                PoseTrack_J2kBrMUc2 j2kBrMUc2 = pgWMtC.kYyJL6z;
                long l844Z = j2kBrMUc2.l844Z(j2kBrMUc2.pCMOplmOO(f15 * floatValue));
                PoseTrack_J2kBrMUc2 j2kBrMUc22 = bo0vakw6.f6rOkeW;
                float HFMOOd6dn = j2kBrMUc2.HFMOOd6dn(j2kBrMUc2.l844Z(j2kBrMUc22.ezDzCv6(j2kBrMUc22.QVd7WzeM, l844Z, 1))) * f15;
                if (Math.abs(HFMOOd6dn) < Math.abs(floatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + HFMOOd6dn + " < " + floatValue + ')');
                    cancellationException.initCause(null);
                    lbpc7rgt0.f6rOkeW(cancellationException);
                }
                return RHta768t.f6rOkeW;
            case 6:
                pqoaRkngP pqoarkngp = pqoaRkngP.f6rOkeW;
                JA4Hu jA4Hu = (JA4Hu) this.AAWjF6fH;
                TYxuuP tYxuuP = (TYxuuP) this.QVd7WzeM;
                fcjID4v fcjid4v = (fcjID4v) this.ETXmI;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                Op8KtroR ul9uLJUM = jA4Hu.ul9uLJUM();
                if (ul9uLJUM != null) {
                    aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
                    long j = ((daAp3zg) jA4Hu.efpUr.getValue()).f6rOkeW;
                    long j2 = ((daAp3zg) jA4Hu.wG8XtF.getValue()).f6rOkeW;
                    QM13DLl5f qM13DLl5f = ul9uLJUM.f6rOkeW;
                    k7lr2I k7lr2i = qM13DLl5f.whjgU;
                    z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
                    Graphics_o35Jb o35jb = jA4Hu.u7AVZt5;
                    long j3 = j2;
                    long j4 = jA4Hu.nccOKIk2y;
                    if (!daAp3zg.ezDzCv6(j)) {
                        o35jb.O6GpiiET(j4);
                        int rGxYDgGQl2 = fcjid4v.rGxYDgGQl(daAp3zg.UgSSdblux(j));
                        int rGxYDgGQl3 = fcjid4v.rGxYDgGQl(daAp3zg.l844Z(j));
                        if (rGxYDgGQl2 != rGxYDgGQl3) {
                            rGxYDgGQl.O6GpiiET(qM13DLl5f.ADIKda(rGxYDgGQl2, rGxYDgGQl3), o35jb);
                        }
                    } else if (!daAp3zg.ezDzCv6(j3)) {
                        long ezDzCv6 = z3u0ir.whjgU.ezDzCv6();
                        FLGa5 fLGa5 = ezDzCv6 == 16 ? null : new FLGa5(ezDzCv6);
                        long j5 = fLGa5 != null ? fLGa5.f6rOkeW : FLGa5.whjgU;
                        o35jb.O6GpiiET(FLGa5.ezDzCv6(j5, FLGa5.l844Z(j5) * 0.2f));
                        int rGxYDgGQl4 = fcjid4v.rGxYDgGQl(daAp3zg.UgSSdblux(j3));
                        int rGxYDgGQl5 = fcjid4v.rGxYDgGQl(daAp3zg.l844Z(j3));
                        if (rGxYDgGQl4 != rGxYDgGQl5) {
                            rGxYDgGQl.O6GpiiET(qM13DLl5f.ADIKda(rGxYDgGQl4, rGxYDgGQl5), o35jb);
                        }
                    } else if (!daAp3zg.ezDzCv6(tYxuuP.whjgU)) {
                        o35jb.O6GpiiET(j4);
                        long j6 = tYxuuP.whjgU;
                        int rGxYDgGQl6 = fcjid4v.rGxYDgGQl(daAp3zg.UgSSdblux(j6));
                        int rGxYDgGQl7 = fcjid4v.rGxYDgGQl(daAp3zg.l844Z(j6));
                        if (rGxYDgGQl6 != rGxYDgGQl7) {
                            rGxYDgGQl.O6GpiiET(qM13DLl5f.ADIKda(rGxYDgGQl6, rGxYDgGQl7), o35jb);
                        }
                    }
                    boolean z3 = qM13DLl5f.ul9uLJUM() && z3u0ir.UgSSdblux != 3;
                    if (z3) {
                        long j7 = qM13DLl5f.ezDzCv6;
                        G47j96X ezDzCv62 = PoseTrack_RG1xsfDXV.ezDzCv6(0L, (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j7 >> 32)) << 32));
                        rGxYDgGQl.HFMOOd6dn();
                        aj7olK.rj2oTU(rGxYDgGQl, ezDzCv62);
                    }
                    lgwbZ1J lgwbz1j = z3u0ir.whjgU.f6rOkeW;
                    YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
                    IqrNW8 iqrNW8 = lgwbz1j.f6rOkeW;
                    if (yTBtfvRE4 == null) {
                        yTBtfvRE4 = YTBtfvRE4.whjgU;
                    }
                    YTBtfvRE4 yTBtfvRE42 = yTBtfvRE4;
                    PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
                    if (pjpjxCns == null) {
                        pjpjxCns = PjpjxCns.ul9uLJUM;
                    }
                    PjpjxCns pjpjxCns2 = pjpjxCns;
                    AE05qdu aE05qdu = lgwbz1j.K9OlLG;
                    if (aE05qdu == null) {
                        aE05qdu = ytMFren3v.f6rOkeW;
                    }
                    AE05qdu aE05qdu2 = aE05qdu;
                    try {
                        GzURhGOF whjgU3 = iqrNW8.whjgU();
                        try {
                            if (whjgU3 != null) {
                                aj7olk2 = rGxYDgGQl;
                                k7lr2i.AAWjF6fH(aj7olk2, whjgU3, iqrNW8 != pqoarkngp ? iqrNW8.UgSSdblux() : 1.0f, pjpjxCns2, yTBtfvRE42, aE05qdu2, 3);
                            } else {
                                aj7olk2 = rGxYDgGQl;
                                k7lr2i.ADIKda(aj7olk2, iqrNW8 != pqoarkngp ? iqrNW8.f6rOkeW() : FLGa5.whjgU, pjpjxCns2, yTBtfvRE42, aE05qdu2, 3);
                            }
                            if (z3) {
                                aj7olk2.VqSO4Lt();
                            }
                        } catch (Throwable th) {
                            th = th;
                            aj7olk = j3;
                            if (z3) {
                                aj7olk.VqSO4Lt();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        aj7olk = rGxYDgGQl;
                    }
                }
                return RHta768t.f6rOkeW;
            case 7:
                DataModel_aPtHE apthe = (DataModel_aPtHE) this.AAWjF6fH;
                vmQldi1 vmqldi1 = (vmQldi1) this.QVd7WzeM;
                DataModel_aPtHE apthe2 = (DataModel_aPtHE) this.ETXmI;
                C7xUxTg c7xUxTg = (C7xUxTg) obj;
                float floatValue2 = ((Number) c7xUxTg.l844Z.getValue()).floatValue() - apthe.ADIKda;
                float f6rOkeW3 = vmqldi1.f6rOkeW(floatValue2);
                apthe.ADIKda = ((Number) c7xUxTg.l844Z.getValue()).floatValue();
                apthe2.ADIKda = ((Number) c7xUxTg.f6rOkeW.whjgU.invoke(c7xUxTg.UgSSdblux)).floatValue();
                if (Math.abs(floatValue2 - f6rOkeW3) > 0.5f) {
                    c7xUxTg.f6rOkeW();
                }
                return RHta768t.f6rOkeW;
            case 8:
                x1eZIHhAu x1ezihhau = (x1eZIHhAu) this.AAWjF6fH;
                Context context = (Context) this.QVd7WzeM;
                NBD6W1 nbd6w1 = (NBD6W1) this.ETXmI;
                iWXnhy iwxnhy = (iWXnhy) obj;
                List list3 = x1ezihhau.f6rOkeW;
                int size = list3.size();
                int i10 = 0;
                while (i10 < size) {
                    SV7Utj sV7Utj = (SV7Utj) list3.get(i10);
                    if (sV7Utj instanceof IBgmF) {
                        IBgmF iBgmF = (IBgmF) sV7Utj;
                        PoseTrack_hMEUaPL4p hmeuapl4p = new PoseTrack_hMEUaPL4p(i6, iBgmF);
                        Ads_z = z2;
                        if (iBgmF.ezDzCv6 != 0) {
                            i5TUgJER2 = new PoseTrack_I5TUgJER(new PoseTrack_ADRHX(r11, iBgmF), true, -1930700965);
                        }
                        iWXnhy.whjgU(iwxnhy, hmeuapl4p, i5TUgJER2, new b70gUx(iBgmF, 13, nbd6w1), 6);
                    } else {
                        Ads_z = z2;
                        if (sV7Utj instanceof gWZSyKa3) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                gWZSyKa3 gwzsyka3 = (gWZSyKa3) sV7Utj;
                                if (context != null) {
                                    int i11 = gwzsyka3.ezDzCv6;
                                    TextClassification textClassification = gwzsyka3.whjgU;
                                    if (i11 < 0) {
                                        PoseTrack_hMEUaPL4p hmeuapl4p2 = new PoseTrack_hMEUaPL4p(i4, textClassification);
                                        Drawable icon = textClassification.getIcon();
                                        iWXnhy.whjgU(iwxnhy, hmeuapl4p2, icon != null ? new PoseTrack_I5TUgJER(new PoseTrack_ADRHX(i3, icon), true, -1123224187) : null, new NjTMcn(context, 18, textClassification), 6);
                                    } else {
                                        actions = textClassification.getActions();
                                        RemoteAction remoteAction = (RemoteAction) actions.get(i11);
                                        boolean Ads_z4 = i11 == 0 ? true : Ads_z ? 1 : 0;
                                        PoseTrack_hMEUaPL4p hmeuapl4p3 = new PoseTrack_hMEUaPL4p(9, remoteAction);
                                        if (!Ads_z4) {
                                            shouldShowIcon = remoteAction.shouldShowIcon();
                                            if (!shouldShowIcon) {
                                                i5TUgJER = null;
                                                iWXnhy.whjgU(iwxnhy, hmeuapl4p3, i5TUgJER, new G6YF8r(i5, remoteAction), 6);
                                            }
                                        }
                                        i5TUgJER = new PoseTrack_I5TUgJER(new PoseTrack_ADRHX(i5, remoteAction), true, -1261173016);
                                        iWXnhy.whjgU(iwxnhy, hmeuapl4p3, i5TUgJER, new G6YF8r(i5, remoteAction), 6);
                                    }
                                }
                            }
                        } else if (sV7Utj instanceof pF8d9X7) {
                            iwxnhy.f6rOkeW.add(yBtNh.f6rOkeW);
                        }
                    }
                    i10++;
                    z2 = Ads_z;
                    i5TUgJER2 = null;
                    i6 = 3;
                }
                return RHta768t.f6rOkeW;
            case 9:
                y7TgmE y7tgme = (y7TgmE) this.AAWjF6fH;
                XNqlM46 xNqlM46 = (XNqlM46) this.QVd7WzeM;
                XOLfdO xOLfdO = (XOLfdO) this.ETXmI;
                PoseTrack_ATPsxy9L.AAWjF6fH(y7tgme, (NwW454) obj, 0L);
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                qktTpJUK.getClass();
                float l844Z2 = EffectDef_ts0.tGbU5au(qktTpJUK).j8bBm6Bc.l844Z();
                long whjgU4 = y7tgme.whjgU(PoseTrack_m6rBuRHqC.ADIKda(l844Z2, l844Z2));
                y7tgme.ul9uLJUM();
                aUIWPV auiwpv = xOLfdO.YjE2wtb2;
                if (auiwpv != null) {
                    jL8WRDF jl8wrdf = PoseTrack_l4BnaIu.f6rOkeW;
                    float whjgU5 = Float.isNaN(zY431XXO.whjgU(whjgU4)) ? 0.0f : zY431XXO.whjgU(whjgU4);
                    if (!Float.isNaN(zY431XXO.ezDzCv6(whjgU4))) {
                        f = zY431XXO.ezDzCv6(whjgU4);
                    }
                    auiwpv.qLct9R1Ik(new yq0qM(PoseTrack_m6rBuRHqC.ADIKda(whjgU5, f)));
                }
                return RHta768t.f6rOkeW;
            case 10:
                FcxfHPJn fcxfHPJn = (FcxfHPJn) this.AAWjF6fH;
                xtuy1 xtuy1Var = (xtuy1) this.QVd7WzeM;
                uOT3x3828 uot3x3828 = (uOT3x3828) this.ETXmI;
                z8QOJ z8qoj = (z8QOJ) obj;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                boolean oi1me3gJ = fcxfHPJn.oi1me3gJ();
                WorkMgr_xPpWBp xppwbp = xtuy1Var.LjzdkTaiR;
                float ul9uLJUM2 = oi1me3gJ ? xppwbp.UgSSdblux().ul9uLJUM(((RYpepIW) xtuy1Var.LjzdkTaiR.pCMOplmOO).getValue()) : xppwbp.VqSO4Lt();
                m2OfPOg7 m2ofpog7 = xtuy1Var.u7AVZt5;
                float f16 = m2ofpog7 == m2OfPOg7.AAWjF6fH ? ul9uLJUM2 : 0.0f;
                if (m2ofpog7 == m2OfPOg7.ADIKda) {
                    f = ul9uLJUM2;
                }
                z8qoj.ADIKda = true;
                z8QOJ.pCMOplmOO(z8qoj, uot3x3828, ModelVideoImportPipeline.JYycKj(f16), ModelVideoImportPipeline.JYycKj(f));
                z8qoj.ADIKda = false;
                return rHta768t;
            case 11:
                FPKWETiy fPKWETiy = (FPKWETiy) this.AAWjF6fH;
                Context context2 = (Context) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
                jpJVk jpjvk = (jpJVk) obj;
                jpjvk.getClass();
                dLG4I dlg4i = fPKWETiy.UgSSdblux;
                if (dlg4i != null) {
                    dlg4i.invoke(jpjvk);
                }
                bcoboemnl.setValue(m6o74.ezDzCv6(context2, jpjvk));
                return RHta768t.f6rOkeW;
            case 12:
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.AAWjF6fH;
                WTz79Z wTz79Z = (WTz79Z) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                float floatValue3 = ((Float) obj).floatValue();
                Iterator it3 = ((Model3D_eCfmV) bcoboemnl2.getValue()).ul9uLJUM.efpUr.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next2 = it3.next();
                        if (EffectDef_kpF3wsvz.efpUr(((WTz79Z) next2).f6rOkeW, wTz79Z.f6rOkeW)) {
                            obj4 = next2;
                        }
                    }
                }
                WTz79Z wTz79Z2 = (WTz79Z) obj4;
                if (wTz79Z2 != null) {
                    ((dLG4I) bcoboemnl3.getValue()).invoke(((Model3D_eCfmV) bcoboemnl2.getValue()).vw9q9qHLp(WTz79Z.f6rOkeW(wTz79Z2, null, null, floatValue3, null, 23)));
                }
                return RHta768t.f6rOkeW;
            case 13:
                dLG4I dlg4i2 = (dLG4I) this.AAWjF6fH;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.QVd7WzeM;
                Z0ijdx5D z0ijdx5D = (Z0ijdx5D) this.ETXmI;
                int intValue = ((Integer) obj).intValue();
                String str9 = z0ijdx5D.f6rOkeW;
                float f17 = intValue;
                str9.getClass();
                if (ecfmv.qKXwb9(str9) != null && Math.abs(f17) <= Float.MAX_VALUE) {
                    ecfmv = ecfmv.JDp16(EffectDef_AzTh91e.K9OlLG(str9), f17);
                }
                dlg4i2.invoke(ecfmv);
                return RHta768t.f6rOkeW;
            case 14:
                return ul9uLJUM(obj);
            case 15:
                hwENHFgmw hwenhfgmw = (hwENHFgmw) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.ETXmI;
                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj;
                yF7Lw.getClass();
                hwenhfgmw.ezDzCv6((Model3D_eCfmV) bcoboemnl4.getValue(), yF7Lw.f6rOkeW, (dLG4I) bcoboemnl5.getValue());
                return RHta768t.f6rOkeW;
            case 16:
                ((dLG4I) this.AAWjF6fH).invoke(((Model3D_eCfmV) this.QVd7WzeM).UgSSdblux(HsZSY.f6rOkeW((HsZSY) this.ETXmI, null, TimelineKeyframeEngine.ezDzCv6, ((Integer) obj).intValue() == 1, TimelineKeyframeEngine.ezDzCv6, null, 27)));
                return RHta768t.f6rOkeW;
            case 17:
                C1rnDE c1rnDE = (C1rnDE) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.ETXmI;
                String str10 = (String) obj;
                if (str10 != null && (aQxJ86p36 = c1rnDE.f6rOkeW) != null && (linkedHashMap = aQxJ86p36.whjgU) != null && linkedHashMap.containsKey(str10)) {
                    bcoboemnl6.setValue(str10);
                    bcoboemnl7.setValue(Boolean.TRUE);
                }
                return RHta768t.f6rOkeW;
            case 18:
                lxAbHO9 lxabho9 = (lxAbHO9) this.AAWjF6fH;
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.QVd7WzeM;
                DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) this.ETXmI;
                HCC68jVF hCC68jVF = (HCC68jVF) obj;
                hCC68jVF.getClass();
                j7erpf.ADIKda(Float.intBitsToFloat((int) (hCC68jVF.rj2oTU(0L) & 4294967295L)));
                j7erpf2.ADIKda((((int) (hCC68jVF.K9OlLG() & 4294967295L)) / 2.0f) + j7erpf.HFMOOd6dn());
                lxabho9.ul9uLJUM.setValue(Timeline_lEaEuxc.v1apS(hCC68jVF).NypfFTf(hCC68jVF, true));
                return RHta768t.f6rOkeW;
            case 19:
                TgDdMPolj tgDdMPolj = (TgDdMPolj) this.AAWjF6fH;
                dLG4I dlg4i3 = (dLG4I) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) this.ETXmI;
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) obj;
                ecfmv2.getClass();
                Timeline_L4D3H2.rDKpR1(bcoboemnl8, false);
                ArrayList arrayList2 = tgDdMPolj.f6rOkeW;
                long f6rOkeW4 = mFXtrZrP.f6rOkeW(tgDdMPolj.l844Z);
                long l844Z3 = ((((int) f6rOkeW4) & 1) != 1 || c7YK6F.ul9uLJUM(f6rOkeW4)) ? c7YK6F.l844Z(f6rOkeW4, r4kX6uByy.MILLISECONDS) : f6rOkeW4 >> 1;
                if (!ecfmv2.fOimT(tgDdMPolj.ezDzCv6)) {
                    if (arrayList2.isEmpty() || l844Z3 - tgDdMPolj.ul9uLJUM > 400) {
                        arrayList2.add(tgDdMPolj.ezDzCv6);
                        if (arrayList2.size() > 100) {
                            arrayList2.remove(0);
                        }
                    }
                    tgDdMPolj.ul9uLJUM = l844Z3;
                    tgDdMPolj.whjgU.clear();
                }
                tgDdMPolj.ezDzCv6 = ecfmv2;
                tgDdMPolj.f6rOkeW();
                dlg4i3.invoke(ecfmv2);
                return RHta768t.f6rOkeW;
            case 20:
                dLG4I dlg4i4 = (dLG4I) this.AAWjF6fH;
                Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) this.QVd7WzeM;
                ArrayList arrayList3 = (ArrayList) this.ETXmI;
                float floatValue4 = ((Float) obj).floatValue();
                int size2 = arrayList3.size();
                while (i7 < size2) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    String rhcemTaC = ecfmv3.rhcemTaC((String) obj6);
                    if (rhcemTaC != null) {
                        ecfmv3 = ecfmv3.JDp16(rhcemTaC, EffectDef_kpF3wsvz.efpUr(ecfmv3.tGbU5au(rhcemTaC).ezDzCv6, "roughnessFactor") ? 1.0f - floatValue4 : floatValue4);
                    }
                }
                dlg4i4.invoke(ecfmv3);
                return RHta768t.f6rOkeW;
            case 21:
                XNqlM46 xNqlM462 = (XNqlM46) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) this.ETXmI;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                float f18 = ((int) (((PoseTrack_QktTpJUK) xNqlM462).lfEweIeJ >> 32)) / 2.0f;
                int i12 = Timeline_L4D3H2.whjgU;
                PoseTrack_QktTpJUK qktTpJUK2 = (PoseTrack_QktTpJUK) xNqlM462;
                float f6rOkeW5 = f18 - (qktTpJUK2.f6rOkeW() * 12.0f);
                long j8 = qktTpJUK2.lfEweIeJ;
                long floatToRawIntBits = (Float.floatToRawIntBits(((int) (j8 >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(((int) (j8 & 4294967295L)) / 2.0f) & 4294967295L);
                Iterator it4 = BVWVeKmIb.pKfbhz1((List) bcoboemnl9.getValue(), new Z7Ehm3(21)).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next3 = it4.next();
                        VpoRol vpoRol = (VpoRol) next3;
                        float l844Z4 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(GXIrryl0.pCMOplmOO(floatToRawIntBits, (Float.floatToRawIntBits(vpoRol.ezDzCv6 * f6rOkeW5) << 32) | (Float.floatToRawIntBits(vpoRol.ul9uLJUM * f6rOkeW5) & 4294967295L)), gXIrryl0.f6rOkeW));
                        int i13 = Timeline_L4D3H2.whjgU;
                        if (l844Z4 < qktTpJUK2.f6rOkeW() * 9.0f * 1.8f) {
                            obj3 = next3;
                        }
                    }
                }
                VpoRol vpoRol2 = (VpoRol) obj3;
                if (vpoRol2 != null) {
                    ((dLG4I) bcoboemnl10.getValue()).invoke(vpoRol2.HFMOOd6dn);
                }
                return RHta768t.f6rOkeW;
            case 22:
                ((dLG4I) this.AAWjF6fH).invoke(((Model3D_eCfmV) this.QVd7WzeM).BeCsUfuE(((qkDvyY) this.ETXmI).l844Z, ((Integer) obj).intValue() == 1));
                return RHta768t.f6rOkeW;
            case 23:
                ((dLG4I) this.AAWjF6fH).invoke(((Model3D_eCfmV) this.QVd7WzeM).jFnKp(vIMA6.f6rOkeW((vIMA6) this.ETXmI, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (String) Model3D_kWqxv.whjgU.get(((Integer) obj).intValue()), false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, null, 4091)));
                return RHta768t.f6rOkeW;
            case 24:
                y4vMVZG y4vmvzg = (y4vMVZG) this.AAWjF6fH;
                dLG4I dlg4i5 = (dLG4I) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) this.ETXmI;
                y4vMVZG y4vmvzg2 = (y4vMVZG) obj;
                y4vmvzg2.getClass();
                bcoboemnl11.setValue(Boolean.FALSE);
                if (y4vmvzg2 != y4vmvzg) {
                    dlg4i5.invoke(y4vmvzg2);
                }
                return RHta768t.f6rOkeW;
            case 25:
                dLG4I dlg4i6 = (dLG4I) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) this.QVd7WzeM;
                DataModel_cC6426 cc6426 = (DataModel_cC6426) this.ETXmI;
                TYxuuP tYxuuP2 = (TYxuuP) obj;
                tYxuuP2.getClass();
                Zmx3Uz2p zmx3Uz2p = tYxuuP2.f6rOkeW;
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(zmx3Uz2p.AAWjF6fH, ((TYxuuP) bcoboemnl12.getValue()).f6rOkeW.AAWjF6fH);
                r11 = SystemClock.uptimeMillis() - cc6426.HFMOOd6dn() >= 250 ? 0 : 1;
                if (efpUr && r11 != 0) {
                    tYxuuP2 = TYxuuP.f6rOkeW(tYxuuP2, null, PoseTrack_ATPsxy9L.HFMOOd6dn(0, zmx3Uz2p.AAWjF6fH.length()), 5);
                }
                bcoboemnl12.setValue(tYxuuP2);
                if (!efpUr) {
                    cc6426.ADIKda(0L);
                    dlg4i6.invoke(FrFCZD.KGq6Kc274(zmx3Uz2p.AAWjF6fH).toString());
                }
                return RHta768t.f6rOkeW;
            case 26:
                V7NJtcpjE v7NJtcpjE = (V7NJtcpjE) this.AAWjF6fH;
                bqjV57Y bqjv57y = (bqjV57Y) this.QVd7WzeM;
                Integer num = (Integer) this.ETXmI;
                long j9 = ((YycEtMW9G) obj).f6rOkeW;
                v7NJtcpjE.ul9uLJUM = j9;
                int i14 = (int) (j9 & 4294967295L);
                boolean z5 = num == null;
                bqjv57y.ezDzCv6 = i14;
                if (z5) {
                    bqjv57y.whjgU = i14;
                }
                return RHta768t.f6rOkeW;
            case 27:
                HashMap hashMap = (HashMap) this.AAWjF6fH;
                String str11 = (String) this.QVd7WzeM;
                de0C1i de0c1i = (de0C1i) this.ETXmI;
                String str12 = (String) obj;
                str12.getClass();
                return AudioDecodeAAC_Merged.vnhhF08tq((psoBTDn) de0c1i.getValue(), hashMap, str11, str12);
            case 28:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.AAWjF6fH;
                xG1gGP xg1ggp = (xG1gGP) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) this.ETXmI;
                String str13 = (String) obj;
                str13.getClass();
                int indexOf = ku1ncc8j.indexOf(xg1ggp);
                if (indexOf != -1) {
                    ku1ncc8j.set(indexOf, new xG1gGP(xg1ggp.f6rOkeW, str13));
                }
                bcoboemnl13.setValue(null);
                return RHta768t.f6rOkeW;
            default:
                N1fObMQ n1fObMQ = (N1fObMQ) this.AAWjF6fH;
                String str14 = (String) this.QVd7WzeM;
                String str15 = (String) this.ETXmI;
                z55NQeg z55nqeg = (z55NQeg) obj;
                z55nqeg.getClass();
                n1fObMQ.l844Z(str14, str15, z55nqeg);
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ f1nT5(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public /* synthetic */ f1nT5(DataModel_aPtHE apthe, vmQldi1 vmqldi1, DataModel_aPtHE apthe2, PoseTrack_ij1uMBl ij1umbl) {
        this.ADIKda = 7;
        this.AAWjF6fH = apthe;
        this.QVd7WzeM = vmqldi1;
        this.ETXmI = apthe2;
    }
}
