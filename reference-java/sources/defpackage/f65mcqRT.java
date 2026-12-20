package defpackage;

/* loaded from: classes.dex */
public final class f65mcqRT extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ f65mcqRT(float f, bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = f;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        float f = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new f65mcqRT(f, bcoboemnl, skjdi, 0);
            case 1:
                return new f65mcqRT(f, bcoboemnl, skjdi, 1);
            default:
                return new f65mcqRT(f, bcoboemnl, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((f65mcqRT) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            case 1:
                ((f65mcqRT) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((f65mcqRT) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f = this.AAWjF6fH;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Float YjE2wtb2 = HmzFimK.YjE2wtb2((String) bcoboemnl.getValue());
                if (YjE2wtb2 == null || Math.abs(YjE2wtb2.floatValue() - f) >= 0.005f) {
                    bcoboemnl.setValue(EffectDef_vg0.nxY6Wnl(f));
                    break;
                }
                break;
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                int i2 = Timeline_L4D3H2.whjgU;
                if (!EffectDef_kpF3wsvz.u7AVZt5(HmzFimK.YjE2wtb2((String) bcoboemnl.getValue()), f)) {
                    bcoboemnl.setValue(Timeline_L4D3H2.nxY6Wnl(f));
                    break;
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                if (((Number) bcoboemnl.getValue()).floatValue() > f) {
                    bcoboemnl.setValue(Float.valueOf(f));
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
