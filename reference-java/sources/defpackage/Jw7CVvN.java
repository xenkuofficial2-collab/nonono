package defpackage;

/* loaded from: classes.dex */
public abstract class Jw7CVvN {
    public static final hUwKQA0KD ezDzCv6;
    public static final jtMa5 f6rOkeW = new jtMa5(new t8uXYFVy(2));
    public static final hUwKQA0KD whjgU;

    static {
        long j = FLGa5.yzolvGg;
        whjgU = new hUwKQA0KD(true, Float.NaN, j);
        ezDzCv6 = new hUwKQA0KD(false, Float.NaN, j);
    }

    public static hUwKQA0KD f6rOkeW(float f, int i, boolean Ads_z) {
        if ((i & 1) != 0) {
            Ads_z = true;
        }
        if ((i & 2) != 0) {
            f = Float.NaN;
        }
        long j = FLGa5.yzolvGg;
        return (zoc2E.whjgU(f, Float.NaN) && FLGa5.ul9uLJUM(j, j)) ? Ads_z ? whjgU : ezDzCv6 : new hUwKQA0KD(Ads_z, f, j);
    }
}
