package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lUkJhQ0h {
    public long ezDzCv6;
    public final DataModel_ku1nCC8J f6rOkeW;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final ArrayList whjgU;

    public lUkJhQ0h() {
        Xbrg2j xbrg2j = Xbrg2j.VqSO4Lt;
        this.f6rOkeW = new DataModel_ku1nCC8J();
        this.whjgU = new ArrayList();
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(-1);
    }

    public final void UgSSdblux(Object obj, Object obj2) {
        l844Z(obj);
        l844Z(obj2);
    }

    public final int ezDzCv6() {
        return ((Number) this.ul9uLJUM.getValue()).intValue();
    }

    public final void f6rOkeW(Object obj) {
        DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
        ku1ncc8j.add(obj);
        long longValue = ((Number) Xbrg2j.VqSO4Lt.invoke(obj)).longValue();
        Long valueOf = Long.valueOf(longValue);
        ArrayList arrayList = this.whjgU;
        arrayList.add(valueOf);
        this.ezDzCv6 += longValue;
        while (ku1ncc8j.size() > 1 && (ku1ncc8j.size() > 100 || this.ezDzCv6 > 33554432)) {
            long j = this.ezDzCv6;
            Object remove = arrayList.remove(0);
            remove.getClass();
            this.ezDzCv6 = j - ((Number) remove).longValue();
            ku1ncc8j.remove(0);
        }
        this.ul9uLJUM.setValue(Integer.valueOf(ku1ncc8j.size() - 1));
    }

    public final void l844Z(Object obj) {
        int ezDzCv6 = ezDzCv6();
        DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
        if (BVWVeKmIb.rhcemTaC(ku1ncc8j, ezDzCv6) == null) {
            f6rOkeW(obj);
        } else {
            if (EffectDef_kpF3wsvz.efpUr(obj, ku1ncc8j.get(ezDzCv6()))) {
                return;
            }
            whjgU(obj);
        }
    }

    public final void ul9uLJUM(Object obj) {
        if (ezDzCv6() < 0) {
            f6rOkeW(obj);
            return;
        }
        int ezDzCv6 = ezDzCv6();
        DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
        if (EffectDef_kpF3wsvz.efpUr(ku1ncc8j.get(ezDzCv6), obj)) {
            return;
        }
        long j = this.ezDzCv6;
        int ezDzCv62 = ezDzCv6();
        ArrayList arrayList = this.whjgU;
        Object obj2 = arrayList.get(ezDzCv62);
        obj2.getClass();
        this.ezDzCv6 = j - ((Number) obj2).longValue();
        long longValue = ((Number) Xbrg2j.VqSO4Lt.invoke(obj)).longValue();
        arrayList.set(ezDzCv6(), Long.valueOf(longValue));
        this.ezDzCv6 += longValue;
        ku1ncc8j.set(ezDzCv6(), obj);
    }

    public final void whjgU(Object obj) {
        while (true) {
            DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
            if (oq9Xze3p.NypfFTf(ku1ncc8j) <= ezDzCv6()) {
                f6rOkeW(obj);
                return;
            }
            long j = this.ezDzCv6;
            ArrayList arrayList = this.whjgU;
            Object remove = arrayList.remove(oq9Xze3p.NypfFTf(arrayList));
            remove.getClass();
            this.ezDzCv6 = j - ((Number) remove).longValue();
            ku1ncc8j.remove(oq9Xze3p.NypfFTf(ku1ncc8j));
        }
    }
}
