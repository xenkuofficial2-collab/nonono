package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.auth.AccountPolicyManager;
import com.alluka.keyflawx.auth.AuthConfig;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.Ads_io.BufferedReader;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public final class Graphics_YRGtOdXc {
    public static volatile Bitmap CGCJaHsiIM;
    public static WeakReference GKq38MfC;
    public static volatile boolean GNJJJSAf;
    public static UI_fAumtwso UHRdfFZU;
    public static String c3kDDFvK3;
    public static volatile boolean gF9zmS4;
    public static jP69QKq sJLpDVHI;
    public static final Graphics_YRGtOdXc VjuiSz15 = new Graphics_YRGtOdXc();
    public static final int[] IIZXRTC = {-1, -15658735, -10742, -47814, -14829228, -16087809};

    public static final View CGCJaHsiIM(Context context, DisplayMetrics displayMetrics, int i, int i2) {
        View view = new View(context);
        view.setBackgroundColor(-14539735);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Math.max(1, KeyflawUiKit.UHRdfFZU(displayMetrics, 1)));
        layoutParams.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, i);
        layoutParams.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, i2);
        view.setLayoutParams(layoutParams);
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void GKq38MfC(View view, boolean Ads_z) {
        ViewParent parent = view.getParent();
        while (parent != 0) {
            parent.requestDisallowInterceptTouchEvent(Ads_z);
            parent = parent instanceof View ? ((View) parent).getParent() : 0;
        }
    }

    public static final int GNJJJSAf(int i, int i2, float f) {
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(1.0f, f));
        int i3 = (i >>> 16) & 255;
        int i4 = (i >>> 8) & 255;
        return SpeIa36AK.DPcYq08IPM((((i2 & 255) - r7) * max) + (i & 255)) | (SpeIa36AK.DPcYq08IPM(((((i2 >>> 16) & 255) - i3) * max) + i3) << 16) | (SpeIa36AK.DPcYq08IPM(((((i2 >>> 24) & 255) - 255) * max) + 255) << 24) | (SpeIa36AK.DPcYq08IPM(((((i2 >>> 8) & 255) - i4) * max) + i4) << 8);
    }

    public static TextView IIZXRTC(Context context, String str, float f, int i, boolean Ads_z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, f);
        textView.setTextColor(i);
        textView.setTypeface(Typeface.SANS_SERIF, Ads_z ? 1 : 0);
        textView.setSingleLine(true);
        return textView;
    }

    public static void PQeTSVc() {
        UI_fAumtwso faumtwso = UHRdfFZU;
        if (faumtwso != null) {
            ViewParent parent = faumtwso.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(faumtwso);
            }
            UHRdfFZU = null;
        }
        GKq38MfC = null;
        c3kDDFvK3 = null;
    }

    public static final void TmbWSdE(LinearLayout linearLayout, String str, long j, boolean Ads_z) {
        if (linearLayout instanceof UI_F1y8PiV) {
            UI_F1y8PiV f1y8PiV = (UI_F1y8PiV) linearLayout;
            f1y8PiV.CGCJaHsiIM = str;
            f1y8PiV.gF9zmS4 = j;
            f1y8PiV.VjuiSz15 = Ads_z;
            f1y8PiV.GNJJJSAf();
        }
    }

    public static final String UHRdfFZU(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        try {
            String iAaOLnv = SpeIa36AK.iAaOLnv(bufferedReader);
            bufferedReader.close();
            return iAaOLnv;
        } finally {
        }
    }

    public static final String VjuiSz15() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date());
    }

    public static void be1UVu8(Activity activity, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            activity.startActivity(intent);
        } catch (Exception e) {
            Log.e("KeyflawGateManager", "Failed to open external URL: ".concat(str), e);
            Toast.makeText(activity, "Unable to open link", 0).show();
        }
    }

    public static final void c3kDDFvK3(Activity activity, lavxrMEB lavxrmeb) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.runOnUiThread(new Net_hVmNpvfJju(1, activity, lavxrmeb));
    }

    public static final void gF9zmS4(Context context, String str, int i, EjG2QWvA ejG2QWvA) {
        Context context2;
        Context context3 = context;
        while (true) {
            if (!(context3 instanceof ContextWrapper)) {
                context2 = null;
                break;
            } else {
                if (context3 instanceof Activity) {
                    context2 = (Activity) context3;
                    break;
                }
                context3 = ((ContextWrapper) context3).getBaseContext();
            }
        }
        if (context2 == null) {
            context2 = context;
        }
        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
        Dialog dialog = new Dialog(context2, R.style.Theme.Translucent.NoTitleBar);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(1929379840));
            window.addFlags(2);
            window.setDimAmount(0.55f);
        }
        FrameLayout frameLayout = new FrameLayout(context2);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setOnClickListener(new UI_J2BdU9Gt(dialog, 9));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(1);
        float f = 16;
        float f2 = 14;
        linearLayout.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f), KeyflawUiKit.UHRdfFZU(displayMetrics, f2), KeyflawUiKit.UHRdfFZU(displayMetrics, f), KeyflawUiKit.UHRdfFZU(displayMetrics, 20));
        linearLayout.setBackground(KeyflawUiKit.PQeTSVc(displayMetrics, -15987700, -14013910, 16.0f));
        linearLayout.setClickable(true);
        float[] fArr = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
        Color.colorToHSV(i | (-16777216), fArr);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(IIZXRTC(context2, "Pilih Warna ".concat(str), 14.0f, -855310, true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView IIZXRTC2 = IIZXRTC(context2, String.format(Locale.US, "#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i & 16777215)}, 1)), 12.0f, -1, true);
        float f3 = 10;
        float f4 = 4;
        IIZXRTC2.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f3), KeyflawUiKit.UHRdfFZU(displayMetrics, f4), KeyflawUiKit.UHRdfFZU(displayMetrics, f3), KeyflawUiKit.UHRdfFZU(displayMetrics, f4));
        IIZXRTC2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 8.0f, 1.0f));
        linearLayout2.addView(IIZXRTC2);
        linearLayout.addView(linearLayout2);
        Graphics_iwfGLKF iwfglkf = new Graphics_iwfGLKF(context2, fArr);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 150));
        float f5 = 12;
        layoutParams.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f5);
        layoutParams.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f3);
        linearLayout.addView(iwfglkf, layoutParams);
        Graphics_F2sCPgf5 f2sCPgf5 = new Graphics_F2sCPgf5(context2, fArr);
        float f6 = 26;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, f6));
        layoutParams2.bottomMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f5);
        linearLayout.addView(f2sCPgf5, layoutParams2);
        UI_XdI7oYmM xdI7oYmM = new UI_XdI7oYmM(fArr, IIZXRTC2, ejG2QWvA, 2);
        iwfglkf.CGCJaHsiIM = xdI7oYmM;
        f2sCPgf5.gF9zmS4 = new Net_hVmNpvfJju(4, iwfglkf, xdI7oYmM);
        int i2 = 8;
        int[] iArr = {-16777216, -1, -18751, -16087809, -47814, -24822, -13577896, -4236558};
        LinearLayout linearLayout3 = new LinearLayout(context2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = iArr[i3];
            Graphics_iwfGLKF iwfglkf2 = iwfglkf;
            View view = new View(context2);
            Graphics_F2sCPgf5 f2sCPgf52 = f2sCPgf5;
            GradientDrawable gradientDrawable = new GradientDrawable();
            UI_XdI7oYmM xdI7oYmM2 = xdI7oYmM;
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(i4);
            float[] fArr2 = fArr;
            gradientDrawable.setStroke(KeyflawUiKit.UHRdfFZU(displayMetrics, 1), Color.argb(120, 255, 255, 255));
            view.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, f6), KeyflawUiKit.UHRdfFZU(displayMetrics, f6));
            i2 = 8;
            if (i3 < 7) {
                layoutParams3.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 8);
            }
            view.setOnClickListener(new UI_VIhdLyX(i4, fArr2, iwfglkf2, f2sCPgf52, xdI7oYmM2, 1));
            linearLayout3.addView(view, layoutParams3);
            i3++;
            fArr = fArr2;
            iwfglkf = iwfglkf2;
            f2sCPgf5 = f2sCPgf52;
            xdI7oYmM = xdI7oYmM2;
        }
        linearLayout.addView(linearLayout3);
        TextView IIZXRTC3 = IIZXRTC(context2, "Selesai", 13.0f, KeyflawUiKit.UHRdfFZU, true);
        IIZXRTC3.setGravity(17);
        IIZXRTC3.setPadding(0, KeyflawUiKit.UHRdfFZU(displayMetrics, f3), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f3));
        IIZXRTC3.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, KeyflawUiKit.VjuiSz15, 0, 8.0f, TimelineKeyframeEngine.ezDzCv6));
        IIZXRTC3.setOnClickListener(new UI_J2BdU9Gt(dialog, 10));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f2);
        linearLayout.addView(IIZXRTC3, layoutParams4);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2, 80));
        dialog.setContentView(frameLayout);
        dialog.show();
    }

    public static String hwGIq43(lavxrMEB lavxrmeb) {
        String str;
        String obj = DtCPkAhvHS.YlnM712G(SpeIa36AK.w0KhwPmH4()).toString();
        String obj2 = (lavxrmeb == null || (str = lavxrmeb.iAaOLnv) == null) ? null : DtCPkAhvHS.YlnM712G(str).toString();
        if (obj2 == null) {
            obj2 = "";
        }
        return (obj2.length() <= 0 || !DtCPkAhvHS.G6qHT2S(DtCPkAhvHS.wZxlcMa(obj2, '/'), DtCPkAhvHS.wZxlcMa(obj, '/'))) ? obj : obj2;
    }

    public static void sJLpDVHI(MainActivity mainActivity) {
        nxVuPiezEV nxvupiezev;
        UI_dHa60aAs dha60aas;
        PoseTrack_sBdI1DoRUZ.GKq38MfC(mainActivity);
        PoseTrack_sBdI1DoRUZ.GKq38MfC = 1328709193;
        mainActivity.getApplicationContext();
        UI_mkTB6dO.GKq38MfC(mainActivity);
        UI_dHa60aAs dha60aas2 = UI_dHa60aAs.CGCJaHsiIM;
        if (dha60aas2 == null) {
            synchronized (UI_dHa60aAs.class) {
                dha60aas = UI_dHa60aAs.CGCJaHsiIM;
                if (dha60aas == null) {
                    dha60aas = new UI_dHa60aAs(mainActivity);
                    UI_dHa60aAs.CGCJaHsiIM = dha60aas;
                }
            }
            dha60aas2 = dha60aas;
        }
        dha60aas2.GNJJJSAf("app_open");
        try {
            Object obj = Analytics_oLIwVYaIB6.VjuiSz15;
            Method method = Analytics_oLIwVYaIB6.CGCJaHsiIM;
            if (obj != null && method != null) {
                method.invoke(obj, "app_version", AuthConfig.APP_VERSION);
            }
        } catch (Throwable unused) {
        }
        try {
            Object obj2 = Analytics_oLIwVYaIB6.VjuiSz15;
            Method method2 = Analytics_oLIwVYaIB6.GNJJJSAf;
            if (obj2 != null && method2 != null) {
                method2.invoke(obj2, "app_build", 45L);
            }
        } catch (Throwable unused2) {
        }
        AccountPolicyManager.onActivityCreate(mainActivity);
        nxVuPiezEV nxvupiezev2 = nxVuPiezEV.be1UVu8;
        if (nxvupiezev2 == null) {
            synchronized (nxVuPiezEV.class) {
                nxvupiezev = nxVuPiezEV.be1UVu8;
                if (nxvupiezev == null) {
                    nxvupiezev = new nxVuPiezEV(mainActivity);
                    nxVuPiezEV.be1UVu8 = nxvupiezev;
                }
            }
            nxvupiezev2 = nxvupiezev;
        }
        c3kDDFvK3(mainActivity, nxvupiezev2.sJLpDVHI);
        nxvupiezev2.UHRdfFZU.execute(new Net_hVmNpvfJju(5, nxvupiezev2, new nbQfuPv(mainActivity, 1)));
        jP69QKq jp69qkq = sJLpDVHI;
        if (jp69qkq != null) {
            synchronized (nxvupiezev2) {
                nxvupiezev2.c3kDDFvK3.remove(jp69qkq);
            }
        }
        jP69QKq jp69qkq2 = new jP69QKq(new WeakReference(mainActivity));
        sJLpDVHI = jp69qkq2;
        synchronized (nxvupiezev2) {
            if (!nxvupiezev2.c3kDDFvK3.contains(jp69qkq2)) {
                nxvupiezev2.c3kDDFvK3.add(jp69qkq2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w0KhwPmH4(final Activity activity, final lavxrMEB lavxrmeb, int i) {
        Bitmap bitmap;
        String str;
        String str2;
        ViewGroup viewGroup;
        UI_fAumtwso faumtwso;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        int i2;
        ViewGroup viewGroup2;
        float f3;
        float f4;
        ViewGroup viewGroup3;
        int i3;
        BitmapFactory.Options options;
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        ViewGroup viewGroup4 = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup4 == null) {
            return;
        }
        boolean Ads_z = i == 1;
        boolean z2 = i == 1;
        StringBuilder sb = new StringBuilder();
        sb.append(z2 ? "M|" : "U|");
        sb.append(lavxrmeb.TmbWSdE);
        sb.append('|');
        sb.append(lavxrmeb.w0KhwPmH4);
        sb.append('|');
        sb.append(lavxrmeb.IIZXRTC);
        sb.append('|');
        sb.append(lavxrmeb.sJLpDVHI);
        sb.append('|');
        sb.append(lavxrmeb.rebHBOT7M);
        sb.append('|');
        sb.append(z2 ? lavxrmeb.hwGIq43 : lavxrmeb.KFWzVXZUa);
        sb.append('|');
        sb.append(z2 ? lavxrmeb.be1UVu8 : "");
        sb.append('|');
        sb.append(hwGIq43(lavxrmeb));
        sb.append('|');
        sb.append(hwGIq43(lavxrmeb));
        sb.append('|');
        Iterator it = lavxrmeb.GNJJJSAf.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(';');
        }
        String sb2 = sb.toString();
        WeakReference weakReference = GKq38MfC;
        Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
        UI_fAumtwso faumtwso2 = UHRdfFZU;
        if (faumtwso2 != null && activity2 == activity && faumtwso2.getParent() == viewGroup4 && SpeIa36AK.GNJJJSAf(sb2, c3kDDFvK3)) {
            faumtwso2.bringToFront();
            faumtwso2.requestFocus();
            return;
        }
        PQeTSVc();
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        UI_fAumtwso faumtwso3 = new UI_fAumtwso(activity);
        faumtwso3.setBackgroundColor(-16448251);
        faumtwso3.setClickable(true);
        faumtwso3.setFocusable(true);
        faumtwso3.setFocusableInTouchMode(true);
        faumtwso3.setElevation(999.0f);
        faumtwso3.setOnTouchListener(new UI_lo3AJHe());
        faumtwso3.setOnKeyListener(new View.OnKeyListener() { // from class: qPyROkrqe
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                if (i4 != 4) {
                    return false;
                }
                if (keyEvent != null && keyEvent.getAction() == 1) {
                    activity.finishAffinity();
                }
                return true;
            }
        });
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        scrollView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        ViewGroup frameLayout = new FrameLayout(activity);
        int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 20.0f);
        int UHRdfFZU3 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 28.0f);
        frameLayout.setPadding(UHRdfFZU2, UHRdfFZU3, UHRdfFZU2, UHRdfFZU3);
        int min = Math.min(KeyflawUiKit.UHRdfFZU(displayMetrics2, 412.0f), displayMetrics2.widthPixels - KeyflawUiKit.UHRdfFZU(displayMetrics2, 40.0f));
        int i4 = min < KeyflawUiKit.UHRdfFZU(displayMetrics2, 260.0f) ? -1 : min;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, -15987700, Color.parseColor("#242424"), 20.0f, 1.0f));
        int UHRdfFZU4 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 22.0f);
        linearLayout.setPadding(UHRdfFZU4, UHRdfFZU4, UHRdfFZU4, UHRdfFZU4);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        int UHRdfFZU5 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 44.0f);
        int i5 = Ads_z ? -14082806 : KeyflawUiKit.gF9zmS4;
        int parseColor = Ads_z ? Color.parseColor("#5C4115") : ThemeColorManager.iAaOLnv();
        int i6 = Ads_z ? -24576 : KeyflawUiKit.CGCJaHsiIM;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        boolean z3 = Ads_z;
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(UHRdfFZU5, UHRdfFZU5));
        frameLayout2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, i5, parseColor, 13.0f, 1.0f));
        if (i == 2) {
            Graphics_YRGtOdXc yRGtOdXc = VjuiSz15;
            bitmap = CGCJaHsiIM;
            if (bitmap == null || bitmap.isRecycled()) {
                if (!gF9zmS4) {
                    synchronized (yRGtOdXc) {
                        bitmap = CGCJaHsiIM;
                        if (bitmap == null || bitmap.isRecycled()) {
                            if (!gF9zmS4) {
                                gF9zmS4 = true;
                                try {
                                    InputStream open = activity.getAssets().open("keyflaw_idle_mascot.png");
                                    try {
                                        options = new BitmapFactory.Options();
                                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    try {
                                        bitmap = BitmapFactory.decodeStream(open, null, options);
                                        if (bitmap != null) {
                                            CGCJaHsiIM = bitmap;
                                        } else {
                                            bitmap = null;
                                        }
                                        SpeIa36AK.c3kDDFvK3(open, null);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Throwable th3 = th;
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            SpeIa36AK.c3kDDFvK3(open, th3);
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable unused) {
                                    bitmap = null;
                                }
                            }
                        }
                    }
                }
            }
            if (bitmap == null) {
                int UHRdfFZU6 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 1.5f);
                Graphics_lv8E6nU9V lv8e6nu9v = new Graphics_lv8E6nU9V(activity, bitmap, TypedValue.applyDimension(1, 11.5f, displayMetrics2));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(UHRdfFZU6, UHRdfFZU6, UHRdfFZU6, UHRdfFZU6);
                frameLayout2.addView(lv8e6nu9v, layoutParams);
            } else {
                int UHRdfFZU7 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 22.0f);
                frameLayout2.addView(new Graphics_UK5dA3AwRh(activity, i, i6), new FrameLayout.LayoutParams(UHRdfFZU7, UHRdfFZU7, 17));
            }
            linearLayout2.addView(frameLayout2);
            LinearLayout linearLayout3 = new LinearLayout(activity);
            linearLayout3.setOrientation(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 13.0f);
            linearLayout3.setLayoutParams(layoutParams2);
            TextView textView = new TextView(activity);
            textView.setText("ALLUKA · KEYFLAWX");
            textView.setTextColor(KeyflawUiKit.CGCJaHsiIM);
            textView.setTextSize(2, 10.5f);
            Typeface typeface = Typeface.SANS_SERIF;
            textView.setTypeface(typeface, 1);
            textView.setLetterSpacing(0.1f);
            linearLayout3.addView(textView);
            if (!z3) {
                str = "System Notice";
            } else if (lavxrmeb.rebHBOT7M.length() > 0) {
                str = "App Update · " + lavxrmeb.rebHBOT7M;
            } else {
                str = "App Update";
            }
            TextView textView2 = new TextView(activity);
            textView2.setText(str);
            textView2.setTextColor(-7303024);
            textView2.setTextSize(2, 11.5f);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 2.0f);
            linearLayout3.addView(textView2, layoutParams3);
            linearLayout2.addView(linearLayout3);
            TextView textView3 = new TextView(activity);
            textView3.setText(!z3 ? "NOTICE" : "REQUIRED");
            KeyflawUiKit.IIZXRTC(textView3, displayMetrics2, z3 ? -14082806 : KeyflawUiKit.gF9zmS4, z3 ? -24576 : KeyflawUiKit.CGCJaHsiIM);
            linearLayout2.addView(textView3);
            linearLayout.addView(linearLayout2);
            if (z3) {
                str2 = lavxrmeb.KFWzVXZUa;
                if (str2.length() == 0) {
                    str2 = "Required Update Available";
                }
            } else {
                str2 = lavxrmeb.hwGIq43;
                if (str2.length() == 0) {
                    str2 = "Temporarily Unavailable";
                }
            }
            TextView textView4 = new TextView(activity);
            textView4.setText(str2);
            textView4.setTextColor(-1);
            textView4.setTextSize(2, 19.5f);
            textView4.setTypeface(typeface, 1);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 18.0f);
            linearLayout.addView(textView4, layoutParams4);
            if (z3) {
                String str3 = lavxrmeb.be1UVu8;
                if (str3.length() == 0) {
                    str3 = "KeyflawX Net_is currently under maintenance. Please try again later.";
                }
                TextView textView5 = new TextView(activity);
                textView5.setText(str3);
                textView5.setTextColor(Color.parseColor("#A3A8B5"));
                textView5.setTextSize(2, 13.5f);
                textView5.setLineSpacing(TypedValue.applyDimension(1, 3.5f, displayMetrics2), 1.0f);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams5.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 7.0f);
                linearLayout.addView(textView5, layoutParams5);
            }
            if (!z3) {
                LinearLayout linearLayout4 = new LinearLayout(activity);
                linearLayout4.setOrientation(0);
                linearLayout4.setGravity(16);
                linearLayout4.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, -15461356, Color.parseColor("#242424"), 12.0f, 1.0f));
                linearLayout4.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics2, 13.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 10.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 13.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 10.0f));
                String str4 = lavxrmeb.IIZXRTC;
                if (str4.length() == 0) {
                    str4 = lavxrmeb.TmbWSdE;
                }
                int i7 = lavxrmeb.sJLpDVHI;
                if (i7 <= 0) {
                    i7 = lavxrmeb.w0KhwPmH4;
                }
                TextView textView6 = new TextView(activity);
                textView6.setText("v1.7.1 (45)");
                textView6.setTextColor(-7303024);
                textView6.setTextSize(2, 12.5f);
                Typeface typeface2 = Typeface.MONOSPACE;
                textView6.setTypeface(typeface2, 0);
                linearLayout4.addView(textView6);
                TextView textView7 = new TextView(activity);
                textView7.setText("  →  ");
                textView7.setTextColor(-9276814);
                textView7.setTextSize(2, 12.5f);
                linearLayout4.addView(textView7);
                TextView textView8 = new TextView(activity);
                textView8.setText(i7 > 0 ? "v" + str4 + " (" + i7 + ')' : "v" + str4);
                textView8.setTextColor(-1);
                textView8.setTextSize(2, 12.5f);
                textView8.setTypeface(typeface2, 1);
                linearLayout4.addView(textView8, new LinearLayout.LayoutParams(0, -2, 1.0f));
                TextView textView9 = new TextView(activity);
                textView9.setText("NEW");
                KeyflawUiKit.IIZXRTC(textView9, displayMetrics2, KeyflawUiKit.gF9zmS4, KeyflawUiKit.CGCJaHsiIM);
                linearLayout4.addView(textView9);
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams6.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 14.0f);
                linearLayout.addView(linearLayout4, layoutParams6);
                List list = lavxrmeb.GNJJJSAf;
                if (!list.isEmpty()) {
                    LinearLayout linearLayout5 = new LinearLayout(activity);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics2, -16250872, Color.parseColor("#1E1E1E"), 12.0f, 1.0f));
                    linearLayout5.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics2, 14.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 14.0f), KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f));
                    TextView textView10 = new TextView(activity);
                    textView10.setText("WHAT'S NEW");
                    textView10.setTextColor(-7303024);
                    textView10.setTextSize(2, 10.5f);
                    textView10.setTypeface(typeface, 1);
                    textView10.setLetterSpacing(0.08f);
                    linearLayout5.addView(textView10);
                    UI_DY4MNDDiX dY4MNDDiX = new UI_DY4MNDDiX(activity, KeyflawUiKit.UHRdfFZU(displayMetrics2, 176.0f), 0);
                    dY4MNDDiX.setVerticalScrollBarEnabled(true);
                    dY4MNDDiX.setOverScrollMode(1);
                    LinearLayout linearLayout6 = new LinearLayout(activity);
                    linearLayout6.setOrientation(1);
                    int Ads_i8 = 0;
                    for (Object obj : list) {
                        int UI_i9 = Ads_i8 + 1;
                        if (Ads_i8 < 0) {
                            throw new ArithmeticException("Index overflow has happened.");
                        }
                        String str5 = (String) obj;
                        LinearLayout linearLayout7 = new LinearLayout(activity);
                        int i10 = Ads_i8;
                        linearLayout7.setOrientation(0);
                        linearLayout7.setGravity(48);
                        if (i10 > 0) {
                            viewGroup3 = viewGroup4;
                            i3 = UI_i9;
                            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams7.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 7.0f);
                            linearLayout7.setLayoutParams(layoutParams7);
                        } else {
                            viewGroup3 = viewGroup4;
                            i3 = UI_i9;
                        }
                        int UHRdfFZU8 = KeyflawUiKit.UHRdfFZU(displayMetrics2, 5.5f);
                        View view = new View(activity);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(ThemeColorManager.iAaOLnv());
                        view.setBackground(gradientDrawable);
                        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(UHRdfFZU8, UHRdfFZU8);
                        layoutParams8.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 6.0f);
                        layoutParams8.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 9.0f);
                        linearLayout7.addView(view, layoutParams8);
                        TextView textView11 = new TextView(activity);
                        textView11.setText(str5);
                        textView11.setTextColor(Color.parseColor("#E4E7EE"));
                        textView11.setTextSize(2, 12.8f);
                        textView11.setLineSpacing(TypedValue.applyDimension(1, 2.5f, displayMetrics2), 1.0f);
                        linearLayout7.addView(textView11, new LinearLayout.LayoutParams(0, -2, 1.0f));
                        linearLayout6.addView(linearLayout7);
                        Ads_i8 = i3;
                        viewGroup4 = viewGroup3;
                        faumtwso3 = faumtwso3;
                    }
                    viewGroup = viewGroup4;
                    faumtwso = faumtwso3;
                    f = 1.0f;
                    dY4MNDDiX.addView(linearLayout6);
                    LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams9.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 8.0f);
                    linearLayout5.addView(dY4MNDDiX, layoutParams9);
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams10.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 12.0f);
                    linearLayout.addView(linearLayout5, layoutParams10);
                    if (z3) {
                        displayMetrics = displayMetrics2;
                        f2 = f;
                        i2 = 17;
                        viewGroup2 = frameLayout;
                        f3 = 10.0f;
                        f4 = 44.0f;
                        View CGCJaHsiIM2 = KeyflawUiKit.CGCJaHsiIM(activity, displayMetrics, "Check Again", "Retry", 48.0f, 12.0f);
                        CGCJaHsiIM2.setOnClickListener(new UI_YjJqHGCjcE(0, CGCJaHsiIM2, activity));
                        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 48.0f));
                        layoutParams11.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 20.0f);
                        linearLayout.addView(CGCJaHsiIM2, layoutParams11);
                    } else {
                        displayMetrics = displayMetrics2;
                        f2 = f;
                        i2 = 17;
                        viewGroup2 = frameLayout;
                        f3 = 10.0f;
                        f4 = 44.0f;
                        View CGCJaHsiIM3 = KeyflawUiKit.CGCJaHsiIM(activity, displayMetrics, "Download Update", "Download Update", 48.0f, 12.0f);
                        final int i11 = 1;
                        CGCJaHsiIM3.setOnClickListener(new View.OnClickListener() { // from class: tQz9ze64
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                switch (i11) {
                                    case 0:
                                        break;
                                    case 1:
                                        Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                        break;
                                    default:
                                        Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                        break;
                                }
                            }
                        });
                        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 48.0f));
                        layoutParams12.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 20.0f);
                        linearLayout.addView(CGCJaHsiIM3, layoutParams12);
                    }
                    if (z3 && hwGIq43(lavxrmeb).length() > 0) {
                        View gF9zmS42 = KeyflawUiKit.gF9zmS4(activity, displayMetrics, "Join Telegram Channel", "Open Telegram", 44.0f, 12.0f);
                        final int i12 = 2;
                        gF9zmS42.setOnClickListener(new View.OnClickListener() { // from class: tQz9ze64
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                switch (i12) {
                                    case 0:
                                        break;
                                    case 1:
                                        Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                        break;
                                    default:
                                        Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                        break;
                                }
                            }
                        });
                        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, f4));
                        layoutParams13.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f3);
                        linearLayout.addView(gF9zmS42, layoutParams13);
                    }
                    TextView textView12 = new TextView(activity);
                    textView12.setText(z3 ? "Follow official updates on our Telegram channel." : "Download official updates directly from our Telegram channel.");
                    textView12.setTextColor(-9276814);
                    textView12.setTextSize(2, 11.2f);
                    textView12.setGravity(i2);
                    textView12.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics), f2);
                    LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams14.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 14.0f);
                    linearLayout.addView(textView12, layoutParams14);
                    viewGroup2.addView(linearLayout, new FrameLayout.LayoutParams(i4, -2, i2));
                    scrollView.addView(viewGroup2, new FrameLayout.LayoutParams(-1, -2));
                    UI_fAumtwso faumtwso4 = faumtwso;
                    faumtwso4.addView(scrollView);
                    viewGroup.addView(faumtwso4, new ViewGroup.LayoutParams(-1, -1));
                    faumtwso4.bringToFront();
                    faumtwso4.requestFocus();
                    UHRdfFZU = faumtwso4;
                    GKq38MfC = new WeakReference(activity);
                    c3kDDFvK3 = sb2;
                }
            }
            viewGroup = viewGroup4;
            faumtwso = faumtwso3;
            f = 1.0f;
            if (z3) {
            }
            if (z3) {
                View gF9zmS422 = KeyflawUiKit.gF9zmS4(activity, displayMetrics, "Join Telegram Channel", "Open Telegram", 44.0f, 12.0f);
                final int i122 = 2;
                gF9zmS422.setOnClickListener(new View.OnClickListener() { // from class: tQz9ze64
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i122) {
                            case 0:
                                break;
                            case 1:
                                Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                break;
                            default:
                                Graphics_YRGtOdXc.be1UVu8(activity, Graphics_YRGtOdXc.hwGIq43(lavxrmeb));
                                break;
                        }
                    }
                });
                LinearLayout.LayoutParams layoutParams132 = new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, f4));
                layoutParams132.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f3);
                linearLayout.addView(gF9zmS422, layoutParams132);
            }
            TextView textView122 = new TextView(activity);
            textView122.setText(z3 ? "Follow official updates on our Telegram channel." : "Download official updates directly from our Telegram channel.");
            textView122.setTextColor(-9276814);
            textView122.setTextSize(2, 11.2f);
            textView122.setGravity(i2);
            textView122.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics), f2);
            LinearLayout.LayoutParams layoutParams142 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams142.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 14.0f);
            linearLayout.addView(textView122, layoutParams142);
            viewGroup2.addView(linearLayout, new FrameLayout.LayoutParams(i4, -2, i2));
            scrollView.addView(viewGroup2, new FrameLayout.LayoutParams(-1, -2));
            UI_fAumtwso faumtwso42 = faumtwso;
            faumtwso42.addView(scrollView);
            viewGroup.addView(faumtwso42, new ViewGroup.LayoutParams(-1, -1));
            faumtwso42.bringToFront();
            faumtwso42.requestFocus();
            UHRdfFZU = faumtwso42;
            GKq38MfC = new WeakReference(activity);
            c3kDDFvK3 = sb2;
        }
        bitmap = null;
        if (bitmap == null) {
        }
        linearLayout2.addView(frameLayout2);
        LinearLayout linearLayout32 = new LinearLayout(activity);
        linearLayout32.setOrientation(1);
        LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams22.leftMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 13.0f);
        linearLayout32.setLayoutParams(layoutParams22);
        TextView textView13 = new TextView(activity);
        textView13.setText("ALLUKA · KEYFLAWX");
        textView13.setTextColor(KeyflawUiKit.CGCJaHsiIM);
        textView13.setTextSize(2, 10.5f);
        Typeface typeface3 = Typeface.SANS_SERIF;
        textView13.setTypeface(typeface3, 1);
        textView13.setLetterSpacing(0.1f);
        linearLayout32.addView(textView13);
        if (!z3) {
        }
        TextView textView22 = new TextView(activity);
        textView22.setText(str);
        textView22.setTextColor(-7303024);
        textView22.setTextSize(2, 11.5f);
        textView22.setSingleLine(true);
        textView22.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams32.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 2.0f);
        linearLayout32.addView(textView22, layoutParams32);
        linearLayout2.addView(linearLayout32);
        TextView textView32 = new TextView(activity);
        textView32.setText(!z3 ? "NOTICE" : "REQUIRED");
        KeyflawUiKit.IIZXRTC(textView32, displayMetrics2, z3 ? -14082806 : KeyflawUiKit.gF9zmS4, z3 ? -24576 : KeyflawUiKit.CGCJaHsiIM);
        linearLayout2.addView(textView32);
        linearLayout.addView(linearLayout2);
        if (z3) {
        }
        TextView textView42 = new TextView(activity);
        textView42.setText(str2);
        textView42.setTextColor(-1);
        textView42.setTextSize(2, 19.5f);
        textView42.setTypeface(typeface3, 1);
        LinearLayout.LayoutParams layoutParams42 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams42.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics2, 18.0f);
        linearLayout.addView(textView42, layoutParams42);
        if (z3) {
        }
        if (!z3) {
        }
        viewGroup = viewGroup4;
        faumtwso = faumtwso3;
        f = 1.0f;
        if (z3) {
        }
        if (z3) {
        }
        TextView textView1222 = new TextView(activity);
        textView1222.setText(z3 ? "Follow official updates on our Telegram channel." : "Download official updates directly from our Telegram channel.");
        textView1222.setTextColor(-9276814);
        textView1222.setTextSize(2, 11.2f);
        textView1222.setGravity(i2);
        textView1222.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics), f2);
        LinearLayout.LayoutParams layoutParams1422 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams1422.topMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 14.0f);
        linearLayout.addView(textView1222, layoutParams1422);
        viewGroup2.addView(linearLayout, new FrameLayout.LayoutParams(i4, -2, i2));
        scrollView.addView(viewGroup2, new FrameLayout.LayoutParams(-1, -2));
        UI_fAumtwso faumtwso422 = faumtwso;
        faumtwso422.addView(scrollView);
        viewGroup.addView(faumtwso422, new ViewGroup.LayoutParams(-1, -1));
        faumtwso422.bringToFront();
        faumtwso422.requestFocus();
        UHRdfFZU = faumtwso422;
        GKq38MfC = new WeakReference(activity);
        c3kDDFvK3 = sb2;
    }
}
