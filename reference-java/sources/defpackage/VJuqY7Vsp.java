package defpackage;

import com.eureka.keytools.R;

/* loaded from: classes.dex */
public final class VJuqY7Vsp implements CNz0M, XKOUBzeFB {
    public final PoseTrack_tjtcvTYgF AAWjF6fH;
    public final Graphics_x1Yof7A ADIKda;
    public jS1gP9Y ETXmI;
    public boolean QVd7WzeM;
    public HZG6iE9 yzolvGg = Ty9atC.f6rOkeW;

    public VJuqY7Vsp(Graphics_x1Yof7A x1yof7a, PoseTrack_tjtcvTYgF tjtcvtygf) {
        this.ADIKda = x1yof7a;
        this.AAWjF6fH = tjtcvtygf;
    }

    public final void UgSSdblux(HZG6iE9 hZG6iE9) {
        this.ADIKda.setOnViewTreeOwnersAvailable(new PoseTrack_SFHymAY(this, 16, hZG6iE9));
    }

    @Override // defpackage.XKOUBzeFB
    public final void ezDzCv6(fQrfCTWK fqrfctwk, uWFZd8 uwfzd8) {
        if (uwfzd8 == uWFZd8.ON_DESTROY) {
            l844Z();
        } else {
            if (uwfzd8 != uWFZd8.ON_CREATE || this.QVd7WzeM) {
                return;
            }
            UgSSdblux(this.yzolvGg);
        }
    }

    public final void l844Z() {
        if (!this.QVd7WzeM) {
            this.QVd7WzeM = true;
            this.ADIKda.getView().setTag(R.id.wrapped_composition_tag, null);
            jS1gP9Y js1gp9y = this.ETXmI;
            if (js1gp9y != null) {
                js1gp9y.UgSSdblux(this);
            }
        }
        this.AAWjF6fH.yzolvGg();
    }
}
