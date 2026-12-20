package defpackage;

/* loaded from: classes2.dex */
public final class SgkiyX {
    public UI_L6QQSU2yD ezDzCv6;
    public final BDugnCg f6rOkeW;
    public final int ul9uLJUM;
    public final Nhu5dH whjgU;

    public SgkiyX(TTD2x tTD2x, Nhu5dH nhu5dH, long j, long j2, long j3, long j4, long j5, int i) {
        this.whjgU = nhu5dH;
        this.ul9uLJUM = i;
        this.f6rOkeW = new BDugnCg(tTD2x, j, j2, j3, j4, j5);
    }

    public static final int ezDzCv6(wxsYeFdA7 wxsyefda7, long j, Bds4du bds4du) {
        if (j == wxsyefda7.K9OlLG()) {
            return 0;
        }
        bds4du.ADIKda = j;
        return 1;
    }

    public static /* synthetic */ int ul9uLJUM(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final void f6rOkeW(long j) {
        UI_L6QQSU2yD l6QQSU2yD = this.ezDzCv6;
        if (l6QQSU2yD == null || l6QQSU2yD.f6rOkeW != j) {
            BDugnCg bDugnCg = this.f6rOkeW;
            long HFMOOd6dn = bDugnCg.f6rOkeW.HFMOOd6dn(j);
            long j2 = bDugnCg.ezDzCv6;
            long j3 = bDugnCg.ul9uLJUM;
            long j4 = bDugnCg.l844Z;
            long j5 = bDugnCg.UgSSdblux;
            UI_L6QQSU2yD l6QQSU2yD2 = new UI_L6QQSU2yD();
            l6QQSU2yD2.f6rOkeW = j;
            l6QQSU2yD2.whjgU = HFMOOd6dn;
            l6QQSU2yD2.ul9uLJUM = 0L;
            l6QQSU2yD2.l844Z = j2;
            l6QQSU2yD2.UgSSdblux = j3;
            l6QQSU2yD2.HFMOOd6dn = j4;
            l6QQSU2yD2.ezDzCv6 = j5;
            l6QQSU2yD2.pCMOplmOO = UI_L6QQSU2yD.f6rOkeW(HFMOOd6dn, 0L, j2, j3, j4, j5);
            this.ezDzCv6 = l6QQSU2yD2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c2, code lost:
    
        return ezDzCv6(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int whjgU(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        while (true) {
            UI_L6QQSU2yD l6QQSU2yD = this.ezDzCv6;
            l6QQSU2yD.getClass();
            long j = l6QQSU2yD.UgSSdblux;
            long j2 = l6QQSU2yD.HFMOOd6dn;
            long j3 = l6QQSU2yD.pCMOplmOO;
            long j4 = j2 - j;
            long j5 = this.ul9uLJUM;
            Nhu5dH nhu5dH = this.whjgU;
            if (j4 <= j5) {
                this.ezDzCv6 = null;
                nhu5dH.mo306ul9uLJUM();
                return ezDzCv6(wxsyefda7, j, bds4du);
            }
            long K9OlLG = j3 - wxsyefda7.K9OlLG();
            if (K9OlLG < 0 || K9OlLG > 262144) {
                break;
            }
            wxsyefda7.v1apS((int) K9OlLG);
            wxsyefda7.QVd7WzeM();
            RmnVUSP ADIKda = nhu5dH.ADIKda(wxsyefda7, l6QQSU2yD.whjgU);
            int i = ADIKda.f6rOkeW;
            long j6 = ADIKda.whjgU;
            long j7 = ADIKda.ezDzCv6;
            if (i == -3) {
                this.ezDzCv6 = null;
                nhu5dH.mo306ul9uLJUM();
                return ezDzCv6(wxsyefda7, j3, bds4du);
            }
            if (i == -2) {
                l6QQSU2yD.ul9uLJUM = j6;
                l6QQSU2yD.UgSSdblux = j7;
                l6QQSU2yD.pCMOplmOO = UI_L6QQSU2yD.f6rOkeW(l6QQSU2yD.whjgU, j6, l6QQSU2yD.l844Z, j7, l6QQSU2yD.HFMOOd6dn, l6QQSU2yD.ezDzCv6);
            } else {
                if (i != -1) {
                    long K9OlLG2 = j7 - wxsyefda7.K9OlLG();
                    if (K9OlLG2 >= 0 && K9OlLG2 <= 262144) {
                        wxsyefda7.v1apS((int) K9OlLG2);
                    }
                    this.ezDzCv6 = null;
                    nhu5dH.mo306ul9uLJUM();
                    return ezDzCv6(wxsyefda7, j7, bds4du);
                }
                l6QQSU2yD.l844Z = j6;
                l6QQSU2yD.HFMOOd6dn = j7;
                l6QQSU2yD.pCMOplmOO = UI_L6QQSU2yD.f6rOkeW(l6QQSU2yD.whjgU, l6QQSU2yD.ul9uLJUM, j6, l6QQSU2yD.UgSSdblux, j7, l6QQSU2yD.ezDzCv6);
            }
        }
    }
}
