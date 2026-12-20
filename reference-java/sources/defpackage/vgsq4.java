package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class vgsq4 extends WPeoRG implements PncqM, vGZr0, p2qBjXAnJ {
    public EffectDef_ZbzY8 JDp16;
    public long LjzdkTaiR;
    public EffectDef_ZbzY8 YjE2wtb2;
    public long efpUr;
    public GzURhGOF kYyJL6z;
    public QSmcwHoKz nccOKIk2y;
    public float u7AVZt5;
    public QSmcwHoKz wDcZsq;
    public bf7HG wG8XtF;

    @Override // defpackage.p2qBjXAnJ
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        this.efpUr = 9205357640488583168L;
        this.wG8XtF = null;
        this.YjE2wtb2 = null;
        this.wDcZsq = null;
        EffectDef_ZbzY8.O6GpiiET(this);
    }

    @Override // defpackage.p2qBjXAnJ
    public final void YjE2wtb2(ve0l8Zy8R ve0l8zy8r) {
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        EffectDef_ZbzY8 zbzY8;
        GzURhGOF gzURhGOF;
        float f;
        OEaAD oEaAD;
        T77YT68 t77yt682;
        IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
        if (this.nccOKIk2y == EffectDef_vg0.l844Z) {
            if (!FLGa5.ul9uLJUM(this.LjzdkTaiR, FLGa5.yzolvGg)) {
                GH189hEdB.IexGxNR(t77yt68, this.LjzdkTaiR, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.VAR);
            }
            GzURhGOF gzURhGOF2 = this.kYyJL6z;
            if (gzURhGOF2 != null) {
                GH189hEdB.KGq6Kc274(t77yt68, gzURhGOF2, 0L, 0L, this.u7AVZt5, null, Token.SWITCH);
            }
        } else {
            if (gGXc3OEx.f6rOkeW(iPZeZUvD1.l844Z(), this.efpUr) && t77yt68.getLayoutDirection() == this.wG8XtF && EffectDef_kpF3wsvz.efpUr(this.wDcZsq, this.nccOKIk2y)) {
                zbzY8 = this.YjE2wtb2;
                zbzY8.getClass();
            } else {
                EffectDef_P7QN3tBz.lfEweIeJ(this, new b70gUx(this, 4, t77yt68));
                zbzY8 = this.JDp16;
                this.JDp16 = null;
            }
            this.YjE2wtb2 = zbzY8;
            this.efpUr = iPZeZUvD1.l844Z();
            this.wG8XtF = t77yt68.getLayoutDirection();
            this.wDcZsq = this.nccOKIk2y;
            zbzY8.getClass();
            if (!FLGa5.ul9uLJUM(this.LjzdkTaiR, FLGa5.yzolvGg)) {
                EffectDef_gFtJR2g0.BeCsUfuE(t77yt68, zbzY8, this.LjzdkTaiR);
            }
            GzURhGOF gzURhGOF3 = this.kYyJL6z;
            if (gzURhGOF3 != null) {
                float f2 = this.u7AVZt5;
                boolean Ads_z = zbzY8 instanceof f0T4Eu;
                ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
                if (Ads_z) {
                    G47j96X g47j96X = ((f0T4Eu) zbzY8).LyrUgTu;
                    float f3 = g47j96X.f6rOkeW;
                    float f4 = g47j96X.whjgU;
                    t77yt68.Jtx7w0m(gzURhGOF3, (4294967295L & Float.floatToRawIntBits(f4)) | (Float.floatToRawIntBits(f3) << 32), EffectDef_gFtJR2g0.tGbU5au(g47j96X), f2, ytmfren3v);
                } else {
                    if (zbzY8 instanceof C1gnnE) {
                        C1gnnE c1gnnE = (C1gnnE) zbzY8;
                        gzURhGOF = gzURhGOF3;
                        oEaAD = c1gnnE.wZgCypW;
                        if (oEaAD != null) {
                            t77yt682 = t77yt68;
                            f = f2;
                        } else {
                            BseKmlQs bseKmlQs = c1gnnE.LyrUgTu;
                            float f5 = bseKmlQs.whjgU;
                            float f6 = bseKmlQs.f6rOkeW;
                            float intBitsToFloat = Float.intBitsToFloat((int) (bseKmlQs.pCMOplmOO >> 32));
                            float UI_f7 = bseKmlQs.ezDzCv6 - f6;
                            float f8 = bseKmlQs.ul9uLJUM - f5;
                            t77yt68.M2b6zB(gzURhGOF, (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(UI_f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), f2, ytmfren3v);
                        }
                    } else {
                        if (!(zbzY8 instanceof esWKYGPM)) {
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                        OEaAD oEaAD2 = ((esWKYGPM) zbzY8).LyrUgTu;
                        gzURhGOF = gzURhGOF3;
                        f = f2;
                        oEaAD = oEaAD2;
                        t77yt682 = t77yt68;
                    }
                    t77yt682.HFMOOd6dn(oEaAD, gzURhGOF, f, ytmfren3v, 3);
                }
            }
        }
        t77yt68.whjgU();
    }
}
