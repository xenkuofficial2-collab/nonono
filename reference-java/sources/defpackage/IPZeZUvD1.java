package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import java.util.List;

/* loaded from: classes.dex */
public final class IPZeZUvD1 implements GH189hEdB {
    public final UI_un0 AAWjF6fH;
    public final pUn1Sv9b ADIKda;
    public Graphics_o35Jb ETXmI;
    public Graphics_o35Jb QVd7WzeM;

    public IPZeZUvD1() {
        DCw78 dCw78 = EffectDef_q6Jrxn.whjgU;
        pUn1Sv9b pun1sv9b = new pUn1Sv9b();
        pun1sv9b.f6rOkeW = dCw78;
        pun1sv9b.whjgU = bf7HG.ADIKda;
        pun1sv9b.ezDzCv6 = yVZKcZSl5.f6rOkeW;
        pun1sv9b.ul9uLJUM = 0L;
        this.ADIKda = pun1sv9b;
        this.AAWjF6fH = new UI_un0(this);
    }

    public static Graphics_o35Jb ul9uLJUM(IPZeZUvD1 iPZeZUvD1, long j, float f, int i, Graphics_mwICN mwicn, float f2) {
        Graphics_o35Jb o35jb = iPZeZUvD1.ETXmI;
        if (o35jb == null) {
            o35jb = EffectDef_IbZHUkiv.LyrUgTu();
            o35jb.YjE2wtb2(1);
            iPZeZUvD1.ETXmI = o35jb;
        }
        Paint paint = (Paint) o35jb.QVd7WzeM;
        if (f2 != 1.0f) {
            j = FLGa5.ezDzCv6(j, FLGa5.l844Z(j) * f2);
        }
        if (!FLGa5.ul9uLJUM(Timeline_an1.whjgU(paint.getColor()), j)) {
            o35jb.O6GpiiET(j);
        }
        if (((Shader) o35jb.ETXmI) != null) {
            o35jb.u7AVZt5(null);
        }
        if (!EffectDef_kpF3wsvz.efpUr((pI9VjHN) o35jb.yzolvGg, null)) {
            o35jb.v1apS(null);
        }
        if (o35jb.AAWjF6fH != 3) {
            o35jb.rGxYDgGQl(3);
        }
        if (paint.getStrokeWidth() != f) {
            o35jb.wG8XtF(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (o35jb.K9OlLG() != i) {
            o35jb.nccOKIk2y(i);
        }
        if (o35jb.VqSO4Lt() != 0) {
            o35jb.efpUr(0);
        }
        if (!EffectDef_kpF3wsvz.efpUr((Graphics_mwICN) o35jb.LyrUgTu, mwicn)) {
            o35jb.kYyJL6z(mwicn);
        }
        if (paint.isFilterBitmap()) {
            return o35jb;
        }
        o35jb.LjzdkTaiR(1);
        return o35jb;
    }

    public static Graphics_o35Jb whjgU(IPZeZUvD1 iPZeZUvD1, long j, AE05qdu aE05qdu, float f, int i) {
        Graphics_o35Jb UgSSdblux = iPZeZUvD1.UgSSdblux(aE05qdu);
        Paint paint = (Paint) UgSSdblux.QVd7WzeM;
        if (f != 1.0f) {
            j = FLGa5.ezDzCv6(j, FLGa5.l844Z(j) * f);
        }
        if (!FLGa5.ul9uLJUM(Timeline_an1.whjgU(paint.getColor()), j)) {
            UgSSdblux.O6GpiiET(j);
        }
        if (((Shader) UgSSdblux.ETXmI) != null) {
            UgSSdblux.u7AVZt5(null);
        }
        if (!EffectDef_kpF3wsvz.efpUr((pI9VjHN) UgSSdblux.yzolvGg, null)) {
            UgSSdblux.v1apS(null);
        }
        if (UgSSdblux.AAWjF6fH != i) {
            UgSSdblux.rGxYDgGQl(i);
        }
        if (paint.isFilterBitmap()) {
            return UgSSdblux;
        }
        UgSSdblux.LjzdkTaiR(1);
        return UgSSdblux;
    }

    @Override // defpackage.GH189hEdB
    public final void AAWjF6fH(long j, long j2, long j3, float f, int i, Graphics_mwICN mwicn, float f2) {
        this.ADIKda.ezDzCv6.ADIKda(j2, j3, ul9uLJUM(this, j, f, i, mwicn, f2));
    }

    @Override // defpackage.GH189hEdB
    public final void HFMOOd6dn(OEaAD oEaAD, GzURhGOF gzURhGOF, float f, AE05qdu aE05qdu, int i) {
        this.ADIKda.ezDzCv6.O6GpiiET(oEaAD, ezDzCv6(gzURhGOF, aE05qdu, f, null, i, 1));
    }

    @Override // defpackage.GH189hEdB
    public final void JDp16(CXmlrGfgV cXmlrGfgV, float f, long j) {
        this.ADIKda.ezDzCv6.l844Z(f, j, ezDzCv6(cXmlrGfgV, ytMFren3v.f6rOkeW, 1.0f, null, 3, 1));
    }

    @Override // defpackage.GH189hEdB
    public final void Je7HgT(Graphics_d1CbL d1cbl, long j, long j2, long j3, long j4, float f, pI9VjHN pi9vjhn, int i) {
        this.ADIKda.ezDzCv6.QVd7WzeM(d1cbl, j, j2, j3, j4, ezDzCv6(null, ytMFren3v.f6rOkeW, f, pi9vjhn, 3, i));
    }

    @Override // defpackage.GH189hEdB
    public final void Jtx7w0m(GzURhGOF gzURhGOF, long j, long j2, float f, AE05qdu aE05qdu) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.ADIKda.ezDzCv6.qLct9R1Ik(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i2), ezDzCv6(gzURhGOF, aE05qdu, f, null, 3, 1));
    }

