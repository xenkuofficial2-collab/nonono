package defpackage;

/* loaded from: classes.dex */
public final class na0xY48 implements CunGhg {
    public DPe15PS AAWjF6fH;
    public LpfG0 ADIKda;
    public Object ETXmI;
    public lo4IEC LyrUgTu;
    public String QVd7WzeM;
    public final GLRender_N2FX9 wZgCypW = new GLRender_N2FX9(22, this);
    public Object[] yzolvGg;

    public na0xY48(LpfG0 lpfG0, DPe15PS dPe15PS, String str, Object obj, Object[] objArr) {
        this.ADIKda = lpfG0;
        this.AAWjF6fH = dPe15PS;
        this.QVd7WzeM = str;
        this.ETXmI = obj;
        this.yzolvGg = objArr;
    }

    public final void f6rOkeW() {
        String ul9uLJUM;
        DPe15PS dPe15PS = this.AAWjF6fH;
        if (this.LyrUgTu != null) {
            Analytics_BvM6dqV.UgSSdblux(this.LyrUgTu, ") Net_is not null", "entry(");
            return;
        }
        if (dPe15PS != null) {
            GLRender_N2FX9 n2fx9 = this.wZgCypW;
            Object f6rOkeW = n2fx9.f6rOkeW();
            if (f6rOkeW == null || dPe15PS.ezDzCv6(f6rOkeW)) {
                this.LyrUgTu = dPe15PS.f6rOkeW(n2fx9, this.QVd7WzeM);
                return;
            }
            if (f6rOkeW instanceof gyFMVY) {
                gyFMVY gyfmvy = (gyFMVY) f6rOkeW;
                if (gyfmvy.whjgU() == DepthMeshTextureRenderer.lfEweIeJ || gyfmvy.whjgU() == Graphics_yhKfRoIU.nccOKIk2y || gyfmvy.whjgU() == Timeline_t78RT.rj2oTU) {
                    ul9uLJUM = "MutableState containing " + gyfmvy.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    ul9uLJUM = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                ul9uLJUM = MediaCodec_L8WylxF6.ul9uLJUM(f6rOkeW);
            }
            throw new IllegalArgumentException(ul9uLJUM);
        }
    }

    @Override // defpackage.CunGhg
    public final void l844Z() {
        lo4IEC lo4iec = this.LyrUgTu;
        if (lo4iec != null) {
            ((UI_un0) lo4iec).lfEweIeJ();
        }
    }

    @Override // defpackage.CunGhg
    public final void pCMOplmOO() {
        f6rOkeW();
    }

    @Override // defpackage.CunGhg
    public final void ul9uLJUM() {
        lo4IEC lo4iec = this.LyrUgTu;
        if (lo4iec != null) {
            ((UI_un0) lo4iec).lfEweIeJ();
        }
    }
}
