package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class OnSaWO8R extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ PoseTrack_QktTpJUK LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ float yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public OnSaWO8R(float f, PoseTrack_QktTpJUK qktTpJUK, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = f;
        this.LyrUgTu = qktTpJUK;
        this.wZgCypW = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        OnSaWO8R onSaWO8R = new OnSaWO8R(this.yzolvGg, this.LyrUgTu, this.wZgCypW, skjdi);
        onSaWO8R.ETXmI = obj;
        return onSaWO8R;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((OnSaWO8R) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0076, code lost:
    
        if (defpackage.StY3WZPBH.yzolvGg(r0, r9, r14, r13) == UI_r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004b, code lost:
    
        if (r14 == UI_r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0034, code lost:
    
        if (r14 == UI_r6) goto L22;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        NwW454 nwW454;
        IGCTEN igcten = (IGCTEN) this.ETXmI;
        int i = this.QVd7WzeM;
        int i2 = 3;
        Object obj2 = null;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.ETXmI = igcten;
            this.QVd7WzeM = 1;
            obj = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return RHta768t.f6rOkeW;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nwW454 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                NwW454 nwW4542 = (NwW454) obj;
                bcOBOeMNL bcoboemnl = this.wZgCypW;
                PoseTrack_QktTpJUK qktTpJUK = this.LyrUgTu;
                float f = this.yzolvGg;
                if (nwW4542 != null) {
                    PoseTrack_qV9PEI7.f6rOkeW(f, qktTpJUK, bcoboemnl, Float.intBitsToFloat((int) (nwW4542.ezDzCv6 >> 32)));
                    long j = nwW4542.f6rOkeW;
                    zHCuvYh zhcuvyh = new zHCuvYh(f, qktTpJUK, bcoboemnl, i2);
                    this.ETXmI = null;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = 3;
                } else {
                    Iterator it = igcten.LyrUgTu.wG8XtF.f6rOkeW.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) next).f6rOkeW, nwW454.f6rOkeW)) {
                            obj2 = next;
                            break;
                        }
                    }
                    NwW454 nwW4543 = (NwW454) obj2;
                    if (nwW4543 != null && !nwW4543.ul9uLJUM) {
                        PoseTrack_qV9PEI7.f6rOkeW(f, qktTpJUK, bcoboemnl, Float.intBitsToFloat((int) (nwW454.ezDzCv6 >> 32)));
                    }
                }
                return RHta768t.f6rOkeW;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        nwW454 = (NwW454) obj;
        long j2 = nwW454.f6rOkeW;
        zYXev9 zyxev9 = new zYXev9(2);
        this.ETXmI = igcten;
        this.AAWjF6fH = nwW454;
        this.QVd7WzeM = 2;
        obj = StY3WZPBH.ezDzCv6(igcten, j2, zyxev9, this);
    }
}
