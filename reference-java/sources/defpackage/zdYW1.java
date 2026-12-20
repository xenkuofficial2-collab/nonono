package defpackage;

/* loaded from: classes.dex */
public final class zdYW1 extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH = 1;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ float yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zdYW1(float f, BjKJWH bjKJWH, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = f;
        this.LyrUgTu = bjKJWH;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.LyrUgTu;
        float f = this.yzolvGg;
        switch (i) {
            case 0:
                zdYW1 zdyw1 = new zdYW1((NwW454) obj2, f, skjdi);
                zdyw1.ETXmI = obj;
                return zdyw1;
            default:
                zdYW1 zdyw12 = new zdYW1(f, (BjKJWH) obj2, skjdi);
                zdyw12.ETXmI = obj;
                return zdyw12;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        IGCTEN igcten = (IGCTEN) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                return ((zdYW1) create(igcten, skjdi)).invokeSuspend(rHta768t);
            default:
                ((zdYW1) create(igcten, skjdi)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:7:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0106 -> B:47:0x0109). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zdYW1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zdYW1(NwW454 nwW454, float f, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = nwW454;
        this.yzolvGg = f;
    }
}
