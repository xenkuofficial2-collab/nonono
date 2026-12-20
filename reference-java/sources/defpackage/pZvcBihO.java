package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class pZvcBihO implements dLG4I {
    public final /* synthetic */ PoseTrack_Q0Ig1 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I QVd7WzeM;

    public /* synthetic */ pZvcBihO(PoseTrack_Q0Ig1 q0Ig1, dLG4I dlg4i, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = q0Ig1;
        this.QVd7WzeM = dlg4i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        dLG4I dlg4i = this.QVd7WzeM;
        PoseTrack_Q0Ig1 q0Ig1 = this.AAWjF6fH;
        switch (i) {
            case 0:
                QM13DLl5f qM13DLl5f = (QM13DLl5f) obj;
                if (q0Ig1 != null) {
                    q0Ig1.f6rOkeW.setValue(qM13DLl5f);
                }
                if (dlg4i != null) {
                    dlg4i.invoke(qM13DLl5f);
                }
                return RHta768t.f6rOkeW;
            default:
                q0Ig1.ezDzCv6.add(dlg4i);
                return new UI_fnUWUq(q0Ig1, 10, dlg4i);
        }
    }
}
