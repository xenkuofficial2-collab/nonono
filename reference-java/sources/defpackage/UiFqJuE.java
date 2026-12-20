package defpackage;

/* loaded from: classes.dex */
public final class UiFqJuE implements BjKJWH {
    public final RYpepIW ezDzCv6;
    public final /* synthetic */ BjKJWH f6rOkeW;
    public final RYpepIW whjgU;

    public UiFqJuE(BjKJWH bjKJWH, final xPzoRE xpzore) {
        this.f6rOkeW = bjKJWH;
        final int i = 0;
        this.whjgU = EffectDef_lpDEzQ097.rj2oTU(new OeH2scV0n() { // from class: a34d7AZ
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i2 = i;
                xPzoRE xpzore2 = xpzore;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(xpzore2.f6rOkeW.HFMOOd6dn() < xpzore2.whjgU.HFMOOd6dn());
                    default:
                        return Boolean.valueOf(xpzore2.f6rOkeW.HFMOOd6dn() > TimelineKeyframeEngine.ezDzCv6);
                }
            }
        });
        final int i2 = 1;
        this.ezDzCv6 = EffectDef_lpDEzQ097.rj2oTU(new OeH2scV0n() { // from class: a34d7AZ
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i22 = i2;
                xPzoRE xpzore2 = xpzore;
                switch (i22) {
                    case 0:
                        return Boolean.valueOf(xpzore2.f6rOkeW.HFMOOd6dn() < xpzore2.whjgU.HFMOOd6dn());
                    default:
                        return Boolean.valueOf(xpzore2.f6rOkeW.HFMOOd6dn() > TimelineKeyframeEngine.ezDzCv6);
                }
            }
        });
    }

    @Override // defpackage.BjKJWH
    public final boolean ezDzCv6() {
        return ((Boolean) this.whjgU.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return this.f6rOkeW.f6rOkeW();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return this.f6rOkeW.l844Z(f);
    }

    @Override // defpackage.BjKJWH
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        return this.f6rOkeW.ul9uLJUM(thEksu, hZG6iE9, zoQjxgQI);
    }

    @Override // defpackage.BjKJWH
    public final boolean whjgU() {
        return ((Boolean) this.ezDzCv6.getValue()).booleanValue();
    }
}
