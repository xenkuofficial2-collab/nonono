package defpackage;

import android.os.SystemClock;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class o9GOu {
    public final Map AAWjF6fH;
    public final boolean ADIKda;
    public final boolean ETXmI;
    public long HFMOOd6dn = Long.MIN_VALUE;
    public final Graphics_vIPEtc6 K9OlLG;
    public final Set LyrUgTu;
    public final Set QVd7WzeM;
    public final Map UgSSdblux;
    public final /* synthetic */ GLRender_aj514aF VqSO4Lt;
    public final int ezDzCv6;
    public final Timeline_CIEeezFy f6rOkeW;
    public final boolean l844Z;
    public HashMap pCMOplmOO;
    public final QMBjA ul9uLJUM;
    public final boolean wZgCypW;
    public final long whjgU;
    public final HashSet yzolvGg;

    public o9GOu(GLRender_aj514aF aj514af, Timeline_CIEeezFy cIEeezFy, long j, int i, QMBjA qMBjA, boolean Ads_z) {
        boolean z2;
        Graphics_vIPEtc6 vipetc6;
        boolean z3;
        this.VqSO4Lt = aj514af;
        this.f6rOkeW = cIEeezFy;
        this.whjgU = j;
        this.ezDzCv6 = i;
        this.ul9uLJUM = qMBjA;
        this.l844Z = Ads_z;
        this.UgSSdblux = cIEeezFy.yzolvGg;
        List list = aLKkE.f6rOkeW;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            loop8: while (it.hasNext()) {
                Collection values = cIEeezFy.ezDzCv6((String) it.next()).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it2 = values.iterator();
                    while (it2.hasNext()) {
                        if (!((List) it2.next()).isEmpty()) {
                            z2 = true;
                            break loop8;
                        }
                    }
                }
            }
        }
        z2 = false;
        this.ADIKda = z2;
        this.AAWjF6fH = f6rOkeW(0L);
        Map map = this.f6rOkeW.qLct9R1Ik;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        this.QVd7WzeM = keySet;
        this.ETXmI = !keySet.isEmpty() && MotionBlurLayerManager.getEffectiveMaxShutter(this.f6rOkeW) > TimelineKeyframeEngine.ezDzCv6;
        List list2 = this.f6rOkeW.f6rOkeW;
        list2.getClass();
        HashSet hashSet = new HashSet();
        Iterator it3 = list2.iterator();
        while (true) {
            vipetc6 = null;
            vipetc6 = null;
            if (!it3.hasNext()) {
                break;
            }
            wrznDVW wrzndvw = (wrznDVW) it3.next();
            String str = wrzndvw.ul9uLJUM instanceof Qcmk62 ? wrzndvw.f6rOkeW : null;
            if (str != null) {
                hashSet.add(str);
            }
        }
        this.yzolvGg = hashSet;
        List list3 = this.f6rOkeW.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (((wrznDVW) obj).ul9uLJUM instanceof xnXlp) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((wrznDVW) obj2).f6rOkeW);
        }
        this.LyrUgTu = BVWVeKmIb.veVFw0SX(arrayList2);
        if (this.ETXmI) {
            Set<String> set = this.QVd7WzeM;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                loop4: for (String str2 : set) {
                    if (!this.LyrUgTu.contains(str2)) {
                        Collection<HyAptSK> collection = (List) this.f6rOkeW.efpUr.get(str2);
                        collection = collection == null ? iSrlW8ZYG.ADIKda : collection;
                        if (collection.isEmpty()) {
                            continue;
                        } else {
                            for (HyAptSK hyAptSK : collection) {
                                if (hyAptSK.ezDzCv6) {
                                    String str3 = hyAptSK.whjgU;
                                    str3.getClass();
                                    if ((!str3.equals("camera_shake") && Timeline_an1.jFnKp(str3)) || str3.equals("stretch_axis")) {
                                        z3 = true;
                                        break loop4;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        z3 = false;
        this.wZgCypW = z3;
        Timeline_CIEeezFy cIEeezFy2 = this.f6rOkeW;
        Collection values2 = cIEeezFy2.efpUr.values();
        if (!(values2 instanceof Collection) || !values2.isEmpty()) {
            Iterator it4 = values2.iterator();
            loop6: while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                List<HyAptSK> list4 = (List) it4.next();
                if (list4 == null || !list4.isEmpty()) {
                    for (HyAptSK hyAptSK2 : list4) {
                        if (hyAptSK2.ezDzCv6) {
                            List list5 = EffectDef_X5eGk7w.f6rOkeW;
                            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                            if ((whjgU != null ? whjgU.VqSO4Lt : null) != null) {
                                vipetc6 = new Graphics_vIPEtc6(new M5pYyd3i(cIEeezFy2, 0), new qf9sQXl(cIEeezFy2, 1), new MLInfer_w0AmcI(28));
                                break loop6;
                            }
                        }
                    }
                }
            }
        }
        this.K9OlLG = vipetc6;
    }

    public final void ezDzCv6(GLRender_qcMlACWN qcmlacwn) {
        kIOexsmx s58UT5AXy;
        List list = this.f6rOkeW.f6rOkeW;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((wrznDVW) it.next()).ul9uLJUM instanceof p1HJVeMJ1) {
                    s58UT5AXy = Graphics_yhKfRoIU.s58UT5AXy(this.f6rOkeW, this.VqSO4Lt.ul9uLJUM, this.whjgU);
                    break;
                }
            }
        }
        s58UT5AXy = null;
        qcmlacwn.ezDzCv6.UwABhz = s58UT5AXy;
        qcmlacwn.ul9uLJUM = Graphics_yhKfRoIU.JYycKj(this.f6rOkeW, this.VqSO4Lt.ul9uLJUM, this.whjgU);
        qcmlacwn.ezDzCv6.LyrUgTu = new lSwNNG(this, this.VqSO4Lt);
        qcmlacwn.ezDzCv6.BeCsUfuE = new Graphics_LOUczobE(this, 16, this.VqSO4Lt);
        qcmlacwn.ezDzCv6.jFnKp = new PoseTrack_IBowIUW(this, 25, this.VqSO4Lt);
    }

    public final Map f6rOkeW(long j) {
        Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 1);
        List<wrznDVW> list = cIEeezFy.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((wrznDVW) it.next()).f6rOkeW);
        }
        zrNQXmd EdgpIq = EffectDef_r20.EdgpIq(qf9sqxl, arrayList, cIEeezFy.wZgCypW, cIEeezFy.K9OlLG, j);
        ArrayList arrayList2 = new ArrayList();
        for (wrznDVW wrzndvw : list) {
            Map map = cIEeezFy.LyrUgTu;
            String str = wrzndvw.f6rOkeW;
            String str2 = (String) map.get(str);
            Float f = (Float) EdgpIq.f6rOkeW.get(str);
            Float f2 = (Float) EdgpIq.whjgU.get(str);
            String str3 = (String) cIEeezFy.VqSO4Lt.get(str);
            if (str2 == null) {
                str2 = "Normal";
            }
            DSuqhX dSuqhX = new DSuqhX(EffectDef_p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(f2 != null ? f2.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_lr.wDcZsq(str2), T8sVV.f6rOkeW(str3));
            DataModel_yluye yluyeVar = dSuqhX.ul9uLJUM() ? null : new DataModel_yluye(str, dSuqhX);
            if (yluyeVar != null) {
                arrayList2.add(yluyeVar);
            }
        }
        return P70L5.M2b6zB(arrayList2);
    }

    public final Map ul9uLJUM(long j) {
        HashMap hashMap = this.pCMOplmOO;
        if (hashMap != null && this.HFMOOd6dn == j) {
            return hashMap;
        }
        HashMap DVehOvVpO = Graphics_yhKfRoIU.DVehOvVpO(this.f6rOkeW, j, this.VqSO4Lt.ul9uLJUM, this.whjgU);
        this.pCMOplmOO = DVehOvVpO;
        this.HFMOOd6dn = j;
        return DVehOvVpO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01ae  */
    /* JADX WARN: Type inference failed for: r6v2, types: [iSrlW8ZYG] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean whjgU(GLRender_qcMlACWN qcmlacwn, int i, long j, int i2, long j2, OeH2scV0n oeH2scV0n) {
        ArrayList arrayList;
        boolean Ads_z;
        List list;
        LinkedHashMap linkedHashMap;
        int i3;
        Map map;
        long j3;
        Timeline_CIEeezFy cIEeezFy = this.f6rOkeW;
        List list2 = cIEeezFy.f6rOkeW;
        Map ul9uLJUM = ul9uLJUM(j);
        GLRender_aj514aF aj514af = this.VqSO4Lt;
        Map RB9Whqf = Graphics_yhKfRoIU.RB9Whqf(cIEeezFy, j, aj514af.ul9uLJUM, this.whjgU, this.K9OlLG);
        if (this.l844Z) {
            this.ul9uLJUM.f6rOkeW(i, cIEeezFy, RB9Whqf);
        }
        Map f6rOkeW = this.ADIKda ? f6rOkeW(j) : this.AAWjF6fH;
        boolean z2 = false;
        int i4 = 1;
        if (this.ETXmI) {
            float effectiveMaxShutter = MotionBlurLayerManager.getEffectiveMaxShutter(cIEeezFy);
            int i5 = this.ezDzCv6;
            if (i5 < 1) {
                i5 = 1;
            }
            double d = 1000.0d / i5;
            if (effectiveMaxShutter < TimelineKeyframeEngine.ezDzCv6) {
                effectiveMaxShutter = 0.0f;
            }
            double d2 = (d * effectiveMaxShutter) / 720.0d;
            long j4 = this.whjgU;
            long j5 = j4 < 0 ? 0L : j4;
            double d3 = j;
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d3 - d2), 0L, j5)), Long.valueOf(EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(d3 + d2), 0L, j5)));
            arrayList = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
            Iterator it = w1oFEcp8.iterator();
            while (it.hasNext()) {
                long longValue = ((Number) it.next()).longValue();
                ArrayList arrayList2 = arrayList;
                boolean z3 = z2;
                Map map2 = RB9Whqf;
                LinkedHashMap NypfFTf = EffectDef_p54LN8d.NypfFTf(Graphics_yhKfRoIU.DVehOvVpO(cIEeezFy, longValue, aj514af.ul9uLJUM, this.whjgU), ul9uLJUM, PoseTrack_Ws70Ncn.ETXmI(list2, this.QVd7WzeM), this.yzolvGg);
                if (this.wZgCypW) {
                    list = list2;
                    linkedHashMap = NypfFTf;
                    i3 = i4;
                    map = Graphics_yhKfRoIU.RB9Whqf(cIEeezFy, longValue, aj514af.ul9uLJUM, this.whjgU, this.K9OlLG);
                } else {
                    list = list2;
                    linkedHashMap = NypfFTf;
                    i3 = i4;
                    map = null;
                }
                arrayList2.add(new xJ46S0Zd(longValue, linkedHashMap, map));
                i4 = i3;
                arrayList = arrayList2;
                RB9Whqf = map2;
                list2 = list;
                z2 = z3;
            }
            Ads_z = z2;
        } else {
            arrayList = iSrlW8ZYG.ADIKda;
            Ads_z = false;
        }
        List list3 = list2;
        Map map3 = RB9Whqf;
        int i6 = i4;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean LyrUgTu = Timeline_vOY1MgJ.LyrUgTu(list3);
        GLRender_zM2YLZv8 zm2ylzv8 = new GLRender_zM2YLZv8(qcmlacwn, aj514af, j, this, ul9uLJUM, f6rOkeW, arrayList, map3, i2);
        Ovbvbxug ovbvbxug = new Ovbvbxug(4);
        Yb8zKDl yb8zKDl = new Yb8zKDl(aj514af, i6);
        boolean wZgCypW = EffectDef_merbN6e.wZgCypW(LyrUgTu, LyrUgTu ? 60000L : j2, yCSEMLM.VqSO4Lt, oeH2scV0n, zm2ylzv8, ovbvbxug, yb8zKDl);
        if (!wZgCypW && !LyrUgTu) {
            HashMap hashMap = qcmlacwn.udFZ2CUi;
            if (!hashMap.isEmpty()) {
                long uptimeMillis = SystemClock.uptimeMillis();
                Collection values = hashMap.values();
                values.getClass();
                Iterator it2 = values.iterator();
                if (!it2.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return Ads_z;
                }
                Long l = (Long) it2.next();
                l.getClass();
                long longValue2 = 30000 - (uptimeMillis - l.longValue());
                while (it2.hasNext()) {
                    Long l2 = (Long) it2.next();
                    l2.getClass();
                    long longValue3 = 30000 - (uptimeMillis - l2.longValue());
                    if (longValue2 < longValue3) {
                        longValue2 = longValue3;
                    }
                }
                if (longValue2 >= 0) {
                    j3 = longValue2;
                    if (j3 > 0) {
                        wZgCypW = EffectDef_merbN6e.wZgCypW(false, j3, GhGzNFfD.VqSO4Lt, oeH2scV0n, zm2ylzv8, ovbvbxug, yb8zKDl);
                    }
                }
            }
            j3 = 0;
            if (j3 > 0) {
            }
        }
        aj514af.QVd7WzeM = (SystemClock.elapsedRealtime() - elapsedRealtime) + aj514af.QVd7WzeM;
        return wZgCypW;
    }
}
