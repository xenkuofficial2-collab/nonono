package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class C3SiHIT8X extends XKP1i implements HZG6iE9 {
    public xG1gGP AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ float K9OlLG;
    public final /* synthetic */ List LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ float VqSO4Lt;
    public final /* synthetic */ OeH2scV0n qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ int rj2oTU;
    public final /* synthetic */ float wZgCypW;
    public final /* synthetic */ dLG4I yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public C3SiHIT8X(dLG4I dlg4i, List list, float f, float f2, float f3, OeH2scV0n oeH2scV0n, int i, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = dlg4i;
        this.LyrUgTu = list;
        this.wZgCypW = f;
        this.K9OlLG = f2;
        this.VqSO4Lt = f3;
        this.qLct9R1Ik = oeH2scV0n;
        this.rj2oTU = i;
        this.rGxYDgGQl = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        C3SiHIT8X c3SiHIT8X = new C3SiHIT8X(this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, skjdi);
        c3SiHIT8X.ETXmI = obj;
        return c3SiHIT8X;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((C3SiHIT8X) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b0, code lost:
    
        if (java.lang.Math.abs(((r7.f6rOkeW / 1000.0f) * r8) - r1) > r14.K9OlLG) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x002f, code lost:
    
        if (r15 == UI_r6) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00de  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xG1gGP xg1ggp;
        xG1gGP xg1ggp2;
        Object next;
        IGCTEN igcten = (IGCTEN) this.ETXmI;
        int i = this.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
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
                xg1ggp2 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (((Boolean) obj) == null) {
                    this.yzolvGg.invoke(xg1ggp2);
                }
                return rHta768t;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        NwW454 nwW454 = (NwW454) obj;
        float intBitsToFloat = Float.intBitsToFloat((int) (nwW454.ezDzCv6 >> 32));
        List list = this.LyrUgTu;
        if (!list.isEmpty()) {
            float f = this.VqSO4Lt;
            float f2 = this.wZgCypW;
            float yzolvGg = intBitsToFloat - TimelineKeyframeEngine.yzolvGg(f, f2, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl);
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    float abs = Math.abs(((((xG1gGP) next).f6rOkeW / 1000.0f) * f2) - yzolvGg);
                    do {
                        Object next2 = it.next();
                        float abs2 = Math.abs(((((xG1gGP) next2).f6rOkeW / 1000.0f) * f2) - yzolvGg);
                        if (Float.compare(abs, abs2) > 0) {
                            next = next2;
                            abs = abs2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            xg1ggp = (xG1gGP) next;
            if (xg1ggp != null) {
            }
        }
        xg1ggp = null;
        if (xg1ggp != null) {
            float UgSSdblux = igcten.ul9uLJUM().UgSSdblux();
            long whjgU = igcten.ul9uLJUM().whjgU();
            zdYW1 zdyw1 = new zdYW1(nwW454, UgSSdblux, (Skjdi) null);
            this.ETXmI = null;
            this.AAWjF6fH = xg1ggp;
            this.QVd7WzeM = 2;
            obj = igcten.ADIKda(whjgU, zdyw1, this);
            if (obj != chvqd) {
                xg1ggp2 = xg1ggp;
                if (((Boolean) obj) == null) {
                }
            }
            return chvqd;
        }
        return rHta768t;
    }
}
