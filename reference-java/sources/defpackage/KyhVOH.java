package defpackage;

/* loaded from: classes.dex */
public final class KyhVOH extends XKP1i implements HZG6iE9 {
    public long AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ NwW454 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public KyhVOH(NwW454 nwW454, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = nwW454;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        KyhVOH kyhVOH = new KyhVOH(this.yzolvGg, skjdi);
        kyhVOH.ETXmI = obj;
        return kyhVOH;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((KyhVOH) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003c -> B:5:0x003f). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            UI_r6 = this;
            int r0 = UI_r6.QVd7WzeM
            r1 = 1
            if (r0 == 0) goto L18
            if (r0 != r1) goto L11
            long r2 = UI_r6.AAWjF6fH
            java.lang.Object r0 = UI_r6.ETXmI
            IGCTEN r0 = (defpackage.IGCTEN) r0
            defpackage.UI_s6jImW7A.rGxYDgGQl(r7)
            goto L3f
        L11:
            java.lang.String UI_r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.Analytics_xd5R7wH.UgSSdblux(UI_r6)
            UI_r6 = 0
            return UI_r6
        L18:
            defpackage.UI_s6jImW7A.rGxYDgGQl(r7)
            java.lang.Object r7 = UI_r6.ETXmI
            IGCTEN r7 = (defpackage.IGCTEN) r7
            NwW454 r0 = UI_r6.yzolvGg
            long r2 = r0.whjgU
            KDFtU r0 = r7.ul9uLJUM()
            r0.getClass()
            r4 = 40
            long r4 = r4 + r2
            r0 = r7
            r2 = r4
        L2f:
            UI_r6.ETXmI = r0
            UI_r6.AAWjF6fH = r2
            UI_r6.QVd7WzeM = r1
            r7 = 3
            java.lang.Object r7 = defpackage.PvRAL9.ezDzCv6(r0, UI_r6, r7)
            cHVQD r4 = defpackage.cHVQD.ADIKda
            if (r7 != r4) goto L3f
            return r4
        L3f:
            NwW454 r7 = (defpackage.NwW454) r7
            long r4 = r7.whjgU
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 < 0) goto L2f
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.KyhVOH.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
