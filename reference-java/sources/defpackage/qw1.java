package defpackage;

import android.app.Application;

/* loaded from: classes2.dex */
public final class qw1 implements m32 {
    public final MediaCodec_q20 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final l32 QVd7WzeM;

    public /* synthetic */ qw1(MediaCodec_q20 q20Var, l32 l32Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = q20Var;
        this.QVd7WzeM = l32Var;
    }

    public MediaCodec_wx1 f6rOkeW() {
        return new MediaCodec_wx1((Application) this.AAWjF6fH.AAWjF6fH, (ce280h) this.QVd7WzeM.ul9uLJUM());
    }

    @Override // defpackage.o32
    public final Object ul9uLJUM() {
        switch (this.ADIKda) {
            case 0:
                return new mv1((Application) this.AAWjF6fH.AAWjF6fH, (BnPzBA) this.QVd7WzeM.ul9uLJUM());
            default:
                return f6rOkeW();
        }
    }
}
