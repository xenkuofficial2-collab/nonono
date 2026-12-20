package defpackage;

/* loaded from: classes.dex */
public final class lmAat implements luC5pdV {
    public final int ADIKda;

    public lmAat(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.luC5pdV
    public final long UgSSdblux(ulLZ5hwB ullz5hwb, long j, bf7HG bf7hg, long j2) {
        int i = (int) (j2 >> 32);
        int ul9uLJUM = ((ullz5hwb.ul9uLJUM() - i) / 2) + ullz5hwb.f6rOkeW;
        if (ul9uLJUM < 0) {
            ul9uLJUM = ullz5hwb.f6rOkeW;
        } else if (ul9uLJUM + i > ((int) (j >> 32))) {
            ul9uLJUM = ullz5hwb.ezDzCv6 - i;
        }
        int i2 = ullz5hwb.whjgU - ((int) (j2 & 4294967295L));
        int i3 = this.ADIKda;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = ullz5hwb.ul9uLJUM + i3;
        }
        return (ul9uLJUM << 32) | (i4 & 4294967295L);
    }
}
