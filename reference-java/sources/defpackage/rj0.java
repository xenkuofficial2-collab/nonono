package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class rj0 extends trwAAIq {
    public final IBinder HFMOOd6dn;
    public final /* synthetic */ kHWqQYCGQ pCMOplmOO;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public rj0(kHWqQYCGQ khwqqycgq, int i, IBinder iBinder, Bundle bundle) {
        super(khwqqycgq, i, bundle);
        this.pCMOplmOO = khwqqycgq;
        this.HFMOOd6dn = iBinder;
    }

    @Override // defpackage.trwAAIq
    public final boolean f6rOkeW() {
        String interfaceDescriptor;
        kHWqQYCGQ khwqqycgq;
        IBinder iBinder = this.HFMOOd6dn;
        try {
            GLRender_Nah0nt.rj2oTU(iBinder);
            interfaceDescriptor = iBinder.getInterfaceDescriptor();
            khwqqycgq = this.pCMOplmOO;
        } catch (RemoteException unused) {
        }
        if (!khwqqycgq.O6GpiiET().equals(interfaceDescriptor)) {
            new StringBuilder(khwqqycgq.O6GpiiET().length() + 34 + String.valueOf(interfaceDescriptor).length());
            return false;
        }
        IInterface LyrUgTu = khwqqycgq.LyrUgTu(iBinder);
        if (LyrUgTu != null && (khwqqycgq.kYyJL6z(2, 4, LyrUgTu) || khwqqycgq.kYyJL6z(3, 4, LyrUgTu))) {
            khwqqycgq.rGxYDgGQl = null;
            Xaz5EbFQ xaz5EbFQ = khwqqycgq.wZgCypW;
            if (xaz5EbFQ == null) {
                return true;
            }
            xaz5EbFQ.oi1me3gJ();
            return true;
        }
        return false;
    }

    @Override // defpackage.trwAAIq
    public final void whjgU(NmSZyOoG nmSZyOoG) {
        ZqhwpIqb zqhwpIqb = this.pCMOplmOO.K9OlLG;
        if (zqhwpIqb != null) {
            zqhwpIqb.vnhhF08tq(nmSZyOoG);
        }
        System.currentTimeMillis();
    }
}
