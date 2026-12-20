package defpackage;

import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class agkImcY {
    public int[] HFMOOd6dn;
    public final ShortBuffer UgSSdblux;
    public final FloatBuffer ezDzCv6;
    public final utsFAYc f6rOkeW;
    public final FloatBuffer l844Z;
    public final FloatBuffer ul9uLJUM;
    public final int whjgU;

    public agkImcY(utsFAYc utsfayc) {
        utsfayc.getClass();
        this.f6rOkeW = utsfayc;
        int f6rOkeW = utsfayc.f6rOkeW() * 3;
        this.whjgU = f6rOkeW;
        float[] fArr = utsfayc.f6rOkeW;
        this.ezDzCv6 = GLRender_yePm35I.ezDzCv6(fArr);
        this.ul9uLJUM = EffectDef_vg0.udFZ2CUi(fArr.length);
        this.l844Z = EffectDef_vg0.udFZ2CUi(fArr.length);
        this.UgSSdblux = EffectDef_vg0.NypfFTf(f6rOkeW);
    }
}
