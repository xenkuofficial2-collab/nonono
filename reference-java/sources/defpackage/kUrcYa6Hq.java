package defpackage;

/* loaded from: classes.dex */
public final class kUrcYa6Hq extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ FomSV ETXmI;
    public final /* synthetic */ PLJptS QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ kUrcYa6Hq(PLJptS pLJptS, FomSV fomSV, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = pLJptS;
        this.ETXmI = fomSV;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r8.f6rOkeW.ezDzCv6 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r9.f6rOkeW.f6rOkeW != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r7 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0081, code lost:
    
        if (r8.f6rOkeW.f6rOkeW != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r9.f6rOkeW.ezDzCv6 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r7 = 0.85f;
     */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        PwOUBh pwOUBh;
        PwOUBh pwOUBh2;
        tadzWmU tadzwmu;
        int i = this.AAWjF6fH;
        swH9a swh9a = swH9a.QVd7WzeM;
        swH9a swh9a2 = swH9a.AAWjF6fH;
        swH9a swh9a3 = swH9a.ADIKda;
        float f = 1.0f;
        PLJptS pLJptS = this.QVd7WzeM;
        FomSV fomSV = this.ETXmI;
        switch (i) {
            case 0:
                ZXFhL zXFhL = (ZXFhL) obj;
                if (zXFhL.f6rOkeW(swh9a3, swh9a2)) {
                    kau4Asvdv kau4asvdv = pLJptS.f6rOkeW.f6rOkeW;
                    return (kau4asvdv == null || (pwOUBh2 = kau4asvdv.f6rOkeW) == null) ? Aws96.whjgU : pwOUBh2;
                }
                if (!zXFhL.f6rOkeW(swh9a2, swh9a)) {
                    return Aws96.whjgU;
                }
                kau4Asvdv kau4asvdv2 = fomSV.f6rOkeW.f6rOkeW;
                return (kau4asvdv2 == null || (pwOUBh = kau4asvdv2.f6rOkeW) == null) ? Aws96.whjgU : pwOUBh;
            case 1:
                int ordinal = ((swH9a) obj).ordinal();
                if (ordinal == 0) {
                    break;
                } else {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        break;
                    }
                    return Float.valueOf(f);
                }
            case 2:
                ZXFhL zXFhL2 = (ZXFhL) obj;
                if (zXFhL2.f6rOkeW(swh9a3, swh9a2)) {
                    tadzWmU tadzwmu2 = pLJptS.f6rOkeW.ezDzCv6;
                    return tadzwmu2 != null ? tadzwmu2.whjgU : Aws96.whjgU;
                }
                if (zXFhL2.f6rOkeW(swh9a2, swh9a) && (tadzwmu = fomSV.f6rOkeW.ezDzCv6) != null) {
                    return tadzwmu.whjgU;
                }
                return Aws96.whjgU;
            default:
                int ordinal2 = ((swH9a) obj).ordinal();
                if (ordinal2 == 0) {
                    break;
                } else {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        break;
                    }
                    return Float.valueOf(f);
                }
        }
    }
}
