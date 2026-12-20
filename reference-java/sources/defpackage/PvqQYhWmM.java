package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class PvqQYhWmM implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;

    public /* synthetic */ PvqQYhWmM(dLG4I dlg4i, Model3D_eCfmV ecfmv, String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = ecfmv;
        this.ETXmI = str;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        float f = TimelineKeyframeEngine.ezDzCv6;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.ETXmI;
        Model3D_eCfmV ecfmv = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                dlg4i.invoke(ecfmv.JDp16(str, ((Integer) obj).intValue()));
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    f = 1.0f;
                }
                dlg4i.invoke(ecfmv.JDp16(str, f));
                break;
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    f = 1.0f;
                }
                dlg4i.invoke(ecfmv.JDp16(str, f));
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    f = 1.0f;
                }
                dlg4i.invoke(ecfmv.JDp16(str, f));
                break;
        }
        return rHta768t;
    }
}
