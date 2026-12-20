package defpackage;

import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Ql9S8cx extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ql9S8cx(jh0Bz jh0bz, rDW3mB rdw3mb, String str, EffectDef_uz uzVar, bcOBOeMNL bcoboemnl) {
        super(1);
        this.ETXmI = jh0bz;
        this.yzolvGg = rdw3mb;
        this.QVd7WzeM = str;
        this.LyrUgTu = uzVar;
        this.wZgCypW = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        Object obj2 = this.wZgCypW;
        String str = this.QVd7WzeM;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.ETXmI;
        switch (i) {
            case 0:
                jh0Bz jh0bz = (jh0Bz) obj5;
                rDW3mB rdw3mb = (rDW3mB) obj4;
                EffectDef_uz uzVar = (EffectDef_uz) obj3;
                Net_UkNN4wF ukNN4wF = new Net_UkNN4wF(0, (bcOBOeMNL) obj2);
                Bundle bundle = rdw3mb.HFMOOd6dn;
                rdw3mb.ezDzCv6(str);
                rdw3mb.l844Z.put(str, new I4gUKVwnF(ukNN4wF, uzVar));
                HashMap hashMap = rdw3mb.UgSSdblux;
                if (hashMap.containsKey(str)) {
                    Object obj6 = hashMap.get(str);
                    hashMap.remove(str);
                    ukNN4wF.whjgU(obj6);
                }
                DataModel_s9gho s9ghoVar = (DataModel_s9gho) bundle.getParcelable(str);
                if (s9ghoVar != null) {
                    bundle.remove(str);
                    ukNN4wF.whjgU(uzVar.jFnKp(s9ghoVar.AAWjF6fH, s9ghoVar.ADIKda));
                }
                jh0bz.f6rOkeW = new fGyQFlhfe(rdw3mb, str, uzVar, 1);
                return new tG95z(0, jh0bz);
            default:
                PoseTrack_T9qRd t9qRd = (PoseTrack_T9qRd) obj5;
                t9qRd.v1apS.addView(t9qRd, t9qRd.LjzdkTaiR);
                t9qRd.ETXmI((OeH2scV0n) obj4, (Eq1ja) obj3, str, (bf7HG) obj2);
                return new tG95z(3, t9qRd);
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ql9S8cx(PoseTrack_T9qRd t9qRd, OeH2scV0n oeH2scV0n, Eq1ja eq1ja, String str, bf7HG bf7hg) {
        super(1);
        this.ETXmI = t9qRd;
        this.yzolvGg = oeH2scV0n;
        this.LyrUgTu = eq1ja;
        this.QVd7WzeM = str;
        this.wZgCypW = bf7hg;
    }
}
