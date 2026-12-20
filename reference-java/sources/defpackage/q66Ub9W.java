package defpackage;

/* loaded from: classes2.dex */
public final class q66Ub9W extends Yg7sa7J implements Comparable {
    public final boolean K9OlLG;
    public final boolean LyrUgTu;
    public final int O6GpiiET;
    public final int VqSO4Lt;
    public final int qLct9R1Ik;
    public final int rGxYDgGQl;
    public final int rj2oTU;
    public final boolean v1apS;
    public final boolean wZgCypW;
    public final int yzolvGg;

    public q66Ub9W(int i, b9 b9Var, int i2, MLInfer_Ov0u16d9 ov0u16d9, int i3, String str, String str2) {
        super(i, b9Var, i2);
        int i4;
        int i5 = 0;
        this.LyrUgTu = MediaCodec_z42.BeCsUfuE(i3, false);
        int i6 = this.ETXmI.l844Z;
        ov0u16d9.getClass();
        h41 h41Var = ov0u16d9.qLct9R1Ik;
        this.wZgCypW = 1 == (i6 & 1);
        this.K9OlLG = (i6 & 2) != 0;
        h41 VqSO4Lt = str2 != null ? h41.VqSO4Lt(str2) : h41Var.isEmpty() ? h41.VqSO4Lt("") : h41Var;
        int i7 = 0;
        while (true) {
            if (i7 >= VqSO4Lt.size()) {
                i4 = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = nMQlWfB.pCMOplmOO(this.ETXmI, (String) VqSO4Lt.get(i7), false);
                if (i4 > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.VqSO4Lt = i7;
        this.qLct9R1Ik = i4;
        int Ads_i8 = str2 != null ? 1088 : 0;
        int UI_i9 = this.ETXmI.UgSSdblux;
        int bitCount = (UI_i9 == 0 || UI_i9 != Ads_i8) ? Integer.bitCount(Ads_i8 & UI_i9) : Integer.MAX_VALUE;
        this.rj2oTU = bitCount;
        i42 i42Var = this.ETXmI;
        this.v1apS = (1088 & i42Var.UgSSdblux) != 0;
        int ADIKda = nMQlWfB.ADIKda(i42Var, ov0u16d9.rj2oTU);
        this.rGxYDgGQl = ADIKda;
        int pCMOplmOO = nMQlWfB.pCMOplmOO(this.ETXmI, str, nMQlWfB.HFMOOd6dn(str) == null);
        this.O6GpiiET = pCMOplmOO;
        boolean Ads_z = i4 > 0 || (h41Var.isEmpty() && bitCount > 0) || ((h41Var.isEmpty() && ADIKda != Integer.MAX_VALUE) || this.wZgCypW || (this.K9OlLG && pCMOplmOO > 0));
        if (MediaCodec_z42.BeCsUfuE(i3, ov0u16d9.wG8XtF) && Ads_z) {
            i5 = 1;
        }
        this.yzolvGg = i5;
    }

    @Override // java.lang.Comparable
    /* renamed from: ezDzCv6, reason: merged with bridge method [inline-methods] */
    public final int compareTo(q66Ub9W q66ub9w) {
        y31 ul9uLJUM = y31.f6rOkeW.ul9uLJUM(this.LyrUgTu, q66ub9w.LyrUgTu);
        Integer valueOf = Integer.valueOf(this.VqSO4Lt);
        Integer valueOf2 = Integer.valueOf(q66ub9w.VqSO4Lt);
        DataModel_k51 k51Var = DataModel_k51.AAWjF6fH;
        DataModel_k51 k51Var2 = DataModel_k51.QVd7WzeM;
        y31 f6rOkeW = ul9uLJUM.f6rOkeW(valueOf, valueOf2, k51Var2);
        int i = q66ub9w.qLct9R1Ik;
        int i2 = this.qLct9R1Ik;
        y31 whjgU = f6rOkeW.whjgU(i2, i);
        int i3 = q66ub9w.rj2oTU;
        int i4 = this.rj2oTU;
        y31 ul9uLJUM2 = whjgU.whjgU(i4, i3).f6rOkeW(Integer.valueOf(this.rGxYDgGQl), Integer.valueOf(q66ub9w.rGxYDgGQl), k51Var2).ul9uLJUM(this.wZgCypW, q66ub9w.wZgCypW);
        Boolean valueOf3 = Boolean.valueOf(this.K9OlLG);
        Boolean valueOf4 = Boolean.valueOf(q66ub9w.K9OlLG);
        if (i2 != 0) {
            k51Var = k51Var2;
        }
        y31 whjgU2 = ul9uLJUM2.f6rOkeW(valueOf3, valueOf4, k51Var).whjgU(this.O6GpiiET, q66ub9w.O6GpiiET);
        if (i4 == 0) {
            whjgU2 = whjgU2.ezDzCv6(this.v1apS, q66ub9w.v1apS);
        }
        return whjgU2.l844Z();
    }

    @Override // defpackage.Yg7sa7J
    public final int f6rOkeW() {
        return this.yzolvGg;
    }

    @Override // defpackage.Yg7sa7J
    public final /* bridge */ /* synthetic */ boolean whjgU(Yg7sa7J yg7sa7J) {
        return false;
    }
}
