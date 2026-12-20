package defpackage;

import android.view.ViewParent;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c4e4WJvLo implements BRiN4vv {
    public final Rj2299 AAWjF6fH;
    public OScF1WZ ADIKda;
    public HZG6iE9 ETXmI;
    public final Graphics_x1Yof7A QVd7WzeM;
    public float[] VqSO4Lt;
    public EffectDef_ZbzY8 kYyJL6z;
    public boolean nccOKIk2y;
    public boolean qLct9R1Ik;
    public boolean u7AVZt5;
    public int v1apS;
    public boolean wG8XtF;
    public boolean wZgCypW;
    public OeH2scV0n yzolvGg;
    public long LyrUgTu = 9223372034707292159L;
    public final float[] K9OlLG = NpRM5k.f6rOkeW();
    public RIs4oPKOG rj2oTU = EffectDef_b22.ul9uLJUM();
    public bf7HG rGxYDgGQl = bf7HG.ADIKda;
    public final IPZeZUvD1 O6GpiiET = new IPZeZUvD1();
    public long LjzdkTaiR = FdqY23.whjgU;
    public boolean efpUr = true;
    public final PoseTrack_mJxlXbh YjE2wtb2 = new PoseTrack_mJxlXbh(13, this);

    public c4e4WJvLo(OScF1WZ oScF1WZ, Rj2299 rj2299, Graphics_x1Yof7A x1yof7a, HZG6iE9 hZG6iE9, OeH2scV0n oeH2scV0n) {
        this.ADIKda = oScF1WZ;
        this.AAWjF6fH = rj2299;
        this.QVd7WzeM = x1yof7a;
        this.ETXmI = hZG6iE9;
        this.yzolvGg = oeH2scV0n;
    }

    public final void HFMOOd6dn() {
        if (this.qLct9R1Ik) {
            if (!FdqY23.f6rOkeW(this.LjzdkTaiR, FdqY23.whjgU) && !YycEtMW9G.f6rOkeW(this.ADIKda.O6GpiiET, this.LyrUgTu)) {
                OScF1WZ oScF1WZ = this.ADIKda;
                float intBitsToFloat = Float.intBitsToFloat((int) (this.LjzdkTaiR >> 32)) * ((int) (this.LyrUgTu >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (this.LjzdkTaiR & 4294967295L)) * ((int) (this.LyrUgTu & 4294967295L));
                long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                if (!GXIrryl0.ul9uLJUM(oScF1WZ.v1apS, floatToRawIntBits)) {
                    oScF1WZ.v1apS = floatToRawIntBits;
                    oScF1WZ.f6rOkeW.O6GpiiET(floatToRawIntBits);
                }
            }
            this.ADIKda.UgSSdblux(this.rj2oTU, this.rGxYDgGQl, this.LyrUgTu, this.YjE2wtb2);
            UgSSdblux(false);
        }
    }

    public final void UgSSdblux(boolean Ads_z) {
        if (Ads_z != this.qLct9R1Ik) {
            this.qLct9R1Ik = Ads_z;
            Graphics_x1Yof7A x1yof7a = this.QVd7WzeM;
            ArrayList arrayList = x1yof7a.rDKpR1;
            boolean z2 = x1yof7a.j8bBm6Bc;
            if (!Ads_z) {
                if (z2) {
                    return;
                }
                arrayList.remove(this);
                ArrayList arrayList2 = x1yof7a.lfEweIeJ;
                if (arrayList2 != null) {
                    arrayList2.remove(this);
                    return;
                }
                return;
            }
            if (!z2) {
                arrayList.add(this);
                return;
            }
            ArrayList arrayList3 = x1yof7a.lfEweIeJ;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                x1yof7a.lfEweIeJ = arrayList3;
            }
            arrayList3.add(this);
        }
    }

    public final void ezDzCv6() {
        if (this.qLct9R1Ik || this.wZgCypW) {
            return;
        }
        this.QVd7WzeM.invalidate();
        UgSSdblux(true);
    }

    public final float[] f6rOkeW() {
        float[] fArr = this.VqSO4Lt;
        if (fArr == null) {
            fArr = NpRM5k.f6rOkeW();
            this.VqSO4Lt = fArr;
        }
        if (this.nccOKIk2y) {
            this.nccOKIk2y = false;
            float[] whjgU = whjgU();
            if (this.efpUr) {
                return whjgU;
            }
            if (!EffectDef_q6Jrxn.u7AVZt5(whjgU, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArr[0])) {
            return null;
        }
        return fArr;
    }

    public final void l844Z(long j) {
        if (YycEtMW9G.f6rOkeW(j, this.LyrUgTu)) {
            return;
        }
        Graphics_x1Yof7A x1yof7a = this.QVd7WzeM;
        if (x1yof7a.LyrUgTu) {
            x1yof7a.IexGxNR(-4.0f);
        }
        this.LyrUgTu = j;
        ezDzCv6();
    }

    public final void ul9uLJUM(long j) {
        Graphics_x1Yof7A x1yof7a = this.QVd7WzeM;
        if (x1yof7a.LyrUgTu) {
            x1yof7a.IexGxNR(-4.0f);
        }
        OScF1WZ oScF1WZ = this.ADIKda;
        if (!Lk9JHt1hY.f6rOkeW(oScF1WZ.rGxYDgGQl, j)) {
            oScF1WZ.rGxYDgGQl = j;
            oScF1WZ.f6rOkeW.wDcZsq(oScF1WZ.O6GpiiET, (int) (j >> 32), (int) (j & 4294967295L));
        }
        ViewParent parent = x1yof7a.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(x1yof7a, x1yof7a);
        }
    }

    public final float[] whjgU() {
        boolean Ads_z = this.u7AVZt5;
        float[] fArr = this.K9OlLG;
        if (Ads_z) {
            OScF1WZ oScF1WZ = this.ADIKda;
            long j = oScF1WZ.v1apS;
            lsxuA6Zu lsxua6zu = oScF1WZ.f6rOkeW;
            if ((9223372034707292159L & j) == 9205357640488583168L) {
                j = EffectDef_naDfNLY.VqSO4Lt(EffectDef_VVuLd.w1oFEcp8(this.LyrUgTu));
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            float JDp16 = lsxua6zu.JDp16();
            float kYyJL6z = lsxua6zu.kYyJL6z();
            float l844Z = lsxua6zu.l844Z();
            float ezDzCv6 = lsxua6zu.ezDzCv6();
            float ul9uLJUM = lsxua6zu.ul9uLJUM();
            float f6rOkeW = lsxua6zu.f6rOkeW();
            float HFMOOd6dn = lsxua6zu.HFMOOd6dn();
            double d = l844Z * 0.017453292519943295d;
            float sin = (float) Math.sin(d);
            float cos = (float) Math.cos(d);
            float f = -sin;
            float f2 = (kYyJL6z * cos) - (1.0f * sin);
            float f3 = (1.0f * cos) + (kYyJL6z * sin);
            double d2 = ezDzCv6 * 0.017453292519943295d;
            float sin2 = (float) Math.sin(d2);
            float cos2 = (float) Math.cos(d2);
            float f4 = -sin2;
            float f5 = sin * sin2;
            float f6 = sin * cos2;
            float UI_f7 = cos * sin2;
            float f8 = cos * cos2;
            float Ads_f9 = (f3 * sin2) + (JDp16 * cos2);
            float f10 = (f3 * cos2) + ((-JDp16) * sin2);
            double d3 = ul9uLJUM * 0.017453292519943295d;
            float sin3 = (float) Math.sin(d3);
            float cos3 = (float) Math.cos(d3);
            float f11 = -sin3;
            float f12 = (cos3 * f5) + (f11 * cos2);
            float f13 = ((f5 * sin3) + (cos2 * cos3)) * f6rOkeW;
            float f14 = sin3 * cos * f6rOkeW;
            float f15 = ((sin3 * f6) + (cos3 * f4)) * f6rOkeW;
            float f16 = f12 * HFMOOd6dn;
            float f17 = cos * cos3 * HFMOOd6dn;
            float f18 = ((cos3 * f6) + (f11 * f4)) * HFMOOd6dn;
            float f19 = UI_f7 * 1.0f;
            float f20 = f * 1.0f;
            float f21 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f13;
                fArr[1] = f14;
                fArr[2] = f15;
                fArr[3] = 0.0f;
                fArr[4] = f16;
                fArr[5] = f17;
                fArr[6] = f18;
                fArr[7] = 0.0f;
                fArr[8] = f19;
                fArr[9] = f20;
                fArr[10] = f21;
                fArr[11] = 0.0f;
                float f22 = -intBitsToFloat;
                fArr[12] = ((f13 * f22) - (intBitsToFloat2 * f16)) + Ads_f9 + intBitsToFloat;
                fArr[13] = ((f14 * f22) - (intBitsToFloat2 * f17)) + f2 + intBitsToFloat2;
                fArr[14] = ((f22 * f15) - (intBitsToFloat2 * f18)) + f10;
                fArr[15] = 1.0f;
            }
            this.u7AVZt5 = false;
            this.efpUr = EffectDef_P7QN3tBz.YjE2wtb2(fArr);
        }
        return fArr;
    }
}
