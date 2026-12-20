package defpackage;

/* loaded from: classes.dex */
public final class IlsxRsuZu extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public IlsxRsuZu(String str, YvXqB7ZX yvXqB7ZX, float f, OeH2scV0n oeH2scV0n, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = str;
        this.yzolvGg = yvXqB7ZX;
        this.QVd7WzeM = f;
        this.LyrUgTu = oeH2scV0n;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        switch (i) {
            case 0:
                IlsxRsuZu ilsxRsuZu = new IlsxRsuZu(this.QVd7WzeM, (OKFRHO) obj3, (DataModel_aPtHE) obj2, skjdi);
                ilsxRsuZu.ETXmI = obj;
                return ilsxRsuZu;
            default:
                return new IlsxRsuZu((String) this.ETXmI, (YvXqB7ZX) obj3, this.QVd7WzeM, (OeH2scV0n) obj2, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((IlsxRsuZu) create((LFbKM) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((IlsxRsuZu) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(1100, r14) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (((defpackage.YvXqB7ZX) r2).f6rOkeW(r15, r14) == r5) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        if (defpackage.EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(r15, r14) == r5) goto L24;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_aKkBB3WU akkbb3wu = new PoseTrack_aKkBB3WU((DataModel_aPtHE) obj2, 14, (LFbKM) this.ETXmI);
                    this.AAWjF6fH = 1;
                    if (EffectDef_L2rF0s4.v1apS(TimelineKeyframeEngine.ezDzCv6, this.QVd7WzeM, (OKFRHO) obj3, akkbb3wu, this, 4) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (((String) this.ETXmI) != null) {
                        nPYtsYGf npytsygf = new nPYtsYGf(12);
                        this.AAWjF6fH = 1;
                        break;
                    }
                    return rHta768t;
                }
                if (i3 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else if (i3 == 2) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 3;
                    break;
                } else {
                    if (i3 != 3) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ((OeH2scV0n) obj2).f6rOkeW();
                    return rHta768t;
                }
                G47j96X g47j96X = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, this.QVd7WzeM);
                this.AAWjF6fH = 2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public IlsxRsuZu(float f, OKFRHO okfrho, DataModel_aPtHE apthe, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = f;
        this.yzolvGg = okfrho;
        this.LyrUgTu = apthe;
    }
}
