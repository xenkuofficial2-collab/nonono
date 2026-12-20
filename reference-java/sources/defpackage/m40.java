package defpackage;

/* loaded from: classes2.dex */
public final class m40 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final WorkMgr_UtE8I3HR0 whjgU;

    public /* synthetic */ m40(WorkMgr_UtE8I3HR0 utE8I3HR0, int i) {
        this.f6rOkeW = i;
        this.whjgU = utE8I3HR0;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.whjgU;
        switch (i) {
            case 0:
                UI_zs zsVar = (UI_zs) utE8I3HR0.QVd7WzeM;
                if (zsVar == null) {
                    return null;
                }
                return zsVar.f6rOkeW();
            case 1:
                UI_zs zsVar2 = (UI_zs) utE8I3HR0.QVd7WzeM;
                if (zsVar2 != null) {
                    return zsVar2.f6rOkeW();
                }
                return null;
            default:
                return (UI_zs) utE8I3HR0.QVd7WzeM;
        }
    }
}
