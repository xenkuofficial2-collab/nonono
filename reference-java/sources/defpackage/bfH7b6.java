package defpackage;

import android.app.ActivityManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class bfH7b6 {
    public final DataModel_V5wTnZ AAWjF6fH;
    public final DataModel_ku1nCC8J ADIKda;
    public pWy55fb ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public final DataModel_j7erPF K9OlLG;
    public gmEdy1 LyrUgTu;
    public final DataModel_V5wTnZ O6GpiiET;
    public final DataModel_rDGEZzxE QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_rDGEZzxE VqSO4Lt;
    public final umLoksz ezDzCv6;
    public final String f6rOkeW;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final DataModel_V5wTnZ qLct9R1Ik;
    public gmEdy1 rGxYDgGQl;
    public PquFic3D rj2oTU;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final DataModel_V5wTnZ wZgCypW;
    public final RVPYx whjgU;
    public int yzolvGg;

    public bfH7b6(String str, RVPYx rVPYx, umLoksz umloksz) {
        rVPYx.getClass();
        umloksz.getClass();
        this.f6rOkeW = str;
        this.whjgU = rVPYx;
        this.ezDzCv6 = umloksz;
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(AkoeEkG5.ADIKda);
        Boolean bool = Boolean.FALSE;
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        Boolean bool2 = Boolean.TRUE;
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(bool2);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(bool2);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.ADIKda = new DataModel_ku1nCC8J();
        this.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.QVd7WzeM = new DataModel_rDGEZzxE(0);
        this.wZgCypW = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.K9OlLG = new DataModel_j7erPF(1.0f);
        this.VqSO4Lt = new DataModel_rDGEZzxE(30);
        this.qLct9R1Ik = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.O6GpiiET = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    }

    public static WEjjVK Nz1TwXGk(bfH7b6 bfh7b6, String str) {
        long HFMOOd6dn = bfh7b6.whjgU.UgSSdblux.HFMOOd6dn();
        mRYsLmT ezDzCv6 = bfh7b6.whjgU.ezDzCv6();
        String str2 = bfh7b6.f6rOkeW;
        str.getClass();
        return (WEjjVK) ezDzCv6.f6rOkeW(str2, Timeline_xc1.LjzdkTaiR(str), HFMOOd6dn).get(str);
    }

    public static final ArrayList f6rOkeW(bfH7b6 bfh7b6, List list, utsFAYc utsfayc) {
        char c;
        u6rhnCywH f6rOkeW;
        RVPYx rVPYx;
        bfH7b6 bfh7b62 = bfh7b6;
        utsFAYc utsfayc2 = utsfayc;
        char c2 = '\n';
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u6rhnCywH u6rhncywh = (u6rhnCywH) it.next();
            float f = u6rhncywh.ul9uLJUM;
            float f2 = u6rhncywh.l844Z;
            if (HnToppe.ezDzCv6(utsfayc2, f, f2) < 0) {
                float f3 = utsfayc2.ADIKda;
                if (f3 < 1.0f) {
                    f3 = 1.0f;
                }
                int i = 2;
                int i2 = 0;
                float[] fArr = {f3 / 2.0f, f3};
                int i3 = 0;
                while (true) {
                    if (i3 >= i) {
                        c = c2;
                        f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 895);
                        break;
                    }
                    float f4 = fArr[i3];
                    int i4 = i2;
                    while (i4 < 8) {
                        double d = i4 * 0.7853981633974483d;
                        float[] fArr2 = fArr;
                        double d2 = f4;
                        int i5 = i4;
                        float cos = (float) (Math.cos(d) * d2);
                        float sin = (float) (Math.sin(d) * d2);
                        float f5 = f + cos;
                        float f6 = f2 + sin;
                        if (HnToppe.ezDzCv6(utsfayc2, f5, f6) >= 0) {
                            String str = u6rhncywh.f6rOkeW;
                            String str2 = bfh7b62.f6rOkeW;
                            RVPYx rVPYx2 = bfh7b62.whjgU;
                            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x"), Float.valueOf(cos)), new DataModel_yluye(H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y"), Float.valueOf(sin)))) {
                                String str3 = (String) yluyeVar.ADIKda;
                                float floatValue = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                List<AXn6vn2N> ADIKda = rVPYx2.ETXmI.ADIKda(str2, str3);
                                if (ADIKda.isEmpty()) {
                                    rVPYx = rVPYx2;
                                } else {
                                    BiWD0 biWD0 = rVPYx2.ETXmI;
                                    rVPYx = rVPYx2;
                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(ADIKda, 10));
                                    for (AXn6vn2N aXn6vn2N : ADIKda) {
                                        arrayList2.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, aXn6vn2N.QVd7WzeM + floatValue, null, null, null, 0, null, null, null, null, 2043));
                                    }
                                    biWD0.UgSSdblux(str2, str3, arrayList2);
                                }
                                rVPYx2 = rVPYx;
                            }
                            c = '\n';
                            f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, f5, f6, cos + u6rhncywh.UgSSdblux, sin + u6rhncywh.HFMOOd6dn, true, null, null, 775);
                        } else {
                            i4 = i5 + 1;
                            bfh7b62 = bfh7b6;
                            utsfayc2 = utsfayc;
                            fArr = fArr2;
                        }
                    }
                    i3++;
                    bfh7b62 = bfh7b6;
                    utsfayc2 = utsfayc;
                    i = 2;
                    i2 = 0;
                }
            } else {
                f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, true, null, null, 895);
                c = c2;
            }
            arrayList.add(f6rOkeW);
            bfh7b62 = bfh7b6;
            utsfayc2 = utsfayc;
            c2 = c;
        }
        return arrayList;
    }

    public static ib3rYY u7AVZt5(bfH7b6 bfh7b6) {
        long HFMOOd6dn = bfh7b6.whjgU.UgSSdblux.HFMOOd6dn();
        RVPYx rVPYx = bfh7b6.whjgU;
        ib3rYY LjzdkTaiR = bfh7b6.LjzdkTaiR();
        if (LjzdkTaiR != null) {
            return Graphics_yhKfRoIU.rhcemTaC(rVPYx.f6rOkeW, bfh7b6.f6rOkeW, LjzdkTaiR, HFMOOd6dn, rVPYx.whjgU, rVPYx.ul9uLJUM(), rVPYx.LyrUgTu, rVPYx.ezDzCv6(), ((psoBTDn) rVPYx.ezDzCv6.getValue()).ul9uLJUM(), 32);
        }
        return null;
    }

    public static float wZgCypW(bfH7b6 bfh7b6, u6rhnCywH u6rhncywh, boolean Ads_z) {
        long HFMOOd6dn = bfh7b6.whjgU.UgSSdblux.HFMOOd6dn();
        bfh7b6.getClass();
        u6rhncywh.getClass();
        return Graphics_yhKfRoIU.VqSO4Lt(bfh7b6.whjgU.f6rOkeW, bfh7b6.f6rOkeW, u6rhncywh, Ads_z, HFMOOd6dn, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2 A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:26:0x00b2, B:28:0x00bc, B:30:0x00db, B:31:0x00ee, B:33:0x00f2, B:35:0x00fa, B:36:0x00fe, B:38:0x010c), top: B:25:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa A[Catch: all -> 0x00e6, TryCatch #2 {all -> 0x00e6, blocks: (B:26:0x00b2, B:28:0x00bc, B:30:0x00db, B:31:0x00ee, B:33:0x00f2, B:35:0x00fa, B:36:0x00fe, B:38:0x010c), top: B:25:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010c A[Catch: all -> 0x00e6, TRY_LEAVE, TryCatch #2 {all -> 0x00e6, blocks: (B:26:0x00b2, B:28:0x00bc, B:30:0x00db, B:31:0x00ee, B:33:0x00f2, B:35:0x00fa, B:36:0x00fe, B:38:0x010c), top: B:25:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(bfH7b6 bfh7b6, PquFic3D pquFic3D, long j) {
        RVPYx rVPYx;
        float f;
        PoseTrack_aFXv5A YjE2wtb2;
        pXEiAqk pxeiaqk;
        ArrayList arrayList;
        float f2;
        ArrayList arrayList2;
        String str;
        BiWD0 biWD0;
        WEjjVK wEjjVK;
        PquFic3D pquFic3D2;
        String str2;
        bfH7b6 bfh7b62 = bfh7b6;
        String str3 = bfh7b62.f6rOkeW;
        RVPYx rVPYx2 = bfh7b62.whjgU;
        DataModel_yluye yluyeVar = (DataModel_yluye) ((fv5VBN9) pquFic3D.ezDzCv6).f6rOkeW();
        if (yluyeVar == null) {
            return;
        }
        float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
        float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
        List list = oh9PZ0ovz.f6rOkeW;
        int intValue = ((Number) rVPYx2.ul9uLJUM.getValue()).intValue();
        BiWD0 biWD02 = rVPYx2.ETXmI;
        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((intValue * j) / 1000.0d);
        int intValue2 = ((Number) rVPYx2.ul9uLJUM.getValue()).intValue();
        double d = RJNeFuOXC * 1000.0d;
        if (intValue2 < 1) {
            intValue2 = 1;
            f = floatValue2;
            rVPYx = rVPYx2;
        } else {
            rVPYx = rVPYx2;
            f = floatValue2;
        }
        long floor = (long) Math.floor((d / intValue2) + 0.5d);
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    ArrayList arrayList3 = (ArrayList) pquFic3D.ul9uLJUM;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        int i2 = i + 1;
                        int i3 = size;
                        ZPaHp6NL zPaHp6NL = (ZPaHp6NL) obj;
                        float f3 = zPaHp6NL.ezDzCv6;
                        String str4 = zPaHp6NL.f6rOkeW;
                        float f4 = floatValue;
                        ArrayList arrayList4 = zPaHp6NL.ADIKda;
                        PoseTrack_aFXv5A afxv5a2 = YjE2wtb2;
                        try {
                            arrayList = zPaHp6NL.pCMOplmOO;
                            pxeiaqk = AAWjF6fH;
                            f2 = f3 + f4;
                            arrayList2 = arrayList3;
                        } catch (Throwable th) {
                            th = th;
                            pxeiaqk = AAWjF6fH;
                            pXEiAqk.VqSO4Lt(pxeiaqk);
                            throw th;
                        }
                        try {
                            float f5 = zPaHp6NL.ul9uLJUM + f;
                            RVPYx rVPYx3 = rVPYx;
                            kyNQXH7st kynqxh7st = zPaHp6NL.whjgU;
                            if (kynqxh7st != null) {
                                str = str3;
                                String str5 = kynqxh7st.f6rOkeW;
                                biWD0 = biWD02;
                                mRYsLmT ezDzCv6 = rVPYx3.ezDzCv6();
                                String str6 = bfh7b62.f6rOkeW;
                                str5.getClass();
                                WEjjVK wEjjVK2 = (WEjjVK) ezDzCv6.f6rOkeW(str6, Timeline_xc1.LjzdkTaiR(str5), j).get(str5);
                                if (wEjjVK2 != null) {
                                    wEjjVK = kynqxh7st.whjgU.l844Z(wEjjVK2).f6rOkeW();
                                    float ezDzCv62 = wEjjVK == null ? wEjjVK.ezDzCv6(f2, f5) : f2;
                                    if (wEjjVK != null) {
                                        f5 = wEjjVK.ul9uLJUM(f2, f5);
                                    }
                                    zPaHp6NL.HFMOOd6dn.add(new Jq8LklRr(ezDzCv62, f5, j));
                                    if (RJNeFuOXC <= zPaHp6NL.AAWjF6fH) {
                                        zPaHp6NL.AAWjF6fH = RJNeFuOXC;
                                        arrayList.add(new AXn6vn2N(null, floor, ezDzCv62, null, null, null, 0, null, null, null, null, 2041));
                                        arrayList4.add(new AXn6vn2N(null, floor, f5, null, null, null, 0, null, null, null, null, 2041));
                                        List list2 = oh9PZ0ovz.f6rOkeW;
                                        pquFic3D2 = pquFic3D;
                                        List ezDzCv63 = oh9PZ0ovz.ezDzCv6(pquFic3D2.f6rOkeW, floor, arrayList, zPaHp6NL.l844Z);
                                        str2 = str;
                                        biWD02 = biWD0;
                                        biWD02.UgSSdblux(str2, "pin:" + str4 + ":pos.x", ezDzCv63);
                                        biWD02.UgSSdblux(str2, "pin:" + str4 + ":pos.y", oh9PZ0ovz.ezDzCv6(pquFic3D2.f6rOkeW, floor, arrayList4, zPaHp6NL.UgSSdblux));
                                    } else {
                                        pquFic3D2 = pquFic3D;
                                        str2 = str;
                                        biWD02 = biWD0;
                                    }
                                    bfh7b62 = bfh7b6;
                                    str3 = str2;
                                    size = i3;
                                    i = i2;
                                    floatValue = f4;
                                    YjE2wtb2 = afxv5a2;
                                    AAWjF6fH = pxeiaqk;
                                    arrayList3 = arrayList2;
                                    rVPYx = rVPYx3;
                                }
                            } else {
                                str = str3;
                                biWD0 = biWD02;
                            }
                            wEjjVK = null;
                            if (wEjjVK == null) {
                            }
                            if (wEjjVK != null) {
                            }
                            zPaHp6NL.HFMOOd6dn.add(new Jq8LklRr(ezDzCv62, f5, j));
                            if (RJNeFuOXC <= zPaHp6NL.AAWjF6fH) {
                            }
                            bfh7b62 = bfh7b6;
                            str3 = str2;
                            size = i3;
                            i = i2;
                            floatValue = f4;
                            YjE2wtb2 = afxv5a2;
                            AAWjF6fH = pxeiaqk;
                            arrayList3 = arrayList2;
                            rVPYx = rVPYx3;
                        } catch (Throwable th2) {
                            th = th2;
                            pXEiAqk.VqSO4Lt(pxeiaqk);
                            throw th;
                        }
                    }
                    PoseTrack_aFXv5A afxv5a3 = YjE2wtb2;
                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                    afxv5a3.LjzdkTaiR().wZgCypW();
                    afxv5a3.ezDzCv6();
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    throw th;
                } catch (Throwable th5) {
                    YjE2wtb2.ezDzCv6();
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            throw th;
        }
    }

    public final int AAWjF6fH() {
        return this.QVd7WzeM.HFMOOd6dn();
    }

    public final String ADIKda() {
        return this.f6rOkeW;
    }

    public final void BeCsUfuE(String str, List list) {
        boolean isEmpty = list.isEmpty();
        String str2 = this.f6rOkeW;
        RVPYx rVPYx = this.whjgU;
        if (!isEmpty) {
            rVPYx.ETXmI.UgSSdblux(str2, str, list);
            return;
        }
        BiWD0 biWD0 = rVPYx.ETXmI;
        str.getClass();
        biWD0.whjgU(str).remove(str2);
    }

    public final String ETXmI() {
        return (String) BVWVeKmIb.NrZbcH(this.ADIKda);
    }

    public final void HFMOOd6dn(boolean Ads_z) {
        PoseTrack_aFXv5A YjE2wtb2;
        pXEiAqk pxeiaqk;
        RVPYx rVPYx;
        String str;
        List l844Z;
        PoseTrack_aFXv5A afxv5a;
        bfH7b6 bfh7b6 = this;
        String str2 = bfh7b6.f6rOkeW;
        String str3 = "pin:";
        PquFic3D pquFic3D = bfh7b6.rj2oTU;
        if (pquFic3D == null) {
            return;
        }
        bfh7b6.rj2oTU = null;
        gmEdy1 gmedy1 = bfh7b6.rGxYDgGQl;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        bfh7b6.rGxYDgGQl = null;
        bfh7b6.qLct9R1Ik.setValue(Boolean.FALSE);
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a2 = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a2 == null || (YjE2wtb2 = afxv5a2.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    ArrayList arrayList = (ArrayList) pquFic3D.ul9uLJUM;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        rVPYx = bfh7b6.whjgU;
                        if (i >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        ZPaHp6NL zPaHp6NL = (ZPaHp6NL) obj;
                        String str4 = zPaHp6NL.f6rOkeW;
                        List list = zPaHp6NL.UgSSdblux;
                        List list2 = zPaHp6NL.l844Z;
                        String str5 = str3 + str4 + ":pos.x";
                        String str6 = str3 + zPaHp6NL.f6rOkeW + ":pos.y";
                        if (Ads_z) {
                            l844Z = iSrlW8ZYG.ADIKda;
                            str = str3;
                        } else {
                            List list3 = oh9PZ0ovz.f6rOkeW;
                            str = str3;
                            l844Z = oh9PZ0ovz.l844Z(bfh7b6.VqSO4Lt.HFMOOd6dn(), oh9PZ0ovz.ul9uLJUM(((Number) rVPYx.ul9uLJUM.getValue()).intValue(), zPaHp6NL.HFMOOd6dn), ((Number) rVPYx.ul9uLJUM.getValue()).intValue());
                        }
                        if (l844Z.isEmpty()) {
                            bfh7b6.BeCsUfuE(str5, list2);
                            bfh7b6.BeCsUfuE(str6, list);
                            afxv5a = YjE2wtb2;
                            pxeiaqk = AAWjF6fH;
                        } else {
                            afxv5a = YjE2wtb2;
                            pxeiaqk = AAWjF6fH;
                            try {
                                long j = ((Jq8LklRr) BVWVeKmIb.Kw4VCW3(l844Z)).f6rOkeW;
                                BiWD0 biWD0 = rVPYx.ETXmI;
                                List list4 = oh9PZ0ovz.f6rOkeW;
                                biWD0.UgSSdblux(str2, str5, oh9PZ0ovz.ezDzCv6(pquFic3D.f6rOkeW, j, oh9PZ0ovz.whjgU(l844Z, true), list2));
                                rVPYx.ETXmI.UgSSdblux(str2, str6, oh9PZ0ovz.ezDzCv6(pquFic3D.f6rOkeW, j, oh9PZ0ovz.whjgU(l844Z, false), list));
                            } catch (Throwable th) {
                                th = th;
                                pXEiAqk.VqSO4Lt(pxeiaqk);
                                throw th;
                            }
                        }
                        bfh7b6 = this;
                        str3 = str;
                        YjE2wtb2 = afxv5a;
                        AAWjF6fH = pxeiaqk;
                    }
                    PoseTrack_aFXv5A afxv5a3 = YjE2wtb2;
                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                    afxv5a3.LjzdkTaiR().wZgCypW();
                    afxv5a3.ezDzCv6();
                    rVPYx.UgSSdblux.ETXmI(pquFic3D.f6rOkeW, ((Number) rVPYx.HFMOOd6dn.getValue()).longValue());
                    if (Ads_z) {
                        return;
                    }
                    rVPYx.whjgU((Zd3i3HDas) pquFic3D.whjgU);
                } catch (Throwable th2) {
                    th = th2;
                    pxeiaqk = AAWjF6fH;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    YjE2wtb2.ezDzCv6();
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    public final void IexGxNR(String str, boolean Ads_z, dLG4I dlg4i) {
        Object obj;
        str.getClass();
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null) {
            return;
        }
        List<q6SFg92> list = LjzdkTaiR.ADIKda;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((q6SFg92) obj).f6rOkeW.equals(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        q6SFg92 q6sfg92 = (q6SFg92) obj;
        if (q6sfg92 == null) {
            return;
        }
        q6SFg92 q6sfg922 = (q6SFg92) dlg4i.invoke(q6sfg92);
        if (EffectDef_kpF3wsvz.efpUr(q6sfg922, q6sfg92)) {
            return;
        }
        RVPYx rVPYx = this.whjgU;
        Zd3i3HDas UgSSdblux = Ads_z ? rVPYx.UgSSdblux() : null;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (q6SFg92 q6sfg923 : list) {
            if (q6sfg923.f6rOkeW.equals(str)) {
                q6sfg923 = q6sfg922;
            }
            arrayList.add(q6sfg923);
        }
        rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, null, arrayList, 255));
        if (UgSSdblux != null) {
            rVPYx.whjgU(UgSSdblux);
        }
    }

    public final void JDp16(float f, String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null) {
            return;
        }
        List<u6rhnCywH> list = LjzdkTaiR.pCMOplmOO;
        RVPYx rVPYx = this.whjgU;
        BiWD0 biWD0 = rVPYx.ETXmI;
        String str4 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str4, str2);
        Object obj = null;
        List QVd7WzeM = ADIKda.isEmpty() ? null : DepthMeshTextureRenderer.QVd7WzeM(ADIKda, rVPYx.UgSSdblux.HFMOOd6dn(), f, d24Zke.LINEAR, rVPYx.wZgCypW);
        if (QVd7WzeM != null) {
            rVPYx.ETXmI.UgSSdblux(str4, str2, QVd7WzeM);
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((u6rhnCywH) next).f6rOkeW.equals(str)) {
                obj = next;
                break;
            }
        }
        u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
        if (u6rhncywh == null || EffectDef_kpF3wsvz.u7AVZt5((Float) u6rhncywh.ADIKda.get(str3), f)) {
            return;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (u6rhnCywH u6rhncywh2 : list) {
            if (u6rhncywh2.f6rOkeW.equals(str)) {
                u6rhncywh2 = u6rhnCywH.f6rOkeW(u6rhncywh2, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, H6OWkXZ5h.u7AVZt5(str3, Float.valueOf(f), u6rhncywh2.ADIKda), null, 767);
            }
            arrayList.add(u6rhncywh2);
        }
        rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383));
    }

    public final float K9OlLG(u6rhnCywH u6rhncywh, String str, long j) {
        str.getClass();
        RVPYx rVPYx = this.whjgU;
        return Graphics_yhKfRoIU.vm8bbaTX(rVPYx.f6rOkeW, this.f6rOkeW, u6rhncywh, str, j, rVPYx.whjgU);
    }

    public final ib3rYY LjzdkTaiR() {
        wrznDVW ul9uLJUM = this.whjgU.ul9uLJUM();
        if (ul9uLJUM != null) {
            return ul9uLJUM.K9OlLG;
        }
        return null;
    }

    public final boolean LyrUgTu(String str) {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x"), H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y"));
        if (w1oFEcp8.isEmpty()) {
            return false;
        }
        Iterator it = w1oFEcp8.iterator();
        while (it.hasNext()) {
            if (!this.whjgU.ETXmI.ADIKda(this.f6rOkeW, (String) it.next()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final u6rhnCywH O6GpiiET(String str) {
        ib3rYY LjzdkTaiR;
        List list;
        Object obj = null;
        if (str == null || (LjzdkTaiR = LjzdkTaiR()) == null || (list = LjzdkTaiR.pCMOplmOO) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((u6rhnCywH) next).f6rOkeW.equals(str)) {
                obj = next;
                break;
            }
        }
        return (u6rhnCywH) obj;
    }

    public final boolean QVd7WzeM() {
        return ((Boolean) this.l844Z.getValue()).booleanValue();
    }

    public final void UgSSdblux(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            RVPYx rVPYx = this.whjgU;
            BiWD0 biWD0 = rVPYx.ETXmI;
            String str2 = this.f6rOkeW;
            if (!biWD0.ADIKda(str2, str).isEmpty()) {
                rVPYx.ETXmI.whjgU(str).remove(str2);
            }
            rVPYx.yzolvGg.ul9uLJUM(str2, str);
        }
    }

    public final utsFAYc VqSO4Lt() {
        String str;
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null || (str = LjzdkTaiR.whjgU) == null) {
            return null;
        }
        return EffectDef_QiFiuoIc.UgSSdblux(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void YjE2wtb2(String str, float f) {
        Object obj;
        float f2;
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null) {
            return;
        }
        List<u6rhnCywH> list = LjzdkTaiR.pCMOplmOO;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, -100.0f, 100.0f);
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str, ":front");
        RVPYx rVPYx = this.whjgU;
        BiWD0 biWD0 = rVPYx.ETXmI;
        String str2 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str2, VqSO4Lt);
        List QVd7WzeM = ADIKda.isEmpty() ? null : DepthMeshTextureRenderer.QVd7WzeM(ADIKda, rVPYx.UgSSdblux.HFMOOd6dn(), j8bBm6Bc, d24Zke.LINEAR, rVPYx.wZgCypW);
        if (QVd7WzeM != null) {
            rVPYx.ETXmI.UgSSdblux(str2, VqSO4Lt, QVd7WzeM);
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((u6rhnCywH) obj).f6rOkeW.equals(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
        if (u6rhncywh == null) {
            return;
        }
        Map map = u6rhncywh.ADIKda;
        map.getClass();
        Float f3 = (Float) map.get("front");
        if (f3 != null) {
            Float f4 = Math.abs(f3.floatValue()) <= Float.MAX_VALUE ? f3 : null;
            if (f4 != null) {
                f2 = f4.floatValue();
                if (EffectDef_p54LN8d.j8bBm6Bc(f2, -100.0f, 100.0f) == j8bBm6Bc || !map.containsKey("front")) {
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (u6rhnCywH u6rhncywh2 : list) {
                        if (u6rhncywh2.f6rOkeW.equals(str)) {
                            u6rhncywh2 = u6rhnCywH.f6rOkeW(u6rhncywh2, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, H6OWkXZ5h.u7AVZt5("front", Float.valueOf(j8bBm6Bc), u6rhncywh2.ADIKda), null, 767);
                        }
                        arrayList.add(u6rhncywh2);
                    }
                    rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383));
                }
                return;
            }
        }
        f2 = 50.0f;
        if (EffectDef_p54LN8d.j8bBm6Bc(f2, -100.0f, 100.0f) == j8bBm6Bc) {
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        while (r0.hasNext()) {
        }
        rVPYx.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList2, null, 383));
    }

    public final void efpUr(int i) {
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        List list = LjzdkTaiR != null ? LjzdkTaiR.pCMOplmOO : null;
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((u6rhnCywH) it.next()).f6rOkeW.equals(ETXmI())) {
                break;
            } else {
                i2++;
            }
        }
        nccOKIk2y(((u6rhnCywH) list.get(i2 < 0 ? 0 : (list.size() + ((i2 + i) % list.size())) % list.size())).f6rOkeW, false);
    }

    /* JADX WARN: Finally extract failed */
    public final void ezDzCv6(float f, float f2, Float f3, Float f4) {
        PoseTrack_aFXv5A YjE2wtb2;
        RVPYx rVPYx = this.whjgU;
        wrznDVW ul9uLJUM = rVPYx.ul9uLJUM();
        if (ul9uLJUM == null) {
            return;
        }
        ib3rYY ib3ryy = ul9uLJUM.K9OlLG;
        String str = ib3ryy != null ? ib3ryy.whjgU : null;
        YaX52ei yaX52ei = YaX52ei.f6rOkeW;
        boolean Ads_z = true;
        if (str == null) {
            if (EffectDef_kpF3wsvz.efpUr((RksroF) this.AAWjF6fH.getValue(), yaX52ei)) {
                return;
            }
            ul9uLJUM(true, new DataModel_yluye(Float.valueOf(f), Float.valueOf(f2)));
            return;
        }
        Tq6WXptN6 tq6WXptN6 = Tq6WXptN6.f6rOkeW;
        if (f3 == null || f4 == null) {
            rDKpR1(tq6WXptN6);
            this.ADIKda.clear();
            return;
        }
        utsFAYc VqSO4Lt = VqSO4Lt();
        if (VqSO4Lt == null) {
            return;
        }
        int[] iArr = VqSO4Lt.ezDzCv6;
        int ezDzCv6 = HnToppe.ezDzCv6(VqSO4Lt, f3.floatValue(), f4.floatValue());
        if (ezDzCv6 < 0) {
            rDKpR1(tq6WXptN6);
            return;
        }
        int i = iArr[ezDzCv6];
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        List list = ib3ryy.pCMOplmOO;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
            if (u6rhncywh.pCMOplmOO) {
                int ezDzCv62 = HnToppe.ezDzCv6(VqSO4Lt, u6rhncywh.ul9uLJUM, u6rhncywh.l844Z);
                if ((ezDzCv62 < 0 ? -1 : iArr[ezDzCv62]) == i) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            String str2 = ((u6rhnCywH) obj2).f6rOkeW;
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.x"), H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.y")), arrayList2);
            Ads_z = Ads_z;
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            kD6XDyk.rinpGNjq6(rVPYx.ETXmI.ADIKda(this.f6rOkeW, (String) obj3), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            arrayList4.add(Long.valueOf(((AXn6vn2N) obj4).AAWjF6fH));
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)));
        if (!kpJ6UDC.isEmpty()) {
            int i5 = this.yzolvGg + 1;
            this.yzolvGg = i5;
            gmEdy1 gmedy1 = this.LyrUgTu;
            if (gmedy1 != null) {
                gmedy1.f6rOkeW(null);
            }
            rDKpR1(yaX52ei);
            this.LyrUgTu = EffectDef_kpF3wsvz.udFZ2CUi(this.ezDzCv6, null, null, new ziVI28Dz(ib3ryy, i5, this, UgSSdblux, kpJ6UDC, VqSO4Lt, f3, f4, f, f2, null), 3);
            return;
        }
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
            try {
                rVPYx.l844Z(v1apS(ib3ryy, f3.floatValue(), f4.floatValue(), f, f2));
                YjE2wtb2.LjzdkTaiR().wZgCypW();
                YjE2wtb2.ezDzCv6();
                rVPYx.whjgU(UgSSdblux);
            } finally {
                pXEiAqk.VqSO4Lt(AAWjF6fH);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                YjE2wtb2.ezDzCv6();
                throw th2;
            }
        }
    }

    public final void j8bBm6Bc(List list) {
        ib3rYY LjzdkTaiR;
        PoseTrack_aFXv5A YjE2wtb2;
        pXEiAqk pxeiaqk;
        Iterator it;
        ib3rYY ib3ryy;
        RVPYx rVPYx;
        Object obj;
        PoseTrack_aFXv5A afxv5a;
        if (list.isEmpty() || (LjzdkTaiR = LjzdkTaiR()) == null) {
            return;
        }
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a2 = null;
        PoseTrack_aFXv5A afxv5a3 = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a3 == null || (YjE2wtb2 = afxv5a3.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    it = list.iterator();
                    ib3ryy = LjzdkTaiR;
                } catch (Throwable th) {
                    th = th;
                    pxeiaqk = AAWjF6fH;
                }
                while (true) {
                    List<u6rhnCywH> list2 = ib3ryy.pCMOplmOO;
                    boolean hasNext = it.hasNext();
                    rVPYx = this.whjgU;
                    if (!hasNext) {
                        break;
                    }
                    DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
                    String str = (String) yluyeVar.ADIKda;
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) yluyeVar.AAWjF6fH;
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (((u6rhnCywH) obj).f6rOkeW.equals(str)) {
                                break;
                            }
                        } else {
                            obj = afxv5a2;
                            break;
                        }
                    }
                    u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
                    if (u6rhncywh == null) {
                        afxv5a = YjE2wtb2;
                        pxeiaqk = AAWjF6fH;
                    } else {
                        WejB6I9 wejB6I9 = new WejB6I9(this, 4);
                        Object obj2 = yluyeVar2.ADIKda;
                        Object obj3 = yluyeVar2.AAWjF6fH;
                        afxv5a = YjE2wtb2;
                        pxeiaqk = AAWjF6fH;
                        try {
                            LinkedHashMap ABtCvv = EffectDef_lr.ABtCvv(wejB6I9, str, (Float) obj2, (Float) obj3, rVPYx.UgSSdblux.HFMOOd6dn(), rVPYx.wZgCypW, ((Boolean) this.HFMOOd6dn.getValue()).booleanValue(), new e4fqkR(this, u6rhncywh, str, 0), new WejB6I9(this, 1));
                            if (ABtCvv == null) {
                                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                for (u6rhnCywH u6rhncywh2 : list2) {
                                    if (u6rhncywh2.f6rOkeW.equals(str)) {
                                        u6rhncywh2 = u6rhnCywH.f6rOkeW(u6rhncywh2, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((Number) yluyeVar2.ADIKda).floatValue(), ((Number) obj3).floatValue(), false, null, null, 927);
                                    }
                                    arrayList.add(u6rhncywh2);
                                }
                                ib3ryy = ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
                            } else {
                                for (Map.Entry entry : ABtCvv.entrySet()) {
                                    rVPYx.ETXmI.UgSSdblux(this.f6rOkeW, (String) entry.getKey(), (List) entry.getValue());
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    YjE2wtb2 = afxv5a;
                    AAWjF6fH = pxeiaqk;
                    afxv5a2 = null;
                    th = th2;
                    pXEiAqk.VqSO4Lt(pxeiaqk);
                    throw th;
                }
                PoseTrack_aFXv5A afxv5a4 = YjE2wtb2;
                pxeiaqk = AAWjF6fH;
                if (!ib3ryy.equals(LjzdkTaiR)) {
                    rVPYx.l844Z(ib3ryy);
                }
                pXEiAqk.VqSO4Lt(pxeiaqk);
                afxv5a4.LjzdkTaiR().wZgCypW();
                afxv5a4.ezDzCv6();
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    afxv5a2.ezDzCv6();
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            afxv5a2 = YjE2wtb2;
            throw th;
        }
    }

    public final void kYyJL6z(String str) {
        u6rhnCywH O6GpiiET = O6GpiiET(str);
        if (O6GpiiET == null) {
            return;
        }
        Djsh1Uwy djsh1Uwy = O6GpiiET.ezDzCv6;
        RVPYx rVPYx = this.whjgU;
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        if (djsh1Uwy == Djsh1Uwy.FRONT) {
            YjE2wtb2(str, 50.0f);
        } else if (djsh1Uwy != Djsh1Uwy.BEND) {
            j8bBm6Bc(Timeline_xc1.LjzdkTaiR(new DataModel_yluye(str, new DataModel_yluye(Float.valueOf(O6GpiiET.ul9uLJUM), Float.valueOf(O6GpiiET.l844Z)))));
        }
        if (djsh1Uwy == Djsh1Uwy.BEND || djsh1Uwy == Djsh1Uwy.FREE) {
            JDp16(TimelineKeyframeEngine.ezDzCv6, str, H6OWkXZ5h.VqSO4Lt("pin:", str, ":rot"), "rot");
            JDp16(100.0f, str, H6OWkXZ5h.VqSO4Lt("pin:", str, ":scale"), "scale");
        }
        rVPYx.whjgU(UgSSdblux);
    }

    public final void l844Z() {
        this.yzolvGg++;
        gmEdy1 gmedy1 = this.LyrUgTu;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.LyrUgTu = null;
        if (EffectDef_kpF3wsvz.efpUr((RksroF) this.AAWjF6fH.getValue(), YaX52ei.f6rOkeW)) {
            rDKpR1(null);
        }
    }

    public final void lfEweIeJ(String str, Float f, Float f2) {
        u6rhnCywH O6GpiiET = O6GpiiET(str);
        if (O6GpiiET == null) {
            return;
        }
        j8bBm6Bc(Timeline_xc1.LjzdkTaiR(new DataModel_yluye(str, new DataModel_yluye(Float.valueOf(f != null ? f.floatValue() : wZgCypW(this, O6GpiiET, true)), Float.valueOf(f2 != null ? f2.floatValue() : wZgCypW(this, O6GpiiET, false))))));
    }

    public final void nccOKIk2y(String str, boolean Ads_z) {
        str.getClass();
        DataModel_ku1nCC8J ku1ncc8j = this.ADIKda;
        if (!Ads_z) {
            ku1ncc8j.clear();
            ku1ncc8j.add(str);
        } else if (ku1ncc8j.contains(str)) {
            ku1ncc8j.remove(str);
        } else {
            ku1ncc8j.add(str);
        }
    }

    public final float pCMOplmOO(u6rhnCywH u6rhncywh, long j) {
        RVPYx rVPYx = this.whjgU;
        return Graphics_yhKfRoIU.UhKhm3qDn(rVPYx.f6rOkeW, this.f6rOkeW, u6rhncywh, j, rVPYx.whjgU);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
    
        if (r7 == null) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void qLct9R1Ik(float f, float f2, Collection collection) {
        ib3rYY LjzdkTaiR;
        DataModel_yluye yluyeVar;
        Object obj;
        DataModel_yluye yluyeVar2;
        Djsh1Uwy djsh1Uwy;
        collection.getClass();
        if ((f == TimelineKeyframeEngine.ezDzCv6 && f2 == TimelineKeyframeEngine.ezDzCv6) || (LjzdkTaiR = LjzdkTaiR()) == null) {
            return;
        }
        List list = LjzdkTaiR.pCMOplmOO;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj2;
            if (collection.contains(u6rhncywh.f6rOkeW) && u6rhncywh.ezDzCv6 == Djsh1Uwy.FRONT) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            utsFAYc VqSO4Lt = VqSO4Lt();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj3;
                wDcZsq(u6rhncywh2.f6rOkeW, u6rhncywh2.ul9uLJUM + f, u6rhncywh2.l844Z + f2, VqSO4Lt);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            while (true) {
                yluyeVar = null;
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                u6rhnCywH u6rhncywh3 = (u6rhnCywH) obj;
                if (u6rhncywh3.f6rOkeW.equals(str) && (djsh1Uwy = u6rhncywh3.ezDzCv6) != Djsh1Uwy.FRONT && djsh1Uwy != Djsh1Uwy.BEND) {
                    break;
                }
            }
            u6rhnCywH u6rhncywh4 = (u6rhnCywH) obj;
            if (u6rhncywh4 != null) {
                kyNQXH7st kynqxh7st = u6rhncywh4.AAWjF6fH;
                if (kynqxh7st != null) {
                    WEjjVK Nz1TwXGk = Nz1TwXGk(this, kynqxh7st.f6rOkeW);
                    if (Nz1TwXGk == null) {
                        yluyeVar2 = new DataModel_yluye(Float.valueOf(f), Float.valueOf(f2));
                    } else {
                        WEjjVK f6rOkeW = kynqxh7st.whjgU.l844Z(Nz1TwXGk).f6rOkeW();
                        yluyeVar2 = f6rOkeW == null ? null : new DataModel_yluye(Float.valueOf((f6rOkeW.ezDzCv6 * f2) + (f6rOkeW.f6rOkeW * f)), Float.valueOf((f6rOkeW.ul9uLJUM * f2) + (f6rOkeW.whjgU * f)));
                    }
                } else {
                    yluyeVar2 = new DataModel_yluye(Float.valueOf(f), Float.valueOf(f2));
                }
                yluyeVar = new DataModel_yluye(u6rhncywh4.f6rOkeW, new DataModel_yluye(Float.valueOf(wZgCypW(this, u6rhncywh4, true) + ((Number) yluyeVar2.ADIKda).floatValue()), Float.valueOf(wZgCypW(this, u6rhncywh4, false) + ((Number) yluyeVar2.AAWjF6fH).floatValue())));
            }
            if (yluyeVar != null) {
                arrayList2.add(yluyeVar);
            }
        }
        j8bBm6Bc(arrayList2);
    }

    public final void rDKpR1(RksroF rksroF) {
        this.AAWjF6fH.setValue(rksroF);
    }

    public final void rGxYDgGQl(String str, String str2) {
        Object obj;
        PoseTrack_aFXv5A YjE2wtb2;
        PoseTrack_aFXv5A afxv5a;
        ib3rYY nATouEU;
        kyNQXH7st kynqxh7st;
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null) {
            return;
        }
        Iterator it = LjzdkTaiR.pCMOplmOO.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((u6rhnCywH) obj).f6rOkeW.equals(str)) {
                    break;
                }
            }
        }
        u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
        if (EffectDef_kpF3wsvz.efpUr((u6rhncywh == null || (kynqxh7st = u6rhncywh.AAWjF6fH) == null) ? null : kynqxh7st.f6rOkeW, str2)) {
            return;
        }
        RVPYx rVPYx = this.whjgU;
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a2 = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a2 == null || (YjE2wtb2 = afxv5a2.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            try {
                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                try {
                    WejB6I9 wejB6I9 = new WejB6I9(this, 0);
                    try {
                        if (str2 == null) {
                            afxv5a = YjE2wtb2;
                            nATouEU = Timeline_lw0.y5Wb1RRUB(LjzdkTaiR, new kBLQA7O(str, 24), new d1Cy9SYVM(1, this, bfH7b6.class, "targetMap", "targetMap(Ljava/lang/String;J)Lcom/angkin/keyflow/vector/Affine2;", 0, 0), wejB6I9, new Ww9PdhNP(2, this, bfH7b6.class, "writeTrack", "writeTrack(Ljava/lang/String;Ljava/util/List;)V", 0, 0, 9));
                        } else {
                            afxv5a = YjE2wtb2;
                            nATouEU = Timeline_lw0.nATouEU(LjzdkTaiR, str, str2, new d1Cy9SYVM(1, this, bfH7b6.class, "targetMap", "targetMap(Ljava/lang/String;J)Lcom/angkin/keyflow/vector/Affine2;", 0, 1), wejB6I9, new Ww9PdhNP(2, this, bfH7b6.class, "writeTrack", "writeTrack(Ljava/lang/String;Ljava/util/List;)V", 0, 0, 10));
                        }
                        if (nATouEU != null) {
                            rVPYx.l844Z(nATouEU);
                        }
                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                        afxv5a.LjzdkTaiR().wZgCypW();
                        afxv5a.ezDzCv6();
                        rVPYx.whjgU(UgSSdblux);
                    } catch (Throwable th) {
                        th = th;
                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    YjE2wtb2.ezDzCv6();
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    public final u6rhnCywH rj2oTU(ib3rYY ib3ryy, float f, float f2, float f3, float f4) {
        return new u6rhnCywH(EffectDef_yk.UhKhm3qDn(), EffectDef_vg0.UhKhm3qDn(ib3ryy.pCMOplmOO, new aCbh91Rx(1, this.whjgU, RVPYx.class, "pinName", "pinName(I)Ljava/lang/String;", 0, 0, 5)), Djsh1Uwy.MOVE, f, f2, f3, f4, true, LQieKsISC.ADIKda, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(boolean Ads_z, DataModel_yluye yluyeVar) {
        Long valueOf;
        Long l;
        Object qTFpCLH;
        RVPYx rVPYx = this.whjgU;
        wrznDVW ul9uLJUM = rVPYx.ul9uLJUM();
        if (ul9uLJUM == null) {
            return;
        }
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        int i = this.yzolvGg + 1;
        this.yzolvGg = i;
        gmEdy1 gmedy1 = this.LyrUgTu;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        ib3rYY ib3ryy = ul9uLJUM.K9OlLG;
        if (ib3ryy == null) {
            ib3ryy = new ib3rYY();
        }
        long HFMOOd6dn = (Ads_z || ib3ryy.whjgU == null) ? rVPYx.UgSSdblux.HFMOOd6dn() : ul9uLJUM.pCMOplmOO + ib3ryy.UgSSdblux;
        if (!(ul9uLJUM.ul9uLJUM instanceof FLGIkr)) {
            valueOf = null;
        } else if (Ads_z || (valueOf = ib3ryy.l844Z) == null) {
            valueOf = Long.valueOf(((Number) rVPYx.VqSO4Lt.invoke(ul9uLJUM, Long.valueOf(HFMOOd6dn))).longValue() * 1000);
        }
        long j = HFMOOd6dn;
        float f = ib3ryy.ezDzCv6;
        int i2 = ib3ryy.ul9uLJUM;
        int i3 = i2 != 0 ? i2 != 2 ? 1000 : 2000 : 300;
        try {
            Object systemService = rVPYx.QVd7WzeM.getSystemService("activity");
            systemService.getClass();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            l = valueOf;
            try {
                qTFpCLH = Boolean.valueOf(memoryInfo.totalMem >= 6442450944L && Runtime.getRuntime().availableProcessors() >= 8);
            } catch (Throwable th) {
                th = th;
                qTFpCLH = new DataModel_QTFpCLH(th);
                Object obj = Boolean.FALSE;
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
                Np1Rp64gK np1Rp64gK = new Np1Rp64gK(f, i3, ((Boolean) qTFpCLH).booleanValue() ? 2000 : 1000);
                rDKpR1(YaX52ei.f6rOkeW);
                this.LyrUgTu = EffectDef_kpF3wsvz.udFZ2CUi(this.ezDzCv6, null, null, new hkd8VPX(this, ul9uLJUM, j, l, i, UgSSdblux, np1Rp64gK, yluyeVar, null), 3);
            }
        } catch (Throwable th2) {
            th = th2;
            l = valueOf;
        }
        Object obj2 = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj2;
        }
        Np1Rp64gK np1Rp64gK2 = new Np1Rp64gK(f, i3, ((Boolean) qTFpCLH).booleanValue() ? 2000 : 1000);
        rDKpR1(YaX52ei.f6rOkeW);
        this.LyrUgTu = EffectDef_kpF3wsvz.udFZ2CUi(this.ezDzCv6, null, null, new hkd8VPX(this, ul9uLJUM, j, l, i, UgSSdblux, np1Rp64gK2, yluyeVar, null), 3);
    }

    public final ib3rYY v1apS(ib3rYY ib3ryy, float f, float f2, float f3, float f4) {
        u6rhnCywH rj2oTU = rj2oTU(ib3ryy, f, f2, f3, f4);
        String str = rj2oTU.f6rOkeW;
        if (((Boolean) this.HFMOOd6dn.getValue()).booleanValue()) {
            RVPYx rVPYx = this.whjgU;
            BiWD0 biWD0 = rVPYx.ETXmI;
            NVU1I76T nvu1i76t = rVPYx.UgSSdblux;
            String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x");
            List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new AXn6vn2N(null, nvu1i76t.HFMOOd6dn(), f3, null, null, null, 0, null, null, null, null, 2041));
            String str2 = this.f6rOkeW;
            biWD0.UgSSdblux(str2, VqSO4Lt, LjzdkTaiR);
            rVPYx.ETXmI.UgSSdblux(str2, H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y"), Timeline_xc1.LjzdkTaiR(new AXn6vn2N(null, nvu1i76t.HFMOOd6dn(), f4, null, null, null, 0, null, null, null, null, 2041)));
        }
        nccOKIk2y(str, false);
        return ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, BVWVeKmIb.Iae6nVod2(ib3ryy.pCMOplmOO, rj2oTU), null, 383);
    }

    public final void wDcZsq(String str, float f, float f2, utsFAYc utsfayc) {
        Object obj;
        float f3 = f;
        float f4 = f2;
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR == null) {
            return;
        }
        List<u6rhnCywH> list = LjzdkTaiR.pCMOplmOO;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
            if (u6rhncywh.f6rOkeW.equals(str) && u6rhncywh.ezDzCv6 == Djsh1Uwy.FRONT) {
                break;
            }
        }
        u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj;
        if (u6rhncywh2 == null) {
            return;
        }
        if (u6rhncywh2.ul9uLJUM == f3 && u6rhncywh2.l844Z == f4) {
            return;
        }
        if (utsfayc == null || HnToppe.ezDzCv6(utsfayc, f3, f4) >= 0) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (u6rhnCywH u6rhncywh3 : list) {
                if (u6rhncywh3.f6rOkeW.equals(str)) {
                    u6rhncywh3 = u6rhnCywH.f6rOkeW(u6rhncywh3, null, null, null, f3, f4, f, f2, false, null, null, 903);
                }
                arrayList.add(u6rhncywh3);
                f3 = f;
                f4 = f2;
            }
            this.whjgU.l844Z(ib3rYY.f6rOkeW(LjzdkTaiR, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383));
        }
    }

    public final void wG8XtF(int i) {
        DataModel_V5wTnZ v5wTnZ;
        Object obj;
        ib3rYY LjzdkTaiR = LjzdkTaiR();
        List list = LjzdkTaiR != null ? LjzdkTaiR.ADIKda : null;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (list == null) {
            list = isrlw8zyg;
        }
        if (list.size() < 2) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            v5wTnZ = this.O6GpiiET;
            if (!hasNext) {
                i2 = -1;
                break;
            }
            String str = ((q6SFg92) it.next()).f6rOkeW;
            ib3rYY LjzdkTaiR2 = LjzdkTaiR();
            List list2 = LjzdkTaiR2 != null ? LjzdkTaiR2.ADIKda : null;
            if (list2 == null) {
                list2 = isrlw8zyg;
            }
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it2.next();
                    if (((q6SFg92) obj).f6rOkeW.equals((String) v5wTnZ.getValue())) {
                        break;
                    }
                }
            }
            q6SFg92 q6sfg92 = (q6SFg92) obj;
            if (q6sfg92 == null) {
                q6sfg92 = (q6SFg92) BVWVeKmIb.Jtx7w0m(list2);
            }
            if (str.equals(q6sfg92 != null ? q6sfg92.f6rOkeW : null)) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = i2 >= 0 ? i2 : 0;
        int size = list.size();
        int i4 = (i3 + i) % size;
        v5wTnZ.setValue(((q6SFg92) list.get(i4 + (size & (((i4 ^ size) & ((-i4) | i4)) >> 31)))).f6rOkeW);
    }

    public final boolean yzolvGg() {
        return ((Boolean) this.wZgCypW.getValue()).booleanValue();
    }
}
