package defpackage;

/* loaded from: classes.dex */
public final class gRf9DDm extends EffectDef_lr {
    public final WorkMgr_w0 K9OlLG = new WorkMgr_w0(10, (byte) 0);

    public gRf9DDm(dLG4I dlg4i) {
        dlg4i.invoke(this);
    }

    public static void CaRhJh1(gRf9DDm grf9ddm, String str, PoseTrack_I5TUgJER i5TUgJER, int i) {
        int i2 = 1;
        if ((i & 1) != 0) {
            str = null;
        }
        grf9ddm.K9OlLG.ezDzCv6(1, new XocGV(str != null ? new JvqlqN51t(1, str) : null, new Graphics_Owk69U7t(26), new PoseTrack_I5TUgJER(new jVRKbqH4(i5TUgJER, i2), true, -857469575)));
    }

    @Override // defpackage.EffectDef_lr
    public final WorkMgr_w0 nccOKIk2y() {
        return this.K9OlLG;
    }

    public final void rinpGNjq6(int i, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_I5TUgJER i5TUgJER) {
        this.K9OlLG.ezDzCv6(i, new XocGV(dlg4i, dlg4i2, i5TUgJER));
    }
}
