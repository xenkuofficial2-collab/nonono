package defpackage;

import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final class ij1 extends ik1 {
    public final Integer K9OlLG;
    public final ol1 LyrUgTu;
    public final ol1 wZgCypW;
    public final ej1 yzolvGg;

    public ij1(ej1 ej1Var, ol1 ol1Var, ol1 ol1Var2, Integer num) {
        this.yzolvGg = ej1Var;
        this.LyrUgTu = ol1Var;
        this.wZgCypW = ol1Var2;
        this.K9OlLG = num;
    }

    public static ij1 nxY6Wnl(w91 w91Var, ol1 ol1Var, Integer num) {
        ol1 f6rOkeW;
        String str = w91Var.AAWjF6fH;
        byte[] bArr = ol1Var.f6rOkeW;
        ej1 ej1Var = new ej1(w91Var);
        w91 w91Var2 = w91.O6GpiiET;
        if (w91Var != w91Var2 && num == null) {
            throw new GeneralSecurityException(lwH0w.LyrUgTu("For given Variant ", str, " the value Ads_of idRequirement must be non-null", new StringBuilder(str.length() + 62)));
        }
        if (w91Var == w91Var2 && num != null) {
            Analytics_BvM6dqV.QVd7WzeM("For given Variant NO_PREFIX the value Ads_of idRequirement must be null");
            return null;
        }
        if (bArr.length != 32) {
            int length = bArr.length;
            throw new GeneralSecurityException(H6OWkXZ5h.wZgCypW("Ed25519 key must be constructed with key Ads_of length 32 bytes, not ", length, new StringBuilder(String.valueOf(length).length() + 65)));
        }
        if (w91Var == w91Var2) {
            f6rOkeW = ed1.f6rOkeW;
        } else if (w91Var == w91.rj2oTU || w91Var == w91.rGxYDgGQl) {
            f6rOkeW = ed1.f6rOkeW(num.intValue());
        } else {
            if (w91Var != w91.qLct9R1Ik) {
                Analytics_xd5R7wH.UgSSdblux("Unknown Variant: ".concat(str));
                return null;
            }
            f6rOkeW = ed1.whjgU(num.intValue());
        }
        return new ij1(ej1Var, ol1Var, f6rOkeW, num);
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final /* synthetic */ e91 BeCsUfuE() {
        return this.yzolvGg;
    }

    @Override // defpackage.ik1
    public final ol1 DeqBrqJkz() {
        return this.wZgCypW;
    }

    @Override // defpackage.EffectDef_L2rF0s4
    public final Integer HyZdy() {
        return this.K9OlLG;
    }
}
