package defpackage;

/* loaded from: classes.dex */
public final class C1gnnE extends EffectDef_ZbzY8 {
    public final BseKmlQs LyrUgTu;
    public final OEaAD wZgCypW;

    public C1gnnE(BseKmlQs bseKmlQs) {
        OEaAD oEaAD;
        this.LyrUgTu = bseKmlQs;
        if (PoseTrack_qaKvrPKX.VqSO4Lt(bseKmlQs)) {
            oEaAD = null;
        } else {
            oEaAD = Z4fwu.f6rOkeW();
            OEaAD.ul9uLJUM(oEaAD, bseKmlQs);
        }
        this.wZgCypW = oEaAD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1gnnE) {
            return this.LyrUgTu.equals(((C1gnnE) obj).LyrUgTu);
        }
        return false;
    }

    public final int hashCode() {
        return this.LyrUgTu.hashCode();
    }

    @Override // defpackage.EffectDef_ZbzY8
    public final G47j96X qLct9R1Ik() {
        BseKmlQs bseKmlQs = this.LyrUgTu;
        return new G47j96X(bseKmlQs.f6rOkeW, bseKmlQs.whjgU, bseKmlQs.ezDzCv6, bseKmlQs.ul9uLJUM);
    }
}
