package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class xXu9CvTNA implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ xXu9CvTNA(rTBE8GKt rtbe8gkt, NVU1I76T nvu1i76t, xIoW1C xiow1c, bcOBOeMNL bcoboemnl, long j, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        this.yzolvGg = rtbe8gkt;
        this.LyrUgTu = nvu1i76t;
        this.wZgCypW = xiow1c;
        this.QVd7WzeM = bcoboemnl;
        this.AAWjF6fH = j;
        this.qLct9R1Ik = cc6426;
        this.ETXmI = bcoboemnl2;
        this.K9OlLG = bcoboemnl3;
        this.VqSO4Lt = bcoboemnl4;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        y8bIfO y8bifo;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        Object obj4 = this.K9OlLG;
        Object obj5 = this.wZgCypW;
        Object obj6 = this.LyrUgTu;
        Object obj7 = this.yzolvGg;
        switch (i) {
            case 0:
                y4vMVZG y4vmvzg = (y4vMVZG) obj;
                y4vmvzg.getClass();
                Timeline_G5BExk.oBrRiE0vj((rTBE8GKt) obj7, (NVU1I76T) obj6, (xIoW1C) obj5, this.QVd7WzeM, this.AAWjF6fH, (DataModel_cC6426) obj2, this.ETXmI, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, y4vmvzg);
                return rHta768t;
            default:
                String str = (String) obj7;
                ArrayList arrayList = (ArrayList) obj6;
                Context context = (Context) obj5;
                igZqu igzqu = (igZqu) obj4;
                dLG4I dlg4i = (dLG4I) obj3;
                dLG4I dlg4i2 = (dLG4I) obj2;
                int intValue = ((Integer) obj).intValue();
                LinkedHashMap O6GpiiET = EffectDef_mkhcLAB.O6GpiiET(this.AAWjF6fH, str, arrayList);
                Integer num = null;
                if (1 > intValue || intValue >= 13) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                LinkedHashMap VqSO4Lt = AudioDecodeAAC_Merged.VqSO4Lt(O6GpiiET);
                Integer O6GpiiET2 = AudioDecodeAAC_Merged.O6GpiiET(VqSO4Lt);
                if (O6GpiiET2 != null) {
                    VqSO4Lt.putAll(sLWuc.f6rOkeW(intValue).whjgU(O6GpiiET2.intValue()));
                    y8bifo = new y8bIfO(VqSO4Lt, O6GpiiET2, 1, 1);
                } else {
                    y8bifo = new y8bIfO(VqSO4Lt, num, 4);
                }
                EffectDef_mkhcLAB.qLct9R1Ik(context, igzqu, dlg4i, this.QVd7WzeM, arrayList, str, dlg4i2, this.ETXmI, y8bifo);
                return rHta768t;
        }
    }

    public /* synthetic */ xXu9CvTNA(String str, ArrayList arrayList, long j, Context context, igZqu igzqu, dLG4I dlg4i, bcOBOeMNL bcoboemnl, dLG4I dlg4i2, bcOBOeMNL bcoboemnl2) {
        this.yzolvGg = str;
        this.LyrUgTu = arrayList;
        this.AAWjF6fH = j;
        this.wZgCypW = context;
        this.K9OlLG = igzqu;
        this.VqSO4Lt = dlg4i;
        this.QVd7WzeM = bcoboemnl;
        this.qLct9R1Ik = dlg4i2;
        this.ETXmI = bcoboemnl2;
    }
}
