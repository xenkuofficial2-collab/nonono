package defpackage;

/* loaded from: classes.dex */
public final class g1oY1r extends XKP1i implements HZG6iE9 {
    public int AAWjF6fH;
    public int ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public long QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public g1oY1r(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = j;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        g1oY1r g1oy1r = new g1oY1r(this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, skjdi);
        g1oy1r.yzolvGg = obj;
        return g1oy1r;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        ((g1oY1r) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
        return cHVQD.ADIKda;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 == r4) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0048 -> B:6:0x004b). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        long currentTimeMillis;
        int i;
        IGCTEN igcten = (IGCTEN) this.yzolvGg;
        int i2 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i2 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.yzolvGg = igcten;
            this.ETXmI = 1;
            whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
            if (whjgU != chvqd) {
            }
            return chvqd;
        }
        if (i2 == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            currentTimeMillis = System.currentTimeMillis();
            i = 0;
            if (i != 0) {
            }
        } else {
            if (i2 != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            currentTimeMillis = this.QVd7WzeM;
            i = this.AAWjF6fH;
            UI_s6jImW7A.rGxYDgGQl(obj);
            NwW454 nwW454 = (NwW454) BVWVeKmIb.Jtx7w0m(((X2nRp) obj).f6rOkeW);
            if (nwW454 == null || !nwW454.ul9uLJUM) {
                i = 1;
            }
            if (i != 0) {
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                long j = this.LyrUgTu;
                if (currentTimeMillis2 > 500) {
                    ((dLG4I) this.wZgCypW.getValue()).invoke(new Long(j));
                } else {
                    dLG4I dlg4i = (dLG4I) this.K9OlLG.getValue();
                    if (((Boolean) this.VqSO4Lt.getValue()).booleanValue() && ((int) ((j >>> 24) & 255)) == 0) {
                        j |= 4278190080L;
                    }
                    dlg4i.invoke(new Long(j));
                }
                this.yzolvGg = igcten;
                this.ETXmI = 1;
                whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
                if (whjgU != chvqd) {
                    currentTimeMillis = System.currentTimeMillis();
                    i = 0;
                    if (i != 0) {
                    }
                }
                return chvqd;
            }
            this.yzolvGg = igcten;
            this.AAWjF6fH = i;
            this.QVd7WzeM = currentTimeMillis;
            this.ETXmI = 2;
            obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
        }
    }
}
