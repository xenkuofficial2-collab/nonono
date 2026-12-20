package defpackage;

/* loaded from: classes2.dex */
public final class oe1 extends EffectDef_L2rF0s4 {
    public final MediaCodec_q20 LyrUgTu;
    public final pe1 yzolvGg;

    public oe1(pe1 pe1Var, MediaCodec_q20 q20Var) {
        this.yzolvGg = pe1Var;
        this.LyrUgTu = q20Var;
    }

    public static oe1 DeqBrqJkz(pe1 pe1Var, MediaCodec_q20 q20Var) {
        if (pe1Var.f6rOkeW == ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            return new oe1(pe1Var, q20Var);
        }
        Analytics_BvM6dqV.QVd7WzeM("Key size mismatch");
        return null;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final /* synthetic */ e91 BeCsUfuE() {
        return this.yzolvGg;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final Integer HyZdy() {
        return null;
    }
}
