package defpackage;

/* loaded from: classes.dex */
public final class lhl4S1Q4 implements dLG4I {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ lhl4S1Q4(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                HCC68jVF hCC68jVF = (HCC68jVF) obj;
                Op8KtroR ul9uLJUM = ((JA4Hu) this.AAWjF6fH).ul9uLJUM();
                if (ul9uLJUM != null) {
                    ul9uLJUM.ezDzCv6 = hCC68jVF;
                }
                return rHta768t;
            case 1:
                ((PoseTrack_fPHcPXCO) this.AAWjF6fH).resumeWith(rHta768t);
                return rHta768t;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                qEHlM0 qehlm0 = (qEHlM0) this.AAWjF6fH;
                if (qehlm0 != null) {
                    qehlm0.ezDzCv6 = booleanValue;
                }
                return rHta768t;
            case 3:
                float[] fArr = ((NpRM5k) obj).f6rOkeW;
                HCC68jVF hCC68jVF2 = (HCC68jVF) this.AAWjF6fH;
                if (hCC68jVF2.ADIKda()) {
                    Timeline_lEaEuxc.v1apS(hCC68jVF2).wZgCypW(hCC68jVF2, fArr);
                }
                return rHta768t;
            default:
                ((OymPr) this.AAWjF6fH).get(((Number) obj).intValue());
                return null;
        }
    }

    public /* synthetic */ lhl4S1Q4() {
        this.ADIKda = 2;
    }
}
