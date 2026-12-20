package defpackage;

/* loaded from: classes.dex */
public abstract class KmDc1 {
    public final UI_E9psu f6rOkeW;
    public SZfC1kKe[] whjgU;

    public KmDc1() {
        this(new UI_E9psu((UI_E9psu) null));
    }

    public abstract void HFMOOd6dn(SZfC1kKe sZfC1kKe);

    public void UgSSdblux(SZfC1kKe sZfC1kKe) {
    }

    public void ezDzCv6(int i, SZfC1kKe sZfC1kKe) {
        if (this.whjgU == null) {
            this.whjgU = new SZfC1kKe[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.whjgU[PoseTrack_WFQv2VwP.yzolvGg(i2)] = sZfC1kKe;
            }
        }
    }

    public final void f6rOkeW() {
        SZfC1kKe[] sZfC1kKeArr = this.whjgU;
        if (sZfC1kKeArr != null) {
            SZfC1kKe sZfC1kKe = sZfC1kKeArr[0];
            SZfC1kKe sZfC1kKe2 = sZfC1kKeArr[1];
            UI_E9psu e9psu = this.f6rOkeW;
            if (sZfC1kKe2 == null) {
                sZfC1kKe2 = e9psu.f6rOkeW.HFMOOd6dn(2);
            }
            if (sZfC1kKe == null) {
                sZfC1kKe = e9psu.f6rOkeW.HFMOOd6dn(1);
            }
            HFMOOd6dn(SZfC1kKe.f6rOkeW(sZfC1kKe, sZfC1kKe2));
            SZfC1kKe sZfC1kKe3 = this.whjgU[PoseTrack_WFQv2VwP.yzolvGg(16)];
            if (sZfC1kKe3 != null) {
                UgSSdblux(sZfC1kKe3);
            }
            SZfC1kKe sZfC1kKe4 = this.whjgU[PoseTrack_WFQv2VwP.yzolvGg(32)];
            if (sZfC1kKe4 != null) {
                ul9uLJUM(sZfC1kKe4);
            }
            SZfC1kKe sZfC1kKe5 = this.whjgU[PoseTrack_WFQv2VwP.yzolvGg(64)];
            if (sZfC1kKe5 != null) {
                pCMOplmOO(sZfC1kKe5);
            }
        }
    }

    public abstract void l844Z(SZfC1kKe sZfC1kKe);

    public void pCMOplmOO(SZfC1kKe sZfC1kKe) {
    }

    public void ul9uLJUM(SZfC1kKe sZfC1kKe) {
    }

    public abstract UI_E9psu whjgU();

    public KmDc1(UI_E9psu e9psu) {
        this.f6rOkeW = e9psu;
    }
}
