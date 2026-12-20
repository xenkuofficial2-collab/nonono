package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class r60PqXU implements f84bunf, VUoe0yO {
    public final DAfRLw AAWjF6fH;
    public final DAfRLw ADIKda;
    public final boolean[] HFMOOd6dn;
    public final DAfRLw QVd7WzeM;
    public final List[] UgSSdblux;
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final String[] l844Z;
    public Map pCMOplmOO;
    public int ul9uLJUM = -1;
    public final UvOOzwCME whjgU;

    public r60PqXU(String str, UvOOzwCME uvOOzwCME, int i) {
        this.f6rOkeW = str;
        this.whjgU = uvOOzwCME;
        this.ezDzCv6 = i;
        String[] strArr = new String[i];
        final int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            strArr[i3] = "[UNINITIALIZED]";
        }
        this.l844Z = strArr;
        int i4 = this.ezDzCv6;
        this.UgSSdblux = new List[i4];
        this.HFMOOd6dn = new boolean[i4];
        this.pCMOplmOO = LQieKsISC.ADIKda;
        OeH2scV0n oeH2scV0n = new OeH2scV0n(this) { // from class: NnImSXc
            public final /* synthetic */ r60PqXU AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i5 = i2;
                r60PqXU r60pqxu = this.AAWjF6fH;
                switch (i5) {
                    case 0:
                        return r60pqxu.whjgU.ezDzCv6();
                    default:
                        return Integer.valueOf(EffectDef_a21.EdgpIq(r60pqxu, (f84bunf[]) r60pqxu.AAWjF6fH.getValue()));
                }
            }
        };
        JLpte67F jLpte67F = JLpte67F.AAWjF6fH;
        this.ADIKda = EffectDef_t4.qLct9R1Ik(jLpte67F, oeH2scV0n);
        this.AAWjF6fH = EffectDef_t4.qLct9R1Ik(jLpte67F, new ajrZqa8t5(this));
        final int i5 = 1;
        this.QVd7WzeM = EffectDef_t4.qLct9R1Ik(jLpte67F, new OeH2scV0n(this) { // from class: NnImSXc
            public final /* synthetic */ r60PqXU AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int UI_i52 = i5;
                r60PqXU r60pqxu = this.AAWjF6fH;
                switch (UI_i52) {
                    case 0:
                        return r60pqxu.whjgU.ezDzCv6();
                    default:
                        return Integer.valueOf(EffectDef_a21.EdgpIq(r60pqxu, (f84bunf[]) r60pqxu.AAWjF6fH.getValue()));
                }
            }
        });
    }

    @Override // defpackage.f84bunf
    public final f84bunf AAWjF6fH(int i) {
        return ((mcuUQ[]) this.ADIKda.getValue())[i].ul9uLJUM();
    }

    @Override // defpackage.f84bunf
    public final List ADIKda(int i) {
        List list = this.UgSSdblux[i];
        return list == null ? iSrlW8ZYG.ADIKda : list;
    }

    public final void ETXmI(String str, boolean Ads_z) {
        int i = this.ul9uLJUM + 1;
        this.ul9uLJUM = i;
        String[] strArr = this.l844Z;
        strArr[i] = str;
        this.HFMOOd6dn[i] = Ads_z;
        this.UgSSdblux[i] = null;
        if (i == this.ezDzCv6 - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.pCMOplmOO = hashMap;
        }
    }

    @Override // defpackage.f84bunf
    public final String HFMOOd6dn(int i) {
        return this.l844Z[i];
    }

    @Override // defpackage.f84bunf
    public final boolean QVd7WzeM(int i) {
        return this.HFMOOd6dn[i];
    }

    @Override // defpackage.f84bunf
    public final int UgSSdblux() {
        return this.ezDzCv6;
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof r60PqXU) {
            f84bunf f84bunfVar = (f84bunf) obj;
            if (this.f6rOkeW.equals(f84bunfVar.f6rOkeW()) && Arrays.equals((f84bunf[]) this.AAWjF6fH.getValue(), (f84bunf[]) ((r60PqXU) obj).AAWjF6fH.getValue())) {
                int UgSSdblux = f84bunfVar.UgSSdblux();
                int i2 = this.ezDzCv6;
                if (i2 == UgSSdblux) {
                    for (0; i < i2; i + 1) {
                        i = (EffectDef_kpF3wsvz.efpUr(AAWjF6fH(i).f6rOkeW(), f84bunfVar.AAWjF6fH(i).f6rOkeW()) && EffectDef_kpF3wsvz.efpUr(AAWjF6fH(i).l844Z(), f84bunfVar.AAWjF6fH(i).l844Z())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.f84bunf
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.f84bunf
    public final String f6rOkeW() {
        return this.f6rOkeW;
    }

    @Override // defpackage.f84bunf
    public final List getAnnotations() {
        return iSrlW8ZYG.ADIKda;
    }

    public int hashCode() {
        return ((Number) this.QVd7WzeM.getValue()).intValue();
    }

    @Override // defpackage.f84bunf
    public final EffectDef_t4HKSl2w l844Z() {
        return nFoYqD.l844Z;
    }

    @Override // defpackage.f84bunf
    public boolean pCMOplmOO() {
        return false;
    }

    public final String toString() {
        return BVWVeKmIb.RB9Whqf(EffectDef_p54LN8d.rinpGNjq6(0, this.ezDzCv6), ", ", this.f6rOkeW.concat("("), ")", new knpFlr2(28, this), 24);
    }

    @Override // defpackage.f84bunf
    public final int ul9uLJUM(String str) {
        str.getClass();
        Integer num = (Integer) this.pCMOplmOO.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.VUoe0yO
    public final Set whjgU() {
        return this.pCMOplmOO.keySet();
    }
}
