package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final /* synthetic */ class aFXmO implements dLG4I {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ dLG4I yzolvGg;

    public /* synthetic */ aFXmO(dLG4I dlg4i, Model3D_eCfmV ecfmv, String str, float f) {
        this.ADIKda = 2;
        this.yzolvGg = dlg4i;
        this.QVd7WzeM = ecfmv;
        this.ETXmI = str;
        this.AAWjF6fH = f;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        float f;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f2 = this.AAWjF6fH;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        dLG4I dlg4i = this.yzolvGg;
        switch (i) {
            case 0:
                DataModel_aPtHE apthe = (DataModel_aPtHE) obj3;
                LFbKM lFbKM = (LFbKM) obj2;
                C7xUxTg c7xUxTg = (C7xUxTg) obj;
                float abs = Math.abs(((Number) c7xUxTg.l844Z.getValue()).floatValue());
                float abs2 = Math.abs(f2);
                DataModel_V5wTnZ v5wTnZ = c7xUxTg.l844Z;
                if (abs < abs2) {
                    EffectDef_z3JbSK.ezDzCv6(c7xUxTg, lFbKM, dlg4i, ((Number) v5wTnZ.getValue()).floatValue() - apthe.ADIKda);
                    apthe.ADIKda = ((Number) v5wTnZ.getValue()).floatValue();
                    break;
                } else {
                    float UgSSdblux = EffectDef_z3JbSK.UgSSdblux(((Number) v5wTnZ.getValue()).floatValue(), f2);
                    EffectDef_z3JbSK.ezDzCv6(c7xUxTg, lFbKM, dlg4i, UgSSdblux - apthe.ADIKda);
                    c7xUxTg.f6rOkeW();
                    apthe.ADIKda = UgSSdblux;
                    break;
                }
            case 1:
                DataModel_aPtHE apthe2 = (DataModel_aPtHE) obj3;
                LFbKM lFbKM2 = (LFbKM) obj2;
                C7xUxTg c7xUxTg2 = (C7xUxTg) obj;
                float UgSSdblux2 = EffectDef_z3JbSK.UgSSdblux(((Number) c7xUxTg2.l844Z.getValue()).floatValue(), f2);
                float f3 = UgSSdblux2 - apthe2.ADIKda;
                try {
                    f = lFbKM2.f6rOkeW(f3);
                } catch (CancellationException unused) {
                    c7xUxTg2.f6rOkeW();
                    f = TimelineKeyframeEngine.ezDzCv6;
                }
                dlg4i.invoke(Float.valueOf(f));
                if (Math.abs(f3 - f) > 0.5f || UgSSdblux2 != ((Number) c7xUxTg2.l844Z.getValue()).floatValue()) {
                    c7xUxTg2.f6rOkeW();
                }
                apthe2.ADIKda += f;
                break;
            default:
                dlg4i.invoke(((Model3D_eCfmV) obj3).JDp16((String) obj2, ((Float) obj).floatValue() / f2));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ aFXmO(float f, DataModel_aPtHE apthe, LFbKM lFbKM, dLG4I dlg4i, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = f;
        this.QVd7WzeM = apthe;
        this.ETXmI = lFbKM;
        this.yzolvGg = dlg4i;
    }
}
