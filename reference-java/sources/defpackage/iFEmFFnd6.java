package defpackage;

import android.view.KeyEvent;
import java.util.List;

/* loaded from: classes.dex */
public class iFEmFFnd6 extends PoseTrack_uuDgVx {
    public NwW454 w1oFEcp8;

    @Override // defpackage.PoseTrack_uuDgVx
    public final void Dvw0y(KeyEvent keyEvent) {
        this.JDp16.f6rOkeW();
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final PoseTrack_QktTpJUK VyNX2() {
        return null;
    }

    @Override // defpackage.PoseTrack_uuDgVx
    public final boolean eV98xC0(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.PoseTrack_uuDgVx, defpackage.S75vzb
    public final void efpUr(X2nRp x2nRp, gLc475y7 glc475y7, long j) {
        super.efpUr(x2nRp, glc475y7, j);
        Skjdi skjdi = null;
        int i = 0;
        if (glc475y7 != gLc475y7.AAWjF6fH) {
            if (glc475y7 != gLc475y7.QVd7WzeM || this.w1oFEcp8 == null) {
                return;
            }
            List list = x2nRp.f6rOkeW;
            int size = list.size();
            while (i < size) {
                NwW454 nwW454 = (NwW454) list.get(i);
                if (nwW454.whjgU() && nwW454 != this.w1oFEcp8) {
                    this.w1oFEcp8 = null;
                    i7GiwZz();
                    return;
                }
                i++;
            }
            return;
        }
        NwW454 nwW4542 = this.w1oFEcp8;
        int i2 = 1;
        if (nwW4542 == null) {
            if (PvRAL9.l844Z(x2nRp, true)) {
                NwW454 nwW4543 = (NwW454) x2nRp.f6rOkeW.get(0);
                nwW4543.f6rOkeW();
                this.w1oFEcp8 = nwW4543;
                if (this.wDcZsq) {
                    long j2 = nwW4543.ezDzCv6;
                    fz3a4 fz3a4Var = this.u7AVZt5;
                    if (fz3a4Var != null) {
                        Vn6PGL vn6PGL = new Vn6PGL(j2);
                        if (eqTAAq9U7()) {
                            this.vnhhF08tq = EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new WorkMgr_AkL4EL2G4(fz3a4Var, vn6PGL, this, skjdi, 0), 3);
                            return;
                        } else {
                            this.IexGxNR = vn6PGL;
                            EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new TTrd5D(fz3a4Var, vn6PGL, null), 3);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        List list2 = x2nRp.f6rOkeW;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (!EffectDef_AzTh91e.LyrUgTu((NwW454) list2.get(i3))) {
                long rhcemTaC = EffectDef_ts0.tGbU5au(this).rDKpR1.rhcemTaC(((KDFtU) GLRender_Nah0nt.u7AVZt5(this, RyRPy.rj2oTU)).ul9uLJUM());
                float max = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (rhcemTaC >> 32)) - ((int) (j >> 32))) / 2.0f;
                float max2 = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (rhcemTaC & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
                long floatToRawIntBits = (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
                int size3 = list2.size();
                while (i < size3) {
                    NwW454 nwW4544 = (NwW454) list2.get(i);
                    if (nwW4544.whjgU() || EffectDef_AzTh91e.BeCsUfuE(nwW4544, j, floatToRawIntBits)) {
                        this.w1oFEcp8 = null;
                        i7GiwZz();
                        return;
                    }
                    i++;
                }
                return;
            }
        }
        ((NwW454) list2.get(0)).f6rOkeW();
        if (this.wDcZsq) {
            long j3 = nwW4542.ezDzCv6;
            fz3a4 fz3a4Var2 = this.u7AVZt5;
            if (fz3a4Var2 != null) {
                gmEdy1 gmedy1 = this.vnhhF08tq;
                if (gmedy1 == null || !gmedy1.whjgU()) {
                    Vn6PGL vn6PGL2 = this.IexGxNR;
                    if (vn6PGL2 != null) {
                        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new TTrd5D(vn6PGL2, fz3a4Var2, skjdi, i2), 3);
                    }
                } else {
                    EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new g2uLu(this, j3, fz3a4Var2, (Skjdi) null, 1), 3);
                }
                this.IexGxNR = null;
            }
            this.JDp16.f6rOkeW();
        }
        this.w1oFEcp8 = null;
    }

    @Override // defpackage.PoseTrack_uuDgVx, defpackage.S75vzb
    public final void jFnKp() {
        super.jFnKp();
        if (this.w1oFEcp8 != null) {
            this.w1oFEcp8 = null;
            i7GiwZz();
        }
    }
}
