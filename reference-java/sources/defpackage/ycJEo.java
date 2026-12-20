package defpackage;

/* loaded from: classes2.dex */
public final class ycJEo implements mcuUQ {
    public static final ycJEo f6rOkeW = new ycJEo();
    public static final Sjny4R8oI whjgU = new Sjny4R8oI("kotlin.Double", jF3Dn.UgSSdblux);

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        Graphics_o35Jb o35jb = (Graphics_o35Jb) yAHK1u.ul9uLJUM;
        String AAWjF6fH = o35jb.AAWjF6fH();
        try {
            double parseDouble = Double.parseDouble(AAWjF6fH);
            ((BIDjF) yAHK1u.whjgU).f6rOkeW.getClass();
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            EffectDef_merbN6e.Je7HgT(o35jb, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            Graphics_o35Jb.ETXmI(o35jb, "Failed to parse type 'double' for input '" + AAWjF6fH + '\'', 0, 6);
            throw null;
        }
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return whjgU;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        GLRender_NOXDWhz nOXDWhz = (GLRender_NOXDWhz) bpNwn.whjgU;
        if (bpNwn.f6rOkeW) {
            bpNwn.yzolvGg(String.valueOf(doubleValue));
        } else {
            ((pv) nOXDWhz.AAWjF6fH).ADIKda(String.valueOf(doubleValue));
        }
        ((ss89Nh) bpNwn.UgSSdblux).getClass();
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw EffectDef_merbN6e.UgSSdblux(Double.valueOf(doubleValue), ((pv) nOXDWhz.AAWjF6fH).toString());
        }
    }
}
