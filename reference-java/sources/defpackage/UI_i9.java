package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.graphics.Rect;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class UI_i9 extends Thread {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public final WorkMgr_w0 ETXmI;
    public final int K9OlLG;
    public final boolean LjzdkTaiR;
    public final int LyrUgTu;
    public final String O6GpiiET;
    public final Object QVd7WzeM;
    public final int VqSO4Lt;
    public final int qLct9R1Ik;
    public final int rGxYDgGQl;
    public final int rj2oTU;
    public final boolean v1apS;
    public final int wZgCypW;
    public final int yzolvGg;

    public UI_i9() {
        WorkMgr_w0 w0Var = new WorkMgr_w0(18, (byte) 0);
        this.ADIKda = false;
        this.AAWjF6fH = false;
        this.ETXmI = w0Var;
        this.QVd7WzeM = new Object();
        this.LyrUgTu = ((Long) td.ul9uLJUM.udFZ2CUi()).intValue();
        this.wZgCypW = ((Long) td.f6rOkeW.udFZ2CUi()).intValue();
        this.K9OlLG = ((Long) td.l844Z.udFZ2CUi()).intValue();
        this.VqSO4Lt = ((Long) td.ezDzCv6.udFZ2CUi()).intValue();
        qc qcVar = PoseTrack_tc.hRCPsn;
        g5 g5Var = g5.l844Z;
        this.qLct9R1Ik = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
        qc qcVar2 = PoseTrack_tc.ZcicS;
        Ads_sc scVar = g5Var.ezDzCv6;
        this.rj2oTU = ((Integer) scVar.f6rOkeW(qcVar2)).intValue();
        this.rGxYDgGQl = ((Integer) scVar.f6rOkeW(PoseTrack_tc.vw9q9qHLp)).intValue();
        this.yzolvGg = ((Long) td.UgSSdblux.udFZ2CUi()).intValue();
        this.O6GpiiET = (String) scVar.f6rOkeW(PoseTrack_tc.ofb4fG);
        this.v1apS = ((Boolean) scVar.f6rOkeW(PoseTrack_tc.Wfzx5PyIL)).booleanValue();
        this.LjzdkTaiR = ((Boolean) scVar.f6rOkeW(PoseTrack_tc.jaf6vzc1U)).booleanValue();
        ((Boolean) scVar.f6rOkeW(PoseTrack_tc.s58UT5AXy)).getClass();
        setName("ContentFetchTask");
    }

    public final tmR69jjw0 f6rOkeW(View view, e9 e9Var) {
        if (view == null) {
            return new tmR69jjw0(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new tmR69jjw0(this, 0, 0);
            }
            e9Var.ezDzCv6(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new tmR69jjw0(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof UI_zs)) {
            WebView webView = (WebView) view;
            synchronized (e9Var.HFMOOd6dn) {
                e9Var.yzolvGg++;
            }
            webView.post(new WorkMgr_Kbtp3P(this, e9Var, webView, globalVisibleRect));
            return new tmR69jjw0(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new tmR69jjw0(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            tmR69jjw0 f6rOkeW = f6rOkeW(viewGroup.getChildAt(i3), e9Var);
            i += f6rOkeW.whjgU;
            i2 += f6rOkeW.ezDzCv6;
        }
        return new tmR69jjw0(this, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r4.importance != 100) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r3.inKeyguardRestrictedInputMode() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r0 = (android.os.PowerManager) r0.getSystemService("power");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        if (r0 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r0.isScreenOn() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        r0 = defpackage.h32.YjE2wtb2.HFMOOd6dn.yzolvGg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r0 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
    
        r1 = defpackage.s90.whjgU;
        defpackage.s90.ezDzCv6("ContentFetchThread: Ads_no activity. Sleeping.");
        whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0084, code lost:
    
        if (r0.getWindow() == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008e, code lost:
    
        if (r0.getWindow().getDecorView() == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0090, code lost:
    
        r2 = r0.getWindow().getDecorView().findViewById(android.R.id.content);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a1, code lost:
    
        defpackage.h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ContentFetchTask.extractContent", r0);
        r1 = defpackage.s90.whjgU;
        defpackage.s90.ezDzCv6("Failed getting root view Ads_of activity. Content not extracted.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00ee, code lost:
    
        r0 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x007e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00df, code lost:
    
        r1 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
        defpackage.h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ContentFetchTask.run", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6 A[EXC_TOP_SPLITTER, LOOP:2: B:37:0x00f6->B:44:0x00f6, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        View view;
        Application application;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        while (true) {
            try {
                JFQRMx jFQRMx = h32.YjE2wtb2.HFMOOd6dn;
                synchronized (jFQRMx.QVd7WzeM) {
                    try {
                        Ads_f9 f9Var = (Ads_f9) jFQRMx.ETXmI;
                        view = null;
                        application = f9Var != null ? f9Var.AAWjF6fH : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (application != null) {
                    ActivityManager activityManager = (ActivityManager) application.getSystemService("activity");
                    KeyguardManager keyguardManager = (KeyguardManager) application.getSystemService("keyguard");
                    if (activityManager != null && keyguardManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (Process.myPid() == next.pid) {
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ContentFetchTask.isInForeground", th2);
            }
            int i = s90.whjgU;
            s90.ezDzCv6("ContentFetchTask: sleeping");
            whjgU();
            Thread.sleep(this.yzolvGg * 1000);
            obj = this.QVd7WzeM;
            synchronized (obj) {
                while (this.AAWjF6fH) {
                    try {
                        int i2 = s90.whjgU;
                        s90.ezDzCv6("ContentFetchTask: waiting");
                        obj.wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        if (view != null) {
            view.post(new Graphics_d10(this, view, false, 19));
        }
        Thread.sleep(this.yzolvGg * 1000);
        obj = this.QVd7WzeM;
        synchronized (obj) {
        }
    }

    public final void whjgU() {
        synchronized (this.QVd7WzeM) {
            this.AAWjF6fH = true;
            StringBuilder sb = new StringBuilder(40);
            sb.append("ContentFetchThread: paused, pause = true");
            String sb2 = sb.toString();
            int i = s90.whjgU;
            s90.ezDzCv6(sb2);
        }
    }
}
