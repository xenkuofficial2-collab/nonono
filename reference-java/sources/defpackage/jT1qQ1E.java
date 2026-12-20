package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class jT1qQ1E extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ long rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public jT1qQ1E(Timeline_xsf5Ve8AE xsf5ve8ae, long j, int i) {
        super(1, EffectDef_VVuLd.class, "v", "frame$v(Lcom/angkin/keyflow/model/TextAnimator;JLcom/angkin/keyflow/model/TextAnimProperty;)F", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = xsf5ve8ae;
                this.rj2oTU = j;
                super(1, EffectDef_VVuLd.class, "v", "frame$v(Lcom/angkin/keyflow/model/TextAnimator;JLcom/angkin/keyflow/model/TextAnimProperty;)F", 0);
                break;
            default:
                this.qLct9R1Ik = xsf5ve8ae;
                this.rj2oTU = j;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        long j = this.rj2oTU;
        Object obj2 = this.qLct9R1Ik;
        switch (i) {
            case 0:
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) obj;
                ixqarvkbd.getClass();
                return Float.valueOf(o6XZn.l844Z((Timeline_xsf5Ve8AE) obj2, ixqarvkbd, j));
            case 1:
                ixQaRVkBD ixqarvkbd2 = (ixQaRVkBD) obj;
                ixqarvkbd2.getClass();
                return Float.valueOf(o6XZn.l844Z((Timeline_xsf5Ve8AE) obj2, ixqarvkbd2, j));
            default:
                ((dLG4I) obj2).invoke(new RtEfM(j, 1, ((Boolean) obj).booleanValue()));
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public jT1qQ1E(long j, dLG4I dlg4i) {
        super(1, EffectDef_VVuLd.class, "toggleStroke", "ShapeEditPanel$toggleStroke(Lkotlin/jvm/functions/Function1;JZ)V", 0);
        this.VqSO4Lt = 2;
        this.qLct9R1Ik = dlg4i;
        this.rj2oTU = j;
    }
}
