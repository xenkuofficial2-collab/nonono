package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class Graphics_DoLrVU extends QHaOL implements PncqM {
    public final UI_Ys8XISa efpUr;
    public final UI_VipWXoCM nccOKIk2y;
    public final /* synthetic */ int u7AVZt5 = 1;
    public Object wG8XtF;

    public Graphics_DoLrVU(PoseTrack_QktTpJUK qktTpJUK, UI_VipWXoCM vipWXoCM, UI_Ys8XISa ys8XISa, zFzmRRpJ zfzmrrpj) {
        this.nccOKIk2y = vipWXoCM;
        this.efpUr = ys8XISa;
        this.wG8XtF = zfzmrrpj;
        SVzd8(qktTpJUK);
    }

    public static boolean GzHHoVv(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == TimelineKeyframeEngine.ezDzCv6) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public static boolean VyNX2(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x020d  */
    @Override // defpackage.PncqM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bZnQgG(T77YT68 t77yt68) {
        boolean Ads_z;
        char c;
        RecordingCanvas beginRecording;
        boolean z2;
        boolean z3;
        m2OfPOg7 m2ofpog7;
        float f;
        Graphics_YU2hfiI yU2hfiI;
        RIs4oPKOG O6GpiiET;
        bf7HG LjzdkTaiR;
        aj7olK rGxYDgGQl;
        long kYyJL6z;
        OScF1WZ oScF1WZ;
        float f2;
        float f3;
        int i = this.u7AVZt5;
        UI_VipWXoCM vipWXoCM = this.nccOKIk2y;
        UI_Ys8XISa ys8XISa = this.efpUr;
        switch (i) {
            case 0:
                zFzmRRpJ zfzmrrpj = (zFzmRRpJ) this.wG8XtF;
                IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
                vipWXoCM.ADIKda(iPZeZUvD1.l844Z());
                if (gGXc3OEx.ezDzCv6(iPZeZUvD1.l844Z())) {
                    t77yt68.whjgU();
                    return;
                }
                t77yt68.whjgU();
                vipWXoCM.ul9uLJUM.getValue();
                Canvas f6rOkeW = Graphics_Huh3c.f6rOkeW(iPZeZUvD1.AAWjF6fH.rGxYDgGQl());
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.UgSSdblux)) {
                    Ads_z = VyNX2(270.0f, (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L))) << 32) | (Float.floatToRawIntBits(t77yt68.JYycKj(zfzmrrpj.whjgU(t77yt68.getLayoutDirection()))) & 4294967295L), ys8XISa.ezDzCv6(), f6rOkeW);
                } else {
                    Ads_z = false;
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.ul9uLJUM)) {
                    Ads_z = VyNX2(TimelineKeyframeEngine.ezDzCv6, (((long) Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6)) << 32) | (((long) Float.floatToRawIntBits(t77yt68.JYycKj(zfzmrrpj.ul9uLJUM()))) & 4294967295L), ys8XISa.l844Z(), f6rOkeW) || Ads_z;
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.HFMOOd6dn)) {
                    Ads_z = VyNX2(90.0f, (((long) Float.floatToRawIntBits(t77yt68.JYycKj(zfzmrrpj.ezDzCv6(t77yt68.getLayoutDirection())) + (-((float) ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32))))))) & 4294967295L) | (((long) Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6)) << 32), ys8XISa.ul9uLJUM(), f6rOkeW) || Ads_z;
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.l844Z)) {
                    EdgeEffect whjgU = ys8XISa.whjgU();
                    Ads_z = VyNX2(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L))) + t77yt68.JYycKj(zfzmrrpj.f6rOkeW()))) & 4294967295L), whjgU, f6rOkeW) || Ads_z;
                }
                if (Ads_z) {
                    vipWXoCM.ul9uLJUM();
                    return;
                }
                return;
            default:
                IPZeZUvD1 iPZeZUvD12 = t77yt68.ADIKda;
                vipWXoCM.ADIKda(iPZeZUvD12.l844Z());
                Canvas f6rOkeW2 = Graphics_Huh3c.f6rOkeW(iPZeZUvD12.AAWjF6fH.rGxYDgGQl());
                vipWXoCM.ul9uLJUM.getValue();
                if (gGXc3OEx.ezDzCv6(iPZeZUvD12.l844Z())) {
                    t77yt68.whjgU();
                    return;
                }
                if (!f6rOkeW2.isHardwareAccelerated()) {
                    EdgeEffect edgeEffect = ys8XISa.ul9uLJUM;
                    if (edgeEffect != null) {
                        edgeEffect.finish();
                    }
                    EdgeEffect edgeEffect2 = ys8XISa.l844Z;
                    if (edgeEffect2 != null) {
                        edgeEffect2.finish();
                    }
                    EdgeEffect edgeEffect3 = ys8XISa.UgSSdblux;
                    if (edgeEffect3 != null) {
                        edgeEffect3.finish();
                    }
                    EdgeEffect edgeEffect4 = ys8XISa.HFMOOd6dn;
                    if (edgeEffect4 != null) {
                        edgeEffect4.finish();
                    }
                    EdgeEffect edgeEffect5 = ys8XISa.pCMOplmOO;
                    if (edgeEffect5 != null) {
                        edgeEffect5.finish();
                    }
                    EdgeEffect edgeEffect6 = ys8XISa.ADIKda;
                    if (edgeEffect6 != null) {
                        edgeEffect6.finish();
                    }
                    EdgeEffect edgeEffect7 = ys8XISa.AAWjF6fH;
                    if (edgeEffect7 != null) {
                        edgeEffect7.finish();
                    }
                    EdgeEffect edgeEffect8 = ys8XISa.QVd7WzeM;
                    if (edgeEffect8 != null) {
                        edgeEffect8.finish();
                    }
                    t77yt68.whjgU();
                    return;
                }
                float JYycKj = t77yt68.JYycKj(30.0f);
                boolean Ads_z4 = UI_Ys8XISa.UgSSdblux(ys8XISa.ul9uLJUM) || UI_Ys8XISa.HFMOOd6dn(ys8XISa.pCMOplmOO) || UI_Ys8XISa.UgSSdblux(ys8XISa.l844Z) || UI_Ys8XISa.HFMOOd6dn(ys8XISa.ADIKda);
                boolean z5 = UI_Ys8XISa.UgSSdblux(ys8XISa.UgSSdblux) || UI_Ys8XISa.HFMOOd6dn(ys8XISa.AAWjF6fH) || UI_Ys8XISa.UgSSdblux(ys8XISa.HFMOOd6dn) || UI_Ys8XISa.HFMOOd6dn(ys8XISa.QVd7WzeM);
                if (Ads_z4 && z5) {
                    c = ' ';
                    eqTAAq9U7().setPosition(0, 0, f6rOkeW2.getWidth(), f6rOkeW2.getHeight());
                } else {
                    c = ' ';
                    if (Ads_z4) {
                        eqTAAq9U7().setPosition(0, 0, (ModelVideoImportPipeline.JYycKj(JYycKj) * 2) + f6rOkeW2.getWidth(), f6rOkeW2.getHeight());
                    } else {
                        if (!z5) {
                            t77yt68.whjgU();
                            return;
                        }
                        eqTAAq9U7().setPosition(0, 0, f6rOkeW2.getWidth(), (ModelVideoImportPipeline.JYycKj(JYycKj) * 2) + f6rOkeW2.getHeight());
                    }
                }
                beginRecording = eqTAAq9U7().beginRecording();
                boolean HFMOOd6dn = UI_Ys8XISa.HFMOOd6dn(ys8XISa.AAWjF6fH);
                m2OfPOg7 m2ofpog72 = m2OfPOg7.AAWjF6fH;
                if (HFMOOd6dn) {
                    EdgeEffect edgeEffect9 = ys8XISa.AAWjF6fH;
                    if (edgeEffect9 == null) {
                        edgeEffect9 = ys8XISa.f6rOkeW(m2ofpog72);
                        ys8XISa.AAWjF6fH = edgeEffect9;
                    }
                    GzHHoVv(90.0f, edgeEffect9, beginRecording);
                    edgeEffect9.finish();
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.UgSSdblux)) {
                    EdgeEffect ezDzCv6 = ys8XISa.ezDzCv6();
                    z2 = GzHHoVv(270.0f, ezDzCv6, beginRecording);
                    if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.UgSSdblux)) {
                        float intBitsToFloat = Float.intBitsToFloat((int) (vipWXoCM.ezDzCv6() & 4294967295L));
                        EdgeEffect edgeEffect10 = ys8XISa.AAWjF6fH;
                        if (edgeEffect10 == null) {
                            edgeEffect10 = ys8XISa.f6rOkeW(m2ofpog72);
                            ys8XISa.AAWjF6fH = edgeEffect10;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float whjgU2 = i2 >= 31 ? UI_tHwGk9.whjgU(ezDzCv6) : TimelineKeyframeEngine.ezDzCv6;
                        float f4 = 1.0f - intBitsToFloat;
                        if (i2 >= 31) {
                            UI_tHwGk9.hRCPsn(edgeEffect10, whjgU2, f4);
                        } else {
                            edgeEffect10.onPull(whjgU2, f4);
                        }
                    }
                } else {
                    z2 = false;
                }
                boolean HFMOOd6dn2 = UI_Ys8XISa.HFMOOd6dn(ys8XISa.pCMOplmOO);
                m2OfPOg7 m2ofpog73 = m2OfPOg7.ADIKda;
                if (HFMOOd6dn2) {
                    EdgeEffect edgeEffect11 = ys8XISa.pCMOplmOO;
                    if (edgeEffect11 == null) {
                        edgeEffect11 = ys8XISa.f6rOkeW(m2ofpog73);
                        ys8XISa.pCMOplmOO = edgeEffect11;
                    }
                    GzHHoVv(180.0f, edgeEffect11, beginRecording);
                    edgeEffect11.finish();
                }
                try {
                    try {
                        if (UI_Ys8XISa.UgSSdblux(ys8XISa.ul9uLJUM)) {
                            EdgeEffect l844Z = ys8XISa.l844Z();
                            z2 = GzHHoVv(TimelineKeyframeEngine.ezDzCv6, l844Z, beginRecording) || z2;
                            if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.ul9uLJUM)) {
                                float intBitsToFloat2 = Float.intBitsToFloat((int) (vipWXoCM.ezDzCv6() >> c));
                                EdgeEffect edgeEffect12 = ys8XISa.pCMOplmOO;
                                if (edgeEffect12 == null) {
                                    edgeEffect12 = ys8XISa.f6rOkeW(m2ofpog73);
                                    ys8XISa.pCMOplmOO = edgeEffect12;
                                }
                                z3 = Ads_z4;
                                int i3 = Build.VERSION.SDK_INT;
                                float whjgU3 = i3 >= 31 ? UI_tHwGk9.whjgU(l844Z) : TimelineKeyframeEngine.ezDzCv6;
                                if (i3 >= 31) {
                                    UI_tHwGk9.hRCPsn(edgeEffect12, whjgU3, intBitsToFloat2);
                                } else {
                                    edgeEffect12.onPull(whjgU3, intBitsToFloat2);
                                }
                                if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.QVd7WzeM)) {
                                    m2ofpog7 = m2ofpog73;
                                } else {
                                    EdgeEffect edgeEffect13 = ys8XISa.QVd7WzeM;
                                    if (edgeEffect13 == null) {
                                        edgeEffect13 = ys8XISa.f6rOkeW(m2ofpog72);
                                        ys8XISa.QVd7WzeM = edgeEffect13;
                                    }
                                    m2ofpog7 = m2ofpog73;
                                    GzHHoVv(270.0f, edgeEffect13, beginRecording);
                                    edgeEffect13.finish();
                                }
                                if (UI_Ys8XISa.UgSSdblux(ys8XISa.HFMOOd6dn)) {
                                    EdgeEffect ul9uLJUM = ys8XISa.ul9uLJUM();
                                    z2 = GzHHoVv(90.0f, ul9uLJUM, beginRecording) || z2;
                                    if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.HFMOOd6dn)) {
                                        float intBitsToFloat3 = Float.intBitsToFloat((int) (vipWXoCM.ezDzCv6() & 4294967295L));
                                        EdgeEffect edgeEffect14 = ys8XISa.QVd7WzeM;
                                        if (edgeEffect14 == null) {
                                            edgeEffect14 = ys8XISa.f6rOkeW(m2ofpog72);
                                            ys8XISa.QVd7WzeM = edgeEffect14;
                                        }
                                        int i4 = Build.VERSION.SDK_INT;
                                        float whjgU4 = i4 >= 31 ? UI_tHwGk9.whjgU(ul9uLJUM) : TimelineKeyframeEngine.ezDzCv6;
                                        if (i4 >= 31) {
                                            UI_tHwGk9.hRCPsn(edgeEffect14, whjgU4, intBitsToFloat3);
                                        } else {
                                            edgeEffect14.onPull(whjgU4, intBitsToFloat3);
                                        }
                                    }
                                }
                                if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.ADIKda)) {
                                    EdgeEffect edgeEffect15 = ys8XISa.ADIKda;
                                    if (edgeEffect15 == null) {
                                        edgeEffect15 = ys8XISa.f6rOkeW(m2ofpog7);
                                        ys8XISa.ADIKda = edgeEffect15;
                                    }
                                    GzHHoVv(TimelineKeyframeEngine.ezDzCv6, edgeEffect15, beginRecording);
                                    edgeEffect15.finish();
                                }
                                if (UI_Ys8XISa.UgSSdblux(ys8XISa.l844Z)) {
                                    EdgeEffect whjgU5 = ys8XISa.whjgU();
                                    boolean z6 = GzHHoVv(180.0f, whjgU5, beginRecording) || z2;
                                    if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.l844Z)) {
                                        float intBitsToFloat4 = Float.intBitsToFloat((int) (vipWXoCM.ezDzCv6() >> c));
                                        EdgeEffect edgeEffect16 = ys8XISa.ADIKda;
                                        if (edgeEffect16 == null) {
                                            edgeEffect16 = ys8XISa.f6rOkeW(m2ofpog7);
                                            ys8XISa.ADIKda = edgeEffect16;
                                        }
                                        int i5 = Build.VERSION.SDK_INT;
                                        float whjgU6 = i5 >= 31 ? UI_tHwGk9.whjgU(whjgU5) : TimelineKeyframeEngine.ezDzCv6;
                                        float f5 = 1.0f - intBitsToFloat4;
                                        if (i5 >= 31) {
                                            UI_tHwGk9.hRCPsn(edgeEffect16, whjgU6, f5);
                                        } else {
                                            edgeEffect16.onPull(whjgU6, f5);
                                        }
                                    }
                                    z2 = z6;
                                }
                                if (z2) {
                                    vipWXoCM.ul9uLJUM();
                                }
                                f = !z5 ? TimelineKeyframeEngine.ezDzCv6 : JYycKj;
                                if (z3) {
                                    JYycKj = TimelineKeyframeEngine.ezDzCv6;
                                }
                                bf7HG layoutDirection = t77yt68.getLayoutDirection();
                                yU2hfiI = new Graphics_YU2hfiI();
                                yU2hfiI.f6rOkeW = beginRecording;
                                long l844Z2 = iPZeZUvD12.l844Z();
                                O6GpiiET = iPZeZUvD12.AAWjF6fH.O6GpiiET();
                                LjzdkTaiR = iPZeZUvD12.AAWjF6fH.LjzdkTaiR();
                                rGxYDgGQl = iPZeZUvD12.AAWjF6fH.rGxYDgGQl();
                                kYyJL6z = iPZeZUvD12.AAWjF6fH.kYyJL6z();
                                UI_un0 un0Var = iPZeZUvD12.AAWjF6fH;
                                oScF1WZ = (OScF1WZ) un0Var.QVd7WzeM;
                                un0Var.wDcZsq(t77yt68);
                                un0Var.JDp16(layoutDirection);
                                un0Var.YjE2wtb2(yU2hfiI);
                                un0Var.rDKpR1(l844Z2);
                                un0Var.QVd7WzeM = null;
                                yU2hfiI.HFMOOd6dn();
                                ((UI_UCRH6ME) iPZeZUvD12.AAWjF6fH.AAWjF6fH).wG8XtF(f, JYycKj);
                                t77yt68.whjgU();
                                yU2hfiI.VqSO4Lt();
                                UI_un0 un0Var2 = iPZeZUvD12.AAWjF6fH;
                                un0Var2.wDcZsq(O6GpiiET);
                                un0Var2.JDp16(LjzdkTaiR);
                                un0Var2.YjE2wtb2(rGxYDgGQl);
                                un0Var2.rDKpR1(kYyJL6z);
                                un0Var2.QVd7WzeM = oScF1WZ;
                                eqTAAq9U7().endRecording();
                                int save = f6rOkeW2.save();
                                f6rOkeW2.translate(f2, f3);
                                f6rOkeW2.drawRenderNode(eqTAAq9U7());
                                f6rOkeW2.restoreToCount(save);
                                return;
                            }
                        }
                        t77yt68.whjgU();
                        yU2hfiI.VqSO4Lt();
                        UI_un0 un0Var22 = iPZeZUvD12.AAWjF6fH;
                        un0Var22.wDcZsq(O6GpiiET);
                        un0Var22.JDp16(LjzdkTaiR);
                        un0Var22.YjE2wtb2(rGxYDgGQl);
                        un0Var22.rDKpR1(kYyJL6z);
                        un0Var22.QVd7WzeM = oScF1WZ;
                        eqTAAq9U7().endRecording();
                        int save2 = f6rOkeW2.save();
                        f6rOkeW2.translate(f2, f3);
                        f6rOkeW2.drawRenderNode(eqTAAq9U7());
                        f6rOkeW2.restoreToCount(save2);
                        return;
                    } finally {
                        ((UI_UCRH6ME) iPZeZUvD12.AAWjF6fH.AAWjF6fH).wG8XtF(-f, -JYycKj);
                    }
                    ((UI_UCRH6ME) iPZeZUvD12.AAWjF6fH.AAWjF6fH).wG8XtF(f, JYycKj);
                } catch (Throwable th) {
                    yU2hfiI.VqSO4Lt();
                    UI_un0 un0Var3 = iPZeZUvD12.AAWjF6fH;
                    un0Var3.wDcZsq(O6GpiiET);
                    un0Var3.JDp16(LjzdkTaiR);
                    un0Var3.YjE2wtb2(rGxYDgGQl);
                    un0Var3.rDKpR1(kYyJL6z);
                    un0Var3.QVd7WzeM = oScF1WZ;
                    throw th;
                }
                z3 = Ads_z4;
                if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.QVd7WzeM)) {
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.HFMOOd6dn)) {
                }
                if (UI_Ys8XISa.HFMOOd6dn(ys8XISa.ADIKda)) {
                }
                if (UI_Ys8XISa.UgSSdblux(ys8XISa.l844Z)) {
                }
                if (z2) {
                }
                if (!z5) {
                }
                if (z3) {
                }
                bf7HG layoutDirection2 = t77yt68.getLayoutDirection();
                yU2hfiI = new Graphics_YU2hfiI();
                yU2hfiI.f6rOkeW = beginRecording;
                long l844Z22 = iPZeZUvD12.l844Z();
                O6GpiiET = iPZeZUvD12.AAWjF6fH.O6GpiiET();
                LjzdkTaiR = iPZeZUvD12.AAWjF6fH.LjzdkTaiR();
                rGxYDgGQl = iPZeZUvD12.AAWjF6fH.rGxYDgGQl();
                kYyJL6z = iPZeZUvD12.AAWjF6fH.kYyJL6z();
                UI_un0 un0Var4 = iPZeZUvD12.AAWjF6fH;
                oScF1WZ = (OScF1WZ) un0Var4.QVd7WzeM;
                un0Var4.wDcZsq(t77yt68);
                un0Var4.JDp16(layoutDirection2);
                un0Var4.YjE2wtb2(yU2hfiI);
                un0Var4.rDKpR1(l844Z22);
                un0Var4.QVd7WzeM = null;
                yU2hfiI.HFMOOd6dn();
                break;
        }
    }

    public RenderNode eqTAAq9U7() {
        RenderNode renderNode = (RenderNode) this.wG8XtF;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode nxY6Wnl = MediaCodec_glQZ3n.nxY6Wnl();
        this.wG8XtF = nxY6Wnl;
        return nxY6Wnl;
    }

    public Graphics_DoLrVU(PoseTrack_QktTpJUK qktTpJUK, UI_VipWXoCM vipWXoCM, UI_Ys8XISa ys8XISa) {
        this.nccOKIk2y = vipWXoCM;
        this.efpUr = ys8XISa;
        SVzd8(qktTpJUK);
    }
}
