package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.nestedscroll.MediaCodec_X5PRUel;
import com.eureka.keytools.R;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class PoseTrack_NaYVBm extends ViewGroup implements UI_BSqCq, bnLQp8dAu, bbtW6mww, UI_IvJGt {
    public final View AAWjF6fH;
    public final WHiAFgHTk ADIKda;
    public OeH2scV0n ETXmI;
    public final tmR69jjw0 JDp16;
    public xxxBs8 K9OlLG;
    public long LjzdkTaiR;
    public OeH2scV0n LyrUgTu;
    public bjqj4mf O6GpiiET;
    public final G03L4g QVd7WzeM;
    public dLG4I VqSO4Lt;
    public int YjE2wtb2;
    public dLG4I efpUr;
    public UI_E9psu kYyJL6z;
    public final MKA2OqNGg lfEweIeJ;
    public final SfkinLMiv nccOKIk2y;
    public RIs4oPKOG qLct9R1Ik;
    public boolean rDKpR1;
    public fQrfCTWK rGxYDgGQl;
    public dLG4I rj2oTU;
    public final SfkinLMiv u7AVZt5;
    public final int[] v1apS;
    public int wDcZsq;
    public final int[] wG8XtF;
    public OeH2scV0n wZgCypW;
    public boolean yzolvGg;

    public PoseTrack_NaYVBm(Context context, obTvKK6 obtvkk6, int i, WHiAFgHTk wHiAFgHTk, View view, G03L4g g03L4g) {
        super(context);
        this.ADIKda = wHiAFgHTk;
        this.AAWjF6fH = view;
        this.QVd7WzeM = g03L4g;
        LinkedHashMap linkedHashMap = PoseTrack_LJ0aewi8N.f6rOkeW;
        setTag(R.id.androidx_compose_ui_view_composition_context, obtvkk6);
        int i2 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        UI_k8uVWV89Z k8uvwv89z = (UI_k8uVWV89Z) this;
        UI_YLklNBk9A.ezDzCv6(this, new UI_GQcdfcXv(k8uvwv89z, i2));
        Graphics_fW5TN4.UgSSdblux(this, this);
        this.ETXmI = PoseTrack_h3ukQ.LjzdkTaiR;
        this.LyrUgTu = PoseTrack_h3ukQ.v1apS;
        this.wZgCypW = PoseTrack_h3ukQ.O6GpiiET;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        this.K9OlLG = ag92vGOx1;
        this.qLct9R1Ik = EffectDef_b22.ul9uLJUM();
        int i3 = 2;
        this.v1apS = new int[2];
        this.LjzdkTaiR = 0L;
        int i4 = 1;
        this.u7AVZt5 = new SfkinLMiv(k8uvwv89z, i4);
        this.nccOKIk2y = new SfkinLMiv(k8uvwv89z, i2);
        this.wG8XtF = new int[2];
        this.YjE2wtb2 = Integer.MIN_VALUE;
        this.wDcZsq = Integer.MIN_VALUE;
        this.JDp16 = new tmR69jjw0(2);
        MKA2OqNGg mKA2OqNGg = new MKA2OqNGg(3);
        mKA2OqNGg.v1apS = k8uvwv89z;
        xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(MediaCodec_X5PRUel.f6rOkeW(ag92vGOx1, AudioDecodeAAC_Merged.f6rOkeW, wHiAFgHTk), true, PoseTrack_b2K87u.v1apS);
        qEHlM0 qehlm0 = new qEHlM0();
        qehlm0.f6rOkeW = new JdAbfZ(k8uvwv89z, i4);
        lhl4S1Q4 lhl4s1q4 = new lhl4S1Q4();
        lhl4S1Q4 lhl4s1q42 = qehlm0.whjgU;
        if (lhl4s1q42 != null) {
            lhl4s1q42.AAWjF6fH = null;
        }
        qehlm0.whjgU = lhl4s1q4;
        lhl4s1q4.AAWjF6fH = qehlm0;
        setOnRequestDisallowInterceptTouchEvent$ui_release(lhl4s1q4);
        xxxBs8 ul9uLJUM = androidx.compose.ui.layout.MediaCodec_X5PRUel.ul9uLJUM(androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(f6rOkeW.l844Z(qehlm0), new Graphics_a7iScCOR0(k8uvwv89z, mKA2OqNGg, k8uvwv89z)), new YSxJIfPoK(k8uvwv89z, mKA2OqNGg, i3));
        mKA2OqNGg.M2b6zB(this.K9OlLG.l844Z(ul9uLJUM));
        this.VqSO4Lt = new PoseTrack_SFHymAY(mKA2OqNGg, 7, ul9uLJUM);
        mKA2OqNGg.CaRhJh1(this.qLct9R1Ik);
        this.rj2oTU = new PoseTrack_mJxlXbh(5, mKA2OqNGg);
        mKA2OqNGg.UhKhm3qDn = new YSxJIfPoK(k8uvwv89z, mKA2OqNGg, i2);
        mKA2OqNGg.EdgpIq = new JdAbfZ(k8uvwv89z, i2);
        mKA2OqNGg.tGbU5au(new UI_JkMHun39O(k8uvwv89z, mKA2OqNGg));
        this.lfEweIeJ = mKA2OqNGg;
    }

    public static SZfC1kKe ETXmI(SZfC1kKe sZfC1kKe, int i, int i2, int i3, int i4) {
        int i5 = sZfC1kKe.f6rOkeW - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = sZfC1kKe.whjgU - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = sZfC1kKe.ezDzCv6 - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int Ads_i8 = sZfC1kKe.ul9uLJUM - i4;
        return SZfC1kKe.whjgU(i5, i6, i7, Ads_i8 >= 0 ? Ads_i8 : 0);
    }

    public static final int QVd7WzeM(UI_k8uVWV89Z k8uvwv89z, int i, int i2, int i3) {
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(EffectDef_p54LN8d.Nz1TwXGk(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CqxjJ getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            C7CkTP.whjgU("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((Graphics_x1Yof7A) this.QVd7WzeM).getSnapshotObserver();
    }

    @Override // defpackage.UI_BSqCq
    public final boolean ADIKda(int i) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // defpackage.UI_BSqCq
    public final void HFMOOd6dn(View view, int i) {
        tmR69jjw0 tmr69jjw0 = this.JDp16;
        if (i == 1) {
            tmr69jjw0.ezDzCv6 = 0;
        } else {
            tmr69jjw0.whjgU = 0;
        }
    }

    @Override // defpackage.bbtW6mww
    public final boolean LjzdkTaiR() {
        return isAttachedToWindow();
    }

    @Override // defpackage.UI_BSqCq
    public final void UgSSdblux(View view, View view2, int i, int i2) {
        tmR69jjw0 tmr69jjw0 = this.JDp16;
        if (i2 == 1) {
            tmr69jjw0.ezDzCv6 = i;
        } else {
            tmr69jjw0.whjgU = i;
        }
    }

    @Override // defpackage.bnLQp8dAu
    public final void ezDzCv6() {
        this.LyrUgTu.f6rOkeW();
        removeAllViewsInLayout();
    }

    @Override // defpackage.bnLQp8dAu
    public final void f6rOkeW() {
        this.wZgCypW.f6rOkeW();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.wG8XtF;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.UI_op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final RIs4oPKOG getDensity() {
        return this.qLct9R1Ik;
    }

    public final View getInteropView() {
        return this.AAWjF6fH;
    }

    public final MKA2OqNGg getLayoutNode() {
        return this.lfEweIeJ;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.AAWjF6fH.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final fQrfCTWK getLifecycleOwner() {
        return this.rGxYDgGQl;
    }

    public final xxxBs8 getModifier() {
        return this.K9OlLG;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        tmR69jjw0 tmr69jjw0 = this.JDp16;
        return tmr69jjw0.ezDzCv6 | tmr69jjw0.whjgU;
    }

    public final dLG4I getOnDensityChanged$ui_release() {
        return this.rj2oTU;
    }

    public final dLG4I getOnModifierChanged$ui_release() {
        return this.VqSO4Lt;
    }

    public final dLG4I getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.efpUr;
    }

    public final OeH2scV0n getRelease() {
        return this.wZgCypW;
    }

    public final OeH2scV0n getReset() {
        return this.LyrUgTu;
    }

    public final bjqj4mf getSavedStateRegistryOwner() {
        return this.O6GpiiET;
    }

    public final OeH2scV0n getUpdate() {
        return this.ETXmI;
    }

    public final View getView() {
        return this.AAWjF6fH;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.rDKpR1) {
            this.lfEweIeJ.YjE2wtb2();
            return null;
        }
        this.AAWjF6fH.postOnAnimation(new yXJDR7(6, this.nccOKIk2y));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.AAWjF6fH.isNestedScrollingEnabled();
    }

    @Override // defpackage.UI_BSqCq
    public final void l844Z(int i, int i2, int i3, int[] iArr) {
        if (this.AAWjF6fH.isNestedScrollingEnabled()) {
            long floatToRawIntBits = (Float.floatToRawIntBits(i2 * (-1.0f)) & 4294967295L) | (Float.floatToRawIntBits(i * (-1.0f)) << 32);
            int i4 = i3 == 0 ? 1 : 2;
            PoseTrack_a3EWJHoo a3ewjhoo = this.ADIKda.f6rOkeW;
            PoseTrack_a3EWJHoo a3ewjhoo2 = null;
            if (a3ewjhoo != null && a3ewjhoo.v1apS) {
                a3ewjhoo2 = (PoseTrack_a3EWJHoo) EffectDef_sTjtLM2WD.VqSO4Lt(a3ewjhoo);
            }
            long udFZ2CUi = a3ewjhoo2 != null ? a3ewjhoo2.udFZ2CUi(i4, floatToRawIntBits) : 0L;
            iArr[0] = EffectDef_a21.HyZdy(Float.intBitsToFloat((int) (udFZ2CUi >> 32)));
            iArr[1] = EffectDef_a21.HyZdy(Float.intBitsToFloat((int) (udFZ2CUi & 4294967295L)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.u7AVZt5.f6rOkeW();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.rDKpR1) {
            this.lfEweIeJ.YjE2wtb2();
        } else {
            this.AAWjF6fH.postOnAnimation(new yXJDR7(6, this.nccOKIk2y));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0088 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:4:0x000e, B:8:0x0018, B:11:0x0080, B:13:0x0088, B:15:0x0098, B:17:0x008d, B:20:0x0029, B:23:0x0035, B:25:0x004a, B:27:0x0056, B:29:0x0060, B:31:0x0070, B:38:0x007b, B:41:0x009c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        int i;
        int i2;
        super.onDetachedFromWindow();
        PoseTrack_wEPXO wepxo = getSnapshotObserver().f6rOkeW;
        synchronized (wepxo.HFMOOd6dn) {
            try {
                vu2EyTO vu2eyto = wepxo.UgSSdblux;
                int i3 = vu2eyto.QVd7WzeM;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    Object[] objArr = vu2eyto.ADIKda;
                    if (i4 < i3) {
                        rKDzJOU rkdzjou = (rKDzJOU) objArr[i4];
                        MnV6U717 mnV6U717 = (MnV6U717) rkdzjou.UgSSdblux.QVd7WzeM(this);
                        if (mnV6U717 != null) {
                            Object[] objArr2 = mnV6U717.whjgU;
                            int[] iArr = mnV6U717.ezDzCv6;
                            long[] jArr = mnV6U717.f6rOkeW;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j = jArr[i6];
                                    i = i4;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8;
                                        int Ads_i8 = 8 - ((~(i6 - length)) >>> 31);
                                        int UI_i9 = 0;
                                        while (UI_i9 < Ads_i8) {
                                            if ((j & 255) < 128) {
                                                int i10 = (i6 << 3) + UI_i9;
                                                i2 = i7;
                                                Object obj = objArr2[i10];
                                                int i11 = iArr[i10];
                                                rkdzjou.ul9uLJUM(this, obj);
                                            } else {
                                                i2 = i7;
                                            }
                                            j >>= i2;
                                            UI_i9++;
                                            i7 = i2;
                                        }
                                        if (Ads_i8 != i7) {
                                            break;
                                        }
                                    }
                                    if (i6 == length) {
                                        break;
                                    }
                                    i6++;
                                    i4 = i;
                                }
                                if (rkdzjou.UgSSdblux.AAWjF6fH()) {
                                    i5++;
                                } else if (i5 > 0) {
                                    Object[] objArr3 = vu2eyto.ADIKda;
                                    objArr3[i - i5] = objArr3[i];
                                }
                                i4 = i + 1;
                            }
                        }
                        i = i4;
                        if (rkdzjou.UgSSdblux.AAWjF6fH()) {
                        }
                        i4 = i + 1;
                    } else {
                        int i12 = i3 - i5;
                        Arrays.fill(objArr, i12, i3, (Object) null);
                        vu2eyto.QVd7WzeM = i12;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
        this.AAWjF6fH.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.AAWjF6fH;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.YjE2wtb2 = i;
        this.wDcZsq = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean Ads_z) {
        if (!this.AAWjF6fH.isNestedScrollingEnabled()) {
            return false;
        }
        EffectDef_kpF3wsvz.udFZ2CUi(this.ADIKda.ezDzCv6(), null, null, new h3EUSo(Ads_z, this, PoseTrack_m6rBuRHqC.ADIKda(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.AAWjF6fH.isNestedScrollingEnabled()) {
            return false;
        }
        EffectDef_kpF3wsvz.udFZ2CUi(this.ADIKda.ezDzCv6(), null, null, new XV0gxQ(this, PoseTrack_m6rBuRHqC.ADIKda(f * (-1.0f), f2 * (-1.0f)), (Skjdi) null, 0), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // defpackage.UI_IvJGt
    public final UI_E9psu pCMOplmOO(View view, UI_E9psu e9psu) {
        this.kYyJL6z = new UI_E9psu(e9psu);
        return yzolvGg(e9psu);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean Ads_z) {
        dLG4I dlg4i = this.efpUr;
        if (dlg4i != null) {
            dlg4i.invoke(Boolean.valueOf(Ads_z));
        }
        super.requestDisallowInterceptTouchEvent(Ads_z);
    }

    public final void setDensity(RIs4oPKOG rIs4oPKOG) {
        if (rIs4oPKOG != this.qLct9R1Ik) {
            this.qLct9R1Ik = rIs4oPKOG;
            dLG4I dlg4i = this.rj2oTU;
            if (dlg4i != null) {
                dlg4i.invoke(rIs4oPKOG);
            }
        }
    }

    public final void setLifecycleOwner(fQrfCTWK fqrfctwk) {
        if (fqrfctwk != this.rGxYDgGQl) {
            this.rGxYDgGQl = fqrfctwk;
            setTag(R.id.view_tree_lifecycle_owner, fqrfctwk);
        }
    }

    public final void setModifier(xxxBs8 xxxbs8) {
        if (xxxbs8 != this.K9OlLG) {
            this.K9OlLG = xxxbs8;
            dLG4I dlg4i = this.VqSO4Lt;
            if (dlg4i != null) {
                dlg4i.invoke(xxxbs8);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(dLG4I dlg4i) {
        this.rj2oTU = dlg4i;
    }

    public final void setOnModifierChanged$ui_release(dLG4I dlg4i) {
        this.VqSO4Lt = dlg4i;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(dLG4I dlg4i) {
        this.efpUr = dlg4i;
    }

    public final void setRelease(OeH2scV0n oeH2scV0n) {
        this.wZgCypW = oeH2scV0n;
    }

    public final void setReset(OeH2scV0n oeH2scV0n) {
        this.LyrUgTu = oeH2scV0n;
    }

    public final void setSavedStateRegistryOwner(bjqj4mf bjqj4mfVar) {
        if (bjqj4mfVar != this.O6GpiiET) {
            this.O6GpiiET = bjqj4mfVar;
            setTag(R.id.view_tree_saved_state_registry_owner, bjqj4mfVar);
        }
    }

    public final void setUpdate(OeH2scV0n oeH2scV0n) {
        this.ETXmI = oeH2scV0n;
        this.yzolvGg = true;
        this.u7AVZt5.f6rOkeW();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // defpackage.UI_BSqCq
    public final void ul9uLJUM(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.AAWjF6fH.isNestedScrollingEnabled()) {
            long floatToRawIntBits = (Float.floatToRawIntBits(i * (-1.0f)) << 32) | (Float.floatToRawIntBits(i2 * (-1.0f)) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i3 * (-1.0f)) << 32) | (Float.floatToRawIntBits(i4 * (-1.0f)) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            PoseTrack_a3EWJHoo a3ewjhoo = this.ADIKda.f6rOkeW;
            PoseTrack_a3EWJHoo a3ewjhoo2 = null;
            if (a3ewjhoo != null && a3ewjhoo.v1apS) {
                a3ewjhoo2 = (PoseTrack_a3EWJHoo) EffectDef_sTjtLM2WD.VqSO4Lt(a3ewjhoo);
            }
            PoseTrack_a3EWJHoo a3ewjhoo3 = a3ewjhoo2;
            long qKXwb9 = a3ewjhoo3 != null ? a3ewjhoo3.qKXwb9(floatToRawIntBits, floatToRawIntBits2, i6) : 0L;
            iArr[0] = EffectDef_a21.HyZdy(Float.intBitsToFloat((int) (qKXwb9 >> 32)));
            iArr[1] = EffectDef_a21.HyZdy(Float.intBitsToFloat((int) (qKXwb9 & 4294967295L)));
        }
    }

    @Override // defpackage.UI_BSqCq
    public final void whjgU(int i, int i2, int i3, int i4, int i5) {
        if (this.AAWjF6fH.isNestedScrollingEnabled()) {
            long floatToRawIntBits = (Float.floatToRawIntBits(i * (-1.0f)) << 32) | (Float.floatToRawIntBits(i2 * (-1.0f)) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i3 * (-1.0f)) << 32) | (Float.floatToRawIntBits(i4 * (-1.0f)) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            PoseTrack_a3EWJHoo a3ewjhoo = this.ADIKda.f6rOkeW;
            PoseTrack_a3EWJHoo a3ewjhoo2 = null;
            if (a3ewjhoo != null && a3ewjhoo.v1apS) {
                a3ewjhoo2 = (PoseTrack_a3EWJHoo) EffectDef_sTjtLM2WD.VqSO4Lt(a3ewjhoo);
            }
            PoseTrack_a3EWJHoo a3ewjhoo3 = a3ewjhoo2;
            if (a3ewjhoo3 != null) {
                a3ewjhoo3.qKXwb9(floatToRawIntBits, floatToRawIntBits2, i6);
            }
        }
    }

    public final UI_E9psu yzolvGg(UI_E9psu e9psu) {
        UI_egEfn egefn = e9psu.f6rOkeW;
        SZfC1kKe HFMOOd6dn = egefn.HFMOOd6dn(-1);
        SZfC1kKe sZfC1kKe = SZfC1kKe.l844Z;
        if (!HFMOOd6dn.equals(sZfC1kKe) || !egefn.pCMOplmOO(-9).equals(sZfC1kKe) || egefn.UgSSdblux() != null) {
            EK2o2 eK2o2 = (EK2o2) this.lfEweIeJ.HyZdy.ETXmI;
            if (eK2o2.A05T2PMh.v1apS) {
                long EdgpIq = EffectDef_AzTh91e.EdgpIq(eK2o2.w1oFEcp8(0L));
                int i = (int) (EdgpIq >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (EdgpIq & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long K9OlLG = Timeline_lEaEuxc.v1apS(eK2o2).K9OlLG();
                int i3 = (int) (K9OlLG >> 32);
                int i4 = (int) (K9OlLG & 4294967295L);
                long j = eK2o2.QVd7WzeM;
                long EdgpIq2 = EffectDef_AzTh91e.EdgpIq(eK2o2.w1oFEcp8((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i5 = i3 - ((int) (EdgpIq2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & EdgpIq2));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return e9psu.f6rOkeW.LyrUgTu(i, i2, i5, i7);
                }
            }
        }
        return e9psu;
    }
}
