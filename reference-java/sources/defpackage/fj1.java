package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class fj1 extends hk1 {
    public final MediaCodec_q20 LyrUgTu;
    public final ij1 yzolvGg;

    public fj1(ij1 ij1Var, MediaCodec_q20 q20Var) {
        this.yzolvGg = ij1Var;
        this.LyrUgTu = q20Var;
    }

    public static fj1 nxY6Wnl(ij1 ij1Var, MediaCodec_q20 q20Var) {
        ol1 ol1Var = (ol1) q20Var.AAWjF6fH;
        if (ol1Var.f6rOkeW.length != 32) {
            int length = ol1Var.f6rOkeW.length;
            throw new GeneralSecurityException(H6OWkXZ5h.wZgCypW("Ed25519 key must be constructed with key Ads_of length 32 bytes, not ", length, new StringBuilder(String.valueOf(length).length() + 65)));
        }
        if (Arrays.equals(ij1Var.LyrUgTu.whjgU(), ModelVideoImportPipeline.tbvUv(ModelVideoImportPipeline.y5Wb1RRUB(ol1Var.whjgU())))) {
            return new fj1(ij1Var, q20Var);
        }
        Analytics_BvM6dqV.QVd7WzeM("Ed25519 keys mismatch");
        return null;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final e91 BeCsUfuE() {
        return this.yzolvGg.yzolvGg;
    }

    @Override // defpackage.hk1
    public final /* synthetic */ ik1 DeqBrqJkz() {
        return this.yzolvGg;
    }
}
