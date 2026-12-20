package defpackage;

/* loaded from: classes.dex */
public final class LAVK9Om2 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public LAVK9Om2(FfwSpBk ffwSpBk, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = ffwSpBk;
        this.QVd7WzeM = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                return new LAVK9Om2(Ads_z, (B4gjIPEOo) obj2, skjdi);
            default:
                return new LAVK9Om2((FfwSpBk) obj2, Ads_z, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((LAVK9Om2) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj2 = this.ETXmI;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                B4gjIPEOo b4gjIPEOo = (B4gjIPEOo) obj2;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (Ads_z) {
                        if (!b4gjIPEOo.ul9uLJUM) {
                            b4gjIPEOo.ul9uLJUM = true;
                            DataModel_rDGEZzxE rdgezzxe = OR1Qejm.f6rOkeW;
                            rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                        }
                    } else if (b4gjIPEOo.ul9uLJUM) {
                        this.AAWjF6fH = 1;
                        if (EffectDef_vg0.nccOKIk2y(150L, this) == chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                b4gjIPEOo.ul9uLJUM = false;
                OR1Qejm.f6rOkeW();
                return rHta768t;
            default:
                FfwSpBk ffwSpBk = (FfwSpBk) obj2;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (!daAp3zg.ezDzCv6(ffwSpBk.yzolvGg().whjgU)) {
                        MIeAzqgv mIeAzqgv = ffwSpBk.HFMOOd6dn;
                        if (mIeAzqgv != null) {
                            hLW7qcz NypfFTf = EffectDef_uz.NypfFTf(PoseTrack_fr1.ul9uLJUM(ffwSpBk.yzolvGg()));
                            this.AAWjF6fH = 1;
                            ((lxCMWw) mIeAzqgv).f6rOkeW(NypfFTf);
                            if (rHta768t == chvqd) {
                                return chvqd;
                            }
                        }
                    }
                    return rHta768t;
                }
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (Ads_z) {
                    int l844Z = daAp3zg.l844Z(ffwSpBk.yzolvGg().whjgU);
                    TYxuuP l844Z2 = FfwSpBk.l844Z(ffwSpBk.yzolvGg().f6rOkeW, PoseTrack_ATPsxy9L.HFMOOd6dn(l844Z, l844Z));
                    ffwSpBk.ezDzCv6.invoke(l844Z2);
                    ffwSpBk.v1apS = new daAp3zg(l844Z2.whjgU);
                    ffwSpBk.K9OlLG(g6ImBxL5.ADIKda);
                }
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public LAVK9Om2(boolean Ads_z, B4gjIPEOo b4gjIPEOo, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = Ads_z;
        this.ETXmI = b4gjIPEOo;
    }
}
