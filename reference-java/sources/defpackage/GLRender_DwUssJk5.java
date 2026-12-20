package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_DwUssJk5 {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public final HashSet HFMOOd6dn;
    public final /* synthetic */ GLRender_co48WC QVd7WzeM;
    public final String UgSSdblux;
    public final int ezDzCv6;
    public final kcU0z f6rOkeW;
    public final int l844Z;
    public final boolean pCMOplmOO;
    public final int ul9uLJUM;
    public final int whjgU;

    public GLRender_DwUssJk5(GLRender_co48WC co48wc, kcU0z kcu0z, int i, int i2, int i3, int i4, List list, List list2) {
        Integer num;
        kcu0z.getClass();
        this.QVd7WzeM = co48wc;
        this.f6rOkeW = kcu0z;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = i3;
        this.l844Z = i4;
        co48wc.VqSO4Lt();
        String str = kcu0z.ul9uLJUM;
        boolean Ads_z = co48wc.whjgU.ABtCvv;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("#");
        sb.append(i);
        sb.append("#");
        sb.append(i3);
        String pCMOplmOO = x81uH1X.pCMOplmOO(i4, Ads_z ? 1 : 0, "x", "#", sb);
        Integer num2 = kcu0z.UgSSdblux;
        String str2 = null;
        if (num2 != null) {
            int intValue = num2.intValue();
            Integer num3 = (Integer) co48wc.QVd7WzeM.put(pCMOplmOO, Integer.valueOf(intValue));
            if (num3 != null && num3.intValue() == intValue && (num = kcu0z.UgSSdblux) != null) {
                int intValue2 = num.intValue();
                String str3 = kcu0z.ul9uLJUM;
                boolean z2 = co48wc.whjgU.ABtCvv;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append("#");
                sb2.append(i);
                sb2.append("#");
                sb2.append(intValue2);
                cJndfciT.O6GpiiET(i3, i4, "#", "x", sb2);
                str2 = H6OWkXZ5h.wZgCypW("#", z2 ? 1 : 0, sb2);
            }
        }
        this.UgSSdblux = str2;
        this.HFMOOd6dn = BVWVeKmIb.i7GiwZz(list2);
        this.pCMOplmOO = !co48wc.whjgU.LjzdkTaiR;
        this.AAWjF6fH = true;
        if (str2 != null) {
            ArrayList UwABhz = BVWVeKmIb.UwABhz(list2, list);
            co48wc.VqSO4Lt();
            HashMap hashMap = co48wc.AAWjF6fH;
            dUQeM8MP duqem8mp = (dUQeM8MP) hashMap.get(str2);
            if (duqem8mp == null) {
                return;
            }
            WorkMgr_kKz4q kkz4q = duqem8mp.ezDzCv6;
            duqem8mp.ul9uLJUM = co48wc.wZgCypW;
            Long l = (Long) BVWVeKmIb.OOSfM96gc(UwABhz);
            if (l != null) {
                long longValue = l.longValue();
                Long l2 = (Long) BVWVeKmIb.DVehOvVpO(UwABhz);
                if (l2 != null) {
                    long longValue2 = l2.longValue();
                    kkz4q.getClass();
                    HashMap hashMap2 = (HashMap) kkz4q.QVd7WzeM;
                    ArrayList arrayList = (ArrayList) kkz4q.AAWjF6fH;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        Object next = it.next();
                        next.getClass();
                        long longValue3 = ((Number) next).longValue();
                        if (longValue3 >= longValue) {
                            break;
                        } else {
                            linkedHashMap.put(Long.valueOf(longValue3), P70L5.EdgpIq(Long.valueOf(longValue3), hashMap2));
                        }
                    }
                    Iterator it2 = BVWVeKmIb.ChGta(linkedHashMap.keySet()).iterator();
                    while (it2.hasNext()) {
                        co48wc.ul9uLJUM(duqem8mp, ((Number) it2.next()).longValue());
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it3 = arrayList.iterator();
                    it3.getClass();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        next2.getClass();
                        long longValue4 = ((Number) next2).longValue();
                        if (longValue4 > longValue2) {
                            linkedHashMap2.put(Long.valueOf(longValue4), P70L5.EdgpIq(Long.valueOf(longValue4), hashMap2));
                        }
                    }
                    Iterator it4 = BVWVeKmIb.ChGta(linkedHashMap2.keySet()).iterator();
                    while (it4.hasNext()) {
                        co48wc.ul9uLJUM(duqem8mp, ((Number) it4.next()).longValue());
                    }
                    if (arrayList.isEmpty()) {
                        hashMap.remove(str2);
                    }
                }
            }
        }
    }

    public final void ezDzCv6(int i) {
        if (i == 0 || i == this.ezDzCv6) {
            return;
        }
        GLRender_co48WC co48wc = this.QVd7WzeM;
        if (co48wc.ETXmI.contains(Integer.valueOf(i))) {
            return;
        }
        co48wc.QVd7WzeM(i, this.ul9uLJUM, this.l844Z);
    }

    public final int f6rOkeW(long j) {
        kcU0z kcu0z = this.f6rOkeW;
        if (j != kcu0z.f6rOkeW) {
            this.ADIKda = true;
            HZG6iE9 hZG6iE9 = kcu0z.HFMOOd6dn;
            if (hZG6iE9 == null || !((Boolean) hZG6iE9.invoke(Long.valueOf(j), Integer.valueOf(this.whjgU))).booleanValue()) {
                int i = 0;
                this.AAWjF6fH = false;
                GLRender_co48WC co48wc = this.QVd7WzeM;
                String str = this.UgSSdblux;
                if (str != null) {
                    co48wc.VqSO4Lt();
                    dUQeM8MP duqem8mp = (dUQeM8MP) co48wc.AAWjF6fH.get(str);
                    if (duqem8mp != null) {
                        duqem8mp.ul9uLJUM = co48wc.wZgCypW;
                        Integer num = (Integer) ((HashMap) duqem8mp.ezDzCv6.QVd7WzeM).get(Long.valueOf(j));
                        if (num != null) {
                            i = num.intValue();
                        }
                    }
                    if (i != 0) {
                        return i;
                    }
                }
                int whjgU = co48wc.whjgU(j, this.whjgU, this.ul9uLJUM, this.l844Z, false);
                if (whjgU != 0 && str != null && this.HFMOOd6dn.contains(Long.valueOf(j)) && co48wc.rj2oTU) {
                    GLRender_co48WC.f6rOkeW(co48wc, str, j, whjgU, this.ul9uLJUM, this.l844Z);
                }
                return whjgU;
            }
        }
        return this.ezDzCv6;
    }

    public final void whjgU() {
        int i;
        float[] fArr;
        int[] iArr;
        int[] iArr2;
        int i2;
        char c;
        GLRender_DoSOwRon doSOwRon;
        int i3;
        int i4;
        GLRender_co48WC co48wc;
        String str;
        int i5;
        int i6;
        GLRender_co48WC co48wc2 = this.QVd7WzeM;
        GLRender_GX4rmNf gX4rmNf = co48wc2.ul9uLJUM;
        GLRender_iAknp iaknp = co48wc2.f6rOkeW;
        String str2 = this.UgSSdblux;
        if (str2 != null && this.pCMOplmOO) {
            kcU0z kcu0z = this.f6rOkeW;
            if (this.HFMOOd6dn.contains(Long.valueOf(kcu0z.f6rOkeW))) {
                if (this.ADIKda && this.AAWjF6fH) {
                    return;
                }
                int i7 = this.ezDzCv6;
                xuhRWx0Hg xuhrwx0hg = co48wc2.whjgU;
                GLRender_DoSOwRon doSOwRon2 = co48wc2.ezDzCv6.UgSSdblux;
                int Ads_i8 = this.l844Z;
                int UI_i9 = this.ul9uLJUM;
                if (doSOwRon2 == null) {
                    co48wc = co48wc2;
                    i4 = Ads_i8;
                    i5 = UI_i9;
                    i6 = 0;
                    str = str2;
                } else {
                    int qLct9R1Ik = co48wc2.qLct9R1Ik(UI_i9, Ads_i8);
                    int[] iArr3 = new int[1];
                    iaknp.getClass();
                    GLES20.glGetIntegerv(36006, iArr3, 0);
                    int[] iArr4 = new int[4];
                    GLES20.glGetIntegerv(2978, iArr4, 0);
                    boolean glIsEnabled = GLES20.glIsEnabled(3042);
                    boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
                    float[] fArr2 = xuhrwx0hg.pCMOplmOO;
                    iaknp.getClass();
                    try {
                        if (co48wc2.VqSO4Lt == 0) {
                            doSOwRon = doSOwRon2;
                            int[] iArr5 = new int[1];
                            i3 = i7;
                            GLES20.glGenFramebuffers(1, iArr5, 0);
                            co48wc2.VqSO4Lt = iArr5[0];
                        } else {
                            doSOwRon = doSOwRon2;
                            i3 = i7;
                        }
                        GLRender_iAknp.ul9uLJUM(iaknp, co48wc2.VqSO4Lt);
                        GLRender_iAknp.wZgCypW(iaknp, qLct9R1Ik);
                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                            xuhrwx0hg.pCMOplmOO = fArr2;
                            gX4rmNf.whjgU(1, new int[]{qLct9R1Ik});
                            GLRender_iAknp.ul9uLJUM(iaknp, iArr3[0]);
                            GLES20.glViewport(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
                            if (glIsEnabled) {
                                GLES20.glEnable(3042);
                            } else {
                                GLES20.glDisable(3042);
                            }
                            if (glIsEnabled2) {
                                GLES20.glEnable(3089);
                            } else {
                                GLES20.glDisable(3089);
                            }
                            co48wc = co48wc2;
                            i4 = Ads_i8;
                            i5 = UI_i9;
                            str = str2;
                            i6 = 0;
                        } else {
                            try {
                                GLES20.glViewport(0, 0, UI_i9, Ads_i8);
                                GLES20.glDisable(3042);
                                GLES20.glDisable(3089);
                                xuhrwx0hg.pCMOplmOO = null;
                                try {
                                    try {
                                        iArr2 = iArr4;
                                        iArr = iArr3;
                                        i4 = Ads_i8;
                                        i = qLct9R1Ik;
                                        co48wc = co48wc2;
                                        fArr = fArr2;
                                        str = str2;
                                        i2 = 1;
                                        i5 = UI_i9;
                                        GLRender_DoSOwRon doSOwRon3 = doSOwRon;
                                        c = 0;
                                        try {
                                            gX4rmNf.ezDzCv6(doSOwRon3, 3553, i3, xuhrwx0hg.nccOKIk2y, gX4rmNf.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 0);
                                            xuhrwx0hg.pCMOplmOO = fArr;
                                            GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                                            GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                                            if (glIsEnabled) {
                                                GLES20.glEnable(3042);
                                            } else {
                                                GLES20.glDisable(3042);
                                            }
                                            if (glIsEnabled2) {
                                                GLES20.glEnable(3089);
                                            } else {
                                                GLES20.glDisable(3089);
                                            }
                                            i6 = i;
                                        } catch (Throwable th) {
                                            th = th;
                                            xuhrwx0hg.pCMOplmOO = fArr;
                                            gX4rmNf.whjgU(i2, new int[]{i});
                                            GLRender_iAknp.ul9uLJUM(iaknp, iArr[c]);
                                            GLES20.glViewport(iArr2[c], iArr2[i2], iArr2[2], iArr2[3]);
                                            if (glIsEnabled) {
                                                GLES20.glEnable(3042);
                                            } else {
                                                GLES20.glDisable(3042);
                                            }
                                            if (glIsEnabled2) {
                                                GLES20.glEnable(3089);
                                            } else {
                                                GLES20.glDisable(3089);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        c = 0;
                                        i = qLct9R1Ik;
                                        iArr = iArr3;
                                        iArr2 = iArr4;
                                        i2 = 1;
                                        fArr = fArr2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    c = 0;
                                    i = qLct9R1Ik;
                                    fArr = fArr2;
                                    iArr = iArr3;
                                    iArr2 = iArr4;
                                    i2 = 1;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c = 0;
                                i2 = 1;
                                i = qLct9R1Ik;
                                fArr = fArr2;
                                iArr = iArr3;
                                iArr2 = iArr4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i = qLct9R1Ik;
                        fArr = fArr2;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        i2 = 1;
                        c = 0;
                    }
                }
                if (i6 != 0) {
                    GLRender_co48WC co48wc3 = co48wc;
                    if (GLRender_co48WC.f6rOkeW(co48wc3, str, kcu0z.f6rOkeW, i6, this.ul9uLJUM, this.l844Z)) {
                        return;
                    }
                    co48wc3.QVd7WzeM(i6, i5, i4);
                }
            }
        }
    }
}
