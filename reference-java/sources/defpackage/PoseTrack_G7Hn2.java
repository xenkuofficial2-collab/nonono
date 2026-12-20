package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_G7Hn2 extends WPeoRG implements eMW3Cfj, PncqM, zDXvvp {
    public boolean JDp16;
    public final fz3a4 LjzdkTaiR;
    public float YjE2wtb2;
    public final SirIUQ efpUr;
    public Graphics_ZoajxBLm j8bBm6Bc;
    public final boolean kYyJL6z;
    public UI_TlcbcM lfEweIeJ;
    public final uTRiuyr nccOKIk2y;
    public final float u7AVZt5;
    public UI_iu0 wG8XtF;
    public long wDcZsq = 0;
    public final V4v3QFHZ rDKpR1 = new V4v3QFHZ();

    public PoseTrack_G7Hn2(fz3a4 fz3a4Var, boolean Ads_z, float f, uTRiuyr utriuyr, SirIUQ sirIUQ) {
        this.LjzdkTaiR = fz3a4Var;
        this.kYyJL6z = Ads_z;
        this.u7AVZt5 = f;
        this.nccOKIk2y = utriuyr;
        this.efpUr = sirIUQ;
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        UI_TlcbcM tlcbcM = this.lfEweIeJ;
        if (tlcbcM != null) {
            this.j8bBm6Bc = null;
            EffectDef_ZbzY8.O6GpiiET(this);
            MediaCodec_khwFzL khwfzl = tlcbcM.ETXmI;
            Graphics_ZoajxBLm zoajxBLm = (Graphics_ZoajxBLm) ((LinkedHashMap) khwfzl.AAWjF6fH).get(this);
            if (zoajxBLm != null) {
                zoajxBLm.whjgU();
                LinkedHashMap linkedHashMap = (LinkedHashMap) khwfzl.AAWjF6fH;
                Graphics_ZoajxBLm zoajxBLm2 = (Graphics_ZoajxBLm) linkedHashMap.get(this);
                if (zoajxBLm2 != null) {
                }
                linkedHashMap.remove(this);
                tlcbcM.QVd7WzeM.add(zoajxBLm);
            }
        }
    }

    public final void SVzd8(Nl46VIvX nl46VIvX) {
        Graphics_ZoajxBLm zoajxBLm;
        if (!(nl46VIvX instanceof Vn6PGL)) {
            if (nl46VIvX instanceof RGoCLKT) {
                Graphics_ZoajxBLm zoajxBLm2 = this.j8bBm6Bc;
                if (zoajxBLm2 != null) {
                    zoajxBLm2.ezDzCv6();
                    return;
                }
                return;
            }
            if (!(nl46VIvX instanceof PHSQKfgDR) || (zoajxBLm = this.j8bBm6Bc) == null) {
                return;
            }
            zoajxBLm.ezDzCv6();
            return;
        }
        Vn6PGL vn6PGL = (Vn6PGL) nl46VIvX;
        long j = this.wDcZsq;
        float f = this.YjE2wtb2;
        UI_TlcbcM tlcbcM = this.lfEweIeJ;
        if (tlcbcM == null) {
            Object obj = (View) GLRender_Nah0nt.u7AVZt5(this, AndroidCompositionLocals_androidKt.UgSSdblux);
            while (!(obj instanceof ViewGroup)) {
                Object parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    Analytics_BvM6dqV.UgSSdblux(obj, ". Are you overriding LocalView and providing a View that Net_is not attached to the view hierarchy?", "Couldn't find a valid parent for ");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    UI_TlcbcM tlcbcM2 = new UI_TlcbcM(viewGroup.getContext());
                    viewGroup.addView(tlcbcM2);
                    tlcbcM = tlcbcM2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof UI_TlcbcM) {
                        tlcbcM = (UI_TlcbcM) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.lfEweIeJ = tlcbcM;
        }
        ArrayList arrayList = tlcbcM.AAWjF6fH;
        MediaCodec_khwFzL khwfzl = tlcbcM.ETXmI;
        LinkedHashMap linkedHashMap = (LinkedHashMap) khwfzl.AAWjF6fH;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) khwfzl.AAWjF6fH;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) khwfzl.QVd7WzeM;
        Graphics_ZoajxBLm zoajxBLm3 = (Graphics_ZoajxBLm) linkedHashMap.get(this);
        int i2 = 1;
        if (zoajxBLm3 == null) {
            ArrayList arrayList2 = tlcbcM.QVd7WzeM;
            arrayList2.getClass();
            zoajxBLm3 = (Graphics_ZoajxBLm) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (zoajxBLm3 == null) {
                if (tlcbcM.yzolvGg > oq9Xze3p.NypfFTf(arrayList)) {
                    zoajxBLm3 = new Graphics_ZoajxBLm(tlcbcM.getContext());
                    tlcbcM.addView(zoajxBLm3);
                    arrayList.add(zoajxBLm3);
                } else {
                    zoajxBLm3 = (Graphics_ZoajxBLm) arrayList.get(tlcbcM.yzolvGg);
                    PoseTrack_G7Hn2 g7Hn2 = (PoseTrack_G7Hn2) linkedHashMap3.get(zoajxBLm3);
                    if (g7Hn2 != null) {
                        g7Hn2.j8bBm6Bc = null;
                        EffectDef_ZbzY8.O6GpiiET(g7Hn2);
                        Graphics_ZoajxBLm zoajxBLm4 = (Graphics_ZoajxBLm) linkedHashMap2.get(g7Hn2);
                        if (zoajxBLm4 != null) {
                        }
                        linkedHashMap2.remove(g7Hn2);
                        zoajxBLm3.whjgU();
                    }
                }
                int i3 = tlcbcM.yzolvGg;
                if (i3 < tlcbcM.ADIKda - 1) {
                    tlcbcM.yzolvGg = i3 + 1;
                } else {
                    tlcbcM.yzolvGg = 0;
                }
            }
            linkedHashMap2.put(this, zoajxBLm3);
            linkedHashMap3.put(zoajxBLm3, this);
        }
        Graphics_ZoajxBLm zoajxBLm5 = zoajxBLm3;
        int JYycKj = ModelVideoImportPipeline.JYycKj(f);
        long f6rOkeW = this.nccOKIk2y.f6rOkeW();
        this.efpUr.f6rOkeW();
        zoajxBLm5.f6rOkeW(vn6PGL, this.kYyJL6z, j, JYycKj, f6rOkeW, new GLRender_Bf9bOH(i2, this));
        this.j8bBm6Bc = zoajxBLm5;
        EffectDef_ZbzY8.O6GpiiET(this);
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new Graphics_cGuGna(this, null, 13), 3);
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
        t77yt68.whjgU();
        UI_iu0 iu0Var = this.wG8XtF;
        if (iu0Var != null) {
            float f = this.YjE2wtb2;
            long f6rOkeW = this.nccOKIk2y.f6rOkeW();
            float floatValue = ((Number) ((trRDpaY) iu0Var.QVd7WzeM).ul9uLJUM()).floatValue();
            if (floatValue > TimelineKeyframeEngine.ezDzCv6) {
                long ezDzCv6 = FLGa5.ezDzCv6(f6rOkeW, floatValue);
                if (iu0Var.ADIKda) {
                    float intBitsToFloat = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32));
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L));
                    UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
                    long kYyJL6z = un0Var.kYyJL6z();
                    un0Var.rGxYDgGQl().HFMOOd6dn();
                    try {
                        ((UI_UCRH6ME) un0Var.AAWjF6fH).pCMOplmOO(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intBitsToFloat, intBitsToFloat2, 1);
                        GH189hEdB.nRQYckxJL(t77yt68, ezDzCv6, f, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.BREAK);
                    } finally {
                        v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
                    }
                } else {
                    GH189hEdB.nRQYckxJL(t77yt68, ezDzCv6, f, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.BREAK);
                }
            }
        }
        aj7olK rGxYDgGQl = iPZeZUvD1.AAWjF6fH.rGxYDgGQl();
        Graphics_ZoajxBLm zoajxBLm = this.j8bBm6Bc;
        if (zoajxBLm != null) {
            long j = this.wDcZsq;
            int JYycKj = ModelVideoImportPipeline.JYycKj(this.YjE2wtb2);
            long f6rOkeW2 = this.nccOKIk2y.f6rOkeW();
            this.efpUr.f6rOkeW();
            zoajxBLm.ul9uLJUM(j, f6rOkeW2, JYycKj);
            zoajxBLm.draw(Graphics_Huh3c.f6rOkeW(rGxYDgGQl));
        }
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    @Override // defpackage.zDXvvp
    public final void rj2oTU(long j) {
        float JYycKj;
        this.JDp16 = true;
        RIs4oPKOG rIs4oPKOG = EffectDef_ts0.tGbU5au(this).rDKpR1;
        this.wDcZsq = EffectDef_VVuLd.w1oFEcp8(j);
        float f = this.u7AVZt5;
        if (Float.isNaN(f)) {
            long j2 = this.wDcZsq;
            float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
            JYycKj = GXIrryl0.l844Z((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)) / 2.0f;
            if (this.kYyJL6z) {
                JYycKj += rIs4oPKOG.JYycKj(10.0f);
            }
        } else {
            JYycKj = rIs4oPKOG.JYycKj(f);
        }
        this.YjE2wtb2 = JYycKj;
        V4v3QFHZ v4v3QFHZ = this.rDKpR1;
        Object[] objArr = v4v3QFHZ.f6rOkeW;
        int i = v4v3QFHZ.whjgU;
        for (int i2 = 0; i2 < i; i2++) {
            SVzd8((Nl46VIvX) objArr[i2]);
        }
        v4v3QFHZ.ezDzCv6();
    }
}
