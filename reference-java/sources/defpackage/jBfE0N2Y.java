package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class jBfE0N2Y implements OeH2scV0n {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I ETXmI;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ List yzolvGg;

    public /* synthetic */ jBfE0N2Y(dLG4I dlg4i, String str, dLG4I dlg4i2, List list, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = str;
        this.ETXmI = dlg4i2;
        this.yzolvGg = list;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object obj;
        Object obj2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        List list = this.yzolvGg;
        dLG4I dlg4i = this.ETXmI;
        String str = this.QVd7WzeM;
        dLG4I dlg4i2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                dlg4i2.invoke(str);
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj).f6rOkeW, str)) {
                        }
                    } else {
                        obj = null;
                    }
                }
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                dlg4i.invoke(xsf5ve8ae != null ? (ixQaRVkBD) BVWVeKmIb.Jtx7w0m(xsf5ve8ae.HFMOOd6dn(true)) : null);
                break;
            default:
                dlg4i2.invoke(str);
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj2).f6rOkeW, str)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj2;
                dlg4i.invoke(xsf5ve8ae2 != null ? (ixQaRVkBD) BVWVeKmIb.Jtx7w0m(xsf5ve8ae2.HFMOOd6dn(false)) : null);
                break;
        }
        return rHta768t;
    }
}
