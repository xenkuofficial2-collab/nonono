package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* loaded from: classes.dex */
public final class Graphics_mMuyMf9U extends View {
    public static final UI_wSQhcSuWV rj2oTU = new UI_wSQhcSuWV(3);
    public final dJ5cJ AAWjF6fH;
    public final UI_kamS3oD ADIKda;
    public boolean ETXmI;
    public bf7HG K9OlLG;
    public boolean LyrUgTu;
    public final IPZeZUvD1 QVd7WzeM;
    public dLG4I VqSO4Lt;
    public OScF1WZ qLct9R1Ik;
    public RIs4oPKOG wZgCypW;
    public Outline yzolvGg;

    public Graphics_mMuyMf9U(UI_kamS3oD kams3od, dJ5cJ dj5cj, IPZeZUvD1 iPZeZUvD1) {
        super(kams3od.getContext());
        this.ADIKda = kams3od;
        this.AAWjF6fH = dj5cj;
        this.QVd7WzeM = iPZeZUvD1;
        setOutlineProvider(rj2oTU);
        this.LyrUgTu = true;
        this.wZgCypW = EffectDef_q6Jrxn.whjgU;
        this.K9OlLG = bf7HG.ADIKda;
        lsxuA6Zu.f6rOkeW.getClass();
        this.VqSO4Lt = UI_dYqxin.yzolvGg;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dJ5cJ dj5cj = this.AAWjF6fH;
        Graphics_YU2hfiI yU2hfiI = dj5cj.f6rOkeW;
        Canvas canvas2 = yU2hfiI.f6rOkeW;
        yU2hfiI.f6rOkeW = canvas;
        RIs4oPKOG rIs4oPKOG = this.wZgCypW;
        bf7HG bf7hg = this.K9OlLG;
        float width = getWidth();
        float height = getHeight();
        long floatToRawIntBits = (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        OScF1WZ oScF1WZ = this.qLct9R1Ik;
        dLG4I dlg4i = this.VqSO4Lt;
        IPZeZUvD1 iPZeZUvD1 = this.QVd7WzeM;
        RIs4oPKOG O6GpiiET = iPZeZUvD1.krCyMP().O6GpiiET();
        bf7HG LjzdkTaiR = iPZeZUvD1.krCyMP().LjzdkTaiR();
        aj7olK rGxYDgGQl = iPZeZUvD1.krCyMP().rGxYDgGQl();
        long kYyJL6z = iPZeZUvD1.krCyMP().kYyJL6z();
        OScF1WZ oScF1WZ2 = (OScF1WZ) iPZeZUvD1.krCyMP().QVd7WzeM;
        UI_un0 krCyMP = iPZeZUvD1.krCyMP();
        krCyMP.wDcZsq(rIs4oPKOG);
        krCyMP.JDp16(bf7hg);
        krCyMP.YjE2wtb2(yU2hfiI);
        krCyMP.rDKpR1(floatToRawIntBits);
        krCyMP.QVd7WzeM = oScF1WZ;
        yU2hfiI.HFMOOd6dn();
        try {
            dlg4i.invoke(iPZeZUvD1);
            yU2hfiI.VqSO4Lt();
            UI_un0 krCyMP2 = iPZeZUvD1.krCyMP();
            krCyMP2.wDcZsq(O6GpiiET);
            krCyMP2.JDp16(LjzdkTaiR);
            krCyMP2.YjE2wtb2(rGxYDgGQl);
            krCyMP2.rDKpR1(kYyJL6z);
            krCyMP2.QVd7WzeM = oScF1WZ2;
            dj5cj.f6rOkeW.f6rOkeW = canvas2;
            this.ETXmI = false;
        } catch (Throwable th) {
            yU2hfiI.VqSO4Lt();
            UI_un0 krCyMP3 = iPZeZUvD1.krCyMP();
            krCyMP3.wDcZsq(O6GpiiET);
            krCyMP3.JDp16(LjzdkTaiR);
            krCyMP3.YjE2wtb2(rGxYDgGQl);
            krCyMP3.rDKpR1(kYyJL6z);
            krCyMP3.QVd7WzeM = oScF1WZ2;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.LyrUgTu;
    }

    public final dJ5cJ getCanvasHolder() {
        return this.AAWjF6fH;
    }

    public final View getOwnerView() {
        return this.ADIKda;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.LyrUgTu;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.ETXmI) {
            return;
        }
        this.ETXmI = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean Ads_z) {
        if (this.LyrUgTu != Ads_z) {
            this.LyrUgTu = Ads_z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean Ads_z) {
        this.ETXmI = Ads_z;
    }
}
