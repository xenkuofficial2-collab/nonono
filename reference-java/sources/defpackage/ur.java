package defpackage;

/* loaded from: classes2.dex */
public final class ur extends UI_wm1 {
    public final UI_zs AAWjF6fH;
    public final String ETXmI;
    public final cs QVd7WzeM;
    public final String[] yzolvGg;

    public ur(UI_zs zsVar, cs csVar, String str, String[] strArr) {
        super(7);
        this.AAWjF6fH = zsVar;
        this.QVd7WzeM = csVar;
        this.ETXmI = str;
        this.yzolvGg = strArr;
        h32.YjE2wtb2.efpUr.ADIKda.add(this);
    }

    @Override // defpackage.UI_wm1
    public final h2YQEP UJwlhs() {
        return (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Qaj6kQjxm)).booleanValue() && (this.QVd7WzeM instanceof gs)) ? kq.UgSSdblux.whjgU(new PoseTrack_e6(4, this)) : super.UJwlhs();
    }

    @Override // defpackage.UI_wm1
    public final void pyd8GKq() {
        try {
            this.QVd7WzeM.ADIKda(this.ETXmI, this.yzolvGg);
        } finally {
            UI_d22.ETXmI.post(new Net_uc(12, this));
        }
    }
}
