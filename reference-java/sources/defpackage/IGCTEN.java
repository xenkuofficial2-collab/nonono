package defpackage;

/* loaded from: classes.dex */
public final class IGCTEN implements RIs4oPKOG, Skjdi {
    public final PoseTrack_fPHcPXCO AAWjF6fH;
    public final /* synthetic */ PoseTrack_QktTpJUK ADIKda;
    public final /* synthetic */ PoseTrack_QktTpJUK LyrUgTu;
    public PoseTrack_fPHcPXCO QVd7WzeM;
    public gLc475y7 ETXmI = gLc475y7.AAWjF6fH;
    public final eNIMli yzolvGg = eNIMli.ADIKda;

    public IGCTEN(PoseTrack_QktTpJUK qktTpJUK, PoseTrack_fPHcPXCO fphcpxco) {
        this.LyrUgTu = qktTpJUK;
        this.ADIKda = qktTpJUK;
        this.AAWjF6fH = fphcpxco;
    }

    @Override // defpackage.RIs4oPKOG
    public final float A05T2PMh(float f) {
        return f / this.ADIKda.f6rOkeW();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ADIKda(long j, HZG6iE9 hZG6iE9, NiMjmtpSR niMjmtpSR) {
        MJImglLmc mJImglLmc;
        int i;
        try {
            if (niMjmtpSR instanceof MJImglLmc) {
                mJImglLmc = (MJImglLmc) niMjmtpSR;
                int i2 = mJImglLmc.QVd7WzeM;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    mJImglLmc.QVd7WzeM = i2 - Integer.MIN_VALUE;
                    Object obj = mJImglLmc.ADIKda;
                    i = mJImglLmc.QVd7WzeM;
                    if (i == 0) {
                        if (i == 1) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return obj;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    mJImglLmc.QVd7WzeM = 1;
                    Object UgSSdblux = UgSSdblux(j, hZG6iE9, mJImglLmc);
                    Object obj2 = cHVQD.ADIKda;
                    return UgSSdblux == obj2 ? obj2 : UgSSdblux;
                }
            }
            if (i == 0) {
            }
        } catch (Pa94c unused) {
            return null;
        }
        mJImglLmc = new MJImglLmc(this, niMjmtpSR);
        Object obj3 = mJImglLmc.ADIKda;
        i = mJImglLmc.QVd7WzeM;
    }

    @Override // defpackage.RIs4oPKOG
    public final float JYycKj(float f) {
        return this.ADIKda.f6rOkeW() * f;
    }

    @Override // defpackage.RIs4oPKOG
    public final long O6GpiiET(float f) {
        return this.ADIKda.O6GpiiET(f);
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        return this.ADIKda.QsFrG();
    }

    @Override // defpackage.RIs4oPKOG
    public final float RB9Whqf(long j) {
        return this.ADIKda.RB9Whqf(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* JADX WARN: Type inference failed for: r12v0, types: [HZG6iE9] */
    /* JADX WARN: Type inference failed for: r9v0, types: [IGCTEN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r9v4, types: [lbPc7RGt0] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object UgSSdblux(long j, HZG6iE9 hZG6iE9, NiMjmtpSR niMjmtpSR) {
        C7F0ul c7F0ul;
        int i;
        PoseTrack_fPHcPXCO fphcpxco;
        try {
            if (niMjmtpSR instanceof C7F0ul) {
                c7F0ul = (C7F0ul) niMjmtpSR;
                int i2 = c7F0ul.ETXmI;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c7F0ul.ETXmI = i2 - Integer.MIN_VALUE;
                    Object obj = c7F0ul.AAWjF6fH;
                    i = c7F0ul.ETXmI;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (j <= 0 && (fphcpxco = this.QVd7WzeM) != null) {
                            fphcpxco.resumeWith(new DataModel_QTFpCLH(new Pa94c(j)));
                        }
                        gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi(this.LyrUgTu.Wfzx5PyIL(), null, null, new XV0gxQ(j, (Object) this, (Skjdi) null, 5), 3);
                        c7F0ul.ADIKda = udFZ2CUi;
                        c7F0ul.ETXmI = 1;
                        obj = hZG6iE9.invoke(this, c7F0ul);
                        cHVQD chvqd = cHVQD.ADIKda;
                        this = udFZ2CUi;
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gmEdy1 gmedy1 = c7F0ul.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        this = gmedy1;
                    }
                    this.f6rOkeW(cwBtZUQW.AAWjF6fH);
                    return obj;
                }
            }
            if (i != 0) {
            }
            this.f6rOkeW(cwBtZUQW.AAWjF6fH);
            return obj;
        } catch (Throwable th) {
            this.f6rOkeW(cwBtZUQW.AAWjF6fH);
            throw th;
        }
        c7F0ul = new C7F0ul(this, niMjmtpSR);
        Object obj2 = c7F0ul.AAWjF6fH;
        i = c7F0ul.ETXmI;
    }

    @Override // defpackage.RIs4oPKOG
    public final float UhKhm3qDn(int i) {
        return this.ADIKda.UhKhm3qDn(i);
    }

    public final long ezDzCv6() {
        PoseTrack_QktTpJUK qktTpJUK = this.LyrUgTu;
        long rhcemTaC = qktTpJUK.rhcemTaC(EffectDef_ts0.tGbU5au(qktTpJUK).j8bBm6Bc.ul9uLJUM());
        long j = qktTpJUK.lfEweIeJ;
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (rhcemTaC >> 32)) - ((int) (j >> 32))) / 2.0f;
        float max2 = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (rhcemTaC & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        return this.ADIKda.f6rOkeW();
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return this.yzolvGg;
    }

    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        PoseTrack_QktTpJUK qktTpJUK = this.LyrUgTu;
        synchronized (qktTpJUK.wDcZsq) {
            qktTpJUK.YjE2wtb2.ETXmI(this);
        }
        this.AAWjF6fH.resumeWith(obj);
    }

    @Override // defpackage.RIs4oPKOG
    public final long rhcemTaC(long j) {
        return this.ADIKda.rhcemTaC(j);
    }

    @Override // defpackage.RIs4oPKOG
    public final int tbvUv(float f) {
        return this.ADIKda.tbvUv(f);
    }

    public final KDFtU ul9uLJUM() {
        return EffectDef_ts0.tGbU5au(this.LyrUgTu).j8bBm6Bc;
    }

    @Override // defpackage.RIs4oPKOG
    public final long v1apS(long j) {
        return this.ADIKda.v1apS(j);
    }

    @Override // defpackage.RIs4oPKOG
    public final long vnhhF08tq(float f) {
        return this.ADIKda.vnhhF08tq(f);
    }

    @Override // defpackage.RIs4oPKOG
    public final float wG8XtF(long j) {
        return this.ADIKda.wG8XtF(j);
    }

    public final Object whjgU(gLc475y7 glc475y7, Skjdi skjdi) {
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
        fphcpxco.rj2oTU();
        this.ETXmI = glc475y7;
        this.QVd7WzeM = fphcpxco;
        return fphcpxco.VqSO4Lt();
    }
}
