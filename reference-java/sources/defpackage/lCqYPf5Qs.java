package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class lCqYPf5Qs implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ float QVd7WzeM;

    public /* synthetic */ lCqYPf5Qs(float f, FvLGdRak fvLGdRak, DataModel_rDGEZzxE rdgezzxe) {
        this.ADIKda = 2;
        this.QVd7WzeM = f;
        this.AAWjF6fH = fvLGdRak;
        this.ETXmI = rdgezzxe;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_wMIEmhTEE.nRQYckxJL((String) this.AAWjF6fH, this.QVd7WzeM, (xxxBs8) this.ETXmI, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_wMIEmhTEE.QVd7WzeM((String) this.AAWjF6fH, this.QVd7WzeM, (xxxBs8) this.ETXmI, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            default:
                float f = this.QVd7WzeM;
                FvLGdRak fvLGdRak = (FvLGdRak) this.AAWjF6fH;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) this.ETXmI;
                String str = (String) obj;
                long longValue = ((Long) obj2).longValue();
                str.getClass();
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (f * 720.0f), 120, 720);
                bsFyxJ bsfyxj = new bsFyxJ(rdgezzxe, 0);
                fvLGdRak.getClass();
                HashMap hashMap = fvLGdRak.f6rOkeW;
                Object obj3 = hashMap.get(str);
                if (obj3 == null) {
                    obj3 = new Graphics_wL8JDE(str, Nz1TwXGk);
                    hashMap.put(str, obj3);
                }
                Graphics_wL8JDE wl8jde = (Graphics_wL8JDE) obj3;
                if (Nz1TwXGk != wl8jde.whjgU) {
                    wl8jde.whjgU = Nz1TwXGk;
                    wl8jde.ul9uLJUM = -1L;
                }
                if (!wl8jde.ADIKda && !wl8jde.AAWjF6fH) {
                    wl8jde.QVd7WzeM = bsfyxj;
                    wl8jde.pCMOplmOO = longValue;
                    if (wl8jde.HFMOOd6dn.compareAndSet(false, true)) {
                        wl8jde.UgSSdblux.post(new MediaCodec_QOr1buncr(wl8jde, 0));
                    }
                }
                return wl8jde.ezDzCv6;
        }
    }

    public /* synthetic */ lCqYPf5Qs(String str, float f, xxxBs8 xxxbs8, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = str;
        this.QVd7WzeM = f;
        this.ETXmI = xxxbs8;
    }
}
