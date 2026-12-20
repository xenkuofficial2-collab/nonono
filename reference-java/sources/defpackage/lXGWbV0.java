package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class lXGWbV0 extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ clnTCv2M qLct9R1Ik;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public lXGWbV0(int i, clnTCv2M clntcv2m) {
        super(1, EffectDef_VVuLd.class, "positionName", "TextStrokeShapeRows$positionName(Lcom/angkin/keyflow/i18n/Strings;Lcom/angkin/keyflow/model/TextStrokePosition;)Ljava/lang/String;", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = clntcv2m;
                super(1, EffectDef_VVuLd.class, "joinName", "TextStrokeShapeRows$joinName(Lcom/angkin/keyflow/i18n/Strings;Lcom/angkin/keyflow/model/TextStrokeJoin;)Ljava/lang/String;", 0);
                break;
            default:
                this.qLct9R1Ik = clntcv2m;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        clnTCv2M clntcv2m = this.qLct9R1Ik;
        switch (i) {
            case 0:
                Zp39t zp39t = (Zp39t) obj;
                zp39t.getClass();
                return EffectDef_rLzOoo.LyrUgTu(clntcv2m, zp39t);
            default:
                dJBiaVVI djbiavvi = (dJBiaVVI) obj;
                djbiavvi.getClass();
                return EffectDef_rLzOoo.yzolvGg(clntcv2m, djbiavvi);
        }
    }
}
