package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.widget.Toast;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_l9NrQ9 implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ UI_l9NrQ9(Handler handler, GxOwWoJU gxOwWoJU, GLRender_qcMlACWN qcmlacwn, bcOBOeMNL bcoboemnl) {
        this.ADIKda = 24;
        this.QVd7WzeM = handler;
        this.ETXmI = gxOwWoJU;
        this.AAWjF6fH = qcmlacwn;
        this.yzolvGg = bcoboemnl;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x046b A[LOOP:8: B:159:0x0465->B:161:0x046b, LOOP_END] */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        boolean Ads_z;
        Iterator it;
        Object obj;
        Object obj2;
        String str;
        int i = this.ADIKda;
        int i2 = -1;
        int i3 = 24;
        int i4 = 3;
        int i5 = 1;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) obj6;
                GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn, (GLRender_DoSOwRon) obj5, ((GLRender_Ua1erJ78) obj4).yzolvGg, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, ((GLRender_Ua1erJ78) obj3).yzolvGg, Token.CATCH);
                return rHta768t;
            case 1:
                Context context = (Context) obj6;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                String EEWyZ1C = ((clnTCv2M) obj4).EEWyZ1C();
                EEWyZ1C.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.SUBJECT", EEWyZ1C);
                intent.putExtra("android.intent.extra.TEXT", (String) obj5);
                Intent createChooser = Intent.createChooser(intent, EEWyZ1C);
                createChooser.getClass();
                context.startActivity(createChooser);
                try {
                    new File(context.getFilesDir(), "crash.log").delete();
                } catch (Throwable unused) {
                }
                bcoboemnl.setValue(null);
                return rHta768t;
            case 2:
                jpJVk jpjvk = (jpJVk) obj6;
                Context context2 = (Context) obj5;
                clnTCv2M clntcv2m = (clnTCv2M) obj4;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj3;
                if (!m6o74.whjgU(jpjvk)) {
                    List<jpJVk> list = (List) bcoboemnl2.getValue();
                    if (list == null || !list.isEmpty()) {
                        for (jpJVk jpjvk2 : list) {
                            UWR1GYI6 uwr1gyi6 = jpJVk.f6rOkeW;
                            if (jpjvk2.f6rOkeW(jpjvk)) {
                            }
                        }
                    }
                    List list2 = m6o74.f6rOkeW;
                    context2.getClass();
                    List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(jpjvk);
                    List ul9uLJUM = m6o74.ul9uLJUM(context2, "presets");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : ul9uLJUM) {
                        UWR1GYI6 uwr1gyi62 = jpJVk.f6rOkeW;
                        if (!((jpJVk) obj7).f6rOkeW(jpjvk)) {
                            arrayList.add(obj7);
                        }
                    }
                    List tDwmhV29 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(arrayList, LjzdkTaiR), 20);
                    m6o74.l844Z(context2, "presets", tDwmhV29);
                    bcoboemnl2.setValue(tDwmhV29);
                    UI_exqX7Ra.whjgU(context2, clntcv2m.jg6lviN6h(), false);
                }
                return rHta768t;
            case 3:
                lxAbHO9 lxabho9 = (lxAbHO9) obj6;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj3;
                String whjgU = lxabho9.whjgU();
                String str2 = ((ziZyFV) obj5).f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(whjgU, str2)) {
                    lxabho9.f6rOkeW.setValue(null);
                }
                dLG4I dlg4i = (dLG4I) bcoboemnl3.getValue();
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) bcoboemnl4.getValue();
                ecfmv.getClass();
                str2.getClass();
                if (ecfmv.NypfFTf(str2) != null) {
                    PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
                    List list3 = guo9vfan.u7AVZt5;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj8 : list3) {
                        if (!EffectDef_kpF3wsvz.efpUr(((ziZyFV) obj8).f6rOkeW, str2)) {
                            arrayList2.add(obj8);
                        }
                    }
                    PoseTrack_gUo9vfan f6rOkeW = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, arrayList2, null, null, 117440511);
                    LinkedHashSet QVd7WzeM = MediaCodec_L8WylxF6.QVd7WzeM(ecfmv.AAWjF6fH, str2);
                    Map map = ecfmv.HFMOOd6dn;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!Model3D_eCfmV.nATouEU(str2, (String) entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Map map2 = ecfmv.l844Z;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : map2.entrySet()) {
                        if (!Model3D_eCfmV.nATouEU(str2, (String) entry2.getKey())) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Set set = ecfmv.UgSSdblux;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Object obj9 : set) {
                        if (!Model3D_eCfmV.nATouEU(str2, (String) obj9)) {
                            linkedHashSet.add(obj9);
                        }
                    }
                    ecfmv = Model3D_eCfmV.YjE2wtb2(ecfmv, 0L, f6rOkeW, linkedHashMap2, linkedHashSet, linkedHashMap, null, null, QVd7WzeM, null, false, 130439);
                }
                dlg4i.invoke(ecfmv);
                return rHta768t;
            case 4:
                ((dLG4I) obj6).invoke(((Model3D_eCfmV) obj5).rinpGNjq6(((OSGXH0Fd6) obj4).f6rOkeW).NrZbcH((String) obj3));
                return rHta768t;
            case 5:
                ((ljNPIuUHy) obj6).l844Z.setValue(null);
                dLG4I dlg4i2 = (dLG4I) ((bcOBOeMNL) obj4).getValue();
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) ((bcOBOeMNL) obj3).getValue();
                String str3 = ((Z0ijdx5D) obj5).f6rOkeW;
                ecfmv2.getClass();
                str3.getClass();
                if (ecfmv2.qKXwb9(str3) != null) {
                    String K9OlLG = EffectDef_AzTh91e.K9OlLG(str3);
                    PoseTrack_gUo9vfan guo9vfan2 = ecfmv2.ul9uLJUM;
                    List list4 = guo9vfan2.nccOKIk2y;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj10 : list4) {
                        if (!EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj10).f6rOkeW, str3)) {
                            arrayList3.add(obj10);
                        }
                    }
                    ecfmv2 = Model3D_eCfmV.YjE2wtb2(ecfmv2, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, arrayList3, null, 100663295), P70L5.Je7HgT(K9OlLG, ecfmv2.l844Z), MediaCodec_L8WylxF6.UgSSdblux(ecfmv2.UgSSdblux, K9OlLG), P70L5.Je7HgT(K9OlLG, ecfmv2.HFMOOd6dn), null, null, null, MediaCodec_L8WylxF6.QVd7WzeM(ecfmv2.QVd7WzeM, str3), false, 129927);
                }
                dlg4i2.invoke(ecfmv2);
                return rHta768t;
            case 6:
                ljNPIuUHy ljnpiuuhy = (ljNPIuUHy) obj6;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj3;
                String str4 = (String) ljnpiuuhy.UgSSdblux.getValue();
                String str5 = ((WTz79Z) obj5).f6rOkeW;
                if (EffectDef_kpF3wsvz.efpUr(str4, str5)) {
                    ljnpiuuhy.UgSSdblux.setValue(null);
                }
                dLG4I dlg4i3 = (dLG4I) bcoboemnl5.getValue();
                Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) bcoboemnl6.getValue();
                ecfmv3.getClass();
                PoseTrack_gUo9vfan guo9vfan3 = ecfmv3.ul9uLJUM;
                str5.getClass();
                List list5 = guo9vfan3.efpUr;
                if (list5 == null || !list5.isEmpty()) {
                    Iterator it2 = list5.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (EffectDef_kpF3wsvz.efpUr(((WTz79Z) it2.next()).f6rOkeW, str5)) {
                                List list6 = guo9vfan3.efpUr;
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj11 : list6) {
                                    if (!EffectDef_kpF3wsvz.efpUr(((WTz79Z) obj11).f6rOkeW, str5)) {
                                        arrayList4.add(obj11);
                                    }
                                }
                                ecfmv3 = Model3D_eCfmV.YjE2wtb2(ecfmv3, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, arrayList4, 67108863), null, null, null, null, null, null, null, false, 131063);
                            }
                        }
                    }
                }
                dlg4i3.invoke(ecfmv3);
                return rHta768t;
            case 7:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj5;
                DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                ((dLG4I) obj6).invoke(new f1nT5(14, (PoseTrack_YF7Lw) obj4, (PoseTrack_mbfFPq97) obj3, tXEfk3));
                if (tXEfk3.ADIKda) {
                    oeH2scV0n.f6rOkeW();
                }
                return rHta768t;
            case 8:
                ((bcOBOeMNL) obj5).setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj6, null, null, new YxwFqnhGZ((Context) obj4, (ChBnp) obj3, null, 19), 3);
                return rHta768t;
            case 9:
                dLG4I dlg4i4 = (dLG4I) obj6;
                Model3D_eCfmV ecfmv4 = (Model3D_eCfmV) obj5;
                tVNqZI tvnqzi = (tVNqZI) obj4;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj3;
                if (((Boolean) bcoboemnl7.getValue()).booleanValue()) {
                    dlg4i4.invoke(ecfmv4.f8UnRI8(null, u3kuG.ADIKda));
                    bcoboemnl7.setValue(Boolean.FALSE);
                } else {
                    tvnqzi.whjgU(ecfmv4, dlg4i4, true);
                }
                return rHta768t;
            case 10:
                ((dLG4I) obj6).invoke(((Model3D_eCfmV) obj5).QsFrG((String) obj4).NrZbcH((String) obj3));
                return rHta768t;
            case 11:
                ((dLG4I) obj6).invoke(((Model3D_eCfmV) obj5).oi1me3gJ((List) obj4, (String) obj3));
                return rHta768t;
            case 12:
                qkDvyY qkdvyy = (qkDvyY) obj6;
                dLG4I dlg4i5 = (dLG4I) obj5;
                Model3D_eCfmV ecfmv5 = (Model3D_eCfmV) obj4;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj3;
                if (((Number) bcoboemnl8.getValue()).floatValue() != qkdvyy.l844Z) {
                    dlg4i5.invoke(ecfmv5.BeCsUfuE(((Number) bcoboemnl8.getValue()).floatValue(), qkdvyy.UgSSdblux));
                }
                return rHta768t;
            case 13:
                dLG4I dlg4i6 = (dLG4I) obj6;
                Model3D_eCfmV ecfmv6 = (Model3D_eCfmV) obj5;
                String str6 = (String) obj4;
                if (!((Boolean) ((bcOBOeMNL) obj3).getValue()).booleanValue()) {
                    dlg4i6.invoke(ecfmv6.kpJ6UDC(str6, null));
                }
                return rHta768t;
            case 14:
                Context context3 = (Context) obj6;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj4;
                ((bcOBOeMNL) obj3).setValue(Boolean.TRUE);
                Toast.makeText(context3, Timeline_vOY1MgJ.LyrUgTu((List) obj5) ? clntcv2m2.hz9TjZ7k() : clntcv2m2.i2jku9G(), 1).show();
                return rHta768t;
            case 15:
                ((bcOBOeMNL) obj3).setValue(new DataModel_ghIqyIBc((String) obj6, ((HyAptSK) obj5).f6rOkeW, (ka4UsLT1M) obj4));
                return rHta768t;
            case 16:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj6;
                Context context4 = (Context) obj5;
                clnTCv2M clntcv2m3 = (clnTCv2M) obj4;
                String str7 = (String) ((bcOBOeMNL) obj3).getValue();
                if (str7 != null) {
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    int i6 = 0;
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (!l3yuamda6.hasNext()) {
                            i6 = -1;
                        } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str7)) {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        BR5hKZl9 bR5hKZl9 = ((wrznDVW) ku1ncc8j.get(i6)).ul9uLJUM;
                        WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
                        if (wqvhZ9 != null && wqvhZ9.l844Z == null) {
                            boolean z2 = wqvhZ9.ul9uLJUM;
                            ku1ncc8j.set(i6, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i6), null, null, null, WqvhZ9.f6rOkeW(wqvhZ9, null, null, null, !z2, null, 23), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                            UI_exqX7Ra.whjgU(context4, z2 ? clntcv2m3.PDyqTgjB() : ((wrznDVW) ku1ncc8j.get(i6)).ETXmI ? clntcv2m3.OcMvl8qfV() : clntcv2m3.h4xgEb(), false);
                        }
                    }
                }
                return rHta768t;
            case 17:
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj6;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj5;
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj3;
                if (Timeline_G5BExk.oi1me3gJ(ku1ncc8j2, bcoboemnl9, (de0C1i) obj4)) {
                    List VqSO4Lt = Timeline_G5BExk.VqSO4Lt(bcoboemnl9, ku1ncc8j2);
                    if (VqSO4Lt == null || !VqSO4Lt.isEmpty()) {
                        Iterator it3 = VqSO4Lt.iterator();
                        while (it3.hasNext()) {
                            if (!EffectDef_kpF3wsvz.efpUr(jal4kp1rj.get((String) it3.next()), Boolean.TRUE)) {
                                Ads_z = true;
                                it = VqSO4Lt.iterator();
                                while (it.hasNext()) {
                                    jal4kp1rj.put((String) it.next(), Boolean.valueOf(Ads_z));
                                }
                            }
                        }
                    }
                    Ads_z = false;
                    it = VqSO4Lt.iterator();
                    while (it.hasNext()) {
                    }
                }
                return rHta768t;
            case 18:
                String str8 = (String) obj6;
                DataModel_ku1nCC8J ku1ncc8j3 = (DataModel_ku1nCC8J) obj5;
                clnTCv2M clntcv2m4 = (clnTCv2M) obj4;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) obj3;
                ListIterator listIterator2 = ku1ncc8j3.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        obj = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str8)) {
                        }
                    } else {
                        obj = null;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj;
                if (wrzndvw != null) {
                    List list7 = wrzndvw.wZgCypW;
                    Iterator it4 = list7.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj2 = it4.next();
                            if (((l7wYZH) obj2).ul9uLJUM()) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    l7wYZH l7wyzh = (l7wYZH) obj2;
                    if (l7wyzh == null || (str = l7wyzh.f6rOkeW) == null) {
                        l7wYZH l7wyzh2 = new l7wYZH(EffectDef_rFNUJbAal.wDcZsq(list7, new ROs9uS2J(i3, clntcv2m4)), null, new EXaioM(null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 63), Token.CONTINUE);
                        ListIterator listIterator3 = ku1ncc8j3.listIterator();
                        int i7 = 0;
                        while (true) {
                            l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                            if (l3yuamda63.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda63.next()).f6rOkeW, str8)) {
                                    i2 = i7;
                                } else {
                                    i7++;
                                }
                            }
                        }
                        ku1ncc8j3.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j3.get(i2), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, BVWVeKmIb.Iae6nVod2(((wrznDVW) ku1ncc8j3.get(i2)).wZgCypW, l7wyzh2), null, null, null, null, false, null, 2080767));
                        str = l7wyzh2.f6rOkeW;
                    }
                    bcoboemnl10.setValue(new DiUbf(str8, QWR0q2V.AAWjF6fH, str));
                }
                return rHta768t;
            case 19:
                DataModel_ku1nCC8J ku1ncc8j4 = (DataModel_ku1nCC8J) obj6;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) obj5;
                de0C1i de0c1i = (de0C1i) obj4;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) obj3;
                String whjgU2 = deh3ea1kw.whjgU();
                String str9 = (String) bcoboemnl11.getValue();
                wrznDVW wrzndvw2 = str9 != null ? (wrznDVW) ((Map) de0c1i.getValue()).get(str9) : null;
                if (whjgU2 != null) {
                    wrznDVW whjgU3 = oV0rWlQ.whjgU(wrzndvw2, ku1ncc8j4);
                    if (!EffectDef_kpF3wsvz.efpUr(whjgU3 != null ? whjgU3.f6rOkeW : null, whjgU2)) {
                        bcoboemnl11.setValue(whjgU2);
                    }
                }
                Timeline_G5BExk.czBZ9f(bcoboemnl12);
                return rHta768t;
            case 20:
                ((dLG4I) obj6).invoke((ArrayList) obj5);
                kD6XDyk.M2b6zB((DataModel_ku1nCC8J) obj4, new Graphics_EvuP78JL3(i3, (MnRVUi) obj3));
                return rHta768t;
            case 21:
                TimelineKeyframeEngine.ETXmI((umLoksz) obj6, (bcOBOeMNL) obj5, (OeH2scV0n) obj4, (bcOBOeMNL) obj3);
                return rHta768t;
            case 22:
                Context context5 = (Context) obj6;
                Uri uri = ((HBA7lcXdz) obj5).f6rOkeW;
                String EaMcrDf = ((clnTCv2M) obj4).EaMcrDf();
                context5.getClass();
                EaMcrDf.getClass();
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("application/octet-stream");
                intent2.putExtra("android.intent.extra.STREAM", uri);
                intent2.addFlags(1);
                Intent createChooser2 = Intent.createChooser(intent2, EaMcrDf);
                createChooser2.addFlags(268435456);
                context5.startActivity(createChooser2);
                ((OeH2scV0n) obj3).f6rOkeW();
                return rHta768t;
            case 23:
                ((bcOBOeMNL) obj6).setValue(null);
                ((bcOBOeMNL) obj5).setValue(null);
                EffectDef_wMIEmhTEE.VqSO4Lt((bcOBOeMNL) obj4, false);
                ((bcOBOeMNL) obj3).setValue(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                return rHta768t;
            case 24:
                ((Handler) obj5).post(new eqYVbwT(i4, (GxOwWoJU) obj4, (GLRender_qcMlACWN) obj6, (bcOBOeMNL) obj3));
                return rHta768t;
            case 25:
                Float f = (Float) obj6;
                pgHyA2 pghya2 = (pgHyA2) obj5;
                Float f2 = (Float) obj4;
                gNbUC gnbuc = (gNbUC) obj3;
                if (!f.equals(pghya2.ADIKda) || !f2.equals(pghya2.AAWjF6fH)) {
                    pghya2.ADIKda = f;
                    pghya2.AAWjF6fH = f2;
                    pghya2.ETXmI = new CCYij486c(gnbuc, EffectDef_uz.HFMOOd6dn, f, f2, null);
                    pghya2.K9OlLG.whjgU.setValue(Boolean.TRUE);
                    pghya2.yzolvGg = false;
                    pghya2.LyrUgTu = true;
                }
                return rHta768t;
            case 26:
                dBb5moj dbb5moj = (dBb5moj) obj6;
                umLoksz umloksz = (umLoksz) obj5;
                trRDpaY trrdpay = (trRDpaY) obj4;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj3;
                if (((tCoDq) ((DataModel_V5wTnZ) dbb5moj.ul9uLJUM.HFMOOd6dn).getValue()) == tCoDq.AAWjF6fH) {
                    if (dbb5moj.ul9uLJUM.UgSSdblux().f6rOkeW.containsKey(tCoDq.QVd7WzeM)) {
                        Skjdi skjdi = null;
                        EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new jywLek(trrdpay, skjdi, i5), 3);
                        EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new sWlSqX(dbb5moj, skjdi, 0), 3);
                        return rHta768t;
                    }
                }
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new sWlSqX(dbb5moj, null, i5), 3).ETXmI(new Graphics_e2XuJ(8, oeH2scV0n2));
                return rHta768t;
            case 27:
                dBb5moj dbb5moj2 = (dBb5moj) obj6;
                dbb5moj2.l844Z = (xrwK4I) obj5;
                dbb5moj2.UgSSdblux = (xrwK4I) obj4;
                dbb5moj2.ezDzCv6 = (xrwK4I) obj3;
                return rHta768t;
            case 28:
                rE0U8N re0u8n = (rE0U8N) obj6;
                Nt31MBi nt31MBi = (Nt31MBi) obj5;
                ArrayList arrayList5 = (ArrayList) obj4;
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) obj3;
                List tDwmhV292 = nt31MBi == null ? BVWVeKmIb.tDwmhV29(arrayList5, 5) : BVWVeKmIb.tDwmhV29(arrayList5, 7);
                String str10 = "disableAttribute";
                re0u8n.getClass();
                oeH2scV0n3.getClass();
                if (nt31MBi == null) {
                    return oeH2scV0n3.f6rOkeW();
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj12 : tDwmhV292) {
                    if (((tSE6O) obj12).f6rOkeW >= 5) {
                        arrayList6.add(obj12);
                    }
                }
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                int size = arrayList6.size();
                int Ads_i8 = 0;
                while (Ads_i8 < size) {
                    Object obj13 = arrayList6.get(Ads_i8);
                    Ads_i8++;
                    arrayList7.add(Integer.valueOf(((tSE6O) obj13).f6rOkeW));
                }
                if (!arrayList7.equals(oq9Xze3p.w1oFEcp8(5, 6))) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                int size2 = arrayList6.size();
                int UI_i9 = 0;
                while (UI_i9 < size2) {
                    Object obj14 = arrayList6.get(UI_i9);
                    UI_i9++;
                    arrayList8.add(Boolean.valueOf(re0u8n.pCMOplmOO(((tSE6O) obj14).f6rOkeW)));
                }
                int i10 = re0u8n.l844Z(34016, 1)[0];
                int i11 = re0u8n.l844Z(34964, 1)[0];
                int i12 = 4;
                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33990}, null, 4);
                int i13 = re0u8n.l844Z(32873, 1)[0];
                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i10}, null, 4);
                try {
                    Object f6rOkeW2 = oeH2scV0n3.f6rOkeW();
                    int size3 = arrayList6.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj15 = arrayList6.get(i15);
                        int i16 = i15 + 1;
                        int i17 = i14 + 1;
                        if (i14 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        tSE6O tse6o = (tSE6O) obj15;
                        tse6o.f6rOkeW(re0u8n);
                        rE0U8N.UgSSdblux(re0u8n, ((Boolean) arrayList8.get(i14)).booleanValue() ? "enableAttribute" : str10, new int[]{tse6o.f6rOkeW}, null, 4);
                        i12 = 4;
                        i15 = i16;
                        i14 = i17;
                        str10 = str10;
                    }
                    int i18 = i12;
                    rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34962, i11}, null, i18);
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33990}, null, i18);
                    rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, i13}, null, i18);
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i10}, null, i18);
                    return f6rOkeW2;
                } catch (Throwable th) {
                    int size4 = arrayList6.size();
                    int i19 = 0;
                    int i20 = 0;
                    while (i20 < size4) {
                        Object obj16 = arrayList6.get(i20);
                        i20++;
                        int DataModel_i21 = i19 + 1;
                        if (i19 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        tSE6O tse6o2 = (tSE6O) obj16;
                        tse6o2.f6rOkeW(re0u8n);
                        rE0U8N.UgSSdblux(re0u8n, ((Boolean) arrayList8.get(i19)).booleanValue() ? "enableAttribute" : "disableAttribute", new int[]{tse6o2.f6rOkeW}, null, 4);
                        i19 = DataModel_i21;
                        size4 = size4;
                        arrayList8 = arrayList8;
                    }
                    rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34962, i11}, null, 4);
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33990}, null, 4);
                    rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, i13}, null, 4);
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i10}, null, 4);
                    throw th;
                }
            default:
                ((GkvO8DQb) obj6).ADIKda.setValue(new OuxWHqp(((wrznDVW) obj5).f6rOkeW, ((wrznDVW) obj4).f6rOkeW, ((fGWhN) obj3).f6rOkeW));
                return rHta768t;
        }
    }

    public /* synthetic */ UI_l9NrQ9(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }
}
