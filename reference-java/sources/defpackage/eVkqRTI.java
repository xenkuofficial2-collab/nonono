package defpackage;

import android.window.BackEvent;

/* loaded from: classes.dex */
public final class eVkqRTI {
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final int ul9uLJUM;
    public final float whjgU;

    public eVkqRTI(BackEvent backEvent) {
        IzbvL izbvL = IzbvL.f6rOkeW;
        float ul9uLJUM = izbvL.ul9uLJUM(backEvent);
        float l844Z = izbvL.l844Z(backEvent);
        float whjgU = izbvL.whjgU(backEvent);
        int ezDzCv6 = izbvL.ezDzCv6(backEvent);
        this.f6rOkeW = ul9uLJUM;
        this.whjgU = l844Z;
        this.ezDzCv6 = whjgU;
        this.ul9uLJUM = ezDzCv6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f6rOkeW);
        sb.append(", touchY=");
        sb.append(this.whjgU);
        sb.append(", progress=");
        sb.append(this.ezDzCv6);
        sb.append(", swipeEdge=");
        return v9PYFr2V.LyrUgTu(sb, this.ul9uLJUM, '}');
    }
}
