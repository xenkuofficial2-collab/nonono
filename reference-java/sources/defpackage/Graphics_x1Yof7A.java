package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import androidx.compose.ui.input.key.MediaCodec_X5PRUel;
import androidx.compose.ui.layout.BJ6if9D7;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import com.eureka.keytools.R;
import defpackage.JtRzO;
import defpackage.WPeoRG;
import defpackage.Graphics_x1Yof7A;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_x1Yof7A extends ViewGroup implements G03L4g, t7sQCn, bJTeW, t24w0g {
    public static Method Iae6nVod2;
    public static Method UwABhz;
    public static Method WAs82OgJ;
    public static Class f8UnRI8;
    public static final V4v3QFHZ jdqpC = new V4v3QFHZ();
    public static GLRender_jWmbC7V0 xBmcM;
    public final lPdh0CpeE A05T2PMh;
    public final boolean AAWjF6fH;
    public boolean ABtCvv;
    public long ADIKda;
    public final UI_iu0 BeCsUfuE;
    public long CaRhJh1;
    public float DVehOvVpO;
    public final c9yJgA DeqBrqJkz;
    public final DataModel_V5wTnZ ETXmI;
    public uj7tU9 EdgpIq;
    public final PoseTrack_BwRocq HyZdy;
    public final Analytics_js1 ICM9sxe;
    public final LjrgW IexGxNR;
    public final AtomicReference IlzY9q;
    public final eAGTSyYYC JDp16;
    public final SQw1hJ JYycKj;
    public final int[] Je7HgT;
    public final J38UB Jtx7w0m;
    public final UI_tGLTPiILI K54fJgGL;
    public URTwCe9Pt K9OlLG;
    public final UI_Q0IZm KGq6Kc274;
    public final V4v3QFHZ Kw4VCW3;
    public final Gd97N LjzdkTaiR;
    public final boolean LyrUgTu;
    public final RYpepIW M2b6zB;
    public float NrZbcH;
    public final CqxjJ NypfFTf;
    public boolean Nz1TwXGk;
    public final PoseTrack_vIwlDUz O6GpiiET;
    public final UI_EQaDQVJj4 OOSfM96gc;
    public final ajJnF OR3ZV9Ue;
    public final T77YT68 QVd7WzeM;
    public final float[] QsFrG;
    public final MediaCodec_khwFzL RB9Whqf;
    public final UI_B85RScQ1 RJNeFuOXC;
    public Graphics_h389aFrbM UhKhm3qDn;
    public long VIhQS3;
    public final PoseTrack_nywyC VqSO4Lt;
    public dLG4I WfEYtijf;
    public final GLRender_qv0 Wfzx5PyIL;
    public final XbjdZCYsk YjE2wtb2;
    public boolean ZcicS;
    public final Lig4Y bZnQgG;
    public final PoseTrack_iiBFhl6 efpUr;
    public final IgtXFk fOimT;
    public final Graphics_lLZOWzJQI hRCPsn;
    public long hnbcH;
    public boolean j8bBm6Bc;
    public dLG4I jFnKp;
    public View jaf6vzc1U;
    public final UCXDF kYyJL6z;
    public final cpHdmv krCyMP;
    public ArrayList lfEweIeJ;
    public final HNSDeINTm nATouEU;
    public final float[] nRQYckxJL;
    public final blDKN nccOKIk2y;
    public boolean nxY6Wnl;
    public boolean ofb4fG;
    public long oi1me3gJ;
    public MotionEvent qKXwb9;
    public final OSk2R qLct9R1Ik;
    public final ArrayList rDKpR1;
    public final rPIhn rGxYDgGQl;
    public final b9b5x rhcemTaC;
    public boolean rinpGNjq6;
    public final dJ5cJ rj2oTU;
    public final bV278Qg3 s58UT5AXy;
    public final DataModel_V5wTnZ tGbU5au;
    public final DataModel_V5wTnZ tbvUv;
    public final Graphics_x1Yof7A u7AVZt5;
    public final lxCMWw udFZ2CUi;
    public final MKA2OqNGg v1apS;
    public final DataModel_V5wTnZ vMWSEP5G;
    public final float[] vm8bbaTX;
    public final PoseTrack_K6gFHH5XA vnhhF08tq;
    public final mjD3o vw9q9qHLp;
    public boolean w1oFEcp8;
    public final O1PuDvpo wDcZsq;
    public UI_GDNnJe wG8XtF;
    public final PoseTrack_tDRM0D wZgCypW;
    public int y5Wb1RRUB;
    public final View yzolvGg;

    /* JADX WARN: Type inference failed for: r1v36, types: [HNSDeINTm] */
    /* JADX WARN: Type inference failed for: r1v37, types: [ajJnF] */
    /* JADX WARN: Type inference failed for: r1v38, types: [SQw1hJ] */
    public Graphics_x1Yof7A(Context context, URTwCe9Pt uRTwCe9Pt) {
        super(context);
        this.ADIKda = 9205357640488583168L;
        this.AAWjF6fH = true;
        this.QVd7WzeM = new T77YT68();
        O7KazgOMe whjgU = EffectDef_ahYTF0COw.whjgU(context);
        Timeline_t78RT t78rt = Timeline_t78RT.rj2oTU;
        this.ETXmI = new DataModel_V5wTnZ(whjgU, t78rt);
        int i = Build.VERSION.SDK_INT;
        int i2 = 0;
        boolean Ads_z = i >= 35;
        this.LyrUgTu = Ads_z;
        reLdlY reldly = new reLdlY();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(reldly);
        pGtTvCWjs pgttvcwjs = new pGtTvCWjs() { // from class: androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1
            @Override // defpackage.pGtTvCWjs
            public final void ADIKda(WPeoRG wPeoRG) {
                ((JtRzO) wPeoRG).LjzdkTaiR = Graphics_x1Yof7A.this;
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            public final int hashCode() {
                return Graphics_x1Yof7A.this.hashCode();
            }

            @Override // defpackage.pGtTvCWjs
            public final WPeoRG pCMOplmOO() {
                JtRzO jtRzO = new JtRzO();
                jtRzO.LjzdkTaiR = Graphics_x1Yof7A.this;
                return jtRzO;
            }
        };
        this.wZgCypW = new PoseTrack_tDRM0D(this, this);
        this.K9OlLG = uRTwCe9Pt;
        this.VqSO4Lt = new PoseTrack_nywyC();
        this.qLct9R1Ik = new OSk2R();
        xxxBs8 f6rOkeW = MediaCodec_X5PRUel.f6rOkeW(Ag92vGOx1.f6rOkeW, new UI_grjKQr(this, i2));
        xxxBs8 f6rOkeW2 = androidx.compose.ui.input.rotary.MediaCodec_X5PRUel.f6rOkeW();
        this.rj2oTU = new dJ5cJ();
        this.rGxYDgGQl = new rPIhn(ViewConfiguration.get(context));
        PoseTrack_vIwlDUz viwlduz = new PoseTrack_vIwlDUz();
        this.O6GpiiET = viwlduz;
        MKA2OqNGg mKA2OqNGg = new MKA2OqNGg(3);
        mKA2OqNGg.tGbU5au(ZYc2h8.ezDzCv6);
        mKA2OqNGg.CaRhJh1(getDensity());
        mKA2OqNGg.WfEYtijf(getViewConfiguration());
        mKA2OqNGg.M2b6zB(BJ6if9D7.whjgU(viwlduz).l844Z(emptySemanticsElement).l844Z(f6rOkeW2).l844Z(f6rOkeW).l844Z(((PoseTrack_tDRM0D) getFocusOwner()).l844Z).l844Z(getDragAndDropManager().ezDzCv6).l844Z(pgttvcwjs));
        this.v1apS = mKA2OqNGg;
        Gd97N gd97N = hr146OA9.f6rOkeW;
        this.LjzdkTaiR = new Gd97N();
        m316getLayoutNodes();
        this.kYyJL6z = new UCXDF();
        this.u7AVZt5 = this;
        this.nccOKIk2y = new blDKN(getRoot(), reldly, m316getLayoutNodes());
        PoseTrack_iiBFhl6 iibfhl6 = new PoseTrack_iiBFhl6(this);
        this.efpUr = iibfhl6;
        this.wG8XtF = new UI_GDNnJe(this, new UI_PxYfQ(0, this, EffectDef_mkhcLAB.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0, 0));
        this.YjE2wtb2 = new XbjdZCYsk(context);
        this.wDcZsq = new O1PuDvpo(this);
        this.JDp16 = new eAGTSyYYC();
        this.rDKpR1 = new ArrayList();
        this.IexGxNR = new LjrgW();
        MKA2OqNGg root = getRoot();
        UI_iu0 iu0Var = new UI_iu0();
        iu0Var.AAWjF6fH = root;
        iu0Var.QVd7WzeM = new xfhvHLAM((EK2o2) root.HyZdy.ETXmI);
        iu0Var.ETXmI = new WorkMgr_ODfsaj(13, (byte) 0);
        iu0Var.yzolvGg = new G0TDE();
        this.BeCsUfuE = iu0Var;
        this.jFnKp = PoseTrack_b2K87u.QVd7WzeM;
        eAGTSyYYC autofillTree = getAutofillTree();
        PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq();
        bwRocq.ADIKda = this;
        bwRocq.AAWjF6fH = autofillTree;
        AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            Analytics_xd5R7wH.UgSSdblux("Autofill service could not be located.");
            throw null;
        }
        bwRocq.QVd7WzeM = autofillManager;
        setImportantForAutofill(1);
        AutofillId autofillId = getAutofillId();
        if (autofillId == null) {
            throw v9PYFr2V.l844Z("Required value was null.");
        }
        bwRocq.ETXmI = autofillId;
        this.HyZdy = bwRocq;
        AutofillManager autofillManager2 = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager2 == null) {
            throw v9PYFr2V.l844Z("Autofill service could not be located.");
        }
        this.DeqBrqJkz = new c9yJgA(new UI_UCRH6ME(11, autofillManager2), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.vnhhF08tq = new PoseTrack_K6gFHH5XA(context);
        this.udFZ2CUi = new lxCMWw(m314getClipboardManager());
        this.NypfFTf = new CqxjJ(new UI_grjKQr(this, 1));
        this.A05T2PMh = new lPdh0CpeE(getRoot());
        this.VIhQS3 = 9223372034707292159L;
        this.Je7HgT = new int[]{0, 0};
        float[] f6rOkeW3 = NpRM5k.f6rOkeW();
        this.nRQYckxJL = f6rOkeW3;
        this.vm8bbaTX = NpRM5k.f6rOkeW();
        this.QsFrG = NpRM5k.f6rOkeW();
        this.CaRhJh1 = -1L;
        this.oi1me3gJ = 9187343241974906880L;
        this.tGbU5au = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.M2b6zB = EffectDef_lpDEzQ097.rj2oTU(new mjD3o(this, 2));
        this.nATouEU = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: HNSDeINTm
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Graphics_x1Yof7A.this.Nz1TwXGk();
            }
        };
        this.OR3ZV9Ue = new ViewTreeObserver.OnScrollChangedListener() { // from class: ajJnF
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                Graphics_x1Yof7A.this.Nz1TwXGk();
            }
        };
        this.JYycKj = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: SQw1hJ
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                Graphics_x1Yof7A.this.fOimT.f6rOkeW.setValue(new dA6cm(z2 ? 1 : 2));
            }
        };
        UI_B85RScQ1 b85RScQ1 = new UI_B85RScQ1(getView(), this);
        this.RJNeFuOXC = b85RScQ1;
        this.krCyMP = new cpHdmv(b85RScQ1);
        this.IlzY9q = new AtomicReference(null);
        this.bZnQgG = new Lig4Y(getTextInputService());
        this.ICM9sxe = new Analytics_js1(10);
        this.tbvUv = new DataModel_V5wTnZ(EffectDef_uz.LyrUgTu(context), t78rt);
        this.y5Wb1RRUB = i >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        bf7HG bf7hg = bf7HG.ADIKda;
        bf7HG bf7hg2 = layoutDirection != 0 ? layoutDirection != 1 ? null : bf7HG.AAWjF6fH : bf7hg;
        this.vMWSEP5G = EffectDef_lpDEzQ097.Nz1TwXGk(bf7hg2 != null ? bf7hg2 : bf7hg);
        this.K54fJgGL = new UI_tGLTPiILI(this, 1);
        this.fOimT = new IgtXFk(isInTouchMode() ? 1 : 2);
        this.Jtx7w0m = new J38UB(this);
        b9b5x b9b5xVar = new b9b5x();
        new Graphics_eUIIUBuip(new UI_XLz1l(1, b9b5xVar));
        this.rhcemTaC = b9b5xVar;
        this.RB9Whqf = new MediaCodec_khwFzL(13);
        this.Kw4VCW3 = new V4v3QFHZ();
        this.KGq6Kc274 = new UI_Q0IZm(i2, this);
        this.hRCPsn = new Graphics_lLZOWzJQI(i2, this);
        this.vw9q9qHLp = new mjD3o(this, 1);
        this.OOSfM96gc = i < 29 ? new MediaCodec_khwFzL(f6rOkeW3) : new UI_fBwOFc();
        addOnAttachStateChangeListener(this.wG8XtF);
        setWillNotDraw(false);
        setFocusable(true);
        UI_aB5abjvSg.f6rOkeW.f6rOkeW(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        UI_YLklNBk9A.whjgU(this, iibfhl6);
        setOnDragListener(getDragAndDropManager());
        getRoot().ul9uLJUM(this);
        if (i >= 29) {
            UI_un8IQW.f6rOkeW.f6rOkeW(this);
        }
        if (Ads_z) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.yzolvGg = view;
            addView(view, -1);
        }
        this.Wfzx5PyIL = i >= 31 ? new GLRender_qv0(14) : null;
        this.s58UT5AXy = new bV278Qg3(this);
    }

    public static View AAWjF6fH(View view, int i) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (EffectDef_kpF3wsvz.efpUr(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View AAWjF6fH = AAWjF6fH(viewGroup.getChildAt(i2), i);
                    if (AAWjF6fH != null) {
                        return AAWjF6fH;
                    }
                }
            }
        }
        return null;
    }

    public static long ADIKda(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return j | (j << 32);
        }
        Analytics_xd5R7wH.ADIKda();
        return 0L;
    }

    @g29xUFQ
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @g29xUFQ
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JduPnt get_viewTreeOwners() {
        return (JduPnt) this.tGbU5au.getValue();
    }

    public static final void l844Z(Graphics_x1Yof7A x1yof7a, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int ul9uLJUM;
        PoseTrack_iiBFhl6 iibfhl6 = x1yof7a.efpUr;
        if (EffectDef_kpF3wsvz.efpUr(str, iibfhl6.lfEweIeJ)) {
            int ul9uLJUM2 = iibfhl6.JDp16.ul9uLJUM(i);
            if (ul9uLJUM2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, ul9uLJUM2);
                return;
            }
            return;
        }
        if (!EffectDef_kpF3wsvz.efpUr(str, iibfhl6.j8bBm6Bc) || (ul9uLJUM = iibfhl6.rDKpR1.ul9uLJUM(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, ul9uLJUM);
    }

    public static void pCMOplmOO(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof Graphics_x1Yof7A) {
                ((Graphics_x1Yof7A) childAt).v1apS();
            } else if (childAt instanceof ViewGroup) {
                pCMOplmOO((ViewGroup) childAt);
            }
        }
    }

    private void setDensity(RIs4oPKOG rIs4oPKOG) {
        this.ETXmI.setValue(rIs4oPKOG);
    }

    private void setFontFamilyResolver(Cx6aSDZpW cx6aSDZpW) {
        this.tbvUv.setValue(cx6aSDZpW);
    }

    private void setLayoutDirection(bf7HG bf7hg) {
        this.vMWSEP5G.setValue(bf7hg);
    }

    private final void set_viewTreeOwners(JduPnt jduPnt) {
        this.tGbU5au.setValue(jduPnt);
    }

    public static boolean wZgCypW(MotionEvent motionEvent) {
        boolean Ads_z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!Ads_z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                Ads_z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !HDpQ4.f6rOkeW.f6rOkeW(motionEvent, i));
                if (Ads_z) {
                    break;
                }
            }
        }
        return Ads_z;
    }

    public static void yzolvGg(MKA2OqNGg mKA2OqNGg) {
        mKA2OqNGg.wDcZsq();
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            yzolvGg((MKA2OqNGg) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0155 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00b6, B:27:0x00be, B:28:0x00c1, B:30:0x00c5, B:32:0x00cb, B:34:0x00cf, B:35:0x00d5, B:38:0x00dd, B:41:0x00e5, B:42:0x00f1, B:44:0x00f7, B:46:0x00fd, B:48:0x0103, B:49:0x0109, B:51:0x010d, B:52:0x0111, B:57:0x0124, B:59:0x0128, B:60:0x012f, B:66:0x0140, B:67:0x014a, B:69:0x0152, B:70:0x0155, B:76:0x015c), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004e A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:90:0x0034, B:92:0x003e, B:97:0x004e, B:100:0x007d, B:102:0x0081, B:13:0x0093, B:21:0x00a6, B:23:0x00ac, B:103:0x0056, B:109:0x0062, B:112:0x006a), top: B:89:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int ETXmI(MotionEvent motionEvent) {
        boolean Ads_z;
        int actionMasked;
        MotionEvent motionEvent2;
        Graphics_x1Yof7A x1yof7a;
        MotionEvent motionEvent3;
        int pointerId;
        int action;
        boolean z2;
        xfhvHLAM xfhvhlam;
        removeCallbacks(this.KGq6Kc274);
        try {
            wG8XtF(motionEvent);
            this.rinpGNjq6 = true;
            rGxYDgGQl(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent4 = this.qKXwb9;
                boolean z3 = motionEvent4 != null && motionEvent4.getToolType(0) == 3;
                UI_iu0 iu0Var = this.BeCsUfuE;
                if (motionEvent4 != null) {
                    try {
                        if (motionEvent4.getSource() == motionEvent.getSource() && motionEvent4.getToolType(0) == motionEvent.getToolType(0)) {
                            Ads_z = false;
                            if (Ads_z) {
                                if (motionEvent4.getButtonState() != 0 || (actionMasked = motionEvent4.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                                    motionEvent2 = motionEvent4;
                                    if (!iu0Var.ADIKda) {
                                        ((Zrgxi) ((WorkMgr_ODfsaj) iu0Var.ETXmI).AAWjF6fH).f6rOkeW();
                                        ((xfhvHLAM) iu0Var.QVd7WzeM).ezDzCv6();
                                    }
                                } else if (motionEvent4.getActionMasked() != 10 && z3) {
                                    lfEweIeJ(motionEvent4, 10, motionEvent4.getEventTime(), true);
                                    motionEvent2 = motionEvent4;
                                }
                                boolean Ads_z4 = motionEvent.getToolType(0) != 3;
                                if (z3 && Ads_z4 && actionMasked2 != 3 && actionMasked2 != 9 && K9OlLG(motionEvent)) {
                                    x1yof7a = this;
                                    x1yof7a.lfEweIeJ(motionEvent, 9, motionEvent.getEventTime(), true);
                                } else {
                                    x1yof7a = this;
                                }
                                if (motionEvent2 != null) {
                                    motionEvent2.recycle();
                                }
                                motionEvent3 = x1yof7a.qKXwb9;
                                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                                    MotionEvent motionEvent5 = x1yof7a.qKXwb9;
                                    pointerId = motionEvent5 == null ? motionEvent5.getPointerId(0) : -1;
                                    action = motionEvent.getAction();
                                    LjrgW ljrgW = x1yof7a.IexGxNR;
                                    if (action == 9 || motionEvent.getHistorySize() != 0) {
                                        if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                            MotionEvent motionEvent6 = x1yof7a.qKXwb9;
                                            float x = motionEvent6 == null ? motionEvent6.getX() : Float.NaN;
                                            MotionEvent motionEvent7 = x1yof7a.qKXwb9;
                                            z2 = x == motionEvent.getX() || (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) != motionEvent.getY();
                                            MotionEvent motionEvent8 = x1yof7a.qKXwb9;
                                            boolean z5 = (motionEvent8 == null ? motionEvent8.getEventTime() : -1L) == motionEvent.getEventTime();
                                            if (!z2 || z5) {
                                                if (pointerId >= 0) {
                                                    ljrgW.ezDzCv6.delete(pointerId);
                                                    ljrgW.whjgU.delete(pointerId);
                                                }
                                                xfhvhlam = (xfhvHLAM) iu0Var.QVd7WzeM;
                                                if (xfhvhlam.ul9uLJUM) {
                                                    xfhvhlam.HFMOOd6dn.f6rOkeW.ADIKda();
                                                } else {
                                                    xfhvhlam.ul9uLJUM = true;
                                                }
                                            }
                                        }
                                    } else if (pointerId >= 0) {
                                        ljrgW.ezDzCv6.delete(pointerId);
                                        ljrgW.whjgU.delete(pointerId);
                                    }
                                }
                                x1yof7a.qKXwb9 = MotionEvent.obtainNoHistory(motionEvent);
                                int rDKpR1 = rDKpR1(motionEvent);
                                Trace.endSection();
                                x1yof7a.rinpGNjq6 = false;
                                return rDKpR1;
                            }
                        }
                        Ads_z = true;
                        if (Ads_z) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                motionEvent2 = motionEvent4;
                if (motionEvent.getToolType(0) != 3) {
                }
                if (z3) {
                }
                x1yof7a = this;
                if (motionEvent2 != null) {
                }
                motionEvent3 = x1yof7a.qKXwb9;
                if (motionEvent3 != null) {
                    MotionEvent motionEvent52 = x1yof7a.qKXwb9;
                    if (motionEvent52 == null) {
                    }
                    action = motionEvent.getAction();
                    LjrgW ljrgW2 = x1yof7a.IexGxNR;
                    if (action == 9) {
                    }
                    if (motionEvent.getAction() == 0) {
                        MotionEvent motionEvent62 = x1yof7a.qKXwb9;
                        if (motionEvent62 == null) {
                        }
                        MotionEvent motionEvent72 = x1yof7a.qKXwb9;
                        if (motionEvent72 != null) {
                        }
                        if (x == motionEvent.getX()) {
                        }
                        MotionEvent motionEvent82 = x1yof7a.qKXwb9;
                        if ((motionEvent82 == null ? motionEvent82.getEventTime() : -1L) == motionEvent.getEventTime()) {
                        }
                        if (!z2) {
                        }
                        if (pointerId >= 0) {
                        }
                        xfhvhlam = (xfhvHLAM) iu0Var.QVd7WzeM;
                        if (xfhvhlam.ul9uLJUM) {
                        }
                    }
                }
                x1yof7a.qKXwb9 = MotionEvent.obtainNoHistory(motionEvent);
                int rDKpR12 = rDKpR1(motionEvent);
                Trace.endSection();
                x1yof7a.rinpGNjq6 = false;
                return rDKpR12;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.rinpGNjq6 = false;
            throw th3;
        }
    }

    public final void IexGxNR(float f) {
        if (this.LyrUgTu) {
            if (f > TimelineKeyframeEngine.ezDzCv6) {
                if (Float.isNaN(this.NrZbcH) || f > this.NrZbcH) {
                    this.NrZbcH = f;
                    return;
                }
                return;
            }
            if (f < TimelineKeyframeEngine.ezDzCv6) {
                if (Float.isNaN(this.DVehOvVpO) || f < this.DVehOvVpO) {
                    this.DVehOvVpO = f;
                }
            }
        }
    }

    public final long JDp16(long j) {
        efpUr();
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.oi1me3gJ >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.oi1me3gJ & 4294967295L));
        return NpRM5k.whjgU((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), this.QsFrG);
    }

    public final boolean K9OlLG(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return TimelineKeyframeEngine.ezDzCv6 <= x && x <= ((float) getWidth()) && TimelineKeyframeEngine.ezDzCv6 <= y && y <= ((float) getHeight());
    }

    public final void LjzdkTaiR(MKA2OqNGg mKA2OqNGg) {
        PoseTrack_iiBFhl6 iibfhl6 = this.efpUr;
        iibfhl6.efpUr = true;
        if (iibfhl6.VqSO4Lt()) {
            iibfhl6.qLct9R1Ik(mKA2OqNGg);
        }
        UI_GDNnJe gDNnJe = this.wG8XtF;
        gDNnJe.wZgCypW = true;
        if (gDNnJe.pCMOplmOO()) {
            gDNnJe.K9OlLG.qLct9R1Ik(RHta768t.f6rOkeW);
        }
    }

    public final void LyrUgTu(MKA2OqNGg mKA2OqNGg) {
        this.A05T2PMh.K9OlLG(mKA2OqNGg, false);
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            LyrUgTu((MKA2OqNGg) objArr[i2]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Nz1TwXGk() {
        boolean Ads_z;
        View view;
        long j;
        long EdgpIq;
        float[] fArr;
        int pCMOplmOO;
        w55HYw6G w55hyw6g;
        boolean z2;
        long j2;
        int[] iArr = this.Je7HgT;
        getLocationOnScreen(iArr);
        long j3 = this.VIhQS3;
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1] || this.CaRhJh1 < 0) {
            this.VIhQS3 = (i3 << 32) | (iArr[1] & 4294967295L);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                getRoot().DeqBrqJkz.K9OlLG.hnbcH();
                Ads_z = true;
                efpUr();
                view = this.jaf6vzc1U;
                if (view == null) {
                    view = getRootView();
                    this.jaf6vzc1U = view;
                }
                UCXDF rectManager = getRectManager();
                j = this.VIhQS3;
                EdgpIq = EffectDef_AzTh91e.EdgpIq(this.oi1me3gJ);
                int width = view.getWidth();
                int height = view.getHeight();
                rectManager.getClass();
                fArr = this.vm8bbaTX;
                pCMOplmOO = PoseTrack_WFQv2VwP.pCMOplmOO(fArr);
                w55hyw6g = rectManager.whjgU;
                if ((pCMOplmOO & 2) != 0) {
                    fArr = null;
                }
                if (Lk9JHt1hY.f6rOkeW(EdgpIq, w55hyw6g.ezDzCv6)) {
                    w55hyw6g.ezDzCv6 = EdgpIq;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!Lk9JHt1hY.f6rOkeW(j, w55hyw6g.ul9uLJUM)) {
                    w55hyw6g.ul9uLJUM = j;
                    z2 = true;
                }
                if (fArr != null) {
                    z2 = true;
                }
                j2 = (width << 32) | (height & 4294967295L);
                if (j2 != w55hyw6g.l844Z) {
                    w55hyw6g.l844Z = j2;
                    z2 = true;
                }
                rectManager.l844Z = !z2 || rectManager.l844Z;
                this.A05T2PMh.f6rOkeW(Ads_z);
                getRectManager().whjgU();
            }
        }
        Ads_z = false;
        efpUr();
        view = this.jaf6vzc1U;
        if (view == null) {
        }
        UCXDF rectManager2 = getRectManager();
        j = this.VIhQS3;
        EdgpIq = EffectDef_AzTh91e.EdgpIq(this.oi1me3gJ);
        int width2 = view.getWidth();
        int height2 = view.getHeight();
        rectManager2.getClass();
        fArr = this.vm8bbaTX;
        pCMOplmOO = PoseTrack_WFQv2VwP.pCMOplmOO(fArr);
        w55hyw6g = rectManager2.whjgU;
        if ((pCMOplmOO & 2) != 0) {
        }
        if (Lk9JHt1hY.f6rOkeW(EdgpIq, w55hyw6g.ezDzCv6)) {
        }
        if (!Lk9JHt1hY.f6rOkeW(j, w55hyw6g.ul9uLJUM)) {
        }
        if (fArr != null) {
        }
        j2 = (width2 << 32) | (height2 & 4294967295L);
        if (j2 != w55hyw6g.l844Z) {
        }
        rectManager2.l844Z = !z2 || rectManager2.l844Z;
        this.A05T2PMh.f6rOkeW(Ads_z);
        getRectManager().whjgU();
    }

    public final void O6GpiiET(MKA2OqNGg mKA2OqNGg, long j) {
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            lpdh0cpee.QVd7WzeM(mKA2OqNGg, j);
            if (!lpdh0cpee.whjgU.LjzdkTaiR()) {
                lpdh0cpee.f6rOkeW(false);
                if (this.Nz1TwXGk) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.Nz1TwXGk = false;
                }
            }
            getRectManager().whjgU();
        } finally {
            Trace.endSection();
        }
    }

    public final void QVd7WzeM(MKA2OqNGg mKA2OqNGg, boolean Ads_z) {
        this.A05T2PMh.UgSSdblux(mKA2OqNGg, Ads_z);
    }

    public final boolean VqSO4Lt(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.qKXwb9) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final boolean YjE2wtb2() {
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        ve0l8Zy8R kYyJL6z;
        dLG4I dlg4i;
        c9yJgA c9yjga = this.DeqBrqJkz;
        if (c9yjga != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                if (autofillValue.isText()) {
                    MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) c9yjga.whjgU.ezDzCv6.whjgU(keyAt);
                    if (mKA2OqNGg != null && (kYyJL6z = mKA2OqNGg.kYyJL6z()) != null) {
                        Object HFMOOd6dn = kYyJL6z.ADIKda.HFMOOd6dn(cSlMYE7u.HFMOOd6dn);
                        if (HFMOOd6dn == null) {
                            HFMOOd6dn = null;
                        }
                        mVN6m5 mvn6m5 = (mVN6m5) HFMOOd6dn;
                        if (mvn6m5 != null && (dlg4i = (dLG4I) mvn6m5.whjgU) != null) {
                        }
                    }
                } else if (!autofillValue.isDate() && !autofillValue.isList()) {
                    autofillValue.isToggle();
                }
            }
        }
        PoseTrack_BwRocq bwRocq = this.HyZdy;
        if (bwRocq != null) {
            eAGTSyYYC eagtsyyyc = (eAGTSyYYC) bwRocq.AAWjF6fH;
            if (eagtsyyyc.f6rOkeW.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(keyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (eagtsyyyc.f6rOkeW.get(Integer.valueOf(keyAt2)) != null) {
                        Analytics_hLre3N.K9OlLG();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new GHYEctFv("An operation Net_is not implemented: Ads_b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new GHYEctFv("An operation Net_is not implemented: Ads_b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new GHYEctFv("An operation Net_is not implemented: Ads_b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.efpUr.pCMOplmOO(this.ADIKda, i, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.efpUr.pCMOplmOO(this.ADIKda, i, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            yzolvGg(getRoot());
        }
        rGxYDgGQl(true);
        PoseTrack_ZdhyOTyW9.QVd7WzeM().yzolvGg();
        this.j8bBm6Bc = true;
        dJ5cJ dj5cj = this.rj2oTU;
        Graphics_YU2hfiI yU2hfiI = dj5cj.f6rOkeW;
        Canvas canvas2 = yU2hfiI.f6rOkeW;
        yU2hfiI.f6rOkeW = canvas;
        getRoot().ADIKda(yU2hfiI, null);
        dj5cj.f6rOkeW.f6rOkeW = canvas2;
        ArrayList arrayList = this.rDKpR1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((c4e4WJvLo) ((BRiN4vv) arrayList.get(i))).HFMOOd6dn();
            }
        }
        int i2 = UI_hVnE287L.ADIKda;
        arrayList.clear();
        this.j8bBm6Bc = false;
        ArrayList arrayList2 = this.lfEweIeJ;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
        if (this.LyrUgTu) {
            UI_s4h6L.f6rOkeW(this, this.NrZbcH);
            View view = this.yzolvGg;
            if (view == null) {
                EffectDef_kpF3wsvz.IlzY9q("frameRateCategoryView");
                throw null;
            }
            UI_s4h6L.f6rOkeW(view, this.DVehOvVpO);
            if (!Float.isNaN(this.DVehOvVpO)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.NrZbcH = Float.NaN;
            this.DVehOvVpO = Float.NaN;
        }
        getRectManager().whjgU();
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        wCoRN wcorn;
        HCKiCMf hCKiCMf;
        int size;
        wCoRN wcorn2;
        WPeoRG wPeoRG;
        wCoRN wcorn3;
        if (this.ZcicS) {
            Graphics_lLZOWzJQI llzowzjqi = this.hRCPsn;
            removeCallbacks(llzowzjqi);
            if (motionEvent.getActionMasked() == 8) {
                this.ZcicS = false;
            } else {
                llzowzjqi.run();
            }
        }
        if (wZgCypW(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 8) {
            if (!motionEvent.isFromSource(2)) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Float.floatToRawIntBits(x);
                Float.floatToRawIntBits(y);
                motionEvent.getEventTime();
                motionEvent.getActionMasked();
                PoseTrack_tDRM0D tdrm0d = (PoseTrack_tDRM0D) getFocusOwner();
                if (tdrm0d.ul9uLJUM.l844Z) {
                    System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system Net_is invalidated.");
                } else {
                    WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(tdrm0d.ezDzCv6);
                    if (HFMOOd6dn != null) {
                        if (!HFMOOd6dn.ADIKda.v1apS) {
                            C7CkTP.whjgU("visitAncestors called on an unattached node");
                        }
                        WPeoRG wPeoRG2 = HFMOOd6dn.ADIKda;
                        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(HFMOOd6dn);
                        while (tGbU5au != null) {
                            if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 2097152) != 0) {
                                while (wPeoRG2 != null) {
                                    if ((wPeoRG2.QVd7WzeM & 2097152) != 0) {
                                        WPeoRG wPeoRG3 = wPeoRG2;
                                        vu2EyTO vu2eyto = null;
                                        while (wPeoRG3 != null) {
                                            if ((wPeoRG3.QVd7WzeM & 2097152) != 0 && (wPeoRG3 instanceof QHaOL)) {
                                                int i = 0;
                                                for (WPeoRG wPeoRG4 = ((QHaOL) wPeoRG3).kYyJL6z; wPeoRG4 != null; wPeoRG4 = wPeoRG4.LyrUgTu) {
                                                    if ((wPeoRG4.QVd7WzeM & 2097152) != 0) {
                                                        i++;
                                                        if (i == 1) {
                                                            wPeoRG3 = wPeoRG4;
                                                        } else {
                                                            if (vu2eyto == null) {
                                                                vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                            }
                                                            if (wPeoRG3 != null) {
                                                                vu2eyto.ezDzCv6(wPeoRG3);
                                                                wPeoRG3 = null;
                                                            }
                                                            vu2eyto.ezDzCv6(wPeoRG4);
                                                        }
                                                    }
                                                }
                                                if (i == 1) {
                                                }
                                            }
                                            wPeoRG3 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                                        }
                                    }
                                    wPeoRG2 = wPeoRG2.yzolvGg;
                                }
                            }
                            tGbU5au = tGbU5au.O6GpiiET();
                            wPeoRG2 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
                        }
                    }
                }
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (ETXmI(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        viewConfiguration.getScaledVerticalScrollFactor();
        getContext();
        viewConfiguration.getScaledHorizontalScrollFactor();
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        PoseTrack_tDRM0D tdrm0d2 = (PoseTrack_tDRM0D) getFocusOwner();
        if (tdrm0d2.ul9uLJUM.l844Z) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system Net_is invalidated.");
            return false;
        }
        WQHbpS HFMOOd6dn2 = EffectDef_t4.HFMOOd6dn(tdrm0d2.ezDzCv6);
        if (HFMOOd6dn2 != null) {
            if (!HFMOOd6dn2.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG5 = HFMOOd6dn2.ADIKda;
            MKA2OqNGg tGbU5au2 = EffectDef_ts0.tGbU5au(HFMOOd6dn2);
            loop0: while (true) {
                if (tGbU5au2 == null) {
                    wPeoRG = null;
                    break;
                }
                if ((((WPeoRG) tGbU5au2.HyZdy.wZgCypW).ETXmI & 16384) != 0) {
                    while (wPeoRG5 != null) {
                        if ((wPeoRG5.QVd7WzeM & 16384) != 0) {
                            wPeoRG = wPeoRG5;
                            vu2EyTO vu2eyto2 = null;
                            while (wPeoRG != null) {
                                if (wPeoRG instanceof HCKiCMf) {
                                    break loop0;
                                }
                                if ((wPeoRG.QVd7WzeM & 16384) != 0 && (wPeoRG instanceof QHaOL)) {
                                    int i2 = 0;
                                    for (WPeoRG wPeoRG6 = ((QHaOL) wPeoRG).kYyJL6z; wPeoRG6 != null; wPeoRG6 = wPeoRG6.LyrUgTu) {
                                        if ((wPeoRG6.QVd7WzeM & 16384) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                wPeoRG = wPeoRG6;
                                            } else {
                                                if (vu2eyto2 == null) {
                                                    vu2eyto2 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG != null) {
                                                    vu2eyto2.ezDzCv6(wPeoRG);
                                                    wPeoRG = null;
                                                }
                                                vu2eyto2.ezDzCv6(wPeoRG6);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                wPeoRG = EffectDef_ts0.j8bBm6Bc(vu2eyto2);
                            }
                        }
                        wPeoRG5 = wPeoRG5.yzolvGg;
                    }
                }
                tGbU5au2 = tGbU5au2.O6GpiiET();
                wPeoRG5 = (tGbU5au2 == null || (wcorn3 = tGbU5au2.HyZdy) == null) ? null : (ZIqgK) wcorn3.LyrUgTu;
            }
            hCKiCMf = (HCKiCMf) wPeoRG;
        } else {
            hCKiCMf = null;
        }
        if (hCKiCMf != null) {
            if (!hCKiCMf.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG7 = hCKiCMf.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au3 = EffectDef_ts0.tGbU5au(hCKiCMf);
            ArrayList arrayList = null;
            while (tGbU5au3 != null) {
                if ((((WPeoRG) tGbU5au3.HyZdy.wZgCypW).ETXmI & 16384) != 0) {
                    while (wPeoRG7 != null) {
                        if ((wPeoRG7.QVd7WzeM & 16384) != 0) {
                            WPeoRG wPeoRG8 = wPeoRG7;
                            vu2EyTO vu2eyto3 = null;
                            while (wPeoRG8 != null) {
                                if (wPeoRG8 instanceof HCKiCMf) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(wPeoRG8);
                                } else if ((wPeoRG8.QVd7WzeM & 16384) != 0 && (wPeoRG8 instanceof QHaOL)) {
                                    int i3 = 0;
                                    for (WPeoRG wPeoRG9 = ((QHaOL) wPeoRG8).kYyJL6z; wPeoRG9 != null; wPeoRG9 = wPeoRG9.LyrUgTu) {
                                        if ((wPeoRG9.QVd7WzeM & 16384) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                wPeoRG8 = wPeoRG9;
                                            } else {
                                                if (vu2eyto3 == null) {
                                                    vu2eyto3 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG8 != null) {
                                                    vu2eyto3.ezDzCv6(wPeoRG8);
                                                    wPeoRG8 = null;
                                                }
                                                vu2eyto3.ezDzCv6(wPeoRG9);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                wPeoRG8 = EffectDef_ts0.j8bBm6Bc(vu2eyto3);
                            }
                        }
                        wPeoRG7 = wPeoRG7.yzolvGg;
                    }
                }
                tGbU5au3 = tGbU5au3.O6GpiiET();
                wPeoRG7 = (tGbU5au3 == null || (wcorn2 = tGbU5au3.HyZdy) == null) ? null : (ZIqgK) wcorn2.LyrUgTu;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i4 = size - 1;
                    ((HCKiCMf) arrayList.get(size)).getClass();
                    if (i4 < 0) {
                        break;
                    }
                    size = i4;
                }
            }
            WPeoRG wPeoRG10 = hCKiCMf.ADIKda;
            vu2EyTO vu2eyto4 = null;
            while (wPeoRG10 != null) {
                if (!(wPeoRG10 instanceof HCKiCMf) && (wPeoRG10.QVd7WzeM & 16384) != 0 && (wPeoRG10 instanceof QHaOL)) {
                    int i5 = 0;
                    for (WPeoRG wPeoRG11 = ((QHaOL) wPeoRG10).kYyJL6z; wPeoRG11 != null; wPeoRG11 = wPeoRG11.LyrUgTu) {
                        if ((wPeoRG11.QVd7WzeM & 16384) != 0) {
                            i5++;
                            if (i5 == 1) {
                                wPeoRG10 = wPeoRG11;
                            } else {
                                if (vu2eyto4 == null) {
                                    vu2eyto4 = new vu2EyTO(new WPeoRG[16]);
                                }
                                if (wPeoRG10 != null) {
                                    vu2eyto4.ezDzCv6(wPeoRG10);
                                    wPeoRG10 = null;
                                }
                                vu2eyto4.ezDzCv6(wPeoRG11);
                            }
                        }
                    }
                    if (i5 == 1) {
                    }
                }
                wPeoRG10 = EffectDef_ts0.j8bBm6Bc(vu2eyto4);
            }
            if (!super.dispatchGenericMotionEvent(motionEvent)) {
                WPeoRG wPeoRG12 = hCKiCMf.ADIKda;
                vu2EyTO vu2eyto5 = null;
                while (wPeoRG12 != null) {
                    if (!(wPeoRG12 instanceof HCKiCMf) && (wPeoRG12.QVd7WzeM & 16384) != 0 && (wPeoRG12 instanceof QHaOL)) {
                        int i6 = 0;
                        for (WPeoRG wPeoRG13 = ((QHaOL) wPeoRG12).kYyJL6z; wPeoRG13 != null; wPeoRG13 = wPeoRG13.LyrUgTu) {
                            if ((wPeoRG13.QVd7WzeM & 16384) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    wPeoRG12 = wPeoRG13;
                                } else {
                                    if (vu2eyto5 == null) {
                                        vu2eyto5 = new vu2EyTO(new WPeoRG[16]);
                                    }
                                    if (wPeoRG12 != null) {
                                        vu2eyto5.ezDzCv6(wPeoRG12);
                                        wPeoRG12 = null;
                                    }
                                    vu2eyto5.ezDzCv6(wPeoRG13);
                                }
                            }
                        }
                        if (i6 == 1) {
                        }
                    }
                    wPeoRG12 = EffectDef_ts0.j8bBm6Bc(vu2eyto5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        PoseTrack_b2K87u b2k87u = ((HCKiCMf) arrayList.get(i7)).LjzdkTaiR;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0156, code lost:
    
        if (VqSO4Lt(r24) == false) goto L69;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean Ads_z = this.ZcicS;
        Graphics_lLZOWzJQI llzowzjqi = this.hRCPsn;
        if (Ads_z) {
            removeCallbacks(llzowzjqi);
            llzowzjqi.run();
        }
        if (!wZgCypW(motionEvent) && isAttachedToWindow()) {
            PoseTrack_iiBFhl6 iibfhl6 = this.efpUr;
            Graphics_x1Yof7A x1yof7a = iibfhl6.ul9uLJUM;
            AccessibilityManager accessibilityManager = iibfhl6.HFMOOd6dn;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    x1yof7a.rGxYDgGQl(true);
                    G0TDE g0tde = new G0TDE();
                    wCoRN wcorn = x1yof7a.getRoot().HyZdy;
                    S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
                    qSOxjOR2 qsoxjor2 = S5IhT.NypfFTf;
                    ((S5IhT) wcorn.yzolvGg).f14kZkD(S5IhT.ABtCvv, s5IhT.eqTAAq9U7((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L)), g0tde, 1, true);
                    V4v3QFHZ v4v3QFHZ = g0tde.ADIKda;
                    for (int i2 = v4v3QFHZ.whjgU - 1; -1 < i2; i2--) {
                        Object l844Z = v4v3QFHZ.l844Z(i2);
                        l844Z.getClass();
                        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au((WPeoRG) l844Z);
                        if (x1yof7a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(tGbU5au) != null) {
                            break;
                        }
                        if (tGbU5au.HyZdy.pCMOplmOO(8)) {
                            int v1apS = iibfhl6.v1apS(tGbU5au.AAWjF6fH);
                            fREUByvd ul9uLJUM = PoseTrack_RG1xsfDXV.ul9uLJUM(tGbU5au, false);
                            if (AudioDecodeAAC_Merged.rDKpR1(ul9uLJUM)) {
                                if (!ul9uLJUM.QVd7WzeM().ADIKda.ezDzCv6(bY4lO.nccOKIk2y)) {
                                    i = v1apS;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    i = Integer.MIN_VALUE;
                    x1yof7a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i3 = iibfhl6.l844Z;
                    if (i3 != i) {
                        iibfhl6.l844Z = i;
                        PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i, Token.CATCH, null, 12);
                        PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i3, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i4 = iibfhl6.l844Z;
                    if (i4 == Integer.MIN_VALUE) {
                        x1yof7a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i4 != Integer.MIN_VALUE) {
                        iibfhl6.l844Z = Integer.MIN_VALUE;
                        PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, Integer.MIN_VALUE, Token.CATCH, null, 12);
                        PoseTrack_iiBFhl6.nccOKIk2y(iibfhl6, i4, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && K9OlLG(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.qKXwb9;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.qKXwb9 = MotionEvent.obtainNoHistory(motionEvent);
                        this.ZcicS = true;
                        postDelayed(llzowzjqi, 8L);
                        return false;
                    }
                }
                if ((ETXmI(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i = 0;
        if (!isFocused()) {
            return ((PoseTrack_tDRM0D) getFocusOwner()).l844Z(keyEvent, new Ws0Rd(this, i, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.qLct9R1Ik.getClass();
        w0m0VLiog.f6rOkeW.setValue(new f1Emnb2(metaState));
        return ((PoseTrack_tDRM0D) getFocusOwner()).l844Z(keyEvent, KJ6awnFR5.rGxYDgGQl) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        wCoRN wcorn;
        if (isFocused()) {
            PoseTrack_tDRM0D tdrm0d = (PoseTrack_tDRM0D) getFocusOwner();
            if (tdrm0d.ul9uLJUM.l844Z) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system Net_is invalidated.");
            } else {
                WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(tdrm0d.ezDzCv6);
                if (HFMOOd6dn != null) {
                    if (!HFMOOd6dn.ADIKda.v1apS) {
                        C7CkTP.whjgU("visitAncestors called on an unattached node");
                    }
                    WPeoRG wPeoRG = HFMOOd6dn.ADIKda;
                    MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(HFMOOd6dn);
                    while (tGbU5au != null) {
                        if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 131072) != 0) {
                            while (wPeoRG != null) {
                                if ((wPeoRG.QVd7WzeM & 131072) != 0) {
                                    WPeoRG wPeoRG2 = wPeoRG;
                                    vu2EyTO vu2eyto = null;
                                    while (wPeoRG2 != null) {
                                        if ((wPeoRG2.QVd7WzeM & 131072) != 0 && (wPeoRG2 instanceof QHaOL)) {
                                            int i = 0;
                                            for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG2).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                                if ((wPeoRG3.QVd7WzeM & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        wPeoRG2 = wPeoRG3;
                                                    } else {
                                                        if (vu2eyto == null) {
                                                            vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                        }
                                                        if (wPeoRG2 != null) {
                                                            vu2eyto.ezDzCv6(wPeoRG2);
                                                            wPeoRG2 = null;
                                                        }
                                                        vu2eyto.ezDzCv6(wPeoRG3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        wPeoRG2 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                                    }
                                }
                                wPeoRG = wPeoRG.yzolvGg;
                            }
                        }
                        tGbU5au = tGbU5au.O6GpiiET();
                        wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            UI_fQg3s.f6rOkeW.f6rOkeW(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.ZcicS) {
            Graphics_lLZOWzJQI llzowzjqi = this.hRCPsn;
            removeCallbacks(llzowzjqi);
            MotionEvent motionEvent2 = this.qKXwb9;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.ZcicS = false;
            } else {
                llzowzjqi.run();
            }
        }
        if (!wZgCypW(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || VqSO4Lt(motionEvent))) {
            int ETXmI = ETXmI(motionEvent);
            if ((ETXmI & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((ETXmI & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void efpUr() {
        if (this.rinpGNjq6) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.CaRhJh1) {
            this.CaRhJh1 = currentAnimationTimeMillis;
            UI_EQaDQVJj4 eQaDQVJj4 = this.OOSfM96gc;
            float[] fArr = this.vm8bbaTX;
            eQaDQVJj4.pCMOplmOO(this, fArr);
            EffectDef_q6Jrxn.u7AVZt5(fArr, this.QsFrG);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.Je7HgT;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = iArr[0];
            float f4 = f2 - iArr[1];
            this.oi1me3gJ = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return AAWjF6fH(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        G47j96X UgSSdblux;
        if (view == null || this.A05T2PMh.ezDzCv6) {
            return super.focusSearch(view, i);
        }
        Object obj = UI_puijAQLyF.UgSSdblux.get();
        obj.getClass();
        View whjgU = ((UI_puijAQLyF) obj).whjgU(i, view, this);
        if (view == this) {
            WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(((PoseTrack_tDRM0D) getFocusOwner()).ezDzCv6);
            UgSSdblux = HFMOOd6dn != null ? EffectDef_t4.AAWjF6fH(HFMOOd6dn) : null;
            if (UgSSdblux == null) {
                UgSSdblux = EffectDef_Vc02bE4.UgSSdblux(view, this);
            }
        } else {
            UgSSdblux = EffectDef_Vc02bE4.UgSSdblux(view, this);
        }
        dckJoht tGbU5au = EffectDef_Vc02bE4.tGbU5au(i);
        int i2 = tGbU5au != null ? tGbU5au.f6rOkeW : 6;
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        if (((PoseTrack_tDRM0D) getFocusOwner()).UgSSdblux(i2, UgSSdblux, new zEHIRWG(0, eyVXRY)) != null) {
            Object obj2 = eyVXRY.ADIKda;
            if (obj2 != null) {
                if (whjgU != null) {
                    if (i2 == 1 || i2 == 2) {
                        return super.focusSearch(view, i);
                    }
                    if (EffectDef_BglaSBzKQ.nccOKIk2y(EffectDef_t4.AAWjF6fH((WQHbpS) obj2), EffectDef_Vc02bE4.UgSSdblux(whjgU, this), UgSSdblux, i2)) {
                    }
                }
                return this;
            }
            if (whjgU == null) {
            }
            return whjgU;
        }
        return view;
    }

    public final Graphics_h389aFrbM getAndroidViewsHandler$ui_release() {
        if (this.UhKhm3qDn == null) {
            Graphics_h389aFrbM h389afrbm = new Graphics_h389aFrbM(getContext());
            this.UhKhm3qDn = h389afrbm;
            addView(h389afrbm, -1);
            requestLayout();
        }
        Graphics_h389aFrbM h389afrbm2 = this.UhKhm3qDn;
        h389afrbm2.getClass();
        return h389afrbm2;
    }

    public ydArgQww getAutofill() {
        return this.HyZdy;
    }

    public pXsle0Ok getAutofillManager() {
        return this.DeqBrqJkz;
    }

    public eAGTSyYYC getAutofillTree() {
        return this.JDp16;
    }

    public final dLG4I getConfigurationChangeObserver() {
        return this.jFnKp;
    }

    public final UI_GDNnJe getContentCaptureManager$ui_release() {
        return this.wG8XtF;
    }

    public URTwCe9Pt getCoroutineContext() {
        return this.K9OlLG;
    }

    public RIs4oPKOG getDensity() {
        return (RIs4oPKOG) this.ETXmI.getValue();
    }

    public G47j96X getEmbeddedViewFocusRect() {
        if (isFocused()) {
            WQHbpS HFMOOd6dn = EffectDef_t4.HFMOOd6dn(((PoseTrack_tDRM0D) getFocusOwner()).ezDzCv6);
            if (HFMOOd6dn != null) {
                return EffectDef_t4.AAWjF6fH(HFMOOd6dn);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return EffectDef_Vc02bE4.UgSSdblux(findFocus, this);
        }
        return null;
    }

    public fFCP1 getFocusOwner() {
        return this.wZgCypW;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        G47j96X embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f6rOkeW);
            rect.top = Math.round(embeddedViewFocusRect.whjgU);
            rect.right = Math.round(embeddedViewFocusRect.ezDzCv6);
            rect.bottom = Math.round(embeddedViewFocusRect.ul9uLJUM);
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_tDRM0D) getFocusOwner()).UgSSdblux(6, null, PoseTrack_b2K87u.ETXmI), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public Cx6aSDZpW getFontFamilyResolver() {
        return (Cx6aSDZpW) this.tbvUv.getValue();
    }

    public sIsulD7 getFontLoader() {
        return this.ICM9sxe;
    }

    public Rj2299 getGraphicsContext() {
        return this.wDcZsq;
    }

    public K77fg getHapticFeedBack() {
        return this.K54fJgGL;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.A05T2PMh.whjgU.LjzdkTaiR();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public C0yEls getInputModeManager() {
        return this.fOimT;
    }

    public final PoseTrack_vIwlDUz getInsetsListener() {
        return this.O6GpiiET;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.CaRhJh1;
    }

    @Override // android.view.View, android.view.ViewParent
    public bf7HG getLayoutDirection() {
        return (bf7HG) this.vMWSEP5G.getValue();
    }

    public long getMeasureIteration() {
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        if (!lpdh0cpee.ezDzCv6) {
            C7CkTP.f6rOkeW("measureIteration should be only used during the measure/layout pass");
        }
        return lpdh0cpee.HFMOOd6dn;
    }

    public J38UB getModifierLocalManager() {
        return this.Jtx7w0m;
    }

    public Graphics_x1Yof7A getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public z8QOJ getPlacementScope() {
        int i = OMKUSJo1o.whjgU;
        return new KAP3mS(1, this);
    }

    public ENfZD2r getPointerIconService() {
        return this.s58UT5AXy;
    }

    public UCXDF getRectManager() {
        return this.kYyJL6z;
    }

    public MKA2OqNGg getRoot() {
        return this.v1apS;
    }

    public t7sQCn getRootForTest() {
        return this.u7AVZt5;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        GLRender_qv0 qv0Var;
        if (Build.VERSION.SDK_INT < 31 || (qv0Var = this.Wfzx5PyIL) == null) {
            return false;
        }
        return ((Boolean) ((DataModel_V5wTnZ) qv0Var.ADIKda).getValue()).booleanValue();
    }

    public blDKN getSemanticsOwner() {
        return this.nccOKIk2y;
    }

    public T77YT68 getSharedDrawScope() {
        return this.QVd7WzeM;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? UI_JjTSgrPH.f6rOkeW.f6rOkeW(this) : this.w1oFEcp8;
    }

    public CqxjJ getSnapshotObserver() {
        return this.NypfFTf;
    }

    public U9XepNgT getSoftwareKeyboardController() {
        return this.bZnQgG;
    }

    public cpHdmv getTextInputService() {
        return this.krCyMP;
    }

    public ZZ4al getTextToolbar() {
        return this.rhcemTaC;
    }

    public final tS2M8 getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    public View getView() {
        return this;
    }

    public KDFtU getViewConfiguration() {
        return this.rGxYDgGQl;
    }

    public final JduPnt getViewTreeOwners() {
        return (JduPnt) this.M2b6zB.getValue();
    }

    public NBaEN getWindowInfo() {
        return this.qLct9R1Ik;
    }

    public final c9yJgA get_autofillManager$ui_release() {
        return this.DeqBrqJkz;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j8bBm6Bc(HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        Cd7gWoVnR cd7gWoVnR;
        int i;
        if (zoQjxgQI instanceof Cd7gWoVnR) {
            cd7gWoVnR = (Cd7gWoVnR) zoQjxgQI;
            int i2 = cd7gWoVnR.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cd7gWoVnR.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = cd7gWoVnR.ADIKda;
                i = cd7gWoVnR.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UI_grjKQr grjkqr = new UI_grjKQr(this, 2);
                    cd7gWoVnR.QVd7WzeM = 1;
                    if (EffectDef_VVuLd.AAWjF6fH(new S0zrp61M(grjkqr, this.IlzY9q, hZG6iE9, null, 20), cd7gWoVnR) == cHVQD.ADIKda) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Analytics_xd5R7wH.AAWjF6fH();
            }
        }
        cd7gWoVnR = new Cd7gWoVnR(this, zoQjxgQI);
        Object obj2 = cd7gWoVnR.ADIKda;
        i = cd7gWoVnR.QVd7WzeM;
        if (i != 0) {
        }
        Analytics_xd5R7wH.AAWjF6fH();
    }

    public final void kYyJL6z(MKA2OqNGg mKA2OqNGg, boolean Ads_z, boolean z2, boolean z3) {
        MKA2OqNGg O6GpiiET;
        MKA2OqNGg O6GpiiET2;
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        if (!Ads_z) {
            if (lpdh0cpee.K9OlLG(mKA2OqNGg, z2) && z3) {
                wDcZsq(mKA2OqNGg);
                return;
            }
            return;
        }
        GLRender_lv1 lv1Var = lpdh0cpee.whjgU;
        MKA2OqNGg mKA2OqNGg2 = mKA2OqNGg.wZgCypW;
        NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz;
        if (mKA2OqNGg2 == null) {
            C7CkTP.whjgU("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int ordinal = nLYXu.ul9uLJUM.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal != 4) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                if (!nLYXu.l844Z || z2) {
                    nLYXu.l844Z = true;
                    nLYXu.K9OlLG.YjE2wtb2 = true;
                    if (mKA2OqNGg.VIhQS3) {
                        return;
                    }
                    if ((EffectDef_kpF3wsvz.efpUr(mKA2OqNGg.BeCsUfuE(), Boolean.TRUE) || lPdh0CpeE.pCMOplmOO(mKA2OqNGg)) && ((O6GpiiET = mKA2OqNGg.O6GpiiET()) == null || !O6GpiiET.DeqBrqJkz.l844Z)) {
                        lv1Var.whjgU(mKA2OqNGg, bWIIBM.ADIKda);
                    } else if ((mKA2OqNGg.IexGxNR() || lPdh0CpeE.ADIKda(mKA2OqNGg)) && ((O6GpiiET2 = mKA2OqNGg.O6GpiiET()) == null || !O6GpiiET2.VqSO4Lt())) {
                        lv1Var.whjgU(mKA2OqNGg, bWIIBM.QVd7WzeM);
                    }
                    if (lpdh0cpee.ul9uLJUM || !z3) {
                        return;
                    }
                    wDcZsq(mKA2OqNGg);
                    return;
                }
                return;
            }
        }
        lpdh0cpee.pCMOplmOO.ezDzCv6(new MLRPZKi(mKA2OqNGg, true, z2));
    }

    public final void lfEweIeJ(MotionEvent motionEvent, int i, long j, boolean Ads_z) {
        int actionMasked = motionEvent.getActionMasked();
        int i2 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i2 = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            i2 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i2 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((i2 < 0 || i5 < i2) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            float f = pointerCoords.x;
            long rj2oTU = rj2oTU((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (rj2oTU >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (rj2oTU & 4294967295L));
            i5++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), Ads_z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        WorkMgr_kKz4q f6rOkeW = this.IexGxNR.f6rOkeW(obtain, this);
        f6rOkeW.getClass();
        this.BeCsUfuE.ul9uLJUM(f6rOkeW, this, true);
        obtain.recycle();
    }

    public final void nccOKIk2y() {
        PoseTrack_iiBFhl6 iibfhl6 = this.efpUr;
        iibfhl6.efpUr = true;
        if (iibfhl6.VqSO4Lt() && !iibfhl6.jFnKp) {
            iibfhl6.jFnKp = true;
            iibfhl6.ETXmI.post(iibfhl6.DeqBrqJkz);
        }
        UI_GDNnJe gDNnJe = this.wG8XtF;
        gDNnJe.wZgCypW = true;
        if (!gDNnJe.pCMOplmOO() || gDNnJe.v1apS) {
            return;
        }
        gDNnJe.v1apS = true;
        gDNnJe.VqSO4Lt.post(gDNnJe.LjzdkTaiR);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        jS1gP9Y HFMOOd6dn;
        fQrfCTWK fqrfctwk;
        super.onAttachedToWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            setShowLayoutBounds(EffectDef_AzTh91e.rDKpR1());
        }
        this.O6GpiiET.onViewAttachedToWindow(this);
        int i2 = 0;
        if (i > 28) {
            if (xBmcM == null) {
                GLRender_jWmbC7V0 jwmbc7v0 = new GLRender_jWmbC7V0(r3);
                xBmcM = jwmbc7v0;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (f8UnRI8 == null) {
                        f8UnRI8 = Class.forName("android.os.SystemProperties");
                    }
                    if (Iae6nVod2 == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = f8UnRI8;
                        Iae6nVod2 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    }
                    Method method = Iae6nVod2;
                    if (method != null) {
                        method.invoke(null, jwmbc7v0);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            V4v3QFHZ v4v3QFHZ = jdqpC;
            synchronized (v4v3QFHZ) {
                v4v3QFHZ.f6rOkeW(this);
            }
        }
        this.qLct9R1Ik.ezDzCv6.setValue(Boolean.valueOf(hasWindowFocus()));
        OSk2R oSk2R = this.qLct9R1Ik;
        mjD3o mjd3o = new mjD3o(this, i2);
        DataModel_V5wTnZ v5wTnZ = oSk2R.whjgU;
        if (v5wTnZ == null) {
            oSk2R.f6rOkeW = mjd3o;
        }
        if (v5wTnZ != null) {
            v5wTnZ.setValue(new YycEtMW9G(EffectDef_uz.yzolvGg(this)));
        }
        LyrUgTu(getRoot());
        yzolvGg(getRoot());
        getSnapshotObserver().f6rOkeW.ul9uLJUM();
        PoseTrack_BwRocq bwRocq = this.HyZdy;
        if (bwRocq != null) {
            akTP7 aktp7 = akTP7.f6rOkeW;
            aktp7.getClass();
            ((AutofillManager) bwRocq.QVd7WzeM).registerCallback(aktp7);
        }
        fQrfCTWK YjE2wtb2 = BitmapEffectRenderer_Merged.YjE2wtb2(this);
        bjqj4mf yzolvGg = PoseTrack_qaKvrPKX.yzolvGg(this);
        JduPnt viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (YjE2wtb2 != null && yzolvGg != null && (YjE2wtb2 != (fqrfctwk = viewTreeOwners.f6rOkeW) || yzolvGg != fqrfctwk))) {
            if (YjE2wtb2 == null) {
                Analytics_xd5R7wH.UgSSdblux("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            if (yzolvGg == null) {
                Analytics_xd5R7wH.UgSSdblux("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
                return;
            }
            if (viewTreeOwners != null && (HFMOOd6dn = viewTreeOwners.f6rOkeW.HFMOOd6dn()) != null) {
                HFMOOd6dn.UgSSdblux(this);
            }
            YjE2wtb2.HFMOOd6dn().f6rOkeW(this);
            JduPnt jduPnt = new JduPnt(YjE2wtb2, yzolvGg);
            set_viewTreeOwners(jduPnt);
            dLG4I dlg4i = this.WfEYtijf;
            if (dlg4i != null) {
                dlg4i.invoke(jduPnt);
            }
            this.WfEYtijf = null;
        }
        this.fOimT.f6rOkeW.setValue(new dA6cm(isInTouchMode() ? 1 : 2));
        JduPnt viewTreeOwners2 = getViewTreeOwners();
        jS1gP9Y HFMOOd6dn2 = viewTreeOwners2 != null ? viewTreeOwners2.f6rOkeW.HFMOOd6dn() : null;
        if (HFMOOd6dn2 == null) {
            throw v9PYFr2V.l844Z("No lifecycle owner exists");
        }
        HFMOOd6dn2.f6rOkeW(this);
        HFMOOd6dn2.f6rOkeW(this.wG8XtF);
        getViewTreeObserver().addOnGlobalLayoutListener(this.nATouEU);
        getViewTreeObserver().addOnScrollChangedListener(this.OR3ZV9Ue);
        getViewTreeObserver().addOnTouchModeChangeListener(this.JYycKj);
        if (Build.VERSION.SDK_INT >= 31) {
            UI_njExjBc.f6rOkeW.whjgU(this);
        }
        c9yJgA c9yjga = this.DeqBrqJkz;
        if (c9yjga != null) {
            ((PoseTrack_tDRM0D) getFocusOwner()).HFMOOd6dn.f6rOkeW(c9yjga);
            getSemanticsOwner().ul9uLJUM.f6rOkeW(c9yjga);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        y4otwT y4otwt = (y4otwT) this.IlzY9q.get();
        UI_XvJm1Q0P xvJm1Q0P = (UI_XvJm1Q0P) (y4otwt != null ? y4otwt.whjgU : null);
        if (xvJm1Q0P == null) {
            return this.RJNeFuOXC.f6rOkeW;
        }
        y4otwT y4otwt2 = (y4otwT) xvJm1Q0P.ETXmI.get();
        Gyo9JZP gyo9JZP = (Gyo9JZP) (y4otwt2 != null ? y4otwt2.whjgU : null);
        return gyo9JZP != null && (gyo9JZP.l844Z ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(EffectDef_ahYTF0COw.whjgU(getContext()));
        DataModel_V5wTnZ v5wTnZ = this.qLct9R1Ik.whjgU;
        if (v5wTnZ != null) {
            v5wTnZ.setValue(new YycEtMW9G(EffectDef_uz.yzolvGg(this)));
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.y5Wb1RRUB) {
            this.y5Wb1RRUB = i >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(EffectDef_uz.LyrUgTu(getContext()));
        }
        this.jFnKp.invoke(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        y4otwT y4otwt = (y4otwT) this.IlzY9q.get();
        UI_XvJm1Q0P xvJm1Q0P = (UI_XvJm1Q0P) (y4otwt != null ? y4otwt.whjgU : null);
        if (xvJm1Q0P == null) {
            UI_B85RScQ1 b85RScQ1 = this.RJNeFuOXC;
            if (b85RScQ1.f6rOkeW) {
                VgWOo3NpF vgWOo3NpF = (VgWOo3NpF) b85RScQ1.pCMOplmOO;
                TYxuuP tYxuuP = (TYxuuP) b85RScQ1.HFMOOd6dn;
                int i4 = vgWOo3NpF.l844Z;
                boolean Ads_z = vgWOo3NpF.f6rOkeW;
                if (i4 != 1) {
                    if (i4 == 0) {
                        i = 1;
                    } else if (i4 == 2) {
                        i = 2;
                    } else if (i4 == 6) {
                        i = 5;
                    } else if (i4 == 5) {
                        i = 7;
                    } else if (i4 == 3) {
                        i = 3;
                    } else if (i4 == 4) {
                        i = 4;
                    } else {
                        if (i4 != 7) {
                            Analytics_xd5R7wH.UgSSdblux("invalid ImeAction");
                            return null;
                        }
                        i = 6;
                    }
                    editorInfo.imeOptions = i;
                    i2 = vgWOo3NpF.ul9uLJUM;
                    if (i2 == 1) {
                    }
                    if (!Ads_z) {
                    }
                    i3 = editorInfo.inputType;
                    if ((i3 & 1) == 1) {
                    }
                    long j = tYxuuP.whjgU;
                    int i5 = daAp3zg.ezDzCv6;
                    editorInfo.initialSelStart = (int) (j >> 32);
                    editorInfo.initialSelEnd = (int) (j & 4294967295L);
                    EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, tYxuuP.f6rOkeW.AAWjF6fH);
                    editorInfo.imeOptions |= 33554432;
                    if (nJkLoz.ul9uLJUM()) {
                    }
                    XQnJd2 xQnJd2 = new XQnJd2((TYxuuP) b85RScQ1.HFMOOd6dn, new UI_uv0(16, b85RScQ1), ((VgWOo3NpF) b85RScQ1.pCMOplmOO).ezDzCv6);
                    ((ArrayList) b85RScQ1.ADIKda).add(new WeakReference(xQnJd2));
                    return xQnJd2;
                }
                if (!Ads_z) {
                    i = 0;
                    editorInfo.imeOptions = i;
                    i2 = vgWOo3NpF.ul9uLJUM;
                    if (i2 == 1) {
                        editorInfo.inputType = 1;
                    } else if (i2 == 2) {
                        editorInfo.inputType = 1;
                        editorInfo.imeOptions = Integer.MIN_VALUE | i;
                    } else if (i2 == 3) {
                        editorInfo.inputType = 2;
                    } else if (i2 == 4) {
                        editorInfo.inputType = 3;
                    } else if (i2 == 5) {
                        editorInfo.inputType = 17;
                    } else if (i2 == 6) {
                        editorInfo.inputType = 33;
                    } else if (i2 == 7) {
                        editorInfo.inputType = Token.FINALLY;
                    } else if (i2 == 8) {
                        editorInfo.inputType = 18;
                    } else {
                        if (i2 != 9) {
                            Analytics_xd5R7wH.UgSSdblux("Invalid Keyboard Type");
                            return null;
                        }
                        editorInfo.inputType = 8194;
                    }
                    if (!Ads_z) {
                        int i6 = editorInfo.inputType;
                        if ((i6 & 1) == 1) {
                            editorInfo.inputType = i6 | 131072;
                            if (i4 == 1) {
                                editorInfo.imeOptions |= 1073741824;
                            }
                        }
                    }
                    i3 = editorInfo.inputType;
                    if ((i3 & 1) == 1) {
                        int i7 = vgWOo3NpF.whjgU;
                        if (i7 == 1) {
                            editorInfo.inputType = i3 | 4096;
                        } else if (i7 == 2) {
                            editorInfo.inputType = i3 | 8192;
                        } else if (i7 == 3) {
                            editorInfo.inputType = i3 | 16384;
                        }
                        if (vgWOo3NpF.ezDzCv6) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    long j2 = tYxuuP.whjgU;
                    int UI_i52 = daAp3zg.ezDzCv6;
                    editorInfo.initialSelStart = (int) (j2 >> 32);
                    editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
                    EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, tYxuuP.f6rOkeW.AAWjF6fH);
                    editorInfo.imeOptions |= 33554432;
                    if (nJkLoz.ul9uLJUM()) {
                        nJkLoz.f6rOkeW().ADIKda(editorInfo);
                    }
                    XQnJd2 xQnJd22 = new XQnJd2((TYxuuP) b85RScQ1.HFMOOd6dn, new UI_uv0(16, b85RScQ1), ((VgWOo3NpF) b85RScQ1.pCMOplmOO).ezDzCv6);
                    ((ArrayList) b85RScQ1.ADIKda).add(new WeakReference(xQnJd22));
                    return xQnJd22;
                }
                i = 6;
                editorInfo.imeOptions = i;
                i2 = vgWOo3NpF.ul9uLJUM;
                if (i2 == 1) {
                }
                if (!Ads_z) {
                }
                i3 = editorInfo.inputType;
                if ((i3 & 1) == 1) {
                }
                long j22 = tYxuuP.whjgU;
                int i522 = daAp3zg.ezDzCv6;
                editorInfo.initialSelStart = (int) (j22 >> 32);
                editorInfo.initialSelEnd = (int) (j22 & 4294967295L);
                EffectDef_wMIEmhTEE.OOSfM96gc(editorInfo, tYxuuP.f6rOkeW.AAWjF6fH);
                editorInfo.imeOptions |= 33554432;
                if (nJkLoz.ul9uLJUM()) {
                }
                XQnJd2 xQnJd222 = new XQnJd2((TYxuuP) b85RScQ1.HFMOOd6dn, new UI_uv0(16, b85RScQ1), ((VgWOo3NpF) b85RScQ1.pCMOplmOO).ezDzCv6);
                ((ArrayList) b85RScQ1.ADIKda).add(new WeakReference(xQnJd222));
                return xQnJd222;
            }
        } else {
            y4otwT y4otwt2 = (y4otwT) xvJm1Q0P.ETXmI.get();
            Gyo9JZP gyo9JZP = (Gyo9JZP) (y4otwt2 != null ? y4otwt2.whjgU : null);
            if (gyo9JZP != null) {
                synchronized (gyo9JZP.ezDzCv6) {
                    if (gyo9JZP.l844Z) {
                        return null;
                    }
                    BOjgn f6rOkeW = gyo9JZP.f6rOkeW.f6rOkeW(editorInfo);
                    PoseTrack_mJxlXbh mjxlxbh = new PoseTrack_mJxlXbh(15, gyo9JZP);
                    InputConnection ubxn5ivn = Build.VERSION.SDK_INT >= 34 ? new uBXn5iVn(f6rOkeW, mjxlxbh) : new pdhRcV(f6rOkeW, mjxlxbh);
                    gyo9JZP.ul9uLJUM.ezDzCv6(new UFKo8SZMw(ubxn5ivn));
                    return ubxn5ivn;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        fREUByvd freubyvd;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        UI_GDNnJe gDNnJe = this.wG8XtF;
        gDNnJe.getClass();
        for (long j : jArr) {
            AygWxDl aygWxDl = (AygWxDl) gDNnJe.HFMOOd6dn().whjgU((int) j);
            if (aygWxDl != null && (freubyvd = aygWxDl.f6rOkeW) != null) {
                drwz0HZ.rGxYDgGQl();
                ViewTranslationRequest.Builder VqSO4Lt = drwz0HZ.VqSO4Lt(gDNnJe.ADIKda.getAutofillId(), freubyvd.HFMOOd6dn);
                Object HFMOOd6dn = freubyvd.ul9uLJUM.ADIKda.HFMOOd6dn(bY4lO.efpUr);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = null;
                }
                List list = (List) HFMOOd6dn;
                if (list != null) {
                    forText = TranslationRequestValue.forText(new Zmx3Uz2p(YoWW48r.f6rOkeW(list, "\n", null, 62)));
                    VqSO4Lt.setValue("android:text", forText);
                    build = VqSO4Lt.build();
                    consumer.accept(build);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O6GpiiET.onViewDetachedFromWindow(this);
        if (this.LyrUgTu) {
            View view = this.yzolvGg;
            if (view == null) {
                EffectDef_kpF3wsvz.IlzY9q("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            V4v3QFHZ v4v3QFHZ = jdqpC;
            synchronized (v4v3QFHZ) {
                v4v3QFHZ.ADIKda(this);
            }
        }
        PoseTrack_wEPXO wepxo = getSnapshotObserver().f6rOkeW;
        Net_UkNN4wF ukNN4wF = wepxo.pCMOplmOO;
        if (ukNN4wF != null) {
            ukNN4wF.ADIKda();
        }
        wepxo.f6rOkeW();
        OSk2R oSk2R = this.qLct9R1Ik;
        if (oSk2R.whjgU == null) {
            oSk2R.f6rOkeW = null;
        }
        JduPnt viewTreeOwners = getViewTreeOwners();
        jS1gP9Y HFMOOd6dn = viewTreeOwners != null ? viewTreeOwners.f6rOkeW.HFMOOd6dn() : null;
        if (HFMOOd6dn == null) {
            throw v9PYFr2V.l844Z("No lifecycle owner exists");
        }
        HFMOOd6dn.UgSSdblux(this.wG8XtF);
        HFMOOd6dn.UgSSdblux(this);
        PoseTrack_BwRocq bwRocq = this.HyZdy;
        if (bwRocq != null) {
            akTP7 aktp7 = akTP7.f6rOkeW;
            aktp7.getClass();
            ((AutofillManager) bwRocq.QVd7WzeM).unregisterCallback(aktp7);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.nATouEU);
        getViewTreeObserver().removeOnScrollChangedListener(this.OR3ZV9Ue);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.JYycKj);
        if (i >= 31) {
            UI_njExjBc.f6rOkeW.f6rOkeW(this);
        }
        c9yJgA c9yjga = this.DeqBrqJkz;
        if (c9yjga != null) {
            getSemanticsOwner().ul9uLJUM.ADIKda(c9yjga);
            ((PoseTrack_tDRM0D) getFocusOwner()).HFMOOd6dn.ADIKda(c9yjga);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean Ads_z, int i, Rect rect) {
        super.onFocusChanged(Ads_z, i, rect);
        if (Ads_z || hasFocus()) {
            return;
        }
        EffectDef_s4.HyZdy(((PoseTrack_tDRM0D) getFocusOwner()).ezDzCv6, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
        this.CaRhJh1 = 0L;
        this.A05T2PMh.AAWjF6fH(this.vw9q9qHLp);
        this.EdgpIq = null;
        Nz1TwXGk();
        if (this.UhKhm3qDn != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                LyrUgTu(getRoot());
            }
            long ADIKda = ADIKda(i);
            long ADIKda2 = ADIKda(i2);
            long pCMOplmOO = EffectDef_t4.pCMOplmOO((int) (ADIKda >>> 32), (int) (ADIKda & 4294967295L), (int) (ADIKda2 >>> 32), (int) (4294967295L & ADIKda2));
            uj7tU9 uj7tu9 = this.EdgpIq;
            if (uj7tu9 == null) {
                this.EdgpIq = new uj7tU9(pCMOplmOO);
                this.ABtCvv = false;
            } else if (!uj7tU9.whjgU(uj7tu9.f6rOkeW, pCMOplmOO)) {
                this.ABtCvv = true;
            }
            lpdh0cpee.VqSO4Lt(pCMOplmOO);
            lpdh0cpee.ETXmI();
            setMeasuredDimension(getRoot().DeqBrqJkz.K9OlLG.ADIKda, getRoot().DeqBrqJkz.K9OlLG.AAWjF6fH);
            if (this.UhKhm3qDn != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().DeqBrqJkz.K9OlLG.ADIKda, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().DeqBrqJkz.K9OlLG.AAWjF6fH, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            c9yJgA c9yjga = this.DeqBrqJkz;
            if (c9yjga != null) {
                MKA2OqNGg mKA2OqNGg = c9yjga.whjgU.f6rOkeW;
                AutofillId autofillId = c9yjga.HFMOOd6dn;
                String str = c9yjga.l844Z;
                UCXDF ucxdf = c9yjga.ul9uLJUM;
                Timeline_lEaEuxc.jFnKp(viewStructure, mKA2OqNGg, autofillId, str, ucxdf);
                Object[] objArr = FInZ8.f6rOkeW;
                V4v3QFHZ v4v3QFHZ = new V4v3QFHZ(2);
                v4v3QFHZ.f6rOkeW(mKA2OqNGg);
                v4v3QFHZ.f6rOkeW(viewStructure);
                while (v4v3QFHZ.pCMOplmOO()) {
                    Object AAWjF6fH = v4v3QFHZ.AAWjF6fH(v4v3QFHZ.whjgU - 1);
                    AAWjF6fH.getClass();
                    ViewStructure viewStructure2 = (ViewStructure) AAWjF6fH;
                    Object AAWjF6fH2 = v4v3QFHZ.AAWjF6fH(v4v3QFHZ.whjgU - 1);
                    AAWjF6fH2.getClass();
                    NKoo5yoFF nKoo5yoFF = (NKoo5yoFF) ((MKA2OqNGg) AAWjF6fH2).LyrUgTu();
                    int i2 = ((vu2EyTO) nKoo5yoFF.AAWjF6fH).QVd7WzeM;
                    for (int i3 = 0; i3 < i2; i3++) {
                        MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) nKoo5yoFF.get(i3);
                        if (!mKA2OqNGg2.VIhQS3 && mKA2OqNGg2.Nz1TwXGk() && mKA2OqNGg2.IexGxNR()) {
                            ve0l8Zy8R kYyJL6z = mKA2OqNGg2.kYyJL6z();
                            if (kYyJL6z != null) {
                                J0ipPBO j0ipPBO = kYyJL6z.ADIKda;
                                if (j0ipPBO.whjgU(cSlMYE7u.HFMOOd6dn) || j0ipPBO.whjgU(bY4lO.VqSO4Lt) || j0ipPBO.whjgU(bY4lO.qLct9R1Ik)) {
                                    ViewStructure newChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    Timeline_lEaEuxc.jFnKp(newChild, mKA2OqNGg2, autofillId, str, ucxdf);
                                    v4v3QFHZ.f6rOkeW(mKA2OqNGg2);
                                    v4v3QFHZ.f6rOkeW(newChild);
                                }
                            }
                            v4v3QFHZ.f6rOkeW(mKA2OqNGg2);
                            v4v3QFHZ.f6rOkeW(viewStructure2);
                        }
                    }
                }
            }
            PoseTrack_BwRocq bwRocq = this.HyZdy;
            if (bwRocq != null) {
                eAGTSyYYC eagtsyyyc = (eAGTSyYYC) bwRocq.AAWjF6fH;
                LinkedHashMap linkedHashMap = eagtsyyyc.f6rOkeW;
                LinkedHashMap linkedHashMap2 = eagtsyyyc.f6rOkeW;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int addChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int intValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        Analytics_hLre3N.K9OlLG();
                        return;
                    }
                    ViewStructure newChild2 = viewStructure.newChild(addChildCount);
                    newChild2.setAutofillId((AutofillId) bwRocq.ETXmI, intValue);
                    newChild2.setId(intValue, ((Graphics_x1Yof7A) bwRocq.ADIKda).getContext().getPackageName(), null, null);
                    newChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        PZeqD pZeqD;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (pZeqD = ((bV278Qg3) getPointerIconService()).f6rOkeW) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return pZeqD instanceof JLJstn ? PointerIcon.getSystemIcon(context, ((JLJstn) pZeqD).whjgU) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.AAWjF6fH) {
            bf7HG bf7hg = bf7HG.ADIKda;
            bf7HG bf7hg2 = i != 0 ? i != 1 ? null : bf7HG.AAWjF6fH : bf7hg;
            if (bf7hg2 != null) {
                bf7hg = bf7hg2;
            }
            setLayoutDirection(bf7hg);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        GLRender_qv0 qv0Var;
        if (Build.VERSION.SDK_INT < 31 || (qv0Var = this.Wfzx5PyIL) == null) {
            return;
        }
        blDKN semanticsOwner = getSemanticsOwner();
        URTwCe9Pt coroutineContext = getCoroutineContext();
        vu2EyTO vu2eyto = new vu2EyTO(new YUVYPLe[16]);
        EffectDef_GrA1D9F.wZgCypW(semanticsOwner.f6rOkeW(), 0, new d1Cy9SYVM(1, vu2eyto, vu2EyTO.class, "add", "add(Ljava/lang/Object;)Z", 8, 2));
        Arrays.sort(vu2eyto.ADIKda, 0, vu2eyto.QVd7WzeM, Timeline_vOY1MgJ.ETXmI(UI_dYqxin.YjE2wtb2, UI_dYqxin.wDcZsq));
        int i = vu2eyto.QVd7WzeM;
        YUVYPLe yUVYPLe = (YUVYPLe) (i == 0 ? null : vu2eyto.ADIKda[i - 1]);
        if (yUVYPLe == null) {
            return;
        }
        ulLZ5hwB ullz5hwb = yUVYPLe.ezDzCv6;
        Graphics_YhKCKO03 yhKCKO03 = new Graphics_YhKCKO03(yUVYPLe.f6rOkeW, ullz5hwb, EffectDef_VVuLd.whjgU(coroutineContext), qv0Var, this);
        S5IhT s5IhT = yUVYPLe.ul9uLJUM;
        G47j96X NypfFTf = Timeline_lEaEuxc.v1apS(s5IhT).NypfFTf(s5IhT, true);
        long ezDzCv6 = ullz5hwb.ezDzCv6();
        ScrollCaptureTarget K9OlLG = drwz0HZ.K9OlLG(this, PoseTrack_uoUWWh.yzolvGg(Timeline_vOY1MgJ.udFZ2CUi(NypfFTf)), new Point((int) (ezDzCv6 >> 32), (int) (ezDzCv6 & 4294967295L)), yhKCKO03);
        K9OlLG.setScrollBounds(PoseTrack_uoUWWh.yzolvGg(ullz5hwb));
        consumer.accept(K9OlLG);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        UI_GDNnJe gDNnJe = this.wG8XtF;
        gDNnJe.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (EffectDef_kpF3wsvz.efpUr(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            EffectDef_kpF3wsvz.IexGxNR(gDNnJe, longSparseArray);
        } else {
            gDNnJe.ADIKda.post(new Graphics_gSRIzyH7(gDNnJe, 0, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean Ads_z) {
        boolean rDKpR1;
        this.qLct9R1Ik.ezDzCv6.setValue(Boolean.valueOf(Ads_z));
        this.ofb4fG = true;
        super.onWindowFocusChanged(Ads_z);
        if (!Ads_z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (rDKpR1 = EffectDef_AzTh91e.rDKpR1())) {
            return;
        }
        setShowLayoutBounds(rDKpR1);
        yzolvGg(getRoot());
    }

    public final void qLct9R1Ik(float[] fArr) {
        efpUr();
        NpRM5k.HFMOOd6dn(fArr, this.vm8bbaTX);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.oi1me3gJ >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.oi1me3gJ & 4294967295L));
        float[] fArr2 = this.nRQYckxJL;
        NpRM5k.ul9uLJUM(fArr2);
        NpRM5k.pCMOplmOO(intBitsToFloat, intBitsToFloat2, fArr2);
        EffectDef_mkhcLAB.QsFrG(fArr, fArr2);
    }

    public final int rDKpR1(MotionEvent motionEvent) {
        Object obj;
        if (this.ofb4fG) {
            this.ofb4fG = false;
            int metaState = motionEvent.getMetaState();
            this.qLct9R1Ik.getClass();
            w0m0VLiog.f6rOkeW.setValue(new f1Emnb2(metaState));
        }
        LjrgW ljrgW = this.IexGxNR;
        WorkMgr_kKz4q f6rOkeW = ljrgW.f6rOkeW(motionEvent, this);
        UI_iu0 iu0Var = this.BeCsUfuE;
        if (f6rOkeW == null) {
            if (!iu0Var.ADIKda) {
                ((Zrgxi) ((WorkMgr_ODfsaj) iu0Var.ETXmI).AAWjF6fH).f6rOkeW();
                ((xfhvHLAM) iu0Var.QVd7WzeM).ezDzCv6();
            }
            return 0;
        }
        List list = (List) f6rOkeW.AAWjF6fH;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                obj = list.get(size);
                if (((xF2UsvG) obj).l844Z) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        obj = null;
        xF2UsvG xf2usvg = (xF2UsvG) obj;
        if (xf2usvg != null) {
            this.ADIKda = xf2usvg.ul9uLJUM;
        }
        int ul9uLJUM = iu0Var.ul9uLJUM(f6rOkeW, this, K9OlLG(motionEvent));
        f6rOkeW.QVd7WzeM = null;
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (ul9uLJUM & 1) != 0) {
            return ul9uLJUM;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        ljrgW.ezDzCv6.delete(pointerId);
        ljrgW.whjgU.delete(pointerId);
        return ul9uLJUM;
    }

    public final void rGxYDgGQl(boolean Ads_z) {
        mjD3o mjd3o;
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        if (lpdh0cpee.whjgU.LjzdkTaiR() || ((vu2EyTO) lpdh0cpee.l844Z.AAWjF6fH).QVd7WzeM != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (Ads_z) {
                try {
                    mjd3o = this.vw9q9qHLp;
                } finally {
                    Trace.endSection();
                }
            } else {
                mjd3o = null;
            }
            if (lpdh0cpee.AAWjF6fH(mjd3o)) {
                requestLayout();
            }
            lpdh0cpee.f6rOkeW(false);
            if (this.Nz1TwXGk) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.Nz1TwXGk = false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (isFocused()) {
            return true;
        }
        if (((PoseTrack_tDRM0D) getFocusOwner()).ezDzCv6.MknLd6D().f6rOkeW()) {
            return super.requestFocus(i, rect);
        }
        dckJoht tGbU5au = EffectDef_Vc02bE4.tGbU5au(i);
        int i2 = tGbU5au != null ? tGbU5au.f6rOkeW : 7;
        return EffectDef_kpF3wsvz.efpUr(((PoseTrack_tDRM0D) getFocusOwner()).UgSSdblux(i2, rect != null ? PoseTrack_uoUWWh.K9OlLG(rect) : null, new UI_jHGTk(i2, 0)), Boolean.TRUE);
    }

    public final long rj2oTU(long j) {
        efpUr();
        long whjgU = NpRM5k.whjgU(j, this.vm8bbaTX);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.oi1me3gJ >> 32)) + Float.intBitsToFloat((int) (whjgU >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.oi1me3gJ & 4294967295L)) + Float.intBitsToFloat((int) (whjgU & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.efpUr.pCMOplmOO = j;
    }

    public final void setConfigurationChangeObserver(dLG4I dlg4i) {
        this.jFnKp = dlg4i;
    }

    public final void setContentCaptureManager$ui_release(UI_GDNnJe gDNnJe) {
        this.wG8XtF = gDNnJe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void setCoroutineContext(URTwCe9Pt uRTwCe9Pt) {
        this.K9OlLG = uRTwCe9Pt;
        WPeoRG wPeoRG = (WPeoRG) getRoot().HyZdy.wZgCypW;
        if (wPeoRG instanceof PoseTrack_QktTpJUK) {
            ((PoseTrack_QktTpJUK) wPeoRG).MknLd6D();
        }
        if (!wPeoRG.ADIKda.v1apS) {
            C7CkTP.whjgU("visitSubtreeIf called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG2 = wPeoRG.ADIKda;
        WPeoRG wPeoRG3 = wPeoRG2.LyrUgTu;
        if (wPeoRG3 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG2);
        } else {
            vu2eyto.ezDzCv6(wPeoRG3);
        }
        while (true) {
            int i = vu2eyto.QVd7WzeM;
            if (i == 0) {
                return;
            }
            WPeoRG wPeoRG4 = (WPeoRG) vu2eyto.yzolvGg(i - 1);
            if ((wPeoRG4.ETXmI & 16) != 0) {
                for (WPeoRG wPeoRG5 = wPeoRG4; wPeoRG5 != null; wPeoRG5 = wPeoRG5.LyrUgTu) {
                    if ((wPeoRG5.QVd7WzeM & 16) != 0) {
                        QHaOL qHaOL = wPeoRG5;
                        ?? r4 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof S75vzb) {
                                S75vzb s75vzb = (S75vzb) qHaOL;
                                if (s75vzb instanceof PoseTrack_QktTpJUK) {
                                    ((PoseTrack_QktTpJUK) s75vzb).MknLd6D();
                                }
                            } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG6 = qHaOL.kYyJL6z;
                                int i2 = 0;
                                qHaOL = qHaOL;
                                r4 = r4;
                                while (wPeoRG6 != null) {
                                    if ((wPeoRG6.QVd7WzeM & 16) != 0) {
                                        i2++;
                                        r4 = r4;
                                        if (i2 == 1) {
                                            qHaOL = wPeoRG6;
                                        } else {
                                            if (r4 == 0) {
                                                r4 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                r4.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            r4.ezDzCv6(wPeoRG6);
                                        }
                                    }
                                    wPeoRG6 = wPeoRG6.LyrUgTu;
                                    qHaOL = qHaOL;
                                    r4 = r4;
                                }
                                if (i2 == 1) {
                                }
                            }
                            qHaOL = EffectDef_ts0.j8bBm6Bc(r4);
                        }
                    }
                }
            }
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG4);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.CaRhJh1 = j;
    }

    public final void setOnViewTreeOwnersAvailable(dLG4I dlg4i) {
        JduPnt viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            dlg4i.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.WfEYtijf = dlg4i;
    }

    public void setShowLayoutBounds(boolean Ads_z) {
        this.w1oFEcp8 = Ads_z;
    }

    public void setUncaughtExceptionHandler(tS2M8 ts2m8) {
        this.A05T2PMh.getClass();
    }

    public final void setUncaughtExceptionHandler$ui_release(tS2M8 ts2m8) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void u7AVZt5(MKA2OqNGg mKA2OqNGg, boolean Ads_z, boolean z2) {
        NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz;
        bWIIBM bwiibm = bWIIBM.ETXmI;
        lPdh0CpeE lpdh0cpee = this.A05T2PMh;
        if (!Ads_z) {
            lpdh0cpee.getClass();
            int ordinal = nLYXu.ul9uLJUM.ordinal();
            if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                return;
            }
            if (ordinal != 4) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
            boolean z3 = O6GpiiET == null || O6GpiiET.IexGxNR();
            if (!z2) {
                if (mKA2OqNGg.VqSO4Lt()) {
                    return;
                }
                if (mKA2OqNGg.K9OlLG() && mKA2OqNGg.IexGxNR() == z3 && mKA2OqNGg.IexGxNR() == nLYXu.K9OlLG.wG8XtF) {
                    return;
                }
            }
            lw26t lw26tVar = nLYXu.K9OlLG;
            lw26tVar.wDcZsq = true;
            lw26tVar.JDp16 = true;
            if (!mKA2OqNGg.VIhQS3 && lw26tVar.wG8XtF && z3) {
                if ((O6GpiiET == null || !O6GpiiET.K9OlLG()) && (O6GpiiET == null || !O6GpiiET.VqSO4Lt())) {
                    lpdh0cpee.whjgU.whjgU(mKA2OqNGg, bwiibm);
                }
                if (lpdh0cpee.ul9uLJUM) {
                    return;
                }
                wDcZsq(null);
                return;
            }
            return;
        }
        GLRender_lv1 lv1Var = lpdh0cpee.whjgU;
        int ordinal2 = nLYXu.ul9uLJUM.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                return;
            }
            if (ordinal2 != 2) {
                if (ordinal2 == 3) {
                    return;
                }
                if (ordinal2 != 4) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
            }
        }
        if ((nLYXu.l844Z || nLYXu.UgSSdblux) && !z2) {
            return;
        }
        nLYXu.UgSSdblux = true;
        nLYXu.HFMOOd6dn = true;
        lw26t lw26tVar2 = nLYXu.K9OlLG;
        lw26tVar2.wDcZsq = true;
        lw26tVar2.JDp16 = true;
        if (mKA2OqNGg.VIhQS3) {
            return;
        }
        MKA2OqNGg O6GpiiET2 = mKA2OqNGg.O6GpiiET();
        if (EffectDef_kpF3wsvz.efpUr(mKA2OqNGg.BeCsUfuE(), Boolean.TRUE) && ((O6GpiiET2 == null || !O6GpiiET2.DeqBrqJkz.l844Z) && (O6GpiiET2 == null || !O6GpiiET2.DeqBrqJkz.UgSSdblux))) {
            lv1Var.whjgU(mKA2OqNGg, bWIIBM.AAWjF6fH);
        } else if (mKA2OqNGg.IexGxNR() && ((O6GpiiET2 == null || !O6GpiiET2.K9OlLG()) && (O6GpiiET2 == null || !O6GpiiET2.VqSO4Lt()))) {
            lv1Var.whjgU(mKA2OqNGg, bwiibm);
        }
        if (lpdh0cpee.ul9uLJUM) {
            return;
        }
        wDcZsq(null);
    }

    @Override // defpackage.bJTeW
    public final void ul9uLJUM(fQrfCTWK fqrfctwk) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(EffectDef_AzTh91e.rDKpR1());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a8, code lost:
    
        r4.QVd7WzeM(0, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v1apS() {
        V4v3QFHZ v4v3QFHZ;
        Object[] objArr;
        if (this.nxY6Wnl) {
            PoseTrack_wEPXO wepxo = getSnapshotObserver().f6rOkeW;
            synchronized (wepxo.HFMOOd6dn) {
                try {
                    vu2EyTO vu2eyto = wepxo.UgSSdblux;
                    int i = vu2eyto.QVd7WzeM;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = vu2eyto.ADIKda;
                        if (i2 >= i) {
                            break;
                        }
                        rKDzJOU rkdzjou = (rKDzJOU) objArr[i2];
                        rkdzjou.l844Z();
                        if (!rkdzjou.UgSSdblux.AAWjF6fH()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = vu2eyto.ADIKda;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    vu2eyto.QVd7WzeM = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.nxY6Wnl = false;
        }
        Graphics_h389aFrbM h389afrbm = this.UhKhm3qDn;
        if (h389afrbm != null) {
            pCMOplmOO(h389afrbm);
        }
        c9yJgA c9yjga = this.DeqBrqJkz;
        if (c9yjga != null) {
            eQ19LYR eq19lyr = c9yjga.pCMOplmOO;
            if (eq19lyr.ul9uLJUM == 0 && c9yjga.ADIKda) {
                ((AutofillManager) c9yjga.f6rOkeW.AAWjF6fH).commit();
                c9yjga.ADIKda = false;
            }
            if (eq19lyr.ul9uLJUM != 0) {
                c9yjga.ADIKda = true;
            }
        }
        loop1: while (this.Kw4VCW3.pCMOplmOO() && this.Kw4VCW3.l844Z(0) != null) {
            int i5 = this.Kw4VCW3.whjgU;
            int i6 = 0;
            while (true) {
                V4v3QFHZ v4v3QFHZ2 = this.Kw4VCW3;
                if (i6 < i5) {
                    OeH2scV0n oeH2scV0n = (OeH2scV0n) v4v3QFHZ2.l844Z(i6);
                    v4v3QFHZ = this.Kw4VCW3;
                    if (i6 < 0 || i6 >= v4v3QFHZ.whjgU) {
                        break loop1;
                    }
                    Object[] objArr3 = v4v3QFHZ.f6rOkeW;
                    Object obj = objArr3[i6];
                    objArr3[i6] = null;
                    if (oeH2scV0n != null) {
                        oeH2scV0n.f6rOkeW();
                    }
                    i6++;
                }
            }
            v4v3QFHZ.yzolvGg(i6);
            throw null;
        }
    }

    public final void wDcZsq(MKA2OqNGg mKA2OqNGg) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (mKA2OqNGg != null) {
            while (mKA2OqNGg != null && mKA2OqNGg.qLct9R1Ik() == RnlZs.ADIKda) {
                if (!this.ABtCvv) {
                    MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
                    if (O6GpiiET == null) {
                        break;
                    }
                    long j = ((EK2o2) O6GpiiET.HyZdy.ETXmI).ETXmI;
                    if (uj7tU9.UgSSdblux(j) && uj7tU9.l844Z(j)) {
                        break;
                    }
                }
                mKA2OqNGg = mKA2OqNGg.O6GpiiET();
            }
            if (mKA2OqNGg == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final void wG8XtF(MotionEvent motionEvent) {
        this.CaRhJh1 = AnimationUtils.currentAnimationTimeMillis();
        UI_EQaDQVJj4 eQaDQVJj4 = this.OOSfM96gc;
        float[] fArr = this.vm8bbaTX;
        eQaDQVJj4.pCMOplmOO(this, fArr);
        EffectDef_q6Jrxn.u7AVZt5(fArr, this.QsFrG);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long whjgU = NpRM5k.whjgU((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (whjgU >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (whjgU & 4294967295L));
        this.oi1me3gJ = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public XbjdZCYsk getAccessibilityManager() {
        return this.YjE2wtb2;
    }

    public lxCMWw getClipboard() {
        return this.udFZ2CUi;
    }

    /* renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public PoseTrack_K6gFHH5XA m314getClipboardManager() {
        return this.vnhhF08tq;
    }

    public PoseTrack_nywyC getDragAndDropManager() {
        return this.VqSO4Lt;
    }

    /* renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public Gd97N m316getLayoutNodes() {
        return this.LjzdkTaiR;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i;
        generateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
