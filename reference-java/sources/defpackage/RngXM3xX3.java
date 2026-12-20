package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class RngXM3xX3 extends XKP1i implements HZG6iE9 {
    public iYsyxn AAWjF6fH;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ DataModel_fWKegs K9OlLG;
    public final /* synthetic */ float LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ DataModel_fWKegs wZgCypW;
    public final /* synthetic */ NwW454 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public RngXM3xX3(NwW454 nwW454, float f, DataModel_fWKegs fwkegs, DataModel_fWKegs fwkegs2, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = nwW454;
        this.LyrUgTu = f;
        this.wZgCypW = fwkegs;
        this.K9OlLG = fwkegs2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        RngXM3xX3 rngXM3xX3 = new RngXM3xX3(this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
        rngXM3xX3.ETXmI = obj;
        return rngXM3xX3;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((RngXM3xX3) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x002c -> B:5:0x002f). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        iYsyxn iysyxn;
        cHVQD chvqd;
        Iterator it;
        boolean hasNext;
        NwW454 nwW454;
        Object obj2;
        NwW454 nwW4542;
        IGCTEN igcten = (IGCTEN) this.ETXmI;
        int i = this.QVd7WzeM;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            iysyxn = iYsyxn.QVd7WzeM;
            this.ETXmI = igcten;
            this.AAWjF6fH = iysyxn;
            this.QVd7WzeM = 1;
            obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
            chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
            }
            it = ((X2nRp) obj).f6rOkeW.iterator();
            while (true) {
                hasNext = it.hasNext();
                nwW454 = this.yzolvGg;
                if (!hasNext) {
                }
            }
            nwW4542 = (NwW454) obj2;
            if (nwW4542 == null) {
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iysyxn = this.AAWjF6fH;
            UI_s6jImW7A.rGxYDgGQl(obj);
            it = ((X2nRp) obj).f6rOkeW.iterator();
            while (true) {
                hasNext = it.hasNext();
                nwW454 = this.yzolvGg;
                if (!hasNext) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj2).f6rOkeW, nwW454.f6rOkeW)) {
                    break;
                }
            }
            nwW4542 = (NwW454) obj2;
            if (nwW4542 == null) {
                return iysyxn;
            }
            long j = nwW4542.ezDzCv6;
            nwW4542.f6rOkeW();
            if (!nwW4542.ul9uLJUM) {
                return iYsyxn.ADIKda;
            }
            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, nwW454.ezDzCv6)) > this.LyrUgTu) {
                this.wZgCypW.ADIKda = j;
                this.K9OlLG.ADIKda = nwW4542.whjgU;
                return iYsyxn.AAWjF6fH;
            }
            this.ETXmI = igcten;
            this.AAWjF6fH = iysyxn;
            this.QVd7WzeM = 1;
            obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
            chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
                return chvqd;
            }
            it = ((X2nRp) obj).f6rOkeW.iterator();
            while (true) {
                hasNext = it.hasNext();
                nwW454 = this.yzolvGg;
                if (!hasNext) {
                }
            }
            nwW4542 = (NwW454) obj2;
            if (nwW4542 == null) {
            }
        }
    }
}
