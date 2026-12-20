package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public final class OScF1WZ {
    public float AAWjF6fH;
    public OEaAD ETXmI;
    public Graphics_o35Jb K9OlLG;
    public boolean LjzdkTaiR;
    public boolean LyrUgTu;
    public long O6GpiiET;
    public EffectDef_ZbzY8 QVd7WzeM;
    public Outline UgSSdblux;
    public int VqSO4Lt;
    public final lsxuA6Zu f6rOkeW;
    public RectF kYyJL6z;
    public long rGxYDgGQl;
    public boolean rj2oTU;
    public long v1apS;
    public IPZeZUvD1 wZgCypW;
    public OEaAD yzolvGg;
    public RIs4oPKOG whjgU = EffectDef_q6Jrxn.whjgU;
    public bf7HG ezDzCv6 = bf7HG.ADIKda;
    public dLG4I ul9uLJUM = UI_dYqxin.ETXmI;
    public final PoseTrack_mJxlXbh l844Z = new PoseTrack_mJxlXbh(12, this);
    public boolean HFMOOd6dn = true;
    public long pCMOplmOO = 0;
    public long ADIKda = 9205357640488583168L;
    public final UI_iu0 qLct9R1Ik = new UI_iu0();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        lowerCase.equals("robolectric");
    }

    public OScF1WZ(lsxuA6Zu lsxua6zu) {
        this.f6rOkeW = lsxua6zu;
        lsxua6zu.lfEweIeJ(false);
        this.rGxYDgGQl = 0L;
        this.O6GpiiET = 0L;
        this.v1apS = 9205357640488583168L;
    }

    public final void HFMOOd6dn(float f, long j, long j2) {
        if (GXIrryl0.ul9uLJUM(this.pCMOplmOO, j) && gGXc3OEx.f6rOkeW(this.ADIKda, j2) && this.AAWjF6fH == f && this.ETXmI == null) {
            return;
        }
        this.QVd7WzeM = null;
        this.ETXmI = null;
        this.HFMOOd6dn = true;
        this.LyrUgTu = false;
        this.pCMOplmOO = j;
        this.ADIKda = j2;
        this.AAWjF6fH = f;
        f6rOkeW();
    }

    public final void UgSSdblux(RIs4oPKOG rIs4oPKOG, bf7HG bf7hg, long j, dLG4I dlg4i) {
        boolean f6rOkeW = YycEtMW9G.f6rOkeW(this.O6GpiiET, j);
        lsxuA6Zu lsxua6zu = this.f6rOkeW;
        if (!f6rOkeW) {
            this.O6GpiiET = j;
            long j2 = this.rGxYDgGQl;
            lsxua6zu.wDcZsq(j, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            if (this.ADIKda == 9205357640488583168L) {
                this.HFMOOd6dn = true;
                f6rOkeW();
            }
        }
        this.whjgU = rIs4oPKOG;
        this.ezDzCv6 = bf7hg;
        this.ul9uLJUM = dlg4i;
        lsxua6zu.j8bBm6Bc(rIs4oPKOG, bf7hg, this, this.l844Z);
    }

    public final void ezDzCv6(GH189hEdB gH189hEdB) {
        UI_iu0 iu0Var = this.qLct9R1Ik;
        iu0Var.QVd7WzeM = (OScF1WZ) iu0Var.AAWjF6fH;
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) iu0Var.ETXmI;
        if (kbp5XgXS7 != null && kbp5XgXS7.pCMOplmOO()) {
            Kbp5XgXS7 kbp5XgXS72 = (Kbp5XgXS7) iu0Var.yzolvGg;
            if (kbp5XgXS72 == null) {
                Kbp5XgXS7 kbp5XgXS73 = CftwEg.f6rOkeW;
                kbp5XgXS72 = new Kbp5XgXS7();
                iu0Var.yzolvGg = kbp5XgXS72;
            }
            kbp5XgXS72.AAWjF6fH(kbp5XgXS7);
            kbp5XgXS7.whjgU();
        }
        iu0Var.ADIKda = true;
        this.ul9uLJUM.invoke(gH189hEdB);
        iu0Var.ADIKda = false;
        OScF1WZ oScF1WZ = (OScF1WZ) iu0Var.QVd7WzeM;
        if (oScF1WZ != null) {
            oScF1WZ.l844Z();
        }
        Kbp5XgXS7 kbp5XgXS74 = (Kbp5XgXS7) iu0Var.yzolvGg;
        if (kbp5XgXS74 == null || !kbp5XgXS74.pCMOplmOO()) {
            return;
        }
        Object[] objArr = kbp5XgXS74.whjgU;
        long[] jArr = kbp5XgXS74.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((OScF1WZ) objArr[(i << 3) + i3]).l844Z();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        kbp5XgXS74.whjgU();
    }

    public final void f6rOkeW() {
        Outline outline;
        if (this.HFMOOd6dn) {
            boolean Ads_z = this.LjzdkTaiR;
            Outline outline2 = null;
            lsxuA6Zu lsxua6zu = this.f6rOkeW;
            if (Ads_z || lsxua6zu.DeqBrqJkz() > TimelineKeyframeEngine.ezDzCv6) {
                OEaAD oEaAD = this.ETXmI;
                if (oEaAD != null) {
                    RectF rectF = this.kYyJL6z;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.kYyJL6z = rectF;
                    }
                    boolean z2 = oEaAD instanceof OEaAD;
                    if (!z2) {
                        MLInfer_w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = oEaAD.f6rOkeW;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.UgSSdblux;
                        if (outline == null) {
                            outline = new Outline();
                            this.UgSSdblux = outline;
                        }
                        if (i >= 30) {
                            if (!z2) {
                                MLInfer_w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setPath(path);
                        } else {
                            if (!z2) {
                                MLInfer_w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Path");
                                return;
                            }
                            outline.setConvexPath(path);
                        }
                        this.LyrUgTu = !outline.canClip();
                    } else {
                        Outline outline3 = this.UgSSdblux;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.LyrUgTu = true;
                        outline = null;
                    }
                    this.ETXmI = oEaAD;
                    if (outline != null) {
                        outline.setAlpha(lsxua6zu.UgSSdblux());
                        outline2 = outline;
                    }
                    lsxua6zu.yzolvGg(outline2, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.LyrUgTu && this.LjzdkTaiR) {
                        lsxua6zu.lfEweIeJ(false);
                        lsxua6zu.wZgCypW();
                    } else {
                        lsxua6zu.lfEweIeJ(this.LjzdkTaiR);
                    }
                } else {
                    lsxua6zu.lfEweIeJ(this.LjzdkTaiR);
                    Outline outline4 = this.UgSSdblux;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.UgSSdblux = outline4;
                    }
                    Outline outline5 = outline4;
                    long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(this.O6GpiiET);
                    long j = this.pCMOplmOO;
                    long j2 = this.ADIKda;
                    if (j2 != 9205357640488583168L) {
                        w1oFEcp8 = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (w1oFEcp8 >> 32);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)) + Float.intBitsToFloat(i3)), this.AAWjF6fH);
                    outline5.setAlpha(lsxua6zu.UgSSdblux());
                    lsxua6zu.yzolvGg(outline5, (4294967295L & Math.round(Float.intBitsToFloat(r15))) | (Math.round(Float.intBitsToFloat(i4)) << 32));
                }
            } else {
                lsxua6zu.lfEweIeJ(false);
                lsxua6zu.yzolvGg(null, 0L);
            }
        }
        this.HFMOOd6dn = false;
    }

    public final void l844Z() {
        this.VqSO4Lt--;
        whjgU();
    }

    public final EffectDef_ZbzY8 ul9uLJUM() {
        EffectDef_ZbzY8 f0t4eu;
        EffectDef_ZbzY8 zbzY8 = this.QVd7WzeM;
        OEaAD oEaAD = this.ETXmI;
        if (zbzY8 != null) {
            return zbzY8;
        }
        if (oEaAD != null) {
            esWKYGPM eswkygpm = new esWKYGPM(oEaAD);
            this.QVd7WzeM = eswkygpm;
            return eswkygpm;
        }
        long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(this.O6GpiiET);
        long j = this.pCMOplmOO;
        long j2 = this.ADIKda;
        if (j2 != 9205357640488583168L) {
            w1oFEcp8 = j2;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (w1oFEcp8 >> 32)) + intBitsToFloat;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (w1oFEcp8 & 4294967295L)) + intBitsToFloat2;
        if (this.AAWjF6fH > TimelineKeyframeEngine.ezDzCv6) {
            long floatToRawIntBits = (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L);
            f0t4eu = new C1gnnE(PoseTrack_qaKvrPKX.ul9uLJUM(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))));
        } else {
            f0t4eu = new f0T4Eu(new G47j96X(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4));
        }
        this.QVd7WzeM = f0t4eu;
        return f0t4eu;
    }

    public final void whjgU() {
        if (this.rj2oTU && this.VqSO4Lt == 0) {
            UI_iu0 iu0Var = this.qLct9R1Ik;
            OScF1WZ oScF1WZ = (OScF1WZ) iu0Var.AAWjF6fH;
            if (oScF1WZ != null) {
                oScF1WZ.l844Z();
                iu0Var.AAWjF6fH = null;
            }
            Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) iu0Var.ETXmI;
            if (kbp5XgXS7 != null) {
                Object[] objArr = kbp5XgXS7.whjgU;
                long[] jArr = kbp5XgXS7.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((OScF1WZ) objArr[(i << 3) + i3]).l844Z();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                kbp5XgXS7.whjgU();
            }
            this.f6rOkeW.wZgCypW();
        }
    }
}
