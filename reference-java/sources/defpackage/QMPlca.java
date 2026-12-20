package defpackage;

import android.app.Application;

/* loaded from: classes2.dex */
public final class QMPlca implements m32 {
    public final l32 AAWjF6fH;
    public final MediaCodec_q20 ADIKda;
    public final l32 QVd7WzeM;

    public QMPlca(MediaCodec_q20 q20Var, l32 l32Var, l32 l32Var2) {
        this.ADIKda = q20Var;
        this.AAWjF6fH = l32Var;
        this.QVd7WzeM = l32Var2;
    }

    @Override // defpackage.o32
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    public final PoseTrack_BwRocq ul9uLJUM() {
        Application application = (Application) this.ADIKda.AAWjF6fH;
        ce280h ce280hVar = (ce280h) this.AAWjF6fH.ul9uLJUM();
        mv1 mv1Var = (mv1) this.QVd7WzeM.ul9uLJUM();
        oTeQW oteqw = yy.whjgU;
        PoseTrack_WFQv2VwP.wG8XtF(oteqw);
        return new PoseTrack_BwRocq(application, ce280hVar, mv1Var, oteqw);
    }
}
