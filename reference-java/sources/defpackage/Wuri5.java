package defpackage;

import android.util.Pair;

/* loaded from: classes2.dex */
public final class Wuri5 implements A0HM74MYr {
    public final A0HM74MYr UgSSdblux;
    public eDfWaj ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public Pair l844Z;
    public A0HM74MYr ul9uLJUM;
    public final hk7Fv72n whjgU;

    public Wuri5(int i) {
        this.f6rOkeW = i;
        switch (i) {
            case 1:
                this.whjgU = new hk7Fv72n(65496, 2, "image/jpeg");
                this.UgSSdblux = new prb8DYQGs();
                break;
            default:
                this.whjgU = new hk7Fv72n(-1, -1, "image/heif");
                this.UgSSdblux = new ZGqhXZC7s();
                break;
        }
    }

    private final void f6rOkeW() {
    }

    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        int i = this.f6rOkeW;
        A0HM74MYr a0HM74MYr = this.whjgU;
        A0HM74MYr a0HM74MYr2 = this.UgSSdblux;
        switch (i) {
            case 0:
                if (this.ul9uLJUM == null) {
                    A0HM74MYr a0HM74MYr3 = (ZGqhXZC7s) a0HM74MYr2;
                    a0HM74MYr3.getClass();
                    if (PoseTrack_qaKvrPKX.rDKpR1(wxsyefda7, true)) {
                        a0HM74MYr = a0HM74MYr3;
                    }
                    this.ul9uLJUM = a0HM74MYr;
                    wxsyefda7.QVd7WzeM();
                    Pair pair = this.l844Z;
                    if (pair != null) {
                        this.ul9uLJUM.pCMOplmOO(((Long) pair.first).longValue(), ((Long) this.l844Z.second).longValue());
                        this.l844Z = null;
                    }
                    A0HM74MYr a0HM74MYr4 = this.ul9uLJUM;
                    eDfWaj edfwaj = this.ezDzCv6;
                    edfwaj.getClass();
                    a0HM74MYr4.UgSSdblux(edfwaj);
                }
                break;
            default:
                if (this.ul9uLJUM == null) {
                    A0HM74MYr a0HM74MYr5 = (prb8DYQGs) a0HM74MYr2;
                    if (a0HM74MYr5.l844Z(wxsyefda7)) {
                        a0HM74MYr = a0HM74MYr5;
                    }
                    this.ul9uLJUM = a0HM74MYr;
                    wxsyefda7.QVd7WzeM();
                    Pair pair2 = this.l844Z;
                    if (pair2 != null) {
                        this.ul9uLJUM.pCMOplmOO(((Long) pair2.first).longValue(), ((Long) this.l844Z.second).longValue());
                        this.l844Z = null;
                    }
                    A0HM74MYr a0HM74MYr6 = this.ul9uLJUM;
                    eDfWaj edfwaj2 = this.ezDzCv6;
                    edfwaj2.getClass();
                    a0HM74MYr6.UgSSdblux(edfwaj2);
                }
                break;
        }
        return this.ul9uLJUM.HFMOOd6dn(wxsyefda7, bds4du);
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        switch (this.f6rOkeW) {
            case 0:
                this.ezDzCv6 = edfwaj;
                break;
            default:
                this.ezDzCv6 = edfwaj;
                break;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
        switch (this.f6rOkeW) {
            case 0:
                ((ZGqhXZC7s) this.UgSSdblux).ezDzCv6();
                break;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        switch (this.f6rOkeW) {
            case 0:
                if (PoseTrack_qaKvrPKX.rDKpR1(wxsyefda7, true)) {
                    return true;
                }
                ((CRHHlzuh) wxsyefda7).LyrUgTu = 0;
                return PoseTrack_qaKvrPKX.rDKpR1(wxsyefda7, false);
            default:
                if (((prb8DYQGs) this.UgSSdblux).l844Z(wxsyefda7)) {
                    return true;
                }
                ((CRHHlzuh) wxsyefda7).LyrUgTu = 0;
                return this.whjgU.l844Z(wxsyefda7);
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        switch (this.f6rOkeW) {
            case 0:
                A0HM74MYr a0HM74MYr = this.ul9uLJUM;
                if (a0HM74MYr == null) {
                    this.l844Z = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    a0HM74MYr.pCMOplmOO(j, j2);
                    break;
                }
            default:
                A0HM74MYr a0HM74MYr2 = this.ul9uLJUM;
                if (a0HM74MYr2 == null) {
                    this.l844Z = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    break;
                } else {
                    a0HM74MYr2.pCMOplmOO(j, j2);
                    break;
                }
        }
    }
}
