package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final class ra1 extends o91 {
    public final ol1 LyrUgTu;
    public final Integer wZgCypW;
    public final sa1 yzolvGg;

    public ra1(sa1 sa1Var, ol1 ol1Var, Integer num) {
        this.yzolvGg = sa1Var;
        this.LyrUgTu = ol1Var;
        this.wZgCypW = num;
    }

    public static ra1 nxY6Wnl(sa1 sa1Var, Integer num) {
        ol1 f6rOkeW;
        f91 f91Var = sa1Var.whjgU;
        if (f91Var == f91.K9OlLG) {
            if (num == null) {
                Analytics_BvM6dqV.QVd7WzeM("For given Variant TINK the value Ads_of idRequirement must be non-null");
                return null;
            }
            f6rOkeW = ol1.f6rOkeW(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (f91Var != f91.VqSO4Lt) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(f91Var.AAWjF6fH));
            }
            if (num != null) {
                Analytics_BvM6dqV.QVd7WzeM("For given Variant NO_PREFIX the value Ads_of idRequirement must be null");
                return null;
            }
            f6rOkeW = ol1.f6rOkeW(new byte[0]);
        }
        return new ra1(sa1Var, f6rOkeW, num);
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final /* synthetic */ e91 BeCsUfuE() {
        return this.yzolvGg;
    }

    @Override // defpackage.o91
    public final ol1 DeqBrqJkz() {
        return this.LyrUgTu;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final Integer HyZdy() {
        return this.wZgCypW;
    }
}
