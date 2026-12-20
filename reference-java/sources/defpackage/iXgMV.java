package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class iXgMV implements BrWb7v {
    public final TLID7F f6rOkeW;
    public boolean whjgU;

    public iXgMV(TLID7F tlid7f) {
        this.f6rOkeW = tlid7f;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int ABtCvv = ((udNi3OR) list.get(0)).ABtCvv(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int ABtCvv2 = ((udNi3OR) list.get(i2)).ABtCvv(i);
                if (ABtCvv2 > ABtCvv) {
                    ABtCvv = ABtCvv2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return ABtCvv;
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int ezDzCv6 = ((udNi3OR) list.get(0)).ezDzCv6(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int ezDzCv62 = ((udNi3OR) list.get(i2)).ezDzCv6(i);
                if (ezDzCv62 > ezDzCv6) {
                    ezDzCv6 = ezDzCv62;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return ezDzCv6;
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int qLct9R1Ik = ((udNi3OR) list.get(0)).qLct9R1Ik(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int qLct9R1Ik2 = ((udNi3OR) list.get(i2)).qLct9R1Ik(i);
                if (qLct9R1Ik2 > qLct9R1Ik) {
                    qLct9R1Ik = qLct9R1Ik2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return qLct9R1Ik;
    }

    @Override // defpackage.BrWb7v
    public final int l844Z(g31EN g31en, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int VqSO4Lt = ((udNi3OR) list.get(0)).VqSO4Lt(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int VqSO4Lt2 = ((udNi3OR) list.get(i2)).VqSO4Lt(i);
                if (VqSO4Lt2 > VqSO4Lt) {
                    VqSO4Lt = VqSO4Lt2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return VqSO4Lt;
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            uOT3x3828 efpUr = ((udNi3OR) list.get(i3)).efpUr(j);
            i = Math.max(i, efpUr.ADIKda);
            i2 = Math.max(i2, efpUr.AAWjF6fH);
            arrayList.add(efpUr);
        }
        boolean oi1me3gJ = fcxfHPJn.oi1me3gJ();
        TLID7F tlid7f = this.f6rOkeW;
        if (oi1me3gJ) {
            this.whjgU = true;
            tlid7f.f6rOkeW.setValue(new YycEtMW9G((i2 & 4294967295L) | (i << 32)));
        } else if (!this.whjgU) {
            tlid7f.f6rOkeW.setValue(new YycEtMW9G((i2 & 4294967295L) | (i << 32)));
        }
        return fcxfHPJn.Kw4VCW3(i, i2, LQieKsISC.ADIKda, new VBpg0(2, arrayList));
    }
}
