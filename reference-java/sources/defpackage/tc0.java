package defpackage;

import android.os.ParcelFileDescriptor;

/* loaded from: classes2.dex */
public final class tc0 extends Ads_ln {
    public final pn AAWjF6fH;
    public final pq ADIKda;

    public tc0(pq pqVar, pn pnVar) {
        this.ADIKda = pqVar;
        this.AAWjF6fH = pnVar;
    }

    @Override // defpackage.mn
    public final void IBQujCqNK(ParcelFileDescriptor parcelFileDescriptor, pn pnVar) {
        this.ADIKda.f6rOkeW(new cd0(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), pnVar));
    }

    @Override // defpackage.mn
    public final void YaynioL8(b5 b5Var) {
        b5Var.getClass();
        this.ADIKda.whjgU(new y3(b5Var.ADIKda, b5Var.AAWjF6fH));
    }

    @Override // defpackage.mn
    public final void oBrRiE0vj(ParcelFileDescriptor parcelFileDescriptor) {
        this.ADIKda.f6rOkeW(new cd0(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.AAWjF6fH));
    }
}
