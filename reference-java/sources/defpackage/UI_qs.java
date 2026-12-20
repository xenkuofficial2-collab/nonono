package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_qs implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public UI_qs(Ads_yq0 yq0Var, l80 l80Var) {
        this.ADIKda = 25;
        this.AAWjF6fH = l80Var;
        Objects.requireNonNull(yq0Var);
        this.QVd7WzeM = yq0Var;
    }

    private final void f6rOkeW() {
        ViewGroup viewGroup;
        View view;
        View view2;
        ViewGroup viewGroup2;
        gf gfVar;
        Drawable drawable;
        UI_d60 d60Var = (UI_d60) this.AAWjF6fH;
        UI_r60 r60Var = (UI_r60) this.QVd7WzeM;
        w50 w50Var = d60Var.ezDzCv6;
        if (w50Var.ul9uLJUM() || w50Var.whjgU()) {
            String[] strArr = {"1098", "3011"};
            for (int i = 0; i < 2; i++) {
                View vnhhF08tq = r60Var.vnhhF08tq(strArr[i]);
                if (vnhhF08tq instanceof ViewGroup) {
                    viewGroup = (ViewGroup) vnhhF08tq;
                    break;
                }
            }
        }
        viewGroup = null;
        Context context = r60Var.VyNX2().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        UI_u50 u50Var = d60Var.ul9uLJUM;
        synchronized (u50Var) {
            view = u50Var.ul9uLJUM;
        }
        if (view != null) {
            synchronized (u50Var) {
                view2 = u50Var.ul9uLJUM;
            }
            ye yeVar = d60Var.ADIKda;
            if (yeVar != null && viewGroup == null) {
                UI_d60.whjgU(layoutParams, yeVar.yzolvGg);
                view2.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (u50Var.rj2oTU() instanceof Ads_ue) {
            Ads_ue ueVar = (Ads_ue) u50Var.rj2oTU();
            if (viewGroup == null) {
                UI_d60.whjgU(layoutParams, ueVar.K9OlLG);
                viewGroup = null;
            }
            UI_ve veVar = new UI_ve(context);
            GLRender_Nah0nt.rj2oTU(ueVar);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(UI_ve.AAWjF6fH, null, null));
            shapeDrawable.getPaint().setColor(ueVar.ETXmI);
            veVar.setLayoutParams(layoutParams);
            veVar.setBackground(shapeDrawable);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            String str = ueVar.ADIKda;
            if (!TextUtils.isEmpty(str)) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                TextView textView = new TextView(context);
                textView.setLayoutParams(layoutParams3);
                textView.setId(1195835393);
                textView.setTypeface(Typeface.DEFAULT);
                textView.setText(str);
                textView.setTextColor(ueVar.yzolvGg);
                textView.setTextSize(ueVar.LyrUgTu);
                pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                textView.setPadding(pj0.whjgU(context, 4), 0, pj0.K9OlLG(context.getResources().getDisplayMetrics(), 4), 0);
                veVar.addView(textView);
                layoutParams2.addRule(1, textView.getId());
            }
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(layoutParams2);
            imageView.setId(1195835394);
            ArrayList arrayList = ueVar.AAWjF6fH;
            if (arrayList != null && arrayList.size() > 1) {
                veVar.ADIKda = new AnimationDrawable();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    try {
                        veVar.ADIKda.addFrame((Drawable) Pb4JcqXq.VyNX2(((Ads_we) obj).f6rOkeW()), ueVar.wZgCypW);
                    } catch (Exception unused) {
                        int i3 = s90.whjgU;
                        s90.l844Z();
                    }
                }
                imageView.setBackground(veVar.ADIKda);
            } else if (arrayList.size() == 1) {
                try {
                    imageView.setImageDrawable((Drawable) Pb4JcqXq.VyNX2(((Ads_we) arrayList.get(0)).f6rOkeW()));
                } catch (Exception unused2) {
                    int i4 = s90.whjgU;
                    s90.l844Z();
                }
            }
            veVar.addView(imageView);
            veVar.setContentDescription((CharSequence) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yOE6tqvL));
            view2 = veVar;
        } else {
            view2 = null;
        }
        if (view2 != null) {
            if (view2.getParent() instanceof ViewGroup) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view2);
            } else {
                UI_VECVET vecvet = new UI_VECVET(r60Var.VyNX2().getContext());
                vecvet.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                vecvet.addView(view2);
                FrameLayout Q6NpCu = r60Var.Q6NpCu();
                if (Q6NpCu != null) {
                    Q6NpCu.addView(vecvet);
                }
            }
            r60Var.MknLd6D(r60Var.QVd7WzeM(), view2);
        }
        l51 l51Var = Graphics_b60.kYyJL6z;
        int i5 = l51Var.ETXmI;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                viewGroup2 = null;
                break;
            }
            View vnhhF08tq2 = r60Var.vnhhF08tq((String) l51Var.get(i6));
            i6++;
            if (vnhhF08tq2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) vnhhF08tq2;
                break;
            }
        }
        d60Var.pCMOplmOO.execute(new UI_ut(d60Var, 8, viewGroup2));
        if (viewGroup2 == null) {
            return;
        }
        int i7 = 21;
        if (d60Var.ezDzCv6(viewGroup2, true)) {
            if (u50Var.pCMOplmOO() != null) {
                u50Var.pCMOplmOO().RJNeFuOXC(new MediaCodec_y40(r60Var, i7, viewGroup2));
                return;
            }
            return;
        }
        qc qcVar = PoseTrack_tc.z0RjZJX;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && d60Var.ezDzCv6(viewGroup2, false)) {
            if (u50Var.ADIKda() != null) {
                u50Var.ADIKda().RJNeFuOXC(new MediaCodec_y40(r60Var, i7, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View VyNX2 = r60Var.VyNX2();
        Context context2 = VyNX2 != null ? VyNX2.getContext() : null;
        if (context2 != null) {
            s50 s50Var = d60Var.AAWjF6fH;
            synchronized (s50Var) {
                gfVar = s50Var.f6rOkeW;
            }
            if (gfVar != null) {
                try {
                    PXDHu l844Z = gfVar.l844Z();
                    if (l844Z == null || (drawable = (Drawable) Pb4JcqXq.VyNX2(l844Z)) == null) {
                        return;
                    }
                    ImageView imageView2 = new ImageView(context2);
                    imageView2.setImageDrawable(drawable);
                    PXDHu nRQYckxJL = r60Var.nRQYckxJL();
                    if (nRQYckxJL != null) {
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.qlVoZui)).booleanValue()) {
                            imageView2.setScaleType((ImageView.ScaleType) Pb4JcqXq.VyNX2(nRQYckxJL));
                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            viewGroup2.addView(imageView2);
                        }
                    }
                    imageView2.setScaleType(UI_d60.QVd7WzeM);
                    imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    viewGroup2.addView(imageView2);
                } catch (RemoteException unused3) {
                    int Ads_i8 = s90.whjgU;
                    s90.HFMOOd6dn("Could not get main image drawable");
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        on0 on0Var;
        String f6rOkeW;
        PowerManager.WakeLock wakeLock;
        int i = 3;
        int i2 = 4;
        switch (this.ADIKda) {
            case 0:
                AtomicInteger atomicInteger = rs.YjE2wtb2;
                ((UI_zs) this.AAWjF6fH).ezDzCv6("onGcacheInfoEvent", (HashMap) this.QVd7WzeM);
                return;
            case 1:
                ((Graphics_st) this.AAWjF6fH).DeqBrqJkz((String) this.QVd7WzeM);
                return;
            case 2:
                wt wtVar = (wt) this.AAWjF6fH;
                String str = (String) this.QVd7WzeM;
                GLRender_qv0 qv0Var = wtVar.f6rOkeW;
                Uri parse = Uri.parse(str);
                Graphics_xt xtVar = ((Graphics_st) qv0Var.ADIKda).v1apS;
                if (xtVar != null) {
                    xtVar.wZgCypW(parse);
                    return;
                } else {
                    int i3 = s90.whjgU;
                    s90.ul9uLJUM("Unable to pass GMSG, Ads_no AdWebViewClient for AdWebView!");
                    return;
                }
            case 3:
                Ads_vv vvVar = (Ads_vv) this.AAWjF6fH;
                Runnable runnable = (Runnable) this.QVd7WzeM;
                GLRender_Nah0nt.wZgCypW("Adapters must be initialized on the main thread.");
                HashMap hashMap = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().ezDzCv6;
                if (hashMap.isEmpty()) {
                    return;
                }
                if (runnable != null) {
                    try {
                        runnable.run();
                    } catch (Throwable unused) {
                        int i4 = s90.whjgU;
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                if (((pj) ((AtomicReference) vvVar.QVd7WzeM.f6rOkeW.ETXmI).get()) != null) {
                    HashMap hashMap2 = new HashMap();
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        for (jj jjVar : ((mj) it.next()).f6rOkeW) {
                            String str2 = jjVar.whjgU;
                            for (String str3 : jjVar.f6rOkeW) {
                                if (!hashMap2.containsKey(str3)) {
                                    hashMap2.put(str3, new ArrayList());
                                }
                                if (str2 != null) {
                                    ((List) hashMap2.get(str3)).add(str2);
                                }
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : hashMap2.entrySet()) {
                        String str4 = (String) entry.getKey();
                        try {
                            re0 f6rOkeW2 = vvVar.ETXmI.f6rOkeW(str4, jSONObject);
                            if (f6rOkeW2 != null) {
                                vn0 vn0Var = (vn0) f6rOkeW2.whjgU;
                                boolean f6rOkeW3 = vn0Var.f6rOkeW();
                                rj rjVar = vn0Var.f6rOkeW;
                                if (!f6rOkeW3) {
                                    try {
                                        if (rjVar.j8bBm6Bc()) {
                                            try {
                                                rjVar.s58UT5AXy(new Pb4JcqXq(vvVar.ADIKda), (kf0) f6rOkeW2.ezDzCv6, (List) entry.getValue());
                                                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 45);
                                                sb.append("Initialized rewarded video mediation adapter ");
                                                sb.append(str4);
                                                String sb2 = sb.toString();
                                                int i5 = s90.whjgU;
                                                s90.ezDzCv6(sb2);
                                            } finally {
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } catch (on0 unused2) {
                            new StringBuilder(String.valueOf(str4).length() + 56);
                            int i6 = s90.whjgU;
                            s90.AAWjF6fH(5);
                        }
                    }
                    return;
                }
                return;
            case 4:
                sw swVar = (sw) this.AAWjF6fH;
                Throwable th = (Throwable) this.QVd7WzeM;
                boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.knc4Xfd)).booleanValue();
                Context context = swVar.f6rOkeW;
                if (booleanValue) {
                    bn.ADIKda(context).AAWjF6fH("AttributionReporting.getUpdatedUrlAndRegisterSource", th);
                    return;
                } else {
                    bn.HFMOOd6dn(context).AAWjF6fH("AttributionReportingSampled.getUpdatedUrlAndRegisterSource", th);
                    return;
                }
            case 5:
                qx qxVar = (qx) this.AAWjF6fH;
                JSONObject jSONObject2 = (JSONObject) this.QVd7WzeM;
                String obj = jSONObject2.toString();
                String LyrUgTu = lwH0w.LyrUgTu("Calling AFMA_updateActiveView(", obj, ")", new StringBuilder(obj.length() + 31));
                int i7 = s90.whjgU;
                s90.ezDzCv6(LyrUgTu);
                qxVar.ADIKda.whjgU("AFMA_updateActiveView", jSONObject2);
                return;
            case 6:
                Graphics_YAHK1u yAHK1u = (Graphics_YAHK1u) this.AAWjF6fH;
                Integer num = (Integer) this.QVd7WzeM;
                if (yAHK1u.f6rOkeW == 0) {
                    yAHK1u.Nz1TwXGk(num);
                    return;
                }
                return;
            case 7:
                Graphics_YAHK1u yAHK1u2 = (Graphics_YAHK1u) this.AAWjF6fH;
                Object obj2 = this.QVd7WzeM;
                int Ads_i8 = yAHK1u2.f6rOkeW - 1;
                yAHK1u2.f6rOkeW = Ads_i8;
                if (Ads_i8 == 0) {
                    yAHK1u2.Nz1TwXGk(obj2);
                    return;
                }
                return;
            case 8:
                ((UI_o50) this.AAWjF6fH).HFMOOd6dn((UI_r60) this.QVd7WzeM);
                return;
            case 9:
                l51 l51Var = UI_o50.IexGxNR;
                ((UI_zs) this.AAWjF6fH).ul9uLJUM("onVideoEvent", (JSONObject) this.QVd7WzeM);
                return;
            case 10:
                f6rOkeW();
                return;
            case 11:
                da0 da0Var = (da0) this.AAWjF6fH;
                Long l = (Long) this.QVd7WzeM;
                h32.YjE2wtb2.QVd7WzeM.getClass();
                MLInfer_zvu5c.VqSO4Lt(da0Var, "cld_r", SystemClock.elapsedRealtime() - l.longValue());
                return;
            case 12:
                ((ja0) this.AAWjF6fH).ul9uLJUM.f6rOkeW((String) this.QVd7WzeM, null);
                return;
            case 13:
                ((Ads_eb0) this.AAWjF6fH).ADIKda.execute(new UI_n50(i, (pq) this.QVd7WzeM));
                return;
            case 14:
                hc0 hc0Var = (hc0) this.AAWjF6fH;
                Context context2 = (Context) this.QVd7WzeM;
                da0 da0Var2 = hc0Var.AAWjF6fH;
                fd fdVar = h32.YjE2wtb2.LyrUgTu;
                if (fdVar.whjgU.getAndSet(true)) {
                    return;
                }
                fdVar.ezDzCv6 = context2;
                fdVar.ul9uLJUM = da0Var2;
                if (fdVar.UgSSdblux != null || (f6rOkeW = w1fUr94ul.f6rOkeW(context2)) == null || f6rOkeW.equals(context2.getPackageName())) {
                    return;
                }
                fdVar.f6rOkeW = context2.getApplicationContext();
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(f6rOkeW)) {
                    intent.setPackage(f6rOkeW);
                }
                context2.bindService(intent, fdVar, 33);
                return;
            case 15:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Dbcgj4OE)).booleanValue() && Timeline_xc1.pCMOplmOO.AAWjF6fH) {
                    View view = (View) this.QVd7WzeM;
                    MLInfer_pr0 pr0Var = (MLInfer_pr0) this.AAWjF6fH;
                    sr0 sr0Var = sr0.ADIKda;
                    if (pr0Var.UgSSdblux) {
                        return;
                    }
                    pr0Var.whjgU.f6rOkeW(view, sr0Var);
                    return;
                }
                return;
            case 16:
                UI_ur0 ur0Var = (UI_ur0) this.AAWjF6fH;
                UI_kt ktVar = (UI_kt) this.QVd7WzeM;
                Iterator it2 = ur0Var.ETXmI.values().iterator();
                while (it2.hasNext()) {
                    ((MLInfer_pr0) it2.next()).ezDzCv6();
                }
                Timer timer = new Timer();
                timer.schedule(new ce0(ur0Var, ktVar, timer), 1000L);
                return;
            case 17:
                df0 df0Var = (df0) this.QVd7WzeM;
                UI_zs zsVar = (UI_zs) this.AAWjF6fH;
                zsVar.VyNX2();
                mn0 mn0Var = df0Var.ul9uLJUM;
                vt HFMOOd6dn = zsVar.HFMOOd6dn();
                mr0 mr0Var = mn0Var.f6rOkeW;
                if (mr0Var != null && HFMOOd6dn != null) {
                    HFMOOd6dn.RWmEqU2p(mr0Var);
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Q4CvWU)).booleanValue() || zsVar.isAttachedToWindow()) {
                    return;
                }
                zsVar.onPause();
                zsVar.GzHHoVv();
                return;
            case 18:
                GLRender_lg0 lg0Var = (GLRender_lg0) ((YBWyI1m) this.AAWjF6fH).whjgU;
                Context context3 = (Context) this.QVd7WzeM;
                lg0Var.getClass();
                ConnectivityManager connectivityManager = (ConnectivityManager) context3.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i = type != 9 ? 8 : 7;
                                        }
                                        i = 5;
                                    }
                                }
                                i = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i = 4;
                                    break;
                                case 13:
                                    i = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i = 6;
                                    break;
                                case 18:
                                    i = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i != 5) {
                        lg0Var.wZgCypW(i);
                        return;
                    }
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context3.getSystemService("phone");
                        if (telephonyManager == null) {
                            throw null;
                        }
                        wd0 wd0Var = new wd0(lg0Var);
                        telephonyManager.registerTelephonyCallback((Executor) lg0Var.QVd7WzeM, wd0Var);
                        telephonyManager.unregisterTelephonyCallback(wd0Var);
                        return;
                    } catch (RuntimeException unused4) {
                        lg0Var.wZgCypW(5);
                        return;
                    }
                }
                i = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                lg0Var.wZgCypW(i);
                return;
            case 19:
                ((UI_ql0) ((Graphics_VfGLH9F) this.AAWjF6fH).LyrUgTu).ul9uLJUM.Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 20:
                ((mm0) ((Graphics_VfGLH9F) this.AAWjF6fH).LyrUgTu).ul9uLJUM.Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 21:
                ((um0) ((Graphics_VfGLH9F) this.AAWjF6fH).LyrUgTu).ul9uLJUM.Dvw0y((Ads_q90) this.QVd7WzeM);
                return;
            case 22:
                ((yo0) ((t1) this.AAWjF6fH).LyrUgTu).ezDzCv6.jjkMY231E(new zk(10, (vo0) this.QVd7WzeM));
                return;
            case 23:
                ss89Nh ss89nh = (ss89Nh) this.AAWjF6fH;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.QVd7WzeM;
                if (atomicBoolean.get()) {
                    new Thread(new UI_qs((AssetMgmt_rZXh6A5) ss89nh.AAWjF6fH, 24, atomicBoolean), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 24:
                AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) this.AAWjF6fH;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.QVd7WzeM;
                synchronized (rzxh6a5) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) rzxh6a5.AAWjF6fH) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 25:
                Ads_yq0 yq0Var = (Ads_yq0) this.QVd7WzeM;
                l80 l80Var = (l80) this.AAWjF6fH;
                el elVar = yq0Var.pCMOplmOO;
                if (elVar != null) {
                    try {
                        oo0 oo0Var = (oo0) yq0Var.l844Z.get();
                        Parcel ZcicS = elVar.ZcicS();
                        o8.ezDzCv6(ZcicS, oo0Var);
                        elVar.WAs82OgJ(ZcicS, 1);
                    } catch (RemoteException unused5) {
                        int UI_i9 = s90.whjgU;
                        s90.HFMOOd6dn("Failed to call onAdsAvailable");
                    }
                }
                on onVar = yq0Var.ADIKda;
                if (onVar != null) {
                    try {
                        String str5 = yq0Var.ETXmI;
                        Parcel ZcicS2 = onVar.ZcicS();
                        ZcicS2.writeString(str5);
                        o8.l844Z(ZcicS2, l80Var);
                        onVar.WAs82OgJ(ZcicS2, 1);
                        return;
                    } catch (RemoteException unused6) {
                        int i10 = s90.whjgU;
                        s90.HFMOOd6dn("Failed to call onAdPreloaded");
                        return;
                    }
                }
                return;
            case 26:
                Graphics_yhKfRoIU.eqTAAq9U7((WebView) this.AAWjF6fH, (String) this.QVd7WzeM);
                return;
            case 27:
                UI_pz0 pz0Var = (UI_pz0) this.AAWjF6fH;
                fu0 fu0Var = (fu0) this.QVd7WzeM;
                if (!pz0Var.f6rOkeW.f6rOkeW(fu0Var)) {
                    throw new FVZOGnye(2);
                }
                pz0Var.pCMOplmOO.set("2.960507516.".concat(String.valueOf(fu0Var.f6rOkeW.nccOKIk2y())));
                return;
            case 28:
                UI_z01 z01Var = (UI_z01) this.AAWjF6fH;
                z01Var.ezDzCv6.execute(new x01(z01Var, (l81) this.QVd7WzeM, 1, 0L, 1));
                return;
            default:
                Ads_zlwsdO zlwsdo = (Ads_zlwsdO) this.AAWjF6fH;
                Runnable runnable2 = (Runnable) this.QVd7WzeM;
                if (((l11) zlwsdo.qLct9R1Ik) != null || zlwsdo.ADIKda) {
                    if (!zlwsdo.ADIKda) {
                        runnable2.run();
                        return;
                    }
                    ((x91) zlwsdo.ETXmI).f6rOkeW("Waiting to bind to the service.", new Object[0]);
                    ArrayList arrayList = (ArrayList) zlwsdo.LyrUgTu;
                    synchronized (arrayList) {
                        arrayList.add(runnable2);
                    }
                    return;
                }
                ((x91) zlwsdo.ETXmI).f6rOkeW("Initiate binding to the service.", new Object[0]);
                ArrayList arrayList2 = (ArrayList) zlwsdo.LyrUgTu;
                synchronized (arrayList2) {
                    arrayList2.add(runnable2);
                }
                ic2VA ic2va = new ic2VA(i2, zlwsdo);
                zlwsdo.VqSO4Lt = ic2va;
                zlwsdo.ADIKda = true;
                if (((Context) zlwsdo.QVd7WzeM).bindService((Intent) zlwsdo.wZgCypW, ic2va, 65)) {
                    return;
                }
                ((x91) zlwsdo.ETXmI).f6rOkeW("Failed to bind to the service.", new Object[0]);
                zlwsdo.ADIKda = false;
                ArrayList arrayList3 = (ArrayList) zlwsdo.LyrUgTu;
                synchronized (arrayList3) {
                    arrayList3.clear();
                }
                return;
        }
    }

    public /* synthetic */ UI_qs(df0 df0Var, UI_zs zsVar) {
        this.ADIKda = 17;
        this.QVd7WzeM = df0Var;
        this.AAWjF6fH = zsVar;
    }

    public UI_qs(Graphics_yhKfRoIU yhkfroiu, WebView webView, String str) {
        this.ADIKda = 26;
        this.AAWjF6fH = webView;
        this.QVd7WzeM = str;
    }

    public /* synthetic */ UI_qs(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
