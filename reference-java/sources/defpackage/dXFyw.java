package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class dXFyw implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ dXFyw(NVU1I76T nvu1i76t, long j, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 0;
        this.AAWjF6fH = nvu1i76t;
        this.QVd7WzeM = j;
        this.ETXmI = cc6426;
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = bcoboemnl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        Object obj;
        Object obj2;
        Float f;
        long j;
        vIMA6 vima6;
        Float f2;
        vIMA6 ezDzCv6;
        Billing_d7QC5z58 d7qc5z58;
        vIMA6 ezDzCv62;
        float f3;
        float f4;
        long j2;
        vIMA6 vima62;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        long j3 = this.QVd7WzeM;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.ETXmI;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                Timeline_G5BExk.LukGpD((NVU1I76T) obj6, j3, (DataModel_cC6426) obj5);
                ((bcOBOeMNL) obj4).setValue(null);
                Timeline_G5BExk.UJwlhs((bcOBOeMNL) obj3, false);
                return rHta768t;
            case 1:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj4;
                NVU1I76T nvu1i76t = (NVU1I76T) obj6;
                BiWD0 biWD0 = (BiWD0) obj3;
                for (String str : (List) obj5) {
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (l3yuamda6.hasNext()) {
                            obj = l3yuamda6.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wrznDVW wrzndvw = (wrznDVW) obj;
                    if (wrzndvw != null) {
                        long j4 = wrzndvw.ADIKda;
                        long j5 = j4 == 0 ? j3 : j4;
                        if (nvu1i76t.HFMOOd6dn() < wrzndvw.pCMOplmOO) {
                            Timeline_G5BExk.v1apS(ku1ncc8j, biWD0, wrzndvw.f6rOkeW, nvu1i76t.HFMOOd6dn(), j5, null);
                        } else if (nvu1i76t.HFMOOd6dn() > j5) {
                            Timeline_G5BExk.v1apS(ku1ncc8j, biWD0, wrzndvw.f6rOkeW, wrzndvw.pCMOplmOO, nvu1i76t.HFMOOd6dn(), null);
                        }
                    }
                }
                return rHta768t;
            case 2:
                ObpsH obpsH = (ObpsH) obj5;
                List list = (List) obj4;
                HyAptSK hyAptSK = (HyAptSK) obj3;
                for (String str2 : (List) obj6) {
                    for (String str3 : oq9Xze3p.w1oFEcp8(v9PYFr2V.AAWjF6fH(str2, "X"), v9PYFr2V.AAWjF6fH(str2, "Y"))) {
                        uPO8W l844Z = obpsH.l844Z(str3);
                        if (l844Z != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = it.next();
                                    Object key = ((DzgBfVgY) obj2).getKey();
                                    String str4 = hyAptSK.f6rOkeW;
                                    if (EffectDef_kpF3wsvz.efpUr(key, x81uH1X.yzolvGg(str4, "fx:", str4, ":", str3))) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            DzgBfVgY dzgBfVgY = (DzgBfVgY) obj2;
                            if (dzgBfVgY != null) {
                                dzgBfVgY.f6rOkeW(Math.round(obpsH.UgSSdblux(l844Z) * l844Z.UgSSdblux), j3);
                            }
                        }
                    }
                }
                return rHta768t;
            case 3:
                ((PoseTrack_ILRvN) obj6).l844Z((OeH2scV0n) obj5, (Rqvhd1mq) obj4, this.QVd7WzeM, (bf7HG) obj3);
                return rHta768t;
            default:
                vIMA6 vima63 = (vIMA6) obj6;
                wLxq8ly4U wlxq8ly4u = (wLxq8ly4U) obj5;
                VLibvLcJ vLibvLcJ = (VLibvLcJ) obj3;
                if (vima63 != null) {
                    Float f5 = vima63.QVd7WzeM;
                    if (wlxq8ly4u != null) {
                        LinkedHashMap linkedHashMap = vLibvLcJ.QVd7WzeM;
                        if (linkedHashMap.containsKey(wlxq8ly4u)) {
                            vima6 = (vIMA6) linkedHashMap.remove(wlxq8ly4u);
                            linkedHashMap.put(wlxq8ly4u, vima6);
                            f = f5;
                        } else {
                            try {
                                j2 = 0;
                                try {
                                    vima62 = (vIMA6) vLibvLcJ.f6rOkeW.l844Z(wlxq8ly4u.f6rOkeW, vima63.HFMOOd6dn, vima63.pCMOplmOO, Long.valueOf(vima63.ADIKda));
                                } catch (Exception unused) {
                                    vima62 = null;
                                    if (vima62 != null) {
                                    }
                                    f = f5;
                                    vima6 = null;
                                    linkedHashMap.put(wlxq8ly4u, vima6);
                                    while (linkedHashMap.size() > 1) {
                                    }
                                    j = 64;
                                    if (wlxq8ly4u == null) {
                                    }
                                    if (vima6 == null) {
                                    }
                                    float min = Math.min(vima6.f6rOkeW, vima6.whjgU) * 0.06f;
                                    float f6 = vima63.l844Z;
                                    if (f == null) {
                                    }
                                    float UI_f7 = f6;
                                    float f8 = vima63.ul9uLJUM;
                                    String str5 = vima63.UgSSdblux;
                                    boolean Ads_z = vima63.AAWjF6fH;
                                    if (f == null) {
                                    }
                                    vIMA6 f6rOkeW = vIMA6.f6rOkeW(vima6, f8, UI_f7, str5, Ads_z, f2, vima63.ETXmI, vima63.yzolvGg, vima63.LyrUgTu, null, null, 0L, null, 3840);
                                    ezDzCv6 = f6rOkeW.ezDzCv6();
                                    GLRender_PvFTkx0 pvFTkx0 = new GLRender_PvFTkx0(23);
                                    ezDzCv6.getClass();
                                    gUgBW1mY gugbw1my = LIjGp.f6rOkeW;
                                    d7qc5z58 = new Billing_d7QC5z58(ezDzCv6, 20, pvFTkx0);
                                    ezDzCv62 = ezDzCv6.ezDzCv6();
                                    f3 = ezDzCv6.ul9uLJUM;
                                    f4 = ezDzCv6.l844Z;
                                    if (LIjGp.f6rOkeW(new qFHqO44H(ezDzCv62, Math.max(f3, 2.0f * f4), f4), ezDzCv6.VqSO4Lt * 24, d7qc5z58) == null) {
                                    }
                                }
                            } catch (Exception unused2) {
                                j2 = 0;
                            }
                            if (vima62 != null) {
                                if (vima62.ul9uLJUM().f6rOkeW().ezDzCv6.length == 0) {
                                    vima62 = null;
                                }
                                if (vima62 != null) {
                                    float Ads_f9 = (wlxq8ly4u.whjgU - vima62.f6rOkeW) * wlxq8ly4u.ul9uLJUM;
                                    float f10 = (wlxq8ly4u.ezDzCv6 - vima62.whjgU) * wlxq8ly4u.l844Z;
                                    ArrayList whjgU = vima62.whjgU();
                                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(whjgU, 10));
                                    int size = whjgU.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj7 = whjgU.get(i2);
                                        i2++;
                                        float[] fArr = (float[]) obj7;
                                        int length = fArr.length;
                                        Float f11 = f5;
                                        float[] fArr2 = new float[length];
                                        float f12 = Ads_f9;
                                        for (int i3 = 0; i3 < length; i3++) {
                                            fArr2[i3] = fArr[i3] + (i3 % 2 == 0 ? f12 : f10);
                                        }
                                        arrayList.add(fArr2);
                                        f5 = f11;
                                        Ads_f9 = f12;
                                    }
                                    f = f5;
                                    vIMA6 vima64 = new vIMA6(arrayList, vima62.f6rOkeW, vima62.whjgU, vima62.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, vima63.HFMOOd6dn, vima63.pCMOplmOO, vima63.ADIKda, true, false, null, 63600);
                                    vima64.ul9uLJUM().f6rOkeW();
                                    vima6 = vima64;
                                    linkedHashMap.put(wlxq8ly4u, vima6);
                                    while (linkedHashMap.size() > 1) {
                                        if (linkedHashMap.size() <= vLibvLcJ.ezDzCv6) {
                                            Set<Map.Entry> entrySet = linkedHashMap.entrySet();
                                            entrySet.getClass();
                                            long j6 = j2;
                                            for (Map.Entry entry : entrySet) {
                                                j6 = H6OWkXZ5h.HFMOOd6dn(((vIMA6) entry.getValue()) != null ? r3.VqSO4Lt : 0, 64L, VLibvLcJ.ezDzCv6(((wLxq8ly4U) entry.getKey()).f6rOkeW), j6);
                                            }
                                            j = 64;
                                            if (j6 > vLibvLcJ.whjgU) {
                                            }
                                        }
                                        Set keySet = linkedHashMap.keySet();
                                        keySet.getClass();
                                        linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                    }
                                }
                            }
                            f = f5;
                            vima6 = null;
                            linkedHashMap.put(wlxq8ly4u, vima6);
                            while (linkedHashMap.size() > 1) {
                            }
                        }
                        j = 64;
                    } else {
                        f = f5;
                        j = 64;
                        vima6 = null;
                    }
                    if (wlxq8ly4u == null && vima6 == null) {
                        return new VFweMa(null, null, 0L, 0, null, 31);
                    }
                    if (vima6 == null) {
                        vima6 = vima63;
                    }
                    float min2 = Math.min(vima6.f6rOkeW, vima6.whjgU) * 0.06f;
                    float f62 = vima63.l844Z;
                    if (f == null) {
                        if (f62 > min2) {
                            f62 = min2;
                        }
                        f62 = ModelVideoImportPipeline.JYycKj(f62 * 10000.0f) / 10000.0f;
                    } else if (f62 > min2) {
                        f62 = min2;
                    }
                    float f72 = f62;
                    float f82 = vima63.ul9uLJUM;
                    String str52 = vima63.UgSSdblux;
                    boolean z2 = vima63.AAWjF6fH;
                    if (f == null) {
                        float floatValue = f.floatValue();
                        if (floatValue <= min2) {
                            min2 = floatValue;
                        }
                        f2 = Float.valueOf(min2);
                    } else {
                        f2 = null;
                    }
                    vIMA6 f6rOkeW2 = vIMA6.f6rOkeW(vima6, f82, f72, str52, z2, f2, vima63.ETXmI, vima63.yzolvGg, vima63.LyrUgTu, null, null, 0L, null, 3840);
                    ezDzCv6 = f6rOkeW2.ezDzCv6();
                    GLRender_PvFTkx0 pvFTkx02 = new GLRender_PvFTkx0(23);
                    ezDzCv6.getClass();
                    gUgBW1mY gugbw1my2 = LIjGp.f6rOkeW;
                    d7qc5z58 = new Billing_d7QC5z58(ezDzCv6, 20, pvFTkx02);
                    ezDzCv62 = ezDzCv6.ezDzCv6();
                    f3 = ezDzCv6.ul9uLJUM;
                    f4 = ezDzCv6.l844Z;
                    if (LIjGp.f6rOkeW(new qFHqO44H(ezDzCv62, Math.max(f3, 2.0f * f4), f4), ezDzCv6.VqSO4Lt * 24, d7qc5z58) == null) {
                        int i4 = f6rOkeW2.VqSO4Lt;
                        return new VFweMa(f6rOkeW2, null, (i4 * j) + j3, i4, null, 18);
                    }
                    Analytics_xd5R7wH.UgSSdblux("Shape without ink");
                } else {
                    BNCXrIt bNCXrIt = ((kiGAlsY) obj4).f6rOkeW;
                    GJCoMO1Io gJCoMO1Io = (GJCoMO1Io) vLibvLcJ.UgSSdblux.invoke(bNCXrIt);
                    if (gJCoMO1Io != null) {
                        List list2 = Model3D_kWqxv.f6rOkeW;
                        if (Model3D_kWqxv.UgSSdblux(bNCXrIt, gJCoMO1Io, new GLRender_PvFTkx0(29)) != null) {
                            ArrayList arrayList2 = gJCoMO1Io.f6rOkeW;
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            int i6 = 0;
                            while (i5 < size2) {
                                Object obj8 = arrayList2.get(i5);
                                i5++;
                                i6 += ((gJkQW) obj8).f6rOkeW.f6rOkeW().f6rOkeW.length / 2;
                            }
                            return new VFweMa(null, bNCXrIt, (bNCXrIt.f6rOkeW.length() * 4) + j3, i6, null, 17);
                        }
                        Analytics_xd5R7wH.UgSSdblux("Text without ink");
                    } else {
                        Analytics_xd5R7wH.UgSSdblux("Text without ink");
                    }
                }
                return null;
        }
    }

    public /* synthetic */ dXFyw(vIMA6 vima6, wLxq8ly4U wlxq8ly4u, long j, Object obj, VLibvLcJ vLibvLcJ) {
        this.ADIKda = 4;
        this.AAWjF6fH = vima6;
        this.ETXmI = wlxq8ly4u;
        this.QVd7WzeM = j;
        this.yzolvGg = obj;
        this.LyrUgTu = vLibvLcJ;
    }

    public /* synthetic */ dXFyw(Object obj, Object obj2, Object obj3, long j, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.QVd7WzeM = j;
        this.LyrUgTu = obj4;
    }

    public /* synthetic */ dXFyw(List list, DataModel_ku1nCC8J ku1ncc8j, NVU1I76T nvu1i76t, long j, BiWD0 biWD0) {
        this.ADIKda = 1;
        this.ETXmI = list;
        this.yzolvGg = ku1ncc8j;
        this.AAWjF6fH = nvu1i76t;
        this.QVd7WzeM = j;
        this.LyrUgTu = biWD0;
    }
}
