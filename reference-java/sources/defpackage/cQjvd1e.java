package defpackage;

/* loaded from: classes.dex */
public final class cQjvd1e extends VpuE4n implements GDlMcAC {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ makpzB QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cQjvd1e(dLG4I dlg4i, makpzB makpzb) {
        super(3);
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = makpzb;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long j;
        FcxfHPJn fcxfHPJn = (FcxfHPJn) obj;
        uOT3x3828 efpUr = ((udNi3OR) obj2).efpUr(((uj7tU9) obj3).f6rOkeW);
        if (fcxfHPJn.oi1me3gJ()) {
            if (!((Boolean) this.AAWjF6fH.invoke(this.QVd7WzeM.ul9uLJUM.getValue())).booleanValue()) {
                j = 0;
                return fcxfHPJn.Kw4VCW3((int) (j >> 32), (int) (4294967295L & j), LQieKsISC.ADIKda, new Pun4SFwFZ(efpUr, 1));
            }
        }
        j = (efpUr.ADIKda << 32) | (efpUr.AAWjF6fH & 4294967295L);
        return fcxfHPJn.Kw4VCW3((int) (j >> 32), (int) (4294967295L & j), LQieKsISC.ADIKda, new Pun4SFwFZ(efpUr, 1));
    }
}
