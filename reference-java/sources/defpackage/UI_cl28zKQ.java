package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class UI_cl28zKQ {
    public TYxuuP AAWjF6fH;
    public boolean ADIKda;
    public fcjID4v ETXmI;
    public boolean HFMOOd6dn;
    public G47j96X LyrUgTu;
    public QM13DLl5f QVd7WzeM;
    public boolean UgSSdblux;
    public final PoseTrack_MCyXLp f6rOkeW;
    public boolean l844Z;
    public boolean pCMOplmOO;
    public boolean ul9uLJUM;
    public final MediaCodec_khwFzL whjgU;
    public G47j96X yzolvGg;
    public final Object ezDzCv6 = new Object();
    public final CursorAnchorInfo.Builder wZgCypW = new CursorAnchorInfo.Builder();
    public final float[] K9OlLG = NpRM5k.f6rOkeW();
    public final Matrix VqSO4Lt = new Matrix();

    public UI_cl28zKQ(PoseTrack_MCyXLp mCyXLp, MediaCodec_khwFzL khwfzl) {
        this.f6rOkeW = mCyXLp;
        this.whjgU = khwfzl;
    }

    public final void f6rOkeW() {
        float f;
        float f2;
        int l844Z;
        int l844Z2;
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        MediaCodec_khwFzL khwfzl = this.whjgU;
        InputMethodManager VqSO4Lt = khwfzl.VqSO4Lt();
        View view = (View) khwfzl.AAWjF6fH;
        if (!VqSO4Lt.isActive(view) || this.AAWjF6fH == null || this.ETXmI == null || this.QVd7WzeM == null || this.yzolvGg == null || this.LyrUgTu == null) {
            return;
        }
        float[] fArr = this.K9OlLG;
        NpRM5k.ul9uLJUM(fArr);
        HCC68jVF hCC68jVF = (HCC68jVF) ((RNXFoiq01) this.f6rOkeW.qLct9R1Ik).nccOKIk2y.getValue();
        if (hCC68jVF != null) {
            if (!hCC68jVF.ADIKda()) {
                hCC68jVF = null;
            }
            if (hCC68jVF != null) {
                hCC68jVF.ETXmI(fArr);
            }
        }
        G47j96X g47j96X = this.LyrUgTu;
        g47j96X.getClass();
        float f3 = -g47j96X.f6rOkeW;
        G47j96X g47j96X2 = this.LyrUgTu;
        g47j96X2.getClass();
        NpRM5k.pCMOplmOO(f3, -g47j96X2.whjgU, fArr);
        Matrix matrix = this.VqSO4Lt;
        EffectDef_ZbzY8.rDKpR1(matrix, fArr);
        TYxuuP tYxuuP = this.AAWjF6fH;
        tYxuuP.getClass();
        long j = tYxuuP.whjgU;
        fcjID4v fcjid4v = this.ETXmI;
        fcjid4v.getClass();
        QM13DLl5f qM13DLl5f = this.QVd7WzeM;
        qM13DLl5f.getClass();
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        G47j96X g47j96X3 = this.yzolvGg;
        g47j96X3.getClass();
        float f4 = g47j96X3.ul9uLJUM;
        float f5 = g47j96X3.whjgU;
        G47j96X g47j96X4 = this.LyrUgTu;
        g47j96X4.getClass();
        boolean Ads_z = this.UgSSdblux;
        boolean z2 = this.HFMOOd6dn;
        boolean z3 = this.pCMOplmOO;
        boolean Ads_z4 = this.ADIKda;
        CursorAnchorInfo.Builder builder = this.wZgCypW;
        builder.reset();
        builder.setMatrix(matrix);
        daAp3zg daap3zg = tYxuuP.ezDzCv6;
        int UgSSdblux = daAp3zg.UgSSdblux(j);
        builder.setSelectionRange(UgSSdblux, daAp3zg.l844Z(j));
        fu4co fu4coVar = fu4co.AAWjF6fH;
        if (!Ads_z || UgSSdblux < 0) {
            f = f4;
            f2 = f5;
        } else {
            int rGxYDgGQl = fcjid4v.rGxYDgGQl(UgSSdblux);
            G47j96X ezDzCv6 = qM13DLl5f.ezDzCv6(rGxYDgGQl);
            f = f4;
            f2 = f5;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ezDzCv6.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, (int) (qM13DLl5f.ezDzCv6 >> 32));
            boolean rGxYDgGQl2 = EffectDef_wUzRf.rGxYDgGQl(g47j96X3, j8bBm6Bc, ezDzCv6.whjgU);
            boolean rGxYDgGQl3 = EffectDef_wUzRf.rGxYDgGQl(g47j96X3, j8bBm6Bc, ezDzCv6.ul9uLJUM);
            boolean z5 = qM13DLl5f.f6rOkeW(rGxYDgGQl) == fu4coVar;
            int i = (rGxYDgGQl2 || rGxYDgGQl3) ? 1 : 0;
            if (!rGxYDgGQl2 || !rGxYDgGQl3) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f6 = ezDzCv6.whjgU;
            float UI_f7 = ezDzCv6.ul9uLJUM;
            builder.setInsertionMarkerLocation(j8bBm6Bc, f6, UI_f7, UI_f7, i);
        }
        CursorAnchorInfo.Builder builder2 = builder;
        if (z2) {
            int UgSSdblux2 = daap3zg != null ? daAp3zg.UgSSdblux(daap3zg.f6rOkeW) : -1;
            int l844Z3 = daap3zg != null ? daAp3zg.l844Z(daap3zg.f6rOkeW) : -1;
            if (UgSSdblux2 >= 0 && UgSSdblux2 < l844Z3) {
                builder2.setComposingText(UgSSdblux2, tYxuuP.f6rOkeW.AAWjF6fH.subSequence(UgSSdblux2, l844Z3));
                int rGxYDgGQl4 = fcjid4v.rGxYDgGQl(UgSSdblux2);
                int rGxYDgGQl5 = fcjid4v.rGxYDgGQl(l844Z3);
                float[] fArr2 = new float[(rGxYDgGQl5 - rGxYDgGQl4) * 4];
                k7lr2i.f6rOkeW(PoseTrack_ATPsxy9L.HFMOOd6dn(rGxYDgGQl4, rGxYDgGQl5), fArr2);
                while (UgSSdblux2 < l844Z3) {
                    int rGxYDgGQl6 = fcjid4v.rGxYDgGQl(UgSSdblux2);
                    int i2 = (rGxYDgGQl6 - rGxYDgGQl4) * 4;
                    float f8 = fArr2[i2];
                    CursorAnchorInfo.Builder builder3 = builder2;
                    float Ads_f9 = fArr2[i2 + 1];
                    int i3 = rGxYDgGQl4;
                    float f10 = fArr2[i2 + 2];
                    float f11 = fArr2[i2 + 3];
                    int i4 = l844Z3;
                    int i5 = (g47j96X3.f6rOkeW < f10 ? 1 : 0) & (f8 < g47j96X3.ezDzCv6 ? 1 : 0) & (f2 < f11 ? 1 : 0) & (Ads_f9 < f ? 1 : 0);
                    if (!EffectDef_wUzRf.rGxYDgGQl(g47j96X3, f8, Ads_f9) || !EffectDef_wUzRf.rGxYDgGQl(g47j96X3, f10, f11)) {
                        i5 |= 2;
                    }
                    if (qM13DLl5f.f6rOkeW(rGxYDgGQl6) == fu4coVar) {
                        i5 |= 4;
                    }
                    int i6 = UgSSdblux2;
                    builder3.addCharacterBounds(i6, f8, Ads_f9, f10, f11, i5);
                    builder2 = builder3;
                    UgSSdblux2 = i6 + 1;
                    rGxYDgGQl4 = i3;
                    l844Z3 = i4;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            editorBounds = UBymM.LyrUgTu().setEditorBounds(PoseTrack_uoUWWh.wZgCypW(g47j96X4));
            handwritingBounds = editorBounds.setHandwritingBounds(PoseTrack_uoUWWh.wZgCypW(g47j96X4));
            build = handwritingBounds.build();
            builder2.setEditorBoundsInfo(build);
        }
        if (i7 >= 34 && Ads_z4 && !g47j96X3.UgSSdblux() && (l844Z = k7lr2i.l844Z(f2)) <= (l844Z2 = k7lr2i.l844Z(f))) {
            while (true) {
                builder2.addVisibleLineBounds(qM13DLl5f.l844Z(l844Z), k7lr2i.UgSSdblux(l844Z), qM13DLl5f.UgSSdblux(l844Z), k7lr2i.whjgU(l844Z));
                if (l844Z == l844Z2) {
                    break;
                } else {
                    l844Z++;
                }
            }
        }
        khwfzl.VqSO4Lt().updateCursorAnchorInfo(view, builder2.build());
        this.l844Z = false;
    }
}
