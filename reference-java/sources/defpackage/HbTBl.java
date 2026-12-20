package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class HbTBl implements hObgKq {
    public PoseTrack_fPHcPXCO AAWjF6fH;
    public Object ADIKda = ECAT2t.K9OlLG;
    public final /* synthetic */ aUIWPV QVd7WzeM;

    public HbTBl(aUIWPV auiwpv) {
        this.QVd7WzeM = auiwpv;
    }

    public final Object ezDzCv6() {
        Object obj = this.ADIKda;
        ba1 ba1Var = ECAT2t.K9OlLG;
        if (obj == ba1Var) {
            Analytics_xd5R7wH.UgSSdblux("`hasNext()` has not been invoked");
            return null;
        }
        this.ADIKda = ba1Var;
        if (obj != ECAT2t.ETXmI) {
            return obj;
        }
        Throwable K9OlLG = this.QVd7WzeM.K9OlLG();
        int i = S9sygqj5.f6rOkeW;
        throw K9OlLG;
    }

    @Override // defpackage.hObgKq
    public final void f6rOkeW(LVYjUYW lVYjUYW, int i) {
        PoseTrack_fPHcPXCO fphcpxco = this.AAWjF6fH;
        if (fphcpxco != null) {
            fphcpxco.f6rOkeW(lVYjUYW, i);
        }
    }

    public final Object whjgU(ZoQjxgQI zoQjxgQI) {
        uuPICx5l uupicx5l;
        Object obj = this.ADIKda;
        boolean Ads_z = true;
        if (obj == ECAT2t.K9OlLG || obj == ECAT2t.ETXmI) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = aUIWPV.wZgCypW;
            aUIWPV auiwpv = this.QVd7WzeM;
            uuPICx5l uupicx5l2 = (uuPICx5l) atomicReferenceFieldUpdater.get(auiwpv);
            while (true) {
                if (auiwpv.efpUr()) {
                    this.ADIKda = ECAT2t.ETXmI;
                    Throwable wZgCypW = auiwpv.wZgCypW();
                    if (wZgCypW != null) {
                        int i = S9sygqj5.f6rOkeW;
                        throw wZgCypW;
                    }
                    Ads_z = false;
                } else {
                    long andIncrement = aUIWPV.QVd7WzeM.getAndIncrement(auiwpv);
                    long j = ECAT2t.whjgU;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (uupicx5l2.l844Z != j2) {
                        uupicx5l = auiwpv.yzolvGg(j2, uupicx5l2);
                        if (uupicx5l == null) {
                            continue;
                        }
                    } else {
                        uupicx5l = uupicx5l2;
                    }
                    Object nxY6Wnl = auiwpv.nxY6Wnl(uupicx5l, i2, andIncrement, null);
                    ba1 ba1Var = ECAT2t.yzolvGg;
                    if (nxY6Wnl == ba1Var) {
                        Analytics_xd5R7wH.UgSSdblux("unreachable");
                        return null;
                    }
                    ba1 ba1Var2 = ECAT2t.wZgCypW;
                    if (nxY6Wnl == ba1Var2) {
                        if (andIncrement < auiwpv.O6GpiiET()) {
                            uupicx5l.whjgU();
                        }
                        uupicx5l2 = uupicx5l;
                    } else {
                        if (nxY6Wnl == ECAT2t.LyrUgTu) {
                            aUIWPV auiwpv2 = this.QVd7WzeM;
                            PoseTrack_fPHcPXCO A05T2PMh = EffectDef_ts0.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(zoQjxgQI));
                            try {
                                this.AAWjF6fH = A05T2PMh;
                                Object nxY6Wnl2 = auiwpv2.nxY6Wnl(uupicx5l, i2, andIncrement, this);
                                if (nxY6Wnl2 == ba1Var) {
                                    f6rOkeW(uupicx5l, i2);
                                } else {
                                    if (nxY6Wnl2 == ba1Var2) {
                                        if (andIncrement < auiwpv2.O6GpiiET()) {
                                            uupicx5l.whjgU();
                                        }
                                        uuPICx5l uupicx5l3 = (uuPICx5l) aUIWPV.wZgCypW.get(auiwpv2);
                                        while (true) {
                                            if (auiwpv2.efpUr()) {
                                                PoseTrack_fPHcPXCO fphcpxco = this.AAWjF6fH;
                                                fphcpxco.getClass();
                                                this.AAWjF6fH = null;
                                                this.ADIKda = ECAT2t.ETXmI;
                                                Throwable wZgCypW2 = auiwpv.wZgCypW();
                                                if (wZgCypW2 == null) {
                                                    fphcpxco.resumeWith(Boolean.FALSE);
                                                } else {
                                                    fphcpxco.resumeWith(new DataModel_QTFpCLH(wZgCypW2));
                                                }
                                            } else {
                                                long andIncrement2 = aUIWPV.QVd7WzeM.getAndIncrement(auiwpv2);
                                                long j3 = ECAT2t.whjgU;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (uupicx5l3.l844Z != j4) {
                                                    uuPICx5l yzolvGg = auiwpv2.yzolvGg(j4, uupicx5l3);
                                                    if (yzolvGg != null) {
                                                        uupicx5l3 = yzolvGg;
                                                    }
                                                }
                                                Object nxY6Wnl3 = auiwpv2.nxY6Wnl(uupicx5l3, i3, andIncrement2, this);
                                                if (nxY6Wnl3 == ECAT2t.yzolvGg) {
                                                    f6rOkeW(uupicx5l3, i3);
                                                    break;
                                                }
                                                if (nxY6Wnl3 == ECAT2t.wZgCypW) {
                                                    if (andIncrement2 < auiwpv2.O6GpiiET()) {
                                                        uupicx5l3.whjgU();
                                                    }
                                                } else {
                                                    if (nxY6Wnl3 == ECAT2t.LyrUgTu) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    uupicx5l3.whjgU();
                                                    this.ADIKda = nxY6Wnl3;
                                                    this.AAWjF6fH = null;
                                                }
                                            }
                                        }
                                    } else {
                                        uupicx5l.whjgU();
                                        this.ADIKda = nxY6Wnl2;
                                        this.AAWjF6fH = null;
                                    }
                                    A05T2PMh.YjE2wtb2(Boolean.TRUE, null);
                                }
                                return A05T2PMh.VqSO4Lt();
                            } catch (Throwable th) {
                                A05T2PMh.nccOKIk2y();
                                throw th;
                            }
                        }
                        uupicx5l.whjgU();
                        this.ADIKda = nxY6Wnl;
                    }
                }
            }
        }
        return Boolean.valueOf(Ads_z);
    }
}
