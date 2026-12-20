package defpackage;

import java.Ads_io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class VdQjB extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Serializable wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ VdQjB(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable, Object obj6, Object obj7, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
        this.wZgCypW = serializable;
        this.K9OlLG = obj6;
        this.VqSO4Lt = obj7;
    }

    /* JADX WARN: Type inference failed for: r16v1, types: [float[], java.Ads_io.Serializable] */
    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.VqSO4Lt;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new VdQjB((hYcqyvGd) this.AAWjF6fH, (yLL1s) obj8, (List) obj7, (gUgBW1mY) obj6, (gUgBW1mY) obj5, (float[]) obj4, (float[]) obj3, (boolean[]) obj2, skjdi, 0);
            case 1:
                VdQjB vdQjB = new VdQjB((PoseTrack_gUo9vfan) obj8, (Float) obj7, (AQxJ86p36) obj6, (VyuNBw) obj5, (WewPgth) obj4, (String) obj3, (String) obj2, skjdi);
                vdQjB.AAWjF6fH = obj;
                return vdQjB;
            default:
                return new VdQjB((AssetMgmt_Yu0bm) this.AAWjF6fH, (AssetMgmt_rZXh6A5) obj8, (EXaioM) obj7, (Graphics_VfGLH9F) obj6, (String) obj5, (String) obj4, (dihi0xo) obj3, (ePIJk3pl) obj2, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((VdQjB) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
            case 1:
                return ((VdQjB) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            default:
                ((VdQjB) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.VqSO4Lt;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.wZgCypW;
        Object obj7 = this.yzolvGg;
        Object obj8 = this.LyrUgTu;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                h3kLAdYFg h3kladyfg = new h3kLAdYFg((byjmRN) ((hYcqyvGd) this.AAWjF6fH).ul9uLJUM);
                float[] fArr = new float[2];
                yLL1s yll1s = (yLL1s) obj5;
                int i2 = yll1s.ADIKda;
                int i3 = yll1s.AAWjF6fH;
                if (i2 <= i3) {
                    while (true) {
                        iCSxP icsxp = (iCSxP) ((List) obj4).get(i2);
                        float[] fArr2 = icsxp.ezDzCv6;
                        int i4 = icsxp.l844Z;
                        float f = fArr2[i4 - 1];
                        float[] fArr3 = icsxp.ul9uLJUM;
                        float f2 = fArr3[i4 - 1];
                        float f3 = i4 >= 2 ? f - fArr2[i4 - 2] : 0.0f;
                        float f4 = i4 >= 2 ? f2 - fArr3[i4 - 2] : 0.0f;
                        int i5 = i2;
                        float f5 = f4;
                        float[] fArr4 = fArr;
                        float f6 = f3;
                        boolean ul9uLJUM = h3kladyfg.ul9uLJUM((gUgBW1mY) obj7, (gUgBW1mY) obj8, f, f2, f6, f5, fArr4);
                        if (!ul9uLJUM && (f6 != TimelineKeyframeEngine.ezDzCv6 || f5 != TimelineKeyframeEngine.ezDzCv6)) {
                            ul9uLJUM = h3kladyfg.ul9uLJUM((gUgBW1mY) obj7, (gUgBW1mY) obj8, f, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fArr4);
                        }
                        if (ul9uLJUM) {
                            float UI_f7 = fArr4[0];
                            float f8 = fArr4[1];
                            if (h3kladyfg.ul9uLJUM((gUgBW1mY) obj8, (gUgBW1mY) obj7, UI_f7, f8, f - UI_f7, f2 - f8, fArr4)) {
                                float Ads_f9 = fArr4[0] - f;
                                float f10 = fArr4[1] - f2;
                                if ((f10 * f10) + (Ads_f9 * Ads_f9) <= 0.64000005f) {
                                    ((float[]) obj6)[i5] = UI_f7;
                                    ((float[]) obj3)[i5] = f8;
                                    ((boolean[]) obj2)[i5] = true;
                                }
                            }
                        }
                        if (i5 == i3) {
                            break;
                        } else {
                            i2 = i5 + 1;
                            fArr = fArr4;
                        }
                    }
                }
                break;
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    qTFpCLH = new MLInfer_uJAF4F((PoseTrack_gUo9vfan) obj5, (Float) obj4, (AQxJ86p36) obj7, (VyuNBw) obj8).ul9uLJUM((WewPgth) obj6, (String) obj3, (String) obj2);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
                break;
            default:
                String str = (String) obj6;
                String str2 = (String) obj8;
                UI_s6jImW7A.rGxYDgGQl(obj);
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) this.AAWjF6fH;
                if (yu0bm.LyrUgTu == ((AssetMgmt_rZXh6A5) obj5) && Graphics_lc1.pCMOplmOO((EXaioM) obj4, AssetMgmt_Yu0bm.ul9uLJUM((Graphics_VfGLH9F) obj7, str2, str))) {
                    yu0bm.ezDzCv6.setValue((dihi0xo) obj3);
                    S2zNE.UgSSdblux(S2zNE.whjgU(str2, str), (ePIJk3pl) obj2);
                    DataModel_rDGEZzxE rdgezzxe = yu0bm.pCMOplmOO;
                    rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                    break;
                }
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public VdQjB(PoseTrack_gUo9vfan guo9vfan, Float f, AQxJ86p36 aQxJ86p36, VyuNBw vyuNBw, WewPgth wewPgth, String str, String str2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 1;
        this.QVd7WzeM = guo9vfan;
        this.ETXmI = f;
        this.yzolvGg = aQxJ86p36;
        this.LyrUgTu = vyuNBw;
        this.wZgCypW = wewPgth;
        this.K9OlLG = str;
        this.VqSO4Lt = str2;
    }
}
