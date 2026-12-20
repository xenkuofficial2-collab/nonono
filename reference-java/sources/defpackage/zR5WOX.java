package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class zR5WOX implements HZG6iE9 {
    public final /* synthetic */ QG0kz0 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_aPtHE QVd7WzeM;

    public /* synthetic */ zR5WOX(QG0kz0 qG0kz0, DataModel_aPtHE apthe, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = qG0kz0;
        this.QVd7WzeM = apthe;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_aPtHE apthe = this.QVd7WzeM;
        QG0kz0 qG0kz0 = this.AAWjF6fH;
        float floatValue = ((Float) obj).floatValue();
        float floatValue2 = ((Float) obj2).floatValue();
        switch (i) {
            case 0:
                WorkMgr_xPpWBp xppwbp = qG0kz0.f6rOkeW;
                ((DataModel_j7erPF) xppwbp.AAWjF6fH).ADIKda(floatValue);
                ((DataModel_j7erPF) xppwbp.QVd7WzeM).ADIKda(floatValue2);
                apthe.ADIKda = floatValue;
                break;
            default:
                WorkMgr_xPpWBp xppwbp2 = qG0kz0.f6rOkeW;
                ((DataModel_j7erPF) xppwbp2.AAWjF6fH).ADIKda(floatValue);
                ((DataModel_j7erPF) xppwbp2.QVd7WzeM).ADIKda(floatValue2);
                apthe.ADIKda = floatValue;
                break;
        }
        return rHta768t;
    }
}
