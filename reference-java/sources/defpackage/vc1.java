package defpackage;

/* loaded from: classes2.dex */
public final class vc1 extends EffectDef_L2rF0s4 {
    public final Graphics_VfGLH9F yzolvGg;

    public vc1(Graphics_VfGLH9F vfGLH9F) {
        this.yzolvGg = vfGLH9F;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final e91 BeCsUfuE() {
        Graphics_VfGLH9F vfGLH9F = this.yzolvGg;
        return new uc1((String) vfGLH9F.AAWjF6fH, (g91) vfGLH9F.yzolvGg);
    }

    public final ol1 DeqBrqJkz() {
        Graphics_VfGLH9F vfGLH9F = this.yzolvGg;
        g91 g91Var = (g91) vfGLH9F.yzolvGg;
        Integer num = (Integer) vfGLH9F.LyrUgTu;
        if (g91Var == g91.UgSSdblux) {
            return ol1.f6rOkeW(new byte[0]);
        }
        if (g91Var == g91.ul9uLJUM) {
            return ed1.whjgU(num.intValue());
        }
        if (g91Var == g91.l844Z || g91Var == g91.HFMOOd6dn) {
            return ed1.f6rOkeW(num.intValue());
        }
        Analytics_BvM6dqV.QVd7WzeM("Unknown output prefix type");
        return null;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final Integer HyZdy() {
        return (Integer) this.yzolvGg.LyrUgTu;
    }
}
