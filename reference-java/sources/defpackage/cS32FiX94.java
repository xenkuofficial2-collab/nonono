package defpackage;

/* loaded from: classes.dex */
public final class cS32FiX94 extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ cS32FiX94(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
        this.wZgCypW = obj3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.wZgCypW;
        switch (i) {
            case 0:
                cS32FiX94 cs32fix94 = new cS32FiX94((umLoksz) this.LyrUgTu, (Y1pAmPwcu) obj2, skjdi);
                cs32fix94.ETXmI = obj;
                return cs32fix94;
            case 1:
                cS32FiX94 cs32fix942 = new cS32FiX94((LZbDahwo4) obj2, skjdi, 1);
                cs32fix942.ETXmI = obj;
                return cs32fix942;
            case 2:
                cS32FiX94 cs32fix943 = new cS32FiX94((DataModel_fWKegs) this.yzolvGg, (DataModel_TXEfk3) this.LyrUgTu, (NwW454) obj2, skjdi, 2);
                cs32fix943.ETXmI = obj;
                return cs32fix943;
            case 3:
                cS32FiX94 cs32fix944 = new cS32FiX94((JFQRMx) this.yzolvGg, (WorkMgr_w0) this.LyrUgTu, (FHdArsFQ3) obj2, skjdi, 3);
                cs32fix944.ETXmI = obj;
                return cs32fix944;
            default:
                cS32FiX94 cs32fix945 = new cS32FiX94((PoseTrack_tCnZz) obj2, skjdi, 4);
                cs32fix945.ETXmI = obj;
                return cs32fix945;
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
                ((cS32FiX94) create(igcten, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return ((cS32FiX94) create(igcten, skjdi)).invokeSuspend(rHta768t);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x00d0 -> B:30:0x00d4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x0357 -> B:187:0x035b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x0402 -> B:212:0x0406). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0263 -> B:9:0x0267). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:240:0x046f -> B:234:0x0472). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cS32FiX94.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ cS32FiX94(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.wZgCypW = obj;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cS32FiX94(umLoksz umloksz, Y1pAmPwcu y1pAmPwcu, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = 0;
        this.LyrUgTu = umloksz;
        this.wZgCypW = y1pAmPwcu;
    }
}
