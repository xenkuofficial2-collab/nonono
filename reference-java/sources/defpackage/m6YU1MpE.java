package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class m6YU1MpE implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ m6YU1MpE(int i, int i2, dLG4I dlg4i, String str, boolean Ads_z) {
        this.ADIKda = 6;
        this.ETXmI = str;
        this.QVd7WzeM = i;
        this.AAWjF6fH = Ads_z;
        this.yzolvGg = dlg4i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int nextInt;
        float longValue;
        float f;
        int i = this.ADIKda;
        int i2 = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                PoseTrack_vkKG5k.ezDzCv6((H2ruV) obj4, Ads_z, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            case 1:
                keVpa kevpa = (keVpa) obj4;
                float[] fArr = (float[]) obj3;
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                if (!Ads_z || intValue2 != i2) {
                    float longValue2 = ((Number) kevpa.get(intValue2)).longValue() - ((Number) kevpa.get(intValue)).longValue();
                    Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(intValue + 1, intValue2);
                    if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                        Iterator it = rinpGNjq6.iterator();
                        do {
                            vga4y9f vga4y9fVar = (vga4y9f) it;
                            if (vga4y9fVar.QVd7WzeM) {
                                nextInt = vga4y9fVar.nextInt();
                                longValue = (((Number) kevpa.get(nextInt)).longValue() - ((Number) kevpa.get(intValue)).longValue()) / longValue2;
                                f = fArr[intValue];
                            }
                        } while (Math.abs(v9PYFr2V.whjgU(fArr[intValue2], f, longValue, f) - fArr[nextInt]) <= 0.02f);
                    }
                    r1 = true;
                }
                break;
            case 2:
                ((Integer) obj2).intValue();
                EffectDef_P7QN3tBz.HFMOOd6dn((String) obj4, Ads_z, (EZ7ef) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                PoseTrack_wQ9Vct4zY.pCMOplmOO((String) obj4, Ads_z, (xxxBs8) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                EffectDef_naDfNLY.f6rOkeW(Ads_z, (fu4co) obj4, (FfwSpBk) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i2 | 1));
                break;
            case 5:
                PoseTrack_I5TUgJER i5TUgJER = (PoseTrack_I5TUgJER) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    i5TUgJER.l844Z(obj3, Boolean.valueOf(Ads_z), a9wpCYS, Integer.valueOf((i2 >> 3) & 8));
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                EffectDef_L2rF0s4.HFMOOd6dn((String) obj4, this.QVd7WzeM, this.AAWjF6fH, (dLG4I) obj3, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ m6YU1MpE(int i, int i2, Object obj, Object obj2, boolean Ads_z) {
        this.ADIKda = i2;
        this.ETXmI = obj;
        this.AAWjF6fH = Ads_z;
        this.yzolvGg = obj2;
        this.QVd7WzeM = i;
    }

    public /* synthetic */ m6YU1MpE(int i, PoseTrack_I5TUgJER i5TUgJER, Object obj, boolean Ads_z) {
        this.ADIKda = 5;
        this.ETXmI = i5TUgJER;
        this.yzolvGg = obj;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
    }

    public /* synthetic */ m6YU1MpE(boolean Ads_z, int i, keVpa kevpa, float[] fArr) {
        this.ADIKda = 1;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
        this.ETXmI = kevpa;
        this.yzolvGg = fArr;
    }

    public /* synthetic */ m6YU1MpE(boolean Ads_z, fu4co fu4coVar, FfwSpBk ffwSpBk, int i) {
        this.ADIKda = 4;
        this.AAWjF6fH = Ads_z;
        this.ETXmI = fu4coVar;
        this.yzolvGg = ffwSpBk;
        this.QVd7WzeM = i;
    }
}
