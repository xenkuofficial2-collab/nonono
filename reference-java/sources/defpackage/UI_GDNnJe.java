package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class UI_GDNnJe implements bJTeW, View.OnAttachStateChangeListener {
    public final UI_PxYfQ AAWjF6fH;
    public final Graphics_x1Yof7A ADIKda;
    public final Graphics_lLZOWzJQI LjzdkTaiR;
    public HofVLF O6GpiiET;
    public MediaCodec_y40 QVd7WzeM;
    public Gd97N qLct9R1Ik;
    public final Gd97N rGxYDgGQl;
    public long rj2oTU;
    public boolean v1apS;
    public final ArrayList ETXmI = new ArrayList();
    public final long yzolvGg = 100;
    public e92Mkzi LyrUgTu = e92Mkzi.ADIKda;
    public boolean wZgCypW = true;
    public final aUIWPV K9OlLG = EffectDef_kpF3wsvz.whjgU(1, 6, null);
    public final Handler VqSO4Lt = new Handler(Looper.getMainLooper());

    public UI_GDNnJe(Graphics_x1Yof7A x1yof7a, UI_PxYfQ pxYfQ) {
        this.ADIKda = x1yof7a;
        this.AAWjF6fH = pxYfQ;
        Gd97N gd97N = hr146OA9.f6rOkeW;
        gd97N.getClass();
        this.qLct9R1Ik = gd97N;
        this.rGxYDgGQl = new Gd97N();
        this.O6GpiiET = new HofVLF(x1yof7a.getSemanticsOwner().f6rOkeW(), gd97N);
        this.LjzdkTaiR = new Graphics_lLZOWzJQI(3, this);
    }

    public final void AAWjF6fH(fREUByvd freubyvd, HofVLF hofVLF) {
        PoseTrack_yDcdHD8C ydcdhd8c = new PoseTrack_yDcdHD8C(hofVLF, 1, this);
        freubyvd.getClass();
        List AAWjF6fH = fREUByvd.AAWjF6fH(4, freubyvd);
        int size = AAWjF6fH.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = AAWjF6fH.get(i2);
            if (HFMOOd6dn().f6rOkeW(((fREUByvd) obj).HFMOOd6dn)) {
                ydcdhd8c.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
        List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, freubyvd);
        int size2 = AAWjF6fH2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            fREUByvd freubyvd2 = (fREUByvd) AAWjF6fH2.get(i3);
            Jl9j4PdX HFMOOd6dn = HFMOOd6dn();
            int i4 = freubyvd2.HFMOOd6dn;
            if (HFMOOd6dn.f6rOkeW(i4)) {
                Gd97N gd97N = this.rGxYDgGQl;
                if (gd97N.f6rOkeW(i4)) {
                    Object whjgU = gd97N.whjgU(i4);
                    if (whjgU == null) {
                        throw v9PYFr2V.l844Z("node not present in pruned tree before this change");
                    }
                    AAWjF6fH(freubyvd2, (HofVLF) whjgU);
                } else {
                    continue;
                }
            }
        }
    }

    public final void ADIKda() {
        MediaCodec_y40 y40Var = this.QVd7WzeM;
        if (y40Var == null) {
            return;
        }
        Object obj = y40Var.AAWjF6fH;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.ETXmI;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            i9CcDWfuo i9ccdwfuo = (i9CcDWfuo) arrayList.get(i);
            int ordinal = i9ccdwfuo.ezDzCv6.ordinal();
            if (ordinal == 0) {
                gUgBW1mY gugbw1my = i9ccdwfuo.ul9uLJUM;
                if (gugbw1my != null) {
                    ViewStructure viewStructure = (ViewStructure) gugbw1my.AAWjF6fH;
                    if (Build.VERSION.SDK_INT >= 29) {
                        UI_AbvFo.rhcemTaC(MediaCodec_glQZ3n.VqSO4Lt(obj), viewStructure);
                    }
                }
            } else {
                if (ordinal != 1) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                AutofillId K9OlLG = y40Var.K9OlLG(i9ccdwfuo.f6rOkeW);
                if (K9OlLG != null && Build.VERSION.SDK_INT >= 29) {
                    UI_AbvFo.qKXwb9(MediaCodec_glQZ3n.VqSO4Lt(obj), K9OlLG);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            UI_AbvFo.RB9Whqf(MediaCodec_glQZ3n.VqSO4Lt(obj), ((View) y40Var.QVd7WzeM).getAutofillId(), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ETXmI(int i, fREUByvd freubyvd) {
        dLG4I dlg4i;
        int i2;
        G47j96X g47j96X;
        gUgBW1mY gugbw1my;
        String u7AVZt5;
        int size;
        dLG4I dlg4i2;
        if (pCMOplmOO()) {
            J0ipPBO j0ipPBO = freubyvd.ul9uLJUM.ADIKda;
            Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(bY4lO.YjE2wtb2);
            if (HFMOOd6dn == null) {
                HFMOOd6dn = null;
            }
            Boolean bool = (Boolean) HFMOOd6dn;
            if (this.LyrUgTu == e92Mkzi.ADIKda && EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE)) {
                Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(cSlMYE7u.ETXmI);
                if (HFMOOd6dn2 == null) {
                    HFMOOd6dn2 = null;
                }
                mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn2;
                if (mvn6m5 != null && (dlg4i2 = (dLG4I) mvn6m5.whjgU) != null) {
                }
            } else if (this.LyrUgTu == e92Mkzi.AAWjF6fH && EffectDef_kpF3wsvz.efpUr(bool, Boolean.FALSE)) {
                Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(cSlMYE7u.ETXmI);
                if (HFMOOd6dn3 == null) {
                    HFMOOd6dn3 = null;
                }
                mVN6m5 mvn6m52 = (mVN6m5) HFMOOd6dn3;
                if (mvn6m52 != null && (dlg4i = (dLG4I) mvn6m52.whjgU) != null) {
                }
            }
            int i3 = freubyvd.HFMOOd6dn;
            MediaCodec_y40 y40Var = this.QVd7WzeM;
            if (y40Var != null && (i2 = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillId = this.ADIKda.getAutofillId();
                fREUByvd ETXmI = freubyvd.ETXmI();
                int i4 = freubyvd.HFMOOd6dn;
                if (ETXmI == null || (autofillId = y40Var.K9OlLG(ETXmI.HFMOOd6dn)) != null) {
                    gUgBW1mY gugbw1my2 = i2 >= 29 ? new gUgBW1mY(12, UI_AbvFo.Jtx7w0m(MediaCodec_glQZ3n.VqSO4Lt(y40Var.AAWjF6fH), autofillId, i4)) : null;
                    if (gugbw1my2 != null) {
                        ViewStructure viewStructure = (ViewStructure) gugbw1my2.AAWjF6fH;
                        ve0l8Zy8R ve0l8zy8r = freubyvd.ul9uLJUM;
                        y2rNGlqb y2rnglqb = bY4lO.IexGxNR;
                        J0ipPBO j0ipPBO2 = ve0l8zy8r.ADIKda;
                        if (!j0ipPBO2.ezDzCv6(y2rnglqb)) {
                            Bundle extras = viewStructure.getExtras();
                            if (extras != null) {
                                extras.putLong("android.view.contentcapture.EventTimestamp", this.rj2oTU);
                                extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            Object HFMOOd6dn4 = j0ipPBO2.HFMOOd6dn(bY4lO.u7AVZt5);
                            if (HFMOOd6dn4 == null) {
                                HFMOOd6dn4 = null;
                            }
                            String str = (String) HFMOOd6dn4;
                            if (str != null) {
                                viewStructure.setId(i4, null, null, str);
                            }
                            Object HFMOOd6dn5 = j0ipPBO2.HFMOOd6dn(bY4lO.yzolvGg);
                            if (HFMOOd6dn5 == null) {
                                HFMOOd6dn5 = null;
                            }
                            if (((Boolean) HFMOOd6dn5) != null) {
                                viewStructure.setClassName("android.widget.ViewGroup");
                            }
                            Object HFMOOd6dn6 = j0ipPBO2.HFMOOd6dn(bY4lO.efpUr);
                            if (HFMOOd6dn6 == null) {
                                HFMOOd6dn6 = null;
                            }
                            List list = (List) HFMOOd6dn6;
                            if (list != null) {
                                viewStructure.setClassName("android.widget.TextView");
                                viewStructure.setText(YoWW48r.f6rOkeW(list, "\n", null, 62));
                            }
                            Object HFMOOd6dn7 = j0ipPBO2.HFMOOd6dn(bY4lO.JDp16);
                            if (HFMOOd6dn7 == null) {
                                HFMOOd6dn7 = null;
                            }
                            Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) HFMOOd6dn7;
                            if (zmx3Uz2p != null) {
                                viewStructure.setClassName("android.widget.EditText");
                                viewStructure.setText(zmx3Uz2p);
                            }
                            Object HFMOOd6dn8 = j0ipPBO2.HFMOOd6dn(bY4lO.f6rOkeW);
                            if (HFMOOd6dn8 == null) {
                                HFMOOd6dn8 = null;
                            }
                            List list2 = (List) HFMOOd6dn8;
                            if (list2 != null) {
                                viewStructure.setContentDescription(YoWW48r.f6rOkeW(list2, "\n", null, 62));
                            }
                            Object HFMOOd6dn9 = j0ipPBO2.HFMOOd6dn(bY4lO.kYyJL6z);
                            if (HFMOOd6dn9 == null) {
                                HFMOOd6dn9 = null;
                            }
                            wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn9;
                            if (wiscaxpx != null && (u7AVZt5 = PoseTrack_WFQv2VwP.u7AVZt5(wiscaxpx.f6rOkeW)) != null) {
                                viewStructure.setClassName(u7AVZt5);
                            }
                            QM13DLl5f ETXmI2 = PoseTrack_WFQv2VwP.ETXmI(ve0l8zy8r);
                            if (ETXmI2 != null) {
                                z3U0iR z3u0ir = ETXmI2.f6rOkeW;
                                k9aSAXlAz k9asaxlaz = z3u0ir.whjgU;
                                RIs4oPKOG rIs4oPKOG = z3u0ir.HFMOOd6dn;
                                viewStructure.setTextStyle(rIs4oPKOG.QsFrG() * rIs4oPKOG.f6rOkeW() * zqRE0.ezDzCv6(k9asaxlaz.f6rOkeW.whjgU), 0, 0, 0);
                            }
                            S5IhT ul9uLJUM = freubyvd.ul9uLJUM();
                            if (ul9uLJUM != null) {
                                S5IhT s5IhT = ul9uLJUM.VlVBNV4cW().v1apS ? ul9uLJUM : null;
                                if (s5IhT != null) {
                                    g47j96X = freubyvd.f6rOkeW(s5IhT);
                                    float f = g47j96X.f6rOkeW;
                                    float f2 = g47j96X.whjgU;
                                    viewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (g47j96X.ezDzCv6 - f), (int) (g47j96X.ul9uLJUM - f2));
                                    gugbw1my = gugbw1my2;
                                    if (gugbw1my != null) {
                                        this.ETXmI.add(new i9CcDWfuo(i3, this.rj2oTU, KbE1GJrs8.ADIKda, gugbw1my));
                                    }
                                    List AAWjF6fH = fREUByvd.AAWjF6fH(4, freubyvd);
                                    size = AAWjF6fH.size();
                                    int i5 = 0;
                                    for (int i6 = 0; i6 < size; i6++) {
                                        Object obj = AAWjF6fH.get(i6);
                                        if (HFMOOd6dn().f6rOkeW(((fREUByvd) obj).HFMOOd6dn)) {
                                            ETXmI(i5, (fREUByvd) obj);
                                            i5++;
                                        }
                                    }
                                }
                            }
                            g47j96X = G47j96X.l844Z;
                            float f3 = g47j96X.f6rOkeW;
                            float f22 = g47j96X.whjgU;
                            viewStructure.setDimens((int) f3, (int) f22, 0, 0, (int) (g47j96X.ezDzCv6 - f3), (int) (g47j96X.ul9uLJUM - f22));
                            gugbw1my = gugbw1my2;
                            if (gugbw1my != null) {
                            }
                            List AAWjF6fH2 = fREUByvd.AAWjF6fH(4, freubyvd);
                            size = AAWjF6fH2.size();
                            int UI_i52 = 0;
                            while (i6 < size) {
                            }
                        }
                    }
                }
            }
            gugbw1my = null;
            if (gugbw1my != null) {
            }
            List AAWjF6fH22 = fREUByvd.AAWjF6fH(4, freubyvd);
            size = AAWjF6fH22.size();
            int i522 = 0;
            while (i6 < size) {
            }
        }
    }

    public final Jl9j4PdX HFMOOd6dn() {
        if (this.wZgCypW) {
            this.wZgCypW = false;
            this.qLct9R1Ik = AudioDecodeAAC_Merged.kYyJL6z(this.ADIKda.getSemanticsOwner());
            this.rj2oTU = System.currentTimeMillis();
        }
        return this.qLct9R1Ik;
    }

    public final void LyrUgTu() {
        Gd97N gd97N = this.rGxYDgGQl;
        gd97N.ezDzCv6();
        Jl9j4PdX HFMOOd6dn = HFMOOd6dn();
        int[] iArr = HFMOOd6dn.whjgU;
        Object[] objArr = HFMOOd6dn.ezDzCv6;
        long[] jArr = HFMOOd6dn.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            gd97N.pCMOplmOO(iArr[i4], new HofVLF(((AygWxDl) objArr[i4]).f6rOkeW, HFMOOd6dn()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.O6GpiiET = new HofVLF(this.ADIKda.getSemanticsOwner().f6rOkeW(), HFMOOd6dn());
    }

    public final void QVd7WzeM(int i, String str) {
        MediaCodec_y40 y40Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (y40Var = this.QVd7WzeM) != null) {
            AutofillId K9OlLG = y40Var.K9OlLG(i);
            if (K9OlLG == null) {
                throw v9PYFr2V.l844Z("Invalid content capture ID");
            }
            if (i2 >= 29) {
                UI_AbvFo.hnbcH(MediaCodec_glQZ3n.VqSO4Lt(y40Var.AAWjF6fH), K9OlLG, str);
            }
        }
    }

    public final void UgSSdblux(Jl9j4PdX jl9j4PdX) {
        int[] iArr;
        int[] iArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        Jl9j4PdX jl9j4PdX2 = jl9j4PdX;
        int[] iArr3 = jl9j4PdX2.whjgU;
        long[] jArr = jl9j4PdX2.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j5 = jArr[i3];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j5 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        HofVLF hofVLF = (HofVLF) this.rGxYDgGQl.whjgU(i7);
                        AygWxDl aygWxDl = (AygWxDl) jl9j4PdX2.whjgU(i7);
                        fREUByvd freubyvd = aygWxDl != null ? aygWxDl.f6rOkeW : null;
                        if (freubyvd == null) {
                            throw v9PYFr2V.l844Z("Ads_no value for specified key");
                        }
                        j2 = j6;
                        int Ads_i8 = freubyvd.HFMOOd6dn;
                        J0ipPBO j0ipPBO = freubyvd.ul9uLJUM.ADIKda;
                        if (hofVLF == null) {
                            Object[] objArr = j0ipPBO.whjgU;
                            long[] jArr2 = j0ipPBO.f6rOkeW;
                            int length2 = jArr2.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int UI_i9 = i4;
                                int i10 = 0;
                                while (true) {
                                    long j7 = jArr2[i10];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                y2rNGlqb y2rnglqb = (y2rNGlqb) objArr[(i10 << 3) + i12];
                                                y2rNGlqb y2rnglqb2 = bY4lO.efpUr;
                                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb, y2rnglqb2)) {
                                                    Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(y2rnglqb2);
                                                    if (HFMOOd6dn == null) {
                                                        HFMOOd6dn = null;
                                                    }
                                                    List list = (List) HFMOOd6dn;
                                                    QVd7WzeM(Ads_i8, String.valueOf(list != null ? (Zmx3Uz2p) BVWVeKmIb.Jtx7w0m(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> UI_i9;
                                        }
                                        if (i11 != UI_i9) {
                                            break;
                                        }
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    j5 = j;
                                    UI_i9 = 8;
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            Object[] objArr2 = j0ipPBO.whjgU;
                            long[] jArr3 = j0ipPBO.f6rOkeW;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                long[] jArr4 = jArr3;
                                int i13 = 0;
                                while (true) {
                                    long j8 = jArr4[i13];
                                    long[] jArr5 = jArr4;
                                    i = i6;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                        int i15 = 0;
                                        while (i15 < i14) {
                                            if ((j8 & 255) < 128) {
                                                j3 = j8;
                                                y2rNGlqb y2rnglqb3 = (y2rNGlqb) objArr2[(i13 << 3) + i15];
                                                y2rNGlqb y2rnglqb4 = bY4lO.efpUr;
                                                if (EffectDef_kpF3wsvz.efpUr(y2rnglqb3, y2rnglqb4)) {
                                                    Object HFMOOd6dn2 = hofVLF.f6rOkeW.ADIKda.HFMOOd6dn(y2rnglqb4);
                                                    if (HFMOOd6dn2 == null) {
                                                        HFMOOd6dn2 = null;
                                                    }
                                                    List list2 = (List) HFMOOd6dn2;
                                                    Zmx3Uz2p zmx3Uz2p = list2 != null ? (Zmx3Uz2p) BVWVeKmIb.Jtx7w0m(list2) : null;
                                                    Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(y2rnglqb4);
                                                    if (HFMOOd6dn3 == null) {
                                                        HFMOOd6dn3 = null;
                                                    }
                                                    List list3 = (List) HFMOOd6dn3;
                                                    Zmx3Uz2p zmx3Uz2p2 = list3 != null ? (Zmx3Uz2p) BVWVeKmIb.Jtx7w0m(list3) : null;
                                                    if (!EffectDef_kpF3wsvz.efpUr(zmx3Uz2p, zmx3Uz2p2)) {
                                                        QVd7WzeM(Ads_i8, String.valueOf(zmx3Uz2p2));
                                                    }
                                                }
                                            } else {
                                                j3 = j8;
                                            }
                                            i15++;
                                            j8 = j3 >> 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                    }
                                    if (i13 == length3) {
                                        break;
                                    }
                                    i13++;
                                    i6 = i;
                                    jArr4 = jArr5;
                                }
                                i2 = 8;
                            }
                        }
                        i = i6;
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        j = j5;
                        c = c2;
                        j2 = j6;
                        i = i6;
                        i2 = i4;
                    }
                    j5 = j >> i2;
                    i6 = i + 1;
                    i4 = i2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    jl9j4PdX2 = jl9j4PdX;
                }
                iArr = iArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            jl9j4PdX2 = jl9j4PdX;
            iArr3 = iArr;
        }
    }

    @Override // defpackage.bJTeW
    public final void f6rOkeW(fQrfCTWK fqrfctwk) {
        yzolvGg(this.ADIKda.getSemanticsOwner().f6rOkeW());
        ADIKda();
        this.QVd7WzeM = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        if (r8 != r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r7.yzolvGg, r0) == r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        return r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007c -> B:11:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(ZoQjxgQI zoQjxgQI) {
        ArFPeGV arFPeGV;
        int i;
        HbTBl hbTBl;
        if (zoQjxgQI instanceof ArFPeGV) {
            arFPeGV = (ArFPeGV) zoQjxgQI;
            int i2 = arFPeGV.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                arFPeGV.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = arFPeGV.AAWjF6fH;
                i = arFPeGV.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    aUIWPV auiwpv = this.K9OlLG;
                    auiwpv.getClass();
                    hbTBl = new HbTBl(auiwpv);
                } else if (i == 1) {
                    hbTBl = arFPeGV.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return RHta768t.f6rOkeW;
                    }
                    hbTBl.ezDzCv6();
                    if (pCMOplmOO()) {
                        ADIKda();
                    }
                    if (!this.v1apS) {
                        this.v1apS = true;
                        this.VqSO4Lt.post(this.LjzdkTaiR);
                    }
                    arFPeGV.ADIKda = hbTBl;
                    arFPeGV.ETXmI = 2;
                } else {
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hbTBl = arFPeGV.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                arFPeGV.ADIKda = hbTBl;
                arFPeGV.ETXmI = 1;
                obj = hbTBl.whjgU(arFPeGV);
            }
        }
        arFPeGV = new ArFPeGV(this, zoQjxgQI);
        Object obj2 = arFPeGV.AAWjF6fH;
        i = arFPeGV.ETXmI;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        arFPeGV.ADIKda = hbTBl;
        arFPeGV.ETXmI = 1;
        obj2 = hbTBl.whjgU(arFPeGV);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.VqSO4Lt.removeCallbacks(this.LjzdkTaiR);
        this.QVd7WzeM = null;
    }

    public final boolean pCMOplmOO() {
        return this.QVd7WzeM != null;
    }

    @Override // defpackage.bJTeW
    public final void whjgU(fQrfCTWK fqrfctwk) {
        this.QVd7WzeM = (MediaCodec_y40) this.AAWjF6fH.f6rOkeW();
        ETXmI(-1, this.ADIKda.getSemanticsOwner().f6rOkeW());
        ADIKda();
    }

    public final void yzolvGg(fREUByvd freubyvd) {
        if (pCMOplmOO()) {
            this.ETXmI.add(new i9CcDWfuo(freubyvd.HFMOOd6dn, this.rj2oTU, KbE1GJrs8.AAWjF6fH, null));
            List AAWjF6fH = fREUByvd.AAWjF6fH(4, freubyvd);
            int size = AAWjF6fH.size();
            for (int i = 0; i < size; i++) {
                yzolvGg((fREUByvd) AAWjF6fH.get(i));
            }
        }
    }
}
