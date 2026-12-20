package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class eBqrWeCr implements dLG4I {
    public final /* synthetic */ AMDQFE AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ eBqrWeCr(AMDQFE amdqfe, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = amdqfe;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        int i2 = 0;
        AMDQFE amdqfe = this.AAWjF6fH;
        switch (i) {
            case 0:
                prLbgvk prlbgvk = (prLbgvk) amdqfe.LjzdkTaiR.f6rOkeW();
                int f6rOkeW = prlbgvk.f6rOkeW();
                while (true) {
                    if (i2 >= f6rOkeW) {
                        i2 = -1;
                    } else if (!prlbgvk.ezDzCv6(i2).equals(obj)) {
                        i2++;
                    }
                }
                return Integer.valueOf(i2);
            default:
                int intValue = ((Integer) obj).intValue();
                prLbgvk prlbgvk2 = (prLbgvk) amdqfe.LjzdkTaiR.f6rOkeW();
                if (intValue < 0 || intValue >= prlbgvk2.f6rOkeW()) {
                    StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(intValue, "Can't scroll to index ", ", it Net_is out Ads_of bounds [0, ");
                    VqSO4Lt.append(prlbgvk2.f6rOkeW());
                    VqSO4Lt.append(')');
                    DpV6Uo.f6rOkeW(VqSO4Lt.toString());
                }
                EffectDef_kpF3wsvz.udFZ2CUi(amdqfe.Wfzx5PyIL(), null, null, new JKtBH(amdqfe, intValue, null, 0), 3);
                return Boolean.TRUE;
        }
    }
}
