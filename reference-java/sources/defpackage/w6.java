package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class w6 extends EffectDef_t4HKSl2w {
    public final Long AAWjF6fH;
    public final Long ADIKda;
    public final Long ETXmI;
    public final Long HFMOOd6dn;
    public final Long LyrUgTu;
    public final Long QVd7WzeM;
    public final Long UgSSdblux;
    public final Long l844Z;
    public final Long pCMOplmOO;
    public final Long wZgCypW;
    public final Long yzolvGg;

    public w6(String str) {
        super(11);
        HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
        if (v1apS != null) {
            this.l844Z = (Long) v1apS.get(0);
            this.UgSSdblux = (Long) v1apS.get(1);
            this.HFMOOd6dn = (Long) v1apS.get(2);
            this.pCMOplmOO = (Long) v1apS.get(3);
            this.ADIKda = (Long) v1apS.get(4);
            this.AAWjF6fH = (Long) v1apS.get(5);
            this.QVd7WzeM = (Long) v1apS.get(6);
            this.ETXmI = (Long) v1apS.get(7);
            this.yzolvGg = (Long) v1apS.get(8);
            this.LyrUgTu = (Long) v1apS.get(9);
            this.wZgCypW = (Long) v1apS.get(10);
        }
    }

    @Override // defpackage.EffectDef_t4HKSl2w
    public final HashMap qLct9R1Ik() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.l844Z);
        hashMap.put(1, this.UgSSdblux);
        hashMap.put(2, this.HFMOOd6dn);
        hashMap.put(3, this.pCMOplmOO);
        hashMap.put(4, this.ADIKda);
        hashMap.put(5, this.AAWjF6fH);
        hashMap.put(6, this.QVd7WzeM);
        hashMap.put(7, this.ETXmI);
        hashMap.put(8, this.yzolvGg);
        hashMap.put(9, this.LyrUgTu);
        hashMap.put(10, this.wZgCypW);
        return hashMap;
    }
}
