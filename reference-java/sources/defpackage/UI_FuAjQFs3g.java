package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.eureka.keytools.R;
import com.google.android.play.core.hsdp.service.HsdpLoadingPanelContainer;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class UI_FuAjQFs3g implements HJc7q6 {
    public final Object HFMOOd6dn;
    public final Object UgSSdblux;
    public boolean ezDzCv6;
    public boolean f6rOkeW;
    public final Object l844Z;
    public Object pCMOplmOO;
    public final Object ul9uLJUM;
    public boolean whjgU;

    public UI_FuAjQFs3g(Context context, ht0 ht0Var, ht0 ht0Var2, boolean Ads_z, boolean z2, boolean z3) {
        boolean Ads_z4 = false;
        if (z3 && (context instanceof Activity)) {
            Ads_z4 = true;
        }
        Net_M1A8Hm7 m1A8Hm7 = context instanceof Activity ? new Net_M1A8Hm7((Activity) context) : null;
        this.pCMOplmOO = null;
        this.ul9uLJUM = context;
        this.l844Z = ht0Var;
        this.UgSSdblux = ht0Var2;
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
        this.ezDzCv6 = Ads_z4;
        this.HFMOOd6dn = m1A8Hm7;
    }

    public static void UgSSdblux(String str, Ads_rg0 rg0Var, HashMap hashMap, o90 o90Var, Activity activity) {
        int kYyJL6z = PoseTrack_RG1xsfDXV.kYyJL6z(activity, activity.getResources().getConfiguration().screenWidthDp);
        int wDcZsq = PoseTrack_RG1xsfDXV.wDcZsq(activity);
        nz1 nz1Var = (nz1) o90Var;
        Activity activity2 = nz1Var.whjgU;
        String packageName = activity2.getPackageName();
        IBinder windowToken = activity2.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            Analytics_xd5R7wH.UgSSdblux("Window token Net_is null, cannot open HPOA service.");
            return;
        }
        xt1 xt1Var = new xt1(nz1Var, str, packageName, windowToken, kYyJL6z, wDcZsq, rg0Var, hashMap);
        bn bnVar = nz1Var.f6rOkeW;
        if (bnVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("callerId", packageName);
        bundle.putBinder("windowToken", windowToken);
        bnVar.ETXmI(new WorkMgr_Kbtp3P(25, nz1Var, bundle, xt1Var));
    }

    public void ezDzCv6() {
        bjqj4mf bjqj4mfVar = (bjqj4mf) this.ul9uLJUM;
        if (bjqj4mfVar.HFMOOd6dn().ul9uLJUM != mKzeS6D9.AAWjF6fH) {
            Analytics_xd5R7wH.UgSSdblux("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f6rOkeW) {
                Analytics_xd5R7wH.UgSSdblux("SavedStateRegistry was already attached.");
                return;
            }
            ((GLRender_N2FX9) this.l844Z).f6rOkeW();
            bjqj4mfVar.HFMOOd6dn().f6rOkeW(new iF46Nr66(1, this));
            this.f6rOkeW = true;
        }
    }

    public void f6rOkeW(String str) {
        tdjJqA9 tdjjqa9 = (tdjJqA9) ((b12) ((ht0) this.UgSSdblux).f6rOkeW());
        if (((j3) tdjjqa9.ezDzCv6.get(str)) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("callingPackage", tdjjqa9.f6rOkeW.getPackageName());
            bundle.putString("targetPackage", str);
            bundle.putString("sdkVersion", "2.0.0");
            bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
            tdjjqa9.whjgU.ETXmI(new c51(tdjjqa9, 11, bundle));
        }
        ul9uLJUM();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l844Z() {
        View inflate;
        Resources resources;
        int identifier;
        Drawable drawable;
        boolean Ads_z;
        if (this.ezDzCv6) {
            Context context = (Context) this.ul9uLJUM;
            Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.HFMOOd6dn;
            Activity activity = (Activity) context;
            if (m1A8Hm7 == null) {
                Analytics_xd5R7wH.UgSSdblux("hsdpLoadingPanel cannot be null when enabling loading panel.");
                return;
            }
            if (((View) m1A8Hm7.ETXmI) == null) {
                if (((FdMfeRGkf) this.pCMOplmOO) != null) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks((FdMfeRGkf) this.pCMOplmOO);
                }
                this.pCMOplmOO = new FdMfeRGkf(this, activity);
                activity.getApplication().registerActivityLifecycleCallbacks((FdMfeRGkf) this.pCMOplmOO);
                Activity activity2 = (Activity) m1A8Hm7.AAWjF6fH;
                if (((View) m1A8Hm7.ETXmI) == null && (inflate = LayoutInflater.from(activity2).inflate(R.layout.sdk_loading_panel, (ViewGroup) null)) != null) {
                    m1A8Hm7.ETXmI = inflate;
                    ((HsdpLoadingPanelContainer) inflate).setOnConfigurationChangedListener(new UI_Q0IZm(20, m1A8Hm7));
                    View findViewById = inflate.findViewById(R.id.hsdp_service_prism_with_loading_indicator);
                    if (findViewById != null) {
                        findViewById.setVisibility(0);
                    }
                    try {
                        resources = activity2.getPackageManager().getResourcesForApplication("com.android.vending");
                    } catch (Exception unused) {
                        resources = null;
                    }
                    ImageView imageView = (ImageView) inflate.findViewById(R.id.play_prism);
                    if (imageView != null) {
                        if (resources != null) {
                            try {
                                int identifier2 = resources.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");
                                if (identifier2 != 0) {
                                    imageView.setImageDrawable(resources.getDrawable(identifier2, activity2.getTheme()));
                                }
                            } catch (RuntimeException unused2) {
                            }
                        }
                        try {
                            imageView.setImageResource(R.drawable.logo_play_prism_24dp);
                        } catch (RuntimeException unused3) {
                            m1A8Hm7.ETXmI = null;
                            return;
                        }
                    }
                    ImageButton imageButton = (ImageButton) inflate.findViewById(R.id.sdk_dismiss_button);
                    if (imageButton != null) {
                        int color = activity2.getColor(m1A8Hm7.wG8XtF() ? R.color.dismiss_icon_grey_500 : R.color.dismiss_icon_grey_700);
                        if (resources != null) {
                            try {
                                int identifier3 = resources.getIdentifier(m1A8Hm7.wG8XtF() ? "grey_500" : "grey_700", "color", "com.android.vending");
                                if (identifier3 != 0) {
                                    color = resources.getColor(identifier3, activity2.getTheme());
                                }
                                identifier = resources.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");
                            } catch (RuntimeException unused4) {
                            }
                            if (identifier != 0) {
                                drawable = resources.getDrawable(identifier, activity2.getTheme());
                                Ads_z = true;
                                if (drawable == null) {
                                    drawable = Timeline_an1.lfEweIeJ(activity2, android.R.drawable.ic_menu_close_clear_cancel);
                                    Ads_z = false;
                                }
                                if (drawable != null) {
                                    m1A8Hm7.ETXmI = null;
                                    return;
                                }
                                drawable.setTint(color);
                                imageButton.setImageDrawable(drawable);
                                imageButton.setOnClickListener(new UI_s1(m1A8Hm7));
                                "Successfully loaded and tinted dismiss icon from ".concat(true != Ads_z ? "local resources." : "com.android.vending.");
                            }
                        }
                        drawable = null;
                        Ads_z = false;
                        if (drawable == null) {
                        }
                        if (drawable != null) {
                        }
                    }
                    FrameLayout frameLayout = (FrameLayout) inflate.findViewById(R.id.content_frame);
                    if (frameLayout != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadii(new float[]{PoseTrack_RG1xsfDXV.kYyJL6z(activity2, 28), PoseTrack_RG1xsfDXV.kYyJL6z(activity2, 28), PoseTrack_RG1xsfDXV.kYyJL6z(activity2, 28), PoseTrack_RG1xsfDXV.kYyJL6z(activity2, 28), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
                        gradientDrawable.setColor(activity2.getColor(m1A8Hm7.wG8XtF() ? R.color.background_dark : R.color.background_light));
                        frameLayout.setBackground(gradientDrawable);
                        frameLayout.setClipToOutline(true);
                    }
                    View findViewById2 = inflate.findViewById(R.id.placeholder_loading);
                    if (findViewById2 != null) {
                        findViewById2.setVisibility(0);
                    }
                    try {
                        PoseTrack_RG1xsfDXV.wDcZsq(activity2);
                        activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height);
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);
                        layoutParams.height = Math.min(activity2.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (PoseTrack_RG1xsfDXV.wDcZsq(activity2) * 0.6f));
                        if (activity2.getResources().getConfiguration().screenWidthDp > 640) {
                            layoutParams.width = PoseTrack_RG1xsfDXV.kYyJL6z(activity2, 640);
                        }
                        layoutParams.gravity = 81;
                        ((WindowManager) m1A8Hm7.QVd7WzeM).addView(inflate, layoutParams);
                        inflate.getWidth();
                        inflate.getHeight();
                        FrameLayout frameLayout2 = (FrameLayout) inflate.findViewById(R.id.content_frame);
                        if (frameLayout2 != null) {
                            frameLayout2.getWidth();
                            frameLayout2.getHeight();
                        }
                    } catch (RuntimeException unused5) {
                        m1A8Hm7.ETXmI = null;
                    }
                }
            }
        }
    }

    public void ul9uLJUM() {
        if (this.ezDzCv6) {
            Context context = (Context) this.ul9uLJUM;
            Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.HFMOOd6dn;
            Activity activity = (Activity) context;
            if (m1A8Hm7 == null) {
                Analytics_xd5R7wH.UgSSdblux("hsdpLoadingPanel cannot be null when loading panel Net_is enabled.");
                return;
            }
            View view = (View) m1A8Hm7.ETXmI;
            if (view != null) {
                ((Activity) m1A8Hm7.AAWjF6fH).runOnUiThread(new Graphics_d10(m1A8Hm7, 16, view));
            }
            if (((FdMfeRGkf) this.pCMOplmOO) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks((FdMfeRGkf) this.pCMOplmOO);
                this.pCMOplmOO = null;
            }
        }
    }

    public void whjgU(String str, String str2, Ads_rg0 rg0Var, HashMap hashMap, boolean Ads_z) {
        ht0 ht0Var = (ht0) this.l844Z;
        Context context = (Context) this.ul9uLJUM;
        Intent nRQYckxJL = EffectDef_lpDEzQ097.nRQYckxJL(str, str2, context.getPackageName(), hashMap);
        if (!this.whjgU) {
            Activity activity = (Activity) context;
            if (((Net_M1A8Hm7) this.HFMOOd6dn) == null) {
                Analytics_xd5R7wH.UgSSdblux("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
                return;
            }
            nRQYckxJL.addFlags(536870912);
            nRQYckxJL.addFlags(262144);
            if (activity.getPackageManager().resolveActivity(nRQYckxJL, Parser.ARGC_LIMIT) != null) {
                l844Z();
                activity.startActivityForResult(nRQYckxJL, 0);
                UgSSdblux(str, rg0Var, hashMap, (o90) ht0Var.f6rOkeW(), activity);
                return;
            } else if (this.f6rOkeW) {
                UgSSdblux(str, rg0Var, hashMap, (o90) ht0Var.f6rOkeW(), activity);
                return;
            } else {
                activity.startActivityForResult(EffectDef_lpDEzQ097.A05T2PMh(str, str2, hashMap), 0);
                return;
            }
        }
        Uri data = nRQYckxJL.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString("errorMessage", "Deeplink URL Net_is null.");
            rg0Var.BeCsUfuE(bundle);
            return;
        }
        String uri = data.toString();
        if (context instanceof Activity) {
            ht0 ht0Var2 = (ht0) this.UgSSdblux;
            Activity activity2 = (Activity) context;
            IInterface iInterface = (z41) ((IInterface) ((tdjJqA9) ((b12) ht0Var2.f6rOkeW())).whjgU.rj2oTU);
            if (iInterface == null || !((GHzvEz1v) iInterface).AAWjF6fH.isBinderAlive()) {
                l844Z();
            }
            ((tdjJqA9) ((b12) ht0Var2.f6rOkeW())).f6rOkeW(str, uri, activity2.getWindow().getDecorView().getWindowToken(), PoseTrack_RG1xsfDXV.kYyJL6z(activity2, activity2.getResources().getConfiguration().screenWidthDp), PoseTrack_RG1xsfDXV.wDcZsq(activity2), Ads_z, !this.ezDzCv6 ? new sfAJsv(this, rg0Var, activity2, str, str2, hashMap) : new a(this, rg0Var, activity2, str, str2, hashMap));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra("referrer", str2);
        intent.putExtra("auto_trigger", Ads_z);
        intent.putExtra("deeplink_url", uri);
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : hashMap.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtra("extra_query_params_bundle", bundle2);
        intent.addFlags(262144);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public UI_FuAjQFs3g(bjqj4mf bjqj4mfVar, GLRender_N2FX9 n2fx9) {
        this.ul9uLJUM = bjqj4mfVar;
        this.l844Z = n2fx9;
        this.UgSSdblux = new QU1NFV(11);
        this.HFMOOd6dn = new LinkedHashMap();
        this.ezDzCv6 = true;
    }
}
