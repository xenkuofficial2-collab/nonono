package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class tu implements pr1 {
    public final pu f6rOkeW;

    public tu(pu puVar) {
        this.f6rOkeW = puVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[RETURN] */
    @Override // defpackage.tr1
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String ul9uLJUM() {
        hj0 liteSdkVersion;
        gx gxVar = (gx) UI_un0.j8bBm6Bc(this.f6rOkeW.f6rOkeW()).QVd7WzeM;
        if (gxVar != null) {
            try {
                liteSdkVersion = gxVar.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
            if (liteSdkVersion == null) {
                return liteSdkVersion.QVd7WzeM;
            }
            return null;
        }
        liteSdkVersion = null;
        if (liteSdkVersion == null) {
        }
    }
}
