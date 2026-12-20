package defpackage;

import android.opengl.Matrix;

/* loaded from: classes2.dex */
public final /* synthetic */ class iAFHV implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ float yzolvGg;

    public /* synthetic */ iAFHV(PoseTrack_I5TUgJER i5TUgJER, float f, dLG4I dlg4i, float f2, dLG4I dlg4i2, HZG6iE9 hZG6iE9, int i) {
        this.ADIKda = 2;
        this.AAWjF6fH = i5TUgJER;
        this.yzolvGg = f;
        this.QVd7WzeM = dlg4i;
        this.LyrUgTu = f2;
        this.ETXmI = dlg4i2;
        this.wZgCypW = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        long floatToRawIntBits;
        long floatToRawIntBits2;
        int i = this.ADIKda;
        float f = this.LyrUgTu;
        float f2 = this.yzolvGg;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.ETXmI;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                float[] fArr = (float[]) obj6;
                float[] fArr2 = (float[]) obj5;
                In7KqTJb in7KqTJb = (In7KqTJb) obj3;
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                fArr[0] = floatValue;
                fArr[1] = floatValue2;
                fArr[2] = 0.0f;
                fArr[3] = 1.0f;
                Matrix.multiplyMV(fArr2, 0, (float[]) obj4, 0, fArr, 0);
                float f3 = fArr2[3];
                if (f3 <= 1.0E-4f) {
                    floatToRawIntBits = in7KqTJb.f6rOkeW(floatValue, floatValue2);
                } else {
                    float f4 = ((fArr2[0] / f3) * f2) / 2.0f;
                    float f5 = (((-fArr2[1]) / f3) * f) / 2.0f;
                    floatToRawIntBits = (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
                }
                return new GXIrryl0(floatToRawIntBits);
            case 1:
                float[] fArr3 = (float[]) obj6;
                float[] fArr4 = (float[]) obj5;
                float[] fArr5 = (float[]) obj4;
                Graphics_CemLrv cemLrv = (Graphics_CemLrv) obj3;
                Float f6 = (Float) obj;
                float floatValue3 = f6.floatValue();
                Float UI_f7 = (Float) obj2;
                float floatValue4 = UI_f7.floatValue();
                fArr3[0] = floatValue3;
                fArr3[1] = floatValue4;
                fArr3[2] = 0.0f;
                fArr3[3] = 1.0f;
                Matrix.multiplyMV(fArr4, 0, fArr5, 0, fArr3, 0);
                float f8 = fArr4[3];
                if (f8 <= 1.0E-4f) {
                    floatToRawIntBits2 = ((GXIrryl0) cemLrv.invoke(f6, UI_f7)).f6rOkeW;
                } else {
                    float Ads_f9 = ((fArr4[0] / f8) * f2) / 2.0f;
                    float f10 = (((-fArr4[1]) / f8) * f) / 2.0f;
                    floatToRawIntBits2 = (Float.floatToRawIntBits(Ads_f9) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
                }
                return new GXIrryl0(floatToRawIntBits2);
            default:
                ((Integer) obj2).getClass();
                EffectDef_b7.l844Z((PoseTrack_I5TUgJER) obj6, this.yzolvGg, (dLG4I) obj5, this.LyrUgTu, (dLG4I) obj4, (HZG6iE9) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(7));
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ iAFHV(float[] fArr, float[] fArr2, float[] fArr3, Object obj, float f, float f2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = fArr;
        this.QVd7WzeM = fArr2;
        this.ETXmI = fArr3;
        this.wZgCypW = obj;
        this.yzolvGg = f;
        this.LyrUgTu = f2;
    }
}
