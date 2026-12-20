package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jibbSHc83 implements ZKvxV {
    public boolean f6rOkeW;
    public final ArrayList whjgU = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pCMOplmOO(ZoQjxgQI zoQjxgQI) {
        gsVe6znpD gsve6znpd;
        int i;
        ArrayList arrayList;
        DataModel_EyVXRY eyVXRY;
        try {
            if (zoQjxgQI instanceof gsVe6znpD) {
                gsve6znpd = (gsVe6znpD) zoQjxgQI;
                int i2 = gsve6znpd.ETXmI;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    gsve6znpd.ETXmI = i2 - Integer.MIN_VALUE;
                    Object obj = gsve6znpd.AAWjF6fH;
                    i = gsve6znpd.ETXmI;
                    arrayList = this.whjgU;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (!this.f6rOkeW) {
                            eyVXRY = new DataModel_EyVXRY();
                            gsve6znpd.ADIKda = eyVXRY;
                            gsve6znpd.ETXmI = 1;
                            PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(gsve6znpd));
                            fphcpxco.rj2oTU();
                            eyVXRY.ADIKda = fphcpxco;
                            arrayList.add(fphcpxco);
                            Object VqSO4Lt = fphcpxco.VqSO4Lt();
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (VqSO4Lt == chvqd) {
                                return chvqd;
                            }
                        }
                        return RHta768t.f6rOkeW;
                    }
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = gsve6znpd.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            return RHta768t.f6rOkeW;
        } finally {
            Object obj2 = this.ADIKda;
            GLRender_Nah0nt.ADIKda(arrayList);
            arrayList.remove(obj2);
        }
        gsve6znpd = new gsVe6znpD(this, zoQjxgQI);
        Object obj3 = gsve6znpd.AAWjF6fH;
        i = gsve6znpd.ETXmI;
        arrayList = this.whjgU;
    }
}
