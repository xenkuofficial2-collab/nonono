package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_n5qjwOps implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ MnRVUi ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ bcOBOeMNL pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ bcOBOeMNL whjgU;
    public final /* synthetic */ int yzolvGg;

    public PoseTrack_n5qjwOps(int i, bcOBOeMNL bcoboemnl, MnRVUi mnRVUi, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, float f, long j, int i2, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10) {
        this.f6rOkeW = i;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = mnRVUi;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
        this.pCMOplmOO = bcoboemnl6;
        this.ADIKda = bcoboemnl7;
        this.AAWjF6fH = bcoboemnl8;
        this.QVd7WzeM = f;
        this.ETXmI = j;
        this.yzolvGg = i2;
        this.LyrUgTu = bcoboemnl9;
        this.wZgCypW = bcoboemnl10;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        final DataModel_fWKegs fwkegs = new DataModel_fWKegs();
        final DataModel_fWKegs fwkegs2 = new DataModel_fWKegs();
        final DataModel_aPtHE apthe = new DataModel_aPtHE();
        final DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = "all";
        final DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        final DataModel_fWKegs fwkegs3 = new DataModel_fWKegs();
        final DataModel_aPtHE apthe2 = new DataModel_aPtHE();
        final DataModel_aPtHE apthe3 = new DataModel_aPtHE();
        final DataModel_aPtHE apthe4 = new DataModel_aPtHE();
        final DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        final int i = this.f6rOkeW;
        final bcOBOeMNL bcoboemnl = this.whjgU;
        final MnRVUi mnRVUi = this.ezDzCv6;
        final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
        final bcOBOeMNL bcoboemnl3 = this.l844Z;
        final bcOBOeMNL bcoboemnl4 = this.UgSSdblux;
        final bcOBOeMNL bcoboemnl5 = this.HFMOOd6dn;
        final bcOBOeMNL bcoboemnl6 = this.pCMOplmOO;
        final bcOBOeMNL bcoboemnl7 = this.ADIKda;
        final bcOBOeMNL bcoboemnl8 = this.AAWjF6fH;
        Object ADIKda = StY3WZPBH.ADIKda(xNqlM46, new dLG4I() { // from class: mp7aCO
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                String str;
                Object obj2;
                Integer valueOf = Integer.valueOf(i);
                float f = TimelineKeyframeEngine.f6rOkeW;
                bcoboemnl3.setValue(valueOf);
                long longValue = ((Number) bcoboemnl.getValue()).longValue();
                DataModel_fWKegs fwkegs4 = fwkegs;
                fwkegs4.ADIKda = longValue;
                fwkegs2.ADIKda = longValue;
                apthe.ADIKda = fwkegs4.ADIKda;
                boolean contains = ((Set) bcoboemnl4.getValue()).contains(Long.valueOf(fwkegs4.ADIKda));
                String str2 = (String) bcoboemnl5.getValue();
                String str3 = mnRVUi.f6rOkeW;
                tXEfk3.ADIKda = EffectDef_kpF3wsvz.efpUr(str2, str3) && (((Set) bcoboemnl2.getValue()).contains(Long.valueOf(fwkegs4.ADIKda)) || contains);
                if (contains) {
                    str = (String) bcoboemnl6.getValue();
                    if (str == null) {
                        str = "Anim Strength";
                    }
                } else {
                    str = (String) bcoboemnl7.getValue();
                    if (str == null) {
                        str = "all";
                    }
                }
                eyVXRY.ADIKda = str;
                Iterator it = ((List) bcoboemnl8.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj2).f6rOkeW, str3)) {
                        break;
                    }
                }
                MnRVUi mnRVUi2 = (MnRVUi) obj2;
                long j = mnRVUi2 != null ? mnRVUi2.ul9uLJUM : 0L;
                fwkegs3.ADIKda = j;
                apthe2.ADIKda = j;
                apthe3.ADIKda = TimelineKeyframeEngine.ezDzCv6;
                apthe4.ADIKda = TimelineKeyframeEngine.ezDzCv6;
                xfipftt.ADIKda = 0;
                return RHta768t.f6rOkeW;
            }
        }, new c6RPsOJ(bcoboemnl3, 4), new c6RPsOJ(bcoboemnl3, 5), new aLwG33Q(this.QVd7WzeM, tXEfk3, eyVXRY, this.ETXmI, apthe, fwkegs2, fwkegs, mnRVUi, apthe3, apthe4, xfipftt, xNqlM46, apthe2, fwkegs3, bcoboemnl8, this.yzolvGg, this.LyrUgTu, this.wZgCypW), skjdi);
        return ADIKda == cHVQD.ADIKda ? ADIKda : RHta768t.f6rOkeW;
    }
}
