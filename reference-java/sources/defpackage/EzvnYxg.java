package defpackage;

/* loaded from: classes.dex */
public final class EzvnYxg extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ AssetMgmt_rZXh6A5 AAWjF6fH;
    public final /* synthetic */ AssetMgmt_Yu0bm ADIKda;
    public final /* synthetic */ boolean ETXmI;
    public final /* synthetic */ float QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public EzvnYxg(AssetMgmt_Yu0bm yu0bm, AssetMgmt_rZXh6A5 rzxh6a5, float f, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = yu0bm;
        this.AAWjF6fH = rzxh6a5;
        this.QVd7WzeM = f;
        this.ETXmI = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new EzvnYxg(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        EzvnYxg ezvnYxg = (EzvnYxg) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ezvnYxg.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        AssetMgmt_Yu0bm yu0bm = this.ADIKda;
        AssetMgmt_rZXh6A5 rzxh6a5 = yu0bm.LyrUgTu;
        DataModel_V5wTnZ v5wTnZ = yu0bm.UgSSdblux;
        if (rzxh6a5 == this.AAWjF6fH && (((LZca1) v5wTnZ.getValue()) instanceof JspeMQaG)) {
            v5wTnZ.setValue(new JspeMQaG(this.QVd7WzeM, this.ETXmI));
        }
        return RHta768t.f6rOkeW;
    }
}
