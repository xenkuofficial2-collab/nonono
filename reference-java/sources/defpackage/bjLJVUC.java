package defpackage;

/* loaded from: classes.dex */
public final class bjLJVUC extends S3wmxV {
    public boolean efpUr;
    public xrwK4I kYyJL6z;
    public long nccOKIk2y;
    public long u7AVZt5;
    public final DataModel_V5wTnZ wG8XtF;

    public bjLJVUC(xrwK4I xrwk4i) {
        super(1);
        this.kYyJL6z = xrwk4i;
        this.u7AVZt5 = -9223372034707292160L;
        this.nccOKIk2y = WbezOwy.whjgU(0, 0, 0, 15);
        this.wG8XtF = EffectDef_lpDEzQ097.Nz1TwXGk(null);
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        this.u7AVZt5 = -9223372034707292160L;
        this.efpUr = false;
    }

    @Override // defpackage.S3wmxV, defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        uOT3x3828 efpUr;
        char c;
        long j2;
        vo2GYFx2V vo2gyfx2v;
        long ul9uLJUM;
        vo2GYFx2V vo2gyfx2v2;
        if (fcxfHPJn.oi1me3gJ()) {
            this.nccOKIk2y = j;
            this.efpUr = true;
            efpUr = udni3or.efpUr(j);
        } else {
            efpUr = udni3or.efpUr(this.efpUr ? this.nccOKIk2y : j);
        }
        uOT3x3828 uot3x3828 = efpUr;
        long j3 = (uot3x3828.AAWjF6fH & 4294967295L) | (uot3x3828.ADIKda << 32);
        if (fcxfHPJn.oi1me3gJ()) {
            this.u7AVZt5 = j3;
            c = ' ';
            ul9uLJUM = j3;
            j2 = ul9uLJUM;
        } else {
            long j4 = !YycEtMW9G.f6rOkeW(this.u7AVZt5, -9223372034707292160L) ? this.u7AVZt5 : j3;
            DataModel_V5wTnZ v5wTnZ = this.wG8XtF;
            vo2GYFx2V vo2gyfx2v3 = (vo2GYFx2V) v5wTnZ.getValue();
            if (vo2gyfx2v3 != null) {
                trRDpaY trrdpay = vo2gyfx2v3.f6rOkeW;
                c = ' ';
                j2 = j3;
                boolean Ads_z = (YycEtMW9G.f6rOkeW(j4, ((YycEtMW9G) trrdpay.ul9uLJUM()).f6rOkeW) || ((Boolean) trrdpay.ul9uLJUM.getValue()).booleanValue()) ? false : true;
                if (!YycEtMW9G.f6rOkeW(j4, ((YycEtMW9G) trrdpay.l844Z.getValue()).f6rOkeW) || Ads_z) {
                    vo2gyfx2v3.whjgU = ((YycEtMW9G) trrdpay.ul9uLJUM()).f6rOkeW;
                    vo2gyfx2v2 = vo2gyfx2v3;
                    EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new BLbI3b(vo2gyfx2v2, j4, this, (Skjdi) null), 3);
                } else {
                    vo2gyfx2v2 = vo2gyfx2v3;
                }
                vo2gyfx2v = vo2gyfx2v2;
            } else {
                long j5 = j4;
                c = ' ';
                j2 = j3;
                vo2gyfx2v = new vo2GYFx2V(new trRDpaY(new YycEtMW9G(j5), EffectDef_uz.LyrUgTu, new YycEtMW9G(4294967297L), 8), j5);
            }
            v5wTnZ.setValue(vo2gyfx2v);
            ul9uLJUM = WbezOwy.ul9uLJUM(j, ((YycEtMW9G) vo2gyfx2v.f6rOkeW.ul9uLJUM()).f6rOkeW);
        }
        int i = (int) (ul9uLJUM >> c);
        int i2 = (int) (ul9uLJUM & 4294967295L);
        return fcxfHPJn.Kw4VCW3(i, i2, LQieKsISC.ADIKda, new Zao3UbaK(this, j2, i, i2, fcxfHPJn, uot3x3828));
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        this.wG8XtF.setValue(null);
    }
}
