package defpackage;

/* loaded from: classes.dex */
public final class qn9Ha extends ml5g8EE implements GDlMcAC {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public /* synthetic */ float ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public qn9Ha(dLG4I dlg4i, Skjdi skjdi) {
        super(3, skjdi);
        this.AAWjF6fH = dlg4i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        this.AAWjF6fH.invoke(new Float(this.ADIKda));
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        qn9Ha qn9ha = new qn9Ha(this.AAWjF6fH, (Skjdi) obj3);
        qn9ha.ADIKda = floatValue;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        qn9ha.invokeSuspend(rHta768t);
        return rHta768t;
    }
}
