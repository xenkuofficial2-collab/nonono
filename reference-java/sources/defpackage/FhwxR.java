package defpackage;

/* loaded from: classes.dex */
public final class FhwxR extends XKP1i implements HZG6iE9 {
    public int AAWjF6fH;
    public /* synthetic */ Object QVd7WzeM;

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        FhwxR fhwxR = new FhwxR(2, skjdi);
        fhwxR.QVd7WzeM = obj;
        return fhwxR;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        ((FhwxR) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
        return cHVQD.ADIKda;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0025 -> B:5:0x0028). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object UI_r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.QVd7WzeM
            IGCTEN r0 = (defpackage.IGCTEN) r0
            int r1 = r5.AAWjF6fH
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Lf
            defpackage.UI_s6jImW7A.rGxYDgGQl(UI_r6)
            goto L28
        Lf:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.Analytics_xd5R7wH.UgSSdblux(r5)
            r5 = 0
            return r5
        L16:
            defpackage.UI_s6jImW7A.rGxYDgGQl(UI_r6)
        L19:
            r5.QVd7WzeM = r0
            r5.AAWjF6fH = r2
            gLc475y7 UI_r6 = defpackage.gLc475y7.AAWjF6fH
            java.lang.Object UI_r6 = r0.whjgU(UI_r6, r5)
            cHVQD r1 = defpackage.cHVQD.ADIKda
            if (UI_r6 != r1) goto L28
            return r1
        L28:
            X2nRp UI_r6 = (defpackage.X2nRp) UI_r6
            java.util.List UI_r6 = UI_r6.f6rOkeW
            java.util.Iterator UI_r6 = UI_r6.iterator()
        L30:
            boolean r1 = UI_r6.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = UI_r6.next()
            NwW454 r1 = (defpackage.NwW454) r1
            boolean r3 = r1.ul9uLJUM
            boolean r4 = r1.pCMOplmOO
            if (r3 == r4) goto L30
            r1.f6rOkeW()
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.FhwxR.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
