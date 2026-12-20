package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class Graphics_w9P52YLss implements lsxuA6Zu {
    public static final AtomicBoolean YjE2wtb2 = new AtomicBoolean(true);
    public int AAWjF6fH;
    public long ADIKda;
    public float ETXmI;
    public Matrix HFMOOd6dn;
    public float K9OlLG;
    public float LjzdkTaiR;
    public float LyrUgTu;
    public float O6GpiiET;
    public int QVd7WzeM;
    public Paint UgSSdblux;
    public float VqSO4Lt;
    public boolean efpUr;
    public final IPZeZUvD1 ezDzCv6;
    public float kYyJL6z;
    public long l844Z;
    public boolean nccOKIk2y;
    public boolean pCMOplmOO;
    public float qLct9R1Ik;
    public long rGxYDgGQl;
    public long rj2oTU;
    public boolean u7AVZt5;
    public final RenderNode ul9uLJUM;
    public float v1apS;
    public bFhA4kuw wG8XtF;
    public float wZgCypW;
    public final dJ5cJ whjgU;
    public boolean yzolvGg;

    public Graphics_w9P52YLss(Graphics_x1Yof7A x1yof7a, dJ5cJ dj5cj, IPZeZUvD1 iPZeZUvD1) {
        this.whjgU = dj5cj;
        this.ezDzCv6 = iPZeZUvD1;
        RenderNode create = RenderNode.create("Compose", x1yof7a);
        this.ul9uLJUM = create;
        this.l844Z = 0L;
        this.ADIKda = 0L;
        if (YjE2wtb2.getAndSet(false)) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                dlOQnN.ezDzCv6(create, dlOQnN.f6rOkeW(create));
                dlOQnN.ul9uLJUM(create, dlOQnN.whjgU(create));
            }
            CqRbm.f6rOkeW(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        udFZ2CUi(0);
        this.AAWjF6fH = 0;
        this.QVd7WzeM = 3;
        this.ETXmI = 1.0f;
        this.LyrUgTu = 1.0f;
        this.wZgCypW = 1.0f;
        long j = FLGa5.whjgU;
        this.rj2oTU = j;
        this.rGxYDgGQl = j;
        this.kYyJL6z = 8.0f;
    }

    @Override // defpackage.lsxuA6Zu
    public final bFhA4kuw AAWjF6fH() {
        return this.wG8XtF;
    }

    @Override // defpackage.lsxuA6Zu
    public final void ADIKda(float f) {
        this.qLct9R1Ik = f;
        this.ul9uLJUM.setElevation(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final void BeCsUfuE(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.rGxYDgGQl = j;
            dlOQnN.ul9uLJUM(this.ul9uLJUM, Timeline_an1.nRQYckxJL(j));
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final float DeqBrqJkz() {
        return this.qLct9R1Ik;
    }

    @Override // defpackage.lsxuA6Zu
    public final void ETXmI(float f) {
        this.VqSO4Lt = f;
        this.ul9uLJUM.setTranslationY(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final float HFMOOd6dn() {
        return this.wZgCypW;
    }

    @Override // defpackage.lsxuA6Zu
    public final void HyZdy(float f) {
        this.kYyJL6z = f;
        this.ul9uLJUM.setCameraDistance(-f);
    }

    @Override // defpackage.lsxuA6Zu
    public final void IexGxNR(float f) {
        this.K9OlLG = f;
        this.ul9uLJUM.setTranslationX(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final float JDp16() {
        return this.K9OlLG;
    }

    @Override // defpackage.lsxuA6Zu
    public final void K9OlLG(aj7olK aj7olk) {
        Canvas canvas = Graphics_Huh3c.f6rOkeW;
        DisplayListCanvas displayListCanvas = ((Graphics_YU2hfiI) aj7olk).f6rOkeW;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.ul9uLJUM);
    }

    @Override // defpackage.lsxuA6Zu
    public final void LjzdkTaiR(float f) {
        this.ETXmI = f;
        this.ul9uLJUM.setAlpha(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final void LyrUgTu(int i) {
        if (this.QVd7WzeM == i) {
            return;
        }
        this.QVd7WzeM = i;
        Paint paint = this.UgSSdblux;
        if (paint == null) {
            paint = new Paint();
            this.UgSSdblux = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(EffectDef_kg2B870dM.DeqBrqJkz(i)));
        NypfFTf();
    }

    public final void NypfFTf() {
        int i = this.AAWjF6fH;
        if (i != 1 && this.QVd7WzeM == 3) {
            udFZ2CUi(i);
        } else {
            udFZ2CUi(1);
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final void Nz1TwXGk(int i) {
        this.AAWjF6fH = i;
        NypfFTf();
    }

    @Override // defpackage.lsxuA6Zu
    public final void O6GpiiET(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.yzolvGg = true;
            this.ul9uLJUM.setPivotX(((int) (this.l844Z >> 32)) / 2.0f);
            this.ul9uLJUM.setPivotY(((int) (4294967295L & this.l844Z)) / 2.0f);
        } else {
            this.yzolvGg = false;
            this.ul9uLJUM.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.ul9uLJUM.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final void QVd7WzeM(float f) {
        this.LjzdkTaiR = f;
        this.ul9uLJUM.setRotation(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final float UgSSdblux() {
        return this.ETXmI;
    }

    @Override // defpackage.lsxuA6Zu
    public final int VqSO4Lt() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.lsxuA6Zu
    public final float YjE2wtb2() {
        return this.kYyJL6z;
    }

    @Override // defpackage.lsxuA6Zu
    public final void efpUr() {
        NypfFTf();
    }

    @Override // defpackage.lsxuA6Zu
    public final float ezDzCv6() {
        return this.v1apS;
    }

    @Override // defpackage.lsxuA6Zu
    public final float f6rOkeW() {
        return this.LyrUgTu;
    }

    @Override // defpackage.lsxuA6Zu
    public final void j8bBm6Bc(RIs4oPKOG rIs4oPKOG, bf7HG bf7hg, OScF1WZ oScF1WZ, PoseTrack_mJxlXbh mjxlxbh) {
        Canvas start = this.ul9uLJUM.start(Math.max((int) (this.l844Z >> 32), (int) (this.ADIKda >> 32)), Math.max((int) (this.l844Z & 4294967295L), (int) (this.ADIKda & 4294967295L)));
        try {
            Graphics_YU2hfiI yU2hfiI = this.whjgU.f6rOkeW;
            Canvas canvas = yU2hfiI.f6rOkeW;
            yU2hfiI.f6rOkeW = start;
            IPZeZUvD1 iPZeZUvD1 = this.ezDzCv6;
            UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
            long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(this.l844Z);
            RIs4oPKOG O6GpiiET = un0Var.O6GpiiET();
            bf7HG LjzdkTaiR = un0Var.LjzdkTaiR();
            aj7olK rGxYDgGQl = un0Var.rGxYDgGQl();
            long kYyJL6z = un0Var.kYyJL6z();
            OScF1WZ oScF1WZ2 = (OScF1WZ) un0Var.QVd7WzeM;
            un0Var.wDcZsq(rIs4oPKOG);
            un0Var.JDp16(bf7hg);
            un0Var.YjE2wtb2(yU2hfiI);
            un0Var.rDKpR1(w1oFEcp8);
            un0Var.QVd7WzeM = oScF1WZ;
            yU2hfiI.HFMOOd6dn();
            try {
                mjxlxbh.invoke(iPZeZUvD1);
                yU2hfiI.VqSO4Lt();
                un0Var.wDcZsq(O6GpiiET);
                un0Var.JDp16(LjzdkTaiR);
                un0Var.YjE2wtb2(rGxYDgGQl);
                un0Var.rDKpR1(kYyJL6z);
                un0Var.QVd7WzeM = oScF1WZ2;
                yU2hfiI.f6rOkeW = canvas;
            } catch (Throwable th) {
                yU2hfiI.VqSO4Lt();
                UI_un0 un0Var2 = iPZeZUvD1.AAWjF6fH;
                un0Var2.wDcZsq(O6GpiiET);
                un0Var2.JDp16(LjzdkTaiR);
                un0Var2.YjE2wtb2(rGxYDgGQl);
                un0Var2.rDKpR1(kYyJL6z);
                un0Var2.QVd7WzeM = oScF1WZ2;
                throw th;
            }
        } finally {
            this.ul9uLJUM.end(start);
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final Matrix jFnKp() {
        Matrix matrix = this.HFMOOd6dn;
        if (matrix == null) {
            matrix = new Matrix();
            this.HFMOOd6dn = matrix;
        }
        this.ul9uLJUM.getMatrix(matrix);
        return matrix;
    }

    @Override // defpackage.lsxuA6Zu
    public final float kYyJL6z() {
        return this.VqSO4Lt;
    }

    @Override // defpackage.lsxuA6Zu
    public final float l844Z() {
        return this.O6GpiiET;
    }

    @Override // defpackage.lsxuA6Zu
    public final void lfEweIeJ(boolean Ads_z) {
        this.u7AVZt5 = Ads_z;
        whjgU();
    }

    @Override // defpackage.lsxuA6Zu
    public final void nccOKIk2y(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.rj2oTU = j;
            dlOQnN.ezDzCv6(this.ul9uLJUM, Timeline_an1.nRQYckxJL(j));
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final void nxY6Wnl(float f) {
        this.O6GpiiET = f;
        this.ul9uLJUM.setRotationX(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final void pCMOplmOO(float f) {
        this.v1apS = f;
        this.ul9uLJUM.setRotationY(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final pI9VjHN qLct9R1Ik() {
        return null;
    }

    @Override // defpackage.lsxuA6Zu
    public final void rDKpR1(bFhA4kuw bfha4kuw) {
        this.wG8XtF = bfha4kuw;
    }

    @Override // defpackage.lsxuA6Zu
    public final boolean rGxYDgGQl() {
        return this.ul9uLJUM.isValid();
    }

    @Override // defpackage.lsxuA6Zu
    public final void rj2oTU(float f) {
        this.wZgCypW = f;
        this.ul9uLJUM.setScaleY(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final long u7AVZt5() {
        return this.rGxYDgGQl;
    }

    public final void udFZ2CUi(int i) {
        RenderNode renderNode = this.ul9uLJUM;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.UgSSdblux);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.UgSSdblux);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.UgSSdblux);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final float ul9uLJUM() {
        return this.LjzdkTaiR;
    }

    @Override // defpackage.lsxuA6Zu
    public final long v1apS() {
        return this.rj2oTU;
    }

    @Override // defpackage.lsxuA6Zu
    public final int vnhhF08tq() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.lsxuA6Zu
    public final void wDcZsq(long j, int i, int i2) {
        int i3 = (int) (j >> 32);
        int i4 = (int) (4294967295L & j);
        this.ul9uLJUM.setLeftTopRightBottom(i, i2, i + i3, i2 + i4);
        if (YycEtMW9G.f6rOkeW(this.l844Z, j)) {
            return;
        }
        if (this.yzolvGg) {
            this.ul9uLJUM.setPivotX(i3 / 2.0f);
            this.ul9uLJUM.setPivotY(i4 / 2.0f);
        }
        this.l844Z = j;
    }

    @Override // defpackage.lsxuA6Zu
    public final void wG8XtF(float f) {
        this.LyrUgTu = f;
        this.ul9uLJUM.setScaleX(f);
    }

    @Override // defpackage.lsxuA6Zu
    public final void wZgCypW() {
        CqRbm.f6rOkeW(this.ul9uLJUM);
    }

    public final void whjgU() {
        boolean Ads_z = this.u7AVZt5;
        boolean z2 = false;
        boolean z3 = Ads_z && !this.pCMOplmOO;
        if (Ads_z && this.pCMOplmOO) {
            z2 = true;
        }
        if (z3 != this.nccOKIk2y) {
            this.nccOKIk2y = z3;
            this.ul9uLJUM.setClipToBounds(z3);
        }
        if (z2 != this.efpUr) {
            this.efpUr = z2;
            this.ul9uLJUM.setClipToOutline(z2);
        }
    }

    @Override // defpackage.lsxuA6Zu
    public final void yzolvGg(Outline outline, long j) {
        this.ADIKda = j;
        this.ul9uLJUM.setOutline(outline);
        this.pCMOplmOO = outline != null;
        whjgU();
    }
}
