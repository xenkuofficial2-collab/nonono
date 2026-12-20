package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class TW4UCHG6 implements OeH2scV0n {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ TW4UCHG6(NXTPZLloP nXTPZLloP, nF7oh nf7oh, long j, DataModel_rDGEZzxE rdgezzxe) {
        this.QVd7WzeM = nXTPZLloP;
        this.ETXmI = nf7oh;
        this.AAWjF6fH = j;
        this.yzolvGg = rdgezzxe;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        long j = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj = this.yzolvGg;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj;
                DzgBfVgY dzgBfVgY = ((FNAX0rFvI) ((NXTPZLloP) obj3).f6rOkeW.get(((nF7oh) obj2).f6rOkeW)).ezDzCv6;
                if (dzgBfVgY != null) {
                    dzgBfVgY.f6rOkeW(0, j);
                }
                rdgezzxe.ADIKda(-1);
                break;
            case 1:
                Timeline_G5BExk.IeSHm((DataModel_ku1nCC8J) obj2, (BiWD0) obj, this.AAWjF6fH, (String) obj3, false);
                break;
            default:
                DataModel_cC6426 cc6426 = (DataModel_cC6426) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - cc6426.HFMOOd6dn() > j) {
                    cc6426.ADIKda(currentTimeMillis);
                    ((OeH2scV0n) bcoboemnl2.getValue()).f6rOkeW();
                    break;
                } else {
                    cc6426.ADIKda(0L);
                    OeH2scV0n oeH2scV0n = (OeH2scV0n) bcoboemnl.getValue();
                    if (oeH2scV0n == null) {
                        oeH2scV0n = (OeH2scV0n) bcoboemnl2.getValue();
                    }
                    oeH2scV0n.f6rOkeW();
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ TW4UCHG6(DataModel_cC6426 cc6426, long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.QVd7WzeM = cc6426;
        this.AAWjF6fH = j;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
    }

    public /* synthetic */ TW4UCHG6(String str, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, long j) {
        this.QVd7WzeM = str;
        this.ETXmI = ku1ncc8j;
        this.yzolvGg = biWD0;
        this.AAWjF6fH = j;
    }
}
