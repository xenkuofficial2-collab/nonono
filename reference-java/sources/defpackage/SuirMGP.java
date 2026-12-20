package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class SuirMGP {
    public final VJErO4 UgSSdblux;
    public final String ezDzCv6;
    public final List f6rOkeW;
    public final faUi95Od l844Z;
    public final F6ohoFf ul9uLJUM;
    public final Map whjgU;

    public SuirMGP(List list, Map map, String str, F6ohoFf f6ohoFf, faUi95Od faui95od, VJErO4 vJErO4) {
        list.getClass();
        vJErO4.getClass();
        this.f6rOkeW = list;
        this.whjgU = map;
        this.ezDzCv6 = str;
        this.ul9uLJUM = f6ohoFf;
        this.l844Z = faui95od;
        this.UgSSdblux = vJErO4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuirMGP)) {
            return false;
        }
        SuirMGP suirMGP = (SuirMGP) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, suirMGP.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, suirMGP.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, suirMGP.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, suirMGP.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, suirMGP.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, suirMGP.UgSSdblux);
    }

    public final long f6rOkeW() {
        List<NgIcUzJPz> list = this.f6rOkeW;
        long j = 0;
        for (NgIcUzJPz ngIcUzJPz : list) {
            j += ((ngIcUzJPz.l844Z != null ? r9.capacity() : 0) * 4) + (ngIcUzJPz.whjgU.capacity() * 2) + (ngIcUzJPz.f6rOkeW.capacity() * 4) + (ngIcUzJPz.UgSSdblux != null ? (UI_r6.whjgU.length * 4) + (UI_r6.f6rOkeW.length * 4) : 0L);
        }
        long j2 = 0;
        while (this.whjgU.values().iterator().hasNext()) {
            j2 += ((lSDO98) r1.next()).ezDzCv6.length;
        }
        long j3 = j + j2;
        F6ohoFf f6ohoFf = this.ul9uLJUM;
        long f6rOkeW = j3 + (f6ohoFf != null ? f6ohoFf.f6rOkeW() : 0L);
        Iterator it = list.iterator();
        long j4 = 0;
        while (it.hasNext()) {
            j4 += ((NgIcUzJPz) it.next()).pCMOplmOO != null ? ((float[]) r1.l844Z).length * 4 : 0L;
        }
        long j5 = f6rOkeW + j4;
        faUi95Od faui95od = this.l844Z;
        return j5 + (faui95od != null ? faui95od.f6rOkeW() : 0L);
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31, this.ezDzCv6);
        F6ohoFf f6ohoFf = this.ul9uLJUM;
        int hashCode = (ETXmI + (f6ohoFf == null ? 0 : f6ohoFf.hashCode())) * 31;
        faUi95Od faui95od = this.l844Z;
        return this.UgSSdblux.hashCode() + ((hashCode + (faui95od != null ? faui95od.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ModelCpuData(chunks=" + this.f6rOkeW + ", images=" + this.whjgU + ", workerLog=" + this.ezDzCv6 + ", skeleton=" + this.ul9uLJUM + ", morph=" + this.l844Z + ", morphStatus=" + this.UgSSdblux + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SuirMGP(ArrayList arrayList, String str, F6ohoFf f6ohoFf, int i) {
        this(arrayList, LQieKsISC.ADIKda, str, f6ohoFf, null, new VJErO4());
        f6ohoFf = (i & 8) != 0 ? null : f6ohoFf;
    }
}
