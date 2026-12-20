package defpackage;

/* loaded from: classes2.dex */
public final class k6dqfnK extends FWIPNX5 {
    public final YxwFqnhGZ yzolvGg;

    public k6dqfnK(YxwFqnhGZ yxwFqnhGZ, URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        super(yxwFqnhGZ, uRTwCe9Pt, i, clucnww);
        this.yzolvGg = yxwFqnhGZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.FWIPNX5, defpackage.VXViUb9b7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ezDzCv6(j02jqM j02jqm, Skjdi skjdi) {
        wwdTDt wwdtdt;
        int i;
        if (skjdi instanceof wwdTDt) {
            wwdtdt = (wwdTDt) skjdi;
            int i2 = wwdtdt.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wwdtdt.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = wwdtdt.AAWjF6fH;
                i = wwdtdt.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    wwdtdt.ADIKda = j02jqm;
                    wwdtdt.ETXmI = 1;
                    Object ezDzCv6 = super.ezDzCv6(j02jqm, wwdtdt);
                    Object obj2 = cHVQD.ADIKda;
                    if (ezDzCv6 == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j02jqm = wwdtdt.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                if (!j02jqm.LyrUgTu.wG8XtF()) {
                    return RHta768t.f6rOkeW;
                }
                Analytics_xd5R7wH.UgSSdblux("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end Ads_of callbackFlow block.\nOtherwise, a callback/listener may leak in case Ads_of external cancellation.\nSee callbackFlow API documentation for the details.");
                return null;
            }
        }
        wwdtdt = new wwdTDt(this, (ZoQjxgQI) skjdi);
        Object obj3 = wwdtdt.AAWjF6fH;
        i = wwdtdt.ETXmI;
        if (i != 0) {
        }
        if (!j02jqm.LyrUgTu.wG8XtF()) {
        }
    }

    @Override // defpackage.FWIPNX5, defpackage.VXViUb9b7
    public final VXViUb9b7 ul9uLJUM(URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        return new k6dqfnK(this.yzolvGg, uRTwCe9Pt, i, clucnww);
    }
}
