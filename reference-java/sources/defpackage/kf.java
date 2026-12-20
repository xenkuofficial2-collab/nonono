package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class kf {
    public final int UgSSdblux;
    public final Uri ezDzCv6;
    public final jf f6rOkeW;
    public final int l844Z;
    public final double ul9uLJUM;
    public final Drawable whjgU;

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(2:2|3)|(15:5|6|7|8|9|10|11|12|13|14|15|16|17|18|19)|30|6|7|8|9|10|11|12|13|14|15|16|17|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
    
        defpackage.s90.l844Z();
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002e, code lost:
    
        defpackage.s90.l844Z();
        r0 = 1.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0022, code lost:
    
        defpackage.s90.l844Z();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kf(jf jfVar) {
        Drawable drawable;
        PXDHu f6rOkeW;
        this.f6rOkeW = jfVar;
        Uri uri = null;
        try {
            f6rOkeW = jfVar.f6rOkeW();
        } catch (RemoteException unused) {
            s90.l844Z();
        }
        if (f6rOkeW != null) {
            drawable = (Drawable) Pb4JcqXq.VyNX2(f6rOkeW);
            this.whjgU = drawable;
            uri = this.f6rOkeW.ul9uLJUM();
            this.ezDzCv6 = uri;
            double d = this.f6rOkeW.UgSSdblux();
            this.ul9uLJUM = d;
            int i = -1;
            int i2 = this.f6rOkeW.ETXmI();
            this.l844Z = i2;
            i = this.f6rOkeW.whjgU();
            this.UgSSdblux = i;
        }
        drawable = null;
        this.whjgU = drawable;
        uri = this.f6rOkeW.ul9uLJUM();
        this.ezDzCv6 = uri;
        double d2 = this.f6rOkeW.UgSSdblux();
        this.ul9uLJUM = d2;
        int i3 = -1;
        int i22 = this.f6rOkeW.ETXmI();
        this.l844Z = i22;
        i3 = this.f6rOkeW.whjgU();
        this.UgSSdblux = i3;
    }
}
