package defpackage;

/* loaded from: classes.dex */
public final class Nv4p3A1D extends XKP1i implements HZG6iE9 {
    public int AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Nv4p3A1D(bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        Nv4p3A1D nv4p3A1D = new Nv4p3A1D(this.yzolvGg, skjdi);
        nv4p3A1D.ETXmI = obj;
        return nv4p3A1D;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Nv4p3A1D) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0090, code lost:
    
        if (java.lang.Float.intBitsToFloat(r5) <= ((int) (r0.LyrUgTu.lfEweIeJ & 4294967295L))) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002d, code lost:
    
        if (r13 == r4) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0044 -> B:6:0x0045). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IGCTEN igcten = (IGCTEN) this.ETXmI;
        int i = this.QVd7WzeM;
        int i2 = 1;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.ETXmI = igcten;
            this.QVd7WzeM = 1;
            obj = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i3 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                NwW454 nwW454 = (NwW454) BVWVeKmIb.Jtx7w0m(((X2nRp) obj).f6rOkeW);
                if (nwW454 != null) {
                    nwW454.f6rOkeW();
                    long j = nwW454.ezDzCv6;
                    int i4 = (int) (j >> 32);
                    if (Float.intBitsToFloat(i4) >= TimelineKeyframeEngine.ezDzCv6) {
                        int i5 = (int) (j & 4294967295L);
                        if (Float.intBitsToFloat(i5) >= TimelineKeyframeEngine.ezDzCv6) {
                            if (Float.intBitsToFloat(i4) <= ((int) (igcten.LyrUgTu.lfEweIeJ >> 32))) {
                            }
                        }
                    }
                    i3 = 0;
                    i2 = i3;
                    if (!nwW454.ul9uLJUM) {
                        i3 = i2;
                    }
                    this.ETXmI = igcten;
                    this.AAWjF6fH = i2;
                    this.QVd7WzeM = 2;
                    obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
                    if (obj != chvqd) {
                        i3 = i2;
                        NwW454 nwW4542 = (NwW454) BVWVeKmIb.Jtx7w0m(((X2nRp) obj).f6rOkeW);
                        if (nwW4542 != null) {
                        }
                    }
                    return chvqd;
                }
                if (i3 != 0) {
                    ((OeH2scV0n) this.yzolvGg.getValue()).f6rOkeW();
                }
                return RHta768t.f6rOkeW;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        ((NwW454) obj).f6rOkeW();
        this.ETXmI = igcten;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = 2;
        obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
        if (obj != chvqd) {
        }
        return chvqd;
    }
}
