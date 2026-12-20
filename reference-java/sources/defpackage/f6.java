package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class f6 extends EffectDef_t4HKSl2w {
    public Object HFMOOd6dn;
    public Long UgSSdblux;
    public final /* synthetic */ int l844Z = 0;
    public Object pCMOplmOO;

    public f6(String str) {
        super(11);
        HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
        if (v1apS != null) {
            this.UgSSdblux = (Long) v1apS.get(0);
            this.HFMOOd6dn = (Boolean) v1apS.get(1);
            this.pCMOplmOO = (Boolean) v1apS.get(2);
        }
    }

    @Override // defpackage.EffectDef_t4HKSl2w
    public final HashMap qLct9R1Ik() {
        switch (this.l844Z) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put(0, this.UgSSdblux);
                hashMap.put(1, (Long) this.HFMOOd6dn);
                hashMap.put(2, (Long) this.pCMOplmOO);
                return hashMap;
            default:
                HashMap hashMap2 = new HashMap();
                hashMap2.put(0, this.UgSSdblux);
                hashMap2.put(1, (Boolean) this.HFMOOd6dn);
                hashMap2.put(2, (Boolean) this.pCMOplmOO);
                return hashMap2;
        }
    }

    public /* synthetic */ f6() {
        super(11);
    }
}
