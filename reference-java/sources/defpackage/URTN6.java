package defpackage;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class URTN6 extends KmDc1 {
    public final WindowInsets.Builder ezDzCv6;

    public URTN6(UI_E9psu e9psu) {
        super(e9psu);
        WindowInsets whjgU = e9psu.whjgU();
        this.ezDzCv6 = whjgU != null ? MediaCodec_glQZ3n.yzolvGg(whjgU) : MediaCodec_glQZ3n.ETXmI();
    }

    @Override // defpackage.KmDc1
    public void HFMOOd6dn(SZfC1kKe sZfC1kKe) {
        this.ezDzCv6.setSystemWindowInsets(sZfC1kKe.ul9uLJUM());
    }

    @Override // defpackage.KmDc1
    public void UgSSdblux(SZfC1kKe sZfC1kKe) {
        this.ezDzCv6.setSystemGestureInsets(sZfC1kKe.ul9uLJUM());
    }

    @Override // defpackage.KmDc1
    public void l844Z(SZfC1kKe sZfC1kKe) {
        this.ezDzCv6.setStableInsets(sZfC1kKe.ul9uLJUM());
    }

    @Override // defpackage.KmDc1
    public void pCMOplmOO(SZfC1kKe sZfC1kKe) {
        this.ezDzCv6.setTappableElementInsets(sZfC1kKe.ul9uLJUM());
    }

    @Override // defpackage.KmDc1
    public void ul9uLJUM(SZfC1kKe sZfC1kKe) {
        this.ezDzCv6.setMandatorySystemGestureInsets(sZfC1kKe.ul9uLJUM());
    }

    @Override // defpackage.KmDc1
    public UI_E9psu whjgU() {
        WindowInsets build;
        f6rOkeW();
        build = this.ezDzCv6.build();
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(build, null);
        ezDzCv6.f6rOkeW.qLct9R1Ik(this.whjgU);
        return ezDzCv6;
    }

    public URTN6() {
        this.ezDzCv6 = MediaCodec_glQZ3n.ETXmI();
    }
}
