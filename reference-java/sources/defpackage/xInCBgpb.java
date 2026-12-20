package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class xInCBgpb implements OeH2scV0n {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ EXaioM QVd7WzeM;

    public /* synthetic */ xInCBgpb(EXaioM eXaioM, dLG4I dlg4i) {
        this.ADIKda = 0;
        this.QVd7WzeM = eXaioM;
        this.AAWjF6fH = dlg4i;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        float f = TimelineKeyframeEngine.ezDzCv6;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        EXaioM eXaioM = this.QVd7WzeM;
        dLG4I dlg4i = this.AAWjF6fH;
        switch (i) {
            case 0:
                Long ezDzCv6 = eXaioM.ezDzCv6();
                if (ezDzCv6 != null) {
                    dlg4i.invoke(ezDzCv6);
                    break;
                }
                break;
            case 1:
                float f2 = eXaioM.ezDzCv6 - 10.0f;
                if (f2 >= TimelineKeyframeEngine.ezDzCv6) {
                    f = f2;
                }
                dlg4i.invoke(Float.valueOf(f));
                break;
            case 2:
                float f3 = eXaioM.ezDzCv6 + 10.0f;
                dlg4i.invoke(Float.valueOf(f3 <= 100.0f ? f3 : 100.0f));
                break;
            case 3:
                float f4 = eXaioM.ul9uLJUM - 10.0f;
                if (f4 >= TimelineKeyframeEngine.ezDzCv6) {
                    f = f4;
                }
                dlg4i.invoke(Float.valueOf(f));
                break;
            default:
                float f5 = eXaioM.ul9uLJUM + 10.0f;
                dlg4i.invoke(Float.valueOf(f5 <= 100.0f ? f5 : 100.0f));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ xInCBgpb(dLG4I dlg4i, EXaioM eXaioM, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = eXaioM;
    }
}
