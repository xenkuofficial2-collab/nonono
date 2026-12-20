package defpackage;

import android.os.BadParcelableException;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class hy extends oJAT1m {
    public final mz1 AAWjF6fH;

    public hy(mz1 mz1Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 2);
        this.AAWjF6fH = mz1Var;
    }

    @Override // defpackage.oJAT1m
    public final boolean ZcicS(Parcel parcel, int i) {
        if (i != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        int i2 = r1.f6rOkeW;
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(lwH0w.pCMOplmOO(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
        this.AAWjF6fH.f6rOkeW(Integer.valueOf(readInt));
        return true;
    }
}
