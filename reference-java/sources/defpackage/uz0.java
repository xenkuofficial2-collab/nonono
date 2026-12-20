package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class uz0 implements h21 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ UI_vz0 whjgU;

    public /* synthetic */ uz0(UI_vz0 vz0Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = vz0Var;
    }

    @Override // defpackage.h21
    public final Object apply(Object obj) {
        int i = this.f6rOkeW;
        UI_vz0 vz0Var = this.whjgU;
        byte[] bArr = (byte[]) obj;
        switch (i) {
            case 0:
                vz0Var.AAWjF6fH(new GLRender_NOXDWhz(6), bArr, false);
                break;
            default:
                vz0Var.AAWjF6fH(new GLRender_NOXDWhz(6), bArr, true);
                break;
        }
        return null;
    }
}
