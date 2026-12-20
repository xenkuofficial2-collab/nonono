package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class IAygZ implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ IAygZ(int i, dLG4I dlg4i, boolean Ads_z) {
        this.AAWjF6fH = Ads_z;
        this.ETXmI = dlg4i;
        this.QVd7WzeM = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        float[] fArr;
        float[] fArr2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        boolean Ads_z = true;
        int i2 = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        Object obj3 = this.ETXmI;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                EffectDef_r20.HFMOOd6dn(z2, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                return rHta768t;
            case 1:
                keVpa kevpa = (keVpa) obj3;
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                if (!z2 || intValue2 != i2) {
                    DataModel_yluye yluyeVar = (DataModel_yluye) kevpa.get(intValue);
                    long longValue = ((Number) yluyeVar.ADIKda).longValue();
                    Object obj4 = yluyeVar.AAWjF6fH;
                    obj4.getClass();
                    float[] fArr3 = (float[]) obj4;
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) kevpa.get(intValue2);
                    long longValue2 = ((Number) yluyeVar2.ADIKda).longValue();
                    Object obj5 = yluyeVar2.AAWjF6fH;
                    obj5.getClass();
                    float[] fArr4 = (float[]) obj5;
                    float f = longValue2 - longValue;
                    Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(intValue + 1, intValue2);
                    if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                        Iterator it = rinpGNjq6.iterator();
                        do {
                            vga4y9f vga4y9fVar = (vga4y9f) it;
                            if (vga4y9fVar.QVd7WzeM) {
                                DataModel_yluye yluyeVar3 = (DataModel_yluye) kevpa.get(vga4y9fVar.nextInt());
                                long longValue3 = ((Number) yluyeVar3.ADIKda).longValue();
                                Object obj6 = yluyeVar3.AAWjF6fH;
                                obj6.getClass();
                                fArr = (float[]) obj6;
                                float f2 = (longValue3 - longValue) / f;
                                fArr2 = new float[3];
                                for (int i3 = 0; i3 < 3; i3++) {
                                    float f3 = fArr3[i3];
                                    fArr2[i3] = v9PYFr2V.whjgU(fArr4[i3], f3, f2, f3);
                                }
                            }
                        } while (pHeEm0.ADIKda(fArr2, fArr));
                    }
                    return Boolean.valueOf(Ads_z);
                }
                Ads_z = false;
                return Boolean.valueOf(Ads_z);
            default:
                ((Integer) obj2).intValue();
                EffectDef_rLzOoo.HFMOOd6dn((String) obj3, z2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                return rHta768t;
        }
    }

    public /* synthetic */ IAygZ(int i, String str, boolean Ads_z) {
        this.ETXmI = str;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
    }

    public /* synthetic */ IAygZ(boolean Ads_z, int i, pHeEm0 pheem0, keVpa kevpa) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
        this.ETXmI = kevpa;
    }
}
