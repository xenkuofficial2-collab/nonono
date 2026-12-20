package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class FEAMNPWgP extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Serializable wZgCypW;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public FEAMNPWgP(DataModel_yluye yluyeVar, DataModel_ku1nCC8J ku1ncc8j, Context context, bcOBOeMNL bcoboemnl, umLoksz umloksz, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = yluyeVar;
        this.K9OlLG = ku1ncc8j;
        this.VqSO4Lt = context;
        this.AAWjF6fH = bcoboemnl;
        this.qLct9R1Ik = umloksz;
        this.QVd7WzeM = bcoboemnl2;
        this.ETXmI = bcoboemnl3;
        this.yzolvGg = bcoboemnl4;
        this.LyrUgTu = bcoboemnl5;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        Object obj4 = this.K9OlLG;
        Serializable serializable = this.wZgCypW;
        switch (i) {
            case 0:
                return new FEAMNPWgP((ArrayList) serializable, (uHflR) obj4, this.AAWjF6fH, (List) obj2, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (bcOBOeMNL) obj3, skjdi);
            default:
                bcOBOeMNL bcoboemnl = this.yzolvGg;
                bcOBOeMNL bcoboemnl2 = this.LyrUgTu;
                return new FEAMNPWgP((DataModel_yluye) serializable, (DataModel_ku1nCC8J) obj4, (Context) obj3, this.AAWjF6fH, (umLoksz) obj2, this.QVd7WzeM, this.ETXmI, bcoboemnl, bcoboemnl2, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((FEAMNPWgP) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((FEAMNPWgP) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        l3YuaMdA6 l3yuamda6;
        int i = this.ADIKda;
        Object obj3 = this.qLct9R1Ik;
        bcOBOeMNL bcoboemnl = this.AAWjF6fH;
        Serializable serializable = this.wZgCypW;
        Object obj4 = null;
        Object obj5 = this.K9OlLG;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj6 = this.VqSO4Lt;
        switch (i) {
            case 0:
                uHflR uhflr = (uHflR) obj5;
                UI_s6jImW7A.rGxYDgGQl(obj);
                ArrayList arrayList = (ArrayList) serializable;
                if (arrayList.size() > ((Set) bcoboemnl.getValue()).size()) {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj2 = listIterator.previous();
                            if (!((Set) bcoboemnl.getValue()).contains((String) obj2)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    String str = (String) obj2;
                    if (str == null) {
                        str = (String) BVWVeKmIb.NrZbcH(arrayList);
                    }
                    String str2 = str;
                    if (str2 != null) {
                        EffectDef_lr.l844Z((List) obj3, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (bcOBOeMNL) obj6, str2);
                    }
                    if (uhflr.f6rOkeW() == bclbDo6.ADIKda) {
                        uhflr.ezDzCv6();
                    } else {
                        uhflr.l844Z = null;
                        uhflr.UgSSdblux(bclbDo6.QVd7WzeM);
                    }
                }
                bcoboemnl.setValue(BVWVeKmIb.veVFw0SX(arrayList));
                break;
            default:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj5;
                DataModel_yluye yluyeVar = (DataModel_yluye) serializable;
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (((Boolean) bcoboemnl.getValue()).booleanValue() && yluyeVar != null) {
                    Object obj7 = yluyeVar.ADIKda;
                    rJtgy.f6rOkeW.setValue(null);
                    if (ku1ncc8j == null || !ku1ncc8j.isEmpty()) {
                        ListIterator listIterator2 = ku1ncc8j.listIterator();
                        do {
                            l3yuamda6 = (l3YuaMdA6) listIterator2;
                            if (l3yuamda6.hasNext()) {
                            }
                        } while (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda6.next()).l844Z, obj7));
                        String str3 = (String) yluyeVar.AAWjF6fH;
                        Timeline_lw0.l844Z((umLoksz) obj3, this.QVd7WzeM, (Context) obj6, this.ETXmI, this.yzolvGg, this.LyrUgTu, (String) obj7, str3);
                        break;
                    }
                    Context context = (Context) obj6;
                    context.getClass();
                    Iterable iterable = (List) EffectDef_AzTh91e.w1oFEcp8(new File(context.getFilesDir(), "projects.json"), new lAMYYDs(2));
                    if (iterable == null) {
                        iterable = iSrlW8ZYG.ADIKda;
                    }
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((x1tKun) next).l844Z, obj7)) {
                                obj4 = next;
                            }
                        }
                    }
                    x1tKun x1tkun = (x1tKun) obj4;
                    if (x1tkun != null) {
                        ku1ncc8j.add(0, x1tkun);
                        String str32 = (String) yluyeVar.AAWjF6fH;
                        Timeline_lw0.l844Z((umLoksz) obj3, this.QVd7WzeM, (Context) obj6, this.ETXmI, this.yzolvGg, this.LyrUgTu, (String) obj7, str32);
                    }
                }
                break;
        }
        return rHta768t;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public FEAMNPWgP(ArrayList arrayList, uHflR uhflr, bcOBOeMNL bcoboemnl, List list, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = arrayList;
        this.K9OlLG = uhflr;
        this.AAWjF6fH = bcoboemnl;
        this.qLct9R1Ik = list;
        this.QVd7WzeM = bcoboemnl2;
        this.ETXmI = bcoboemnl3;
        this.yzolvGg = bcoboemnl4;
        this.LyrUgTu = bcoboemnl5;
        this.VqSO4Lt = bcoboemnl6;
    }
}
