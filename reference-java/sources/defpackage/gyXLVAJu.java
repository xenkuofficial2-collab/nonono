package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class gyXLVAJu extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public int ETXmI;
    public final /* synthetic */ OeH2scV0n K9OlLG;
    public int LyrUgTu;
    public long QVd7WzeM;
    public final /* synthetic */ float VqSO4Lt;
    public final /* synthetic */ dLG4I qLct9R1Ik;
    public final /* synthetic */ dLG4I rj2oTU;
    public /* synthetic */ Object wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public gyXLVAJu(OeH2scV0n oeH2scV0n, float f, dLG4I dlg4i, dLG4I dlg4i2, Skjdi skjdi) {
        super(2, skjdi);
        this.K9OlLG = oeH2scV0n;
        this.VqSO4Lt = f;
        this.qLct9R1Ik = dlg4i;
        this.rj2oTU = dlg4i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        gyXLVAJu gyxlvaju = new gyXLVAJu(this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, skjdi);
        gyxlvaju.wZgCypW = obj;
        return gyxlvaju;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((gyXLVAJu) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0040, code lost:
    
        if (r2 == r9) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x006a, code lost:
    
        if (r14 != r9) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x006c, code lost:
    
        return r9;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x006a -> B:9:0x006d). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        NwW454 nwW454;
        long j;
        int i;
        int i2;
        Object whjgU2;
        int i3;
        IGCTEN igcten;
        int i4;
        Object obj2;
        IGCTEN igcten2 = (IGCTEN) this.wZgCypW;
        int i5 = this.LyrUgTu;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dLG4I dlg4i = this.rj2oTU;
        int i6 = 2;
        Throwable th = null;
        int i7 = 1;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i5 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.wZgCypW = igcten2;
            this.LyrUgTu = 1;
            whjgU = PvRAL9.whjgU(igcten2, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else if (i5 == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        } else {
            if (i5 != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.yzolvGg;
            i2 = this.ETXmI;
            j = this.QVd7WzeM;
            nwW454 = this.AAWjF6fH;
            try {
                UI_s6jImW7A.rGxYDgGQl(obj);
                whjgU2 = obj;
                try {
                    List list = ((X2nRp) whjgU2).f6rOkeW;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        int Ads_i8 = 0;
                        while (it.hasNext()) {
                            if (((NwW454) it.next()).ul9uLJUM && (Ads_i8 = Ads_i8 + 1) < 0) {
                                oq9Xze3p.VIhQS3();
                                throw th;
                            }
                        }
                        i3 = Ads_i8;
                    } else {
                        i3 = 0;
                    }
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            igcten = igcten2;
                            i4 = i;
                            obj2 = null;
                            break;
                        }
                        try {
                            obj2 = it2.next();
                            if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj2).f6rOkeW, nwW454.f6rOkeW)) {
                                break;
                            }
                            igcten2 = igcten;
                            i = i4;
                        } catch (Throwable th2) {
                            th = th2;
                            i = i4;
                            dlg4i.invoke(Boolean.valueOf(i2 == 0 || i != 0));
                            throw th;
                        }
                        igcten = igcten2;
                        i4 = i;
                    }
                    NwW454 nwW4542 = (NwW454) obj2;
                    if (i4 == 0 && nwW4542 != null) {
                        long j2 = nwW4542.ezDzCv6;
                        if (nwW4542.ul9uLJUM) {
                            if (i2 == 0 && GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j2, nwW454.ezDzCv6)) > this.VqSO4Lt) {
                                i2 = 1;
                            }
                            if (i2 != 0) {
                                this.qLct9R1Ik.invoke(new GXIrryl0(GXIrryl0.pCMOplmOO(j, GXIrryl0.HFMOOd6dn(j2, nwW454.ezDzCv6))));
                            }
                        }
                    }
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((NwW454) it3.next()).f6rOkeW();
                    }
                    if (!list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            if (((NwW454) it4.next()).ul9uLJUM) {
                                igcten2 = igcten;
                                i = i4;
                                i6 = 2;
                                th = null;
                                i7 = 1;
                                this.wZgCypW = igcten2;
                                this.AAWjF6fH = nwW454;
                                this.QVd7WzeM = j;
                                this.ETXmI = i2;
                                this.yzolvGg = i;
                                this.LyrUgTu = i6;
                                whjgU2 = igcten2.whjgU(gLc475y7.AAWjF6fH, this);
                            }
                        }
                    }
                    dlg4i.invoke(Boolean.valueOf((i2 == 0 && i4 == 0) ? false : true));
                    return rHta768t;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (i3 > i7) {
                    i = i7;
                }
            } catch (Throwable th4) {
                th = th4;
                dlg4i.invoke(Boolean.valueOf(i2 == 0 || i != 0));
                throw th;
            }
        }
        NwW454 nwW4543 = (NwW454) whjgU;
        GXIrryl0 gXIrryl0 = (GXIrryl0) this.K9OlLG.f6rOkeW();
        if (gXIrryl0 == null) {
            return rHta768t;
        }
        long j3 = gXIrryl0.f6rOkeW;
        nwW4543.f6rOkeW();
        nwW454 = nwW4543;
        j = j3;
        i = 0;
        i2 = 0;
        this.wZgCypW = igcten2;
        this.AAWjF6fH = nwW454;
        this.QVd7WzeM = j;
        this.ETXmI = i2;
        this.yzolvGg = i;
        this.LyrUgTu = i6;
        whjgU2 = igcten2.whjgU(gLc475y7.AAWjF6fH, this);
    }
}
