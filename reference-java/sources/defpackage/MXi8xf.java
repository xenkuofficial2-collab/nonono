package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class MXi8xf implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ MXi8xf(dLG4I dlg4i, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        bcOBOeMNL bcoboemnl2 = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                TYxuuP tYxuuP = (TYxuuP) obj;
                bcoboemnl2.setValue(tYxuuP);
                boolean efpUr = EffectDef_kpF3wsvz.efpUr((String) bcoboemnl.getValue(), tYxuuP.f6rOkeW.AAWjF6fH);
                Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
                bcoboemnl.setValue(zmx3Uz2p.AAWjF6fH);
                if (!efpUr) {
                    dlg4i.invoke(zmx3Uz2p.AAWjF6fH);
                    break;
                }
                break;
            default:
                EuNWYEeI euNWYEeI = (EuNWYEeI) obj;
                euNWYEeI.getClass();
                if (!euNWYEeI.whjgU()) {
                    if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                        bcoboemnl2.setValue(Boolean.FALSE);
                        Float ul9uLJUM = EffectDef_kpF3wsvz.ul9uLJUM((String) bcoboemnl.getValue());
                        if (ul9uLJUM != null) {
                            dlg4i.invoke(ul9uLJUM);
                            break;
                        }
                    }
                } else {
                    bcoboemnl2.setValue(Boolean.TRUE);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
