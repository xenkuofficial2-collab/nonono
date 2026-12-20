package defpackage;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.foundation.selection.BJ6if9D7;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_mkhcLAB {
    public static Boolean ETXmI;
    public static Boolean K9OlLG;
    public static Boolean LyrUgTu;
    public static PKZt48 O6GpiiET;
    public static PKZt48 QVd7WzeM;
    public static Boolean VqSO4Lt;
    public static PKZt48 qLct9R1Ik;
    public static PKZt48 rGxYDgGQl;
    public static PKZt48 rj2oTU;
    public static Boolean wZgCypW;
    public static Boolean yzolvGg;
    public static final int[] f6rOkeW = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] whjgU = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] ezDzCv6 = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] ul9uLJUM = {R.attr.name, R.attr.pathData};
    public static final PoseTrack_I5TUgJER l844Z = new PoseTrack_I5TUgJER(new EffectDef_XjXER(14), false, 1404686135);
    public static final float[] UgSSdblux = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.5f, 0.5f, 0.5f, 1.0f, 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 0.5f, 1.0f, 1.0f, 1.0f};
    public static final h7SNN HFMOOd6dn = h7SNN.O6GpiiET;
    public static final Graphics_eUIIUBuip pCMOplmOO = new Graphics_eUIIUBuip(20);
    public static final MLInfer_p40 ADIKda = new MLInfer_p40(10);
    public static final ak0 AAWjF6fH = new ak0(17);

    public static izwHodxG A05T2PMh(int i, List list, int i2) {
        list.getClass();
        SEssj JDp16 = JDp16((TIe1hOChq) list.get(i), i2);
        float[] ul9uLJUM2 = JDp16.ul9uLJUM();
        float UgSSdblux2 = SEssj.UgSSdblux(vgE25n5N.hnbcH(ul9uLJUM2) / 2.0f, ul9uLJUM2);
        return new izwHodxG(UgSSdblux2, TimelineKeyframeEngine.ezDzCv6, JDp16.HFMOOd6dn(UgSSdblux2), JDp16.pCMOplmOO(UgSSdblux2), i, i2);
    }

    public static final void AAWjF6fH(int i, int i2, long j, PoseTrack_A9wpCYS a9wpCYS, xxxBs8 xxxbs8) {
        int i3;
        a9wpCYS.tGbU5au(1039696914);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.l844Z(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            boolean Ads_z = ((i3 & Token.DOT) == 32) | ((i3 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new MjRjj7V(j, i, i4);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, (i3 >> 6) & 14);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new EMnjO(i, j, xxxbs8, i2);
        }
    }

    public static QdZT73 ABtCvv(List list) {
        int i;
        list.getClass();
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            QdZT73 qdZT73 = (QdZT73) it.next();
            int[] iArr = qdZT73.f6rOkeW;
            float[] fArr = qdZT73.whjgU;
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i3 + 1;
                int i5 = i3 * 6;
                Integer valueOf = Integer.valueOf(iArr[i2]);
                Object obj = hashMap.get(valueOf);
                if (obj == null) {
                    obj = vgE25n5N.oi1me3gJ(i5, i5 + 6, fArr);
                    hashMap.put(valueOf, obj);
                }
                float[] fArr2 = (float[]) obj;
                for (int i6 = 0; i6 < 3; i6++) {
                    int i7 = i5 + i6;
                    fArr2[i6] = Math.min(fArr2[i6], fArr[i7]);
                    int Ads_i8 = i6 + 3;
                    fArr2[Ads_i8] = Math.max(fArr2[Ads_i8], fArr[i7 + 3]);
                }
                i2++;
                i3 = i4;
            }
        }
        Set keySet = hashMap.keySet();
        keySet.getClass();
        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(BVWVeKmIb.kpJ6UDC(keySet));
        float[] fArr3 = new float[VlVBNV4cW.length * 6];
        int length2 = VlVBNV4cW.length;
        int UI_i9 = 0;
        while (i < length2) {
            vgE25n5N.vm8bbaTX(UI_i9 * 6, 12, (float[]) P70L5.EdgpIq(Integer.valueOf(VlVBNV4cW[i]), hashMap), fArr3);
            i++;
            UI_i9++;
        }
        return new QdZT73(VlVBNV4cW, fArr3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x03df, code lost:
    
        if (r3 == r45) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(final Model3D_eCfmV ecfmv, final dLG4I dlg4i, final dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        Model3D_eCfmV ecfmv2;
        dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        PoseTrack_gUo9vfan guo9vfan;
        boolean Ads_z;
        vIMA6 vima6;
        int i2;
        ss1 ss1Var;
        boolean z2;
        boolean z3;
        clnTCv2M clntcv2m;
        PoseTrack_A9wpCYS a9wpCYS3;
        clnTCv2M clntcv2m2;
        vIMA6 vima62;
        ss1 ss1Var2;
        boolean Ads_z4;
        String str;
        vIMA6 vima63;
        ss1 ss1Var3;
        PoseTrack_A9wpCYS a9wpCYS4;
        PoseTrack_A9wpCYS a9wpCYS5;
        ?? r10;
        Object obj;
        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS;
        PoseTrack_gUo9vfan guo9vfan2 = ecfmv.ul9uLJUM;
        a9wpCYS6.tGbU5au(224178188);
        int i3 = i | (a9wpCYS6.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS6.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS6.ADIKda(dlg4i2) ? 256 : Token.CATCH);
        if (a9wpCYS6.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            vIMA6 vima64 = guo9vfan2.v1apS;
            if (vima64 == null) {
                v1apS = a9wpCYS6.v1apS();
                if (v1apS != null) {
                    final int i4 = 0;
                    hZG6iE9 = new HZG6iE9(ecfmv, dlg4i, dlg4i2, i, i4) { // from class: RLgcn79W
                        public final /* synthetic */ Model3D_eCfmV AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ dLG4I ETXmI;
                        public final /* synthetic */ dLG4I QVd7WzeM;

                        {
                            this.ADIKda = i4;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i5 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            dLG4I dlg4i4 = this.ETXmI;
                            dLG4I dlg4i5 = this.QVd7WzeM;
                            Model3D_eCfmV ecfmv3 = this.AAWjF6fH;
                            PoseTrack_A9wpCYS a9wpCYS7 = (PoseTrack_A9wpCYS) obj2;
                            ((Integer) obj3).getClass();
                            switch (i5) {
                                case 0:
                                    EffectDef_mkhcLAB.ADIKda(ecfmv3, dlg4i5, dlg4i4, a9wpCYS7, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                                    break;
                                default:
                                    EffectDef_mkhcLAB.ADIKda(ecfmv3, dlg4i5, dlg4i4, a9wpCYS7, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            boolean z5 = vima64.AAWjF6fH;
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS6.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Timeline_L4D3H2.lfEweIeJ(clntcv2m3.mswfT2(), null, a9wpCYS6, 0, 2);
            qkDvyY qkdvyy = vima64.wZgCypW;
            ss1 ss1Var4 = FIgRr.f6rOkeW;
            if (qkdvyy != null) {
                a9wpCYS6.rinpGNjq6(686884894);
                l844Z(ecfmv, vima64, qkdvyy, dlg4i, a9wpCYS6, (i3 & 14) | ((i3 << 6) & 7168));
                a9wpCYS6.VqSO4Lt(false);
                vima62 = vima64;
                ss1Var2 = ss1Var4;
                i2 = i3;
                r10 = 0;
                clntcv2m2 = clntcv2m3;
                Ads_z = true;
            } else {
                a9wpCYS6.rinpGNjq6(-181309253);
                boolean z6 = guo9vfan2.O6GpiiET != null;
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS6, 48);
                boolean z7 = z6;
                int hashCode = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS6.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, Ag92vGOx1.f6rOkeW);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS6.WfEYtijf();
                if (a9wpCYS6.w1oFEcp8) {
                    a9wpCYS6.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS6.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS6, hashCode, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, aeKBw8qF.ul9uLJUM, hnbcH);
                Timeline_L4D3H2.O6GpiiET(clntcv2m3.epIdBdx(), a9wpCYS6, 0);
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(clntcv2m3.UX4QT(false), clntcv2m3.UX4QT(true));
                int i5 = (!z5 || z7) ? 0 : 1;
                boolean ADIKda2 = ((i3 & Token.DOT) == 32) | a9wpCYS6.ADIKda(ecfmv);
                Object NypfFTf = a9wpCYS6.NypfFTf();
                Object obj2 = NypfFTf;
                if (ADIKda2 || NypfFTf == ss1Var4) {
                    BcSwqHyw bcSwqHyw = new BcSwqHyw(dlg4i, ecfmv, 3);
                    a9wpCYS6.IlzY9q(bcSwqHyw);
                    obj2 = bcSwqHyw;
                }
                Timeline_L4D3H2.ul9uLJUM(w1oFEcp8, i5, (dLG4I) obj2, !z7, a9wpCYS6, 0, 0);
                a9wpCYS6.VqSO4Lt(true);
                if (z5) {
                    a9wpCYS6.rinpGNjq6(686905246);
                    String b8aw51l = clntcv2m3.b8aw51l(ecfmv.tbvUv().ul9uLJUM.name());
                    if (b8aw51l == null) {
                        a9wpCYS6.rinpGNjq6(-180773853);
                        a9wpCYS6.VqSO4Lt(false);
                        guo9vfan = guo9vfan2;
                        Ads_z = true;
                        vima6 = vima64;
                        i2 = i3;
                        ss1Var = ss1Var4;
                        z2 = false;
                        z3 = z5;
                        clntcv2m = clntcv2m3;
                        a9wpCYS3 = a9wpCYS6;
                    } else {
                        a9wpCYS6.rinpGNjq6(-180773852);
                        i2 = i3;
                        z3 = z5;
                        Ads_z = true;
                        vima6 = vima64;
                        ss1Var = ss1Var4;
                        clntcv2m = clntcv2m3;
                        guo9vfan = guo9vfan2;
                        PoseTrack_SOH0xex.whjgU(b8aw51l, null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                        PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
                        z2 = false;
                        a9wpCYS7.VqSO4Lt(false);
                        a9wpCYS3 = a9wpCYS7;
                    }
                } else {
                    guo9vfan = guo9vfan2;
                    Ads_z = true;
                    vima6 = vima64;
                    i2 = i3;
                    ss1Var = ss1Var4;
                    z2 = false;
                    z3 = z5;
                    clntcv2m = clntcv2m3;
                    a9wpCYS6.rinpGNjq6(-182967722);
                    a9wpCYS3 = a9wpCYS6;
                }
                a9wpCYS3.VqSO4Lt(z2);
                if (z3) {
                    boolean z8 = z2;
                    vIMA6 vima65 = vima6;
                    clntcv2m2 = clntcv2m;
                    List<wrznDVW> list = ecfmv.f6rOkeW.f6rOkeW;
                    list.getClass();
                    vIMA6 vima66 = guo9vfan.v1apS;
                    if (vima66 != null && (str = vima66.pCMOplmOO) != null && !list.isEmpty()) {
                        for (wrznDVW wrzndvw : list) {
                            if (EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, str)) {
                                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                                if ((bR5hKZl9 instanceof dqe5KkZ) || (bR5hKZl9 instanceof I3SCFW)) {
                                    a9wpCYS3.rinpGNjq6(-180426807);
                                    Timeline_L4D3H2.ETXmI(clntcv2m2.zTIv1eG8Y(), null, a9wpCYS3, z8 ? 1 : 0, 2);
                                    if (dlg4i2 == null) {
                                        a9wpCYS3.rinpGNjq6(-180352160);
                                        a9wpCYS3.VqSO4Lt(z8);
                                        ss1Var3 = ss1Var;
                                        vima63 = vima65;
                                        a9wpCYS4 = a9wpCYS3;
                                    } else {
                                        a9wpCYS3.rinpGNjq6(-180352159);
                                        String lwpHdgN8 = clntcv2m2.lwpHdgN8();
                                        vima63 = vima65;
                                        boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(dlg4i2) | a9wpCYS3.ADIKda(vima63);
                                        Object NypfFTf2 = a9wpCYS3.NypfFTf();
                                        ss1Var3 = ss1Var;
                                        Object obj3 = NypfFTf2;
                                        if (HFMOOd6dn2 || NypfFTf2 == ss1Var3) {
                                            Q4tmNhX q4tmNhX = new Q4tmNhX(dlg4i2, 4, vima63);
                                            a9wpCYS3.IlzY9q(q4tmNhX);
                                            obj3 = q4tmNhX;
                                        }
                                        Timeline_L4D3H2.f6rOkeW(lwpHdgN8, (OeH2scV0n) obj3, false, null, false, a9wpCYS, 0, 28);
                                        PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS;
                                        a9wpCYS8.VqSO4Lt(z8);
                                        a9wpCYS4 = a9wpCYS8;
                                    }
                                    a9wpCYS4.VqSO4Lt(z8);
                                    vima62 = vima63;
                                    ss1Var2 = ss1Var3;
                                    a9wpCYS5 = a9wpCYS4;
                                    Ads_z4 = z8;
                                }
                            }
                            vima65 = vima65;
                            ss1Var = ss1Var;
                        }
                    }
                    ss1 ss1Var5 = ss1Var;
                    vIMA6 vima67 = vima65;
                    a9wpCYS3.rinpGNjq6(-180251378);
                    vima62 = vima67;
                    ss1Var2 = ss1Var5;
                    PoseTrack_SOH0xex.whjgU(clntcv2m2.yKqBu(), null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS;
                    Ads_z4 = false;
                    a9wpCYS9.VqSO4Lt(false);
                    a9wpCYS5 = a9wpCYS9;
                } else {
                    a9wpCYS3.rinpGNjq6(-180656424);
                    vIMA6 vima68 = vima6;
                    clnTCv2M clntcv2m4 = clntcv2m;
                    clntcv2m2 = clntcv2m4;
                    PoseTrack_SOH0xex.whjgU(clntcv2m4.d15MIt(vima68.ADIKda, vima68.HFMOOd6dn), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS;
                    Ads_z4 = false;
                    Timeline_L4D3H2.ETXmI(clntcv2m2.A3Za5KB(), null, a9wpCYS10, 0, 2);
                    a9wpCYS10.VqSO4Lt(false);
                    ss1Var2 = ss1Var;
                    vima62 = vima68;
                    a9wpCYS5 = a9wpCYS10;
                }
                a9wpCYS5.VqSO4Lt(Ads_z4);
                r10 = Ads_z4;
            }
            int i6 = (i2 & 14) | 48 | ((i2 << 3) & 896);
            Timeline_L4D3H2.v1apS(ecfmv, "shape:depth", dlg4i, clntcv2m2.hulq3(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i6, 16);
            Timeline_L4D3H2.v1apS(ecfmv, "shape:bevel", dlg4i, clntcv2m2.cj4w5rcop(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i6, 16);
            ecfmv2 = ecfmv;
            dlg4i3 = dlg4i;
            PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS;
            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(Model3D_kWqxv.whjgU);
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
            Iterator it = udFZ2CUi.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                } else {
                    arrayList.add(clntcv2m2.mQcgmB(vga4y9fVar.nextInt()));
                }
            }
            clnTCv2M clntcv2m5 = clntcv2m2;
            vIMA6 vima69 = vima62;
            int indexOf = Model3D_kWqxv.whjgU.indexOf(vima69.UgSSdblux);
            boolean ADIKda3 = a9wpCYS11.ADIKda(ecfmv2) | ((i2 & Token.DOT) == 32 ? Ads_z : r10) | a9wpCYS11.ADIKda(vima69);
            Object NypfFTf3 = a9wpCYS11.NypfFTf();
            if (!ADIKda3) {
                obj = NypfFTf3;
            }
            f1nT5 f1nt5 = new f1nT5(23, dlg4i3, ecfmv2, vima69);
            a9wpCYS11.IlzY9q(f1nt5);
            obj = f1nt5;
            Timeline_L4D3H2.ul9uLJUM(arrayList, indexOf, (dLG4I) obj, false, a9wpCYS11, 0, 8);
            Timeline_L4D3H2.ETXmI(clntcv2m5.wjegx6Q(), null, a9wpCYS11, r10, 2);
            a9wpCYS2 = a9wpCYS11;
        } else {
            ecfmv2 = ecfmv;
            dlg4i3 = dlg4i;
            a9wpCYS6.VIhQS3();
            a9wpCYS2 = a9wpCYS6;
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i7 = 1;
            final dLG4I dlg4i4 = dlg4i3;
            final Model3D_eCfmV ecfmv3 = ecfmv2;
            hZG6iE9 = new HZG6iE9(ecfmv3, dlg4i4, dlg4i2, i, i7) { // from class: RLgcn79W
                public final /* synthetic */ Model3D_eCfmV AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ dLG4I QVd7WzeM;

                {
                    this.ADIKda = i7;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj22, Object obj32) {
                    int UI_i52 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    dLG4I dlg4i42 = this.ETXmI;
                    dLG4I dlg4i5 = this.QVd7WzeM;
                    Model3D_eCfmV ecfmv32 = this.AAWjF6fH;
                    PoseTrack_A9wpCYS a9wpCYS72 = (PoseTrack_A9wpCYS) obj22;
                    ((Integer) obj32).getClass();
                    switch (UI_i52) {
                        case 0:
                            EffectDef_mkhcLAB.ADIKda(ecfmv32, dlg4i5, dlg4i42, a9wpCYS72, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                            break;
                        default:
                            EffectDef_mkhcLAB.ADIKda(ecfmv32, dlg4i5, dlg4i42, a9wpCYS72, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TIe1hOChq BeCsUfuE(List list, boolean Ads_z) {
        Object obj;
        if (list.isEmpty()) {
            return new TIe1hOChq(iSrlW8ZYG.ADIKda, Ads_z);
        }
        ArrayList arrayList = new ArrayList(list.size() + 1);
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            SEssj sEssj = null;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            SEssj sEssj2 = (SEssj) obj2;
            if (i > 0) {
                obj = list.get(i - 1);
            } else {
                if (Ads_z) {
                    obj = BVWVeKmIb.Kw4VCW3(list);
                }
                float f = sEssj2.f6rOkeW;
                float f2 = sEssj2.whjgU;
                float f3 = TimelineKeyframeEngine.ezDzCv6;
                float f4 = sEssj == null ? sEssj.l844Z - sEssj.HFMOOd6dn : 0.0f;
                if (sEssj == null) {
                    f3 = sEssj.UgSSdblux - sEssj.pCMOplmOO;
                }
                arrayList.add(new VlqFMIt(f, f2, f4, f3, sEssj2.ezDzCv6 - f, sEssj2.ul9uLJUM - f2, 64));
                i = i2;
            }
            sEssj = (SEssj) obj;
            float f5 = sEssj2.f6rOkeW;
            float f22 = sEssj2.whjgU;
            float f32 = TimelineKeyframeEngine.ezDzCv6;
            if (sEssj == null) {
            }
            if (sEssj == null) {
            }
            arrayList.add(new VlqFMIt(f5, f22, f4, f32, sEssj2.ezDzCv6 - f5, sEssj2.ul9uLJUM - f22, 64));
            i = i2;
        }
        if (!Ads_z) {
            SEssj sEssj3 = (SEssj) BVWVeKmIb.Kw4VCW3(list);
            float f6 = sEssj3.HFMOOd6dn;
            float UI_f7 = sEssj3.pCMOplmOO;
            arrayList.add(new VlqFMIt(f6, UI_f7, sEssj3.l844Z - f6, sEssj3.UgSSdblux - UI_f7, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.DOT));
        }
        return new TIe1hOChq(arrayList, Ads_z);
    }

    public static float[][] CaRhJh1(float f, float[] fArr) {
        float f2 = (1.0f - f) * 0.5f;
        float[][] fArr2 = new float[9][];
        for (int i = 0; i < 9; i++) {
            fArr2[i] = new float[2];
        }
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = i2 * 2;
            float[] fArr3 = UgSSdblux;
            float f3 = (fArr3[i3] * f) + f2;
            float f4 = (fArr3[i3 + 1] * f) + f2;
            float f5 = (fArr[7] * f4) + (fArr[3] * f3) + fArr[15];
            if (Math.abs(f5) > Float.MAX_VALUE || f5 <= 1.0E-4f) {
                return null;
            }
            float f6 = (fArr[4] * f4) + (fArr[0] * f3) + fArr[12];
            float UI_f7 = (fArr[5] * f4) + (fArr[1] * f3) + fArr[13];
            float[] fArr4 = fArr2[i2];
            fArr4[0] = H6OWkXZ5h.ezDzCv6(f6, f5, 0.5f, 0.5f);
            fArr4[1] = H6OWkXZ5h.ezDzCv6(UI_f7, f5, 0.5f, 0.5f);
        }
        return fArr2;
    }

    public static final PKZt48 DeqBrqJkz() {
        PKZt48 pKZt48 = qLct9R1Ik;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(11.0f, 15.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 11.0f, 7.0f, 2.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(11.99f, 2.0f);
        ol8hshfc.ul9uLJUM(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        ol8hshfc.ETXmI(4.47f, 10.0f, 9.99f, 10.0f);
        ol8hshfc.ul9uLJUM(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        ol8hshfc.QVd7WzeM(17.52f, 2.0f, 11.99f, 2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 20.0f);
        ol8hshfc.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.58f, -8.0f, -8.0f);
        ol8hshfc.ETXmI(3.58f, -8.0f, 8.0f, -8.0f);
        ol8hshfc.ETXmI(8.0f, 3.58f, 8.0f, 8.0f);
        ol8hshfc.ETXmI(-3.58f, 8.0f, -8.0f, 8.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        qLct9R1Ik = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x025a, code lost:
    
        if (defpackage.MediaCodec_L8WylxF6.v1apS(r13, 10).contains(java.lang.Integer.valueOf(r3)) == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x026a, code lost:
    
        if (r3 != 6) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0428, code lost:
    
        r0 = (java.lang.String) r10.invoke(defpackage.FrFCZD.IlzY9q(r0.whjgU, defpackage.sLWuc.UgSSdblux(r38)));
        r0.getClass();
        r5.add(new defpackage.wCsRb(UI_r6, r0, 1));
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0230, code lost:
    
        if (r3 != r15) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0237, code lost:
    
        r32 = r15;
        r3 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ETXmI(String str, int i, int i2, List list, List list2, Object obj, dLG4I dlg4i, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        ArrayList arrayList;
        int i4;
        dLG4I dlg4i2;
        wCsRb wcsrb;
        boolean Ads_z;
        boolean contains;
        int i5;
        int i6 = i2;
        a9wpCYS.tGbU5au(-815649548);
        int i7 = (i3 & 6) == 0 ? (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i7 |= a9wpCYS.l844Z(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= a9wpCYS.l844Z(i6) ? 256 : Token.CATCH;
        }
        if ((i3 & 3072) == 0) {
            i7 |= a9wpCYS.ADIKda(list) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i7 |= a9wpCYS.ADIKda(list2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i7 |= a9wpCYS.ADIKda(obj) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i3) == 0) {
            i7 |= a9wpCYS.ADIKda(dlg4i) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i7 |= a9wpCYS.UgSSdblux(j) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i7 |= a9wpCYS.UgSSdblux(j2) ? 67108864 : 33554432;
        }
        int Ads_i8 = i7;
        if (a9wpCYS.EdgpIq(Ads_i8 & 1, (Ads_i8 & 38347923) != 38347922)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                SLua6ZE sLua6ZE = new SLua6ZE(1, clntcv2m, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 19);
                a9wpCYS.IlzY9q(sLua6ZE);
                NypfFTf = sLua6ZE;
            }
            igZqu igzqu = (igZqu) NypfFTf;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
            for (Object obj2 : list) {
                linkedHashMap.put(((DzgBfVgY) obj2).getKey(), obj2);
            }
            dLG4I dlg4i3 = (dLG4I) igzqu;
            int UI_i9 = 1;
            dLG4I dlg4i4 = dlg4i3;
            int i10 = 4;
            PoseTrack_SOH0xex.whjgU(dlg4i3.invoke(sLWuc.f6rOkeW.get(i6)) + " · " + i, null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            ArrayList arrayList2 = sLWuc.UgSSdblux;
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                Object obj3 = null;
                if (i11 < size) {
                    Object obj4 = arrayList2.get(i11);
                    i11++;
                    uPO8W upo8w = (uPO8W) obj4;
                    List list3 = sLWuc.f6rOkeW;
                    Integer HFMOOd6dn2 = sLWuc.HFMOOd6dn(upo8w.f6rOkeW);
                    if (HFMOOd6dn2 != null && HFMOOd6dn2.intValue() == i) {
                        String str2 = upo8w.f6rOkeW;
                        str2.getClass();
                        Integer HFMOOd6dn3 = sLWuc.HFMOOd6dn(str2);
                        String A05T2PMh = HFMOOd6dn3 != null ? FrFCZD.A05T2PMh(String.valueOf(HFMOOd6dn3.intValue()).length() + UI_i9, str2) : null;
                        A05T2PMh.getClass();
                        Integer valueOf = Integer.valueOf(i10);
                        Integer valueOf2 = Integer.valueOf(UI_i9);
                        switch (A05T2PMh.hashCode()) {
                            case 85767:
                                if (A05T2PMh.equals("Var")) {
                                    Ads_z = MediaCodec_L8WylxF6.v1apS(valueOf, 6, 7, 8, 10, 12).contains(Integer.valueOf(i2));
                                    break;
                                }
                                Ads_z = true;
                                break;
                            case 2572945:
                                if (A05T2PMh.equals("Seed")) {
                                    Ads_z = MediaCodec_L8WylxF6.v1apS(6, 7, 8, 10, 12).contains(Integer.valueOf(i2));
                                    break;
                                }
                                Ads_z = true;
                                break;
                            case 2582602:
                                if (A05T2PMh.equals("Soft")) {
                                    contains = MediaCodec_L8WylxF6.v1apS(valueOf2, 2, 3, valueOf, 5, 6, 9, 11).contains(Integer.valueOf(i6));
                                    Ads_z = contains;
                                    break;
                                }
                                Ads_z = true;
                                break;
                            case 65298671:
                                if (A05T2PMh.equals("Count")) {
                                    contains = MediaCodec_L8WylxF6.v1apS(2, 6, 7, 8, 9, 10, 12).contains(Integer.valueOf(i6));
                                    Ads_z = contains;
                                    break;
                                }
                                Ads_z = true;
                                break;
                            case 79879644:
                                i5 = i10;
                                if (A05T2PMh.equals("Sides")) {
                                    if (i6 != 5) {
                                    }
                                    i10 = i5;
                                    Ads_z = true;
                                    break;
                                }
                                i10 = i5;
                                Ads_z = true;
                                break;
                            case 80778109:
                                i5 = i10;
                                if (A05T2PMh.equals("Thick")) {
                                    break;
                                }
                                i10 = i5;
                                Ads_z = true;
                                break;
                            case 2017705622:
                                if (A05T2PMh.equals("Chroma")) {
                                    i5 = i10;
                                    break;
                                }
                                Ads_z = true;
                                break;
                            default:
                                Ads_z = true;
                                break;
                        }
                        if (Ads_z) {
                            arrayList3.add(obj4);
                        }
                    }
                    i6 = i2;
                    UI_i9 = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj5 = arrayList3.get(i12);
                        i12++;
                        uPO8W upo8w2 = (uPO8W) obj5;
                        String str3 = upo8w2.f6rOkeW;
                        StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str, str3, "fx:", str, ":");
                        VqSO4Lt2.append(str3);
                        DzgBfVgY dzgBfVgY = (DzgBfVgY) linkedHashMap.get(VqSO4Lt2.toString());
                        if (dzgBfVgY != null) {
                            String IlzY9q = FrFCZD.IlzY9q(upo8w2.whjgU, sLWuc.UgSSdblux(i));
                            dlg4i2 = dlg4i4;
                            String str4 = (String) dlg4i2.invoke(IlzY9q);
                            str4.getClass();
                            wcsrb = new wCsRb(dzgBfVgY, str4, 1);
                        } else {
                            dlg4i2 = dlg4i4;
                            wcsrb = null;
                        }
                        if (wcsrb != null) {
                            arrayList4.add(wcsrb);
                        }
                        dlg4i4 = dlg4i2;
                    }
                    dLG4I dlg4i5 = dlg4i4;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            List list4 = ((xVEesW2p7) next).ul9uLJUM;
                            if (list4 == null || !list4.isEmpty()) {
                                Iterator it2 = list4.iterator();
                                while (it2.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) it2.next()).getKey(), x81uH1X.yzolvGg(str, "fx:", str, ":", sLWuc.ezDzCv6(i, "R")))) {
                                        obj3 = next;
                                    }
                                }
                            }
                        }
                    }
                    xVEesW2p7 xveesw2p7 = (xVEesW2p7) obj3;
                    if (xveesw2p7 == null) {
                        a9wpCYS.rinpGNjq6(1910214113);
                        a9wpCYS.VqSO4Lt(false);
                        arrayList = arrayList4;
                        i4 = 65520;
                    } else {
                        a9wpCYS.rinpGNjq6(1910214114);
                        String str5 = (String) dlg4i5.invoke("Color");
                        List<DzgBfVgY> list5 = xveesw2p7.ul9uLJUM;
                        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                        for (DzgBfVgY dzgBfVgY2 : list5) {
                            ArrayList arrayList6 = sLWuc.UgSSdblux;
                            int size3 = arrayList6.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                Object obj6 = arrayList6.get(i13);
                                i13++;
                                uPO8W upo8w3 = (uPO8W) obj6;
                                String str6 = upo8w3.f6rOkeW;
                                ArrayList arrayList7 = arrayList4;
                                StringBuilder VqSO4Lt3 = v9PYFr2V.VqSO4Lt(str, str6, "fx:", str, ":");
                                VqSO4Lt3.append(str6);
                                if (VqSO4Lt3.toString().equals(dzgBfVgY2.getKey())) {
                                    break;
                                } else {
                                    arrayList4 = arrayList7;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                            return;
                        }
                        arrayList = arrayList4;
                        i4 = 65520;
                        long j3 = xveesw2p7.whjgU;
                        OeH2scV0n oeH2scV0n = xveesw2p7.ezDzCv6;
                        DzgBfVgY dzgBfVgY3 = xveesw2p7.l844Z;
                        str5.getClass();
                        oeH2scV0n.getClass();
                        EffectDef_lr.whjgU(new xVEesW2p7(str5, j3, oeH2scV0n, arrayList5, dzgBfVgY3), obj, dlg4i, j, j2, a9wpCYS, (Ads_i8 >> 12) & 65520);
                        a9wpCYS.VqSO4Lt(false);
                    }
                    EffectDef_rFNUJbAal.ul9uLJUM(arrayList, obj, dlg4i, j, j2, null, 0, null, a9wpCYS, (Ads_i8 >> 12) & i4, 224);
                }
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new OF4w0o(str, i, i2, list, list2, obj, dlg4i, j, j2, i3);
        }
    }

    public static float EdgpIq(TIe1hOChq tIe1hOChq) {
        tIe1hOChq.getClass();
        int whjgU2 = tIe1hOChq.whjgU();
        float f = TimelineKeyframeEngine.ezDzCv6;
        for (int i = 0; i < whjgU2; i++) {
            f += vgE25n5N.hnbcH(JDp16(tIe1hOChq, i).ul9uLJUM());
        }
        return f;
    }

    public static final void HFMOOd6dn(String str, String str2, float f, dLG4I dlg4i, PZx69Wt pZx69Wt, boolean Ads_z, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-151375190);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS2.ul9uLJUM(f) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(pZx69Wt) ? 16384 : 8192) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 1048576 : 524288);
        if (a9wpCYS2.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            int i3 = Timeline_L4D3H2.whjgU;
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.AAWjF6fH(UgSSdblux2, 40.0f, TimelineKeyframeEngine.ezDzCv6, 2), kw71SC.whjgU(8.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Timeline_L4D3H2.O6GpiiET(str, a9wpCYS, i2 & 14);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
            long j = XcKdE5p6S.LjzdkTaiR;
            PoseTrack_jBGSIfX.f6rOkeW(f, dlg4i, layoutWeightElement, Ads_z, pZx69Wt, 0, oeH2scV0n, PoseTrack_Ecl51LNZV.l844Z(j, j, 0L, XcKdE5p6S.O6GpiiET, 0L, 0L, 0L, 0L, a9wpCYS, 1012), null, a9wpCYS, ((i2 >> 6) & 7294) | (i2 & 57344) | (i2 & 3670016), 288);
            PoseTrack_SOH0xex.whjgU(str2, K1RHrz.O6GpiiET(MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), 32.0f, TimelineKeyframeEngine.ezDzCv6, 2), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i2 >> 3) & 14) | 25008, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new xTq7RF(str, str2, f, dlg4i, pZx69Wt, Ads_z, oeH2scV0n, i);
        }
    }

    public static boolean IexGxNR(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static SEssj JDp16(TIe1hOChq tIe1hOChq, int i) {
        tIe1hOChq.getClass();
        List list = tIe1hOChq.f6rOkeW;
        VlqFMIt vlqFMIt = (VlqFMIt) list.get(i);
        VlqFMIt vlqFMIt2 = (VlqFMIt) list.get((i + 1) % list.size());
        float f = vlqFMIt.f6rOkeW;
        float f2 = vlqFMIt.whjgU;
        float f3 = f + vlqFMIt.l844Z;
        float f4 = f2 + vlqFMIt.UgSSdblux;
        float f5 = vlqFMIt2.f6rOkeW;
        float f6 = f5 + vlqFMIt2.ezDzCv6;
        float UI_f7 = vlqFMIt2.whjgU;
        return new SEssj(f, f2, f3, f4, f6, UI_f7 + vlqFMIt2.ul9uLJUM, f5, UI_f7);
    }

    public static final void Je7HgT(String str) {
        throw new ryLm9ErVE(ODAl9zR2E.QVd7WzeM, null, new VF0DVqz(str, null, null), 2);
    }

    public static final void K9OlLG(String str, String str2, long j, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        long j2;
        int i3;
        OeH2scV0n oeH2scV0n2;
        int i4;
        long j3;
        OeH2scV0n oeH2scV0n3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(687685040);
        int i5 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            j2 = j;
        } else {
            j2 = j;
            i3 = i5 | (a9wpCYS2.UgSSdblux(j2) ? 256 : Token.CATCH);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            oeH2scV0n2 = oeH2scV0n;
        } else {
            oeH2scV0n2 = oeH2scV0n;
            i4 = i3 | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 2048 : 1024);
        }
        if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & 1171) != 1170)) {
            long j4 = i6 != 0 ? XcKdE5p6S.BeCsUfuE : j2;
            OeH2scV0n oeH2scV0n4 = i7 != 0 ? null : oeH2scV0n2;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            OeH2scV0n oeH2scV0n5 = oeH2scV0n4;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f).l844Z(oeH2scV0n4 != null ? androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1, false, null, null, oeH2scV0n4, 15) : ag92vGOx1), 14.0f, 10.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.UgSSdblux, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            int Ads_i8 = i4;
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, (i4 & 14) | 24960, 0, 262122);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 12.0f));
            long j5 = j4;
            PoseTrack_SOH0xex.whjgU(str2, new LayoutWeightElement(1.0f, false), j5, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, new SZcY8lIx(2), 0L, 0, false, 0, 0, null, null, a9wpCYS2, ((Ads_i8 >> 3) & 14) | 1597440 | (Ads_i8 & 896), 0, 261032);
            a9wpCYS2 = a9wpCYS2;
            a9wpCYS2.VqSO4Lt(true);
            j3 = j5;
            oeH2scV0n3 = oeH2scV0n5;
        } else {
            a9wpCYS2.VIhQS3();
            j3 = j2;
            oeH2scV0n3 = oeH2scV0n2;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ImrV1Fo(str, str2, j3, oeH2scV0n3, i, i2);
        }
    }

    public static final void LjzdkTaiR(int i, PoseTrack_A9wpCYS a9wpCYS, boolean Ads_z) {
        boolean z2;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-664426863);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(14.0f)), 16.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi4);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
            xxxBs8 wZgCypW2 = K1RHrz.wZgCypW(ag92vGOx1, 64.0f);
            long j = Ads_z ? XcKdE5p6S.JDp16 : XcKdE5p6S.rGxYDgGQl;
            tjvwl tjvwlVar = kw71SC.f6rOkeW;
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(MediaCodec_X5PRUel.LyrUgTu(EffectDef_rFNUJbAal.K9OlLG(wZgCypW2, 2.0f, j, tjvwlVar), 4.0f), XcKdE5p6S.K9OlLG, tjvwlVar);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_q6Jrxn.LjzdkTaiR(), null, K1RHrz.wZgCypW(ag92vGOx1, 30.0f), Ads_z ? XcKdE5p6S.JDp16 : XcKdE5p6S.nxY6Wnl, a9wpCYS2, 432, 0);
            a9wpCYS2.VqSO4Lt(true);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 14.0f));
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg4);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                b4nhmkOZi = b4nhmkOZi4;
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi);
            } else {
                b4nhmkOZi = b4nhmkOZi4;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 48);
            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg5);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH4);
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m.MuLSpKL() : clntcv2m.ChjB7ipXE(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(19), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx1, 8.0f));
            v1apS(Ads_z, null, 0L, a9wpCYS, i2 & 14);
            z2 = Ads_z;
            a9wpCYS.VqSO4Lt(true);
            PoseTrack_SOH0xex.whjgU(z2 ? clntcv2m.Fll936DY() : clntcv2m.EyEjhLpAO(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), null, null, null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(17), 0, false, 0, 0, null, null, a9wpCYS, 24960, 48, 260074);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            z2 = Ads_z;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_McCPh7(i, 6, z2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0162, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.NypfFTf(), java.lang.Integer.valueOf(r13)) == false) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LyrUgTu(final HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        HZG6iE9 hZG6iE92;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object obj;
        boolean Ads_z;
        ArrayList arrayList;
        final int i2;
        DataModel_yluye yluyeVar;
        final HZG6iE9 hZG6iE93 = hZG6iE9;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.rGxYDgGQl;
        a9wpCYS3.tGbU5au(1447817253);
        int i3 = i | (a9wpCYS3.ADIKda(hZG6iE93) ? 4 : 2);
        byte Ads_b = 0;
        boolean z2 = true;
        if (a9wpCYS3.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            Object obj2 = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS3.ADIKda(obj2);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == obj3) {
                obj = obj3;
                NypfFTf = new SLua6ZE(1, obj2, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 21);
                a9wpCYS3.IlzY9q(NypfFTf);
            } else {
                obj = obj3;
            }
            igZqu igzqu = (igZqu) NypfFTf;
            ArrayList krCyMP = BVWVeKmIb.krCyMP(sLWuc.pCMOplmOO, 2);
            int size = krCyMP.size();
            int i4 = 0;
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
            while (i4 < size) {
                int i5 = i4 + 1;
                List list = (List) krCyMP.get(i4);
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                float f = 1.0f;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, z2, new EffectDef_bnwYWoiN(3, Ads_b)), rn7KVJ, a9wpCYS4, 6);
                int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
                msyZfDThs.whjgU.getClass();
                OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(oeH2scV0n);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi);
                }
                Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS4, hnbcH, aeKBw8qF.ul9uLJUM, -47546944, list);
                PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                while (true) {
                    if (!qLct9R1Ik2.hasNext()) {
                        break;
                    }
                    final uhcXuDzt0 uhcxudzt0 = (uhcXuDzt0) qLct9R1Ik2.next();
                    if (f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(new LayoutWeightElement(f <= Float.MAX_VALUE ? f : Float.MAX_VALUE, true), XcKdE5p6S.K9OlLG, kw71SC.whjgU(8.0f)), 6.0f);
                    gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
                    NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                    uTZMx f6rOkeW3 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS5, 0);
                    int hashCode2 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS5.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, LyrUgTu2);
                    msyZfDThs.whjgU.getClass();
                    igZqu igzqu2 = igzqu;
                    OeH2scV0n oeH2scV0n2 = aeKBw8qF.whjgU;
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.w1oFEcp8) {
                        a9wpCYS5.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi2, f6rOkeW3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
                    Rn7KVJ rn7KVJ2 = rn7KVJ;
                    if (a9wpCYS5.w1oFEcp8) {
                        arrayList = krCyMP;
                    } else {
                        arrayList = krCyMP;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS5, hashCode2, b4nhmkOZi4);
                    PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi5, hnbcH2);
                    xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    wiscaxPx wiscaxpx = new wiscaxPx(0);
                    int i6 = i3 & 14;
                    boolean ADIKda3 = (i6 == 4) | a9wpCYS5.ADIKda(uhcxudzt0);
                    Object NypfFTf2 = a9wpCYS5.NypfFTf();
                    if (ADIKda3 || NypfFTf2 == obj) {
                        i2 = 0;
                        NypfFTf2 = new OeH2scV0n() { // from class: DhI7e
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i7 = i2;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                uhcXuDzt0 uhcxudzt02 = uhcxudzt0;
                                HZG6iE9 hZG6iE94 = hZG6iE93;
                                switch (i7) {
                                    case 0:
                                        hZG6iE94.invoke(uhcxudzt02, Boolean.FALSE);
                                        break;
                                    default:
                                        hZG6iE94.invoke(uhcxudzt02, Boolean.TRUE);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS5.IlzY9q(NypfFTf2);
                    } else {
                        i2 = 0;
                    }
                    Object obj4 = obj;
                    xxxBs8 LyrUgTu3 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(UgSSdblux3, false, null, wiscaxpx, (OeH2scV0n) NypfFTf2, 11), 4.0f);
                    uTZMx f6rOkeW4 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS5, i2);
                    int i7 = size;
                    int hashCode3 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS5.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, LyrUgTu3);
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.w1oFEcp8) {
                        a9wpCYS5.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi2, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi3, yzolvGg4);
                    if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS5, hashCode3, b4nhmkOZi4);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, b4nhmkOZi5, hnbcH3);
                    List list2 = list;
                    Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                    ArrayList arrayList2 = arrayList;
                    PoseTrack_SOH0xex.whjgU((String) ((dLG4I) igzqu2).invoke(uhcxudzt0.whjgU), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 24960, 0, 262122);
                    xxxBs8 qLct9R1Ik3 = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ2, a9wpCYS6, 0);
                    int hashCode4 = Long.hashCode(a9wpCYS6.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS6.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS6, qLct9R1Ik3);
                    a9wpCYS6.WfEYtijf();
                    if (a9wpCYS6.w1oFEcp8) {
                        a9wpCYS6.ETXmI(oeH2scV0n2);
                    } else {
                        a9wpCYS6.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi2, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi3, yzolvGg5);
                    if (a9wpCYS6.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS6.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS6, hashCode4, b4nhmkOZi4);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS6, b4nhmkOZi5, hnbcH4);
                    a9wpCYS6.rinpGNjq6(2115702194);
                    List list3 = sLWuc.f6rOkeW;
                    Map map = uhcxudzt0.ezDzCv6;
                    final int Ads_i8 = 1;
                    yLL1s yll1s = new yLL1s(1, 12, 1);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = yll1s.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.QVd7WzeM) {
                            break;
                        }
                        int nextInt = vga4y9fVar.nextInt();
                        Float f2 = (Float) map.get(sLWuc.ezDzCv6(nextInt, "Type"));
                        int floatValue = f2 != null ? (int) f2.floatValue() : 0;
                        if (floatValue == 0) {
                            yluyeVar = null;
                        } else {
                            Integer valueOf = Integer.valueOf(floatValue);
                            Float f3 = (Float) map.get(sLWuc.ezDzCv6(nextInt, "R"));
                            Float valueOf2 = Float.valueOf(f3 != null ? f3.floatValue() : 1.0f);
                            Float f4 = (Float) map.get(sLWuc.ezDzCv6(nextInt, "G"));
                            Float valueOf3 = Float.valueOf(f4 != null ? f4.floatValue() : 1.0f);
                            Float f5 = (Float) map.get(sLWuc.ezDzCv6(nextInt, "B"));
                            yluyeVar = new DataModel_yluye(valueOf, new DataModel_ghIqyIBc(valueOf2, valueOf3, Float.valueOf(f5 != null ? f5.floatValue() : 1.0f)));
                        }
                        if (yluyeVar != null) {
                            arrayList3.add(yluyeVar);
                        }
                    }
                    int size2 = arrayList3.size();
                    for (int UI_i9 = 0; UI_i9 < size2; UI_i9++) {
                        DataModel_yluye yluyeVar2 = (DataModel_yluye) arrayList3.get(UI_i9);
                        int intValue = ((Number) yluyeVar2.ADIKda).intValue();
                        DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) yluyeVar2.AAWjF6fH;
                        AAWjF6fH(intValue, 0, Timeline_an1.ul9uLJUM(((Number) ghiqyibc.ADIKda).floatValue(), ((Number) ghiqyibc.AAWjF6fH).floatValue(), ((Number) ghiqyibc.QVd7WzeM).floatValue(), TimelineKeyframeEngine.ezDzCv6, 24), a9wpCYS6, K1RHrz.pCMOplmOO(new LayoutWeightElement(1.0f, true), 22.0f));
                    }
                    x81uH1X.qLct9R1Ik(a9wpCYS6, false, true, true);
                    boolean ADIKda4 = a9wpCYS6.ADIKda(uhcxudzt0) | (i6 == 4);
                    Object NypfFTf3 = a9wpCYS6.NypfFTf();
                    if (ADIKda4 || NypfFTf3 == obj4) {
                        NypfFTf3 = new OeH2scV0n() { // from class: DhI7e
                            @Override // defpackage.OeH2scV0n
                            public final Object f6rOkeW() {
                                int i72 = Ads_i8;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                uhcXuDzt0 uhcxudzt02 = uhcxudzt0;
                                HZG6iE9 hZG6iE94 = hZG6iE9;
                                switch (i72) {
                                    case 0:
                                        hZG6iE94.invoke(uhcxudzt02, Boolean.FALSE);
                                        break;
                                    default:
                                        hZG6iE94.invoke(uhcxudzt02, Boolean.TRUE);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        a9wpCYS6.IlzY9q(NypfFTf3);
                    }
                    EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf3, null, false, null, null, MediaCodec_X5PRUel.f6rOkeW(4.0f, 2), EffectDef_ahYTF0COw.ABtCvv(-1553182494, new ATyQ5Q(igzqu2, 2), a9wpCYS6), a9wpCYS, 817889280, 382);
                    PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
                    a9wpCYS7.VqSO4Lt(true);
                    f = 1.0f;
                    hZG6iE93 = hZG6iE9;
                    ag92vGOx1 = ag92vGOx12;
                    obj = obj4;
                    rn7KVJ = rn7KVJ2;
                    krCyMP = arrayList2;
                    size = i7;
                    list = list2;
                    igzqu = igzqu2;
                    a9wpCYS5 = a9wpCYS7;
                }
                float f6 = f;
                HZG6iE9 hZG6iE94 = hZG6iE93;
                float UI_f7 = f6;
                Rn7KVJ rn7KVJ3 = rn7KVJ;
                Object obj5 = obj;
                igZqu igzqu3 = igzqu;
                ArrayList arrayList4 = krCyMP;
                int i10 = size;
                a9wpCYS5.VqSO4Lt(false);
                if (list.size() == 1) {
                    a9wpCYS5.rinpGNjq6(-47514951);
                    if (UI_f7 <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    if (UI_f7 > Float.MAX_VALUE) {
                        UI_f7 = Float.MAX_VALUE;
                    }
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS5, new LayoutWeightElement(UI_f7, true));
                    Ads_z = 0;
                } else {
                    Ads_z = 0;
                    a9wpCYS5.rinpGNjq6(-1487547708);
                }
                a9wpCYS5.VqSO4Lt(Ads_z);
                a9wpCYS5.VqSO4Lt(true);
                Ads_b = Ads_z;
                z2 = true;
                hZG6iE93 = hZG6iE94;
                obj = obj5;
                rn7KVJ = rn7KVJ3;
                i4 = i5;
                krCyMP = arrayList4;
                size = i10;
                igzqu = igzqu3;
                a9wpCYS4 = a9wpCYS5;
            }
            hZG6iE92 = hZG6iE93;
            a9wpCYS2 = a9wpCYS4;
        } else {
            hZG6iE92 = hZG6iE93;
            a9wpCYS3.VIhQS3();
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new TQYlJ(i, hZG6iE92);
        }
    }

    public static final long NypfFTf(float f, float f2, float f3, float f4) {
        float[] fArr = {f, f2, f3};
        k9aSAXlAz k9asaxlaz = UI_exqX7Ra.f6rOkeW;
        return (Color.HSVToColor(fArr) & 16777215) | (EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f4 * 255.0f), 0, 255) << 24);
    }

    public static final void Nz1TwXGk(GH189hEdB gH189hEdB, float f) {
        float JYycKj = gH189hEdB.JYycKj(3.0f);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f), JYycKj + 1.0f, (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - JYycKj) - 1.0f);
        GH189hEdB.u7AVZt5(gH189hEdB, FLGa5.l844Z, (Float.floatToRawIntBits(gH189hEdB.JYycKj(1.5f)) << 32) | (Float.floatToRawIntBits(j8bBm6Bc - JYycKj) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - gH189hEdB.JYycKj(3.0f)) << 32) | (Float.floatToRawIntBits(JYycKj * 2.0f) & 4294967295L), (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(JYycKj) & 4294967295L), new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
    }

    public static final LinkedHashMap O6GpiiET(long j, String str, ArrayList arrayList) {
        str.getClass();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((DzgBfVgY) obj).getKey(), obj);
        }
        ArrayList arrayList2 = sLWuc.UgSSdblux;
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2 >= 16 ? ABtCvv2 : 16);
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            uPO8W upo8w = (uPO8W) obj2;
            String str2 = upo8w.f6rOkeW;
            DzgBfVgY dzgBfVgY = (DzgBfVgY) linkedHashMap.get(x81uH1X.yzolvGg(str2, "fx:", str, ":", str2));
            linkedHashMap2.put(str2, Float.valueOf(dzgBfVgY != null ? upo8w.whjgU(dzgBfVgY.ETXmI(j)) : upo8w.ezDzCv6));
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static final void QVd7WzeM(String str, List list, List list2, List list3, Object obj, dLG4I dlg4i, long j, long j2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        long j3;
        long j4;
        String str2;
        String str3;
        Object obj2;
        boolean Ads_z;
        int i2;
        List list4;
        String str4;
        ?? r0;
        String str5;
        PoseTrack_A9wpCYS a9wpCYS2;
        String str6 = str;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(730234590);
        int i3 = (i & 6) == 0 ? (a9wpCYS3.HFMOOd6dn(str6) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS3.ADIKda(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS3.ADIKda(list2) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS3.ADIKda(list3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS3.ADIKda(obj) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            dlg4i2 = dlg4i;
            i3 |= a9wpCYS3.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT;
        } else {
            dlg4i2 = dlg4i;
        }
        if ((1572864 & i) == 0) {
            j3 = j;
            i3 |= a9wpCYS3.UgSSdblux(j3) ? 1048576 : 524288;
        } else {
            j3 = j;
        }
        if ((12582912 & i) == 0) {
            j4 = j2;
            i3 |= a9wpCYS3.UgSSdblux(j4) ? 8388608 : 4194304;
        } else {
            j4 = j2;
        }
        int i4 = i3;
        if (a9wpCYS3.EdgpIq(i4 & 1, (i4 & 4793491) != 4793490)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS3.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new SLua6ZE(1, clntcv2m, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 18);
                a9wpCYS3.IlzY9q(NypfFTf);
            }
            QfjWaFuW1 qfjWaFuW1 = (igZqu) NypfFTf;
            Iterator it = list2.iterator();
            loop0: while (true) {
                str3 = "fx:";
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                List list5 = ((xVEesW2p7) obj2).ul9uLJUM;
                if (list5 == null || !list5.isEmpty()) {
                    Iterator it2 = list5.iterator();
                    while (it2.hasNext()) {
                        Object key = ((DzgBfVgY) it2.next()).getKey();
                        str6.getClass();
                        Iterator it3 = it;
                        if (EffectDef_kpF3wsvz.efpUr(key, "fx:" + str6 + ":colorR")) {
                            break loop0;
                        } else {
                            it = it3;
                        }
                    }
                }
                it = it;
            }
            xVEesW2p7 xveesw2p7 = (xVEesW2p7) obj2;
            int i5 = 65520;
            if (xveesw2p7 == null) {
                a9wpCYS3.rinpGNjq6(409739012);
                Ads_z = false;
            } else {
                Ads_z = false;
                a9wpCYS3.rinpGNjq6(409739013);
                EffectDef_lr.whjgU(xveesw2p7, obj, dlg4i2, j3, j4, a9wpCYS3, (i4 >> 9) & 65520);
            }
            a9wpCYS3.VqSO4Lt(Ads_z);
            List list6 = sLWuc.l844Z;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj3 : list6) {
                String str7 = ((uPO8W) obj3).pCMOplmOO;
                Object obj4 = linkedHashMap.get(str7);
                if (obj4 == null) {
                    obj4 = lwH0w.rj2oTU(str7, linkedHashMap);
                }
                ((List) obj4).add(obj3);
            }
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str8 = (String) entry.getKey();
                List list7 = (List) entry.getValue();
                if (str8 != null) {
                    a9wpCYS4.rinpGNjq6(-1205106015);
                    i2 = i5;
                    list4 = list7;
                    str5 = str3;
                    r0 = Ads_z;
                    str4 = str8;
                    PoseTrack_SOH0xex.whjgU((String) ((dLG4I) qfjWaFuW1).invoke(str8), MediaCodec_X5PRUel.qLct9R1Ik(Ag92vGOx1.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597872, 0, 262056);
                    a9wpCYS2 = a9wpCYS;
                } else {
                    i2 = i5;
                    list4 = list7;
                    str4 = str8;
                    r0 = Ads_z;
                    str5 = str3;
                    a9wpCYS4.rinpGNjq6(-1213536961);
                    a9wpCYS2 = a9wpCYS4;
                }
                a9wpCYS2.VqSO4Lt(r0);
                a9wpCYS2.rinpGNjq6(1675797023);
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list3) {
                    if (EffectDef_kpF3wsvz.efpUr(((vvBYCvMfL) obj5).whjgU, str4)) {
                        arrayList.add(obj5);
                    }
                }
                int size = arrayList.size();
                int i6 = r0;
                while (i6 < size) {
                    Object obj6 = arrayList.get(i6);
                    i6++;
                    EffectDef_t4.f6rOkeW((vvBYCvMfL) obj6, a9wpCYS2, r0);
                }
                a9wpCYS2.VqSO4Lt(r0);
                List list8 = list4;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                Iterator it4 = list8.iterator();
                while (it4.hasNext()) {
                    String str9 = ((uPO8W) it4.next()).f6rOkeW;
                    StringBuilder VqSO4Lt2 = v9PYFr2V.VqSO4Lt(str, str9, str5, str, ":");
                    VqSO4Lt2.append(str9);
                    arrayList2.add(VqSO4Lt2.toString());
                }
                String str10 = str5;
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : list) {
                    if (BVWVeKmIb.IlzY9q(veVFw0SX, ((DzgBfVgY) obj7).getKey())) {
                        arrayList3.add(obj7);
                    }
                }
                EffectDef_rFNUJbAal.ul9uLJUM(arrayList3, obj, dlg4i, j, j2, null, 0, null, a9wpCYS, (i4 >> 9) & i2, 224);
                a9wpCYS4 = a9wpCYS;
                Ads_z = r0;
                str6 = str;
                i5 = i2;
                str3 = str10;
            }
            str2 = str6;
        } else {
            str2 = str6;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new RLEJM0L7B(str2, list, list2, list3, obj, dlg4i, j, j2, i);
        }
    }

    public static final void QsFrG(float[] fArr, float[] fArr2) {
        float rDKpR1 = rDKpR1(0, 0, fArr2, fArr);
        float rDKpR12 = rDKpR1(0, 1, fArr2, fArr);
        float rDKpR13 = rDKpR1(0, 2, fArr2, fArr);
        float rDKpR14 = rDKpR1(0, 3, fArr2, fArr);
        float rDKpR15 = rDKpR1(1, 0, fArr2, fArr);
        float rDKpR16 = rDKpR1(1, 1, fArr2, fArr);
        float rDKpR17 = rDKpR1(1, 2, fArr2, fArr);
        float rDKpR18 = rDKpR1(1, 3, fArr2, fArr);
        float rDKpR19 = rDKpR1(2, 0, fArr2, fArr);
        float rDKpR110 = rDKpR1(2, 1, fArr2, fArr);
        float rDKpR111 = rDKpR1(2, 2, fArr2, fArr);
        float rDKpR112 = rDKpR1(2, 3, fArr2, fArr);
        float rDKpR113 = rDKpR1(3, 0, fArr2, fArr);
        float rDKpR114 = rDKpR1(3, 1, fArr2, fArr);
        float rDKpR115 = rDKpR1(3, 2, fArr2, fArr);
        float rDKpR116 = rDKpR1(3, 3, fArr2, fArr);
        fArr[0] = rDKpR1;
        fArr[1] = rDKpR12;
        fArr[2] = rDKpR13;
        fArr[3] = rDKpR14;
        fArr[4] = rDKpR15;
        fArr[5] = rDKpR16;
        fArr[6] = rDKpR17;
        fArr[7] = rDKpR18;
        fArr[8] = rDKpR19;
        fArr[9] = rDKpR110;
        fArr[10] = rDKpR111;
        fArr[11] = rDKpR112;
        fArr[12] = rDKpR113;
        fArr[13] = rDKpR114;
        fArr[14] = rDKpR115;
        fArr[15] = rDKpR116;
    }

    public static final void UgSSdblux(umLoksz umloksz, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, qkDvyY qkdvyy) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl.getValue();
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.f6rOkeW(null);
        }
        bcoboemnl2.setValue(Integer.valueOf(((Number) bcoboemnl2.getValue()).intValue() + 1));
        int intValue = ((Number) bcoboemnl2.getValue()).intValue();
        bcoboemnl3.setValue(Boolean.TRUE);
        bcoboemnl.setValue(EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new XO9PCik(intValue, qkdvyy, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl2, bcoboemnl3, null), 3));
    }

    public static boolean UhKhm3qDn(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (ETXmI == null) {
            ETXmI = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        ETXmI.booleanValue();
        return tGbU5au(context) && EffectDef_t4.K9OlLG();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
    
        if (r0.matcher(r2).matches() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String VIhQS3(String str) {
        str.getClass();
        if (str.length() <= 80) {
            Pattern compile = Pattern.compile("[A-Za-z0-9_]+");
            compile.getClass();
        }
        str = null;
        return str == null ? "invalid identifier" : str;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public static final void VqSO4Lt(java.lang.String r61, java.util.List r62, java.util.List r63, java.util.List r64, java.lang.Object r65, defpackage.dLG4I r66, long r67, long r69, defpackage.dLG4I r71, boolean r72, defpackage.OeH2scV0n r73, defpackage.PoseTrack_A9wpCYS r74, int r75, int r76) {
        /*
            Method dump skipped, instructions count: 2764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_mkhcLAB.VqSO4Lt(java.lang.String, java.util.List, java.util.List, java.util.List, java.lang.Object, dLG4I, long, long, dLG4I, boolean, OeH2scV0n, PoseTrack_A9wpCYS, int, int):void");
    }

    public static final long YjE2wtb2(float f, long j, long j2, long j3) {
        int i;
        int i2;
        int i3;
        if (f <= 1.0f) {
            return 0L;
        }
        int i4 = (int) (j2 >> 32);
        if (i4 <= 0 || (i = (int) (j2 & 4294967295L)) <= 0 || (i2 = (int) (j3 >> 32)) <= 0 || (i3 = (int) (j3 & 4294967295L)) <= 0) {
            return j;
        }
        float f2 = i4;
        float f3 = i2;
        float f4 = i;
        float f5 = i3;
        float min = Math.min(f2 / f3, f4 / f5);
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, (((f3 * min) * f) - f2) / 2.0f);
        float max2 = Math.max(TimelineKeyframeEngine.ezDzCv6, (((f5 * min) * f) - f4) / 2.0f);
        return (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j >> 32)), -max, max)) << 32) | (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j & 4294967295L)), -max2, max2)) & 4294967295L);
    }

    public static final void efpUr(String str, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(2076906920);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, 10.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(Ads_z ? EffectDef_wMIEmhTEE.tbvUv() : EffectDef_merbN6e.rDKpR1(), null, K1RHrz.wZgCypW(ag92vGOx1, 18.0f), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.udFZ2CUi, a9wpCYS2, 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 10.0f));
            PoseTrack_SOH0xex.whjgU(str, null, XcKdE5p6S.BeCsUfuE, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (14 & i3) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            i2 = 1;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 1;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new zPJzo5g(i, i2, str, Ads_z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0da5  */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
    /* JADX WARN: Type inference failed for: r46v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r77v3 */
    /* JADX WARN: Type inference failed for: r77v4 */
    /* JADX WARN: Type inference failed for: r77v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(final long j, final dLG4I dlg4i, final List list, final dLG4I dlg4i2, final dLG4I dlg4i3, final OeH2scV0n oeH2scV0n, boolean Ads_z, xxxBs8 xxxbs8, final boolean z2, boolean z3, boolean Ads_z4, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2, final int i3) {
        int i4;
        boolean z5;
        dJrprtRJ djrprtrj;
        int i5;
        int i6;
        int i7;
        boolean z6;
        final xxxBs8 xxxbs82;
        final boolean z7;
        final boolean z8;
        final boolean z9;
        d1j8kzvbl v1apS;
        boolean z10;
        Object obj;
        int Ads_i8;
        int UI_i9;
        Long l;
        Ag92vGOx1 ag92vGOx1;
        ss1 ss1Var;
        dJrprtRJ djrprtrj2;
        boolean z11;
        boolean z12;
        byte Ads_b;
        Object obj2;
        xxxBs8 UgSSdblux2;
        xxxBs8 UgSSdblux3;
        xxxBs8 ezDzCv62;
        xxxBs8 whjgU2;
        bcOBOeMNL bcoboemnl;
        xxxBs8 ezDzCv63;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        DataModel_j7erPF j7erpf;
        bcOBOeMNL bcoboemnl5;
        xxxBs8 UgSSdblux4;
        xxxBs8 whjgU3;
        xxxBs8 ezDzCv64;
        xxxBs8 whjgU4;
        xxxBs8 UgSSdblux5;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        bcOBOeMNL bcoboemnl8;
        dJrprtRJ djrprtrj3;
        int i10;
        dJrprtRJ djrprtrj4;
        long j2;
        bcOBOeMNL bcoboemnl9;
        PoseTrack_A9wpCYS a9wpCYS2;
        byte b2;
        float f;
        xxxBs8 UgSSdblux6;
        xxxBs8 ezDzCv65;
        xxxBs8 whjgU5;
        PoseTrack_A9wpCYS a9wpCYS3;
        xxxBs8 whjgU6;
        long j3;
        Long l2;
        bcOBOeMNL bcoboemnl10;
        bcOBOeMNL bcoboemnl11;
        bcOBOeMNL bcoboemnl12;
        xxxBs8 whjgU7;
        xxxBs8 whjgU8;
        boolean z13;
        xxxBs8 ezDzCv66;
        dJrprtRJ djrprtrj5 = DepthMeshTextureRenderer.QVd7WzeM;
        dJrprtRJ djrprtrj6 = DepthMeshTextureRenderer.wZgCypW;
        dlg4i.getClass();
        list.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1058831352);
        if ((i & 6) == 0) {
            i4 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= a9wpCYS.ADIKda(list) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= a9wpCYS.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT;
        }
        int i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
            z5 = Ads_z;
        } else {
            z5 = Ads_z;
            if ((i & 1572864) == 0) {
                i4 |= a9wpCYS.pCMOplmOO(z5) ? 1048576 : 524288;
            }
        }
        int i12 = i3 & Token.CATCH;
        if (i12 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            djrprtrj = djrprtrj6;
            i4 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304;
            if ((i & 100663296) == 0) {
                i4 |= a9wpCYS.pCMOplmOO(z2) ? 67108864 : 33554432;
            }
            i5 = i3 & 512;
            if (i5 == 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                i4 |= a9wpCYS.pCMOplmOO(z3) ? 536870912 : 268435456;
            }
            i6 = i3 & 1024;
            if (i6 == 0) {
                i7 = 6;
            } else if ((i2 & 6) == 0) {
                i7 = i2 | (a9wpCYS.pCMOplmOO(Ads_z4) ? 4 : 2);
            } else {
                i7 = i2;
            }
            if ((i4 & 306783379) == 306783378 && (i7 & 3) == 2) {
                z6 = false;
                if (a9wpCYS.EdgpIq(i4 & 1, z6)) {
                    a9wpCYS.VIhQS3();
                    xxxbs82 = xxxbs8;
                    z7 = z3;
                    z8 = Ads_z4;
                    z9 = z5;
                } else {
                    boolean z14 = i11 != 0 ? false : z5;
                    Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 xxxbs83 = i12 != 0 ? ag92vGOx12 : xxxbs8;
                    int i13 = i4;
                    boolean z15 = i5 != 0 ? true : z3;
                    boolean z16 = i6 != 0 ? true : Ads_z4;
                    clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.whjgU());
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    ss1 ss1Var2 = FIgRr.f6rOkeW;
                    if (NypfFTf == ss1Var2) {
                        float[] fArr = new float[3];
                        z10 = z15;
                        k9aSAXlAz k9asaxlaz = UI_exqX7Ra.f6rOkeW;
                        Color.colorToHSV((int) (j | 4278190080L), fArr);
                        DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(fArr);
                        a9wpCYS.IlzY9q(Nz1TwXGk);
                        obj = Nz1TwXGk;
                    } else {
                        z10 = z15;
                        obj = NypfFTf;
                    }
                    bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) obj;
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    Object obj3 = NypfFTf2;
                    if (NypfFTf2 == ss1Var2) {
                        DataModel_j7erPF Nz1TwXGk2 = EffectDef_uz.Nz1TwXGk((j == 0 && z10) ? 1.0f : ((int) ((j >>> 24) & 255)) / 255.0f);
                        a9wpCYS.IlzY9q(Nz1TwXGk2);
                        obj3 = Nz1TwXGk2;
                    }
                    DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) obj3;
                    Object NypfFTf3 = a9wpCYS.NypfFTf();
                    Object obj4 = NypfFTf3;
                    if (NypfFTf3 == ss1Var2) {
                        DataModel_V5wTnZ Nz1TwXGk3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS.IlzY9q(Nz1TwXGk3);
                        obj4 = Nz1TwXGk3;
                    }
                    bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) obj4;
                    Long valueOf = Long.valueOf(j);
                    boolean z17 = ((i13 & 14) == 4) | ((i13 & 1879048192) == 536870912);
                    Object NypfFTf4 = a9wpCYS.NypfFTf();
                    if (z17 || NypfFTf4 == ss1Var2) {
                        Ads_i8 = 32;
                        UI_i9 = i13;
                        l = valueOf;
                        ag92vGOx1 = ag92vGOx12;
                        ss1Var = ss1Var2;
                        djrprtrj2 = djrprtrj;
                        boolean z18 = z10;
                        z11 = 1;
                        oJJRl ojjrl = new oJJRl(j, z18, bcoboemnl14, bcoboemnl13, j7erpf2, null);
                        z12 = z18;
                        a9wpCYS.IlzY9q(ojjrl);
                        NypfFTf4 = ojjrl;
                    } else {
                        z12 = z10;
                        ag92vGOx1 = ag92vGOx12;
                        UI_i9 = i13;
                        l = valueOf;
                        ss1Var = ss1Var2;
                        djrprtrj2 = djrprtrj;
                        z11 = 1;
                        Ads_i8 = 32;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf4, l);
                    boolean z19 = ((UI_i9 & 234881024) == 67108864 ? z11 : false) | ((UI_i9 & Token.DOT) == Ads_i8 ? z11 : false);
                    Object NypfFTf5 = a9wpCYS.NypfFTf();
                    ss1 ss1Var3 = ss1Var;
                    if (z19 || NypfFTf5 == ss1Var3) {
                        Ads_b = 0;
                        uMpvMK2yQ umpvmk2yq = new uMpvMK2yQ(dlg4i, z2, Ads_b);
                        a9wpCYS.IlzY9q(umpvmk2yq);
                        obj2 = umpvmk2yq;
                    } else {
                        Ads_b = 0;
                        obj2 = NypfFTf5;
                    }
                    bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl((dLG4I) obj2, a9wpCYS);
                    bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i3, a9wpCYS);
                    bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(z12), a9wpCYS);
                    long NypfFTf6 = NypfFTf(((float[]) bcoboemnl13.getValue())[Ads_b], ((float[]) bcoboemnl13.getValue())[z11], ((float[]) bcoboemnl13.getValue())[2], j7erpf2.HFMOOd6dn());
                    int i14 = FLGa5.LyrUgTu;
                    long u7AVZt5 = Model3D_ts1.u7AVZt5(((float[]) bcoboemnl13.getValue())[Ads_b], 1.0f);
                    UgSSdblux2 = K1RHrz.UgSSdblux(xxxbs83, 1.0f);
                    uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, z11, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 6);
                    int hashCode = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr = a9wpCYS.efpUr();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
                    KJ6awnFR5 QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(QVd7WzeM2);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi pCMOplmOO2 = H6OWkXZ5h.pCMOplmOO(a9wpCYS, f6rOkeW2, a9wpCYS, efpUr);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, pCMOplmOO2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH);
                    UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                    xxxBs8 pCMOplmOO3 = K1RHrz.pCMOplmOO(UgSSdblux3, 96.0f);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
                    int hashCode2 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr2 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO3);
                    KJ6awnFR5 f6rOkeW4 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW4);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH2 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW3, a9wpCYS, efpUr2);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, AAWjF6fH2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH2);
                    ezDzCv62 = K1RHrz.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
                    whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ezDzCv62, kw71SC.whjgU(10.0f)), u7AVZt5, EffectDef_vg0.l844Z);
                    xxxBs8 f6rOkeW5 = androidx.compose.foundation.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.f6rOkeW(whjgU2, as1.LyrUgTu(oq9Xze3p.w1oFEcp8(FLGa5.f6rOkeW(Model3D_ts1.qLct9R1Ik()), FLGa5.f6rOkeW(Model3D_ts1.VqSO4Lt())))), as1.K9OlLG(oq9Xze3p.w1oFEcp8(FLGa5.f6rOkeW(Model3D_ts1.VqSO4Lt()), FLGa5.f6rOkeW(Model3D_ts1.wZgCypW())), TimelineKeyframeEngine.ezDzCv6, 14));
                    boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl);
                    Object NypfFTf7 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf7 == ss1Var3) {
                        NypfFTf7 = new MI4BeLP(bcoboemnl13, bcoboemnl14, nxY6Wnl, j7erpf2, 0);
                        bcoboemnl = bcoboemnl13;
                        a9wpCYS.IlzY9q(NypfFTf7);
                    } else {
                        bcoboemnl = bcoboemnl13;
                    }
                    PoseTrack_ZCUPcB58w zCUPcB58w = new PoseTrack_ZCUPcB58w(1, (HZG6iE9) NypfFTf7);
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    xxxBs8 f6rOkeW6 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW5, rHta768t, zCUPcB58w);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                    int hashCode3 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr3 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW6);
                    KJ6awnFR5 f6rOkeW7 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW7);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi ADIKda2 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM2, a9wpCYS, efpUr3);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, ADIKda2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH3);
                    RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.ezDzCv6());
                    xxxBs8 l844Z2 = K1RHrz.l844Z(ag92vGOx1);
                    boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(rIs4oPKOG);
                    Object NypfFTf8 = a9wpCYS.NypfFTf();
                    Object obj5 = NypfFTf8;
                    if (HFMOOd6dn3 || NypfFTf8 == ss1Var3) {
                        PoseTrack_FNca4Px fNca4Px = new PoseTrack_FNca4Px(rIs4oPKOG, bcoboemnl, 0);
                        a9wpCYS.IlzY9q(fNca4Px);
                        obj5 = fNca4Px;
                    }
                    EffectDef_wUzRf.f6rOkeW(l844Z2, (dLG4I) obj5, a9wpCYS, 6);
                    a9wpCYS.rGxYDgGQl();
                    Ag92vGOx1 ag92vGOx13 = ag92vGOx1;
                    ezDzCv63 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx13, 22.0f), 1.0f);
                    xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(ezDzCv63, kw71SC.whjgU(11.0f));
                    yLL1s yll1s = new yLL1s(0, 6);
                    bcOBOeMNL bcoboemnl15 = bcoboemnl;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                    Iterator it = yll1s.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.hasNext()) {
                            break;
                        }
                        int nextInt = vga4y9fVar.nextInt();
                        int i15 = FLGa5.LyrUgTu;
                        arrayList.add(FLGa5.f6rOkeW(Model3D_ts1.u7AVZt5(nextInt * 60.0f, 1.0f)));
                    }
                    xxxBs8 f6rOkeW8 = androidx.compose.foundation.MediaCodec_X5PRUel.f6rOkeW(kYyJL6z, as1.K9OlLG(arrayList, TimelineKeyframeEngine.ezDzCv6, 14));
                    boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(nxY6Wnl);
                    Object NypfFTf9 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn4 || NypfFTf9 == ss1Var3) {
                        NypfFTf9 = new MI4BeLP(bcoboemnl15, bcoboemnl14, nxY6Wnl, j7erpf2, 1);
                        bcoboemnl2 = bcoboemnl15;
                        bcoboemnl3 = bcoboemnl14;
                        bcoboemnl4 = nxY6Wnl;
                        j7erpf = j7erpf2;
                        a9wpCYS.IlzY9q(NypfFTf9);
                    } else {
                        bcoboemnl4 = nxY6Wnl;
                        bcoboemnl2 = bcoboemnl15;
                        bcoboemnl3 = bcoboemnl14;
                        j7erpf = j7erpf2;
                    }
                    xxxBs8 f6rOkeW9 = PoseTrack_xSvDYbMr.f6rOkeW(f6rOkeW8, rHta768t, new PoseTrack_ZCUPcB58w(1, (HZG6iE9) NypfFTf9));
                    BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                    int hashCode4 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr4 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW9);
                    KJ6awnFR5 QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(msyZfDThs.whjgU, a9wpCYS);
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(QVd7WzeM3);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi ADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM3, a9wpCYS, efpUr4);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                        v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, ADIKda3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH4);
                    xxxBs8 l844Z3 = K1RHrz.l844Z(ag92vGOx13);
                    Object NypfFTf10 = a9wpCYS.NypfFTf();
                    Object obj6 = NypfFTf10;
                    if (NypfFTf10 == ss1Var3) {
                        QIjc9iU qIjc9iU = new QIjc9iU(bcoboemnl2, 7);
                        a9wpCYS.IlzY9q(qIjc9iU);
                        obj6 = qIjc9iU;
                    }
                    EffectDef_wUzRf.f6rOkeW(l844Z3, (dLG4I) obj6, a9wpCYS, 54);
                    a9wpCYS.rGxYDgGQl();
                    if (z2) {
                        a9wpCYS.rinpGNjq6(-887662490);
                        long ezDzCv67 = Timeline_an1.ezDzCv6(NypfFTf6 | 4278190080L);
                        ezDzCv66 = K1RHrz.ezDzCv6(K1RHrz.rj2oTU(ag92vGOx13, 22.0f), 1.0f);
                        xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(ezDzCv66, kw71SC.whjgU(11.0f));
                        boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(bcoboemnl4);
                        Object NypfFTf11 = a9wpCYS.NypfFTf();
                        Object obj7 = NypfFTf11;
                        if (HFMOOd6dn5 || NypfFTf11 == ss1Var3) {
                            MI4BeLP mI4BeLP = new MI4BeLP(j7erpf, bcoboemnl3, bcoboemnl4, bcoboemnl2);
                            a9wpCYS.IlzY9q(mI4BeLP);
                            obj7 = mI4BeLP;
                        }
                        bcoboemnl5 = bcoboemnl2;
                        xxxBs8 f6rOkeW10 = PoseTrack_xSvDYbMr.f6rOkeW(kYyJL6z2, rHta768t, new PoseTrack_ZCUPcB58w(1, (HZG6iE9) obj7));
                        BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                        int hashCode5 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                        SLvc5Mh efpUr5 = a9wpCYS.efpUr();
                        xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, f6rOkeW10);
                        KJ6awnFR5 f6rOkeW11 = aeKBw8qF.f6rOkeW();
                        a9wpCYS.WfEYtijf();
                        if (a9wpCYS.JDp16()) {
                            a9wpCYS.ETXmI(f6rOkeW11);
                        } else {
                            a9wpCYS.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda4 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM4, a9wpCYS, efpUr5);
                        if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS, hashCode5, ADIKda4);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH5);
                        xxxBs8 l844Z4 = K1RHrz.l844Z(ag92vGOx13);
                        boolean UgSSdblux7 = a9wpCYS.UgSSdblux(ezDzCv67);
                        Object NypfFTf12 = a9wpCYS.NypfFTf();
                        Object obj8 = NypfFTf12;
                        if (UgSSdblux7 || NypfFTf12 == ss1Var3) {
                            wBMUm wbmum = new wBMUm(ezDzCv67, j7erpf, 2);
                            a9wpCYS.IlzY9q(wbmum);
                            obj8 = wbmum;
                        }
                        EffectDef_wUzRf.f6rOkeW(l844Z4, (dLG4I) obj8, a9wpCYS, 6);
                        a9wpCYS.rGxYDgGQl();
                    } else {
                        bcoboemnl5 = bcoboemnl2;
                        a9wpCYS.rinpGNjq6(-897946988);
                    }
                    a9wpCYS.O6GpiiET();
                    a9wpCYS.rGxYDgGQl();
                    UgSSdblux4 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                    Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
                    wf0ukyY f6rOkeW12 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS, 54);
                    int hashCode6 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr6 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux4);
                    KJ6awnFR5 f6rOkeW13 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW13);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH3 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW12, a9wpCYS, efpUr6);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS, hashCode6, AAWjF6fH3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH6);
                    xxxBs8 kYyJL6z3 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 36.0f), kw71SC.whjgU(8.0f));
                    DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                    long j4 = XcKdE5p6S.O6GpiiET;
                    xxxBs8 K9OlLG2 = EffectDef_rFNUJbAal.K9OlLG(kYyJL6z3, 1.0f, j4, kw71SC.whjgU(8.0f));
                    BrWb7v ul9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj5, false);
                    int hashCode7 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr7 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH7 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
                    KJ6awnFR5 f6rOkeW14 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW14);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi ADIKda5 = H6OWkXZ5h.ADIKda(a9wpCYS, ul9uLJUM5, a9wpCYS, efpUr7);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode7))) {
                        v9PYFr2V.rGxYDgGQl(hashCode7, a9wpCYS, hashCode7, ADIKda5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH7);
                    xxxBs8 l844Z5 = K1RHrz.l844Z(ag92vGOx13);
                    Object NypfFTf13 = a9wpCYS.NypfFTf();
                    Object obj9 = NypfFTf13;
                    if (NypfFTf13 == ss1Var3) {
                        PoseTrack_ySJ5HDW ysj5hdw = new PoseTrack_ySJ5HDW(10);
                        a9wpCYS.IlzY9q(ysj5hdw);
                        obj9 = ysj5hdw;
                    }
                    EffectDef_wUzRf.f6rOkeW(l844Z5, (dLG4I) obj9, a9wpCYS, 54);
                    whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.l844Z(ag92vGOx13), Timeline_an1.ezDzCv6(NypfFTf6), EffectDef_vg0.l844Z);
                    wu3fxQOM.f6rOkeW(whjgU3, a9wpCYS, 0);
                    a9wpCYS.rGxYDgGQl();
                    String v1apS2 = AudioDecodeAAC_Merged.v1apS("#%06X", Integer.valueOf(16777215 & ((int) NypfFTf6)));
                    Object NypfFTf14 = a9wpCYS.NypfFTf();
                    Object obj10 = NypfFTf14;
                    if (NypfFTf14 == ss1Var3) {
                        int length = v1apS2.length();
                        DataModel_V5wTnZ Nz1TwXGk4 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length), v1apS2));
                        a9wpCYS.IlzY9q(Nz1TwXGk4);
                        obj10 = Nz1TwXGk4;
                    }
                    bcOBOeMNL bcoboemnl16 = (bcOBOeMNL) obj10;
                    boolean HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(v1apS2);
                    Object NypfFTf15 = a9wpCYS.NypfFTf();
                    Object obj11 = NypfFTf15;
                    if (HFMOOd6dn6 || NypfFTf15 == ss1Var3) {
                        ZIMTdmA zIMTdmA = new ZIMTdmA(v1apS2, bcoboemnl16, null, 0);
                        a9wpCYS.IlzY9q(zIMTdmA);
                        obj11 = zIMTdmA;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) obj11, v1apS2);
                    PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
                    ezDzCv64 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, 1.0f, true);
                    whjgU4 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ezDzCv64, 36.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.ezDzCv6(), EffectDef_vg0.l844Z);
                    xxxBs8 K9OlLG3 = MediaCodec_X5PRUel.K9OlLG(whjgU4, 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW15 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
                    int hashCode8 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS));
                    SLvc5Mh efpUr8 = a9wpCYS.efpUr();
                    xxxBs8 hnbcH8 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG3);
                    KJ6awnFR5 f6rOkeW16 = aeKBw8qF.f6rOkeW();
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.JDp16()) {
                        a9wpCYS.ETXmI(f6rOkeW16);
                    } else {
                        a9wpCYS.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH4 = H6OWkXZ5h.AAWjF6fH(a9wpCYS, f6rOkeW15, a9wpCYS, efpUr8);
                    if (a9wpCYS.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode8))) {
                        v9PYFr2V.rGxYDgGQl(hashCode8, a9wpCYS, hashCode8, AAWjF6fH4);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.whjgU(), hnbcH8);
                    TYxuuP tYxuuP = (TYxuuP) bcoboemnl16.getValue();
                    int i16 = FLGa5.LyrUgTu;
                    long qLct9R1Ik2 = Model3D_ts1.qLct9R1Ik();
                    long kYyJL6z4 = EffectDef_swMCD5Wa.kYyJL6z(14);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.AAWjF6fH;
                    k9aSAXlAz k9asaxlaz2 = new k9aSAXlAz(qLct9R1Ik2, kYyJL6z4, EffectDef_ts0.ABtCvv(), null, null, null, 0L, 0, 0L, null, 16777208);
                    T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.f6rOkeW());
                    Mh1YfN8t mh1YfN8t = new Mh1YfN8t(2, 0, 120);
                    UgSSdblux5 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                    boolean HFMOOd6dn7 = a9wpCYS.HFMOOd6dn(bcoboemnl4);
                    Object NypfFTf16 = a9wpCYS.NypfFTf();
                    if (HFMOOd6dn7 || NypfFTf16 == ss1Var3) {
                        bcOBOeMNL bcoboemnl17 = bcoboemnl4;
                        bcOBOeMNL bcoboemnl18 = bcoboemnl5;
                        NypfFTf16 = new QdmiphM(bcoboemnl16, j7erpf, bcoboemnl18, bcoboemnl3, bcoboemnl17, 1);
                        bcoboemnl6 = bcoboemnl18;
                        bcoboemnl7 = bcoboemnl17;
                        a9wpCYS.IlzY9q(NypfFTf16);
                    } else {
                        bcoboemnl7 = bcoboemnl4;
                        bcoboemnl6 = bcoboemnl5;
                    }
                    ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) NypfFTf16, UgSSdblux5, false, k9asaxlaz2, mh1YfN8t, null, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS, 102433152, 24576, 48792);
                    PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
                    a9wpCYS4.rGxYDgGQl();
                    if (z2) {
                        a9wpCYS4.rinpGNjq6(563813865);
                        PoseTrack_SOH0xex.whjgU(v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(j7erpf.HFMOOd6dn() * 100.0f), "%"), K1RHrz.rj2oTU(ag92vGOx13, 30.0f), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(11), null, EffectDef_ts0.ABtCvv(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597872, 0, 262056);
                        a9wpCYS4 = a9wpCYS4;
                    } else {
                        a9wpCYS4.rinpGNjq6(549575627);
                    }
                    a9wpCYS4.O6GpiiET();
                    if (z14 && z2) {
                        a9wpCYS4.rinpGNjq6(564476614);
                        boolean z20 = j7erpf.HFMOOd6dn() <= TimelineKeyframeEngine.ezDzCv6;
                        whjgU8 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx13, 36.0f), kw71SC.whjgU(8.0f)), z20 ? XcKdE5p6S.f6rOkeW() : XcKdE5p6S.ezDzCv6(), EffectDef_vg0.l844Z);
                        boolean HFMOOd6dn8 = a9wpCYS4.HFMOOd6dn(bcoboemnl7) | a9wpCYS4.pCMOplmOO(z20);
                        Object NypfFTf17 = a9wpCYS4.NypfFTf();
                        if (HFMOOd6dn8 || NypfFTf17 == ss1Var3) {
                            z13 = z20;
                            bcOBOeMNL bcoboemnl19 = bcoboemnl7;
                            NypfFTf17 = new VXhchD0J7(j7erpf, bcoboemnl3, bcoboemnl19, bcoboemnl6, z13, 0);
                            bcoboemnl8 = bcoboemnl19;
                            a9wpCYS4.IlzY9q(NypfFTf17);
                        } else {
                            z13 = z20;
                            bcoboemnl8 = bcoboemnl7;
                        }
                        xxxBs8 K9OlLG4 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU8, false, null, null, (OeH2scV0n) NypfFTf17, 15), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        djrprtrj3 = djrprtrj2;
                        BrWb7v ul9uLJUM6 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        int hashCode9 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
                        SLvc5Mh efpUr9 = a9wpCYS4.efpUr();
                        xxxBs8 hnbcH9 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, K9OlLG4);
                        KJ6awnFR5 f6rOkeW17 = aeKBw8qF.f6rOkeW();
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.JDp16()) {
                            a9wpCYS4.ETXmI(f6rOkeW17);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda6 = H6OWkXZ5h.ADIKda(a9wpCYS4, ul9uLJUM6, a9wpCYS4, efpUr9);
                        if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode9))) {
                            v9PYFr2V.rGxYDgGQl(hashCode9, a9wpCYS4, hashCode9, ADIKda6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH9);
                        i10 = 10;
                        PoseTrack_SOH0xex.whjgU(clntcv2m.ufnX8BM(), null, z13 ? ThemeColorManager.getOnAccentComposeColor() : XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(10), null, EffectDef_ts0.UhKhm3qDn(), null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                        a9wpCYS4 = a9wpCYS;
                        a9wpCYS4.rGxYDgGQl();
                    } else {
                        bcoboemnl8 = bcoboemnl7;
                        djrprtrj3 = djrprtrj2;
                        i10 = 10;
                        a9wpCYS4.rinpGNjq6(549575627);
                    }
                    a9wpCYS4.O6GpiiET();
                    if (z16) {
                        a9wpCYS4.rinpGNjq6(1126614089);
                        whjgU7 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 36.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.ezDzCv6(), EffectDef_vg0.l844Z);
                        xxxBs8 HFMOOd6dn9 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU7, false, null, null, oeH2scV0n, 15);
                        BrWb7v ul9uLJUM7 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        int hashCode10 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS4));
                        SLvc5Mh efpUr10 = a9wpCYS4.efpUr();
                        xxxBs8 hnbcH10 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, HFMOOd6dn9);
                        KJ6awnFR5 f6rOkeW18 = aeKBw8qF.f6rOkeW();
                        a9wpCYS4.WfEYtijf();
                        if (a9wpCYS4.JDp16()) {
                            a9wpCYS4.ETXmI(f6rOkeW18);
                        } else {
                            a9wpCYS4.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi ADIKda7 = H6OWkXZ5h.ADIKda(a9wpCYS4, ul9uLJUM7, a9wpCYS4, efpUr10);
                        if (a9wpCYS4.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode10))) {
                            v9PYFr2V.rGxYDgGQl(hashCode10, a9wpCYS4, hashCode10, ADIKda7);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.whjgU(), hnbcH10);
                        djrprtrj4 = djrprtrj3;
                        j2 = j4;
                        bcoboemnl9 = bcoboemnl8;
                        a9wpCYS2 = a9wpCYS4;
                        b2 = 0;
                        f = 1.0f;
                        PoseTrack_kDhNd.f6rOkeW(EffectDef_kg2B870dM.wZgCypW(), clntcv2m.nRQYckxJL(), K1RHrz.wZgCypW(ag92vGOx13, 18.0f), XcKdE5p6S.f6rOkeW(), a9wpCYS2, 3456, 0);
                        a9wpCYS2.rGxYDgGQl();
                    } else {
                        djrprtrj4 = djrprtrj3;
                        j2 = j4;
                        bcoboemnl9 = bcoboemnl8;
                        a9wpCYS2 = a9wpCYS4;
                        b2 = 0;
                        f = 1.0f;
                        a9wpCYS2.rinpGNjq6(549575627);
                    }
                    a9wpCYS2.O6GpiiET();
                    a9wpCYS2.rGxYDgGQl();
                    UgSSdblux6 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                    wf0ukyY f6rOkeW19 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, b2)), rn7KVJ, a9wpCYS2, 54);
                    int hashCode11 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS2));
                    SLvc5Mh efpUr11 = a9wpCYS2.efpUr();
                    xxxBs8 hnbcH11 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux6);
                    KJ6awnFR5 f6rOkeW20 = aeKBw8qF.f6rOkeW();
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.JDp16()) {
                        a9wpCYS2.ETXmI(f6rOkeW20);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH5 = H6OWkXZ5h.AAWjF6fH(a9wpCYS2, f6rOkeW19, a9wpCYS2, efpUr11);
                    if (a9wpCYS2.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode11))) {
                        v9PYFr2V.rGxYDgGQl(hashCode11, a9wpCYS2, hashCode11, AAWjF6fH5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.whjgU(), hnbcH11);
                    ?? r46 = b2;
                    float f2 = f;
                    dJrprtRJ djrprtrj7 = djrprtrj4;
                    bcOBOeMNL bcoboemnl20 = bcoboemnl9;
                    PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS2;
                    long j5 = j2;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.iC97vg(), K1RHrz.rj2oTU(ag92vGOx13, 50.0f), XcKdE5p6S.yzolvGg(), EffectDef_swMCD5Wa.kYyJL6z(i10), null, EffectDef_ts0.ABtCvv(), null, 0L, null, EffectDef_swMCD5Wa.kYyJL6z(11), 0, false, 0, 0, null, null, a9wpCYS5, 1597872, 48, 260008);
                    ezDzCv65 = jBDvxFC.ezDzCv6(Ag92vGOx1.f6rOkeW, f2, true);
                    xxxBs8 vnhhF08tq = EffectDef_yk.vnhhF08tq(ezDzCv65, PoseTrack_fr1.QVd7WzeM(a9wpCYS5));
                    wf0ukyY f6rOkeW21 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, r46 == true ? (byte) 1 : (byte) 0)), rn7KVJ, a9wpCYS5, 54);
                    int hashCode12 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr12 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH12 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, vnhhF08tq);
                    KJ6awnFR5 f6rOkeW22 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(f6rOkeW22);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi AAWjF6fH6 = H6OWkXZ5h.AAWjF6fH(a9wpCYS5, f6rOkeW21, a9wpCYS5, efpUr12);
                    if (a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode12))) {
                        v9PYFr2V.rGxYDgGQl(hashCode12, a9wpCYS5, hashCode12, AAWjF6fH6);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH12);
                    float f3 = 32.0f;
                    whjgU5 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 32.0f), kw71SC.ul9uLJUM()), XcKdE5p6S.ezDzCv6(), EffectDef_vg0.l844Z);
                    xxxBs8 K9OlLG5 = EffectDef_rFNUJbAal.K9OlLG(whjgU5, f2, j5, kw71SC.ul9uLJUM());
                    boolean UgSSdblux8 = a9wpCYS5.UgSSdblux(NypfFTf6) | ((UI_i9 & 7168) == 2048 ? true : r46 == true ? 1 : 0);
                    Object NypfFTf18 = a9wpCYS5.NypfFTf();
                    if (UgSSdblux8 || NypfFTf18 == ss1Var3) {
                        NypfFTf18 = new dFbnaKMs(dlg4i2, NypfFTf6, r46 == true ? 1 : 0);
                        a9wpCYS5.IlzY9q(NypfFTf18);
                    }
                    xxxBs8 HFMOOd6dn10 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(K9OlLG5, false, null, null, (OeH2scV0n) NypfFTf18, 15);
                    BrWb7v ul9uLJUM8 = wu3fxQOM.ul9uLJUM(djrprtrj7, r46);
                    int hashCode13 = Long.hashCode(Timeline_lEaEuxc.wDcZsq(a9wpCYS5));
                    SLvc5Mh efpUr13 = a9wpCYS5.efpUr();
                    xxxBs8 hnbcH13 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, HFMOOd6dn10);
                    KJ6awnFR5 f6rOkeW23 = aeKBw8qF.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(f6rOkeW23);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi ADIKda8 = H6OWkXZ5h.ADIKda(a9wpCYS5, ul9uLJUM8, a9wpCYS5, efpUr13);
                    if (a9wpCYS5.JDp16() || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode13))) {
                        v9PYFr2V.rGxYDgGQl(hashCode13, a9wpCYS5, hashCode13, ADIKda8);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.whjgU(), hnbcH13);
                    bcOBOeMNL bcoboemnl21 = bcoboemnl20;
                    bcOBOeMNL bcoboemnl22 = nxY6Wnl2;
                    bcOBOeMNL bcoboemnl23 = nxY6Wnl3;
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_a21.udFZ2CUi(), clntcv2m.RkoK7W2Xg(), K1RHrz.wZgCypW(ag92vGOx13, 18.0f), XcKdE5p6S.yzolvGg(), a9wpCYS5, 3456, 0);
                    a9wpCYS5.rGxYDgGQl();
                    a9wpCYS5.rinpGNjq6(-886802150);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        long longValue = ((Number) it2.next()).longValue();
                        boolean z21 = (longValue & 16777215) == (NypfFTf6 & 16777215) ? true : r46 == true ? 1 : 0;
                        whjgU6 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, f3), kw71SC.ul9uLJUM()), Timeline_an1.ezDzCv6(longValue | 4278190080L), EffectDef_vg0.l844Z);
                        if (z21) {
                            int i17 = FLGa5.LyrUgTu;
                            j3 = Model3D_ts1.qLct9R1Ik();
                        } else {
                            DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                            j3 = XcKdE5p6S.O6GpiiET;
                        }
                        xxxBs8 K9OlLG6 = EffectDef_rFNUJbAal.K9OlLG(whjgU6, 2.0f, j3, kw71SC.ul9uLJUM());
                        Long valueOf2 = Long.valueOf(longValue);
                        boolean HFMOOd6dn11 = a9wpCYS5.HFMOOd6dn(bcoboemnl22) | a9wpCYS5.UgSSdblux(longValue) | a9wpCYS5.HFMOOd6dn(bcoboemnl21) | a9wpCYS5.HFMOOd6dn(bcoboemnl23);
                        Object NypfFTf19 = a9wpCYS5.NypfFTf();
                        if (HFMOOd6dn11 || NypfFTf19 == ss1Var3) {
                            bcOBOeMNL bcoboemnl24 = bcoboemnl22;
                            l2 = valueOf2;
                            bcOBOeMNL bcoboemnl25 = bcoboemnl21;
                            bcOBOeMNL bcoboemnl26 = bcoboemnl23;
                            PoseTrack_A49Xkr a49Xkr = new PoseTrack_A49Xkr(longValue, bcoboemnl24, bcoboemnl25, bcoboemnl26);
                            bcoboemnl10 = bcoboemnl24;
                            bcoboemnl11 = bcoboemnl25;
                            bcoboemnl12 = bcoboemnl26;
                            a9wpCYS5.IlzY9q(a49Xkr);
                            NypfFTf19 = a49Xkr;
                        } else {
                            bcoboemnl10 = bcoboemnl22;
                            bcoboemnl11 = bcoboemnl21;
                            bcoboemnl12 = bcoboemnl23;
                            l2 = valueOf2;
                        }
                        wu3fxQOM.f6rOkeW(PoseTrack_xSvDYbMr.f6rOkeW(K9OlLG6, l2, (PointerInputEventHandler) NypfFTf19), a9wpCYS5, r46 == true ? 1 : 0);
                        bcoboemnl21 = bcoboemnl11;
                        bcoboemnl22 = bcoboemnl10;
                        bcoboemnl23 = bcoboemnl12;
                        f3 = 32.0f;
                    }
                    a9wpCYS5.O6GpiiET();
                    if (list.isEmpty()) {
                        a9wpCYS3 = a9wpCYS5;
                        a9wpCYS3.rinpGNjq6(-1738984592);
                    } else {
                        a9wpCYS5.rinpGNjq6(-1719197478);
                        String Cbmg8HJ = clntcv2m.Cbmg8HJ();
                        DataModel_V5wTnZ v5wTnZ3 = XcKdE5p6S.f6rOkeW;
                        PoseTrack_SOH0xex.whjgU(Cbmg8HJ, null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262122);
                        a9wpCYS3 = a9wpCYS5;
                    }
                    a9wpCYS3.O6GpiiET();
                    a9wpCYS3.rGxYDgGQl();
                    a9wpCYS3.rGxYDgGQl();
                    a9wpCYS3.rGxYDgGQl();
                    z9 = z14;
                    xxxbs82 = xxxbs83;
                    z8 = z16;
                    z7 = z12;
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    v1apS.l844Z(new HZG6iE9() { // from class: BJcPw
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj12, Object obj13) {
                            ((Integer) obj13).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                            EffectDef_mkhcLAB.ezDzCv6(j, dlg4i, list, dlg4i2, dlg4i3, oeH2scV0n, z9, xxxbs82, z2, z7, z8, (PoseTrack_A9wpCYS) obj12, YjE2wtb2, YjE2wtb22, i3);
                            return RHta768t.f6rOkeW;
                        }
                    });
                    return;
                }
                return;
            }
            z6 = true;
            if (a9wpCYS.EdgpIq(i4 & 1, z6)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        djrprtrj = djrprtrj6;
        if ((i & 100663296) == 0) {
        }
        i5 = i3 & 512;
        if (i5 == 0) {
        }
        i6 = i3 & 1024;
        if (i6 == 0) {
        }
        if ((i4 & 306783379) == 306783378) {
            z6 = false;
            if (a9wpCYS.EdgpIq(i4 & 1, z6)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        z6 = true;
        if (a9wpCYS.EdgpIq(i4 & 1, z6)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final PNx7Pcb6 f6rOkeW(long j, float f) {
        return new PNx7Pcb6(f, new T6lqm57d(j));
    }

    public static final void j8bBm6Bc(GH189hEdB gH189hEdB, OScF1WZ oScF1WZ) {
        boolean Ads_z;
        boolean z2;
        Canvas canvas;
        boolean z3;
        float f;
        aj7olK rGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
        OScF1WZ oScF1WZ2 = (OScF1WZ) gH189hEdB.krCyMP().QVd7WzeM;
        lsxuA6Zu lsxua6zu = oScF1WZ.f6rOkeW;
        if (oScF1WZ.rj2oTU) {
            return;
        }
        oScF1WZ.f6rOkeW();
        if (!lsxua6zu.rGxYDgGQl()) {
            try {
                oScF1WZ.f6rOkeW.j8bBm6Bc(oScF1WZ.whjgU, oScF1WZ.ezDzCv6, oScF1WZ, oScF1WZ.l844Z);
            } catch (Throwable unused) {
            }
        }
        boolean Ads_z4 = lsxua6zu.DeqBrqJkz() > TimelineKeyframeEngine.ezDzCv6;
        if (Ads_z4) {
            rGxYDgGQl2.rGxYDgGQl();
        }
        Canvas f6rOkeW2 = Graphics_Huh3c.f6rOkeW(rGxYDgGQl2);
        boolean isHardwareAccelerated = f6rOkeW2.isHardwareAccelerated();
        if (!isHardwareAccelerated) {
            long j = oScF1WZ.rGxYDgGQl;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            long j2 = oScF1WZ.O6GpiiET;
            float f4 = ((int) (j2 >> 32)) + f2;
            float f5 = ((int) (j2 & 4294967295L)) + f3;
            float UgSSdblux2 = lsxua6zu.UgSSdblux();
            pI9VjHN qLct9R1Ik2 = lsxua6zu.qLct9R1Ik();
            int vnhhF08tq = lsxua6zu.vnhhF08tq();
            if (UgSSdblux2 < 1.0f || vnhhF08tq != 3 || qLct9R1Ik2 != null || lsxua6zu.VqSO4Lt() == 1) {
                Graphics_o35Jb o35jb = oScF1WZ.K9OlLG;
                if (o35jb == null) {
                    o35jb = EffectDef_IbZHUkiv.LyrUgTu();
                    oScF1WZ.K9OlLG = o35jb;
                }
                o35jb.rj2oTU(UgSSdblux2);
                o35jb.rGxYDgGQl(vnhhF08tq);
                o35jb.v1apS(qLct9R1Ik2);
                f6rOkeW2 = f6rOkeW2;
                f = f2;
                f6rOkeW2.saveLayer(f, f3, f4, f5, (Paint) o35jb.QVd7WzeM);
            } else {
                f6rOkeW2.save();
                f6rOkeW2 = f6rOkeW2;
                f = f2;
            }
            f6rOkeW2.translate(f, f3);
            f6rOkeW2.concat(lsxua6zu.jFnKp());
        }
        boolean z5 = !isHardwareAccelerated && oScF1WZ.LjzdkTaiR;
        if (z5) {
            rGxYDgGQl2.HFMOOd6dn();
            EffectDef_ZbzY8 ul9uLJUM2 = oScF1WZ.ul9uLJUM();
            if (ul9uLJUM2 instanceof f0T4Eu) {
                aj7olK.rj2oTU(rGxYDgGQl2, ((f0T4Eu) ul9uLJUM2).LyrUgTu);
            } else if (ul9uLJUM2 instanceof C1gnnE) {
                OEaAD oEaAD = oScF1WZ.yzolvGg;
                if (oEaAD != null) {
                    oEaAD.yzolvGg();
                } else {
                    oEaAD = Z4fwu.f6rOkeW();
                    oScF1WZ.yzolvGg = oEaAD;
                }
                OEaAD.ul9uLJUM(oEaAD, ((C1gnnE) ul9uLJUM2).LyrUgTu);
                rGxYDgGQl2.ul9uLJUM(oEaAD, 1);
            } else {
                if (!(ul9uLJUM2 instanceof esWKYGPM)) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                rGxYDgGQl2.ul9uLJUM(((esWKYGPM) ul9uLJUM2).LyrUgTu, 1);
            }
        }
        if (oScF1WZ2 != null) {
            UI_iu0 iu0Var = oScF1WZ2.qLct9R1Ik;
            if (!iu0Var.ADIKda) {
                Wk35dzA.f6rOkeW("Only add dependencies during a tracking");
            }
            Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) iu0Var.ETXmI;
            if (kbp5XgXS7 != null) {
                kbp5XgXS7.f6rOkeW(oScF1WZ);
            } else if (((OScF1WZ) iu0Var.AAWjF6fH) != null) {
                Kbp5XgXS7 kbp5XgXS72 = CftwEg.f6rOkeW;
                Kbp5XgXS7 kbp5XgXS73 = new Kbp5XgXS7();
                OScF1WZ oScF1WZ3 = (OScF1WZ) iu0Var.AAWjF6fH;
                oScF1WZ3.getClass();
                kbp5XgXS73.f6rOkeW(oScF1WZ3);
                kbp5XgXS73.f6rOkeW(oScF1WZ);
                iu0Var.ETXmI = kbp5XgXS73;
                iu0Var.AAWjF6fH = null;
            } else {
                iu0Var.AAWjF6fH = oScF1WZ;
            }
            Kbp5XgXS7 kbp5XgXS74 = (Kbp5XgXS7) iu0Var.yzolvGg;
            if (kbp5XgXS74 != null) {
                z3 = !kbp5XgXS74.ETXmI(oScF1WZ);
            } else if (((OScF1WZ) iu0Var.QVd7WzeM) != oScF1WZ) {
                z3 = true;
            } else {
                iu0Var.QVd7WzeM = null;
                z3 = false;
            }
            if (z3) {
                oScF1WZ.VqSO4Lt++;
            }
        }
        if (((Graphics_YU2hfiI) rGxYDgGQl2).f6rOkeW.isHardwareAccelerated()) {
            Ads_z = Ads_z4;
            z2 = z5;
            canvas = f6rOkeW2;
            lsxua6zu.K9OlLG(rGxYDgGQl2);
        } else {
            IPZeZUvD1 iPZeZUvD1 = oScF1WZ.wZgCypW;
            if (iPZeZUvD1 == null) {
                iPZeZUvD1 = new IPZeZUvD1();
                oScF1WZ.wZgCypW = iPZeZUvD1;
            }
            UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
            RIs4oPKOG rIs4oPKOG = oScF1WZ.whjgU;
            bf7HG bf7hg = oScF1WZ.ezDzCv6;
            long w1oFEcp8 = EffectDef_VVuLd.w1oFEcp8(oScF1WZ.O6GpiiET);
            RIs4oPKOG O6GpiiET2 = un0Var.O6GpiiET();
            bf7HG LjzdkTaiR = un0Var.LjzdkTaiR();
            aj7olK rGxYDgGQl3 = un0Var.rGxYDgGQl();
            z2 = z5;
            canvas = f6rOkeW2;
            long kYyJL6z = un0Var.kYyJL6z();
            Ads_z = Ads_z4;
            OScF1WZ oScF1WZ4 = (OScF1WZ) un0Var.QVd7WzeM;
            un0Var.wDcZsq(rIs4oPKOG);
            un0Var.JDp16(bf7hg);
            un0Var.YjE2wtb2(rGxYDgGQl2);
            un0Var.rDKpR1(w1oFEcp8);
            un0Var.QVd7WzeM = oScF1WZ;
            rGxYDgGQl2.HFMOOd6dn();
            try {
                oScF1WZ.ezDzCv6(iPZeZUvD1);
            } finally {
                rGxYDgGQl2.VqSO4Lt();
                un0Var.wDcZsq(O6GpiiET2);
                un0Var.JDp16(LjzdkTaiR);
                un0Var.YjE2wtb2(rGxYDgGQl3);
                un0Var.rDKpR1(kYyJL6z);
                un0Var.QVd7WzeM = oScF1WZ4;
            }
        }
        if (z2) {
            rGxYDgGQl2.VqSO4Lt();
        }
        if (Ads_z) {
            rGxYDgGQl2.pCMOplmOO();
        }
        if (isHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }

    public static final PKZt48 jFnKp() {
        PKZt48 pKZt48 = QVd7WzeM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(20.0f, 11.0f);
        ol8hshfc.UgSSdblux(7.83f);
        ol8hshfc.ADIKda(5.59f, -5.59f);
        ol8hshfc.pCMOplmOO(12.0f, 4.0f);
        ol8hshfc.ADIKda(-8.0f, 8.0f);
        ol8hshfc.ADIKda(8.0f, 8.0f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        ol8hshfc.pCMOplmOO(7.83f, 13.0f);
        ol8hshfc.UgSSdblux(20.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        QVd7WzeM = whjgU2;
        return whjgU2;
    }

    public static final void kYyJL6z(OeH2scV0n oeH2scV0n, final OeH2scV0n oeH2scV0n2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        String str;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(1461247829);
        int i2 = i | 384;
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            final Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final umLoksz umloksz = (umLoksz) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new RbHtkTk();
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final RbHtkTk rbHtkTk = (RbHtkTk) NypfFTf2;
            final bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            final bcOBOeMNL wZgCypW3 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.pCMOplmOO, a9wpCYS);
            final bcOBOeMNL wZgCypW4 = EffectDef_lpDEzQ097.wZgCypW(BillingSubscriptionManager.ETXmI, a9wpCYS);
            final bcOBOeMNL wZgCypW5 = EffectDef_lpDEzQ097.wZgCypW(BillingSubscriptionManager.AAWjF6fH, a9wpCYS);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == ss1Var) {
                Set<String> set = f60d5.f6rOkeW;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(set, 10));
                for (String str2 : set) {
                    str2.getClass();
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str2);
                    if (whjgU2 != null && (str = whjgU2.whjgU) != null) {
                        str2 = str;
                    }
                    arrayList.add(str2);
                }
                NypfFTf4 = BVWVeKmIb.kpJ6UDC(arrayList);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            final List list = (List) NypfFTf4;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == ss1Var) {
                NypfFTf5 = new GLRender_yfKa3Cq9(25, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            EffectDef_q6Jrxn.whjgU(false, (OeH2scV0n) NypfFTf5, a9wpCYS, 0, 1);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (NypfFTf6 == ss1Var) {
                int i3 = 2;
                NypfFTf6 = new KIdWla(i3, null, i3);
                a9wpCYS.IlzY9q(NypfFTf6);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf6, RHta768t.f6rOkeW);
            long j = XcKdE5p6S.ADIKda;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1396106471, new CxhWm2f8(clntcv2m, oeH2scV0n, 14, Ads_b), a9wpCYS);
            PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(-1940979045, new OSNtiTMrU(rbHtkTk, 3), a9wpCYS);
            PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(-332994268, new GDlMcAC() { // from class: ZvVSss2V
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    bcOBOeMNL bcoboemnl2;
                    zFzmRRpJ zfzmrrpj = (zFzmRRpJ) obj;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    zfzmrrpj.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(zfzmrrpj) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        xxxBs8 wZgCypW6 = MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(MediaCodec_X5PRUel.yzolvGg(K1RHrz.ezDzCv6, zfzmrrpj), PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 16.0f, 12.0f);
                        xCKivj xckivj = new xCKivj(20.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
                        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                        uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS2, 6);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW6);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
                        }
                        PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
                        de0C1i de0c1i = wZgCypW2;
                        EffectDef_mkhcLAB.LjzdkTaiR(0, a9wpCYS2, EffectDef_mkhcLAB.u7AVZt5(de0c1i));
                        clnTCv2M clntcv2m2 = clnTCv2M.this;
                        String zDGiPpt7 = clntcv2m2.zDGiPpt7();
                        de0C1i de0c1i2 = wZgCypW5;
                        de0C1i de0c1i3 = wZgCypW4;
                        Context context2 = context;
                        umLoksz umloksz2 = umloksz;
                        RbHtkTk rbHtkTk2 = rbHtkTk;
                        EffectDef_mkhcLAB.nccOKIk2y(zDGiPpt7, null, 0L, EffectDef_ahYTF0COw.ABtCvv(471554898, new PtUQhzTIf(clntcv2m2, de0c1i, de0c1i2, de0c1i3, context2, umloksz2, rbHtkTk2, wZgCypW3), a9wpCYS2), a9wpCYS2, 3072, 6);
                        uTZMx f6rOkeW3 = f5wae.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), ncUaWNd, a9wpCYS2, 6);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg3);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                        xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 52.0f);
                        Avma1e avma1e = PoseTrack_gYxXJROzL.f6rOkeW;
                        PoseTrack_ZG7Yauy f6rOkeW4 = PoseTrack_gYxXJROzL.f6rOkeW(((Boolean) de0c1i.getValue()).booleanValue() ? XcKdE5p6S.QVd7WzeM : XcKdE5p6S.LjzdkTaiR, ((Boolean) de0c1i.getValue()).booleanValue() ? XcKdE5p6S.BeCsUfuE : ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2);
                        tjvwl whjgU3 = kw71SC.whjgU(16.0f);
                        boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(de0c1i) | a9wpCYS2.ADIKda(context2);
                        Object obj4 = oeH2scV0n2;
                        boolean HFMOOd6dn3 = HFMOOd6dn2 | a9wpCYS2.HFMOOd6dn(obj4);
                        Object NypfFTf7 = a9wpCYS2.NypfFTf();
                        Object obj5 = FIgRr.f6rOkeW;
                        if (HFMOOd6dn3 || NypfFTf7 == obj5) {
                            NypfFTf7 = new GLRender_XMYt1(3, context2, obj4, de0c1i);
                            a9wpCYS2.IlzY9q(NypfFTf7);
                        }
                        EffectDef_q6Jrxn.ezDzCv6((OeH2scV0n) NypfFTf7, pCMOplmOO2, false, whjgU3, f6rOkeW4, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-263012152, new PoseTrack_VBxM8JI(clntcv2m2, 14, de0c1i), a9wpCYS2), a9wpCYS2, 805306416, 484);
                        bcOBOeMNL bcoboemnl3 = bcoboemnl;
                        boolean Ads_z = !((Boolean) bcoboemnl3.getValue()).booleanValue();
                        HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(DepthMeshTextureRenderer.kYyJL6z);
                        boolean ADIKda2 = a9wpCYS2.ADIKda(umloksz2) | a9wpCYS2.ADIKda(clntcv2m2);
                        Object NypfFTf8 = a9wpCYS2.NypfFTf();
                        if (ADIKda2 || NypfFTf8 == obj5) {
                            NypfFTf8 = new tvhOt(umloksz2, clntcv2m2, rbHtkTk2, bcoboemnl3, false, 2);
                            bcoboemnl2 = bcoboemnl3;
                            a9wpCYS2.IlzY9q(NypfFTf8);
                        } else {
                            bcoboemnl2 = bcoboemnl3;
                        }
                        EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf8, horizontalAlignElement, Ads_z, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-967084389, new PoseTrack_lAzwWBu5(clntcv2m2, bcoboemnl2, 8), a9wpCYS2), a9wpCYS2, 805306368, 504);
                        a9wpCYS2.VqSO4Lt(true);
                        EffectDef_mkhcLAB.nccOKIk2y(clntcv2m2.ilR1z1Z(), ((Boolean) de0c1i.getValue()).booleanValue() ? clntcv2m2.C70TrQ() : clntcv2m2.ZnK0p(), ((Boolean) de0c1i.getValue()).booleanValue() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.udFZ2CUi, EffectDef_ahYTF0COw.ABtCvv(1710975995, new EffectDef_yTfyK(15, clntcv2m2, list, de0c1i), a9wpCYS2), a9wpCYS2, 3072, 0);
                        EffectDef_mkhcLAB.whjgU(6, a9wpCYS2, ((Boolean) de0c1i.getValue()).booleanValue());
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 8.0f));
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
            EffectDef_kkE67MZZm.ezDzCv6(xxxbs82, ABtCvv, null, ABtCvv2, null, 0, j, 0L, null, ABtCvv3, a9wpCYS, 806882358, 436);
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new envckJ(oeH2scV0n, oeH2scV0n2, xxxbs82, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x061f  */
    /* JADX WARN: Type inference failed for: r14v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(Model3D_eCfmV ecfmv, vIMA6 vima6, qkDvyY qkdvyy, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2;
        float f;
        int i3;
        bcOBOeMNL bcoboemnl;
        boolean Ads_z;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        clnTCv2M clntcv2m;
        int i4;
        ArrayList arrayList;
        bcOBOeMNL bcoboemnl5;
        boolean z2;
        int i5;
        boolean z3;
        bcOBOeMNL bcoboemnl6;
        String str;
        int i6;
        bcOBOeMNL bcoboemnl7;
        boolean Ads_z4;
        Object jjupb9;
        PZx69Wt pZx69Wt;
        PoseTrack_A9wpCYS a9wpCYS3;
        bcOBOeMNL bcoboemnl8;
        bcOBOeMNL bcoboemnl9;
        PoseTrack_A9wpCYS a9wpCYS4;
        bcOBOeMNL bcoboemnl10;
        clnTCv2M clntcv2m2;
        PoseTrack_A9wpCYS a9wpCYS5;
        clnTCv2M clntcv2m3;
        ?? r14;
        PoseTrack_A9wpCYS a9wpCYS6;
        PZx69Wt pZx69Wt2;
        PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS;
        a9wpCYS7.tGbU5au(-404715409);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS7.ADIKda(ecfmv) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS7.HFMOOd6dn(qkdvyy) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS7.ADIKda(dlg4i) ? 2048 : 1024;
        }
        if (a9wpCYS7.EdgpIq(i2 & 1, (i2 & 1155) != 1154)) {
            clnTCv2M clntcv2m4 = (clnTCv2M) a9wpCYS7.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS7.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS7);
                a9wpCYS7.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            int i7 = i2 & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS7);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            String str2 = qkdvyy.f6rOkeW;
            float f2 = qkdvyy.l844Z;
            float f3 = qkdvyy.ezDzCv6;
            String str3 = qkdvyy.whjgU;
            int Ads_i8 = i2 & 896;
            boolean z5 = Ads_i8 == 256;
            Object NypfFTf2 = a9wpCYS7.NypfFTf();
            int UI_i9 = i2;
            Skjdi skjdi = null;
            if (z5 || NypfFTf2 == ss1Var) {
                f = f2;
                NypfFTf2 = new WorkMgr_AkL4EL2G4(qkdvyy, skjdi, 23);
                a9wpCYS7.IlzY9q(NypfFTf2);
            } else {
                f = f2;
            }
            bcOBOeMNL jFnKp = EffectDef_lpDEzQ097.jFnKp(null, str2, (HZG6iE9) NypfFTf2, a9wpCYS7, 6);
            boolean HFMOOd6dn2 = a9wpCYS7.HFMOOd6dn(str2);
            Object NypfFTf3 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(f3));
                a9wpCYS7.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf3;
            Float valueOf = Float.valueOf(f3);
            boolean HFMOOd6dn3 = (Ads_i8 == 256) | a9wpCYS7.HFMOOd6dn(bcoboemnl11);
            Object NypfFTf4 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf4 == ss1Var) {
                i3 = i7;
                NypfFTf4 = new p1Ko99Z6s(qkdvyy, bcoboemnl11, null, 0);
                a9wpCYS7.IlzY9q(NypfFTf4);
            } else {
                i3 = i7;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS7, (HZG6iE9) NypfFTf4, valueOf);
            boolean HFMOOd6dn4 = a9wpCYS7.HFMOOd6dn(str2);
            Object NypfFTf5 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn4 || NypfFTf5 == ss1Var) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(f));
                a9wpCYS7.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf5;
            Float valueOf2 = Float.valueOf(f);
            boolean HFMOOd6dn5 = a9wpCYS7.HFMOOd6dn(bcoboemnl12) | (Ads_i8 == 256);
            Object NypfFTf6 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf6 == ss1Var) {
                bcoboemnl = bcoboemnl11;
                NypfFTf6 = new p1Ko99Z6s(qkdvyy, bcoboemnl12, null, 1);
                a9wpCYS7.IlzY9q(NypfFTf6);
            } else {
                bcoboemnl = bcoboemnl11;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS7, (HZG6iE9) NypfFTf6, valueOf2);
            boolean HFMOOd6dn6 = a9wpCYS7.HFMOOd6dn(str2);
            Object NypfFTf7 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf7 == ss1Var) {
                NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS7.IlzY9q(NypfFTf7);
            }
            bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) NypfFTf7;
            String str4 = ecfmv.VqSO4Lt;
            boolean HFMOOd6dn7 = a9wpCYS7.HFMOOd6dn(str4);
            Object NypfFTf8 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf8 == ss1Var) {
                NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS7.IlzY9q(NypfFTf8);
            }
            bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) NypfFTf8;
            boolean HFMOOd6dn8 = a9wpCYS7.HFMOOd6dn(str4);
            Object NypfFTf9 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn8 || NypfFTf9 == ss1Var) {
                Ads_z = false;
                NypfFTf9 = EffectDef_lpDEzQ097.Nz1TwXGk(0);
                a9wpCYS7.IlzY9q(NypfFTf9);
            } else {
                Ads_z = false;
            }
            bcOBOeMNL bcoboemnl15 = (bcOBOeMNL) NypfFTf9;
            boolean HFMOOd6dn9 = a9wpCYS7.HFMOOd6dn(str4);
            Object NypfFTf10 = a9wpCYS7.NypfFTf();
            if (HFMOOd6dn9 || NypfFTf10 == ss1Var) {
                NypfFTf10 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS7.IlzY9q(NypfFTf10);
            }
            bcOBOeMNL bcoboemnl16 = (bcOBOeMNL) NypfFTf10;
            int i10 = i3;
            boolean z6 = Ads_z;
            PoseTrack_SOH0xex.whjgU(clntcv2m4.eAB0G(), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS7, 24960, 0, 262122);
            List list = qkDvyY.HFMOOd6dn;
            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
            Iterator it = udFZ2CUi.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                Iterator it2 = it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                arrayList2.add(clntcv2m4.k3arClo(vga4y9fVar.nextInt()));
                it = it2;
            }
            int indexOf = list.indexOf(str3);
            boolean ADIKda2 = a9wpCYS7.ADIKda(list) | (Ads_i8 == 256 ? true : z6) | a9wpCYS7.HFMOOd6dn(bcoboemnl14) | a9wpCYS7.HFMOOd6dn(bcoboemnl15) | a9wpCYS7.HFMOOd6dn(bcoboemnl16) | a9wpCYS7.ADIKda(umloksz) | a9wpCYS7.HFMOOd6dn(nxY6Wnl) | a9wpCYS7.HFMOOd6dn(bcoboemnl13) | a9wpCYS7.HFMOOd6dn(nxY6Wnl2);
            Object NypfFTf11 = a9wpCYS7.NypfFTf();
            if (ADIKda2 || NypfFTf11 == ss1Var) {
                bcoboemnl2 = bcoboemnl16;
                bcoboemnl3 = nxY6Wnl2;
                bcoboemnl4 = bcoboemnl14;
                clntcv2m = clntcv2m4;
                i4 = indexOf;
                arrayList = arrayList2;
                bcoboemnl5 = bcoboemnl;
                z2 = z6;
                i5 = i10;
                z3 = true;
                bcoboemnl6 = bcoboemnl15;
                str = str3;
                i6 = UI_i9;
                PoseTrack_GW05vOU gW05vOU = new PoseTrack_GW05vOU(list, qkdvyy, umloksz, bcoboemnl4, bcoboemnl6, bcoboemnl2, nxY6Wnl, bcoboemnl13, bcoboemnl3);
                umloksz = umloksz;
                bcoboemnl13 = bcoboemnl13;
                a9wpCYS7.IlzY9q(gW05vOU);
                NypfFTf11 = gW05vOU;
            } else {
                bcoboemnl3 = nxY6Wnl2;
                bcoboemnl4 = bcoboemnl14;
                clntcv2m = clntcv2m4;
                i4 = indexOf;
                arrayList = arrayList2;
                bcoboemnl5 = bcoboemnl;
                i6 = UI_i9;
                z2 = z6;
                i5 = i10;
                z3 = true;
                bcoboemnl6 = bcoboemnl15;
                str = str3;
                bcoboemnl2 = bcoboemnl16;
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf11;
            if (((Boolean) jFnKp.getValue()) == null || ((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                bcoboemnl7 = bcoboemnl13;
                Ads_z4 = z2 ? 1 : 0;
            } else {
                bcoboemnl7 = bcoboemnl13;
                Ads_z4 = z3;
            }
            bcOBOeMNL bcoboemnl17 = bcoboemnl6;
            bcOBOeMNL bcoboemnl18 = bcoboemnl2;
            bcOBOeMNL bcoboemnl19 = bcoboemnl4;
            bcOBOeMNL bcoboemnl20 = bcoboemnl7;
            Timeline_L4D3H2.ul9uLJUM(arrayList, i4, dlg4i2, Ads_z4, a9wpCYS7, 0, 0);
            boolean equals = str.equals("relief");
            if (str.equals("outline") || (equals && EffectDef_kpF3wsvz.efpUr((Boolean) jFnKp.getValue(), Boolean.TRUE))) {
                a9wpCYS7.rinpGNjq6(-901123430);
                String mN1wj = clntcv2m.mN1wj();
                String HFMOOd6dn10 = v9PYFr2V.HFMOOd6dn(ModelVideoImportPipeline.JYycKj(((Number) bcoboemnl5.getValue()).floatValue() * 100.0f), "%");
                float floatValue = ((Number) bcoboemnl5.getValue()).floatValue();
                bcOBOeMNL bcoboemnl21 = bcoboemnl5;
                boolean HFMOOd6dn11 = a9wpCYS7.HFMOOd6dn(bcoboemnl21);
                Object NypfFTf12 = a9wpCYS7.NypfFTf();
                if (HFMOOd6dn11 || NypfFTf12 == ss1Var) {
                    NypfFTf12 = new XhCyHgS5Z(bcoboemnl21, 9);
                    a9wpCYS7.IlzY9q(NypfFTf12);
                }
                dLG4I dlg4i3 = (dLG4I) NypfFTf12;
                PZx69Wt pZx69Wt3 = new PZx69Wt(0.05f, 0.95f);
                boolean z7 = (((Boolean) jFnKp.getValue()) == null || ((Boolean) bcoboemnl18.getValue()).booleanValue()) ? z2 ? 1 : 0 : z3;
                boolean HFMOOd6dn12 = a9wpCYS7.HFMOOd6dn(bcoboemnl21) | (Ads_i8 == 256 ? z3 : z2 ? 1 : 0) | a9wpCYS7.HFMOOd6dn(bcoboemnl19) | a9wpCYS7.HFMOOd6dn(bcoboemnl17) | a9wpCYS7.HFMOOd6dn(bcoboemnl18) | a9wpCYS7.ADIKda(umloksz) | a9wpCYS7.HFMOOd6dn(nxY6Wnl) | a9wpCYS7.HFMOOd6dn(bcoboemnl20) | a9wpCYS7.HFMOOd6dn(bcoboemnl3);
                Object NypfFTf13 = a9wpCYS7.NypfFTf();
                if (HFMOOd6dn12 || NypfFTf13 == ss1Var) {
                    pZx69Wt = pZx69Wt3;
                    a9wpCYS3 = a9wpCYS;
                    jjupb9 = new GLRender_jjUPB9(qkdvyy, bcoboemnl21, umloksz, bcoboemnl19, bcoboemnl17, bcoboemnl18, nxY6Wnl, bcoboemnl20, bcoboemnl3);
                    bcoboemnl8 = bcoboemnl18;
                    bcoboemnl9 = bcoboemnl20;
                    a9wpCYS3.IlzY9q(jjupb9);
                } else {
                    bcoboemnl8 = bcoboemnl18;
                    bcoboemnl9 = bcoboemnl20;
                    a9wpCYS3 = a9wpCYS7;
                    jjupb9 = NypfFTf13;
                    pZx69Wt = pZx69Wt3;
                }
                PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS3;
                HFMOOd6dn(mN1wj, HFMOOd6dn10, floatValue, dlg4i3, pZx69Wt, z7, (OeH2scV0n) jjupb9, a9wpCYS8, 0);
                PoseTrack_A9wpCYS a9wpCYS9 = a9wpCYS8;
                a9wpCYS9.VqSO4Lt(z2);
                a9wpCYS4 = a9wpCYS9;
            } else {
                a9wpCYS7.rinpGNjq6(-907129773);
                a9wpCYS7.VqSO4Lt(z2);
                a9wpCYS4 = a9wpCYS7;
                bcoboemnl9 = bcoboemnl20;
                bcoboemnl8 = bcoboemnl18;
            }
            if (equals) {
                List list2 = ecfmv.qLct9R1Ik.whjgU;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((byduVZTB) it3.next()).f6rOkeW, "shape:relief")) {
                            a9wpCYS4.rinpGNjq6(-900679634);
                            Timeline_L4D3H2.v1apS(ecfmv, "shape:relief", dlg4i, clntcv2m.I0LX3UEG(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS4, i5 | 48 | ((i6 >> 3) & 896), 16);
                            PoseTrack_A9wpCYS a9wpCYS10 = a9wpCYS4;
                            String bJeSc = clntcv2m.bJeSc();
                            String valueOf3 = String.valueOf(ModelVideoImportPipeline.JYycKj(((Number) bcoboemnl12.getValue()).floatValue() * 10.0f) / 10.0f);
                            float floatValue2 = ((Number) bcoboemnl12.getValue()).floatValue();
                            boolean HFMOOd6dn13 = a9wpCYS10.HFMOOd6dn(bcoboemnl12);
                            Object NypfFTf14 = a9wpCYS10.NypfFTf();
                            if (HFMOOd6dn13 || NypfFTf14 == ss1Var) {
                                NypfFTf14 = new XhCyHgS5Z(bcoboemnl12, 8);
                                a9wpCYS10.IlzY9q(NypfFTf14);
                            }
                            dLG4I dlg4i4 = (dLG4I) NypfFTf14;
                            PZx69Wt pZx69Wt4 = new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 8.0f);
                            boolean z8 = !((Boolean) bcoboemnl8.getValue()).booleanValue();
                            int i11 = i6 & 7168;
                            boolean HFMOOd6dn14 = a9wpCYS10.HFMOOd6dn(bcoboemnl12) | (Ads_i8 == 256 ? z3 : z2 ? 1 : 0) | (i11 == 2048 ? z3 : z2 ? 1 : 0) | a9wpCYS10.ADIKda(ecfmv);
                            Object NypfFTf15 = a9wpCYS10.NypfFTf();
                            if (HFMOOd6dn14 || NypfFTf15 == ss1Var) {
                                pZx69Wt2 = pZx69Wt4;
                                UI_l9NrQ9 l9nrq9 = new UI_l9NrQ9(qkdvyy, dlg4i, ecfmv, bcoboemnl12, 12);
                                a9wpCYS10.IlzY9q(l9nrq9);
                                NypfFTf15 = l9nrq9;
                            } else {
                                pZx69Wt2 = pZx69Wt4;
                            }
                            bcoboemnl10 = bcoboemnl9;
                            HFMOOd6dn(bJeSc, valueOf3, floatValue2, dlg4i4, pZx69Wt2, z8, (OeH2scV0n) NypfFTf15, a9wpCYS10, 0);
                            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS10, 48);
                            int hashCode = Long.hashCode(a9wpCYS10.UhKhm3qDn);
                            SLvc5Mh yzolvGg2 = a9wpCYS10.yzolvGg();
                            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS10, Ag92vGOx1.f6rOkeW);
                            msyZfDThs.whjgU.getClass();
                            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                            a9wpCYS10.WfEYtijf();
                            if (a9wpCYS10.w1oFEcp8) {
                                a9wpCYS10.ETXmI(kJ6awnFR5);
                            } else {
                                a9wpCYS10.tbvUv();
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS10, aeKBw8qF.UgSSdblux, f6rOkeW2);
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS10, aeKBw8qF.l844Z, yzolvGg2);
                            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                            if (a9wpCYS10.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS10.NypfFTf(), Integer.valueOf(hashCode))) {
                                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS10, hashCode, b4nhmkOZi);
                            }
                            UI_s6jImW7A.qLct9R1Ik(a9wpCYS10, aeKBw8qF.ul9uLJUM, hnbcH);
                            Timeline_L4D3H2.O6GpiiET(clntcv2m.bvXUS(), a9wpCYS10, z2 ? 1 : 0);
                            clnTCv2M clntcv2m5 = clntcv2m;
                            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(clntcv2m5.UX4QT(z2), clntcv2m5.UX4QT(z3));
                            boolean z9 = qkdvyy.UgSSdblux;
                            boolean ADIKda3 = (i11 == 2048 ? true : z2 ? 1 : 0) | a9wpCYS10.ADIKda(ecfmv) | (Ads_i8 == 256 ? true : z2 ? 1 : 0);
                            Object NypfFTf16 = a9wpCYS10.NypfFTf();
                            if (ADIKda3 || NypfFTf16 == ss1Var) {
                                NypfFTf16 = new f1nT5(22, dlg4i, ecfmv, qkdvyy);
                                a9wpCYS10.IlzY9q(NypfFTf16);
                            }
                            Timeline_L4D3H2.ul9uLJUM(w1oFEcp8, z9 ? 1 : 0, (dLG4I) NypfFTf16, !((Boolean) bcoboemnl8.getValue()).booleanValue(), a9wpCYS, 0, 0);
                            PoseTrack_A9wpCYS a9wpCYS11 = a9wpCYS;
                            a9wpCYS11.VqSO4Lt(true);
                            pCMOplmOO(ecfmv, a9wpCYS11, i5);
                            a9wpCYS5 = a9wpCYS11;
                            clntcv2m2 = clntcv2m5;
                            a9wpCYS5.VqSO4Lt(z2);
                            if (((Boolean) bcoboemnl10.getValue()).booleanValue()) {
                                clntcv2m3 = clntcv2m2;
                                a9wpCYS5.rinpGNjq6(-907129773);
                                a9wpCYS6 = a9wpCYS5;
                                r14 = z2;
                            } else {
                                a9wpCYS5.rinpGNjq6(1910634011);
                                String Exbo7p = clntcv2m2.Exbo7p();
                                long j = XcKdE5p6S.LjzdkTaiR;
                                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                                clntcv2m3 = clntcv2m2;
                                boolean z10 = z2 ? 1 : 0;
                                PoseTrack_SOH0xex.whjgU(Exbo7p, null, j, kYyJL6z, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                                a9wpCYS6 = a9wpCYS;
                                r14 = 0;
                            }
                            a9wpCYS6.VqSO4Lt(r14);
                            Timeline_L4D3H2.ETXmI(clntcv2m3.Cv9s9ayQ(), null, a9wpCYS6, r14, 2);
                            a9wpCYS2 = a9wpCYS6;
                        } else {
                            bcoboemnl9 = bcoboemnl9;
                        }
                    }
                }
            }
            bcoboemnl10 = bcoboemnl9;
            clntcv2m2 = clntcv2m;
            a9wpCYS4.rinpGNjq6(-907129773);
            a9wpCYS5 = a9wpCYS4;
            a9wpCYS5.VqSO4Lt(z2);
            if (((Boolean) bcoboemnl10.getValue()).booleanValue()) {
            }
            a9wpCYS6.VqSO4Lt(r14);
            Timeline_L4D3H2.ETXmI(clntcv2m3.Cv9s9ayQ(), null, a9wpCYS6, r14, 2);
            a9wpCYS2 = a9wpCYS6;
        } else {
            a9wpCYS7.VIhQS3();
            a9wpCYS2 = a9wpCYS7;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(ecfmv, vima6, qkdvyy, dlg4i, i, 4);
        }
    }

    public static final void lfEweIeJ(GH189hEdB gH189hEdB, float f) {
        gH189hEdB.getClass();
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        int i = 0;
        while (f2 < Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) {
            float f3 = TimelineKeyframeEngine.ezDzCv6;
            int i2 = 0;
            while (f3 < Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) {
                GH189hEdB.IexGxNR(gH189hEdB, (i + i2) % 2 == 0 ? XcKdE5p6S.ABtCvv : XcKdE5p6S.A05T2PMh, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(Math.min(f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - f3)) << 32) | (Float.floatToRawIntBits(Math.min(f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - f2)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                f3 += f;
                i2++;
            }
            f2 += f;
            i++;
        }
    }

    public static List nRQYckxJL(long j, long j2, List list) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AXn6vn2N) obj).AAWjF6fH == j) {
                break;
            }
        }
        AXn6vn2N aXn6vn2N = (AXn6vn2N) obj;
        if (aXn6vn2N != null) {
            String str = aXn6vn2N.ADIKda;
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AXn6vn2N aXn6vn2N2 = (AXn6vn2N) it2.next();
                    if (EffectDef_kpF3wsvz.efpUr(aXn6vn2N2.ADIKda, str) || aXn6vn2N2.AAWjF6fH != j2) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                AXn6vn2N aXn6vn2N3 = (AXn6vn2N) it3.next();
                if (EffectDef_kpF3wsvz.efpUr(aXn6vn2N3.ADIKda, str)) {
                    aXn6vn2N3 = AXn6vn2N.f6rOkeW(aXn6vn2N3, null, j2, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045);
                }
                arrayList.add(aXn6vn2N3);
            }
            return BVWVeKmIb.pKfbhz1(arrayList, new hmdnWs(22));
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [PoseTrack_A9wpCYS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r9v22, types: [PoseTrack_I5TUgJER] */
    public static final void nccOKIk2y(String str, String str2, long j, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        String str3;
        int i3;
        long j2;
        int i4;
        PoseTrack_I5TUgJER i5TUgJER2;
        String str4;
        long j3;
        PoseTrack_A9wpCYS a9wpCYS2;
        String str5;
        ?? r1;
        ?? r0;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        a9wpCYS3.tGbU5au(114386224);
        int i5 = i | (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i5 | (a9wpCYS3.HFMOOd6dn(str3) ? 32 : 16);
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i4 = i3 | 384;
            j2 = j;
        } else {
            j2 = j;
            i4 = i3 | (a9wpCYS3.UgSSdblux(j2) ? 256 : Token.CATCH);
        }
        byte Ads_b = 0;
        if (a9wpCYS3.EdgpIq(i4 & 1, (i4 & 1171) != 1170)) {
            String str6 = i6 != 0 ? null : str3;
            long j4 = i7 != 0 ? XcKdE5p6S.udFZ2CUi : j2;
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(xckivj, ncUaWNd, a9wpCYS3, 6);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS3, 48);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx1);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH2);
            int Ads_i8 = i4;
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.HyZdy, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, (Ads_i8 & 14) | 1597824, 0, 262056);
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
            if (str6 != null) {
                a9wpCYS4.rinpGNjq6(-755979366);
                String str7 = str6;
                long j5 = j4;
                PoseTrack_SOH0xex.whjgU(str7, null, j5, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, ((Ads_i8 >> 3) & 14) | 24576 | (Ads_i8 & 896), 0, 262122);
                j3 = j5;
                r1 = 0;
                str5 = str7;
                r0 = a9wpCYS4;
            } else {
                str5 = str6;
                j3 = j4;
                r1 = 0;
                a9wpCYS4.rinpGNjq6(-771113256);
                r0 = a9wpCYS4;
            }
            r0.VqSO4Lt(r1);
            r0.VqSO4Lt(true);
            xxxBs8 K9OlLG2 = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.QVd7WzeM, kw71SC.whjgU(14.0f)), TimelineKeyframeEngine.ezDzCv6, 4.0f, 1);
            uTZMx f6rOkeW4 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, ncUaWNd, r0, r1);
            int hashCode3 = Long.hashCode(r0.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = r0.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(r0, K9OlLG2);
            r0.WfEYtijf();
            if (r0.w1oFEcp8) {
                r0.ETXmI(kJ6awnFR5);
            } else {
                r0.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(r0, b4nhmkOZi, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(r0, b4nhmkOZi2, yzolvGg4);
            if (r0.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(r0.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, r0, hashCode3, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(r0, b4nhmkOZi4, hnbcH3);
            ?? r9 = i5TUgJER;
            r9.whjgU(PoseTrack_jmuqr.f6rOkeW, r0, 54);
            r0.VqSO4Lt(true);
            r0.VqSO4Lt(true);
            str4 = str5;
            a9wpCYS2 = r0;
            i5TUgJER2 = r9;
        } else {
            i5TUgJER2 = i5TUgJER;
            a9wpCYS3.VIhQS3();
            str4 = str3;
            j3 = j2;
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new lOXh8(str, str4, j3, i5TUgJER2, i, i2);
        }
    }

    public static final PKZt48 nxY6Wnl() {
        PKZt48 pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FitScreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(17.0f, 4.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 0.9f, 2.0f, 2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.pCMOplmOO(20.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.pCMOplmOO(17.0f, 4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.0f, 8.0f);
        ol8hshfc.pCMOplmOO(4.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.pCMOplmOO(7.0f, 4.0f);
        ol8hshfc.pCMOplmOO(4.0f, 4.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.0f, 16.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(7.0f, 18.0f);
        ol8hshfc.pCMOplmOO(4.0f, 18.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(2.0f, 16.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(18.0f, 8.0f);
        ol8hshfc.pCMOplmOO(6.0f, 8.0f);
        ol8hshfc.LyrUgTu(8.0f);
        ol8hshfc.HFMOOd6dn(12.0f);
        ol8hshfc.pCMOplmOO(18.0f, 8.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rj2oTU = whjgU2;
        return whjgU2;
    }

    public static final float oi1me3gJ(float f, boolean Ads_z) {
        Float f2 = null;
        float[] fArr = V7NJtcpjE.UgSSdblux;
        if (Ads_z) {
            int i = 0;
            while (true) {
                if (i >= 11) {
                    break;
                }
                float f3 = fArr[i];
                if (f3 > 1.001f * f) {
                    f2 = Float.valueOf(f3);
                    break;
                }
                i++;
            }
            if (f2 != null) {
                return f2.floatValue();
            }
            return 8.0f;
        }
        int i2 = 10;
        while (true) {
            int i3 = i2 - 1;
            float f4 = fArr[i2];
            if (f4 < 0.999f * f) {
                f2 = Float.valueOf(f4);
                break;
            }
            if (i3 < 0) {
                break;
            }
            i2 = i3;
        }
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.25f;
    }

    public static final void pCMOplmOO(Model3D_eCfmV ecfmv, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        int i3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-809158751);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i4 = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            vIMA6 vima6 = ecfmv.ul9uLJUM.v1apS;
            Skjdi skjdi = null;
            vIMA6 ezDzCv62 = vima6 != null ? vima6.ezDzCv6() : null;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(ezDzCv62);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(ecfmv.vm8bbaTX());
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new EUrJB(nxY6Wnl, bcoboemnl, skjdi, i4);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf2, ezDzCv62);
            String n5IxHaO = clntcv2m.n5IxHaO(((a9JyKR) bcoboemnl.getValue()).whjgU, ((a9JyKR) bcoboemnl.getValue()).f6rOkeW.name());
            if (n5IxHaO == null) {
                a9wpCYS2.rinpGNjq6(2003652025);
                a9wpCYS2.VqSO4Lt(false);
                i3 = 0;
            } else {
                a9wpCYS2.rinpGNjq6(2003652026);
                i3 = 0;
                PoseTrack_SOH0xex.whjgU(n5IxHaO, null, ((a9JyKR) bcoboemnl.getValue()).f6rOkeW == BkXrj8.yzolvGg ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
        } else {
            i3 = 0;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new zXHEwl(ecfmv, i, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void qLct9R1Ik(Context context, igZqu igzqu, dLG4I dlg4i, bcOBOeMNL bcoboemnl, ArrayList arrayList, String str, dLG4I dlg4i2, bcOBOeMNL bcoboemnl2, y8bIfO y8bifo) {
        int i = y8bifo.ezDzCv6;
        if (i == 0) {
            UI_exqX7Ra.whjgU(context, (String) ((dLG4I) igzqu).invoke("Flare Net_is full (12 objects)"), false);
            return;
        }
        LinkedHashMap linkedHashMap = y8bifo.f6rOkeW;
        Integer num = y8bifo.whjgU;
        dlg4i.invoke(new uhcXuDzt0("flare_edit", "Flare edit", linkedHashMap));
        bcoboemnl.setValue(num);
        if (num != null) {
            rGxYDgGQl(num.intValue(), dlg4i2, bcoboemnl, str, arrayList);
        }
        bcoboemnl2.setValue(Uj7c5p.AAWjF6fH);
        if (i < y8bifo.ul9uLJUM) {
            UI_exqX7Ra.whjgU(context, (String) ((dLG4I) igzqu).invoke("Flare Net_is full (12 objects)"), false);
        }
    }

    public static final float rDKpR1(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final void rGxYDgGQl(int i, dLG4I dlg4i, bcOBOeMNL bcoboemnl, String str, ArrayList arrayList) {
        bcoboemnl.setValue(Integer.valueOf(i));
        DzgBfVgY rj2oTU2 = rj2oTU(str, sLWuc.ezDzCv6(i, "Bright"), arrayList);
        if (rj2oTU2 != null) {
            dlg4i.invoke(rj2oTU2.getKey());
        }
    }

    public static float rinpGNjq6(float[] fArr) {
        float f = fArr[3];
        float f2 = fArr[7];
        float f3 = ((f + f2) * 0.5f) + fArr[15];
        if (Math.abs(f3) > Float.MAX_VALUE || f3 <= 1.0E-4f) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        float abs = Math.abs(f2) + Math.abs(f);
        if (abs >= 1.0E-12f) {
            float f4 = (((f3 - 1.0E-4f) * 2.0f) / abs) * 0.94f;
            if (f4 < 1.0f) {
                return f4;
            }
        }
        return 1.0f;
    }

    public static final DzgBfVgY rj2oTU(String str, String str2, ArrayList arrayList) {
        Object obj;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj).getKey(), x81uH1X.yzolvGg(str, "fx:", str, ":", str2))) {
                break;
            }
        }
        return (DzgBfVgY) obj;
    }

    public static boolean tGbU5au(Context context) {
        if (yzolvGg == null) {
            yzolvGg = Boolean.valueOf(context.getPackageManager().hasSystemFeature("MLInfer_cn.google"));
        }
        return yzolvGg.booleanValue();
    }

    public static final boolean u7AVZt5(de0C1i de0c1i) {
        return ((Boolean) de0c1i.getValue()).booleanValue();
    }

    public static final PKZt48 udFZ2CUi() {
        PKZt48 pKZt48 = O6GpiiET;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Outlined.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(11.0f, 7.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 11.0f, 11.0f, 2.0f, 6.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 2.0f);
        ol8hshfc.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        ol8hshfc.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
        ol8hshfc.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
        ol8hshfc.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 20.0f);
        ol8hshfc.l844Z(-4.41f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.59f, -8.0f, -8.0f);
        ol8hshfc.ETXmI(3.59f, -8.0f, 8.0f, -8.0f);
        ol8hshfc.ETXmI(8.0f, 3.59f, 8.0f, 8.0f);
        ol8hshfc.ETXmI(-3.59f, 8.0f, -8.0f, 8.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        O6GpiiET = whjgU2;
        return whjgU2;
    }

    public static final void ul9uLJUM(DataModel_j7erPF j7erpf, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, float f) {
        j7erpf.ADIKda(f);
        bcoboemnl.setValue(Boolean.TRUE);
        ((dLG4I) bcoboemnl2.getValue()).invoke(Long.valueOf(NypfFTf(((float[]) bcoboemnl3.getValue())[0], ((float[]) bcoboemnl3.getValue())[1], ((float[]) bcoboemnl3.getValue())[2], f)));
    }

    public static final void v1apS(boolean Ads_z, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        long j2;
        a9wpCYS.tGbU5au(200694680);
        int i2 = i | (a9wpCYS.pCMOplmOO(Ads_z) ? 4 : 2) | 432;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(10);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            tjvwl whjgU2 = kw71SC.whjgU(4.0f);
            String t1JJUv4nR = Ads_z ? clntcv2m.t1JJUv4nR() : clntcv2m.GNxzq85x();
            long j3 = Ads_z ? XcKdE5p6S.ADIKda : XcKdE5p6S.nxY6Wnl;
            ZSYDwg6 zSYDwg6 = ZSYDwg6.VqSO4Lt;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_SOH0xex.whjgU(t1JJUv4nR, MediaCodec_X5PRUel.wZgCypW(Ads_z ? androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.JDp16, whjgU2) : EffectDef_rFNUJbAal.K9OlLG(ag92vGOx1, 1.0f, XcKdE5p6S.v1apS, whjgU2), 5.0f, 1.0f), j3, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262056);
            xxxbs82 = ag92vGOx1;
            j2 = kYyJL6z;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            j2 = j;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_CuHAJ(Ads_z, xxxbs82, j2, i);
        }
    }

    public static izwHodxG vm8bbaTX(List list, float f, float f2) {
        list.getClass();
        izwHodxG izwhodxg = null;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) obj;
            int whjgU2 = tIe1hOChq.whjgU();
            for (int i3 = 0; i3 < whjgU2; i3++) {
                SEssj JDp16 = JDp16(tIe1hOChq, i3);
                float f6rOkeW2 = JDp16.f6rOkeW(f, f2);
                float HFMOOd6dn2 = JDp16.HFMOOd6dn(f6rOkeW2);
                float pCMOplmOO2 = JDp16.pCMOplmOO(f6rOkeW2);
                float f3 = f - HFMOOd6dn2;
                float f4 = f2 - pCMOplmOO2;
                float sqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
                if (izwhodxg == null || sqrt < izwhodxg.ul9uLJUM) {
                    izwhodxg = new izwHodxG(f6rOkeW2, sqrt, HFMOOd6dn2, pCMOplmOO2, i, i3);
                }
            }
            i = i2;
        }
        return izwhodxg;
    }

    public static final PKZt48 vnhhF08tq() {
        PKZt48 pKZt48 = rGxYDgGQl;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FormatItalic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(10.0f, 4.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.HFMOOd6dn(2.21f);
        ol8hshfc.ADIKda(-3.42f, 8.0f);
        ol8hshfc.UgSSdblux(6.0f);
        ol8hshfc.LyrUgTu(3.0f);
        ol8hshfc.HFMOOd6dn(8.0f);
        ol8hshfc.LyrUgTu(-3.0f);
        ol8hshfc.HFMOOd6dn(-2.21f);
        ol8hshfc.ADIKda(3.42f, -8.0f);
        ol8hshfc.UgSSdblux(18.0f);
        ol8hshfc.yzolvGg(4.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        rGxYDgGQl = whjgU2;
        return whjgU2;
    }

    public static boolean w1oFEcp8(Context context) {
        if (LyrUgTu == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean Ads_z = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("MLInfer_cn.google.services")) {
                Ads_z = true;
            }
            LyrUgTu = Boolean.valueOf(Ads_z);
        }
        return LyrUgTu.booleanValue();
    }

    public static EffectDef_mkhcLAB wDcZsq(int i) {
        if (i != 0 && i == 1) {
            return new HzI1INKW();
        }
        return new CV2yo2cE();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] wG8XtF(List list) {
        TIe1hOChq tIe1hOChq;
        float f;
        float f2;
        float f3;
        list.getClass();
        Iterator it = list.iterator();
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        float f6 = -3.4028235E38f;
        boolean Ads_z = false;
        float UI_f7 = Float.MAX_VALUE;
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq2 = (TIe1hOChq) it.next();
            if (tIe1hOChq2.whjgU() == 0) {
                for (VlqFMIt vlqFMIt : tIe1hOChq2.f6rOkeW) {
                    float f8 = vlqFMIt.f6rOkeW;
                    float Ads_f9 = vlqFMIt.whjgU;
                    f4 = Math.min(f4, f8);
                    f5 = Math.max(f5, vlqFMIt.f6rOkeW);
                    UI_f7 = Math.min(UI_f7, Ads_f9);
                    f6 = Math.max(f6, Ads_f9);
                    Ads_z = true;
                }
            } else {
                int whjgU2 = tIe1hOChq2.whjgU();
                int i = 0;
                while (i < whjgU2) {
                    SEssj JDp16 = JDp16(tIe1hOChq2, i);
                    float f10 = JDp16.f6rOkeW;
                    float f11 = JDp16.HFMOOd6dn;
                    float min = Math.min(f10, f11);
                    float max = Math.max(f10, f11);
                    float f12 = JDp16.whjgU;
                    float f13 = JDp16.pCMOplmOO;
                    float min2 = Math.min(f12, f13);
                    Iterator it2 = it;
                    float max2 = Math.max(f12, f13);
                    if (JDp16.ezDzCv6()) {
                        tIe1hOChq = tIe1hOChq2;
                    } else {
                        tIe1hOChq = tIe1hOChq2;
                        float f14 = JDp16.ezDzCv6;
                        float f15 = JDp16.l844Z;
                        float f16 = (((f14 * 3.0f) + (-f10)) - (f15 * 3.0f)) + f11;
                        float f17 = ((f10 - (f14 * 2.0f)) + f15) * 2.0f;
                        float f18 = f14 - f10;
                        if (Math.abs(f16) >= 1.0E-7f) {
                            float f19 = (f17 * f17) - ((f16 * 4.0f) * f18);
                            if (f19 >= TimelineKeyframeEngine.ezDzCv6) {
                                f = 2.0f;
                                f2 = min2;
                                float sqrt = (float) Math.sqrt(f19);
                                float f20 = -f17;
                                float f21 = f16 * 2.0f;
                                float f22 = (f20 + sqrt) / f21;
                                float f23 = (f20 - sqrt) / f21;
                                if (f22 > TimelineKeyframeEngine.ezDzCv6 && f22 < 1.0f) {
                                    float HFMOOd6dn2 = JDp16.HFMOOd6dn(f22);
                                    min = Math.min(min, HFMOOd6dn2);
                                    max = Math.max(max, HFMOOd6dn2);
                                }
                                if (f23 > TimelineKeyframeEngine.ezDzCv6 && f23 < 1.0f) {
                                    float HFMOOd6dn3 = JDp16.HFMOOd6dn(f23);
                                    min = Math.min(min, HFMOOd6dn3);
                                    max = Math.max(max, HFMOOd6dn3);
                                }
                                float f24 = JDp16.ul9uLJUM;
                                float f25 = JDp16.UgSSdblux;
                                f3 = (((f24 * 3.0f) + (-f12)) - (3.0f * f25)) + f13;
                                float f26 = ((f12 - (f24 * f)) + f25) * f;
                                float f27 = f24 - f12;
                                if (Math.abs(f3) >= 1.0E-7f) {
                                    if (Math.abs(f26) > 1.0E-7f) {
                                        float f28 = (-f27) / f26;
                                        if (f28 > TimelineKeyframeEngine.ezDzCv6 && f28 < 1.0f) {
                                            float pCMOplmOO2 = JDp16.pCMOplmOO(f28);
                                            min2 = Math.min(f2, pCMOplmOO2);
                                            max2 = Math.max(max2, pCMOplmOO2);
                                        }
                                    }
                                    min2 = f2;
                                } else {
                                    min2 = f2;
                                    float f29 = (f26 * f26) - ((4.0f * f3) * f27);
                                    if (f29 >= TimelineKeyframeEngine.ezDzCv6) {
                                        float f30 = max;
                                        float sqrt2 = (float) Math.sqrt(f29);
                                        float f31 = -f26;
                                        float f32 = f3 * f;
                                        float f33 = (f31 + sqrt2) / f32;
                                        float f34 = (f31 - sqrt2) / f32;
                                        if (f33 > TimelineKeyframeEngine.ezDzCv6 && f33 < 1.0f) {
                                            float pCMOplmOO3 = JDp16.pCMOplmOO(f33);
                                            min2 = Math.min(min2, pCMOplmOO3);
                                            max2 = Math.max(max2, pCMOplmOO3);
                                        }
                                        if (f34 > TimelineKeyframeEngine.ezDzCv6 && f34 < 1.0f) {
                                            float pCMOplmOO4 = JDp16.pCMOplmOO(f34);
                                            min2 = Math.min(min2, pCMOplmOO4);
                                            max2 = Math.max(max2, pCMOplmOO4);
                                        }
                                        max = f30;
                                    }
                                }
                            }
                        } else if (Math.abs(f17) > 1.0E-7f) {
                            float f35 = (-f18) / f17;
                            if (f35 > TimelineKeyframeEngine.ezDzCv6 && f35 < 1.0f) {
                                float HFMOOd6dn4 = JDp16.HFMOOd6dn(f35);
                                min = Math.min(min, HFMOOd6dn4);
                                max = Math.max(max, HFMOOd6dn4);
                            }
                        }
                        f = 2.0f;
                        f2 = min2;
                        float f242 = JDp16.ul9uLJUM;
                        float f252 = JDp16.UgSSdblux;
                        f3 = (((f242 * 3.0f) + (-f12)) - (3.0f * f252)) + f13;
                        float f262 = ((f12 - (f242 * f)) + f252) * f;
                        float f272 = f242 - f12;
                        if (Math.abs(f3) >= 1.0E-7f) {
                        }
                    }
                    float[] fArr = {min, min2, max, max2};
                    f4 = Math.min(f4, fArr[0]);
                    UI_f7 = Math.min(UI_f7, fArr[1]);
                    f5 = Math.max(f5, fArr[2]);
                    f6 = Math.max(f6, fArr[3]);
                    i++;
                    Ads_z = true;
                    it = it2;
                    tIe1hOChq2 = tIe1hOChq;
                }
            }
            it = it;
        }
        if (Ads_z) {
            return new float[]{f4, UI_f7, f5, f6};
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void wZgCypW(int i, int i2, LinkedHashMap linkedHashMap, boolean Ads_z, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, OeH2scV0n oeH2scV0n4, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        int i4 = i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1429614381);
        int i5 = i3 | (a9wpCYS2.l844Z(i) ? 4 : 2) | (a9wpCYS2.l844Z(i4) ? 32 : 16) | (a9wpCYS2.ADIKda(linkedHashMap) ? 256 : Token.CATCH) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.ADIKda(oeH2scV0n3) ? 1048576 : 524288) | (a9wpCYS2.ADIKda(oeH2scV0n4) ? 8388608 : 4194304);
        if (a9wpCYS2.EdgpIq(i5 & 1, (i5 & 4793491) != 4793490)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                SLua6ZE sLua6ZE = new SLua6ZE(1, clntcv2m, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 22);
                a9wpCYS2.IlzY9q(sLua6ZE);
                NypfFTf = sLua6ZE;
            }
            final igZqu igzqu = (igZqu) NypfFTf;
            long ul9uLJUM2 = Timeline_an1.ul9uLJUM(((Number) P70L5.EdgpIq(sLWuc.ezDzCv6(i, "R"), linkedHashMap)).floatValue(), ((Number) P70L5.EdgpIq(sLWuc.ezDzCv6(i, "G"), linkedHashMap)).floatValue(), ((Number) P70L5.EdgpIq(sLWuc.ezDzCv6(i, "B"), linkedHashMap)).floatValue(), TimelineKeyframeEngine.ezDzCv6, 24);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 whjgU2 = BJ6if9D7.whjgU(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(8.0f)), Ads_z, new wiscaxPx(3), oeH2scV0n);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            EffectDef_ts0.ADIKda(oeH2scV0n2, K1RHrz.wZgCypW(ag92vGOx1, 36.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-514714223, new PoseTrack_VmFU5i(linkedHashMap, i, igzqu), a9wpCYS2), a9wpCYS2, ((i5 >> 15) & 14) | 1572912, 60);
            i4 = i2;
            AAWjF6fH(i4, ((i5 >> 3) & 14) | 384, ul9uLJUM2, a9wpCYS, K1RHrz.wZgCypW(ag92vGOx1, 26.0f));
            xxxBs8 wZgCypW2 = MediaCodec_X5PRUel.wZgCypW(new LayoutWeightElement(1.0f, true), 4.0f, 6.0f);
            uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS, 0);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            AudioDecodeAAC_Merged.pCMOplmOO(i + " · " + ((dLG4I) igzqu).invoke(sLWuc.f6rOkeW.get(i4)), null, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3072, 1010);
            AudioDecodeAAC_Merged.pCMOplmOO(v9PYFr2V.ADIKda("% · ", (int) (((Number) P70L5.EdgpIq(sLWuc.ezDzCv6(i, "Bright"), linkedHashMap)).floatValue() * 100.0f), "%", (int) (((Number) P70L5.EdgpIq(sLWuc.ezDzCv6(i, "Scale"), linkedHashMap)).floatValue() * 100.0f)), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 3456, 1010);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            final int i6 = 0;
            EffectDef_ts0.ADIKda(oeH2scV0n3, K1RHrz.wZgCypW(ag92vGOx1, 36.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-799007430, new HZG6iE9() { // from class: NqFslO
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                    QfjWaFuW1 qfjWaFuW1 = igzqu;
                    switch (i7) {
                        case 0:
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                            int intValue = ((Integer) obj2).intValue();
                            if (!a9wpCYS3.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                                a9wpCYS3.VIhQS3();
                                break;
                            } else {
                                PoseTrack_kDhNd.f6rOkeW(EffectDef_yk.HyZdy(), (String) ((dLG4I) qfjWaFuW1).invoke("Duplicate"), K1RHrz.wZgCypW(ag92vGOx12, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS3, 3456, 0);
                                break;
                            }
                        default:
                            PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj;
                            int intValue2 = ((Integer) obj2).intValue();
                            if (!a9wpCYS4.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                                a9wpCYS4.VIhQS3();
                                break;
                            } else {
                                PKZt48 pKZt48 = Timeline_xc1.LyrUgTu;
                                if (pKZt48 == null) {
                                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int Ads_i8 = eYdkT.f6rOkeW;
                                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                                    oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(6.0f, 19.0f);
                                    HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    HFMOOd6dn2.HFMOOd6dn(8.0f);
                                    HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                                    HFMOOd6dn2.pCMOplmOO(18.0f, 7.0f);
                                    v9PYFr2V.v1apS(HFMOOd6dn2, 6.0f, 7.0f, 12.0f);
                                    lwH0w.LjzdkTaiR(HFMOOd6dn2, 8.0f, 9.0f, 8.0f, 10.0f);
                                    cJndfciT.kYyJL6z(HFMOOd6dn2, 8.0f, 19.0f, 8.0f, 9.0f);
                                    HFMOOd6dn2.AAWjF6fH(15.5f, 4.0f);
                                    HFMOOd6dn2.ADIKda(-1.0f, -1.0f);
                                    HFMOOd6dn2.HFMOOd6dn(-5.0f);
                                    HFMOOd6dn2.ADIKda(-1.0f, 1.0f);
                                    HFMOOd6dn2.pCMOplmOO(5.0f, 4.0f);
                                    HFMOOd6dn2.LyrUgTu(2.0f);
                                    HFMOOd6dn2.HFMOOd6dn(14.0f);
                                    HFMOOd6dn2.pCMOplmOO(19.0f, 4.0f);
                                    HFMOOd6dn2.ezDzCv6();
                                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                    pKZt48 = d5fsfvv1s.whjgU();
                                    Timeline_xc1.LyrUgTu = pKZt48;
                                }
                                PoseTrack_kDhNd.f6rOkeW(pKZt48, (String) ((dLG4I) qfjWaFuW1).invoke("Delete"), K1RHrz.wZgCypW(ag92vGOx12, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS4, 3456, 0);
                                break;
                            }
                    }
                    return rHta768t;
                }
            }, a9wpCYS2), a9wpCYS2, ((i5 >> 18) & 14) | 1572912, 60);
            final int i7 = 1;
            EffectDef_ts0.ADIKda(oeH2scV0n4, K1RHrz.wZgCypW(ag92vGOx1, 36.0f), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-1232971111, new HZG6iE9() { // from class: NqFslO
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    int i72 = i7;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                    QfjWaFuW1 qfjWaFuW1 = igzqu;
                    switch (i72) {
                        case 0:
                            PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                            int intValue = ((Integer) obj2).intValue();
                            if (!a9wpCYS3.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                                a9wpCYS3.VIhQS3();
                                break;
                            } else {
                                PoseTrack_kDhNd.f6rOkeW(EffectDef_yk.HyZdy(), (String) ((dLG4I) qfjWaFuW1).invoke("Duplicate"), K1RHrz.wZgCypW(ag92vGOx12, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS3, 3456, 0);
                                break;
                            }
                        default:
                            PoseTrack_A9wpCYS a9wpCYS4 = (PoseTrack_A9wpCYS) obj;
                            int intValue2 = ((Integer) obj2).intValue();
                            if (!a9wpCYS4.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                                a9wpCYS4.VIhQS3();
                                break;
                            } else {
                                PKZt48 pKZt48 = Timeline_xc1.LyrUgTu;
                                if (pKZt48 == null) {
                                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int Ads_i8 = eYdkT.f6rOkeW;
                                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                                    oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(6.0f, 19.0f);
                                    HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    HFMOOd6dn2.HFMOOd6dn(8.0f);
                                    HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                                    HFMOOd6dn2.pCMOplmOO(18.0f, 7.0f);
                                    v9PYFr2V.v1apS(HFMOOd6dn2, 6.0f, 7.0f, 12.0f);
                                    lwH0w.LjzdkTaiR(HFMOOd6dn2, 8.0f, 9.0f, 8.0f, 10.0f);
                                    cJndfciT.kYyJL6z(HFMOOd6dn2, 8.0f, 19.0f, 8.0f, 9.0f);
                                    HFMOOd6dn2.AAWjF6fH(15.5f, 4.0f);
                                    HFMOOd6dn2.ADIKda(-1.0f, -1.0f);
                                    HFMOOd6dn2.HFMOOd6dn(-5.0f);
                                    HFMOOd6dn2.ADIKda(-1.0f, 1.0f);
                                    HFMOOd6dn2.pCMOplmOO(5.0f, 4.0f);
                                    HFMOOd6dn2.LyrUgTu(2.0f);
                                    HFMOOd6dn2.HFMOOd6dn(14.0f);
                                    HFMOOd6dn2.pCMOplmOO(19.0f, 4.0f);
                                    HFMOOd6dn2.ezDzCv6();
                                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                                    pKZt48 = d5fsfvv1s.whjgU();
                                    Timeline_xc1.LyrUgTu = pKZt48;
                                }
                                PoseTrack_kDhNd.f6rOkeW(pKZt48, (String) ((dLG4I) qfjWaFuW1).invoke("Delete"), K1RHrz.wZgCypW(ag92vGOx12, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS4, 3456, 0);
                                break;
                            }
                    }
                    return rHta768t;
                }
            }, a9wpCYS2), a9wpCYS2, ((i5 >> 21) & 14) | 1572912, 60);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new khF5iL(i, i4, linkedHashMap, Ads_z, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, i3);
        }
    }

    public static final void whjgU(int i, PoseTrack_A9wpCYS a9wpCYS, boolean Ads_z) {
        a9wpCYS.tGbU5au(1924175266);
        int i2 = (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            PoseTrack_SOH0xex.whjgU(v9PYFr2V.ETXmI(((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).fTkY3b8(Timeline_xc1.AAWjF6fH, Timeline_xc1.ADIKda), " · ", ((Boolean) EffectDef_lpDEzQ097.wZgCypW(pQcyLM.whjgU, a9wpCYS).getValue()).booleanValue() ? "N" : Ads_z ? "P" : "F"), new HorizontalAlignElement(DepthMeshTextureRenderer.kYyJL6z), XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262120);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_McCPh7(i, 7, Ads_z);
        }
    }

    public static final void yzolvGg(dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2 = dlg4i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1803054426);
        int i2 = 4;
        int i3 = i | (a9wpCYS2.ADIKda(dlg4i2) ? 4 : 2);
        boolean Ads_z = false;
        boolean z2 = true;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean ADIKda2 = a9wpCYS2.ADIKda(clntcv2m);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == ss1Var) {
                NypfFTf = new SLua6ZE(1, clntcv2m, clnTCv2M.class, "effectLabel", "effectLabel(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 20);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            QfjWaFuW1 qfjWaFuW1 = (igZqu) NypfFTf;
            int i4 = 3;
            ArrayList krCyMP = BVWVeKmIb.krCyMP(BVWVeKmIb.ChGta(new yLL1s(1, 12, 1)), 3);
            int size = krCyMP.size();
            int i5 = 0;
            while (i5 < size) {
                int i6 = i5 + 1;
                List list = (List) krCyMP.get(i5);
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                float f = 1.0f;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, z2, new EffectDef_bnwYWoiN(i4, Ads_z ? (byte) 1 : (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                ArrayList arrayList = krCyMP;
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                }
                Iterator qLct9R1Ik2 = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH, aeKBw8qF.ul9uLJUM, -1694006829, list);
                boolean z3 = Ads_z;
                while (qLct9R1Ik2.hasNext()) {
                    int intValue = ((Number) qLct9R1Ik2.next()).intValue();
                    xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(new LayoutWeightElement(f, z2), XcKdE5p6S.K9OlLG, kw71SC.whjgU(8.0f));
                    wiscaxPx wiscaxpx = new wiscaxPx(z3 ? 1 : 0);
                    boolean l844Z2 = ((i3 & 14) == i2 ? z2 : z3 ? 1 : 0) | a9wpCYS2.l844Z(intValue);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (l844Z2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new VZ5KUK(dlg4i2, intValue, 5);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    xxxBs8 LyrUgTu2 = MediaCodec_X5PRUel.LyrUgTu(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, wiscaxpx, (OeH2scV0n) NypfFTf2, 11), 8.0f);
                    uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 48);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu2);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg3);
                    PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi2);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
                    float f2 = f;
                    Ag92vGOx1 ag92vGOx12 = ag92vGOx1;
                    AAWjF6fH(intValue, 432, XcKdE5p6S.lfEweIeJ, a9wpCYS2, K1RHrz.wZgCypW(ag92vGOx1, 32.0f));
                    String str = (String) ((dLG4I) qfjWaFuW1).invoke(sLWuc.f6rOkeW.get(intValue));
                    long j = XcKdE5p6S.IexGxNR;
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(10);
                    boolean Ads_z4 = z3 ? 1 : 0;
                    boolean z5 = z2;
                    a9wpCYS2 = a9wpCYS;
                    AudioDecodeAAC_Merged.pCMOplmOO(str, null, j, kYyJL6z, null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, 3456, 1010);
                    a9wpCYS2.VqSO4Lt(z5);
                    z3 = false;
                    z2 = z5;
                    f = f2;
                    ag92vGOx1 = ag92vGOx12;
                    ss1Var = ss1Var;
                    size = size;
                    i2 = i2;
                    dlg4i2 = dlg4i;
                }
                a9wpCYS2.VqSO4Lt(z3 ? 1 : 0);
                a9wpCYS2.VqSO4Lt(z2);
                i5 = i6;
                krCyMP = arrayList;
                i4 = 3;
                dlg4i2 = dlg4i;
                Ads_z = z3;
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new wMi0ucE(dlg4i, i, 2);
        }
    }

    public abstract void HyZdy(VuPSoDTsD vuPSoDTsD, float f, float f2);
}
