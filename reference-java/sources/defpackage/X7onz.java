package defpackage;

/* loaded from: classes2.dex */
public final class X7onz extends ZoQjxgQI implements YwNa7r {
    public final URTwCe9Pt AAWjF6fH;
    public final YwNa7r ADIKda;
    public URTwCe9Pt ETXmI;
    public final int QVd7WzeM;
    public Skjdi yzolvGg;

    public X7onz(YwNa7r ywNa7r, URTwCe9Pt uRTwCe9Pt) {
        super(xqwaVrdD.QVd7WzeM, eNIMli.ADIKda);
        this.ADIKda = ywNa7r;
        this.AAWjF6fH = uRTwCe9Pt;
        this.QVd7WzeM = ((Number) uRTwCe9Pt.AAWjF6fH(new zYXev9(3), 0)).intValue();
    }

    public final Object QVd7WzeM(Skjdi skjdi, Object obj) {
        URTwCe9Pt context = skjdi.getContext();
        EffectDef_gFtJR2g0.DeqBrqJkz(context);
        URTwCe9Pt uRTwCe9Pt = this.ETXmI;
        if (uRTwCe9Pt != context) {
            if (uRTwCe9Pt instanceof IBTVTp) {
                throw new IllegalStateException(ziIvO.nccOKIk2y("\n            Flow exception transparency Net_is violated:\n                Previous 'emit' call has thrown exception " + ((IBTVTp) uRTwCe9Pt).AAWjF6fH + ", but then emission attempt Ads_of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.AAWjF6fH(new Graphics_CemLrv(29, this), 0)).intValue() != this.QVd7WzeM) {
                throw new IllegalStateException(("Flow invariant Net_is violated:\n\t\tFlow was collected in " + this.AAWjF6fH + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.ETXmI = context;
        }
        this.yzolvGg = skjdi;
        GDlMcAC gDlMcAC = rf8TwK.f6rOkeW;
        YwNa7r ywNa7r = this.ADIKda;
        ywNa7r.getClass();
        Object whjgU = gDlMcAC.whjgU(ywNa7r, obj, this);
        if (!EffectDef_kpF3wsvz.efpUr(whjgU, cHVQD.ADIKda)) {
            this.yzolvGg = null;
        }
        return whjgU;
    }

    @Override // defpackage.NiMjmtpSR, defpackage.zTKH9M
    public final zTKH9M getCallerFrame() {
        Skjdi skjdi = this.yzolvGg;
        if (skjdi instanceof zTKH9M) {
            return (zTKH9M) skjdi;
        }
        return null;
    }

    @Override // defpackage.ZoQjxgQI, defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        URTwCe9Pt uRTwCe9Pt = this.ETXmI;
        return uRTwCe9Pt == null ? eNIMli.ADIKda : uRTwCe9Pt;
    }

    @Override // defpackage.NiMjmtpSR
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Throwable f6rOkeW = DataModel_YFwOZ.f6rOkeW(obj);
        if (f6rOkeW != null) {
            this.ETXmI = new IBTVTp(getContext(), f6rOkeW);
        }
        Skjdi skjdi = this.yzolvGg;
        if (skjdi != null) {
            skjdi.resumeWith(obj);
        }
        return cHVQD.ADIKda;
    }

    @Override // defpackage.YwNa7r
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        try {
            Object QVd7WzeM = QVd7WzeM(skjdi, obj);
            return QVd7WzeM == cHVQD.ADIKda ? QVd7WzeM : RHta768t.f6rOkeW;
        } catch (Throwable th) {
            this.ETXmI = new IBTVTp(skjdi.getContext(), th);
            throw th;
        }
    }
}
