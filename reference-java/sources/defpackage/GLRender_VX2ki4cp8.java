package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class GLRender_VX2ki4cp8 extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public /* synthetic */ Object ADIKda;
    public final /* synthetic */ xIoW1C ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ int[] QVd7WzeM;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ Timeline_CIEeezFy yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public GLRender_VX2ki4cp8(Context context, int[] iArr, xIoW1C xiow1c, Timeline_CIEeezFy cIEeezFy, String str, long j, long j2, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = context;
        this.QVd7WzeM = iArr;
        this.ETXmI = xiow1c;
        this.yzolvGg = cIEeezFy;
        this.LyrUgTu = str;
        this.wZgCypW = j;
        this.K9OlLG = j2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        GLRender_VX2ki4cp8 vX2ki4cp8 = new GLRender_VX2ki4cp8(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
        vX2ki4cp8.ADIKda = obj;
        return vX2ki4cp8;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((GLRender_VX2ki4cp8) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x0078, code lost:
    
        if (r7.isEmpty() != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        GLRender_qcMlACWN qcmlacwn;
        EGLSurface eGLSurface;
        GLRender_lv1 lv1Var;
        GLRender_qcMlACWN qcmlacwn2;
        kIOexsmx kioexsmx;
        GLRender_qcMlACWN qcmlacwn3;
        Uu1AN uu1AN;
        float floatValue;
        Iterator it;
        float f;
        umLoksz umloksz = (umLoksz) this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        Context context = this.AAWjF6fH;
        context.getClass();
        int[] iArr = this.QVd7WzeM;
        int i = iArr[0];
        int i2 = iArr[1];
        GLRender_aj514aF aj514af = new GLRender_aj514aF(context, i, i2, this.ETXmI, 0, null);
        Timeline_CIEeezFy cIEeezFy = this.yzolvGg;
        String str = this.LyrUgTu;
        long j = this.wZgCypW;
        long j2 = this.K9OlLG;
        int i3 = this.ETXmI.ezDzCv6;
        Uu1AN uu1AN2 = new Uu1AN(umloksz, 4);
        cIEeezFy.getClass();
        str.getClass();
        List list = Y8dQu.f6rOkeW;
        if (aXXR203aB.f6rOkeW == null) {
            aXXR203aB.f6rOkeW = context.getApplicationContext();
        }
        try {
            GLRender_lv1 lv1Var2 = new GLRender_lv1(false);
            try {
                EGLSurface yzolvGg = lv1Var2.yzolvGg(i, i2);
                try {
                    lv1Var2.u7AVZt5(yzolvGg);
                    lv1Var = lv1Var2;
                    try {
                        GLRender_qcMlACWN UgSSdblux = aj514af.UgSSdblux();
                        try {
                            aj514af.ezDzCv6(UgSSdblux, cIEeezFy, j2, 1);
                            try {
                                try {
                                    UgSSdblux.wZgCypW.JDp16 = new GLRender_Bf9bOH(aj514af, uu1AN2, 26);
                                    List list2 = cIEeezFy.f6rOkeW;
                                    if (list2 != null) {
                                        try {
                                        } catch (Throwable th) {
                                            th = th;
                                            eGLSurface = yzolvGg;
                                            qcmlacwn = UgSSdblux;
                                            lv1Var = lv1Var;
                                            if (qcmlacwn != null) {
                                            }
                                            if (eGLSurface != null) {
                                            }
                                            if (lv1Var == null) {
                                            }
                                        }
                                    }
                                    Iterator it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        if (((wrznDVW) it2.next()).ul9uLJUM instanceof p1HJVeMJ1) {
                                            kioexsmx = Graphics_yhKfRoIU.s58UT5AXy(cIEeezFy, aj514af.ul9uLJUM, j2);
                                            break;
                                        }
                                    }
                                    kioexsmx = null;
                                    UgSSdblux.ezDzCv6.UwABhz = kioexsmx;
                                    UgSSdblux.ul9uLJUM = Graphics_yhKfRoIU.JYycKj(cIEeezFy, aj514af.ul9uLJUM, j2);
                                    UgSSdblux.ezDzCv6.LyrUgTu = new jYpOcT4k(cIEeezFy, aj514af, j2);
                                    qcmlacwn2 = UgSSdblux;
                                    try {
                                        GLRender_qcMlACWN qcmlacwn4 = qcmlacwn2;
                                        try {
                                            try {
                                                qcmlacwn4.ezDzCv6.BeCsUfuE = new TvuGdMmR(cIEeezFy, aj514af, j2, 3);
                                                qcmlacwn4.ezDzCv6.jFnKp = new LbIVx0P(cIEeezFy, aj514af, j2);
                                                ArrayList NypfFTf = EffectDef_kpF3wsvz.NypfFTf(str, cIEeezFy.f6rOkeW);
                                                LinkedHashMap vMWSEP5G = EffectDef_kpF3wsvz.vMWSEP5G(str, cIEeezFy.f6rOkeW, cIEeezFy.yzolvGg);
                                                Uu1AN uu1AN3 = uu1AN2;
                                                GLRender_qcMlACWN qcmlacwn5 = qcmlacwn4;
                                                long j3 = j2;
                                                lv1Var = lv1Var;
                                                try {
                                                    int i4 = 4;
                                                    Map rinpGNjq6 = P70L5.rinpGNjq6(Graphics_yhKfRoIU.DVehOvVpO(cIEeezFy, j, aj514af.ul9uLJUM, j3), new DataModel_yluye(str, m9fuUr.ETXmI));
                                                    Map RB9Whqf = Graphics_yhKfRoIU.RB9Whqf(cIEeezFy, j, aj514af.ul9uLJUM, j3, null);
                                                    if (RB9Whqf.containsKey(str)) {
                                                        RB9Whqf = P70L5.Je7HgT(str, RB9Whqf);
                                                    }
                                                    Map map = RB9Whqf;
                                                    zrNQXmd hnbcH = Graphics_yhKfRoIU.hnbcH(cIEeezFy, j);
                                                    List list3 = cIEeezFy.f6rOkeW;
                                                    ArrayList arrayList = new ArrayList();
                                                    Iterator it3 = list3.iterator();
                                                    while (it3.hasNext()) {
                                                        try {
                                                            wrznDVW wrzndvw = (wrznDVW) it3.next();
                                                            int i5 = i3;
                                                            String str2 = (String) cIEeezFy.LyrUgTu.get(wrzndvw.f6rOkeW);
                                                            Float f2 = (Float) hnbcH.f6rOkeW.get(wrzndvw.f6rOkeW);
                                                            Float f3 = (Float) hnbcH.whjgU.get(wrzndvw.f6rOkeW);
                                                            String str3 = (String) cIEeezFy.VqSO4Lt.get(wrzndvw.f6rOkeW);
                                                            if (str2 == null) {
                                                                str2 = "Normal";
                                                            }
                                                            int wDcZsq = EffectDef_lr.wDcZsq(str2);
                                                            qcmlacwn3 = qcmlacwn5;
                                                            if (f2 != null) {
                                                                try {
                                                                    uu1AN = uu1AN3;
                                                                    floatValue = f2.floatValue();
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    eGLSurface = yzolvGg;
                                                                    qcmlacwn = qcmlacwn3;
                                                                    if (qcmlacwn != null) {
                                                                    }
                                                                    if (eGLSurface != null) {
                                                                        try {
                                                                            EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                    }
                                                                    if (lv1Var == null) {
                                                                    }
                                                                }
                                                            } else {
                                                                uu1AN = uu1AN3;
                                                                floatValue = 1.0f;
                                                            }
                                                            zrNQXmd zrnqxmd = hnbcH;
                                                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                            if (f3 != null) {
                                                                it = it3;
                                                                f = f3.floatValue();
                                                            } else {
                                                                it = it3;
                                                                f = 1.0f;
                                                            }
                                                            DSuqhX dSuqhX = new DSuqhX(j8bBm6Bc, EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f), wDcZsq, T8sVV.f6rOkeW(str3));
                                                            DataModel_yluye yluyeVar = dSuqhX.ul9uLJUM() ? null : new DataModel_yluye(wrzndvw.f6rOkeW, dSuqhX);
                                                            if (yluyeVar != null) {
                                                                arrayList.add(yluyeVar);
                                                            }
                                                            qcmlacwn5 = qcmlacwn3;
                                                            hnbcH = zrnqxmd;
                                                            it3 = it;
                                                            i3 = i5;
                                                            uu1AN3 = uu1AN;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            qcmlacwn3 = qcmlacwn5;
                                                        }
                                                    }
                                                    int i6 = i3;
                                                    GLRender_qcMlACWN qcmlacwn6 = qcmlacwn5;
                                                    Uu1AN uu1AN4 = uu1AN3;
                                                    try {
                                                        Map M2b6zB = P70L5.M2b6zB(arrayList);
                                                        if (M2b6zB.containsKey(str)) {
                                                            M2b6zB = P70L5.Je7HgT(str, M2b6zB);
                                                        }
                                                        Map map2 = M2b6zB;
                                                        long elapsedRealtime = SystemClock.elapsedRealtime() + 10000;
                                                        while (true) {
                                                            uu1AN4.f6rOkeW();
                                                            long j4 = j3;
                                                            qcmlacwn4 = qcmlacwn6;
                                                            long j5 = j;
                                                            try {
                                                                qcmlacwn2 = qcmlacwn4;
                                                                try {
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    eGLSurface = yzolvGg;
                                                                    qcmlacwn = qcmlacwn2;
                                                                    if (qcmlacwn != null) {
                                                                        try {
                                                                            qcmlacwn.DeqBrqJkz();
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                    }
                                                                    if (eGLSurface != null && lv1Var != null) {
                                                                        EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                                                                    }
                                                                    if (lv1Var == null) {
                                                                        throw th;
                                                                    }
                                                                    try {
                                                                        lv1Var.rDKpR1(true);
                                                                        throw th;
                                                                    } catch (Throwable unused3) {
                                                                        throw th;
                                                                    }
                                                                }
                                                                try {
                                                                    j = j5;
                                                                    j3 = j4;
                                                                    if (qcmlacwn2.ABtCvv(aj514af.whjgU, aj514af.ezDzCv6, aj514af.ul9uLJUM, j5, j4, NypfFTf, rinpGNjq6, vMWSEP5G, map2, i6, iSrlW8ZYG.ADIKda, u3kuG.ADIKda, map, 0L, TimelineKeyframeEngine.ezDzCv6, 0) || SystemClock.elapsedRealtime() >= elapsedRealtime) {
                                                                        break;
                                                                    }
                                                                    GLES20.glFinish();
                                                                    synchronized (aj514af.HFMOOd6dn) {
                                                                        try {
                                                                            if (!aj514af.pCMOplmOO) {
                                                                                aj514af.HFMOOd6dn.wait(50L);
                                                                            }
                                                                            aj514af.pCMOplmOO = false;
                                                                        } finally {
                                                                        }
                                                                    }
                                                                    qcmlacwn6 = qcmlacwn2;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    qcmlacwn2 = qcmlacwn2;
                                                                    eGLSurface = yzolvGg;
                                                                    qcmlacwn = qcmlacwn2;
                                                                    if (qcmlacwn != null) {
                                                                    }
                                                                    if (eGLSurface != null) {
                                                                    }
                                                                    if (lv1Var == null) {
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                qcmlacwn2 = qcmlacwn4;
                                                                eGLSurface = yzolvGg;
                                                                qcmlacwn = qcmlacwn2;
                                                                if (qcmlacwn != null) {
                                                                }
                                                                if (eGLSurface != null) {
                                                                }
                                                                if (lv1Var == null) {
                                                                }
                                                            }
                                                        }
                                                        int i7 = 0;
                                                        DataModel_ghIqyIBc HyZdy = qcmlacwn2.HyZdy();
                                                        if (HyZdy == null) {
                                                            try {
                                                                qcmlacwn2.DeqBrqJkz();
                                                            } catch (Throwable unused4) {
                                                            }
                                                            try {
                                                                EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, yzolvGg);
                                                            } catch (Throwable unused5) {
                                                            }
                                                            try {
                                                                lv1Var.rDKpR1(true);
                                                            } catch (Throwable unused6) {
                                                            }
                                                            return null;
                                                        }
                                                        byte[] bArr = (byte[]) HyZdy.ADIKda;
                                                        int intValue = ((Number) HyZdy.AAWjF6fH).intValue();
                                                        int intValue2 = ((Number) HyZdy.QVd7WzeM).intValue();
                                                        xIoW1C xiow1c = aj514af.ul9uLJUM;
                                                        float f4 = xiow1c.f6rOkeW;
                                                        float f5 = xiow1c.whjgU;
                                                        bArr.getClass();
                                                        byte[] bArr2 = new byte[intValue * intValue2];
                                                        int Ads_i8 = 0;
                                                        while (Ads_i8 < intValue2) {
                                                            int UI_i9 = ((intValue2 - 1) - Ads_i8) * intValue * 4;
                                                            int i10 = Ads_i8 * intValue;
                                                            int i11 = i7;
                                                            while (i11 < intValue) {
                                                                int i12 = i4;
                                                                bArr2[i10 + i11] = bArr[H6OWkXZ5h.l844Z(i11, i12, UI_i9, 3)];
                                                                i11++;
                                                                i4 = i12;
                                                            }
                                                            Ads_i8++;
                                                            i7 = 0;
                                                        }
                                                        pWy55fb pwy55fb = new pWy55fb(intValue, intValue2, bArr2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f4 / intValue, f5 / intValue2);
                                                        try {
                                                            qcmlacwn2.DeqBrqJkz();
                                                        } catch (Throwable unused7) {
                                                        }
                                                        try {
                                                            EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, yzolvGg);
                                                        } catch (Throwable unused8) {
                                                        }
                                                        try {
                                                            lv1Var.rDKpR1(true);
                                                        } catch (Throwable unused9) {
                                                        }
                                                        return pwy55fb;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        qcmlacwn2 = qcmlacwn6;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    qcmlacwn2 = qcmlacwn5;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                lv1Var = lv1Var;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            lv1Var = lv1Var;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        lv1Var = lv1Var;
                                        eGLSurface = yzolvGg;
                                        qcmlacwn = qcmlacwn2;
                                        if (qcmlacwn != null) {
                                        }
                                        if (eGLSurface != null) {
                                        }
                                        if (lv1Var == null) {
                                        }
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    qcmlacwn2 = UgSSdblux;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                qcmlacwn2 = UgSSdblux;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            qcmlacwn2 = UgSSdblux;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        eGLSurface = yzolvGg;
                        qcmlacwn = null;
                        if (qcmlacwn != null) {
                        }
                        if (eGLSurface != null) {
                        }
                        if (lv1Var == null) {
                        }
                    }
                } catch (Throwable th16) {
                    th = th16;
                    lv1Var = lv1Var2;
                }
            } catch (Throwable th17) {
                th = th17;
                lv1Var = lv1Var2;
                qcmlacwn = null;
                eGLSurface = null;
            }
        } catch (Throwable th18) {
            th = th18;
            qcmlacwn = null;
            eGLSurface = null;
            lv1Var = null;
        }
    }
}