    @Override // defpackage.GH189hEdB
    public final void LyrUgTu(long j, float f, long j2, float f2, AE05qdu aE05qdu) {
        this.ADIKda.ezDzCv6.l844Z(f, j2, whjgU(this, j, aE05qdu, f2, 3));
    }

    @Override // defpackage.GH189hEdB
    public final void M2b6zB(GzURhGOF gzURhGOF, long j, long j2, long j3, float f, AE05qdu aE05qdu) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.ADIKda.ezDzCv6.yzolvGg(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), ezDzCv6(gzURhGOF, aE05qdu, f, null, 3, 1));
    }

    @Override // defpackage.GH189hEdB
    public final void OR3ZV9Ue(GzURhGOF gzURhGOF, long j, long j2, float f, float f2) {
        aj7olK aj7olk = this.ADIKda.ezDzCv6;
        Graphics_o35Jb o35jb = this.ETXmI;
        if (o35jb == null) {
            o35jb = EffectDef_IbZHUkiv.LyrUgTu();
            o35jb.YjE2wtb2(1);
            this.ETXmI = o35jb;
        }
        Paint paint = (Paint) o35jb.QVd7WzeM;
        gzURhGOF.f6rOkeW(f2, l844Z(), o35jb);
        if (!EffectDef_kpF3wsvz.efpUr((pI9VjHN) o35jb.yzolvGg, null)) {
            o35jb.v1apS(null);
        }
        if (o35jb.AAWjF6fH != 3) {
            o35jb.rGxYDgGQl(3);
        }
        if (paint.getStrokeWidth() != f) {
            o35jb.wG8XtF(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (o35jb.K9OlLG() != 0) {
            o35jb.nccOKIk2y(0);
        }
        if (o35jb.VqSO4Lt() != 0) {
            o35jb.efpUr(0);
        }
        if (!EffectDef_kpF3wsvz.efpUr((Graphics_mwICN) o35jb.LyrUgTu, null)) {
            o35jb.kYyJL6z(null);
        }
        if (!paint.isFilterBitmap()) {
            o35jb.LjzdkTaiR(1);
        }
        aj7olk.ADIKda(j, j2, o35jb);
    }

    @Override // defpackage.GH189hEdB
    public final void QVd7WzeM(long j, float f, float f2, long j2, long j3, rt0wCs rt0wcs) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.ADIKda.ezDzCv6.LyrUgTu(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, whjgU(this, j, rt0wcs, 1.0f, 3));
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        return this.ADIKda.f6rOkeW.QsFrG();
    }

    public final Graphics_o35Jb UgSSdblux(AE05qdu aE05qdu) {
        if (EffectDef_kpF3wsvz.efpUr(aE05qdu, ytMFren3v.f6rOkeW)) {
            Graphics_o35Jb o35jb = this.QVd7WzeM;
            if (o35jb != null) {
                return o35jb;
            }
            Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
            LyrUgTu.YjE2wtb2(0);
            this.QVd7WzeM = LyrUgTu;
            return LyrUgTu;
        }
        if (!(aE05qdu instanceof rt0wCs)) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        Graphics_o35Jb o35jb2 = this.ETXmI;
        if (o35jb2 == null) {
            o35jb2 = EffectDef_IbZHUkiv.LyrUgTu();
            o35jb2.YjE2wtb2(1);
            this.ETXmI = o35jb2;
        }
        Paint paint = (Paint) o35jb2.QVd7WzeM;
        float strokeWidth = paint.getStrokeWidth();
        rt0wCs rt0wcs = (rt0wCs) aE05qdu;
        Graphics_mwICN mwicn = rt0wcs.l844Z;
        float f = rt0wcs.f6rOkeW;
        if (strokeWidth != f) {
            o35jb2.wG8XtF(f);
        }
        int K9OlLG = o35jb2.K9OlLG();
        int i = rt0wcs.ezDzCv6;
        if (K9OlLG != i) {
            o35jb2.nccOKIk2y(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = rt0wcs.whjgU;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int VqSO4Lt = o35jb2.VqSO4Lt();
        int i2 = rt0wcs.ul9uLJUM;
        if (VqSO4Lt != i2) {
            o35jb2.efpUr(i2);
        }
        if (!EffectDef_kpF3wsvz.efpUr((Graphics_mwICN) o35jb2.LyrUgTu, mwicn)) {
            o35jb2.kYyJL6z(mwicn);
        }
        return o35jb2;
    }

    @Override // defpackage.GH189hEdB
    public final void ZcicS(List list, long j, float f, float f2) {
        this.ADIKda.ezDzCv6.f6rOkeW(list, ul9uLJUM(this, j, f, 1, null, f2));
    }

    public final Graphics_o35Jb ezDzCv6(GzURhGOF gzURhGOF, AE05qdu aE05qdu, float f, pI9VjHN pi9vjhn, int i, int i2) {
        Graphics_o35Jb UgSSdblux = UgSSdblux(aE05qdu);
        Paint paint = (Paint) UgSSdblux.QVd7WzeM;
        if (gzURhGOF != null) {
            gzURhGOF.f6rOkeW(f, l844Z(), UgSSdblux);
        } else {
            if (((Shader) UgSSdblux.ETXmI) != null) {
                UgSSdblux.u7AVZt5(null);
            }
            long whjgU = Timeline_an1.whjgU(paint.getColor());
            long j = FLGa5.whjgU;
            if (!FLGa5.ul9uLJUM(whjgU, j)) {
                UgSSdblux.O6GpiiET(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                UgSSdblux.rj2oTU(f);
            }
        }
        if (!EffectDef_kpF3wsvz.efpUr((pI9VjHN) UgSSdblux.yzolvGg, pi9vjhn)) {
            UgSSdblux.v1apS(pi9vjhn);
        }
        if (UgSSdblux.AAWjF6fH != i) {
            UgSSdblux.rGxYDgGQl(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return UgSSdblux;
        }
        UgSSdblux.LjzdkTaiR(i2);
        return UgSSdblux;
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        return this.ADIKda.f6rOkeW.f6rOkeW();
    }

    @Override // defpackage.GH189hEdB
    public final bf7HG getLayoutDirection() {
        return this.ADIKda.whjgU;
    }

    @Override // defpackage.GH189hEdB
    public final void hRCPsn(Graphics_d1CbL d1cbl, pI9VjHN pi9vjhn) {
        this.ADIKda.ezDzCv6.UgSSdblux(d1cbl, ezDzCv6(null, ytMFren3v.f6rOkeW, 1.0f, pi9vjhn, 3, 1));
    }

    @Override // defpackage.GH189hEdB
    public final void kYyJL6z(long j, long j2, long j3, float f, AE05qdu aE05qdu, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.ADIKda.ezDzCv6.qLct9R1Ik(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), whjgU(this, j, aE05qdu, f, i));
    }

    @Override // defpackage.GH189hEdB
    public final UI_un0 krCyMP() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.GH189hEdB
    public final void nATouEU(long j, long j2, long j3, long j4, AE05qdu aE05qdu, float f) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.ADIKda.ezDzCv6.yzolvGg(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), whjgU(this, j, aE05qdu, f, 3));
    }

    @Override // defpackage.GH189hEdB
    public final void yzolvGg(OEaAD oEaAD, long j, float f, AE05qdu aE05qdu, int i) {
        this.ADIKda.ezDzCv6.O6GpiiET(oEaAD, whjgU(this, j, aE05qdu, f, i));
    }
}
