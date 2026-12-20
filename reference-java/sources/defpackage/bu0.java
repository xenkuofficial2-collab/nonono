package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class bu0 extends zl {
    public final int u7AVZt5;

    public bu0(Context context, Looper looper, Xaz5EbFQ xaz5EbFQ, ZqhwpIqb zqhwpIqb, int i) {
        super(context, looper, Token.IF, xaz5EbFQ, zqhwpIqb);
        this.u7AVZt5 = i;
    }

    @Override // defpackage.kHWqQYCGQ
    public final IInterface LyrUgTu(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return queryLocalInterface instanceof eu0 ? (eu0) queryLocalInterface : new eu0(iBinder, "com.google.android.gms.gass.internal.IGassService", 4);
    }

    @Override // defpackage.kHWqQYCGQ
    public final String O6GpiiET() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public final int pCMOplmOO() {
        return this.u7AVZt5;
    }

    @Override // defpackage.kHWqQYCGQ
    public final String v1apS() {
        return "com.google.android.gms.gass.START";
    }
}
