package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class UI_Z2296 {
    public TYxuuP AAWjF6fH;
    public boolean ADIKda;
    public fcjID4v ETXmI;
    public boolean HFMOOd6dn;
    public G47j96X LyrUgTu;
    public QM13DLl5f QVd7WzeM;
    public boolean UgSSdblux;
    public final Graphics_x1Yof7A f6rOkeW;
    public boolean l844Z;
    public boolean pCMOplmOO;
    public boolean ul9uLJUM;
    public G47j96X wZgCypW;
    public final UI_un0 whjgU;
    public final Object ezDzCv6 = new Object();
    public dLG4I yzolvGg = PoseTrack_b2K87u.rDKpR1;
    public final CursorAnchorInfo.Builder K9OlLG = new CursorAnchorInfo.Builder();
    public final float[] VqSO4Lt = NpRM5k.f6rOkeW();
    public final Matrix qLct9R1Ik = new Matrix();

    public UI_Z2296(Graphics_x1Yof7A x1yof7a, UI_un0 un0Var) {
        this.f6rOkeW = x1yof7a;
        this.whjgU = un0Var;
    }

    public final void f6rOkeW() {
        View view;
        int l844Z;
        int l844Z2;
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        UI_un0 un0Var = this.whjgU;
        DAfRLw dAfRLw = (DAfRLw) un0Var.QVd7WzeM;
        InputMethodManager inputMethodManager = (InputMethodManager) dAfRLw.getValue();
        View view2 = (View) un0Var.AAWjF6fH;
        if (inputMethodManager.isActive(view2)) {
            dLG4I dlg4i = this.yzolvGg;
            float[] fArr = this.VqSO4Lt;
            dlg4i.invoke(new NpRM5k(fArr));
            this.f6rOkeW.qLct9R1Ik(fArr);
            Matrix matrix = this.qLct9R1Ik;
            EffectDef_ZbzY8.rDKpR1(matrix, fArr);
            TYxuuP tYxuuP = this.AAWjF6fH;
            tYxuuP.getClass();
            long j = tYxuuP.whjgU;
            fcjID4v fcjid4v = this.ETXmI;
            fcjid4v.getClass();
            QM13DLl5f qM13DLl5f = this.QVd7WzeM;
            qM13DLl5f.getClass();
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            G47j96X g47j96X = this.LyrUgTu;
            g47j96X.getClass();
            float f = g47j96X.ul9uLJUM;
            float f2 = g47j96X.whjgU;
            G47j96X g47j96X2 = this.wZgCypW;
            g47j96X2.getClass();
            boolean Ads_z = this.UgSSdblux;
            boolean z2 = this.HFMOOd6dn;
            boolean z3 = this.pCMOplmOO;
            boolean Ads_z4 = this.ADIKda;
            CursorAnchorInfo.Builder builder = this.K9OlLG;
            builder.reset();
            builder.setMatrix(matrix);
            daAp3zg daap3zg = tYxuuP.ezDzCv6;
            int UgSSdblux = daAp3zg.UgSSdblux(j);
            builder.setSelectionRange(UgSSdblux, daAp3zg.l844Z(j));
            fu4co fu4coVar = fu4co.AAWjF6fH;
            if (!Ads_z || UgSSdblux < 0) {
                view = view2;
            } else {
                int rGxYDgGQl = fcjid4v.rGxYDgGQl(UgSSdblux);
                G47j96X ezDzCv6 = qM13DLl5f.ezDzCv6(rGxYDgGQl);
                view = view2;
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ezDzCv6.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, (int) (qM13DLl5f.ezDzCv6 >> 32));
                boolean LjzdkTaiR = GLRender_Nah0nt.LjzdkTaiR(g47j96X, j8bBm6Bc, ezDzCv6.whjgU);
                boolean LjzdkTaiR2 = GLRender_Nah0nt.LjzdkTaiR(g47j96X, j8bBm6Bc, ezDzCv6.ul9uLJUM);
                boolean z5 = qM13DLl5f.f6rOkeW(rGxYDgGQl) == fu4coVar;
                int i = (LjzdkTaiR || LjzdkTaiR2) ? 1 : 0;
                if (!LjzdkTaiR || !LjzdkTaiR2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = ezDzCv6.whjgU;
                float f4 = ezDzCv6.ul9uLJUM;
                builder.setInsertionMarkerLocation(j8bBm6Bc, f3, f4, f4, i);
            }
            CursorAnchorInfo.Builder builder2 = builder;
            if (z2) {
                int UgSSdblux2 = daap3zg != null ? daAp3zg.UgSSdblux(daap3zg.f6rOkeW) : -1;
                int l844Z3 = daap3zg != null ? daAp3zg.l844Z(daap3zg.f6rOkeW) : -1;
                if (UgSSdblux2 >= 0 && UgSSdblux2 < l844Z3) {
                    builder2.setComposingText(UgSSdblux2, tYxuuP.f6rOkeW.AAWjF6fH.subSequence(UgSSdblux2, l844Z3));
                    int rGxYDgGQl2 = fcjid4v.rGxYDgGQl(UgSSdblux2);
                    int rGxYDgGQl3 = fcjid4v.rGxYDgGQl(l844Z3);
                    float[] fArr2 = new float[(rGxYDgGQl3 - rGxYDgGQl2) * 4];
                    k7lr2i.f6rOkeW(PoseTrack_ATPsxy9L.HFMOOd6dn(rGxYDgGQl2, rGxYDgGQl3), fArr2);
                    while (UgSSdblux2 < l844Z3) {
                        int rGxYDgGQl4 = fcjid4v.rGxYDgGQl(UgSSdblux2);
                        int i2 = (rGxYDgGQl4 - rGxYDgGQl2) * 4;
                        float f5 = fArr2[i2];
                        CursorAnchorInfo.Builder builder3 = builder2;
                        float f6 = fArr2[i2 + 1];
                        int i3 = l844Z3;
                        float UI_f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i4 = UgSSdblux2;
                        int i5 = (g47j96X.f6rOkeW < UI_f7 ? 1 : 0) & (f5 < g47j96X.ezDzCv6 ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!GLRender_Nah0nt.LjzdkTaiR(g47j96X, f5, f6) || !GLRender_Nah0nt.LjzdkTaiR(g47j96X, UI_f7, f8)) {
                            i5 |= 2;
                        }
                        if (qM13DLl5f.f6rOkeW(rGxYDgGQl4) == fu4coVar) {
                            i5 |= 4;
                        }
                        builder3.addCharacterBounds(i4, f5, f6, UI_f7, f8, i5);
                        builder2 = builder3;
                        UgSSdblux2 = i4 + 1;
                        l844Z3 = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                editorBounds = UBymM.LyrUgTu().setEditorBounds(PoseTrack_uoUWWh.wZgCypW(g47j96X2));
                handwritingBounds = editorBounds.setHandwritingBounds(PoseTrack_uoUWWh.wZgCypW(g47j96X2));
                build = handwritingBounds.build();
                builder2.setEditorBoundsInfo(build);
            }
            if (i6 >= 34 && Ads_z4 && !g47j96X.UgSSdblux() && (l844Z = k7lr2i.l844Z(f2)) <= (l844Z2 = k7lr2i.l844Z(f))) {
                while (true) {
                    builder2.addVisibleLineBounds(qM13DLl5f.l844Z(l844Z), k7lr2i.UgSSdblux(l844Z), qM13DLl5f.UgSSdblux(l844Z), k7lr2i.whjgU(l844Z));
                    if (l844Z == l844Z2) {
                        break;
                    } else {
                        l844Z++;
                    }
                }
            }
            ((InputMethodManager) dAfRLw.getValue()).updateCursorAnchorInfo(view, builder2.build());
            this.l844Z = false;
        }
    }
}
