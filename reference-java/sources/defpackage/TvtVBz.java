package defpackage;

/* loaded from: classes.dex */
public final class TvtVBz extends XKP1i implements HZG6iE9 {
    public bW8tfPp AAWjF6fH;
    public long ETXmI;
    public final /* synthetic */ Y1pAmPwcu K9OlLG;
    public /* synthetic */ Object LyrUgTu;
    public gLc475y7 QVd7WzeM;
    public final /* synthetic */ umLoksz wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public TvtVBz(umLoksz umloksz, Y1pAmPwcu y1pAmPwcu, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = umloksz;
        this.K9OlLG = y1pAmPwcu;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        TvtVBz tvtVBz = new TvtVBz(this.wZgCypW, this.K9OlLG, skjdi);
        tvtVBz.LyrUgTu = obj;
        return tvtVBz;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((TvtVBz) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00c4 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:8:0x0014, B:9:0x00c0, B:11:0x00c4), top: B:7:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bW8tfPp l844Z;
        gLc475y7 glc475y7;
        Object whjgU;
        long j;
        IGCTEN igcten;
        bW8tfPp bw8tfpp;
        bW8tfPp bw8tfpp2;
        NwW454 nwW454;
        int i = this.yzolvGg;
        int i2 = 1;
        Skjdi skjdi = null;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            IGCTEN igcten2 = (IGCTEN) this.LyrUgTu;
            l844Z = GLRender_Nah0nt.l844Z(Boolean.FALSE);
            long whjgU2 = igcten2.ul9uLJUM().whjgU();
            this.LyrUgTu = igcten2;
            this.AAWjF6fH = l844Z;
            glc475y7 = gLc475y7.ADIKda;
            this.QVd7WzeM = glc475y7;
            this.ETXmI = whjgU2;
            this.yzolvGg = 1;
            whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
            if (whjgU != chvqd) {
                j = whjgU2;
                igcten = igcten2;
                obj = whjgU;
            }
            return chvqd;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bw8tfpp2 = (bW8tfPp) this.LyrUgTu;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    nwW454 = (NwW454) obj;
                    if (nwW454 != null) {
                        nwW454.f6rOkeW();
                    }
                    Boolean bool = Boolean.FALSE;
                    bw8tfpp2.getClass();
                    bw8tfpp2.AAWjF6fH(null, bool);
                    return RHta768t.f6rOkeW;
                } catch (Throwable th) {
                    th = th;
                    Boolean bool2 = Boolean.FALSE;
                    bw8tfpp2.getClass();
                    bw8tfpp2.AAWjF6fH(null, bool2);
                    throw th;
                }
            }
            gLc475y7 glc475y72 = this.QVd7WzeM;
            bw8tfpp = this.AAWjF6fH;
            igcten = (IGCTEN) this.LyrUgTu;
            try {
                UI_s6jImW7A.rGxYDgGQl(obj);
                Boolean bool3 = Boolean.FALSE;
                bw8tfpp.getClass();
                bw8tfpp.AAWjF6fH(null, bool3);
            } catch (Pa94c unused) {
                glc475y7 = glc475y72;
                l844Z = bw8tfpp;
                EffectDef_kpF3wsvz.udFZ2CUi(this.wZgCypW, null, Pi26iq7t.ETXmI, new WorkMgr_AkL4EL2G4(l844Z, this.K9OlLG, skjdi, 6), 1);
                this.LyrUgTu = l844Z;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.yzolvGg = 3;
                obj = PvRAL9.pCMOplmOO(igcten, glc475y7, this);
                if (obj != chvqd) {
                }
                return chvqd;
            } catch (Throwable th2) {
                th = th2;
                bw8tfpp2 = bw8tfpp;
                Boolean bool22 = Boolean.FALSE;
                bw8tfpp2.getClass();
                bw8tfpp2.AAWjF6fH(null, bool22);
                throw th;
            }
            return RHta768t.f6rOkeW;
        }
        long j2 = this.ETXmI;
        gLc475y7 glc475y73 = this.QVd7WzeM;
        bW8tfPp bw8tfpp3 = this.AAWjF6fH;
        IGCTEN igcten3 = (IGCTEN) this.LyrUgTu;
        UI_s6jImW7A.rGxYDgGQl(obj);
        glc475y7 = glc475y73;
        l844Z = bw8tfpp3;
        j = j2;
        igcten = igcten3;
        long j3 = j;
        int i3 = ((NwW454) obj).ADIKda;
        if (i3 == 1 || i3 == 3) {
            try {
                try {
                    jkbiGp4C jkbigp4c = new jkbiGp4C(glc475y7, skjdi, i2);
                    this.LyrUgTu = igcten;
                    this.AAWjF6fH = l844Z;
                    this.QVd7WzeM = glc475y7;
                    this.yzolvGg = 2;
                    if (igcten.UgSSdblux(j3, jkbigp4c, this) != chvqd) {
                        bw8tfpp = l844Z;
                        Boolean bool32 = Boolean.FALSE;
                        bw8tfpp.getClass();
                        bw8tfpp.AAWjF6fH(null, bool32);
                    }
                } catch (Pa94c unused2) {
                    EffectDef_kpF3wsvz.udFZ2CUi(this.wZgCypW, null, Pi26iq7t.ETXmI, new WorkMgr_AkL4EL2G4(l844Z, this.K9OlLG, skjdi, 6), 1);
                    this.LyrUgTu = l844Z;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = null;
                    this.yzolvGg = 3;
                    obj = PvRAL9.pCMOplmOO(igcten, glc475y7, this);
                    if (obj != chvqd) {
                        bw8tfpp2 = l844Z;
                        nwW454 = (NwW454) obj;
                        if (nwW454 != null) {
                        }
                        Boolean bool4 = Boolean.FALSE;
                        bw8tfpp2.getClass();
                        bw8tfpp2.AAWjF6fH(null, bool4);
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
                return chvqd;
            } catch (Throwable th3) {
                th = th3;
                bw8tfpp2 = l844Z;
                Boolean bool222 = Boolean.FALSE;
                bw8tfpp2.getClass();
                bw8tfpp2.AAWjF6fH(null, bool222);
                throw th;
            }
        }
        return RHta768t.f6rOkeW;
    }
}
