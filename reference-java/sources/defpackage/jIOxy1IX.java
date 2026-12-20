package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class jIOxy1IX extends XKP1i implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ umLoksz K9OlLG;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ OeH2scV0n VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public jIOxy1IX(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, umLoksz umloksz, OeH2scV0n oeH2scV0n, bcOBOeMNL bcoboemnl5, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
        this.LyrUgTu = bcoboemnl3;
        this.wZgCypW = bcoboemnl4;
        this.K9OlLG = umloksz;
        this.VqSO4Lt = oeH2scV0n;
        this.qLct9R1Ik = bcoboemnl5;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        jIOxy1IX jioxy1ix = new jIOxy1IX(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
        jioxy1ix.QVd7WzeM = obj;
        return jioxy1ix;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((jIOxy1IX) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0046, code lost:
    
        if (r11 != UI_r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0048, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x002c, code lost:
    
        if (r11 == UI_r6) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0046 -> B:6:0x0049). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        IGCTEN igcten = (IGCTEN) this.QVd7WzeM;
        int i = this.AAWjF6fH;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.QVd7WzeM = igcten;
            this.AAWjF6fH = 1;
            whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                X2nRp x2nRp = (X2nRp) obj;
                List list = x2nRp.f6rOkeW;
                if (list.size() >= 2) {
                    float qLct9R1Ik = PoseTrack_m6rBuRHqC.qLct9R1Ik(x2nRp);
                    if (qLct9R1Ik != 1.0f) {
                        float f = TimelineKeyframeEngine.f6rOkeW;
                        float floatValue = ((Number) this.yzolvGg.getValue()).floatValue();
                        bcOBOeMNL bcoboemnl2 = this.LyrUgTu;
                        float floatValue2 = ((Number) bcoboemnl2.getValue()).floatValue();
                        if (floatValue2 > floatValue) {
                            floatValue2 = floatValue;
                        }
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue2 * qLct9R1Ik, 15.0f > floatValue ? floatValue : 15.0f, floatValue);
                        if (j8bBm6Bc != ((Number) bcoboemnl2.getValue()).floatValue()) {
                            this.wZgCypW.setValue(Boolean.TRUE);
                            bcoboemnl2.setValue(Float.valueOf(j8bBm6Bc));
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((NwW454) it.next()).f6rOkeW();
                        }
                    }
                }
                if (list == null || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((NwW454) it2.next()).ul9uLJUM) {
                            this.QVd7WzeM = igcten;
                            this.AAWjF6fH = 2;
                            obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
                        }
                    }
                }
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl.getValue();
                if (lbpc7rgt0 == null || !lbpc7rgt0.whjgU()) {
                    TimelineKeyframeEngine.ETXmI(this.K9OlLG, bcoboemnl, this.VqSO4Lt, this.qLct9R1Ik);
                }
                return RHta768t.f6rOkeW;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        float f3 = TimelineKeyframeEngine.f6rOkeW;
        lbPc7RGt0 lbpc7rgt02 = (lbPc7RGt0) bcoboemnl.getValue();
        if (lbpc7rgt02 != null) {
            lbpc7rgt02.f6rOkeW(null);
        }
        this.QVd7WzeM = igcten;
        this.AAWjF6fH = 2;
        obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
    }
}
