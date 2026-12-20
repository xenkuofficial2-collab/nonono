package defpackage;

import java.Ads_io.EOFException;

/* loaded from: classes2.dex */
public final class AgH2zNhBE implements n54HmY39p {
    public final long AAWjF6fH;
    public final AkGeg ADIKda;
    public final odUIEEg ETXmI;
    public long K9OlLG;
    public long LyrUgTu;
    public final long QVd7WzeM;
    public long VqSO4Lt;
    public long qLct9R1Ik;
    public long rGxYDgGQl;
    public long rj2oTU;
    public long wZgCypW;
    public int yzolvGg;

    public AgH2zNhBE(odUIEEg oduieeg, long j, long j2, long j3, long j4, boolean Ads_z) {
        PoseTrack_ATPsxy9L.IexGxNR(j >= 0 && j2 > j);
        this.ETXmI = oduieeg;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        if (j3 == j2 - j || Ads_z) {
            this.LyrUgTu = j4;
            this.yzolvGg = 4;
        } else {
            this.yzolvGg = 0;
        }
        this.ADIKda = new AkGeg();
    }

    @Override // defpackage.n54HmY39p
    public final /* bridge */ /* synthetic */ q9tsaq UgSSdblux() {
        if (this.LyrUgTu != 0) {
            return new dwbyZZfLW(this);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.n54HmY39p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long l844Z(wxsYeFdA7 wxsyefda7) {
        AkGeg akGeg;
        long j;
        ?? r3;
        long j2;
        AkGeg akGeg2;
        long j3;
        long max;
        AkGeg akGeg3;
        long j4;
        int i = this.yzolvGg;
        long j5 = this.QVd7WzeM;
        AkGeg akGeg4 = this.ADIKda;
        if (i == 0) {
            akGeg = akGeg4;
            j = 0;
            long K9OlLG = wxsyefda7.K9OlLG();
            this.wZgCypW = K9OlLG;
            this.yzolvGg = 1;
            long j6 = (-65307) + j5;
            if (j6 > K9OlLG) {
                return j6;
            }
            r3 = 0;
        } else if (i != 1) {
            if (i == 2) {
                long j7 = this.VqSO4Lt;
                long j8 = this.qLct9R1Ik;
                if (j7 == j8) {
                    akGeg2 = akGeg4;
                    max = -1;
                    j3 = -1;
                } else {
                    long K9OlLG2 = wxsyefda7.K9OlLG();
                    if (akGeg4.f6rOkeW(wxsyefda7, j8)) {
                        akGeg4.whjgU(wxsyefda7, false);
                        wxsyefda7.QVd7WzeM();
                        long j9 = this.K9OlLG;
                        long j10 = akGeg4.whjgU;
                        long j11 = j9 - j10;
                        j2 = 2;
                        int i2 = akGeg4.ul9uLJUM + akGeg4.l844Z;
                        if (j11 < 0 || j11 >= 72000) {
                            if (j11 < 0) {
                                this.qLct9R1Ik = K9OlLG2;
                                this.rGxYDgGQl = j10;
                            } else {
                                this.VqSO4Lt = wxsyefda7.K9OlLG() + i2;
                                this.rj2oTU = j10;
                            }
                            long j12 = this.qLct9R1Ik;
                            long j13 = this.VqSO4Lt;
                            long j14 = j12 - j13;
                            if (j14 < 100000) {
                                this.qLct9R1Ik = j13;
                                akGeg2 = akGeg4;
                                j3 = -1;
                                max = j13;
                            } else {
                                akGeg2 = akGeg4;
                                long K9OlLG3 = wxsyefda7.K9OlLG() - (i2 * (j11 <= 0 ? 2L : 1L));
                                j3 = -1;
                                String str = to0.f6rOkeW;
                                max = Math.max(j13, Math.min(((j11 * j14) / (this.rGxYDgGQl - this.rj2oTU)) + K9OlLG3, j12 - 1));
                            }
                        } else {
                            akGeg2 = akGeg4;
                            max = -1;
                            j3 = -1;
                        }
                        if (max == j3) {
                            return max;
                        }
                        this.yzolvGg = 3;
                        akGeg3 = akGeg2;
                        j4 = j3;
                    } else {
                        max = this.VqSO4Lt;
                        if (max == K9OlLG2) {
                            Analytics_hLre3N.ETXmI("No ogg page can be found.");
                            return 0L;
                        }
                        akGeg2 = akGeg4;
                        j3 = -1;
                    }
                }
                j2 = 2;
                if (max == j3) {
                }
            } else {
                if (i != 3) {
                    return -1L;
                }
                akGeg3 = akGeg4;
                j4 = -1;
                j2 = 2;
            }
            while (true) {
                akGeg3.f6rOkeW(wxsyefda7, j4);
                akGeg3.whjgU(wxsyefda7, false);
                if (akGeg3.whjgU > this.K9OlLG) {
                    wxsyefda7.QVd7WzeM();
                    this.yzolvGg = 4;
                    return -(this.rj2oTU + j2);
                }
                wxsyefda7.v1apS(akGeg3.ul9uLJUM + akGeg3.l844Z);
                this.VqSO4Lt = wxsyefda7.K9OlLG();
                this.rj2oTU = akGeg3.whjgU;
                j4 = -1;
            }
        } else {
            akGeg = akGeg4;
            j = 0;
            r3 = 0;
        }
        akGeg.f6rOkeW = r3;
        akGeg.whjgU = j;
        akGeg.ezDzCv6 = r3;
        akGeg.ul9uLJUM = r3;
        akGeg.l844Z = r3;
        if (!akGeg.f6rOkeW(wxsyefda7, -1L)) {
            throw new EOFException();
        }
        akGeg.whjgU(wxsyefda7, r3);
        wxsyefda7.v1apS(akGeg.ul9uLJUM + akGeg.l844Z);
        long j15 = akGeg.whjgU;
        while ((akGeg.f6rOkeW & 4) != 4 && akGeg.f6rOkeW(wxsyefda7, -1L) && wxsyefda7.K9OlLG() < j5 && akGeg.whjgU(wxsyefda7, true)) {
            try {
                wxsyefda7.v1apS(akGeg.ul9uLJUM + akGeg.l844Z);
                j15 = akGeg.whjgU;
            } catch (EOFException unused) {
            }
        }
        this.LyrUgTu = j15;
        this.yzolvGg = 4;
        return this.wZgCypW;
    }

    @Override // defpackage.n54HmY39p
    public final void pCMOplmOO(long j) {
        long j2 = this.LyrUgTu - 1;
        String str = to0.f6rOkeW;
        this.K9OlLG = Math.max(0L, Math.min(j, j2));
        this.yzolvGg = 2;
        this.VqSO4Lt = this.AAWjF6fH;
        this.qLct9R1Ik = this.QVd7WzeM;
        this.rj2oTU = 0L;
        this.rGxYDgGQl = this.LyrUgTu;
    }
}
