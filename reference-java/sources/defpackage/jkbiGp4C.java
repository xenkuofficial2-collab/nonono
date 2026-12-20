package defpackage;

/* loaded from: classes.dex */
public final class jkbiGp4C extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ jkbiGp4C(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.AAWjF6fH = i;
        this.yzolvGg = obj;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                jkbiGp4C jkbigp4c = new jkbiGp4C((UI_VipWXoCM) obj2, skjdi, 0);
                jkbigp4c.ETXmI = obj;
                return jkbigp4c;
            case 1:
                jkbiGp4C jkbigp4c2 = new jkbiGp4C((gLc475y7) obj2, skjdi, 1);
                jkbigp4c2.ETXmI = obj;
                return jkbigp4c2;
            case 2:
                jkbiGp4C jkbigp4c3 = new jkbiGp4C((HZG6iE9) obj2, skjdi, 2);
                jkbigp4c3.ETXmI = obj;
                return jkbigp4c3;
            default:
                jkbiGp4C jkbigp4c4 = new jkbiGp4C((DataModel_TXEfk3) obj2, skjdi, 3);
                jkbigp4c4.ETXmI = obj;
                return jkbigp4c4;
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
                return ((jkbiGp4C) create(igcten, skjdi)).invokeSuspend(rHta768t);
            case 1:
                return ((jkbiGp4C) create(igcten, skjdi)).invokeSuspend(rHta768t);
            case 2:
                ((jkbiGp4C) create(igcten, skjdi)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
            default:
                return ((jkbiGp4C) create(igcten, skjdi)).invokeSuspend(rHta768t);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0088 -> B:21:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x011a -> B:49:0x011d). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkbiGp4C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
