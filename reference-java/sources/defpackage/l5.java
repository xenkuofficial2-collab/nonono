package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class l5 extends EffectDef_t4HKSl2w {
    public final String ADIKda;
    public final String HFMOOd6dn;
    public final long UgSSdblux;
    public String l844Z;
    public final String pCMOplmOO;

    public l5(String str) {
        super(11);
        this.l844Z = "E";
        this.UgSSdblux = -1L;
        this.HFMOOd6dn = "E";
        this.pCMOplmOO = "E";
        this.ADIKda = "E";
        HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
        if (v1apS != null) {
            this.l844Z = v1apS.get(0) == null ? "E" : (String) v1apS.get(0);
            this.UgSSdblux = v1apS.get(1) != null ? ((Long) v1apS.get(1)).longValue() : -1L;
            this.HFMOOd6dn = v1apS.get(2) == null ? "E" : (String) v1apS.get(2);
            this.pCMOplmOO = v1apS.get(3) == null ? "E" : (String) v1apS.get(3);
            this.ADIKda = v1apS.get(4) != null ? (String) v1apS.get(4) : "E";
        }
    }

    @Override // defpackage.EffectDef_t4HKSl2w
    public final HashMap qLct9R1Ik() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.l844Z);
        hashMap.put(4, this.ADIKda);
        hashMap.put(3, this.pCMOplmOO);
        hashMap.put(2, this.HFMOOd6dn);
        hashMap.put(1, Long.valueOf(this.UgSSdblux));
        return hashMap;
    }
}
