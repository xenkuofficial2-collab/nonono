package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class QM13DLl5f {
    public final ArrayList UgSSdblux;
    public final long ezDzCv6;
    public final z3U0iR f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final k7lr2I whjgU;

    public QM13DLl5f(z3U0iR z3u0ir, k7lr2I k7lr2i, long j) {
        this.f6rOkeW = z3u0ir;
        this.whjgU = k7lr2i;
        this.ezDzCv6 = j;
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        boolean isEmpty = arrayList.isEmpty();
        float f = TimelineKeyframeEngine.ezDzCv6;
        this.ul9uLJUM = isEmpty ? 0.0f : ((dHZPTyi) arrayList.get(0)).f6rOkeW.ul9uLJUM.ul9uLJUM(0);
        if (!arrayList.isEmpty()) {
            dHZPTyi dhzptyi = (dHZPTyi) BVWVeKmIb.Kw4VCW3(arrayList);
            f = dhzptyi.f6rOkeW.ul9uLJUM.ul9uLJUM(r4.HFMOOd6dn - 1) + dhzptyi.UgSSdblux;
        }
        this.l844Z = f;
        this.UgSSdblux = k7lr2i.HFMOOd6dn;
    }

    public final long AAWjF6fH(int i) {
        int ETXmI;
        int i2;
        int AAWjF6fH;
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.ETXmI(i);
        int length = ((Zmx3Uz2p) k7lr2i.f6rOkeW.AAWjF6fH).AAWjF6fH.length();
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i == length ? oq9Xze3p.NypfFTf(arrayList) : EffectDef_uz.LjzdkTaiR(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int ul9uLJUM = dhzptyi.ul9uLJUM(i);
        UI_gvdXcGa4 AAWjF6fH2 = v1iwRXBMq.ul9uLJUM.AAWjF6fH();
        if (AAWjF6fH2.ADIKda(AAWjF6fH2.ETXmI(ul9uLJUM))) {
            AAWjF6fH2.whjgU(ul9uLJUM);
            ETXmI = ul9uLJUM;
            while (ETXmI != -1 && (!AAWjF6fH2.ADIKda(ETXmI) || AAWjF6fH2.l844Z(ETXmI))) {
                ETXmI = AAWjF6fH2.ETXmI(ETXmI);
            }
        } else {
            AAWjF6fH2.whjgU(ul9uLJUM);
            ETXmI = AAWjF6fH2.pCMOplmOO(ul9uLJUM) ? (!AAWjF6fH2.UgSSdblux(ul9uLJUM) || AAWjF6fH2.ul9uLJUM(ul9uLJUM)) ? AAWjF6fH2.ETXmI(ul9uLJUM) : ul9uLJUM : AAWjF6fH2.ul9uLJUM(ul9uLJUM) ? AAWjF6fH2.ETXmI(ul9uLJUM) : -1;
        }
        if (ETXmI == -1) {
            ETXmI = ul9uLJUM;
        }
        if (AAWjF6fH2.l844Z(AAWjF6fH2.AAWjF6fH(ul9uLJUM))) {
            AAWjF6fH2.whjgU(ul9uLJUM);
            i2 = ul9uLJUM;
            while (i2 != -1 && (AAWjF6fH2.ADIKda(i2) || !AAWjF6fH2.l844Z(i2))) {
                i2 = AAWjF6fH2.AAWjF6fH(i2);
            }
        } else {
            AAWjF6fH2.whjgU(ul9uLJUM);
            if (AAWjF6fH2.ul9uLJUM(ul9uLJUM)) {
                if (!AAWjF6fH2.UgSSdblux(ul9uLJUM) || AAWjF6fH2.pCMOplmOO(ul9uLJUM)) {
                    AAWjF6fH = AAWjF6fH2.AAWjF6fH(ul9uLJUM);
                    i2 = AAWjF6fH;
                } else {
                    i2 = ul9uLJUM;
                }
            } else if (AAWjF6fH2.pCMOplmOO(ul9uLJUM)) {
                AAWjF6fH = AAWjF6fH2.AAWjF6fH(ul9uLJUM);
                i2 = AAWjF6fH;
            } else {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            ul9uLJUM = i2;
        }
        return dhzptyi.whjgU(PoseTrack_ATPsxy9L.HFMOOd6dn(ETXmI, ul9uLJUM), false);
    }

    public final OEaAD ADIKda(int i, int i2) {
        k7lr2I k7lr2i = this.whjgU;
        Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) k7lr2i.f6rOkeW.AAWjF6fH;
        if (i < 0 || i > i2 || i2 > zmx3Uz2p.AAWjF6fH.length()) {
            StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("Start(", ") or End(", i, ") Net_is out Ads_of range [0..", i2);
            qLct9R1Ik.append(zmx3Uz2p.AAWjF6fH.length());
            qLct9R1Ik.append("), or start > end!");
            ZI9iNdU.f6rOkeW(qLct9R1Ik.toString());
        }
        if (i == i2) {
            return Z4fwu.f6rOkeW();
        }
        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
        EffectDef_uz.nccOKIk2y(k7lr2i.pCMOplmOO, PoseTrack_ATPsxy9L.HFMOOd6dn(i, i2), new S69OETvCT(f6rOkeW, i, i2, 2));
        return f6rOkeW;
    }

    public final int HFMOOd6dn(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.yzolvGg(i);
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        return v1iwRXBMq.ul9uLJUM.UgSSdblux.getLineStart(i - dhzptyi.ul9uLJUM) + dhzptyi.whjgU;
    }

    public final boolean QVd7WzeM(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.yzolvGg(i);
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        Layout layout = ((dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i))).f6rOkeW.ul9uLJUM.UgSSdblux;
        Graphics_HlFwR hlFwR = vy5pP5.f6rOkeW;
        return layout.getEllipsisCount(i) > 0;
    }

    public final float UgSSdblux(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.yzolvGg(i);
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int i2 = i - dhzptyi.ul9uLJUM;
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        return r6KShBp3.UgSSdblux.getLineRight(i2) + (i2 == r6KShBp3.HFMOOd6dn + (-1) ? r6KShBp3.QVd7WzeM : TimelineKeyframeEngine.ezDzCv6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QM13DLl5f) {
            QM13DLl5f qM13DLl5f = (QM13DLl5f) obj;
            if (EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, qM13DLl5f.f6rOkeW) && this.whjgU == qM13DLl5f.whjgU && YycEtMW9G.f6rOkeW(this.ezDzCv6, qM13DLl5f.ezDzCv6) && this.ul9uLJUM == qM13DLl5f.ul9uLJUM && this.l844Z == qM13DLl5f.l844Z && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, qM13DLl5f.UgSSdblux)) {
                return true;
            }
        }
        return false;
    }

    public final G47j96X ezDzCv6(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.ETXmI(i);
        int length = ((Zmx3Uz2p) k7lr2i.f6rOkeW.AAWjF6fH).AAWjF6fH.length();
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i == length ? oq9Xze3p.NypfFTf(arrayList) : EffectDef_uz.LjzdkTaiR(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int ul9uLJUM = dhzptyi.ul9uLJUM(i);
        CharSequence charSequence = v1iwRXBMq.l844Z;
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        if (ul9uLJUM < 0 || ul9uLJUM > charSequence.length()) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(ul9uLJUM, "offset(", ") Net_is out Ads_of bounds [0,");
            VqSO4Lt.append(charSequence.length());
            VqSO4Lt.append(']');
            ZI9iNdU.f6rOkeW(VqSO4Lt.toString());
        }
        float pCMOplmOO = r6KShBp3.pCMOplmOO(ul9uLJUM, false);
        int lineForOffset = r6KShBp3.UgSSdblux.getLineForOffset(ul9uLJUM);
        return dhzptyi.f6rOkeW(new G47j96X(pCMOplmOO, r6KShBp3.HFMOOd6dn(lineForOffset), pCMOplmOO, r6KShBp3.l844Z(lineForOffset)));
    }

    public final fu4co f6rOkeW(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.ETXmI(i);
        int length = ((Zmx3Uz2p) k7lr2i.f6rOkeW.AAWjF6fH).AAWjF6fH.length();
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i == length ? oq9Xze3p.NypfFTf(arrayList) : EffectDef_uz.LjzdkTaiR(arrayList, i));
        return dhzptyi.f6rOkeW.ul9uLJUM.UgSSdblux.isRtlCharAt(dhzptyi.ul9uLJUM(i)) ? fu4co.AAWjF6fH : fu4co.ADIKda;
    }

    public final int hashCode() {
        return this.UgSSdblux.hashCode() + lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, x81uH1X.UgSSdblux(this.ezDzCv6, (this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final float l844Z(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.yzolvGg(i);
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.kYyJL6z(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int i2 = i - dhzptyi.ul9uLJUM;
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        return r6KShBp3.UgSSdblux.getLineLeft(i2) + (i2 == r6KShBp3.HFMOOd6dn + (-1) ? r6KShBp3.AAWjF6fH : TimelineKeyframeEngine.ezDzCv6);
    }

    public final fu4co pCMOplmOO(int i) {
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.ETXmI(i);
        int length = ((Zmx3Uz2p) k7lr2i.f6rOkeW.AAWjF6fH).AAWjF6fH.length();
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(i == length ? oq9Xze3p.NypfFTf(arrayList) : EffectDef_uz.LjzdkTaiR(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int ul9uLJUM = dhzptyi.ul9uLJUM(i);
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        return r6KShBp3.UgSSdblux.getParagraphDirection(r6KShBp3.UgSSdblux.getLineForOffset(ul9uLJUM)) == 1 ? fu4co.ADIKda : fu4co.AAWjF6fH;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f6rOkeW + ", multiParagraph=" + this.whjgU + ", size=" + ((Object) YycEtMW9G.whjgU(this.ezDzCv6)) + ", firstBaseline=" + this.ul9uLJUM + ", lastBaseline=" + this.l844Z + ", placeholderRects=" + this.UgSSdblux + ')';
    }

    public final boolean ul9uLJUM() {
        long j = this.ezDzCv6;
        float f = (int) (j >> 32);
        k7lr2I k7lr2i = this.whjgU;
        return f < k7lr2i.ul9uLJUM || k7lr2i.ezDzCv6 || ((float) ((int) (j & 4294967295L))) < k7lr2i.l844Z;
    }

    public final G47j96X whjgU(int i) {
        float ADIKda;
        float ADIKda2;
        float pCMOplmOO;
        float pCMOplmOO2;
        k7lr2I k7lr2i = this.whjgU;
        k7lr2i.QVd7WzeM(i);
        ArrayList arrayList = k7lr2i.pCMOplmOO;
        dHZPTyi dhzptyi = (dHZPTyi) arrayList.get(EffectDef_uz.LjzdkTaiR(arrayList, i));
        Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
        int ul9uLJUM = dhzptyi.ul9uLJUM(i);
        CharSequence charSequence = v1iwRXBMq.l844Z;
        if (ul9uLJUM < 0 || ul9uLJUM >= charSequence.length()) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(ul9uLJUM, "offset(", ") Net_is out Ads_of bounds [0,");
            VqSO4Lt.append(charSequence.length());
            VqSO4Lt.append(')');
            ZI9iNdU.f6rOkeW(VqSO4Lt.toString());
        }
        R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
        Layout layout = r6KShBp3.UgSSdblux;
        int lineForOffset = layout.getLineForOffset(ul9uLJUM);
        float HFMOOd6dn = r6KShBp3.HFMOOd6dn(lineForOffset);
        float l844Z = r6KShBp3.l844Z(lineForOffset);
        boolean Ads_z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(ul9uLJUM);
        if (!Ads_z || isRtlCharAt) {
            if (Ads_z && isRtlCharAt) {
                pCMOplmOO = r6KShBp3.ADIKda(ul9uLJUM, false);
                pCMOplmOO2 = r6KShBp3.ADIKda(ul9uLJUM + 1, true);
            } else if (isRtlCharAt) {
                pCMOplmOO = r6KShBp3.pCMOplmOO(ul9uLJUM, false);
                pCMOplmOO2 = r6KShBp3.pCMOplmOO(ul9uLJUM + 1, true);
            } else {
                ADIKda = r6KShBp3.ADIKda(ul9uLJUM, false);
                ADIKda2 = r6KShBp3.ADIKda(ul9uLJUM + 1, true);
            }
            float f = pCMOplmOO;
            ADIKda = pCMOplmOO2;
            ADIKda2 = f;
        } else {
            ADIKda = r6KShBp3.pCMOplmOO(ul9uLJUM, false);
            ADIKda2 = r6KShBp3.pCMOplmOO(ul9uLJUM + 1, true);
        }
        RectF rectF = new RectF(ADIKda, HFMOOd6dn, ADIKda2, l844Z);
        return dhzptyi.f6rOkeW(new G47j96X(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }
}
