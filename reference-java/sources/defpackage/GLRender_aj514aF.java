package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.SystemClock;
import com.alluka.keyflawx.export.ExportCodecCompatHelper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_aj514aF {
    public boolean AAWjF6fH;
    public int ADIKda;
    public final Object HFMOOd6dn;
    public long QVd7WzeM;
    public final String UgSSdblux;
    public final int ezDzCv6;
    public final Context f6rOkeW;
    public final int l844Z;
    public boolean pCMOplmOO;
    public final xIoW1C ul9uLJUM;
    public final int whjgU;

    public GLRender_aj514aF(Context context, int i, int i2, xIoW1C xiow1c, int i3, String str) {
        context.getClass();
        xiow1c.getClass();
        this.f6rOkeW = context;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = xiow1c;
        this.l844Z = i3;
        this.UgSSdblux = str;
        this.HFMOOd6dn = new Object();
    }

    public static void pCMOplmOO(GLRender_qcMlACWN qcmlacwn, boolean Ads_z, int i, long j) {
        int i2 = qcmlacwn.fOimT.get();
        Collection values = qcmlacwn.rDKpR1.values();
        values.getClass();
        Collection collection = values;
        boolean z2 = false;
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((wd8jH) it.next()).ul9uLJUM.K9OlLG.ul9uLJUM) {
                    z2 = true;
                    break;
                }
            }
        }
        if (Ads_z) {
            return;
        }
        if (z2 || i2 != i) {
            throw new zsyuj3b("video decoder out Ads_of heap at " + j + "ms");
        }
    }

    public static void ul9uLJUM(GLRender_aj514aF aj514af, Timeline_CIEeezFy cIEeezFy, long j, int i, int i2, String str, QMBjA qMBjA, OeH2scV0n oeH2scV0n, dLG4I dlg4i, int i3, int i4, JFQRMx jFQRMx, int i5, int i6) {
        int i7 = (i6 & 256) != 0 ? 0 : i3;
        int Ads_i8 = (i6 & 512) != 0 ? -1 : i4;
        boolean Ads_z = (i6 & 1024) != 0;
        boolean z2 = (i6 & 2048) == 0;
        JFQRMx jFQRMx2 = (i6 & 4096) != 0 ? null : jFQRMx;
        int UI_i9 = (i6 & 8192) != 0 ? i : i5;
        dlg4i.getClass();
        t1WXl4G t1wxl4g = t1WXl4G.whjgU;
        JFQRMx HFMOOd6dn = t1wxl4g.HFMOOd6dn();
        qMBjA.ul9uLJUM = HFMOOd6dn;
        try {
            aj514af.l844Z(cIEeezFy, j, i, i2, str, qMBjA, oeH2scV0n, dlg4i, i7, Ads_i8, Ads_z, z2, jFQRMx2, UI_i9);
            t1wxl4g.UgSSdblux(HFMOOd6dn);
        } catch (Throwable th) {
            t1WXl4G.whjgU.UgSSdblux(HFMOOd6dn);
            throw th;
        }
    }

    public final Bitmap HFMOOd6dn() {
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glFinish();
        int i = this.whjgU;
        int i2 = i * 4;
        int i3 = this.ezDzCv6;
        ByteBuffer order = ByteBuffer.allocateDirect(i2 * i3).order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(0, 0, this.whjgU, this.ezDzCv6, 6408, 5121, order);
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            MLInfer_w0AmcI.UgSSdblux(lwH0w.ETXmI("glReadPixels failed: 0x", Integer.toHexString(glGetError)));
            return null;
        }
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        int i4 = i3 / 2;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * i2;
            int i7 = ((i3 - 1) - i5) * i2;
            order.position(i6);
            order.get(bArr);
            order.position(i7);
            order.get(bArr2);
            order.position(i6);
            order.put(bArr2);
            order.position(i7);
            order.put(bArr);
        }
        order.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        createBitmap.copyPixelsFromBuffer(order);
        return createBitmap;
    }

    public final GLRender_qcMlACWN UgSSdblux() {
        Context applicationContext = this.f6rOkeW.getApplicationContext();
        applicationContext.getClass();
        return new GLRender_qcMlACWN(applicationContext, new Yb8zKDl(this, 0));
    }

    public final void ezDzCv6(GLRender_qcMlACWN qcmlacwn, Timeline_CIEeezFy cIEeezFy, long j, int i) {
        DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
        Context context = this.f6rOkeW;
        context.getClass();
        VflyhM vflyhM = new VflyhM(EffectDef_uz.LyrUgTu(context), dCw78, bf7HG.ADIKda);
        int i2 = 0;
        qcmlacwn.ezDzCv6.A05T2PMh = new Graphics_w3OJG2ny(i2, vflyhM);
        qcmlacwn.ezDzCv6.udFZ2CUi = new vQvCFHCYC(vflyhM, 0);
        qcmlacwn.ezDzCv6.wZgCypW = Graphics_yhKfRoIU.wG8XtF(cIEeezFy, this.ul9uLJUM, j);
        qcmlacwn.ezDzCv6.HyZdy = new kmRn2Q(new qf9sQXl(cIEeezFy, 1), i2);
        xIoW1C xiow1c = this.ul9uLJUM;
        xiow1c.getClass();
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 1);
        Timeline_DK9QFO ofb4fG = Graphics_yhKfRoIU.ofb4fG(cIEeezFy, xiow1c, j);
        List list = cIEeezFy.f6rOkeW;
        float f = xiow1c.f6rOkeW;
        float f2 = xiow1c.whjgU;
        int i3 = xiow1c.ezDzCv6;
        list.getClass();
        psoBTDn psobtdn = new psoBTDn(list, (f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), f, f2, i3);
        qcmlacwn.ezDzCv6.DeqBrqJkz = new PoseTrack_o4Evb(qf9sqxl, ofb4fG, new o06gP4v(new RYI1CIZ(psobtdn, 1), qf9sqxl, ofb4fG), new G6YF8r(11, new mRYsLmT(psobtdn, qf9sqxl, ofb4fG)), new ljFK2(new QoGMi(list), 1), 12);
        xIoW1C xiow1c2 = this.ul9uLJUM;
        xiow1c2.getClass();
        qcmlacwn.ezDzCv6.nxY6Wnl = new envckJ(new ljFK2(new QoGMi(cIEeezFy.f6rOkeW), 2), new qf9sQXl(cIEeezFy, 1), Graphics_yhKfRoIU.ofb4fG(cIEeezFy, xiow1c2, j));
        qcmlacwn.ezDzCv6.vnhhF08tq = new kmRn2Q(new qf9sQXl(cIEeezFy, 1), 1);
        qcmlacwn.wZgCypW.wG8XtF = true;
        List list2 = MediaCodec_DL0F56nYJ.f6rOkeW;
        qcmlacwn.IexGxNR = MediaCodec_DL0F56nYJ.ul9uLJUM(this.f6rOkeW, i);
        float min = Math.min(this.whjgU, this.ezDzCv6);
        xIoW1C xiow1c3 = this.ul9uLJUM;
        int min2 = Math.min(xiow1c3.f6rOkeW, xiow1c3.whjgU);
        if (min2 < 1) {
            min2 = 1;
        }
        qcmlacwn.ezDzCv6.hnbcH = Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(min / min2, 0.05f, 1.0f));
        qcmlacwn.onSurfaceCreated(null, null);
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int max = Math.max(this.whjgU, this.ezDzCv6);
        int i4 = iArr[0];
        if (i4 <= 0) {
            i4 = 2048;
        }
        if (max > i4) {
            max = i4;
        }
        qcmlacwn.ezDzCv6.RB9Whqf = max;
    }

    public final Bitmap f6rOkeW(Timeline_CIEeezFy cIEeezFy, long j, long j2, int i, QMBjA qMBjA, Uu1AN uu1AN) {
        t1WXl4G t1wxl4g = t1WXl4G.whjgU;
        JFQRMx HFMOOd6dn = t1wxl4g.HFMOOd6dn();
        qMBjA.ul9uLJUM = HFMOOd6dn;
        try {
            Bitmap whjgU = whjgU(cIEeezFy, j, j2, i, qMBjA, uu1AN);
            t1wxl4g.UgSSdblux(HFMOOd6dn);
            return whjgU;
        } catch (Throwable th) {
            t1WXl4G.whjgU.UgSSdblux(HFMOOd6dn);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e1  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.opengl.EGLSurface] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l844Z(Timeline_CIEeezFy cIEeezFy, long j, int i, int i2, String str, QMBjA qMBjA, OeH2scV0n oeH2scV0n, dLG4I dlg4i, int i3, int i4, boolean Ads_z, boolean z2, JFQRMx jFQRMx, int i5) {
        boolean z3;
        GLRender_aj514aF aj514af;
        GLRender_lv1 lv1Var;
        GLRender_qcMlACWN qcmlacwn;
        ?? r11;
        int i6;
        boolean Ads_z4;
        int i7;
        int Ads_i8;
        Long valueOf;
        if (Ads_z) {
            qMBjA.whjgU(cIEeezFy);
        }
        List list = Y8dQu.f6rOkeW;
        Context context = this.f6rOkeW;
        context.getClass();
        if (aXXR203aB.f6rOkeW == null) {
            aXXR203aB.f6rOkeW = context.getApplicationContext();
        }
        int max = Math.max(1, (int) Math.ceil((j / 1000.0d) * i));
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i3, 0, max - 1);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i4 < 0 ? max - Nz1TwXGk : i4, 1, max - Nz1TwXGk);
        int UI_i9 = this.l844Z;
        int i10 = ((UI_i9 % 360) + 360) % 360;
        if (i10 % 90 != 0) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(UI_i9, "output rotation must be a quarter turn, was "));
            return;
        }
        boolean z5 = i10 % org.mozilla.javascript.Context.VERSION_1_8 != 0;
        MediaCodec_GaELp gaELp = new MediaCodec_GaELp(z5 ? this.ezDzCv6 : this.whjgU, z5 ? this.whjgU : this.ezDzCv6, i, i2, str, UI_i9, this.UgSSdblux, z2, jFQRMx, i5);
        try {
            GLRender_lv1 lv1Var2 = new GLRender_lv1(true);
            try {
                EGLSurface createEglSurface = ExportCodecCompatHelper.createEglSurface(lv1Var2, gaELp);
                try {
                    lv1Var2.u7AVZt5(createEglSurface);
                    GLRender_qcMlACWN UgSSdblux = UgSSdblux();
                    int i11 = 1;
                    aj514af = this;
                    try {
                        aj514af.ezDzCv6(UgSSdblux, cIEeezFy, j, 2);
                        GLRender_qcMlACWN qcmlacwn2 = UgSSdblux;
                        try {
                            qcmlacwn2.wZgCypW.YjE2wtb2 = z2;
                            OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                            qcmlacwn2.wZgCypW.JDp16 = new GLRender_yfKa3Cq9(aj514af, oeH2scV0n2);
                            o9GOu o9gou = new o9GOu(aj514af, cIEeezFy, j, i, qMBjA, Ads_z);
                            o9gou.ezDzCv6(qcmlacwn2);
                            SystemClock.elapsedRealtime();
                            int i12 = 0;
                            lv1Var2 = lv1Var2;
                            while (i12 < Nz1TwXGk2) {
                                oeH2scV0n2.f6rOkeW();
                                int i13 = Nz1TwXGk + i12;
                                GLRender_lv1 lv1Var3 = lv1Var2;
                                double d = i13 * 1000.0d;
                                if (i < i11) {
                                    i7 = i11;
                                    Ads_i8 = i7;
                                } else {
                                    i7 = i;
                                    Ads_i8 = i11;
                                }
                                GLRender_qcMlACWN qcmlacwn3 = qcmlacwn2;
                                try {
                                    long floor = (long) Math.floor((d / i7) + 0.5d);
                                    long j2 = floor > j ? j : floor;
                                    qcmlacwn = qcmlacwn3;
                                    try {
                                        int i14 = qcmlacwn.fOimT.get();
                                        o9GOu o9gou2 = o9gou;
                                        boolean whjgU = o9gou2.whjgU(qcmlacwn, i12, j2, aj514af.l844Z, 4000L, oeH2scV0n);
                                        pCMOplmOO(qcmlacwn, whjgU, i14, j2);
                                        if (i13 >= (Nz1TwXGk + Nz1TwXGk2) - 1) {
                                            valueOf = null;
                                        } else {
                                            long floor2 = (long) Math.floor((((r9 + 1) * 1000.0d) / (i < Ads_i8 ? 1 : i)) + 0.5d);
                                            if (floor2 > j) {
                                                floor2 = j;
                                            }
                                            valueOf = Long.valueOf(floor2);
                                        }
                                        if (valueOf != null) {
                                            qcmlacwn.BeCsUfuE(valueOf.longValue());
                                        }
                                        if (!whjgU) {
                                            int i15 = aj514af.ADIKda + 1;
                                            aj514af.ADIKda = i15;
                                            if (i15 <= 30) {
                                                qcmlacwn.wZgCypW.kYyJL6z();
                                            }
                                        }
                                        long j3 = i12;
                                        long j4 = i;
                                        lv1Var = lv1Var3;
                                        try {
                                            boolean submitFrame = ExportCodecCompatHelper.submitFrame(lv1Var, createEglSurface, gaELp, (1000000000 * j3) / j4);
                                            if (jFQRMx != null) {
                                                long j5 = (j3 * 1000000) / j4;
                                                if (!submitFrame) {
                                                    int eglGetError = EGL14.eglGetError();
                                                    EffectDef_ahYTF0COw.u7AVZt5(16);
                                                    String num = Integer.toString(eglGetError, 16);
                                                    num.getClass();
                                                    throw new aE66pd("Encoder surface submission failed at " + j5 + "us: EGL error 0x" + num, null);
                                                }
                                            }
                                            z3 = false;
                                            try {
                                                gaELp.ezDzCv6(false);
                                                i12++;
                                                dlg4i.invoke(Float.valueOf(i12 / Nz1TwXGk2));
                                                oeH2scV0n2 = oeH2scV0n;
                                                lv1Var2 = lv1Var;
                                                qcmlacwn2 = qcmlacwn;
                                                o9gou = o9gou2;
                                                i11 = 1;
                                            } catch (Throwable th) {
                                                th = th;
                                                r11 = createEglSurface;
                                                if ((qcmlacwn != null ? qcmlacwn.CaRhJh1 : z3) > 0) {
                                                    z3 = true;
                                                }
                                                aj514af.AAWjF6fH = z3;
                                                if (qcmlacwn != null) {
                                                    try {
                                                        qcmlacwn.DeqBrqJkz();
                                                    } catch (Throwable unused) {
                                                    }
                                                }
                                                if (r11 != 0 && lv1Var != null) {
                                                    try {
                                                        EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, r11);
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                if (lv1Var != null) {
                                                    try {
                                                        lv1Var.rDKpR1(true);
                                                    } catch (Throwable unused3) {
                                                    }
                                                }
                                                try {
                                                    gaELp.l844Z();
                                                    throw th;
                                                } catch (Throwable unused4) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z3 = false;
                                            r11 = createEglSurface;
                                            if ((qcmlacwn != null ? qcmlacwn.CaRhJh1 : z3) > 0) {
                                            }
                                            aj514af.AAWjF6fH = z3;
                                            if (qcmlacwn != null) {
                                            }
                                            if (r11 != 0) {
                                                EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, r11);
                                            }
                                            if (lv1Var != null) {
                                            }
                                            gaELp.l844Z();
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        lv1Var = lv1Var3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    lv1Var = lv1Var3;
                                    qcmlacwn = qcmlacwn3;
                                }
                            }
                            GLRender_lv1 lv1Var4 = lv1Var2;
                            GLRender_qcMlACWN qcmlacwn4 = qcmlacwn2;
                            ExportCodecCompatHelper.signalEndOfStream(gaELp);
                            gaELp.ezDzCv6(true);
                            int size = MediaCodec_L8WylxF6.AAWjF6fH(qcmlacwn4.DeqBrqJkz, qcmlacwn4.nxY6Wnl).size();
                            int size2 = qcmlacwn4.vnhhF08tq.size();
                            if (size > 0) {
                                String str2 = Ads_z ? "export" : "pre-export";
                                List list2 = cIEeezFy.f6rOkeW;
                                if (list2 == null || !list2.isEmpty()) {
                                    Iterator it = list2.iterator();
                                    i6 = 0;
                                    while (it.hasNext()) {
                                        if ((((wrznDVW) it.next()).ul9uLJUM instanceof FLGIkr) && (i6 = i6 + 1) < 0) {
                                            oq9Xze3p.VIhQS3();
                                            throw null;
                                        }
                                    }
                                } else {
                                    i6 = 0;
                                }
                                int i16 = size - size2;
                                if (i16 < 0) {
                                    i16 = 0;
                                }
                                String str3 = str2 + ": " + size + " Ads_of " + i6 + " video layers failed to decode, " + size2 + " recovered in software, " + i16 + " drawn as nothing";
                                HashSet hashSet = jsGAsd.f6rOkeW;
                                try {
                                    HashSet hashSet2 = jsGAsd.ul9uLJUM;
                                    synchronized (hashSet2) {
                                        if (hashSet2.size() < 6) {
                                            if (hashSet2.add(str3)) {
                                                Ads_z4 = true;
                                            }
                                        }
                                        Ads_z4 = false;
                                    }
                                    if (Ads_z4) {
                                        p2R7XI.f6rOkeW().whjgU(new GWv0u(str3, 1));
                                    }
                                } catch (Throwable unused5) {
                                }
                            }
                            long j6 = aj514af.QVd7WzeM / Nz1TwXGk2;
                            SystemClock.elapsedRealtime();
                            aj514af.AAWjF6fH = qcmlacwn4.CaRhJh1 > 0;
                            try {
                                qcmlacwn4.DeqBrqJkz();
                            } catch (Throwable unused6) {
                            }
                            try {
                                EGL14.eglDestroySurface((EGLDisplay) lv1Var4.AAWjF6fH, createEglSurface);
                            } catch (Throwable unused7) {
                            }
                            try {
                                lv1Var4.rDKpR1(true);
                            } catch (Throwable unused8) {
                            }
                            try {
                                gaELp.l844Z();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            lv1Var = lv1Var2;
                            qcmlacwn = qcmlacwn2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        qcmlacwn = UgSSdblux;
                        lv1Var = lv1Var2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    lv1Var = lv1Var2;
                    z3 = false;
                    aj514af = this;
                    qcmlacwn = null;
                    r11 = createEglSurface;
                }
            } catch (Throwable th8) {
                th = th8;
                lv1Var = lv1Var2;
                z3 = false;
                aj514af = this;
                qcmlacwn = null;
                r11 = qcmlacwn;
                if ((qcmlacwn != null ? qcmlacwn.CaRhJh1 : z3) > 0) {
                }
                aj514af.AAWjF6fH = z3;
                if (qcmlacwn != null) {
                }
                if (r11 != 0) {
                }
                if (lv1Var != null) {
                }
                gaELp.l844Z();
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            z3 = false;
            aj514af = this;
            lv1Var = null;
            qcmlacwn = null;
        }
    }

    public final Bitmap whjgU(Timeline_CIEeezFy cIEeezFy, long j, long j2, int i, QMBjA qMBjA, Uu1AN uu1AN) {
        GLRender_lv1 lv1Var;
        EGLSurface eGLSurface;
        qMBjA.whjgU(cIEeezFy);
        List list = Y8dQu.f6rOkeW;
        Context context = this.f6rOkeW;
        context.getClass();
        if (aXXR203aB.f6rOkeW == null) {
            aXXR203aB.f6rOkeW = context.getApplicationContext();
        }
        GLRender_qcMlACWN qcmlacwn = null;
        try {
            lv1Var = new GLRender_lv1(false);
            try {
                eGLSurface = lv1Var.yzolvGg(this.whjgU, this.ezDzCv6);
                try {
                    lv1Var.u7AVZt5(eGLSurface);
                    GLRender_qcMlACWN UgSSdblux = UgSSdblux();
                    qcmlacwn = UgSSdblux;
                    try {
                        ezDzCv6(qcmlacwn, cIEeezFy, j2, 1);
                        try {
                            UgSSdblux.wZgCypW.JDp16 = new GLRender_Bf9bOH(this, uu1AN, 25);
                            int i2 = UgSSdblux.fOimT.get();
                            o9GOu o9gou = new o9GOu(this, cIEeezFy, j2, i, qMBjA, true);
                            o9gou.ezDzCv6(UgSSdblux);
                            pCMOplmOO(UgSSdblux, o9gou.whjgU(UgSSdblux, 0, j, 0, 10000L, uu1AN), i2, j);
                            Bitmap HFMOOd6dn = HFMOOd6dn();
                            try {
                                UgSSdblux.DeqBrqJkz();
                            } catch (Throwable unused) {
                            }
                            try {
                                EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                            } catch (Throwable unused2) {
                            }
                            try {
                                lv1Var.rDKpR1(true);
                            } catch (Throwable unused3) {
                            }
                            return HFMOOd6dn;
                        } catch (Throwable th) {
                            th = th;
                            qcmlacwn = UgSSdblux;
                            if (qcmlacwn != null) {
                                try {
                                    qcmlacwn.DeqBrqJkz();
                                } catch (Throwable unused4) {
                                }
                            }
                            if (eGLSurface != null && lv1Var != null) {
                                try {
                                    EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                                } catch (Throwable unused5) {
                                }
                            }
                            if (lv1Var == null) {
                                throw th;
                            }
                            try {
                                lv1Var.rDKpR1(true);
                                throw th;
                            } catch (Throwable unused6) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                eGLSurface = null;
            }
        } catch (Throwable th5) {
            th = th5;
            lv1Var = null;
            eGLSurface = null;
        }
    }
}
