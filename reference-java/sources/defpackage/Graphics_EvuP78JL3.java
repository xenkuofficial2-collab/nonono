package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.TextureView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_EvuP78JL3 implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_EvuP78JL3(IMuYOR86 iMuYOR86, MediaCodec_y40 y40Var) {
        this.ADIKda = 16;
        this.AAWjF6fH = iMuYOR86;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0495, code lost:
    
        if (r9 != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02c4, code lost:
    
        if (((defpackage.GnQz4) r1).LjzdkTaiR != false) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04b0  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i;
        Graphics_AWCbWhO aWCbWhO;
        boolean Ads_z;
        char c;
        float f;
        IPZeZUvD1 iPZeZUvD1;
        UI_un0 un0Var;
        float f2;
        float f3;
        long kYyJL6z;
        float intBitsToFloat;
        Bitmap bitmap;
        String concat;
        StringBuilder sb;
        int i2;
        int i3 = this.ADIKda;
        float f4 = 1.0f;
        boolean z2 = false;
        int i4 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.AAWjF6fH;
        switch (i3) {
            case 0:
                return obj == ((q9MYrp) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                suym7 suym7Var = (suym7) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                StringBuilder sb2 = new StringBuilder();
                Object key = entry.getKey();
                sb2.append(key == suym7Var ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = entry.getValue();
                sb2.append(value != suym7Var ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            case 2:
                fGNqWJDt2 fgnqwjdt2 = (fGNqWJDt2) obj2;
                fgnqwjdt2.u7AVZt5.invoke((QQ2dl) obj, GLRender_Nah0nt.u7AVZt5(fgnqwjdt2, AndroidCompositionLocals_androidKt.whjgU));
                return rHta768t;
            case 3:
                ((ve0l8Zy8R) obj).ETXmI(fKS6sdcdY.f6rOkeW, new qYf8e88(FiT8uMoV.ADIKda, ((XDTT9UA2s) obj2).f6rOkeW(), DBrI6ZYu.AAWjF6fH, true));
                return rHta768t;
            case 4:
                return new tG95z(6, (NI5BUy) obj2);
            case 5:
                return new tG95z(7, (Y1pAmPwcu) obj2);
            case 6:
                cqRnnb cqrnnb = (cqRnnb) obj2;
                l1ghD0sf l1ghd0sf = (l1ghD0sf) obj;
                if (l1ghd0sf.f6rOkeW() * cqrnnb.nccOKIk2y < TimelineKeyframeEngine.ezDzCv6 || gGXc3OEx.whjgU(l1ghd0sf.ADIKda.l844Z()) <= TimelineKeyframeEngine.ezDzCv6) {
                    return l1ghd0sf.whjgU(new aCfaIW(29));
                }
                final float min = Math.min(zoc2E.whjgU(cqrnnb.nccOKIk2y, TimelineKeyframeEngine.ezDzCv6) ? 1.0f : (float) Math.ceil(l1ghd0sf.f6rOkeW() * cqrnnb.nccOKIk2y), (float) Math.ceil(gGXc3OEx.whjgU(l1ghd0sf.ADIKda.l844Z()) / 2.0f));
                final float f5 = min / 2.0f;
                final long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
                final long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() >> 32)) - min) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() & 4294967295L)) - min) & 4294967295L);
                float f6 = min * 2.0f;
                final boolean z3 = f6 > gGXc3OEx.whjgU(l1ghd0sf.ADIKda.l844Z());
                EffectDef_ZbzY8 f6rOkeW = cqrnnb.wG8XtF.f6rOkeW(l1ghd0sf.ADIKda.l844Z(), l1ghd0sf.ADIKda.getLayoutDirection(), l1ghd0sf);
                if (!(f6rOkeW instanceof esWKYGPM)) {
                    if (!(f6rOkeW instanceof C1gnnE)) {
                        if (!(f6rOkeW instanceof f0T4Eu)) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        T6lqm57d t6lqm57d = cqrnnb.efpUr;
                        if (z3) {
                            floatToRawIntBits = 0;
                        }
                        long j = floatToRawIntBits;
                        if (z3) {
                            floatToRawIntBits2 = l1ghd0sf.ADIKda.l844Z();
                        }
                        return l1ghd0sf.whjgU(new Graphics_Js4ARJAK(t6lqm57d, j, floatToRawIntBits2, z3 ? ytMFren3v.f6rOkeW : new rt0wCs(min, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 0));
                    }
                    final T6lqm57d t6lqm57d2 = cqrnnb.efpUr;
                    BseKmlQs bseKmlQs = ((C1gnnE) f6rOkeW).LyrUgTu;
                    if (PoseTrack_qaKvrPKX.VqSO4Lt(bseKmlQs)) {
                        final long j2 = bseKmlQs.l844Z;
                        final rt0wCs rt0wcs = new rt0wCs(min, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
                        return l1ghd0sf.whjgU(new dLG4I() { // from class: lLt1G
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj3) {
                                long j3;
                                T77YT68 t77yt68 = (T77YT68) obj3;
                                t77yt68.whjgU();
                                IPZeZUvD1 iPZeZUvD12 = t77yt68.ADIKda;
                                boolean Ads_z4 = z3;
                                GzURhGOF gzURhGOF = t6lqm57d2;
                                long j4 = j2;
                                if (Ads_z4) {
                                    GH189hEdB.DeqBrqJkz(t77yt68, gzURhGOF, 0L, 0L, j4, TimelineKeyframeEngine.ezDzCv6, null, 246);
                                } else {
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (j4 >> 32));
                                    float UI_f7 = f5;
                                    if (intBitsToFloat2 < UI_f7) {
                                        float intBitsToFloat3 = Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() >> 32));
                                        float f8 = min;
                                        float Ads_f9 = intBitsToFloat3 - f8;
                                        float intBitsToFloat4 = Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L)) - f8;
                                        UI_un0 un0Var2 = iPZeZUvD12.AAWjF6fH;
                                        long kYyJL6z2 = un0Var2.kYyJL6z();
                                        un0Var2.rGxYDgGQl().HFMOOd6dn();
                                        try {
                                            ((UI_UCRH6ME) un0Var2.AAWjF6fH).pCMOplmOO(f8, f8, Ads_f9, intBitsToFloat4, 0);
                                            j3 = kYyJL6z2;
                                            try {
                                                GH189hEdB.DeqBrqJkz(t77yt68, gzURhGOF, 0L, 0L, j4, TimelineKeyframeEngine.ezDzCv6, null, 246);
                                                v9PYFr2V.kYyJL6z(un0Var2, j3);
                                            } catch (Throwable th) {
                                                th = th;
                                                v9PYFr2V.kYyJL6z(un0Var2, j3);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j3 = kYyJL6z2;
                                        }
                                    } else {
                                        GH189hEdB.DeqBrqJkz(t77yt68, gzURhGOF, floatToRawIntBits, floatToRawIntBits2, EffectDef_rFNUJbAal.DeqBrqJkz(j4, UI_f7), TimelineKeyframeEngine.ezDzCv6, rt0wcs, 208);
                                    }
                                }
                                return RHta768t.f6rOkeW;
                            }
                        });
                    }
                    if (cqrnnb.u7AVZt5 == null) {
                        cqrnnb.u7AVZt5 = new PEyeilhN4();
                    }
                    PEyeilhN4 pEyeilhN4 = cqrnnb.u7AVZt5;
                    pEyeilhN4.getClass();
                    OEaAD oEaAD = pEyeilhN4.ul9uLJUM;
                    if (oEaAD == null) {
                        oEaAD = Z4fwu.f6rOkeW();
                        pEyeilhN4.ul9uLJUM = oEaAD;
                    }
                    oEaAD.ETXmI();
                    OEaAD.ul9uLJUM(oEaAD, bseKmlQs);
                    if (!z3) {
                        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                        OEaAD.ul9uLJUM(f6rOkeW2, new BseKmlQs(min, min, (bseKmlQs.ezDzCv6 - bseKmlQs.f6rOkeW) - min, (bseKmlQs.ul9uLJUM - bseKmlQs.whjgU) - min, EffectDef_rFNUJbAal.DeqBrqJkz(bseKmlQs.l844Z, min), EffectDef_rFNUJbAal.DeqBrqJkz(bseKmlQs.UgSSdblux, min), EffectDef_rFNUJbAal.DeqBrqJkz(bseKmlQs.HFMOOd6dn, min), EffectDef_rFNUJbAal.DeqBrqJkz(bseKmlQs.pCMOplmOO, min)));
                        oEaAD.QVd7WzeM(oEaAD, f6rOkeW2, 0);
                    }
                    return l1ghd0sf.whjgU(new MediaCodec_HyCS97(oEaAD, 4, t6lqm57d2));
                }
                T6lqm57d t6lqm57d3 = cqrnnb.efpUr;
                esWKYGPM eswkygpm = (esWKYGPM) f6rOkeW;
                OEaAD oEaAD2 = eswkygpm.LyrUgTu;
                int i5 = 5;
                if (z3) {
                    return l1ghd0sf.whjgU(new MediaCodec_HyCS97(eswkygpm, i5, t6lqm57d3));
                }
                if (t6lqm57d3 != null) {
                    aWCbWhO = new Graphics_AWCbWhO(FLGa5.ezDzCv6(t6lqm57d3.f6rOkeW, 1.0f), 5);
                    i = 1;
                } else {
                    i = 0;
                    aWCbWhO = null;
                }
                G47j96X pCMOplmOO = oEaAD2.pCMOplmOO();
                float UI_f7 = pCMOplmOO.whjgU;
                float f8 = pCMOplmOO.f6rOkeW;
                if (cqrnnb.u7AVZt5 == null) {
                    cqrnnb.u7AVZt5 = new PEyeilhN4();
                }
                PEyeilhN4 pEyeilhN42 = cqrnnb.u7AVZt5;
                pEyeilhN42.getClass();
                OEaAD oEaAD3 = pEyeilhN42.ul9uLJUM;
                if (oEaAD3 == null) {
                    oEaAD3 = Z4fwu.f6rOkeW();
                    pEyeilhN42.ul9uLJUM = oEaAD3;
                }
                OEaAD oEaAD4 = oEaAD3;
                oEaAD4.ETXmI();
                OEaAD.ezDzCv6(oEaAD4, pCMOplmOO);
                oEaAD4.QVd7WzeM(oEaAD4, oEaAD2, 0);
                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                long ceil = (((int) Math.ceil(pCMOplmOO.ezDzCv6 - f8)) << 32) | (((int) Math.ceil(pCMOplmOO.ul9uLJUM - UI_f7)) & 4294967295L);
                PEyeilhN4 pEyeilhN43 = cqrnnb.u7AVZt5;
                pEyeilhN43.getClass();
                Graphics_d1CbL d1cbl = pEyeilhN43.f6rOkeW;
                Graphics_YU2hfiI yU2hfiI = pEyeilhN43.whjgU;
                OUxVA6 oUxVA6 = d1cbl != null ? new OUxVA6(d1cbl.f6rOkeW()) : null;
                try {
                    try {
                        if (oUxVA6 == null || oUxVA6.f6rOkeW != 0) {
                            OUxVA6 oUxVA62 = d1cbl != null ? new OUxVA6(d1cbl.f6rOkeW()) : null;
                            if (oUxVA62 == null || i != oUxVA62.f6rOkeW) {
                                Ads_z = false;
                                if (d1cbl != null && yU2hfiI != null) {
                                    intBitsToFloat = Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() >> 32));
                                    bitmap = d1cbl.f6rOkeW;
                                    if (intBitsToFloat <= bitmap.getWidth()) {
                                        char c2 = ' ';
                                        f = f8;
                                        char c3 = c2;
                                        c = c2;
                                        c = c2;
                                        if (Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() & 4294967295L)) <= bitmap.getHeight()) {
                                        }
                                        d1cbl = EffectDef_a21.ETXmI((int) (ceil >> (c == true ? 1L : 0L)), (int) (ceil & 4294967295L), i);
                                        pEyeilhN43.f6rOkeW = d1cbl;
                                        yU2hfiI = EffectDef_b22.ezDzCv6(d1cbl);
                                        pEyeilhN43.whjgU = yU2hfiI;
                                        c3 = c;
                                        iPZeZUvD1 = pEyeilhN43.ezDzCv6;
                                        if (iPZeZUvD1 == null) {
                                            iPZeZUvD1 = new IPZeZUvD1();
                                            pEyeilhN43.ezDzCv6 = iPZeZUvD1;
                                        }
                                        un0Var = iPZeZUvD1.AAWjF6fH;
                                        pUn1Sv9b pun1sv9b = iPZeZUvD1.ADIKda;
                                        long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(ceil);
                                        bf7HG layoutDirection = l1ghd0sf.ADIKda.getLayoutDirection();
                                        RIs4oPKOG rIs4oPKOG = pun1sv9b.f6rOkeW;
                                        char c4 = c3;
                                        bf7HG bf7hg = pun1sv9b.whjgU;
                                        aj7olK aj7olk = pun1sv9b.ezDzCv6;
                                        IPZeZUvD1 iPZeZUvD12 = iPZeZUvD1;
                                        long j3 = pun1sv9b.ul9uLJUM;
                                        pun1sv9b.f6rOkeW = l1ghd0sf;
                                        pun1sv9b.whjgU = layoutDirection;
                                        pun1sv9b.ezDzCv6 = yU2hfiI;
                                        pun1sv9b.ul9uLJUM = w1oFEcp8;
                                        yU2hfiI.HFMOOd6dn();
                                        GH189hEdB.IexGxNR(iPZeZUvD12, FLGa5.whjgU, 0L, w1oFEcp8, TimelineKeyframeEngine.ezDzCv6, null, 58);
                                        f2 = -f;
                                        f3 = -UI_f7;
                                        ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(f2, f3);
                                        GH189hEdB.tGbU5au(iPZeZUvD12, eswkygpm.LyrUgTu, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                        float intBitsToFloat2 = (Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() >> (c4 == true ? 1L : 0L))) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() >> (c4 == true ? 1L : 0L)));
                                        float intBitsToFloat3 = (Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD12.l844Z() & 4294967295L));
                                        Graphics_d1CbL d1cbl2 = d1cbl;
                                        Graphics_YU2hfiI yU2hfiI2 = yU2hfiI;
                                        long K54fJgGL = iPZeZUvD12.K54fJgGL();
                                        kYyJL6z = un0Var.kYyJL6z();
                                        un0Var.rGxYDgGQl().HFMOOd6dn();
                                        ((UI_UCRH6ME) un0Var.AAWjF6fH).u7AVZt5(intBitsToFloat2, intBitsToFloat3, K54fJgGL);
                                        GH189hEdB.tGbU5au(iPZeZUvD12, oEaAD4, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, null, 28);
                                        ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(-f2, -f3);
                                        yU2hfiI2.VqSO4Lt();
                                        pun1sv9b.f6rOkeW = rIs4oPKOG;
                                        pun1sv9b.whjgU = bf7hg;
                                        pun1sv9b.ezDzCv6 = aj7olk;
                                        pun1sv9b.ul9uLJUM = j3;
                                        d1cbl2.f6rOkeW.prepareToDraw();
                                        eyVXRY.ADIKda = d1cbl2;
                                        return l1ghd0sf.whjgU(new Graphics_GAs1bXeO(1, ceil, pCMOplmOO, eyVXRY, aWCbWhO));
                                    }
                                }
                                c = ' ';
                                f = f8;
                                d1cbl = EffectDef_a21.ETXmI((int) (ceil >> (c == true ? 1L : 0L)), (int) (ceil & 4294967295L), i);
                                pEyeilhN43.f6rOkeW = d1cbl;
                                yU2hfiI = EffectDef_b22.ezDzCv6(d1cbl);
                                pEyeilhN43.whjgU = yU2hfiI;
                                c3 = c;
                                iPZeZUvD1 = pEyeilhN43.ezDzCv6;
                                if (iPZeZUvD1 == null) {
                                }
                                un0Var = iPZeZUvD1.AAWjF6fH;
                                pUn1Sv9b pun1sv9b2 = iPZeZUvD1.ADIKda;
                                long w1oFEcp82 = EffectDef_VVuLd.w1oFEcp8(ceil);
                                bf7HG layoutDirection2 = l1ghd0sf.ADIKda.getLayoutDirection();
                                RIs4oPKOG rIs4oPKOG2 = pun1sv9b2.f6rOkeW;
                                char c42 = c3;
                                bf7HG bf7hg2 = pun1sv9b2.whjgU;
                                aj7olK aj7olk2 = pun1sv9b2.ezDzCv6;
                                IPZeZUvD1 iPZeZUvD122 = iPZeZUvD1;
                                long j32 = pun1sv9b2.ul9uLJUM;
                                pun1sv9b2.f6rOkeW = l1ghd0sf;
                                pun1sv9b2.whjgU = layoutDirection2;
                                pun1sv9b2.ezDzCv6 = yU2hfiI;
                                pun1sv9b2.ul9uLJUM = w1oFEcp82;
                                yU2hfiI.HFMOOd6dn();
                                GH189hEdB.IexGxNR(iPZeZUvD122, FLGa5.whjgU, 0L, w1oFEcp82, TimelineKeyframeEngine.ezDzCv6, null, 58);
                                f2 = -f;
                                f3 = -UI_f7;
                                ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(f2, f3);
                                GH189hEdB.tGbU5au(iPZeZUvD122, eswkygpm.LyrUgTu, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                float intBitsToFloat22 = (Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() >> (c42 == true ? 1L : 0L))) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() >> (c42 == true ? 1L : 0L)));
                                float intBitsToFloat32 = (Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() & 4294967295L));
                                Graphics_d1CbL d1cbl22 = d1cbl;
                                Graphics_YU2hfiI yU2hfiI22 = yU2hfiI;
                                long K54fJgGL2 = iPZeZUvD122.K54fJgGL();
                                kYyJL6z = un0Var.kYyJL6z();
                                un0Var.rGxYDgGQl().HFMOOd6dn();
                                ((UI_UCRH6ME) un0Var.AAWjF6fH).u7AVZt5(intBitsToFloat22, intBitsToFloat32, K54fJgGL2);
                                GH189hEdB.tGbU5au(iPZeZUvD122, oEaAD4, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, null, 28);
                                ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(-f2, -f3);
                                yU2hfiI22.VqSO4Lt();
                                pun1sv9b2.f6rOkeW = rIs4oPKOG2;
                                pun1sv9b2.whjgU = bf7hg2;
                                pun1sv9b2.ezDzCv6 = aj7olk2;
                                pun1sv9b2.ul9uLJUM = j32;
                                d1cbl22.f6rOkeW.prepareToDraw();
                                eyVXRY.ADIKda = d1cbl22;
                                return l1ghd0sf.whjgU(new Graphics_GAs1bXeO(1, ceil, pCMOplmOO, eyVXRY, aWCbWhO));
                            }
                        }
                        ((UI_UCRH6ME) un0Var.AAWjF6fH).u7AVZt5(intBitsToFloat22, intBitsToFloat32, K54fJgGL2);
                        GH189hEdB.tGbU5au(iPZeZUvD122, oEaAD4, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, null, 28);
                        ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(-f2, -f3);
                        yU2hfiI22.VqSO4Lt();
                        pun1sv9b2.f6rOkeW = rIs4oPKOG2;
                        pun1sv9b2.whjgU = bf7hg2;
                        pun1sv9b2.ezDzCv6 = aj7olk2;
                        pun1sv9b2.ul9uLJUM = j32;
                        d1cbl22.f6rOkeW.prepareToDraw();
                        eyVXRY.ADIKda = d1cbl22;
                        return l1ghd0sf.whjgU(new Graphics_GAs1bXeO(1, ceil, pCMOplmOO, eyVXRY, aWCbWhO));
                    } finally {
                        un0Var.rGxYDgGQl().VqSO4Lt();
                        un0Var.rDKpR1(kYyJL6z);
                    }
                    GH189hEdB.tGbU5au(iPZeZUvD122, eswkygpm.LyrUgTu, t6lqm57d3, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                    float intBitsToFloat222 = (Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() >> (c42 == true ? 1L : 0L))) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() >> (c42 == true ? 1L : 0L)));
                    float intBitsToFloat322 = (Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (iPZeZUvD122.l844Z() & 4294967295L));
                    Graphics_d1CbL d1cbl222 = d1cbl;
                    Graphics_YU2hfiI yU2hfiI222 = yU2hfiI;
                    long K54fJgGL22 = iPZeZUvD122.K54fJgGL();
                    kYyJL6z = un0Var.kYyJL6z();
                    un0Var.rGxYDgGQl().HFMOOd6dn();
                } catch (Throwable th) {
                    ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(-f2, -f3);
                    throw th;
                }
                Ads_z = true;
                if (d1cbl != null) {
                    intBitsToFloat = Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() >> 32));
                    bitmap = d1cbl.f6rOkeW;
                    if (intBitsToFloat <= bitmap.getWidth()) {
                    }
                }
                c = ' ';
                f = f8;
                d1cbl = EffectDef_a21.ETXmI((int) (ceil >> (c == true ? 1L : 0L)), (int) (ceil & 4294967295L), i);
                pEyeilhN43.f6rOkeW = d1cbl;
                yU2hfiI = EffectDef_b22.ezDzCv6(d1cbl);
                pEyeilhN43.whjgU = yU2hfiI;
                c3 = c;
                iPZeZUvD1 = pEyeilhN43.ezDzCv6;
                if (iPZeZUvD1 == null) {
                }
                un0Var = iPZeZUvD1.AAWjF6fH;
                pUn1Sv9b pun1sv9b22 = iPZeZUvD1.ADIKda;
                long w1oFEcp822 = EffectDef_VVuLd.w1oFEcp8(ceil);
                bf7HG layoutDirection22 = l1ghd0sf.ADIKda.getLayoutDirection();
                RIs4oPKOG rIs4oPKOG22 = pun1sv9b22.f6rOkeW;
                char c422 = c3;
                bf7HG bf7hg22 = pun1sv9b22.whjgU;
                aj7olK aj7olk22 = pun1sv9b22.ezDzCv6;
                IPZeZUvD1 iPZeZUvD1222 = iPZeZUvD1;
                long j322 = pun1sv9b22.ul9uLJUM;
                pun1sv9b22.f6rOkeW = l1ghd0sf;
                pun1sv9b22.whjgU = layoutDirection22;
                pun1sv9b22.ezDzCv6 = yU2hfiI;
                pun1sv9b22.ul9uLJUM = w1oFEcp822;
                yU2hfiI.HFMOOd6dn();
                GH189hEdB.IexGxNR(iPZeZUvD1222, FLGa5.whjgU, 0L, w1oFEcp822, TimelineKeyframeEngine.ezDzCv6, null, 58);
                f2 = -f;
                f3 = -UI_f7;
                ((UI_UCRH6ME) un0Var.AAWjF6fH).wG8XtF(f2, f3);
                break;
            case 7:
                ((yw3oPFkX) obj2).invoke(Float.valueOf((((Float) obj).floatValue() * 0.4f) + 0.4f));
                return rHta768t;
            case 8:
                dKlOwe dklowe = (dKlOwe) obj;
                dklowe.getClass();
                Wmv8ZlS9u wmv8ZlS9u = (Wmv8ZlS9u) dklowe;
                wmv8ZlS9u.kYyJL6z = true;
                wmv8ZlS9u.LjzdkTaiR.invoke((ve0l8Zy8R) obj2);
                PoseTrack_uoUWWh.QVd7WzeM(wmv8ZlS9u);
                return Boolean.FALSE;
            case 9:
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) obj2;
                dKlOwe dklowe2 = (dKlOwe) obj;
                if (!tXEfk3.ADIKda) {
                    dklowe2.getClass();
                    break;
                }
                z2 = true;
                tXEfk3.ADIKda = z2;
                return Boolean.valueOf(!z2);
            case 10:
                int intValue = ((Integer) obj).intValue();
                String str = (String) BVWVeKmIb.rhcemTaC((ArrayList) ((wCsRb) obj2).ezDzCv6, intValue);
                return str == null ? String.valueOf(intValue) : str;
            case 11:
                NwW454 nwW454 = (NwW454) obj;
                ((PoseTrack_xiegq) obj2).invoke(nwW454, Float.valueOf(Float.intBitsToFloat((int) (EffectDef_AzTh91e.udFZ2CUi(nwW454, false) & 4294967295L))));
                nwW454.f6rOkeW();
                return rHta768t;
            case 12:
                ((HSWWpyqj) obj).getClass();
                return new tG95z(9, (zsgyfLsog) obj2);
            case 13:
                ((HSWWpyqj) obj).getClass();
                return new tG95z(10, (SYuLGLV8) obj2);
            case 14:
                Context context = (Context) obj;
                context.getClass();
                TextureView textureView = new TextureView(context);
                textureView.setOpaque(true);
                textureView.setSurfaceTextureListener(new NEtnY2(z2 ? 1 : 0, (EAtHAUGGw) obj2));
                return textureView;
            case 15:
                HCC68jVF hCC68jVF = (HCC68jVF) obj;
                hCC68jVF.getClass();
                ((lxAbHO9) obj2).l844Z.ADIKda(Timeline_lEaEuxc.v1apS(hCC68jVF).NypfFTf(hCC68jVF, true).ul9uLJUM);
                return rHta768t;
            case 16:
                IMuYOR86 iMuYOR86 = (IMuYOR86) obj;
                String str2 = ((IMuYOR86) obj2) == iMuYOR86 ? " > " : "   ";
                if (iMuYOR86 instanceof ovfyZe) {
                    sb = new StringBuilder("CommitTextCommand(text.length=");
                    ovfyZe ovfyze = (ovfyZe) iMuYOR86;
                    sb.append(ovfyze.f6rOkeW.AAWjF6fH.length());
                    sb.append(", newCursorPosition=");
                    i2 = ovfyze.whjgU;
                } else {
                    if (!(iMuYOR86 instanceof cldlIlB)) {
                        if (iMuYOR86 instanceof IrECbSdV) {
                            concat = ((IrECbSdV) iMuYOR86).toString();
                        } else if (iMuYOR86 instanceof arVviDp) {
                            concat = ((arVviDp) iMuYOR86).toString();
                        } else if (iMuYOR86 instanceof vg3Te) {
                            concat = ((vg3Te) iMuYOR86).toString();
                        } else if (iMuYOR86 instanceof a3E89WuSW) {
                            concat = ((a3E89WuSW) iMuYOR86).toString();
                        } else if (iMuYOR86 instanceof rXOYoBFek) {
                            concat = "FinishComposingTextCommand()";
                        } else if (iMuYOR86 instanceof KaysPLsWr) {
                            concat = "DeleteAllCommand()";
                        } else {
                            String f6rOkeW3 = DHsPDwe.f6rOkeW(iMuYOR86.getClass()).f6rOkeW();
                            if (f6rOkeW3 == null) {
                                f6rOkeW3 = "{anonymous EditCommand}";
                            }
                            concat = "Unknown EditCommand: ".concat(f6rOkeW3);
                        }
                        return str2.concat(concat);
                    }
                    sb = new StringBuilder("SetComposingTextCommand(text.length=");
                    cldlIlB cldlilb = (cldlIlB) iMuYOR86;
                    sb.append(cldlilb.f6rOkeW.AAWjF6fH.length());
                    sb.append(", newCursorPosition=");
                    i2 = cldlilb.whjgU;
                }
                concat = v9PYFr2V.LyrUgTu(sb, i2, ')');
                return str2.concat(concat);
            case 17:
                ((HSWWpyqj) obj).getClass();
                return new tG95z(15, (FvLGdRak) obj2);
            case 18:
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r, ((QUxeB8i) obj2).ezDzCv6());
                return rHta768t;
            case 19:
                List list = (List) obj;
                list.getClass();
                return DepthMeshTextureRenderer.yzolvGg(list, (jpJVk) obj2);
            case 20:
                t1 t1Var = (t1) obj2;
                LQRhjGo lQRhjGo = (LQRhjGo) obj;
                lQRhjGo.getClass();
                t1Var.getClass();
                ((DataModel_V5wTnZ) t1Var.yzolvGg).setValue(lQRhjGo);
                return rHta768t;
            case 21:
                x6BCUG x6bcug = (x6BCUG) obj2;
                dqe5KkZ dqe5kkz = (dqe5KkZ) obj;
                dqe5kkz.getClass();
                return dqe5KkZ.f6rOkeW(dqe5kkz, x6bcug.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, x6bcug.UgSSdblux, x6bcug.ul9uLJUM, x6bcug.l844Z, 0.2f, x6bcug.HFMOOd6dn, null, null, 6206);
            case 22:
                ((HSWWpyqj) obj).getClass();
                return new tG95z(17, (BRbRmh4) obj2);
            case 23:
                String str3 = (String) obj;
                str3.getClass();
                return ((r6tv99dhV) obj2).QVd7WzeM(str3);
            case 24:
                DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) obj;
                ghiqyibc.getClass();
                return Boolean.valueOf(EffectDef_kpF3wsvz.efpUr(ghiqyibc.ADIKda, ((MnRVUi) obj2).f6rOkeW));
            case 25:
                QM13DLl5f qM13DLl5f = (QM13DLl5f) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float JYycKj = (gH189hEdB.JYycKj(9.0f) / 2.0f) + gH189hEdB.JYycKj(2.0f);
                float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f;
                float JYycKj2 = gH189hEdB.JYycKj(3.5f);
                float[] fArr = {-JYycKj2, TimelineKeyframeEngine.ezDzCv6, JYycKj2};
                for (char c5 = 3; i4 < c5; c5 = 3) {
                    GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.l844Z, gH189hEdB.JYycKj(f4), (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(fArr[i4] + intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                    i4++;
                    fArr = fArr;
                    f4 = 1.0f;
                }
                EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, 0L, (Float.floatToRawIntBits(gH189hEdB.JYycKj(9.0f) + gH189hEdB.JYycKj(2.0f)) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - ((int) (qM13DLl5f.ezDzCv6 & 4294967295L))) / 2.0f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                return rHta768t;
            case 26:
                ((vvBYCvMfL) obj2).HFMOOd6dn.invoke((String) obj);
                return rHta768t;
            case 27:
                int[] iArr = (int[]) obj;
                iArr.getClass();
                ((GLRender_lntaN) obj2).l844Z.whjgU(iArr.length, iArr);
                return rHta768t;
            case 28:
                int intValue2 = ((Integer) obj).intValue();
                String str4 = (String) BVWVeKmIb.rhcemTaC(((wu9T8MQ) obj2).HFMOOd6dn, intValue2);
                return str4 == null ? String.valueOf(intValue2) : str4;
            default:
                ve0l8Zy8R ve0l8zy8r2 = (ve0l8Zy8R) obj;
                ve0l8zy8r2.getClass();
                PoseTrack_OftZSR.whjgU(ve0l8zy8r2, ((KOgPpo) obj2).l844Z() ? "Lens Flare light and center handles. Drag to adjust; pinch to zoom." : "Exposure area handles. Drag to adjust; use the sliders for precise values.");
                return rHta768t;
        }
    }

    public /* synthetic */ Graphics_EvuP78JL3(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }
}
