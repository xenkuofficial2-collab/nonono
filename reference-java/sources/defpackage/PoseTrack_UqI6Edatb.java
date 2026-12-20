package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.eureka.keytools.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class PoseTrack_UqI6Edatb extends ViewGroup {
    public IBinder AAWjF6fH;
    public WeakReference ADIKda;
    public jzU7eHT ETXmI;
    public boolean K9OlLG;
    public boolean LyrUgTu;
    public VJuqY7Vsp QVd7WzeM;
    public boolean wZgCypW;
    public NfspF yzolvGg;

    public PoseTrack_UqI6Edatb(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        UI_DmxMdT dmxMdT = new UI_DmxMdT(2, this);
        addOnAttachStateChangeListener(dmxMdT);
        Analytics_BvM6dqV bvM6dqV = new Analytics_BvM6dqV(5);
        EffectDef_ahYTF0COw.BeCsUfuE(this).f6rOkeW.add(bvM6dqV);
        this.yzolvGg = new NfspF(this, dmxMdT, bvM6dqV);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(jzU7eHT jzu7eht) {
        if (this.ETXmI != jzu7eht) {
            this.ETXmI = jzu7eht;
            if (jzu7eht != null) {
                this.ADIKda = null;
            }
            VJuqY7Vsp vJuqY7Vsp = this.QVd7WzeM;
            if (vJuqY7Vsp != null) {
                vJuqY7Vsp.l844Z();
                this.QVd7WzeM = null;
                if (isAttachedToWindow()) {
                    l844Z();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.AAWjF6fH != iBinder) {
            this.AAWjF6fH = iBinder;
            this.ADIKda = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jzU7eHT ADIKda() {
        PoseTrack_FyL4l fyL4l;
        URTwCe9Pt uRTwCe9Pt;
        lcJCxw9yq lcjcxw9yq;
        jzU7eHT jzu7eht = this.ETXmI;
        if (jzu7eht == null) {
            jzu7eht = PoseTrack_LJ0aewi8N.whjgU(this);
            if (jzu7eht == null) {
                Object parent = getParent();
                while (jzu7eht == null && (parent instanceof View)) {
                    View view = (View) parent;
                    jzu7eht = PoseTrack_LJ0aewi8N.whjgU(view);
                    parent = view.getParent();
                }
            }
            if (jzu7eht != null) {
                jzU7eHT jzu7eht2 = (!(jzu7eht instanceof PoseTrack_FyL4l) || ((a8tcdL) ((PoseTrack_FyL4l) jzu7eht).rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) > 0) ? jzu7eht : null;
                if (jzu7eht2 != null) {
                    this.ADIKda = new WeakReference(jzu7eht2);
                }
            } else {
                jzu7eht = null;
            }
            if (jzu7eht == null) {
                WeakReference weakReference = this.ADIKda;
                if (weakReference == null || (jzu7eht = (jzU7eHT) weakReference.get()) == null || ((jzu7eht instanceof PoseTrack_FyL4l) && ((a8tcdL) ((PoseTrack_FyL4l) jzu7eht).rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) <= 0)) {
                    jzu7eht = null;
                }
                if (jzu7eht == null) {
                    if (!isAttachedToWindow()) {
                        C7CkTP.whjgU("Cannot locate windowRecomposer; View " + this + " Net_is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    jzU7eHT whjgU = PoseTrack_LJ0aewi8N.whjgU(view2);
                    if (whjgU == null) {
                        ((kwZbp0) VBq7Ooe52.f6rOkeW.get()).getClass();
                        eNIMli enimli = eNIMli.ADIKda;
                        xTCUf4aI xtcuf4ai = XAZyRP.O6GpiiET;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            uRTwCe9Pt = (URTwCe9Pt) XAZyRP.O6GpiiET.getValue();
                        } else {
                            uRTwCe9Pt = (URTwCe9Pt) XAZyRP.v1apS.get();
                            if (uRTwCe9Pt == null) {
                                Analytics_xd5R7wH.UgSSdblux("Ads_no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        URTwCe9Pt rGxYDgGQl = uRTwCe9Pt.rGxYDgGQl(enimli);
                        Mxjmjm2sz mxjmjm2sz = (Mxjmjm2sz) rGxYDgGQl.O6GpiiET(Timeline_t78RT.wZgCypW);
                        if (mxjmjm2sz != null) {
                            lcJCxw9yq lcjcxw9yq2 = new lcJCxw9yq(mxjmjm2sz);
                            dFMsijD dfmsijd = (dFMsijD) lcjcxw9yq2.QVd7WzeM;
                            synchronized (dfmsijd.AAWjF6fH) {
                                dfmsijd.ADIKda = false;
                                lcjcxw9yq = lcjcxw9yq2;
                            }
                        } else {
                            lcjcxw9yq = 0;
                        }
                        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                        URTwCe9Pt uRTwCe9Pt2 = (nSMxCXf) rGxYDgGQl.O6GpiiET(Graphics_k91.rGxYDgGQl);
                        if (uRTwCe9Pt2 == null) {
                            uRTwCe9Pt2 = new YNVL1();
                            eyVXRY.ADIKda = uRTwCe9Pt2;
                        }
                        if (lcjcxw9yq != 0) {
                            enimli = lcjcxw9yq;
                        }
                        URTwCe9Pt rGxYDgGQl2 = rGxYDgGQl.rGxYDgGQl(enimli).rGxYDgGQl(uRTwCe9Pt2);
                        PoseTrack_FyL4l fyL4l2 = new PoseTrack_FyL4l(rGxYDgGQl2);
                        synchronized (fyL4l2.whjgU) {
                            fyL4l2.rj2oTU = true;
                        }
                        AW1fgN whjgU2 = EffectDef_VVuLd.whjgU(rGxYDgGQl2);
                        fQrfCTWK YjE2wtb2 = BitmapEffectRenderer_Merged.YjE2wtb2(view2);
                        jS1gP9Y HFMOOd6dn = YjE2wtb2 != null ? YjE2wtb2.HFMOOd6dn() : null;
                        if (HFMOOd6dn == null) {
                            C7CkTP.ezDzCv6("ViewTreeLifecycleOwner not found from " + view2);
                            Analytics_xd5R7wH.AAWjF6fH();
                            return null;
                        }
                        view2.addOnAttachStateChangeListener(new UI_u5OC343Fo(view2, fyL4l2));
                        HFMOOd6dn.f6rOkeW(new UI_DMjHHT(whjgU2, lcjcxw9yq, fyL4l2, eyVXRY, view2));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, fyL4l2);
                        UFbbhB uFbbhB = UFbbhB.ADIKda;
                        Handler handler = view2.getHandler();
                        int i = yFvHXUuxz.f6rOkeW;
                        view2.addOnAttachStateChangeListener(new UI_DmxMdT(3, EffectDef_kpF3wsvz.udFZ2CUi(uFbbhB, new qjhlQy0(handler, "windowRecomposer cleanup", false).LyrUgTu, null, new Graphics_cGuGna(fyL4l2, view2, r1, 23), 2)));
                        fyL4l = fyL4l2;
                    } else {
                        if (!(whjgU instanceof PoseTrack_FyL4l)) {
                            Analytics_xd5R7wH.UgSSdblux("root viewTreeParentCompositionContext Net_is not a Recomposer");
                            return null;
                        }
                        fyL4l = (PoseTrack_FyL4l) whjgU;
                    }
                    r1 = ((a8tcdL) fyL4l.rGxYDgGQl.getValue()).compareTo(a8tcdL.AAWjF6fH) > 0 ? fyL4l : null;
                    if (r1 != null) {
                        this.ADIKda = new WeakReference(r1);
                    }
                    return fyL4l;
                }
            }
        }
        return jzu7eht;
    }

    public void HFMOOd6dn(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public void UgSSdblux(boolean Ads_z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        whjgU();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        whjgU();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void ezDzCv6() {
        if (this.ETXmI != null || isAttachedToWindow()) {
            l844Z();
        } else {
            Analytics_xd5R7wH.UgSSdblux("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public abstract void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS);

    public final boolean getHasComposition() {
        return this.QVd7WzeM != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.LyrUgTu;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.K9OlLG || super.isTransitionGroup();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l844Z() {
        if (this.QVd7WzeM == null) {
            boolean Ads_z = false;
            Object[] objArr = 0;
            try {
                this.wZgCypW = true;
                this.QVd7WzeM = UI_lcVaMIL7.f6rOkeW(this, ADIKda(), new PoseTrack_I5TUgJER(new ek919ugx(objArr == true ? 1 : 0, this), true, -656146368));
            } finally {
                this.wZgCypW = false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            l844Z();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
        UgSSdblux(Ads_z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        l844Z();
        HFMOOd6dn(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    public final void setParentCompositionContext(jzU7eHT jzu7eht) {
        setParentContext(jzu7eht);
    }

    public final void setShowLayoutBounds(boolean Ads_z) {
        this.LyrUgTu = Ads_z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((Graphics_x1Yof7A) ((G03L4g) childAt)).setShowLayoutBounds(Ads_z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean Ads_z) {
        super.setTransitionGroup(Ads_z);
        this.K9OlLG = true;
    }

    public final void setViewCompositionStrategy(TZS52 tzs52) {
        NfspF nfspF = this.yzolvGg;
        if (nfspF != null) {
            nfspF.f6rOkeW();
        }
        ((MediaCodec_L8WylxF6) tzs52).getClass();
        UI_DmxMdT dmxMdT = new UI_DmxMdT(2, this);
        addOnAttachStateChangeListener(dmxMdT);
        Analytics_BvM6dqV bvM6dqV = new Analytics_BvM6dqV(5);
        EffectDef_ahYTF0COw.BeCsUfuE(this).f6rOkeW.add(bvM6dqV);
        this.yzolvGg = new NfspF(this, dmxMdT, bvM6dqV);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void ul9uLJUM() {
        VJuqY7Vsp vJuqY7Vsp = this.QVd7WzeM;
        if (vJuqY7Vsp != null) {
            vJuqY7Vsp.l844Z();
        }
        this.QVd7WzeM = null;
        requestLayout();
    }

    public final void whjgU() {
        if (this.wZgCypW) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content Net_is supported");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        whjgU();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean Ads_z) {
        whjgU();
        return super.addViewInLayout(view, i, layoutParams, Ads_z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        whjgU();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        whjgU();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        whjgU();
        super.addView(view, i, layoutParams);
    }
}
