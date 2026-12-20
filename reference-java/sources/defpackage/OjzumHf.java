package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class OjzumHf extends XKP1i implements HZG6iE9 {
    public long AAWjF6fH;
    public int ETXmI;
    public final /* synthetic */ float K9OlLG;
    public int LyrUgTu;
    public long QVd7WzeM;
    public final /* synthetic */ BjKJWH VqSO4Lt;
    public /* synthetic */ Object wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public OjzumHf(float f, BjKJWH bjKJWH, Skjdi skjdi) {
        super(2, skjdi);
        this.K9OlLG = f;
        this.VqSO4Lt = bjKJWH;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        OjzumHf ojzumHf = new OjzumHf(this.K9OlLG, this.VqSO4Lt, skjdi);
        ojzumHf.wZgCypW = obj;
        return ojzumHf;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        ((OjzumHf) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
        return cHVQD.ADIKda;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        if (r13 != r7) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x003b, code lost:
    
        if (r2 == r7) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0089 -> B:6:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x013c -> B:43:0x0033). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        int i;
        long j;
        long j2;
        int i2;
        Object whjgU;
        Object obj3;
        NwW454 nwW454;
        IGCTEN igcten = (IGCTEN) this.wZgCypW;
        int i3 = this.LyrUgTu;
        gLc475y7 glc475y7 = gLc475y7.AAWjF6fH;
        int i4 = 2;
        Object obj4 = null;
        int i5 = 1;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i3 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.wZgCypW = igcten;
            this.LyrUgTu = i5;
            r2 = igcten.whjgU(glc475y7, this);
        } else if (i3 == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            Object obj5 = obj;
            X2nRp x2nRp = (X2nRp) obj5;
            if (x2nRp.l844Z == i5) {
                Iterator it = x2nRp.f6rOkeW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = obj4;
                        break;
                    }
                    obj2 = it.next();
                    NwW454 nwW4542 = (NwW454) obj2;
                    if (nwW4542.ADIKda == i4 && nwW4542.ul9uLJUM) {
                        break;
                    }
                }
                NwW454 nwW4543 = (NwW454) obj2;
                if (nwW4543 != null && (x2nRp.ul9uLJUM & 33) != 0) {
                    i = 0;
                    j = nwW4543.f6rOkeW;
                    j2 = 0;
                    i2 = 0;
                    this.wZgCypW = igcten;
                    this.AAWjF6fH = j;
                    this.QVd7WzeM = j2;
                    this.ETXmI = i2;
                    this.yzolvGg = i;
                    this.LyrUgTu = i4;
                    whjgU = igcten.whjgU(glc475y7, this);
                }
            }
            chvqd = chvqd;
            i4 = 2;
            obj4 = null;
            i5 = 1;
            this.wZgCypW = igcten;
            this.LyrUgTu = i5;
            obj5 = igcten.whjgU(glc475y7, this);
        } else {
            if (i3 != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.yzolvGg;
            i2 = this.ETXmI;
            j2 = this.QVd7WzeM;
            j = this.AAWjF6fH;
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
            Iterator it2 = ((X2nRp) whjgU).f6rOkeW.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it2.next();
                if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj3).f6rOkeW, j)) {
                    break;
                }
            }
            NwW454 nwW4544 = (NwW454) obj3;
            if (nwW4544 != null) {
                if (nwW4544.ul9uLJUM) {
                    if (i == 0) {
                        cHVQD chvqd2 = chvqd;
                        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(nwW4544.ezDzCv6, nwW4544.HFMOOd6dn);
                        BjKJWH bjKJWH = this.VqSO4Lt;
                        if (i2 != 0) {
                            nwW454 = nwW4544;
                            bjKJWH.l844Z(-Float.intBitsToFloat((int) (HFMOOd6dn >> 32)));
                        } else {
                            if (!nwW4544.whjgU()) {
                                j2 = GXIrryl0.pCMOplmOO(j2, HFMOOd6dn);
                                float l844Z = GXIrryl0.l844Z(j2);
                                float f = this.K9OlLG;
                                if (l844Z >= f) {
                                    nwW454 = nwW4544;
                                    int i6 = (int) (j2 >> 32);
                                    if (Math.abs(Float.intBitsToFloat(i6)) >= Math.abs(Float.intBitsToFloat((int) (4294967295L & j2)))) {
                                        bjKJWH.l844Z(-(Float.intBitsToFloat(i6) - ((Float.intBitsToFloat(i6) < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f) * f)));
                                        i2 = 1;
                                    }
                                }
                                chvqd = chvqd2;
                                i4 = 2;
                                i5 = 1;
                            }
                            chvqd = chvqd2;
                            i = 1;
                            i4 = 2;
                            i5 = 1;
                        }
                        nwW454.f6rOkeW();
                        chvqd = chvqd2;
                        i4 = 2;
                        i5 = 1;
                    } else {
                        i4 = 2;
                    }
                    this.wZgCypW = igcten;
                    this.AAWjF6fH = j;
                    this.QVd7WzeM = j2;
                    this.ETXmI = i2;
                    this.yzolvGg = i;
                    this.LyrUgTu = i4;
                    whjgU = igcten.whjgU(glc475y7, this);
                } else if (i2 != 0) {
                    nwW4544.f6rOkeW();
                }
            }
            i4 = 2;
            obj4 = null;
            this.wZgCypW = igcten;
            this.LyrUgTu = i5;
            obj5 = igcten.whjgU(glc475y7, this);
        }
    }
}
