package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public final class n52 implements v62 {
    public long AAWjF6fH;
    public final l51 ADIKda;

    public n52(List list, List list2) {
        d41 d41Var = h41.AAWjF6fH;
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        PoseTrack_ATPsxy9L.IexGxNR(list.size() == list2.size());
        int i2 = 0;
        while (i < list.size()) {
            m52 m52Var = new m52((v62) list.get(i), (List) list2.get(i));
            int length = objArr.length;
            int i3 = i2 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i3);
            if (ul9uLJUM > length) {
                objArr = Arrays.copyOf(objArr, ul9uLJUM);
            }
            objArr[i2] = m52Var;
            i++;
            i2 = i3;
        }
        this.ADIKda = h41.LjzdkTaiR(i2, objArr);
        this.AAWjF6fH = -9223372036854775807L;
    }

    @Override // defpackage.v62
    public final boolean QVd7WzeM(fx1 fx1Var) {
        boolean Ads_z;
        boolean z2 = false;
        do {
            long UgSSdblux = UgSSdblux();
            if (UgSSdblux == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            Ads_z = false;
            while (true) {
                l51 l51Var = this.ADIKda;
                if (i >= l51Var.ETXmI) {
                    break;
                }
                long UgSSdblux2 = ((m52) l51Var.get(i)).ADIKda.UgSSdblux();
                boolean z3 = UgSSdblux2 != Long.MIN_VALUE && UgSSdblux2 <= fx1Var.f6rOkeW;
                if (UgSSdblux2 == UgSSdblux || z3) {
                    Ads_z |= ((m52) l51Var.get(i)).ADIKda.QVd7WzeM(fx1Var);
                }
                i++;
            }
            z2 |= Ads_z;
        } while (Ads_z);
        return z2;
    }

    @Override // defpackage.v62
    public final long UgSSdblux() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            l51 l51Var = this.ADIKda;
            if (i >= l51Var.ETXmI) {
                break;
            }
            long UgSSdblux = ((m52) l51Var.get(i)).ADIKda.UgSSdblux();
            if (UgSSdblux != Long.MIN_VALUE) {
                j = Math.min(j, UgSSdblux);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // defpackage.v62
    public final void f6rOkeW(long j) {
        int i = 0;
        while (true) {
            l51 l51Var = this.ADIKda;
            if (i >= l51Var.ETXmI) {
                return;
            }
            ((m52) l51Var.get(i)).f6rOkeW(j);
            i++;
        }
    }

    @Override // defpackage.v62
    public final long ul9uLJUM() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            l51 l51Var = this.ADIKda;
            if (i >= l51Var.ETXmI) {
                break;
            }
            m52 m52Var = (m52) l51Var.get(i);
            long ul9uLJUM = m52Var.ADIKda.ul9uLJUM();
            h41 h41Var = m52Var.AAWjF6fH;
            if ((h41Var.contains(1) || h41Var.contains(2) || h41Var.contains(4)) && ul9uLJUM != Long.MIN_VALUE) {
                j = Math.min(j, ul9uLJUM);
            }
            if (ul9uLJUM != Long.MIN_VALUE) {
                j2 = Math.min(j2, ul9uLJUM);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.AAWjF6fH = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.AAWjF6fH;
        return j3 != -9223372036854775807L ? j3 : j2;
    }

    @Override // defpackage.v62
    public final boolean whjgU() {
        int i = 0;
        while (true) {
            l51 l51Var = this.ADIKda;
            if (i >= l51Var.ETXmI) {
                return false;
            }
            if (((m52) l51Var.get(i)).ADIKda.whjgU()) {
                return true;
            }
            i++;
        }
    }
}
