package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class k7lr2I {
    public final ArrayList HFMOOd6dn;
    public final int UgSSdblux;
    public final boolean ezDzCv6;
    public final Graphics_VfGLH9F f6rOkeW;
    public final float l844Z;
    public final ArrayList pCMOplmOO;
    public final float ul9uLJUM;
    public final int whjgU;

    public k7lr2I(Graphics_VfGLH9F vfGLH9F, long j, int i, int i2) {
        int i3;
        boolean Ads_z;
        int i4;
        int HFMOOd6dn;
        int i5;
        this.f6rOkeW = vfGLH9F;
        this.whjgU = i;
        if (uj7tU9.AAWjF6fH(j) != 0 || uj7tU9.ADIKda(j) != 0) {
            ZI9iNdU.f6rOkeW("Setting Constraints.minWidth and Constraints.minHeight Net_is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) vfGLH9F.LyrUgTu;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            ycwTdogg ycwtdogg = (ycwTdogg) arrayList2.get(i6);
            tfQrfllm9 tfqrfllm9 = ycwtdogg.f6rOkeW;
            int pCMOplmOO = uj7tU9.pCMOplmOO(j);
            if (uj7tU9.ezDzCv6(j)) {
                i4 = i6;
                HFMOOd6dn = uj7tU9.HFMOOd6dn(j) - ((int) Math.ceil(f));
                if (HFMOOd6dn < 0) {
                    HFMOOd6dn = 0;
                }
            } else {
                i4 = i6;
                HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
            }
            i3 = 0;
            Graphics_V1iwRXBMq v1iwRXBMq = new Graphics_V1iwRXBMq(tfqrfllm9, this.whjgU - i7, i2, WbezOwy.whjgU(0, pCMOplmOO, HFMOOd6dn, 5));
            float whjgU = v1iwRXBMq.whjgU() + f;
            R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
            int Ads_i8 = i7 + r6KShBp3.HFMOOd6dn;
            arrayList.add(new dHZPTyi(v1iwRXBMq, ycwtdogg.whjgU, ycwtdogg.ezDzCv6, i7, Ads_i8, f, whjgU));
            if (!r6KShBp3.ul9uLJUM) {
                if (Ads_i8 == this.whjgU) {
                    i5 = i4;
                    if (i5 != oq9Xze3p.NypfFTf((ArrayList) this.f6rOkeW.LyrUgTu)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = Ads_i8;
                f = whjgU;
            }
            Ads_z = true;
            i7 = Ads_i8;
            f = whjgU;
            break;
        }
        i3 = 0;
        Ads_z = false;
        this.l844Z = f;
        this.UgSSdblux = i7;
        this.ezDzCv6 = Ads_z;
        this.pCMOplmOO = arrayList;
        this.ul9uLJUM = uj7tU9.pCMOplmOO(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int UI_i9 = i3; UI_i9 < size2; UI_i9++) {
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(UI_i9);
            List list = dhzptyi.f6rOkeW.UgSSdblux;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                G47j96X g47j96X = (G47j96X) list.get(i10);
                arrayList4.add(g47j96X != null ? dhzptyi.f6rOkeW(g47j96X) : null);
            }
            kD6XDyk.rinpGNjq6(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.f6rOkeW.QVd7WzeM).size()) {
            int size4 = ((List) this.f6rOkeW.QVd7WzeM).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = BVWVeKmIb.UwABhz(arrayList5, arrayList3);
        }
        this.HFMOOd6dn = arrayList3;
    }

    public final void AAWjF6fH(aj7olK aj7olk, GzURhGOF gzURhGOF, float f, PjpjxCns pjpjxCns, YTBtfvRE4 yTBtfvRE4, AE05qdu aE05qdu, int i) {
        aj7olk.HFMOOd6dn();
        ArrayList arrayList = this.pCMOplmOO;
        if (arrayList.size() <= 1) {
            EffectDef_gFtJR2g0.jFnKp(this, aj7olk, gzURhGOF, f, pjpjxCns, yTBtfvRE4, aE05qdu, i);
        } else if (gzURhGOF instanceof T6lqm57d) {
            EffectDef_gFtJR2g0.jFnKp(this, aj7olk, gzURhGOF, f, pjpjxCns, yTBtfvRE4, aE05qdu, i);
        } else {
            if (!(gzURhGOF instanceof CXmlrGfgV)) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            int size = arrayList.size();
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i2);
                f3 += dhzptyi.f6rOkeW.whjgU();
                f2 = Math.max(f2, dhzptyi.f6rOkeW.ul9uLJUM());
            }
            Shader whjgU = ((CXmlrGfgV) gzURhGOF).whjgU((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
            Matrix matrix = new Matrix();
            whjgU.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                Graphics_V1iwRXBMq v1iwRXBMq = ((dHZPTyi) arrayList.get(i3)).f6rOkeW;
                v1iwRXBMq.HFMOOd6dn(aj7olk, new LfEb3(whjgU, 0), f, pjpjxCns, yTBtfvRE4, aE05qdu, i);
                aj7olk.K9OlLG(TimelineKeyframeEngine.ezDzCv6, v1iwRXBMq.whjgU());
                matrix.setTranslate(TimelineKeyframeEngine.ezDzCv6, -v1iwRXBMq.whjgU());
                whjgU.setLocalMatrix(matrix);
            }
        }
        aj7olk.VqSO4Lt();
    }

    public final void ADIKda(aj7olK aj7olk, long j, PjpjxCns pjpjxCns, YTBtfvRE4 yTBtfvRE4, AE05qdu aE05qdu, int i) {
        aj7olk.HFMOOd6dn();
        ArrayList arrayList = this.pCMOplmOO;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i2);
            dhzptyi.f6rOkeW.UgSSdblux(aj7olk, j, pjpjxCns, yTBtfvRE4, aE05qdu, i);
            aj7olk.K9OlLG(TimelineKeyframeEngine.ezDzCv6, dhzptyi.f6rOkeW.whjgU());
        }
        aj7olk.VqSO4Lt();
    }

    public final void ETXmI(int i) {
        Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) this.f6rOkeW.AAWjF6fH;
        if (i < 0 || i > zmx3Uz2p.AAWjF6fH.length()) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "offset(", ") Net_is out Ads_of bounds [0, ");
            VqSO4Lt.append(zmx3Uz2p.AAWjF6fH.length());
            VqSO4Lt.append(']');
            ZI9iNdU.f6rOkeW(VqSO4Lt.toString());
        }
    }

    public final int HFMOOd6dn(long j) {
        int i = (int) (j & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.u7AVZt5(arrayList, intBitsToFloat));
        int i2 = dhzptyi.ezDzCv6;
        int i3 = dhzptyi.whjgU;
        if (i2 - i3 == 0) {
            return i3;
        }
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat(i) - dhzptyi.UgSSdblux;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        int lineForVertical = r6KShBp3.UgSSdblux.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits))) - r6KShBp3.pCMOplmOO);
        return r6KShBp3.UgSSdblux.getOffsetForHorizontal(lineForVertical, (r6KShBp3.whjgU(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32))) + i3;
    }

    public final void QVd7WzeM(int i) {
        Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) this.f6rOkeW.AAWjF6fH;
        if (i < 0 || i >= zmx3Uz2p.AAWjF6fH.length()) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "offset(", ") Net_is out Ads_of bounds [0, ");
            VqSO4Lt.append(zmx3Uz2p.AAWjF6fH.length());
            VqSO4Lt.append(')');
            ZI9iNdU.f6rOkeW(VqSO4Lt.toString());
        }
    }

    public final float UgSSdblux(int i) {
        yzolvGg(i);
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        return v1iwRXBMq.ul9uLJUM.HFMOOd6dn(i - dhzptyi.ul9uLJUM) + dhzptyi.UgSSdblux;
    }

    public final int ezDzCv6(int i, boolean Ads_z) {
        int UgSSdblux;
        yzolvGg(i);
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int i2 = i - dhzptyi.ul9uLJUM;
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        if (Ads_z) {
            Layout layout = r6KShBp3.UgSSdblux;
            Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
            if (layout.getEllipsisCount(i2) <= 0 || r6KShBp3.whjgU != TextUtils.TruncateAt.END) {
                Graphics_VfGLH9F ezDzCv6 = r6KShBp3.ezDzCv6();
                Layout layout2 = (Layout) ezDzCv6.AAWjF6fH;
                UgSSdblux = ezDzCv6.wZgCypW(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                UgSSdblux = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            UgSSdblux = r6KShBp3.UgSSdblux(i2);
        }
        return UgSSdblux + dhzptyi.whjgU;
    }

    public final void f6rOkeW(long j, float[] fArr) {
        QVd7WzeM(daAp3zg.UgSSdblux(j));
        ETXmI(daAp3zg.l844Z(j));
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = 0;
        EffectDef_uz.nccOKIk2y(this.pCMOplmOO, j, new Graphics_GAs1bXeO(j, fArr, xfipftt, new DataModel_aPtHE()));
    }

    public final int l844Z(float f) {
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.u7AVZt5(arrayList, f));
        int i = dhzptyi.ezDzCv6 - dhzptyi.whjgU;
        int i2 = dhzptyi.ul9uLJUM;
        if (i == 0) {
            return i2;
        }
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        float f2 = f - dhzptyi.UgSSdblux;
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        return r6KShBp3.UgSSdblux.getLineForVertical(((int) f2) - r6KShBp3.pCMOplmOO) + i2;
    }

    public final long pCMOplmOO(G47j96X g47j96X, int i, MLInfer_w0AmcI w0amci) {
        long j;
        long j2;
        float f = g47j96X.whjgU;
        ArrayList arrayList = this.pCMOplmOO;
        int u7AVZt5 = EffectDef_uz.u7AVZt5(arrayList, f);
        float f2 = ((dHZPTyi) arrayList.get(u7AVZt5)).HFMOOd6dn;
        float f3 = g47j96X.ul9uLJUM;
        if (f2 >= f3 || u7AVZt5 == oq9Xze3p.NypfFTf(arrayList)) {
            dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(u7AVZt5);
            return dhzptyi.whjgU(dhzptyi.f6rOkeW.ezDzCv6(dhzptyi.ezDzCv6(g47j96X), i, w0amci), true);
        }
        int u7AVZt52 = EffectDef_uz.u7AVZt5(arrayList, f3);
        long j3 = daAp3zg.whjgU;
        while (true) {
            j = daAp3zg.whjgU;
            if (!daAp3zg.whjgU(j3, j) || u7AVZt5 > u7AVZt52) {
                break;
            }
            dHZPTyi dhzptyi2 = (dHZPTyi) arrayList.get(u7AVZt5);
            j3 = dhzptyi2.whjgU(dhzptyi2.f6rOkeW.ezDzCv6(dhzptyi2.ezDzCv6(g47j96X), i, w0amci), true);
            u7AVZt5++;
        }
        if (daAp3zg.whjgU(j3, j)) {
            return j;
        }
        while (true) {
            j2 = daAp3zg.whjgU;
            if (!daAp3zg.whjgU(j, j2) || u7AVZt5 > u7AVZt52) {
                break;
            }
            dHZPTyi dhzptyi3 = (dHZPTyi) arrayList.get(u7AVZt52);
            j = dhzptyi3.whjgU(dhzptyi3.f6rOkeW.ezDzCv6(dhzptyi3.ezDzCv6(g47j96X), i, w0amci), true);
            u7AVZt52--;
        }
        return daAp3zg.whjgU(j, j2) ? j3 : PoseTrack_ATPsxy9L.HFMOOd6dn((int) (j3 >> 32), (int) (4294967295L & j));
    }

    public final int ul9uLJUM(int i) {
        int length = ((Zmx3Uz2p) this.f6rOkeW.AAWjF6fH).AAWjF6fH.length();
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i >= length ? oq9Xze3p.NypfFTf(arrayList) : i < 0 ? 0 : EffectDef_uz.LjzdkTaiR(arrayList, i));
        return dhzptyi.f6rOkeW.ul9uLJUM.UgSSdblux.getLineForOffset(dhzptyi.ul9uLJUM(i)) + dhzptyi.ul9uLJUM;
    }

    public final float whjgU(int i) {
        yzolvGg(i);
        ArrayList arrayList = this.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        return v1iwRXBMq.ul9uLJUM.l844Z(i - dhzptyi.ul9uLJUM) + dhzptyi.UgSSdblux;
    }

    public final void yzolvGg(int i) {
        boolean Ads_z = false;
        int i2 = this.UgSSdblux;
        if (i >= 0 && i < i2) {
            Ads_z = true;
        }
        if (Ads_z) {
            return;
        }
        ZI9iNdU.f6rOkeW("lineIndex(" + i + ") Net_is out Ads_of bounds [0, " + i2 + ')');
    }
}
