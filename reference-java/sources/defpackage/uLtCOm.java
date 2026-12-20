package defpackage;

/* loaded from: classes.dex */
public final class uLtCOm implements EFNhD8tqv {
    public final sLCBS ezDzCv6;
    public final xPzoRE f6rOkeW;
    public final OeH2scV0n ul9uLJUM;
    public final int whjgU;

    public uLtCOm(xPzoRE xpzore, int i, sLCBS slcbs, OeH2scV0n oeH2scV0n) {
        this.f6rOkeW = xpzore;
        this.whjgU = i;
        this.ezDzCv6 = slcbs;
        this.ul9uLJUM = oeH2scV0n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uLtCOm) {
            uLtCOm ultcom = (uLtCOm) obj;
            if (this.f6rOkeW == ultcom.f6rOkeW && this.whjgU == ultcom.whjgU && this.ezDzCv6.equals(ultcom.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, ultcom.ul9uLJUM)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.EFNhD8tqv
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        long j2;
        if (udni3or.qLct9R1Ik(uj7tU9.HFMOOd6dn(j)) < uj7tU9.pCMOplmOO(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = uj7tU9.f6rOkeW(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        uOT3x3828 efpUr = udni3or.efpUr(j);
        int min = Math.min(efpUr.ADIKda, uj7tU9.pCMOplmOO(j2));
        return fcxfHPJn.Kw4VCW3(min, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new fnXdGT(this, fcxfHPJn, efpUr, min));
    }

    public final int hashCode() {
        return this.ul9uLJUM.hashCode() + ((this.ezDzCv6.hashCode() + lwH0w.ezDzCv6(this.whjgU, this.f6rOkeW.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f6rOkeW + ", cursorOffset=" + this.whjgU + ", transformedText=" + this.ezDzCv6 + ", textLayoutResultProvider=" + this.ul9uLJUM + ')';
    }
}
