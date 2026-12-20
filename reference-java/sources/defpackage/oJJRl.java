package defpackage;

import android.graphics.Color;

/* loaded from: classes.dex */
public final class oJJRl extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ long ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ DataModel_j7erPF yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public oJJRl(long j, boolean Ads_z, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_j7erPF j7erpf, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = j;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = j7erpf;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new oJJRl(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        oJJRl ojjrl = (oJJRl) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ojjrl.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        long j = this.ADIKda;
        long j2 = (j == 0 && this.AAWjF6fH && !((Boolean) this.QVd7WzeM.getValue()).booleanValue()) ? 4278190080L : j;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        float f = ((float[]) bcoboemnl.getValue())[0];
        float f2 = ((float[]) bcoboemnl.getValue())[1];
        float f3 = ((float[]) bcoboemnl.getValue())[2];
        DataModel_j7erPF j7erpf = this.yzolvGg;
        if (EffectDef_mkhcLAB.NypfFTf(f, f2, f3, j7erpf.HFMOOd6dn()) != j2) {
            float[] fArr = new float[3];
            k9aSAXlAz k9asaxlaz = UI_exqX7Ra.f6rOkeW;
            Color.colorToHSV((int) (4278190080L | j), fArr);
            bcoboemnl.setValue(fArr);
            j7erpf.ADIKda(((int) ((j2 >>> 24) & 255)) / 255.0f);
        }
        return RHta768t.f6rOkeW;
    }
}
