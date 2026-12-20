package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class GLRender_co48WC {
    public final HashMap AAWjF6fH;
    public final LinkedHashMap ADIKda;
    public final HashSet ETXmI;
    public final xPgZWIjS HFMOOd6dn;
    public long K9OlLG;
    public int LyrUgTu;
    public final Set O6GpiiET;
    public final HashMap QVd7WzeM;
    public final tw5kSC8X UgSSdblux;
    public int VqSO4Lt;
    public final gRCyGQy ezDzCv6;
    public final GLRender_iAknp f6rOkeW;
    public final GLRender_lntaN l844Z;
    public final GLRender_Yh9SB1 pCMOplmOO;
    public final ArrayList qLct9R1Ik;
    public final DAfRLw rGxYDgGQl;
    public boolean rj2oTU;
    public final GLRender_GX4rmNf ul9uLJUM;
    public long wZgCypW;
    public final xuhRWx0Hg whjgU;
    public long yzolvGg;

    public GLRender_co48WC(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, gRCyGQy grcygqy, GLRender_GX4rmNf gX4rmNf, GLRender_lntaN lntan, tw5kSC8X tw5ksc8x, xPgZWIjS xpgzwijs, GLRender_Yh9SB1 yh9SB1) {
        iaknp.getClass();
        this.f6rOkeW = iaknp;
        this.whjgU = xuhrwx0hg;
        this.ezDzCv6 = grcygqy;
        this.ul9uLJUM = gX4rmNf;
        this.l844Z = lntan;
        this.UgSSdblux = tw5ksc8x;
        this.HFMOOd6dn = xpgzwijs;
        this.pCMOplmOO = yh9SB1;
        this.ADIKda = new LinkedHashMap(8, 0.75f, true);
        this.AAWjF6fH = new HashMap();
        this.QVd7WzeM = new HashMap();
        this.ETXmI = new HashSet();
        this.LyrUgTu = Integer.MIN_VALUE;
        this.qLct9R1Ik = new ArrayList();
        this.rGxYDgGQl = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new G6YF8r(3, this));
        this.O6GpiiET = MediaCodec_L8WylxF6.v1apS("time_displacement", "feedback", "feedback_bubble", "blur_mocurves", "dissolve_pixelmosh", "holomatrix");
    }

    public static String AAWjF6fH(kcU0z kcu0z, int i, long j, int i2, int i3) {
        Integer num = kcu0z.l844Z;
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        String str = kcu0z.ul9uLJUM;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("#");
        sb.append(i);
        sb.append("#");
        sb.append(j);
        sb.append("#");
        sb.append(intValue);
        return x81uH1X.pCMOplmOO(i2, i3, "#", "x", sb);
    }

    public static final void K9OlLG(GLRender_MQETX mqetx, GLRender_co48WC co48wc, String str, float f) {
        int f6rOkeW = mqetx.f6rOkeW(str);
        Integer valueOf = Integer.valueOf(f6rOkeW);
        if (f6rOkeW < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            co48wc.f6rOkeW.getClass();
            GLES20.glUniform1f(intValue, f);
        }
    }

    public static GLRender_MQETX UgSSdblux(GLRender_co48WC co48wc, String str, Rq51cP rq51cP) {
        return co48wc.ezDzCv6.f6rOkeW(str, 0, rq51cP, "", new nPYtsYGf(10));
    }

    public static void ezDzCv6(GLRender_co48WC co48wc, GLRender_MQETX mqetx, ObpsH obpsH, Xke4AdRM xke4AdRM, int i, int i2, int i3, int i4, int i5, float[] fArr, int i6) {
        GLRender_lntaN.LyrUgTu(co48wc.l844Z, mqetx, obpsH, xke4AdRM, i, i2, i3, i4, i5, fArr, 0, i6, 0, 0, 0, null, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, "", 0, false, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, 0, null, false, -67108864, 15);
    }

    public static final boolean f6rOkeW(GLRender_co48WC co48wc, String str, long j, int i, int i2, int i3) {
        Object next;
        long j2;
        KpS0MsVHD kpS0MsVHD;
        Iterator it;
        HashMap hashMap = co48wc.AAWjF6fH;
        co48wc.VqSO4Lt();
        long j3 = i2 * i3 * 4;
        DAfRLw dAfRLw = co48wc.rGxYDgGQl;
        if (j3 <= ((Number) dAfRLw.getValue()).longValue()) {
            Object obj = hashMap.get(str);
            if (obj == null) {
                obj = new dUQeM8MP(i2, i3);
                hashMap.put(str, obj);
            }
            dUQeM8MP duqem8mp = (dUQeM8MP) obj;
            WorkMgr_kKz4q kkz4q = duqem8mp.ezDzCv6;
            duqem8mp.ul9uLJUM = co48wc.wZgCypW;
            HashMap hashMap2 = (HashMap) kkz4q.QVd7WzeM;
            ArrayList arrayList = (ArrayList) kkz4q.AAWjF6fH;
            if (!hashMap2.containsKey(Long.valueOf(j))) {
                while (co48wc.yzolvGg + j3 > ((Number) dAfRLw.getValue()).longValue()) {
                    Set entrySet = hashMap.entrySet();
                    entrySet.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = entrySet.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        Map.Entry entry = (Map.Entry) next2;
                        if (entry.getValue() != duqem8mp) {
                            it = it2;
                            if (((dUQeM8MP) entry.getValue()).ul9uLJUM < co48wc.wZgCypW) {
                                arrayList2.add(next2);
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                    Iterator it3 = arrayList2.iterator();
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (it3.hasNext()) {
                            long j4 = ((dUQeM8MP) ((Map.Entry) next).getValue()).ul9uLJUM;
                            while (true) {
                                Object next3 = it3.next();
                                j2 = j3;
                                long j5 = ((dUQeM8MP) ((Map.Entry) next3).getValue()).ul9uLJUM;
                                if (j4 > j5) {
                                    j4 = j5;
                                    next = next3;
                                }
                                if (!it3.hasNext()) {
                                    break;
                                }
                                j3 = j2;
                            }
                        } else {
                            j2 = j3;
                        }
                    } else {
                        j2 = j3;
                        next = null;
                    }
                    Map.Entry entry2 = (Map.Entry) next;
                    if (entry2 != null) {
                        Object key = entry2.getKey();
                        key.getClass();
                        co48wc.l844Z((String) key);
                    } else {
                        if (arrayList.isEmpty()) {
                            kpS0MsVHD = null;
                        } else {
                            Object obj2 = arrayList.get(0);
                            obj2.getClass();
                            long longValue = ((Number) obj2).longValue();
                            kpS0MsVHD = new KpS0MsVHD(longValue, P70L5.EdgpIq(Long.valueOf(longValue), hashMap2));
                        }
                        if (kpS0MsVHD != null) {
                            long j6 = kpS0MsVHD.ADIKda;
                            if (j6 <= j) {
                                co48wc.ul9uLJUM(duqem8mp, j6);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            hashMap.remove(str);
                            return false;
                        }
                    }
                    j3 = j2;
                }
                long j7 = j3;
                if (hashMap2.put(Long.valueOf(j), Integer.valueOf(i)) == null) {
                    int vnhhF08tq = oq9Xze3p.vnhhF08tq(arrayList, Long.valueOf(j));
                    if (vnhhF08tq < 0) {
                        vnhhF08tq = (-vnhhF08tq) - 1;
                    }
                    arrayList.add(vnhhF08tq, Long.valueOf(j));
                }
                co48wc.yzolvGg += j7;
                co48wc.ETXmI.add(Integer.valueOf(i));
                return true;
            }
        }
        return false;
    }

    public static final long wZgCypW(long j, kcU0z kcu0z, int i, long j2) {
        if (j2 == j) {
            return kcu0z.f6rOkeW;
        }
        double d = j2 * 1000.0d;
        if (i < 1) {
            i = 1;
        }
        return (long) Math.floor((d / i) + 0.5d);
    }

    public final long ADIKda(long j) {
        return (long) Math.floor((((Math.round((j * UI_r6) / 1000.0d) + 1) * 1000.0d) / (EffectDef_p54LN8d.Nz1TwXGk(this.whjgU.f6rOkeW.ezDzCv6, 1, 240) >= 1 ? UI_r6 : 1)) + 0.5d);
    }

    public final void ETXmI() {
        LinkedHashMap linkedHashMap = this.ADIKda;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        int size = linkedHashMap.size();
        Collection values = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MZM32) it.next()).f6rOkeW));
        }
        this.ul9uLJUM.whjgU(size, BVWVeKmIb.VlVBNV4cW(arrayList));
        linkedHashMap.clear();
    }

    public final void HFMOOd6dn(String str, int i, int i2, int i3, boolean Ads_z) {
        xuhRWx0Hg xuhrwx0hg;
        GLRender_GX4rmNf gX4rmNf;
        LinkedHashMap linkedHashMap = this.ADIKda;
        Set entrySet = linkedHashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = entrySet.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            xuhrwx0hg = this.whjgU;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (((MZM32) entry.getValue()).whjgU != xuhrwx0hg.IexGxNR || EffectDef_kpF3wsvz.efpUr(entry.getKey(), str)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            gX4rmNf = this.ul9uLJUM;
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            Map.Entry entry2 = (Map.Entry) obj;
            gX4rmNf.whjgU(1, new int[]{((MZM32) entry2.getValue()).f6rOkeW});
            linkedHashMap.remove(entry2.getKey());
        }
        if (Ads_z) {
            int pCMOplmOO = gX4rmNf.pCMOplmOO(i2, i3, null, "posterize");
            if (pCMOplmOO != 0) {
                this.l844Z.pCMOplmOO(i, pCMOplmOO, i2, i3);
            }
            i = pCMOplmOO;
        }
        if (i == 0) {
            return;
        }
        linkedHashMap.put(str, new MZM32(i, xuhrwx0hg.IexGxNR));
        while (linkedHashMap.size() > 4) {
            Map.Entry entry3 = (Map.Entry) BVWVeKmIb.vMWSEP5G(linkedHashMap.entrySet());
            gX4rmNf.whjgU(1, new int[]{((MZM32) entry3.getValue()).f6rOkeW});
            linkedHashMap.remove(entry3.getKey());
        }
    }

    public final void LyrUgTu() {
        ArrayList arrayList = this.qLct9R1Ik;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Integer.valueOf(((int[]) obj)[0]));
        }
        this.ul9uLJUM.whjgU(size, BVWVeKmIb.VlVBNV4cW(arrayList2));
        arrayList.clear();
    }

    public final void QVd7WzeM(int i, int i2, int i3) {
        if (i == 0) {
            return;
        }
        this.K9OlLG = this.wZgCypW;
        ArrayList arrayList = this.qLct9R1Ik;
        if (arrayList.size() < 4) {
            arrayList.add(new int[]{i, i2, i3});
        } else {
            this.ul9uLJUM.whjgU(1, new int[]{i});
        }
    }

    public final void VqSO4Lt() {
        int i = this.LyrUgTu;
        xuhRWx0Hg xuhrwx0hg = this.whjgU;
        if (i == xuhrwx0hg.IexGxNR) {
            return;
        }
        yzolvGg();
        this.LyrUgTu = xuhrwx0hg.IexGxNR;
    }

    public final void l844Z(String str) {
        dUQeM8MP duqem8mp = (dUQeM8MP) this.AAWjF6fH.remove(str);
        if (duqem8mp == null) {
            return;
        }
        WorkMgr_kKz4q kkz4q = duqem8mp.ezDzCv6;
        ArrayList arrayList = (ArrayList) kkz4q.AAWjF6fH;
        ArrayList arrayList2 = (ArrayList) kkz4q.AAWjF6fH;
        if (!arrayList.isEmpty()) {
            this.ul9uLJUM.whjgU(arrayList2.size(), BVWVeKmIb.VlVBNV4cW(kkz4q.ETXmI()));
            Set veVFw0SX = BVWVeKmIb.veVFw0SX(kkz4q.ETXmI());
            HashSet hashSet = this.ETXmI;
            hashSet.getClass();
            hashSet.removeAll(kD6XDyk.oi1me3gJ(veVFw0SX));
        }
        this.yzolvGg -= ((duqem8mp.f6rOkeW * duqem8mp.whjgU) * 4) * arrayList2.size();
    }

    public final int pCMOplmOO(String str) {
        MZM32 mzm32;
        if (str == null || (mzm32 = (MZM32) this.ADIKda.get(str)) == null || mzm32.whjgU != this.whjgU.IexGxNR) {
            return 0;
        }
        return mzm32.f6rOkeW;
    }

    public final int qLct9R1Ik(int i, int i2) {
        this.K9OlLG = this.wZgCypW;
        ArrayList arrayList = this.qLct9R1Ik;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i3 = -1;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (iArr[1] == i && iArr[2] == i2) {
                break;
            }
            i3++;
        }
        return i3 >= 0 ? ((int[]) arrayList.remove(i3))[0] : this.ul9uLJUM.pCMOplmOO(i, i2, null, "temporal");
    }

    public final void ul9uLJUM(dUQeM8MP duqem8mp, long j) {
        int i = duqem8mp.whjgU;
        int i2 = duqem8mp.f6rOkeW;
        WorkMgr_kKz4q kkz4q = duqem8mp.ezDzCv6;
        Object remove = ((HashMap) kkz4q.QVd7WzeM).remove(Long.valueOf(j));
        if (remove == null) {
            remove = null;
        } else {
            ArrayList arrayList = (ArrayList) kkz4q.AAWjF6fH;
            arrayList.remove(oq9Xze3p.vnhhF08tq(arrayList, Long.valueOf(j)));
        }
        Integer num = (Integer) remove;
        if (num != null) {
            int intValue = num.intValue();
            this.yzolvGg -= (i2 * i) * 4;
            this.ETXmI.remove(num);
            QVd7WzeM(intValue, i2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x064d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x05d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(long j, int i, int i2, int i3, boolean Ads_z) {
        float f;
        int i4;
        int[] iArr;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        float f2;
        char c;
        kcU0z kcu0z;
        Map map;
        Throwable th;
        boolean Ads_z4;
        int i7;
        int Ads_i8;
        char c2;
        char c3;
        Map map2;
        char c4;
        char c5;
        xuhRWx0Hg xuhrwx0hg;
        char UI_c6;
        char c7;
        char c8;
        char Ads_c9;
        xuhRWx0Hg xuhrwx0hg2 = this.whjgU;
        kcU0z kcu0z2 = xuhrwx0hg2.j8bBm6Bc;
        if (kcu0z2 == null) {
            return 0;
        }
        if (xuhrwx0hg2.Nz1TwXGk >= 3) {
            this.pCMOplmOO.jFnKp(null, "temporal depth");
            return 0;
        }
        int[] iArr2 = new int[1];
        this.f6rOkeW.getClass();
        GLES20.glGetIntegerv(36006, iArr2, 0);
        int[] iArr3 = new int[4];
        this.f6rOkeW.getClass();
        GLES20.glGetIntegerv(2978, iArr3, 0);
        xuhRWx0Hg xuhrwx0hg3 = this.whjgU;
        int[] iArr4 = {xuhrwx0hg3.YjE2wtb2, xuhrwx0hg3.wDcZsq, xuhrwx0hg3.JDp16, xuhrwx0hg3.wG8XtF, xuhrwx0hg3.rDKpR1, xuhrwx0hg3.lfEweIeJ};
        GLRender_lntaN lntan = this.l844Z;
        HashMap hashMap = lntan.rj2oTU;
        HashMap hashMap2 = lntan.rGxYDgGQl;
        HashSet hashSet = lntan.O6GpiiET;
        int UI_i9 = lntan.v1apS;
        ixiNe ixine = xuhrwx0hg3.whjgU;
        qZUxm6b qzuxm6b = xuhrwx0hg3.l844Z;
        int i10 = xuhrwx0hg3.u7AVZt5;
        z47OdpLL4 z47odpll4 = xuhrwx0hg3.WfEYtijf;
        float f3 = lntan.yzolvGg;
        float f4 = lntan.K9OlLG;
        boolean z5 = lntan.LyrUgTu;
        int i11 = xuhrwx0hg3.UgSSdblux;
        int i12 = xuhrwx0hg3.HFMOOd6dn;
        Map map3 = xuhrwx0hg3.rj2oTU;
        xuhRWx0Hg xuhrwx0hg4 = this.whjgU;
        boolean z6 = xuhrwx0hg4.EdgpIq;
        boolean z7 = xuhrwx0hg4.LjzdkTaiR;
        this.f6rOkeW.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        int qLct9R1Ik = qLct9R1Ik(i2, i3);
        int[] iArr5 = new int[1];
        GLES20.glGenFramebuffers(1, iArr5, 0);
        xuhRWx0Hg xuhrwx0hg5 = this.whjgU;
        xuhrwx0hg5.YjE2wtb2 = 0;
        xuhrwx0hg5.wDcZsq = 0;
        xuhrwx0hg5.JDp16 = 0;
        xuhrwx0hg5.wG8XtF = 0;
        xuhrwx0hg5.rDKpR1 = 0;
        xuhrwx0hg5.lfEweIeJ = 0;
        this.l844Z.rj2oTU = new HashMap();
        this.l844Z.rGxYDgGQl = new HashMap();
        HashSet hashSet2 = new HashSet();
        GLRender_lntaN lntan2 = this.l844Z;
        lntan2.O6GpiiET = hashSet2;
        lntan2.v1apS = 0;
        xuhRWx0Hg xuhrwx0hg6 = this.whjgU;
        xuhrwx0hg6.Nz1TwXGk++;
        xuhrwx0hg6.LjzdkTaiR = false;
        this.rj2oTU = false;
        long j2 = kcu0z2.whjgU;
        long j3 = kcu0z2.ezDzCv6;
        String str = kcu0z2.ul9uLJUM;
        int i13 = kcu0z2.pCMOplmOO;
        HZG6iE9 hZG6iE9 = kcu0z2.ADIKda;
        str.getClass();
        hZG6iE9.getClass();
        this.whjgU.j8bBm6Bc = new kcU0z(j, j2, j3, str, null, null, null, i13, hZG6iE9);
        this.f6rOkeW.getClass();
        try {
            c = 5;
            try {
                GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr5[0]);
                GLRender_iAknp.wZgCypW(this.f6rOkeW, qLct9R1Ik);
            } catch (Throwable th2) {
                th = th2;
                f = f3;
                i4 = qLct9R1Ik;
                iArr = iArr5;
                z2 = z5;
                i5 = i11;
                i6 = i12;
                z3 = z6;
                f2 = f4;
            }
            try {
                this.f6rOkeW.getClass();
                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                    try {
                        this.pCMOplmOO.jFnKp(null, "temporal target");
                        xuhRWx0Hg xuhrwx0hg7 = this.whjgU;
                        int i14 = xuhrwx0hg7.YjE2wtb2;
                        if (i14 != 0) {
                            this.ul9uLJUM.whjgU(3, new int[]{i14, xuhrwx0hg7.wDcZsq, xuhrwx0hg7.JDp16});
                        }
                        int i15 = this.whjgU.wG8XtF;
                        if (i15 != 0) {
                            c4 = 1;
                            c5 = 0;
                            GLES20.glDeleteFramebuffers(1, new int[]{i15}, 0);
                        } else {
                            c4 = 1;
                            c5 = 0;
                        }
                        this.l844Z.HyZdy();
                        this.l844Z.DeqBrqJkz();
                        int i16 = iArr4[c5];
                        xuhRWx0Hg xuhrwx0hg8 = this.whjgU;
                        xuhrwx0hg8.YjE2wtb2 = i16;
                        xuhrwx0hg8.wDcZsq = iArr4[c4];
                        xuhrwx0hg8.JDp16 = iArr4[2];
                        xuhrwx0hg8.wG8XtF = iArr4[3];
                        xuhrwx0hg8.rDKpR1 = iArr4[4];
                        xuhrwx0hg8.lfEweIeJ = iArr4[5];
                        GLRender_lntaN lntan3 = this.l844Z;
                        hashMap.getClass();
                        lntan3.rj2oTU = hashMap;
                        GLRender_lntaN lntan4 = this.l844Z;
                        hashMap2.getClass();
                        lntan4.rGxYDgGQl = hashMap2;
                        GLRender_lntaN lntan5 = this.l844Z;
                        hashSet.getClass();
                        lntan5.O6GpiiET = hashSet;
                        this.l844Z.v1apS = UI_i9;
                        this.whjgU.qLct9R1Ik(ixine);
                        xuhRWx0Hg xuhrwx0hg9 = this.whjgU;
                        xuhrwx0hg9.l844Z = qzuxm6b;
                        xuhrwx0hg9.u7AVZt5 = i10;
                        xuhrwx0hg9.WfEYtijf = z47odpll4;
                        GLRender_lntaN lntan6 = this.l844Z;
                        lntan6.yzolvGg = f3;
                        lntan6.K9OlLG = f4;
                        xuhrwx0hg9.UgSSdblux = i11;
                        xuhrwx0hg9.HFMOOd6dn = i12;
                        xuhrwx0hg9.rj2oTU(map3);
                        this.l844Z.LyrUgTu = z5;
                        xuhRWx0Hg xuhrwx0hg10 = this.whjgU;
                        xuhrwx0hg10.EdgpIq = z6;
                        xuhrwx0hg10.Nz1TwXGk--;
                        xuhrwx0hg10.j8bBm6Bc = kcu0z2;
                        xuhrwx0hg10.LjzdkTaiR = xuhrwx0hg10.LjzdkTaiR || z7;
                        GLES20.glDeleteFramebuffers(1, iArr5, 0);
                        if (qLct9R1Ik != 0) {
                            this.ul9uLJUM.whjgU(1, new int[]{qLct9R1Ik});
                        }
                        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                        GLRender_iAknp iaknp = this.f6rOkeW;
                        int i17 = iArr3[0];
                        int i18 = iArr3[1];
                        int i19 = iArr3[2];
                        int i20 = iArr3[3];
                        iaknp.getClass();
                        GLES20.glViewport(i17, i18, i19, i20);
                        this.f6rOkeW.getClass();
                        if (glIsEnabled) {
                            GLES20.glEnable(3089);
                        } else {
                            GLES20.glDisable(3089);
                        }
                        this.f6rOkeW.getClass();
                        GLES20.glEnable(3042);
                        this.f6rOkeW.getClass();
                        GLES20.glBlendFunc(1, 771);
                        this.f6rOkeW.f6rOkeW(0);
                        this.f6rOkeW.getClass();
                        return 0;
                    } catch (Throwable th3) {
                        i5 = i11;
                        map2 = map3;
                        f2 = f4;
                        f = f3;
                        th = th3;
                        iArr = iArr5;
                        z3 = z6;
                        Ads_z4 = false;
                        i4 = qLct9R1Ik;
                        i6 = i12;
                        z2 = z5;
                        kcu0z = kcu0z2;
                    }
                } else {
                    i5 = i11;
                    map2 = map3;
                    try {
                        try {
                            this.f6rOkeW.getClass();
                        } catch (Throwable th4) {
                            th = th4;
                            f2 = f4;
                            f = f3;
                            iArr = iArr5;
                            i4 = qLct9R1Ik;
                            i6 = i12;
                            z3 = z6;
                            z2 = z5;
                        }
                        try {
                            GLES20.glViewport(0, 0, i2, i3);
                            try {
                                try {
                                    this.f6rOkeW.getClass();
                                    GLES20.glDisable(3089);
                                    this.f6rOkeW.getClass();
                                    GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    this.f6rOkeW.getClass();
                                    GLES20.glClear(16384);
                                    this.f6rOkeW.getClass();
                                    GLES20.glEnable(3042);
                                    try {
                                        this.f6rOkeW.getClass();
                                        try {
                                            GLES20.glBlendFunc(1, 771);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            f = f3;
                                            iArr = iArr5;
                                            z2 = z5;
                                            i5 = i5;
                                            f2 = f4;
                                            z3 = z6;
                                            kcu0z = kcu0z2;
                                            i4 = qLct9R1Ik;
                                            i6 = i12;
                                            map = map2;
                                            th = th;
                                            Ads_z4 = true;
                                            xuhRWx0Hg xuhrwx0hg11 = this.whjgU;
                                            boolean z8 = z2;
                                            i7 = xuhrwx0hg11.YjE2wtb2;
                                            Map map4 = map;
                                            if (i7 != 0) {
                                            }
                                            Ads_i8 = this.whjgU.wG8XtF;
                                            if (Ads_i8 == 0) {
                                            }
                                            this.l844Z.HyZdy();
                                            this.l844Z.DeqBrqJkz();
                                            int DataModel_i21 = iArr4[c3];
                                            xuhRWx0Hg xuhrwx0hg12 = this.whjgU;
                                            xuhrwx0hg12.YjE2wtb2 = DataModel_i21;
                                            xuhrwx0hg12.wDcZsq = iArr4[c2];
                                            xuhrwx0hg12.JDp16 = iArr4[2];
                                            xuhrwx0hg12.wG8XtF = iArr4[3];
                                            xuhrwx0hg12.rDKpR1 = iArr4[4];
                                            xuhrwx0hg12.lfEweIeJ = iArr4[c];
                                            GLRender_lntaN lntan7 = this.l844Z;
                                            hashMap.getClass();
                                            lntan7.rj2oTU = hashMap;
                                            GLRender_lntaN lntan8 = this.l844Z;
                                            hashMap2.getClass();
                                            lntan8.rGxYDgGQl = hashMap2;
                                            GLRender_lntaN lntan9 = this.l844Z;
                                            hashSet.getClass();
                                            lntan9.O6GpiiET = hashSet;
                                            this.l844Z.v1apS = UI_i9;
                                            this.whjgU.qLct9R1Ik(ixine);
                                            xuhRWx0Hg xuhrwx0hg13 = this.whjgU;
                                            xuhrwx0hg13.l844Z = qzuxm6b;
                                            xuhrwx0hg13.u7AVZt5 = i10;
                                            xuhrwx0hg13.WfEYtijf = z47odpll4;
                                            GLRender_lntaN lntan10 = this.l844Z;
                                            lntan10.yzolvGg = f;
                                            lntan10.K9OlLG = f2;
                                            xuhrwx0hg13.UgSSdblux = i5;
                                            xuhrwx0hg13.HFMOOd6dn = i6;
                                            xuhrwx0hg13.rj2oTU(map4);
                                            this.l844Z.LyrUgTu = z8;
                                            xuhRWx0Hg xuhrwx0hg14 = this.whjgU;
                                            xuhrwx0hg14.EdgpIq = z3;
                                            xuhrwx0hg14.Nz1TwXGk--;
                                            xuhrwx0hg14.j8bBm6Bc = kcu0z;
                                            xuhrwx0hg14.LjzdkTaiR = !xuhrwx0hg14.LjzdkTaiR || z7;
                                            GLES20.glDeleteFramebuffers(1, iArr, 0);
                                            if (Ads_z4) {
                                            }
                                            GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                                            GLRender_iAknp iaknp2 = this.f6rOkeW;
                                            int i22 = iArr3[0];
                                            int i23 = iArr3[1];
                                            int i24 = iArr3[2];
                                            int i25 = iArr3[3];
                                            iaknp2.getClass();
                                            GLES20.glViewport(i22, i23, i24, i25);
                                            this.f6rOkeW.getClass();
                                            if (glIsEnabled) {
                                            }
                                            this.f6rOkeW.getClass();
                                            GLES20.glEnable(3042);
                                            this.f6rOkeW.getClass();
                                            GLES20.glBlendFunc(1, 771);
                                            this.f6rOkeW.f6rOkeW(0);
                                            this.f6rOkeW.getClass();
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        f = f3;
                                    }
                                    try {
                                        xuhrwx0hg = this.whjgU;
                                        xuhrwx0hg.UgSSdblux = i2;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        iArr = iArr5;
                                        z2 = z5;
                                        i5 = i5;
                                        f = f3;
                                        f2 = f4;
                                        z3 = z6;
                                        kcu0z = kcu0z2;
                                        i4 = qLct9R1Ik;
                                        i6 = i12;
                                        map = map2;
                                        th = th;
                                        Ads_z4 = true;
                                        xuhRWx0Hg xuhrwx0hg112 = this.whjgU;
                                        boolean z82 = z2;
                                        i7 = xuhrwx0hg112.YjE2wtb2;
                                        Map map42 = map;
                                        if (i7 != 0) {
                                        }
                                        Ads_i8 = this.whjgU.wG8XtF;
                                        if (Ads_i8 == 0) {
                                        }
                                        this.l844Z.HyZdy();
                                        this.l844Z.DeqBrqJkz();
                                        int i212 = iArr4[c3];
                                        xuhRWx0Hg xuhrwx0hg122 = this.whjgU;
                                        xuhrwx0hg122.YjE2wtb2 = i212;
                                        xuhrwx0hg122.wDcZsq = iArr4[c2];
                                        xuhrwx0hg122.JDp16 = iArr4[2];
                                        xuhrwx0hg122.wG8XtF = iArr4[3];
                                        xuhrwx0hg122.rDKpR1 = iArr4[4];
                                        xuhrwx0hg122.lfEweIeJ = iArr4[c];
                                        GLRender_lntaN lntan72 = this.l844Z;
                                        hashMap.getClass();
                                        lntan72.rj2oTU = hashMap;
                                        GLRender_lntaN lntan82 = this.l844Z;
                                        hashMap2.getClass();
                                        lntan82.rGxYDgGQl = hashMap2;
                                        GLRender_lntaN lntan92 = this.l844Z;
                                        hashSet.getClass();
                                        lntan92.O6GpiiET = hashSet;
                                        this.l844Z.v1apS = UI_i9;
                                        this.whjgU.qLct9R1Ik(ixine);
                                        xuhRWx0Hg xuhrwx0hg132 = this.whjgU;
                                        xuhrwx0hg132.l844Z = qzuxm6b;
                                        xuhrwx0hg132.u7AVZt5 = i10;
                                        xuhrwx0hg132.WfEYtijf = z47odpll4;
                                        GLRender_lntaN lntan102 = this.l844Z;
                                        lntan102.yzolvGg = f;
                                        lntan102.K9OlLG = f2;
                                        xuhrwx0hg132.UgSSdblux = i5;
                                        xuhrwx0hg132.HFMOOd6dn = i6;
                                        xuhrwx0hg132.rj2oTU(map42);
                                        this.l844Z.LyrUgTu = z82;
                                        xuhRWx0Hg xuhrwx0hg142 = this.whjgU;
                                        xuhrwx0hg142.EdgpIq = z3;
                                        xuhrwx0hg142.Nz1TwXGk--;
                                        xuhrwx0hg142.j8bBm6Bc = kcu0z;
                                        xuhrwx0hg142.LjzdkTaiR = !xuhrwx0hg142.LjzdkTaiR || z7;
                                        GLES20.glDeleteFramebuffers(1, iArr, 0);
                                        if (Ads_z4) {
                                        }
                                        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                                        GLRender_iAknp iaknp22 = this.f6rOkeW;
                                        int i222 = iArr3[0];
                                        int i232 = iArr3[1];
                                        int i242 = iArr3[2];
                                        int i252 = iArr3[3];
                                        iaknp22.getClass();
                                        GLES20.glViewport(i222, i232, i242, i252);
                                        this.f6rOkeW.getClass();
                                        if (glIsEnabled) {
                                        }
                                        this.f6rOkeW.getClass();
                                        GLES20.glEnable(3042);
                                        this.f6rOkeW.getClass();
                                        GLES20.glBlendFunc(1, 771);
                                        this.f6rOkeW.f6rOkeW(0);
                                        this.f6rOkeW.getClass();
                                        throw th;
                                    }
                                    try {
                                        xuhrwx0hg.HFMOOd6dn = i3;
                                        xuhrwx0hg.u7AVZt5 = qLct9R1Ik;
                                        xuhrwx0hg.rj2oTU = LQieKsISC.ADIKda;
                                        if (j >= kcu0z2.whjgU) {
                                            try {
                                                if (j < kcu0z2.ezDzCv6) {
                                                    kcu0z2.ADIKda.invoke(Long.valueOf(j), Integer.valueOf(i));
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                iArr = iArr5;
                                                z2 = z5;
                                                i5 = i5;
                                                f = f3;
                                                f2 = f4;
                                                z3 = z6;
                                                Ads_z4 = true;
                                                kcu0z = kcu0z2;
                                                i4 = qLct9R1Ik;
                                                i6 = i12;
                                            }
                                        }
                                        xuhRWx0Hg xuhrwx0hg15 = this.whjgU;
                                        boolean z9 = xuhrwx0hg15.LjzdkTaiR;
                                        this.rj2oTU = !z9;
                                        if (!Ads_z || !z9) {
                                            int i26 = xuhrwx0hg15.YjE2wtb2;
                                            if (i26 != 0) {
                                                this.ul9uLJUM.whjgU(3, new int[]{i26, xuhrwx0hg15.wDcZsq, xuhrwx0hg15.JDp16});
                                            }
                                            int i27 = this.whjgU.wG8XtF;
                                            if (i27 != 0) {
                                                UI_c6 = 1;
                                                c7 = 0;
                                                GLES20.glDeleteFramebuffers(1, new int[]{i27}, 0);
                                            } else {
                                                UI_c6 = 1;
                                                c7 = 0;
                                            }
                                            this.l844Z.HyZdy();
                                            this.l844Z.DeqBrqJkz();
                                            int i28 = iArr4[c7];
                                            xuhRWx0Hg xuhrwx0hg16 = this.whjgU;
                                            xuhrwx0hg16.YjE2wtb2 = i28;
                                            xuhrwx0hg16.wDcZsq = iArr4[UI_c6];
                                            xuhrwx0hg16.JDp16 = iArr4[2];
                                            xuhrwx0hg16.wG8XtF = iArr4[3];
                                            xuhrwx0hg16.rDKpR1 = iArr4[4];
                                            xuhrwx0hg16.lfEweIeJ = iArr4[5];
                                            GLRender_lntaN lntan11 = this.l844Z;
                                            hashMap.getClass();
                                            lntan11.rj2oTU = hashMap;
                                            GLRender_lntaN lntan12 = this.l844Z;
                                            hashMap2.getClass();
                                            lntan12.rGxYDgGQl = hashMap2;
                                            GLRender_lntaN lntan13 = this.l844Z;
                                            hashSet.getClass();
                                            lntan13.O6GpiiET = hashSet;
                                            this.l844Z.v1apS = UI_i9;
                                            this.whjgU.qLct9R1Ik(ixine);
                                            xuhRWx0Hg xuhrwx0hg17 = this.whjgU;
                                            xuhrwx0hg17.l844Z = qzuxm6b;
                                            xuhrwx0hg17.u7AVZt5 = i10;
                                            xuhrwx0hg17.WfEYtijf = z47odpll4;
                                            GLRender_lntaN lntan14 = this.l844Z;
                                            lntan14.yzolvGg = f3;
                                            lntan14.K9OlLG = f4;
                                            xuhrwx0hg17.UgSSdblux = i5;
                                            xuhrwx0hg17.HFMOOd6dn = i12;
                                            xuhrwx0hg17.rj2oTU(map2);
                                            this.l844Z.LyrUgTu = z5;
                                            xuhRWx0Hg xuhrwx0hg18 = this.whjgU;
                                            xuhrwx0hg18.EdgpIq = z6;
                                            xuhrwx0hg18.Nz1TwXGk--;
                                            xuhrwx0hg18.j8bBm6Bc = kcu0z2;
                                            xuhrwx0hg18.LjzdkTaiR = xuhrwx0hg18.LjzdkTaiR || z7;
                                            GLES20.glDeleteFramebuffers(1, iArr5, 0);
                                            GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                                            GLRender_iAknp iaknp3 = this.f6rOkeW;
                                            int i29 = iArr3[0];
                                            int i30 = iArr3[1];
                                            int i31 = iArr3[2];
                                            int i32 = iArr3[3];
                                            iaknp3.getClass();
                                            GLES20.glViewport(i29, i30, i31, i32);
                                            this.f6rOkeW.getClass();
                                            if (glIsEnabled) {
                                                GLES20.glEnable(3089);
                                            } else {
                                                GLES20.glDisable(3089);
                                            }
                                            this.f6rOkeW.getClass();
                                            GLES20.glEnable(3042);
                                            this.f6rOkeW.getClass();
                                            GLES20.glBlendFunc(1, 771);
                                            this.f6rOkeW.f6rOkeW(0);
                                            this.f6rOkeW.getClass();
                                            return qLct9R1Ik;
                                        }
                                        int i33 = xuhrwx0hg15.YjE2wtb2;
                                        if (i33 != 0) {
                                            this.ul9uLJUM.whjgU(3, new int[]{i33, xuhrwx0hg15.wDcZsq, xuhrwx0hg15.JDp16});
                                        }
                                        int i34 = this.whjgU.wG8XtF;
                                        if (i34 != 0) {
                                            c8 = 1;
                                            Ads_c9 = 0;
                                            GLES20.glDeleteFramebuffers(1, new int[]{i34}, 0);
                                        } else {
                                            c8 = 1;
                                            Ads_c9 = 0;
                                        }
                                        this.l844Z.HyZdy();
                                        this.l844Z.DeqBrqJkz();
                                        int i35 = iArr4[Ads_c9];
                                        xuhRWx0Hg xuhrwx0hg19 = this.whjgU;
                                        xuhrwx0hg19.YjE2wtb2 = i35;
                                        xuhrwx0hg19.wDcZsq = iArr4[c8];
                                        xuhrwx0hg19.JDp16 = iArr4[2];
                                        xuhrwx0hg19.wG8XtF = iArr4[3];
                                        xuhrwx0hg19.rDKpR1 = iArr4[4];
                                        xuhrwx0hg19.lfEweIeJ = iArr4[5];
                                        GLRender_lntaN lntan15 = this.l844Z;
                                        hashMap.getClass();
                                        lntan15.rj2oTU = hashMap;
                                        GLRender_lntaN lntan16 = this.l844Z;
                                        hashMap2.getClass();
                                        lntan16.rGxYDgGQl = hashMap2;
                                        GLRender_lntaN lntan17 = this.l844Z;
                                        hashSet.getClass();
                                        lntan17.O6GpiiET = hashSet;
                                        this.l844Z.v1apS = UI_i9;
                                        this.whjgU.qLct9R1Ik(ixine);
                                        xuhRWx0Hg xuhrwx0hg20 = this.whjgU;
                                        xuhrwx0hg20.l844Z = qzuxm6b;
                                        xuhrwx0hg20.u7AVZt5 = i10;
                                        xuhrwx0hg20.WfEYtijf = z47odpll4;
                                        GLRender_lntaN lntan18 = this.l844Z;
                                        lntan18.yzolvGg = f3;
                                        lntan18.K9OlLG = f4;
                                        xuhrwx0hg20.UgSSdblux = i5;
                                        xuhrwx0hg20.HFMOOd6dn = i12;
                                        xuhrwx0hg20.rj2oTU(map2);
                                        this.l844Z.LyrUgTu = z5;
                                        xuhRWx0Hg xuhrwx0hg21 = this.whjgU;
                                        xuhrwx0hg21.EdgpIq = z6;
                                        xuhrwx0hg21.Nz1TwXGk--;
                                        xuhrwx0hg21.j8bBm6Bc = kcu0z2;
                                        xuhrwx0hg21.LjzdkTaiR = xuhrwx0hg21.LjzdkTaiR || z7;
                                        GLES20.glDeleteFramebuffers(1, iArr5, 0);
                                        QVd7WzeM(qLct9R1Ik, i2, i3);
                                        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                                        GLRender_iAknp iaknp4 = this.f6rOkeW;
                                        int i36 = iArr3[0];
                                        int i37 = iArr3[1];
                                        int i38 = iArr3[2];
                                        int i39 = iArr3[3];
                                        iaknp4.getClass();
                                        GLES20.glViewport(i36, i37, i38, i39);
                                        this.f6rOkeW.getClass();
                                        if (glIsEnabled) {
                                            GLES20.glEnable(3089);
                                        } else {
                                            GLES20.glDisable(3089);
                                        }
                                        this.f6rOkeW.getClass();
                                        GLES20.glEnable(3042);
                                        this.f6rOkeW.getClass();
                                        GLES20.glBlendFunc(1, 771);
                                        this.f6rOkeW.f6rOkeW(0);
                                        this.f6rOkeW.getClass();
                                        return 0;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        iArr = iArr5;
                                        z2 = z5;
                                        i5 = i5;
                                        f = f3;
                                        f2 = f4;
                                        z3 = z6;
                                        kcu0z = kcu0z2;
                                        i4 = qLct9R1Ik;
                                        i6 = i12;
                                        map = map2;
                                        th = th;
                                        Ads_z4 = true;
                                        xuhRWx0Hg xuhrwx0hg1122 = this.whjgU;
                                        boolean z822 = z2;
                                        i7 = xuhrwx0hg1122.YjE2wtb2;
                                        Map map422 = map;
                                        if (i7 != 0) {
                                        }
                                        Ads_i8 = this.whjgU.wG8XtF;
                                        if (Ads_i8 == 0) {
                                        }
                                        this.l844Z.HyZdy();
                                        this.l844Z.DeqBrqJkz();
                                        int i2122 = iArr4[c3];
                                        xuhRWx0Hg xuhrwx0hg1222 = this.whjgU;
                                        xuhrwx0hg1222.YjE2wtb2 = i2122;
                                        xuhrwx0hg1222.wDcZsq = iArr4[c2];
                                        xuhrwx0hg1222.JDp16 = iArr4[2];
                                        xuhrwx0hg1222.wG8XtF = iArr4[3];
                                        xuhrwx0hg1222.rDKpR1 = iArr4[4];
                                        xuhrwx0hg1222.lfEweIeJ = iArr4[c];
                                        GLRender_lntaN lntan722 = this.l844Z;
                                        hashMap.getClass();
                                        lntan722.rj2oTU = hashMap;
                                        GLRender_lntaN lntan822 = this.l844Z;
                                        hashMap2.getClass();
                                        lntan822.rGxYDgGQl = hashMap2;
                                        GLRender_lntaN lntan922 = this.l844Z;
                                        hashSet.getClass();
                                        lntan922.O6GpiiET = hashSet;
                                        this.l844Z.v1apS = UI_i9;
                                        this.whjgU.qLct9R1Ik(ixine);
                                        xuhRWx0Hg xuhrwx0hg1322 = this.whjgU;
                                        xuhrwx0hg1322.l844Z = qzuxm6b;
                                        xuhrwx0hg1322.u7AVZt5 = i10;
                                        xuhrwx0hg1322.WfEYtijf = z47odpll4;
                                        GLRender_lntaN lntan1022 = this.l844Z;
                                        lntan1022.yzolvGg = f;
                                        lntan1022.K9OlLG = f2;
                                        xuhrwx0hg1322.UgSSdblux = i5;
                                        xuhrwx0hg1322.HFMOOd6dn = i6;
                                        xuhrwx0hg1322.rj2oTU(map422);
                                        this.l844Z.LyrUgTu = z822;
                                        xuhRWx0Hg xuhrwx0hg1422 = this.whjgU;
                                        xuhrwx0hg1422.EdgpIq = z3;
                                        xuhrwx0hg1422.Nz1TwXGk--;
                                        xuhrwx0hg1422.j8bBm6Bc = kcu0z;
                                        xuhrwx0hg1422.LjzdkTaiR = !xuhrwx0hg1422.LjzdkTaiR || z7;
                                        GLES20.glDeleteFramebuffers(1, iArr, 0);
                                        if (Ads_z4) {
                                        }
                                        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                                        GLRender_iAknp iaknp222 = this.f6rOkeW;
                                        int i2222 = iArr3[0];
                                        int i2322 = iArr3[1];
                                        int i2422 = iArr3[2];
                                        int i2522 = iArr3[3];
                                        iaknp222.getClass();
                                        GLES20.glViewport(i2222, i2322, i2422, i2522);
                                        this.f6rOkeW.getClass();
                                        if (glIsEnabled) {
                                        }
                                        this.f6rOkeW.getClass();
                                        GLES20.glEnable(3042);
                                        this.f6rOkeW.getClass();
                                        GLES20.glBlendFunc(1, 771);
                                        this.f6rOkeW.f6rOkeW(0);
                                        this.f6rOkeW.getClass();
                                        throw th;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    f = f3;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                f = f3;
                                iArr = iArr5;
                                z2 = z5;
                                i5 = i5;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            f = f3;
                            iArr = iArr5;
                            i5 = i5;
                            f2 = f4;
                            i4 = qLct9R1Ik;
                            i6 = i12;
                            z2 = z5;
                            z3 = z6;
                            kcu0z = kcu0z2;
                            map = map2;
                            th = th;
                            Ads_z4 = true;
                            xuhRWx0Hg xuhrwx0hg11222 = this.whjgU;
                            boolean z8222 = z2;
                            i7 = xuhrwx0hg11222.YjE2wtb2;
                            Map map4222 = map;
                            if (i7 != 0) {
                            }
                            Ads_i8 = this.whjgU.wG8XtF;
                            if (Ads_i8 == 0) {
                            }
                            this.l844Z.HyZdy();
                            this.l844Z.DeqBrqJkz();
                            int i21222 = iArr4[c3];
                            xuhRWx0Hg xuhrwx0hg12222 = this.whjgU;
                            xuhrwx0hg12222.YjE2wtb2 = i21222;
                            xuhrwx0hg12222.wDcZsq = iArr4[c2];
                            xuhrwx0hg12222.JDp16 = iArr4[2];
                            xuhrwx0hg12222.wG8XtF = iArr4[3];
                            xuhrwx0hg12222.rDKpR1 = iArr4[4];
                            xuhrwx0hg12222.lfEweIeJ = iArr4[c];
                            GLRender_lntaN lntan7222 = this.l844Z;
                            hashMap.getClass();
                            lntan7222.rj2oTU = hashMap;
                            GLRender_lntaN lntan8222 = this.l844Z;
                            hashMap2.getClass();
                            lntan8222.rGxYDgGQl = hashMap2;
                            GLRender_lntaN lntan9222 = this.l844Z;
                            hashSet.getClass();
                            lntan9222.O6GpiiET = hashSet;
                            this.l844Z.v1apS = UI_i9;
                            this.whjgU.qLct9R1Ik(ixine);
                            xuhRWx0Hg xuhrwx0hg13222 = this.whjgU;
                            xuhrwx0hg13222.l844Z = qzuxm6b;
                            xuhrwx0hg13222.u7AVZt5 = i10;
                            xuhrwx0hg13222.WfEYtijf = z47odpll4;
                            GLRender_lntaN lntan10222 = this.l844Z;
                            lntan10222.yzolvGg = f;
                            lntan10222.K9OlLG = f2;
                            xuhrwx0hg13222.UgSSdblux = i5;
                            xuhrwx0hg13222.HFMOOd6dn = i6;
                            xuhrwx0hg13222.rj2oTU(map4222);
                            this.l844Z.LyrUgTu = z8222;
                            xuhRWx0Hg xuhrwx0hg14222 = this.whjgU;
                            xuhrwx0hg14222.EdgpIq = z3;
                            xuhrwx0hg14222.Nz1TwXGk--;
                            xuhrwx0hg14222.j8bBm6Bc = kcu0z;
                            xuhrwx0hg14222.LjzdkTaiR = !xuhrwx0hg14222.LjzdkTaiR || z7;
                            GLES20.glDeleteFramebuffers(1, iArr, 0);
                            if (Ads_z4) {
                            }
                            GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                            GLRender_iAknp iaknp2222 = this.f6rOkeW;
                            int i22222 = iArr3[0];
                            int i23222 = iArr3[1];
                            int i24222 = iArr3[2];
                            int i25222 = iArr3[3];
                            iaknp2222.getClass();
                            GLES20.glViewport(i22222, i23222, i24222, i25222);
                            this.f6rOkeW.getClass();
                            if (glIsEnabled) {
                            }
                            this.f6rOkeW.getClass();
                            GLES20.glEnable(3042);
                            this.f6rOkeW.getClass();
                            GLES20.glBlendFunc(1, 771);
                            this.f6rOkeW.f6rOkeW(0);
                            this.f6rOkeW.getClass();
                            throw th;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        f2 = f4;
                        f = f3;
                        iArr = iArr5;
                        z3 = z6;
                        i4 = qLct9R1Ik;
                        i6 = i12;
                        z2 = z5;
                        kcu0z = kcu0z2;
                    }
                }
                map = map2;
            } catch (Throwable th14) {
                th = th14;
                f = f3;
                i4 = qLct9R1Ik;
                iArr = iArr5;
                z2 = z5;
                i5 = i11;
                i6 = i12;
                z3 = z6;
                f2 = f4;
                kcu0z = kcu0z2;
                map = map3;
                th = th;
                Ads_z4 = false;
                xuhRWx0Hg xuhrwx0hg112222 = this.whjgU;
                boolean z82222 = z2;
                i7 = xuhrwx0hg112222.YjE2wtb2;
                Map map42222 = map;
                if (i7 != 0) {
                }
                Ads_i8 = this.whjgU.wG8XtF;
                if (Ads_i8 == 0) {
                }
                this.l844Z.HyZdy();
                this.l844Z.DeqBrqJkz();
                int i212222 = iArr4[c3];
                xuhRWx0Hg xuhrwx0hg122222 = this.whjgU;
                xuhrwx0hg122222.YjE2wtb2 = i212222;
                xuhrwx0hg122222.wDcZsq = iArr4[c2];
                xuhrwx0hg122222.JDp16 = iArr4[2];
                xuhrwx0hg122222.wG8XtF = iArr4[3];
                xuhrwx0hg122222.rDKpR1 = iArr4[4];
                xuhrwx0hg122222.lfEweIeJ = iArr4[c];
                GLRender_lntaN lntan72222 = this.l844Z;
                hashMap.getClass();
                lntan72222.rj2oTU = hashMap;
                GLRender_lntaN lntan82222 = this.l844Z;
                hashMap2.getClass();
                lntan82222.rGxYDgGQl = hashMap2;
                GLRender_lntaN lntan92222 = this.l844Z;
                hashSet.getClass();
                lntan92222.O6GpiiET = hashSet;
                this.l844Z.v1apS = UI_i9;
                this.whjgU.qLct9R1Ik(ixine);
                xuhRWx0Hg xuhrwx0hg132222 = this.whjgU;
                xuhrwx0hg132222.l844Z = qzuxm6b;
                xuhrwx0hg132222.u7AVZt5 = i10;
                xuhrwx0hg132222.WfEYtijf = z47odpll4;
                GLRender_lntaN lntan102222 = this.l844Z;
                lntan102222.yzolvGg = f;
                lntan102222.K9OlLG = f2;
                xuhrwx0hg132222.UgSSdblux = i5;
                xuhrwx0hg132222.HFMOOd6dn = i6;
                xuhrwx0hg132222.rj2oTU(map42222);
                this.l844Z.LyrUgTu = z82222;
                xuhRWx0Hg xuhrwx0hg142222 = this.whjgU;
                xuhrwx0hg142222.EdgpIq = z3;
                xuhrwx0hg142222.Nz1TwXGk--;
                xuhrwx0hg142222.j8bBm6Bc = kcu0z;
                xuhrwx0hg142222.LjzdkTaiR = !xuhrwx0hg142222.LjzdkTaiR || z7;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                if (Ads_z4) {
                }
                GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
                GLRender_iAknp iaknp22222 = this.f6rOkeW;
                int i222222 = iArr3[0];
                int i232222 = iArr3[1];
                int i242222 = iArr3[2];
                int i252222 = iArr3[3];
                iaknp22222.getClass();
                GLES20.glViewport(i222222, i232222, i242222, i252222);
                this.f6rOkeW.getClass();
                if (glIsEnabled) {
                }
                this.f6rOkeW.getClass();
                GLES20.glEnable(3042);
                this.f6rOkeW.getClass();
                GLES20.glBlendFunc(1, 771);
                this.f6rOkeW.f6rOkeW(0);
                this.f6rOkeW.getClass();
                throw th;
            }
        } catch (Throwable th15) {
            th = th15;
            f = f3;
            i4 = qLct9R1Ik;
            iArr = iArr5;
            z2 = z5;
            i5 = i11;
            i6 = i12;
            z3 = z6;
            f2 = f4;
            c = 5;
        }
        xuhRWx0Hg xuhrwx0hg1122222 = this.whjgU;
        boolean z822222 = z2;
        i7 = xuhrwx0hg1122222.YjE2wtb2;
        Map map422222 = map;
        if (i7 != 0) {
            this.ul9uLJUM.whjgU(3, new int[]{i7, xuhrwx0hg1122222.wDcZsq, xuhrwx0hg1122222.JDp16});
        }
        Ads_i8 = this.whjgU.wG8XtF;
        if (Ads_i8 == 0) {
            c2 = 1;
            c3 = 0;
            GLES20.glDeleteFramebuffers(1, new int[]{Ads_i8}, 0);
        } else {
            c2 = 1;
            c3 = 0;
        }
        this.l844Z.HyZdy();
        this.l844Z.DeqBrqJkz();
        int i2122222 = iArr4[c3];
        xuhRWx0Hg xuhrwx0hg1222222 = this.whjgU;
        xuhrwx0hg1222222.YjE2wtb2 = i2122222;
        xuhrwx0hg1222222.wDcZsq = iArr4[c2];
        xuhrwx0hg1222222.JDp16 = iArr4[2];
        xuhrwx0hg1222222.wG8XtF = iArr4[3];
        xuhrwx0hg1222222.rDKpR1 = iArr4[4];
        xuhrwx0hg1222222.lfEweIeJ = iArr4[c];
        GLRender_lntaN lntan722222 = this.l844Z;
        hashMap.getClass();
        lntan722222.rj2oTU = hashMap;
        GLRender_lntaN lntan822222 = this.l844Z;
        hashMap2.getClass();
        lntan822222.rGxYDgGQl = hashMap2;
        GLRender_lntaN lntan922222 = this.l844Z;
        hashSet.getClass();
        lntan922222.O6GpiiET = hashSet;
        this.l844Z.v1apS = UI_i9;
        this.whjgU.qLct9R1Ik(ixine);
        xuhRWx0Hg xuhrwx0hg1322222 = this.whjgU;
        xuhrwx0hg1322222.l844Z = qzuxm6b;
        xuhrwx0hg1322222.u7AVZt5 = i10;
        xuhrwx0hg1322222.WfEYtijf = z47odpll4;
        GLRender_lntaN lntan1022222 = this.l844Z;
        lntan1022222.yzolvGg = f;
        lntan1022222.K9OlLG = f2;
        xuhrwx0hg1322222.UgSSdblux = i5;
        xuhrwx0hg1322222.HFMOOd6dn = i6;
        xuhrwx0hg1322222.rj2oTU(map422222);
        this.l844Z.LyrUgTu = z822222;
        xuhRWx0Hg xuhrwx0hg1422222 = this.whjgU;
        xuhrwx0hg1422222.EdgpIq = z3;
        xuhrwx0hg1422222.Nz1TwXGk--;
        xuhrwx0hg1422222.j8bBm6Bc = kcu0z;
        xuhrwx0hg1422222.LjzdkTaiR = !xuhrwx0hg1422222.LjzdkTaiR || z7;
        GLES20.glDeleteFramebuffers(1, iArr, 0);
        if (Ads_z4) {
            int i40 = i4;
            if (i40 != 0) {
                this.ul9uLJUM.whjgU(1, new int[]{i40});
            }
        } else {
            QVd7WzeM(i4, i2, i3);
        }
        GLRender_iAknp.ul9uLJUM(this.f6rOkeW, iArr2[0]);
        GLRender_iAknp iaknp222222 = this.f6rOkeW;
        int i2222222 = iArr3[0];
        int i2322222 = iArr3[1];
        int i2422222 = iArr3[2];
        int i2522222 = iArr3[3];
        iaknp222222.getClass();
        GLES20.glViewport(i2222222, i2322222, i2422222, i2522222);
        this.f6rOkeW.getClass();
        if (glIsEnabled) {
            GLES20.glDisable(3089);
        } else {
            GLES20.glEnable(3089);
        }
        this.f6rOkeW.getClass();
        GLES20.glEnable(3042);
        this.f6rOkeW.getClass();
        GLES20.glBlendFunc(1, 771);
        this.f6rOkeW.f6rOkeW(0);
        this.f6rOkeW.getClass();
        throw th;
    }

    public final void yzolvGg() {
        Set keySet = this.AAWjF6fH.keySet();
        keySet.getClass();
        for (String str : BVWVeKmIb.ChGta(keySet)) {
            str.getClass();
            l844Z(str);
        }
        this.yzolvGg = 0L;
        this.ETXmI.clear();
        this.QVd7WzeM.clear();
    }
}
