package defpackage;

/* loaded from: classes.dex */
public final class gz0Sx1H extends ml5g8EE implements HZG6iE9 {
    public float AAWjF6fH;
    public long ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public gz0Sx1H(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = j;
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new gz0Sx1H(this.ETXmI, this.yzolvGg, this.LyrUgTu, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        ((gz0Sx1H) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
        return cHVQD.ADIKda;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a0 -> B:5:0x0010). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            int r0 = r14.QVd7WzeM
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L18
            if (r0 != r2) goto L12
            float r0 = r14.AAWjF6fH
            long r4 = r14.ADIKda
            defpackage.UI_s6jImW7A.rGxYDgGQl(r15)
        L10:
            r15 = r0
            goto L1e
        L12:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.Analytics_xd5R7wH.UgSSdblux(r14)
            return r1
        L18:
            defpackage.UI_s6jImW7A.rGxYDgGQl(r15)
            long r4 = r14.ETXmI
            r15 = r3
        L1e:
            long UI_r6 = android.os.SystemClock.elapsedRealtime()
            bcOBOeMNL r0 = r14.yzolvGg
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r8 = java.lang.Math.abs(r0)
            r9 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 > 0) goto L44
            r8 = 1036831949(0x3dcccccd, float:0.1)
            float r8 = r15 - r8
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 >= 0) goto L44
            r15 = r3
            r4 = UI_r6
        L44:
            float r8 = java.lang.Math.abs(r0)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r8 > 0) goto L56
            float r0 = defpackage.EffectDef_p54LN8d.j8bBm6Bc(r0, r3, r10)
            float r15 = java.lang.Math.max(r15, r0)
        L56:
            r0 = r15
            long UI_r6 = UI_r6 - r4
            float r15 = java.lang.Math.abs(r0)
            int r15 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r15 > 0) goto L8c
            r15 = 1022739087(0x3cf5c28f, float:0.03)
            int r15 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r15 < 0) goto L8c
            r8 = 3000(0xbb8, double:1.482E-320)
            int r15 = (UI_r6 > r8 ? 1 : (UI_r6 == r8 ? 0 : -1))
            if (r15 >= 0) goto L6e
            goto L8c
        L6e:
            int r15 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r8 = 0
            if (r15 < 0) goto L79
            java.lang.Long r15 = java.lang.Long.valueOf(r8)
            goto L8d
        L79:
            double UI_r6 = (double) UI_r6
            double r10 = (double) r0
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r12 - r10
            double r12 = r12 * UI_r6
            double r12 = r12 / r10
            long UI_r6 = (long) r12
            int r15 = (UI_r6 > r8 ? 1 : (UI_r6 == r8 ? 0 : -1))
            if (r15 >= 0) goto L86
            goto L87
        L86:
            r8 = UI_r6
        L87:
            java.lang.Long r15 = java.lang.Long.valueOf(r8)
            goto L8d
        L8c:
            r15 = r1
        L8d:
            bcOBOeMNL UI_r6 = r14.LyrUgTu
            UI_r6.setValue(r15)
            r14.ADIKda = r4
            r14.AAWjF6fH = r0
            r14.QVd7WzeM = r2
            UI_r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r15 = defpackage.EffectDef_vg0.nccOKIk2y(UI_r6, r14)
            cHVQD UI_r6 = defpackage.cHVQD.ADIKda
            if (r15 != UI_r6) goto L10
            return UI_r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz0Sx1H.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
