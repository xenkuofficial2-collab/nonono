package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class uuPICx5l extends LVYjUYW {
    public final aUIWPV HFMOOd6dn;
    public final /* synthetic */ AtomicReferenceArray pCMOplmOO;

    public uuPICx5l(long j, uuPICx5l uupicx5l, aUIWPV auiwpv, int i) {
        super(j, uupicx5l, i);
        this.HFMOOd6dn = auiwpv;
        this.pCMOplmOO = new AtomicReferenceArray(ECAT2t.whjgU * 2);
    }

    @Override // defpackage.LVYjUYW
    public final int AAWjF6fH() {
        return ECAT2t.whjgU;
    }

    public final void K9OlLG(int i, boolean Ads_z) {
        if (Ads_z) {
            aUIWPV auiwpv = this.HFMOOd6dn;
            auiwpv.getClass();
            auiwpv.udFZ2CUi((this.l844Z * ECAT2t.whjgU) + i);
        }
        ETXmI();
    }

    public final boolean LyrUgTu(Object obj, int i, Object obj2) {
        return x81uH1X.v1apS(this.pCMOplmOO, (i * 2) + 1, obj, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0047, code lost:
    
        VqSO4Lt(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004a, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004c, code lost:
    
        r2.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // defpackage.LVYjUYW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void QVd7WzeM(int i, URTwCe9Pt uRTwCe9Pt) {
        int i2 = ECAT2t.whjgU;
        boolean Ads_z = i >= i2;
        if (Ads_z) {
            i -= i2;
        }
        this.pCMOplmOO.get(i * 2);
        while (true) {
            Object wZgCypW = wZgCypW(i);
            boolean z2 = wZgCypW instanceof hObgKq;
            aUIWPV auiwpv = this.HFMOOd6dn;
            if (z2 || (wZgCypW instanceof QhxRGREh)) {
                if (LyrUgTu(wZgCypW, i, Ads_z ? ECAT2t.AAWjF6fH : ECAT2t.QVd7WzeM)) {
                    VqSO4Lt(i, null);
                    K9OlLG(i, !Ads_z);
                    if (Ads_z) {
                        auiwpv.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (wZgCypW == ECAT2t.AAWjF6fH || wZgCypW == ECAT2t.QVd7WzeM) {
                    break;
                }
                if (wZgCypW != ECAT2t.HFMOOd6dn && wZgCypW != ECAT2t.UgSSdblux) {
                    if (wZgCypW == ECAT2t.ADIKda || wZgCypW == ECAT2t.ul9uLJUM || wZgCypW == ECAT2t.ETXmI) {
                        return;
                    }
                    Analytics_hLre3N.QVd7WzeM(wZgCypW, "unexpected state: ");
                    return;
                }
            }
        }
    }

    public final void VqSO4Lt(int i, Object obj) {
        this.pCMOplmOO.set(i * 2, obj);
    }

    public final void qLct9R1Ik(int i, Object obj) {
        this.pCMOplmOO.set((i * 2) + 1, obj);
    }

    public final Object wZgCypW(int i) {
        return this.pCMOplmOO.get((i * 2) + 1);
    }
}
