package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_wx1 implements zrkgli9, MediaCodec_r42 {
    public final Object AAWjF6fH;
    public final Object ADIKda;

    public MediaCodec_wx1(Context context) {
        GLRender_lv1 lv1Var;
        this.ADIKda = new rz1(context, eOtbc5OOe.whjgU);
        synchronized (GLRender_lv1.class) {
            try {
                if (GLRender_lv1.yzolvGg == null) {
                    GLRender_lv1.yzolvGg = new GLRender_lv1(context.getApplicationContext());
                }
                lv1Var = GLRender_lv1.yzolvGg;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.AAWjF6fH = lv1Var;
    }

    @Override // defpackage.MediaCodec_r42
    public void AAWjF6fH(int i) {
        ((MediaCodec) this.ADIKda).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.MediaCodec_r42
    public void ADIKda() {
        ((MediaCodec) this.ADIKda).flush();
    }

    @Override // defpackage.MediaCodec_r42
    public int ETXmI(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.ADIKda).dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // defpackage.MediaCodec_r42
    public void HFMOOd6dn(Surface surface) {
        ((MediaCodec) this.ADIKda).setOutputSurface(surface);
    }

    @Override // defpackage.MediaCodec_r42
    public void LyrUgTu(int i) {
        ((MediaCodec) this.ADIKda).setVideoScalingMode(i);
    }

    @Override // defpackage.MediaCodec_r42
    public void QVd7WzeM() {
        MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) this.AAWjF6fH;
        MediaCodec mediaCodec = (MediaCodec) this.ADIKda;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && khwfzl != null) {
                khwfzl.nccOKIk2y(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && khwfzl != null) {
                khwfzl.nccOKIk2y(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // defpackage.MediaCodec_r42
    public void UgSSdblux(Bundle bundle) {
        ((MediaCodec) this.ADIKda).setParameters(bundle);
    }

    @Override // defpackage.MediaCodec_r42
    public void VqSO4Lt(int i, long j) {
        ((MediaCodec) this.ADIKda).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.MediaCodec_r42
    public ByteBuffer YjE2wtb2(int i) {
        return ((MediaCodec) this.ADIKda).getInputBuffer(i);
    }

    @Override // defpackage.MediaCodec_r42
    public ByteBuffer ezDzCv6(int i) {
        return ((MediaCodec) this.ADIKda).getOutputBuffer(i);
    }

    @Override // defpackage.MediaCodec_r42
    public void f6rOkeW(ArrayList arrayList) {
        ((MediaCodec) this.ADIKda).subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.MediaCodec_r42
    public MediaFormat l844Z() {
        return ((MediaCodec) this.ADIKda).getOutputFormat();
    }

    @Override // defpackage.MediaCodec_r42
    public void pCMOplmOO(int i, MediaCodec_ks1 ks1Var, long j, int i2) {
        ((MediaCodec) this.ADIKda).queueSecureInputBuffer(i, 0, ks1Var.ADIKda, j, i2);
    }

    @Override // defpackage.MediaCodec_r42
    public void qLct9R1Ik() {
        ((MediaCodec) this.ADIKda).detachOutputSurface();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    public MLInfer_uJAF4F rj2oTU(Activity activity, Analytics_js1 js1Var) {
        Bundle bundle;
        String string;
        Collection collection;
        PackageInfo packageInfo;
        List<Rect> boundingRects;
        js1Var.getClass();
        Application application = (Application) this.ADIKda;
        boolean Ads_z = false;
        boolean z2 = EffectDef_lpDEzQ097.Je7HgT() || new ArrayList().contains(EffectDef_dw.nATouEU(application.getApplicationContext()));
        MLInfer_uJAF4F ujaf4f = new MLInfer_uJAF4F(10);
        ujaf4f.LyrUgTu = Collections.EMPTY_MAP;
        ujaf4f.qLct9R1Ik = Collections.EMPTY_LIST;
        if (TextUtils.isEmpty(null)) {
            try {
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), Token.CATCH).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            string = bundle != null ? bundle.getString("com.google.android.gms.ads.APPLICATION_ID") : null;
            if (TextUtils.isEmpty(string)) {
                throw new ft0(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"Ads_ca-app-pub-0000000000000000~0000000000\">");
            }
        } else {
            string = null;
        }
        ujaf4f.AAWjF6fH = string;
        if (z2) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(yp.ADIKda);
            collection = arrayList;
        } else {
            collection = Collections.EMPTY_LIST;
        }
        ujaf4f.qLct9R1Ik = collection;
        ujaf4f.LyrUgTu = ((ce280h) this.AAWjF6fH).f6rOkeW();
        ujaf4f.yzolvGg = Boolean.FALSE;
        ujaf4f.ETXmI = Locale.getDefault().toLanguageTag();
        WorkMgr_w0 w0Var = new WorkMgr_w0((char) 0, 22);
        w0Var.AAWjF6fH = 1;
        int i = Build.VERSION.SDK_INT;
        w0Var.ETXmI = Integer.valueOf(i);
        w0Var.QVd7WzeM = Build.MODEL;
        w0Var.AAWjF6fH = 2;
        ujaf4f.QVd7WzeM = w0Var;
        Configuration configuration = application.getResources().getConfiguration();
        application.getResources().getConfiguration();
        UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(14, Ads_z);
        Object obj = Collections.EMPTY_LIST;
        ktuo5n5xh.yzolvGg = obj;
        ktuo5n5xh.AAWjF6fH = Integer.valueOf(configuration.screenWidthDp);
        ktuo5n5xh.QVd7WzeM = Integer.valueOf(configuration.screenHeightDp);
        ktuo5n5xh.ETXmI = Double.valueOf(application.getResources().getDisplayMetrics().density);
        if (i >= 28) {
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout != null) {
                displayCutout.getSafeInsetBottom();
                obj = new ArrayList();
                boundingRects = displayCutout.getBoundingRects();
                for (Rect rect : boundingRects) {
                    if (rect != null) {
                        zq zqVar = new zq();
                        zqVar.whjgU = Integer.valueOf(rect.left);
                        zqVar.ezDzCv6 = Integer.valueOf(rect.right);
                        zqVar.f6rOkeW = Integer.valueOf(rect.top);
                        zqVar.ul9uLJUM = Integer.valueOf(rect.bottom);
                        obj.add(zqVar);
                    }
                }
            }
        }
        ktuo5n5xh.yzolvGg = obj;
        ujaf4f.wZgCypW = ktuo5n5xh;
        try {
            packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(7);
        m1A8Hm7.AAWjF6fH = application.getPackageName();
        CharSequence applicationLabel = application.getPackageManager().getApplicationLabel(application.getApplicationInfo());
        m1A8Hm7.QVd7WzeM = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            m1A8Hm7.ETXmI = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        ujaf4f.K9OlLG = m1A8Hm7;
        ujaf4f.VqSO4Lt = new to(2);
        return ujaf4f;
    }

    @Override // defpackage.zrkgli9
    public w42 ul9uLJUM() {
        w42 ul9uLJUM = ((rz1) this.ADIKda).ul9uLJUM();
        UI_c30 c30Var = new UI_c30(13, this);
        ul9uLJUM.getClass();
        return ul9uLJUM.UgSSdblux(nOrPDso.f6rOkeW, c30Var);
    }

    @Override // defpackage.MediaCodec_r42
    public void wZgCypW(int i, int i2, int i3, long j) {
        ((MediaCodec) this.ADIKda).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.MediaCodec_r42
    public int whjgU() {
        return ((MediaCodec) this.ADIKda).dequeueInputBuffer(0L);
    }

    public MediaCodec_wx1(Application application, ce280h ce280hVar) {
        this.ADIKda = application;
        this.AAWjF6fH = ce280hVar;
    }

    public MediaCodec_wx1(MediaCodec mediaCodec, MediaCodec_khwFzL khwfzl) {
        boolean addMediaCodec;
        this.ADIKda = mediaCodec;
        this.AAWjF6fH = khwfzl;
        if (Build.VERSION.SDK_INT < 35 || khwfzl == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) khwfzl.QVd7WzeM;
        if (loudnessCodecController != null) {
            addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            if (!addMediaCodec) {
                return;
            }
        }
        PoseTrack_ATPsxy9L.QsFrG(((HashSet) khwfzl.AAWjF6fH).add(mediaCodec));
    }
}
