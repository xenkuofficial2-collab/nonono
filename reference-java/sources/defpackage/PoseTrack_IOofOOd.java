package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class PoseTrack_IOofOOd extends Dt3zE4z {
    public final PoseTrack_fPHcPXCO K9OlLG;
    public rdD7DNZX7 VqSO4Lt;
    private volatile /* synthetic */ Object _disposer$volatile;
    public final /* synthetic */ C0n40W qLct9R1Ik;
    public static final /* synthetic */ AtomicReferenceFieldUpdater rj2oTU = AtomicReferenceFieldUpdater.newUpdater(PoseTrack_IOofOOd.class, Object.class, "_disposer$volatile");
    public static final /* synthetic */ long rGxYDgGQl = eRfEIjhl.f6rOkeW.objectFieldOffset(PoseTrack_IOofOOd.class.getDeclaredField("_disposer$volatile"));

    public PoseTrack_IOofOOd(C0n40W c0n40W, PoseTrack_fPHcPXCO fphcpxco) {
        this.qLct9R1Ik = c0n40W;
        this.K9OlLG = fphcpxco;
    }

    @Override // defpackage.Dt3zE4z
    public final boolean VqSO4Lt() {
        return false;
    }

    @Override // defpackage.Dt3zE4z
    public final void qLct9R1Ik(Throwable th) {
        PoseTrack_fPHcPXCO fphcpxco = this.K9OlLG;
        if (th != null) {
            ba1 lfEweIeJ = fphcpxco.lfEweIeJ(new XVygzJb0X(th, false), null);
            if (lfEweIeJ != null) {
                fphcpxco.efpUr(lfEweIeJ);
                PoseTrack_BIUVyyM rj2oTU2 = rj2oTU();
                if (rj2oTU2 != null) {
                    rj2oTU2.whjgU();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0n40W.whjgU;
        C0n40W c0n40W = this.qLct9R1Ik;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0n40W) == 0) {
            vRBA7n[] vrba7nArr = c0n40W.f6rOkeW;
            ArrayList arrayList = new ArrayList(vrba7nArr.length);
            for (vRBA7n vrba7n : vrba7nArr) {
                arrayList.add(vrba7n.ezDzCv6());
            }
            fphcpxco.resumeWith(arrayList);
        }
    }

    public final void rGxYDgGQl(PoseTrack_BIUVyyM bIUVyyM) {
        rj2oTU.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, rGxYDgGQl, bIUVyyM);
    }

    public final PoseTrack_BIUVyyM rj2oTU() {
        rj2oTU.getClass();
        return (PoseTrack_BIUVyyM) eRfEIjhl.f6rOkeW.getObjectVolatile(this, rGxYDgGQl);
    }
}
