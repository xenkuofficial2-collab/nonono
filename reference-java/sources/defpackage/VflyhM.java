package defpackage;

/* loaded from: classes.dex */
public final class VflyhM {
    public final bf7HG ezDzCv6;
    public final Cx6aSDZpW f6rOkeW;
    public final GLRender_lv1 ul9uLJUM = new GLRender_lv1(25, (byte) 0);
    public final RIs4oPKOG whjgU;

    public VflyhM(Cx6aSDZpW cx6aSDZpW, RIs4oPKOG rIs4oPKOG, bf7HG bf7hg) {
        this.f6rOkeW = cx6aSDZpW;
        this.whjgU = rIs4oPKOG;
        this.ezDzCv6 = bf7hg;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static QM13DLl5f f6rOkeW(VflyhM vflyhM, String str, k9aSAXlAz k9asaxlaz, long j, int i) {
        QM13DLl5f qM13DLl5f;
        QM13DLl5f qM13DLl5f2;
        int i2 = (i & 4) != 0 ? 1 : 2;
        boolean Ads_z = (i & 8) != 0;
        int i3 = Integer.MAX_VALUE;
        int i4 = (i & 16) != 0 ? Integer.MAX_VALUE : 1;
        long whjgU = (i & 32) != 0 ? WbezOwy.whjgU(0, 0, 0, 15) : j;
        bf7HG bf7hg = vflyhM.ezDzCv6;
        RIs4oPKOG rIs4oPKOG = vflyhM.whjgU;
        Cx6aSDZpW cx6aSDZpW = vflyhM.f6rOkeW;
        vflyhM.getClass();
        Zmx3Uz2p zmx3Uz2p = new Zmx3Uz2p(str);
        GLRender_lv1 lv1Var = vflyhM.ul9uLJUM;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        z3U0iR z3u0ir = new z3U0iR(zmx3Uz2p, k9asaxlaz, isrlw8zyg, i4, Ads_z, i2, rIs4oPKOG, bf7hg, cx6aSDZpW, whjgU);
        if (lv1Var != null) {
            wbt7JoZ wbt7joz = new wbt7JoZ(z3u0ir);
            aTQs3 atqs3 = (aTQs3) lv1Var.AAWjF6fH;
            if (atqs3 != null) {
                qM13DLl5f2 = (QM13DLl5f) atqs3.f6rOkeW(wbt7joz);
            } else if (EffectDef_kpF3wsvz.efpUr((wbt7JoZ) lv1Var.QVd7WzeM, wbt7joz)) {
                qM13DLl5f2 = (QM13DLl5f) lv1Var.ETXmI;
            }
            if (qM13DLl5f2 != null && !qM13DLl5f2.whjgU.f6rOkeW.ezDzCv6()) {
                qM13DLl5f = qM13DLl5f2;
                if (qM13DLl5f == null) {
                    return new QM13DLl5f(z3u0ir, qM13DLl5f.whjgU, WbezOwy.ul9uLJUM(whjgU, (((int) Math.ceil(r0.l844Z)) & 4294967295L) | (((int) Math.ceil(r0.ul9uLJUM)) << 32)));
                }
                Graphics_VfGLH9F vfGLH9F = new Graphics_VfGLH9F(zmx3Uz2p, PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz, bf7hg), isrlw8zyg, rIs4oPKOG, cx6aSDZpW);
                int AAWjF6fH = uj7tU9.AAWjF6fH(whjgU);
                if ((Ads_z || i2 == 2) && uj7tU9.ul9uLJUM(whjgU)) {
                    i3 = uj7tU9.pCMOplmOO(whjgU);
                }
                int i5 = i3;
                int i6 = (Ads_z || i2 != 2) ? i4 : 1;
                if (AAWjF6fH != i5) {
                    i5 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(vfGLH9F.HFMOOd6dn()), AAWjF6fH, i5);
                }
                QM13DLl5f qM13DLl5f3 = new QM13DLl5f(z3u0ir, new k7lr2I(vfGLH9F, EffectDef_t4.ADIKda(0, i5, 0, uj7tU9.HFMOOd6dn(whjgU)), i6, i2), WbezOwy.ul9uLJUM(whjgU, (((int) Math.ceil(r2.ul9uLJUM)) << 32) | (((int) Math.ceil(r2.l844Z)) & 4294967295L)));
                if (lv1Var != null) {
                    aTQs3 atqs32 = (aTQs3) lv1Var.AAWjF6fH;
                    if (atqs32 != null) {
                        atqs32.whjgU(new wbt7JoZ(z3u0ir), qM13DLl5f3);
                        return qM13DLl5f3;
                    }
                    lv1Var.QVd7WzeM = new wbt7JoZ(z3u0ir);
                    lv1Var.ETXmI = qM13DLl5f3;
                }
                return qM13DLl5f3;
            }
        }
        qM13DLl5f = null;
        if (qM13DLl5f == null) {
        }
    }
}
