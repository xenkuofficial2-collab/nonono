package defpackage;

/* loaded from: classes.dex */
public final class DTlSC5 extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ rT80ec7U QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ DTlSC5(rT80ec7U rt80ec7u, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = rt80ec7u;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        swH9a swh9a = swH9a.QVd7WzeM;
        swH9a swh9a2 = swH9a.AAWjF6fH;
        swH9a swh9a3 = swH9a.ADIKda;
        rT80ec7U rt80ec7u = this.QVd7WzeM;
        switch (i) {
            case 0:
                ZXFhL zXFhL = (ZXFhL) obj;
                boolean f6rOkeW = zXFhL.f6rOkeW(swh9a3, swh9a2);
                Object obj2 = null;
                if (f6rOkeW) {
                    I6KWHTJ1j i6KWHTJ1j = rt80ec7u.efpUr.f6rOkeW.whjgU;
                    if (i6KWHTJ1j != null) {
                        obj2 = i6KWHTJ1j.ezDzCv6;
                    }
                } else if (zXFhL.f6rOkeW(swh9a2, swh9a)) {
                    I6KWHTJ1j i6KWHTJ1j2 = rt80ec7u.wG8XtF.f6rOkeW.whjgU;
                    if (i6KWHTJ1j2 != null) {
                        obj2 = i6KWHTJ1j2.ezDzCv6;
                    }
                } else {
                    obj2 = Aws96.ul9uLJUM;
                }
                return obj2 == null ? Aws96.ul9uLJUM : obj2;
            default:
                ZXFhL zXFhL2 = (ZXFhL) obj;
                if (!zXFhL2.f6rOkeW(swh9a3, swh9a2) && zXFhL2.f6rOkeW(swh9a2, swh9a)) {
                    OyROpxXu oyROpxXu = rt80ec7u.wG8XtF.f6rOkeW;
                    return Aws96.ezDzCv6;
                }
                return Aws96.ezDzCv6;
        }
    }
}
