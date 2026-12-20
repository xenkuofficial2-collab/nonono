package defpackage;

/* loaded from: classes.dex */
public final class FdpW8 {
    public final H2ruV ezDzCv6;
    public final float[] f6rOkeW;
    public final HNN5Y l844Z;
    public final HNN5Y ul9uLJUM;
    public final float whjgU;

    public FdpW8(float[] fArr, float f, H2ruV h2ruV, HNN5Y hnn5y, HNN5Y hnn5y2) {
        this.f6rOkeW = fArr;
        this.whjgU = f;
        this.ezDzCv6 = h2ruV;
        this.ul9uLJUM = hnn5y;
        this.l844Z = hnn5y2;
    }

    public final HNN5Y f6rOkeW(String str) {
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 3015911) {
            if (hashCode == 3530071) {
                if (str.equals("side")) {
                    return this.l844Z;
                }
                return null;
            }
            if (hashCode != 97705513 || !str.equals("front")) {
                return null;
            }
        } else if (!str.equals("back")) {
            return null;
        }
        return this.ul9uLJUM;
    }
}
