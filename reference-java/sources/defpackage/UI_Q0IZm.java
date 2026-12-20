package defpackage;

import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.work.Worker;
import com.eureka.keytools.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import dalvik.system.DexClassLoader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes2.dex */
public final class UI_Q0IZm implements Runnable {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public UI_Q0IZm(dRugPjMm drugpjmm, rBAhuwn rbahuwn) {
        this.ADIKda = 13;
        this.AAWjF6fH = rbahuwn;
    }

    private final void ezDzCv6() {
        boolean Ads_z;
        z5 z5Var = (z5) this.AAWjF6fH;
        if (z5Var.whjgU != null) {
            return;
        }
        synchronized (z5.ezDzCv6) {
            if (z5Var.whjgU != null) {
                return;
            }
            boolean z2 = false;
            try {
                Ads_z = ((Boolean) PoseTrack_tc.njk9p.udFZ2CUi()).booleanValue();
            } catch (IllegalStateException unused) {
                Ads_z = false;
            }
            if (Ads_z) {
                try {
                    z5.ul9uLJUM = mu0.f6rOkeW(((z5) this.AAWjF6fH).f6rOkeW.f6rOkeW, "ADSHIELD");
                } catch (Throwable unused2) {
                }
            }
            z2 = Ads_z;
            ((z5) this.AAWjF6fH).whjgU = Boolean.valueOf(z2);
            z5.ezDzCv6.open();
        }
    }

    private final void ul9uLJUM() {
        Ads_f9 f9Var = (Ads_f9) this.AAWjF6fH;
        synchronized (f9Var.QVd7WzeM) {
            if (f9Var.ETXmI.get() && f9Var.yzolvGg) {
                f9Var.ETXmI.set(false);
                int i = s90.whjgU;
                s90.ezDzCv6("App went background");
                ArrayList arrayList = f9Var.LyrUgTu;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    try {
                        ((g9) obj).rinpGNjq6(false);
                    } catch (Exception unused) {
                        s90.l844Z();
                    }
                }
            } else {
                int i3 = s90.whjgU;
                s90.ezDzCv6("App Net_is still foreground");
            }
        }
    }

    private final void whjgU() {
        UI_y5 y5Var = (UI_y5) this.AAWjF6fH;
        synchronized (y5Var.LjzdkTaiR) {
            if (y5Var.kYyJL6z) {
                return;
            }
            y5Var.kYyJL6z = true;
            try {
                y5Var.ETXmI();
            } catch (Exception e) {
                ((UI_y5) this.AAWjF6fH).LyrUgTu.ezDzCv6(2023, -1L, e);
            }
            UI_y5 y5Var2 = (UI_y5) this.AAWjF6fH;
            synchronized (y5Var2.LjzdkTaiR) {
                y5Var2.kYyJL6z = false;
            }
        }
    }

    public DataModel_WJqja f6rOkeW() {
        WorkMgr_toYETLi3w toyetli3w = (WorkMgr_toYETLi3w) this.AAWjF6fH;
        DataModel_WJqja wJqja = new DataModel_WJqja();
        Cursor yzolvGg = toyetli3w.f6rOkeW.yzolvGg(new ka1("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 2));
        while (yzolvGg.moveToNext()) {
            try {
                wJqja.add(Integer.valueOf(yzolvGg.getInt(0)));
            } finally {
            }
        }
        yzolvGg.close();
        DataModel_WJqja ezDzCv6 = MediaCodec_L8WylxF6.ezDzCv6(wJqja);
        if (ezDzCv6.ADIKda.isEmpty()) {
            return ezDzCv6;
        }
        if (((WorkMgr_toYETLi3w) this.AAWjF6fH).HFMOOd6dn == null) {
            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
            return null;
        }
        iIivHb iiivhb = ((WorkMgr_toYETLi3w) this.AAWjF6fH).HFMOOd6dn;
        if (iiivhb != null) {
            iiivhb.f6rOkeW();
            return ezDzCv6;
        }
        Analytics_hLre3N.wZgCypW("Required value was null.");
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean f6rOkeW;
        Set set;
        Object obj;
        dFMsijD dfmsijd;
        MediaCodec_yw1 yw1Var;
        int i = 4;
        switch (this.ADIKda) {
            case 0:
                Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) this.AAWjF6fH;
                x1yof7a.removeCallbacks(this);
                MotionEvent motionEvent = x1yof7a.qKXwb9;
                if (motionEvent != null) {
                    r8 = motionEvent.getToolType(0) == 3 ? 1 : 0;
                    int actionMasked = motionEvent.getActionMasked();
                    if (r8 != 0) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    x1yof7a.lfEweIeJ(motionEvent, (actionMasked == 7 || actionMasked == 9) ? 7 : 2, x1yof7a.hnbcH, false);
                    return;
                }
                return;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) ((WorkMgr_ODfsaj) this.AAWjF6fH).AAWjF6fH;
                int i2 = bottomSheetBehavior.IexGxNR;
                if (i2 != 2 || i2 == 0) {
                    return;
                }
                bottomSheetBehavior.IexGxNR = 0;
                return;
            case 2:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case 3:
                Net_tKiDvJSY tkidvjsy = (Net_tKiDvJSY) this.AAWjF6fH;
                synchronized (tkidvjsy) {
                    f6rOkeW = tkidvjsy.f6rOkeW();
                    if (f6rOkeW) {
                        synchronized (tkidvjsy) {
                            tkidvjsy.whjgU = true;
                        }
                    }
                }
                if (f6rOkeW) {
                    xSxnOPZ ezDzCv6 = tkidvjsy.K9OlLG.ezDzCv6();
                    tkidvjsy.wZgCypW.getClass();
                    if (new Date(System.currentTimeMillis()).before(ezDzCv6.whjgU)) {
                        tkidvjsy.pCMOplmOO();
                        return;
                    }
                    Net_H9416mMY h9416mMY = (Net_H9416mMY) tkidvjsy.AAWjF6fH;
                    w42 ul9uLJUM = h9416mMY.ul9uLJUM();
                    w42 ezDzCv62 = h9416mMY.ezDzCv6();
                    w42 UgSSdblux = PoseTrack_RG1xsfDXV.v1apS(ul9uLJUM, ezDzCv62).UgSSdblux(tkidvjsy.HFMOOd6dn, new Net_RFYrcIjg(r8, tkidvjsy, ul9uLJUM, ezDzCv62));
                    PoseTrack_RG1xsfDXV.v1apS(UgSSdblux).l844Z(tkidvjsy.HFMOOd6dn, new MLInfer_ZNhSUO(tkidvjsy, i, UgSSdblux));
                    return;
                }
                return;
            case 4:
                ((UI_sOg85vFic) this.AAWjF6fH).yzolvGg.onDismiss(null);
                return;
            case 5:
                ((v01) this.AAWjF6fH).whjgU();
                throw null;
            case 6:
                ReentrantReadWriteLock.ReadLock readLock = ((WorkMgr_toYETLi3w) this.AAWjF6fH).f6rOkeW.pCMOplmOO.readLock();
                readLock.getClass();
                readLock.lock();
                try {
                    try {
                    } catch (Throwable th) {
                        readLock.unlock();
                        throw th;
                    }
                } catch (SQLiteException unused) {
                    set = u3kuG.ADIKda;
                } catch (IllegalStateException unused2) {
                    set = u3kuG.ADIKda;
                }
                if (((WorkMgr_toYETLi3w) this.AAWjF6fH).f6rOkeW() && ((WorkMgr_toYETLi3w) this.AAWjF6fH).l844Z.compareAndSet(true, false) && !((WorkMgr_toYETLi3w) this.AAWjF6fH).f6rOkeW.pCMOplmOO().K9OlLG().ADIKda()) {
                    bY81JwVKU K9OlLG = ((WorkMgr_toYETLi3w) this.AAWjF6fH).f6rOkeW.pCMOplmOO().K9OlLG();
                    K9OlLG.whjgU();
                    try {
                        set = f6rOkeW();
                        K9OlLG.ETXmI();
                        readLock.unlock();
                        if (set.isEmpty()) {
                            return;
                        }
                        WorkMgr_toYETLi3w toyetli3w = (WorkMgr_toYETLi3w) this.AAWjF6fH;
                        synchronized (toyetli3w.ADIKda) {
                            Iterator it = toyetli3w.ADIKda.iterator();
                            while (true) {
                                jyhbUyLBI jyhbuylbi = (jyhbUyLBI) it;
                                if (jyhbuylbi.hasNext()) {
                                    ((jwz0zw7) ((Map.Entry) jyhbuylbi.next()).getValue()).f6rOkeW(set);
                                }
                            }
                        }
                        return;
                    } finally {
                        K9OlLG.ul9uLJUM();
                    }
                }
                readLock.unlock();
                return;
            case 7:
                synchronized (((mmc3gh) this.AAWjF6fH).f6rOkeW) {
                    obj = ((mmc3gh) this.AAWjF6fH).ul9uLJUM;
                    ((mmc3gh) this.AAWjF6fH).ul9uLJUM = mmc3gh.ADIKda;
                }
                mmc3gh mmc3ghVar = (mmc3gh) this.AAWjF6fH;
                UTI8g2KyD.efpUr().ezDzCv6.getClass();
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.VqSO4Lt("Cannot invoke ", "setValue", " on a background thread"));
                }
                mmc3ghVar.l844Z++;
                mmc3ghVar.ezDzCv6 = obj;
                if (mmc3ghVar.UgSSdblux) {
                    mmc3ghVar.HFMOOd6dn = true;
                    return;
                }
                mmc3ghVar.UgSSdblux = true;
                do {
                    mmc3ghVar.HFMOOd6dn = false;
                    iI1ULsLBU ii1ulslbu = mmc3ghVar.whjgU;
                    ii1ulslbu.getClass();
                    H6761i h6761i = new H6761i(ii1ulslbu);
                    ii1ulslbu.QVd7WzeM.put(h6761i, Boolean.FALSE);
                    while (h6761i.hasNext()) {
                        mmc3ghVar.f6rOkeW((uUpelpPXm) ((Map.Entry) h6761i.next()).getValue());
                        if (mmc3ghVar.HFMOOd6dn) {
                        }
                    }
                } while (mmc3ghVar.HFMOOd6dn);
                mmc3ghVar.UgSSdblux = false;
                return;
            case 8:
                Worker worker = (Worker) this.AAWjF6fH;
                try {
                    worker.yzolvGg.AAWjF6fH(worker.doWork());
                    return;
                } catch (Throwable th2) {
                    worker.yzolvGg.QVd7WzeM(th2);
                    return;
                }
            case 9:
                WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.AAWjF6fH;
                WorkMgr_JfxwV jfxwV = vcfgrxq.ETXmI;
                try {
                    try {
                        Vrbos vrbos = (Vrbos) vcfgrxq.u7AVZt5.get();
                        if (vrbos == null) {
                            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                            int i3 = WorkMgr_vCFGrxQ.efpUr;
                            String str = jfxwV.ezDzCv6;
                            wDcZsq.getClass();
                        } else {
                            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                            int i4 = WorkMgr_vCFGrxQ.efpUr;
                            String str2 = jfxwV.ezDzCv6;
                            vrbos.toString();
                            wDcZsq2.getClass();
                            vcfgrxq.wZgCypW = vrbos;
                        }
                    } catch (Throwable th3) {
                        vcfgrxq.whjgU();
                        throw th3;
                    }
                } catch (InterruptedException | ExecutionException unused3) {
                    DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                    int i5 = WorkMgr_vCFGrxQ.efpUr;
                    wDcZsq3.getClass();
                } catch (CancellationException unused4) {
                    DepthMeshTextureRenderer wDcZsq4 = DepthMeshTextureRenderer.wDcZsq();
                    int i6 = WorkMgr_vCFGrxQ.efpUr;
                    wDcZsq4.getClass();
                }
                vcfgrxq.whjgU();
                return;
            case 10:
                ((sm6AP4URp) this.AAWjF6fH).l844Z();
                return;
            case 11:
                l79ozV l79ozv = ((sm6AP4URp) ((gUgBW1mY) this.AAWjF6fH).AAWjF6fH).AAWjF6fH;
                l79ozv.ezDzCv6(l79ozv.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 12:
                ((dtIRv5X2) this.AAWjF6fH).K9OlLG.whjgU(new NmSZyOoG(4, null, null));
                return;
            case 13:
                throw null;
            case 14:
                UI_wm1 wm1Var = (UI_wm1) this.AAWjF6fH;
                Thread.currentThread();
                wm1Var.getClass();
                wm1Var.pyd8GKq();
                return;
            case 15:
                nMQlWfB nmqlwfb = (nMQlWfB) this.AAWjF6fH;
                if (!nmqlwfb.l844Z.efpUr || Build.VERSION.SDK_INT < 32 || (dfmsijd = nmqlwfb.HFMOOd6dn) == null || !dfmsijd.ADIKda || (yw1Var = nmqlwfb.f6rOkeW) == null) {
                    return;
                }
                yw1Var.wZgCypW.ezDzCv6(10, null).f6rOkeW();
                return;
            case 16:
                Ads_pkIr2G pkir2g = (Ads_pkIr2G) this.AAWjF6fH;
                if (pkir2g.K9OlLG) {
                    pkir2g.QVd7WzeM.finish();
                    return;
                }
                return;
            case 17:
                ((ImoVNI) this.AAWjF6fH).ADIKda.f6rOkeW();
                return;
            case 18:
                GNFWC3 gnfwc3 = (GNFWC3) this.AAWjF6fH;
                gnfwc3.yzolvGg--;
                return;
            case 19:
                mL4GZHE9D ml4gzhe9d = (mL4GZHE9D) this.AAWjF6fH;
                ml4gzhe9d.ADIKda.postVsyncCallback(ml4gzhe9d);
                return;
            case 20:
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) this.AAWjF6fH;
                Activity activity = (Activity) m1A8Hm7.AAWjF6fH;
                View view = (View) m1A8Hm7.ETXmI;
                if (view == null) {
                    return;
                }
                if (activity.isInPictureInPictureMode()) {
                    View view2 = (View) m1A8Hm7.ETXmI;
                    if (view2 == null) {
                        return;
                    }
                    ((Activity) m1A8Hm7.AAWjF6fH).runOnUiThread(new Graphics_d10(m1A8Hm7, 16, view2));
                    return;
                }
                try {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = Math.min(activity.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (PoseTrack_RG1xsfDXV.wDcZsq(activity) * 0.6f));
                        if (activity.getResources().getConfiguration().screenWidthDp > 640) {
                            layoutParams.width = PoseTrack_RG1xsfDXV.kYyJL6z(activity, 640);
                        } else {
                            layoutParams.width = -1;
                        }
                        ((WindowManager) m1A8Hm7.QVd7WzeM).updateViewLayout(view, layoutParams);
                        return;
                    }
                    return;
                } catch (RuntimeException unused5) {
                    return;
                }
            case 21:
                ((p7) this.AAWjF6fH).ezDzCv6(new ft0(4, "Web view timed out."));
                return;
            case 22:
                whjgU();
                return;
            case 23:
                ezDzCv6();
                return;
            case 24:
                ((UI_y6) this.AAWjF6fH).ezDzCv6();
                return;
            case 25:
                r7 r7Var = (r7) this.AAWjF6fH;
                r7Var.getClass();
                try {
                    v6 v6Var = r7Var.f6rOkeW;
                    DexClassLoader dexClassLoader = v6Var.ezDzCv6;
                    byte[] bArr = v6Var.l844Z;
                    String str3 = r7Var.whjgU;
                    v6Var.ul9uLJUM.getClass();
                    byte[] whjgU = i6.whjgU(str3, bArr);
                    Charset charset = i6.f6rOkeW;
                    Class<?> loadClass = dexClassLoader.loadClass(new String(whjgU, charset));
                    if (loadClass != null) {
                        byte[] bArr2 = v6Var.l844Z;
                        String str4 = r7Var.ezDzCv6;
                        r7Var.f6rOkeW.ul9uLJUM.getClass();
                        r7Var.ul9uLJUM = loadClass.getMethod(new String(i6.whjgU(str4, bArr2), charset), r7Var.l844Z);
                    }
                } catch (h6 | ClassNotFoundException | NoSuchMethodException | NullPointerException unused6) {
                } catch (Throwable th4) {
                    r7Var.UgSSdblux.countDown();
                    throw th4;
                }
                r7Var.UgSSdblux.countDown();
                return;
            case 26:
                ((UI_y8) this.AAWjF6fH).ul9uLJUM(3);
                return;
            case 27:
                ul9uLJUM();
                return;
            case 28:
                ((GLRender_OJUnVTXYQ) this.AAWjF6fH).v1apS();
                return;
            default:
                WorkMgr_w0 w0Var = (WorkMgr_w0) this.AAWjF6fH;
                synchronized (w0Var) {
                    try {
                        JFQRMx jFQRMx = (JFQRMx) w0Var.ETXmI;
                        if (jFQRMx.AAWjF6fH) {
                            u8 u8Var = (u8) jFQRMx.QVd7WzeM;
                            byte[] bArr3 = (byte[]) w0Var.QVd7WzeM;
                            s8 s8Var = (s8) u8Var;
                            Parcel ZcicS = s8Var.ZcicS();
                            ZcicS.writeByteArray(bArr3);
                            s8Var.WAs82OgJ(ZcicS, 5);
                            s8 s8Var2 = (s8) ((u8) jFQRMx.QVd7WzeM);
                            Parcel ZcicS2 = s8Var2.ZcicS();
                            ZcicS2.writeInt(0);
                            s8Var2.WAs82OgJ(ZcicS2, 6);
                            u8 u8Var2 = (u8) jFQRMx.QVd7WzeM;
                            int i7 = w0Var.AAWjF6fH;
                            s8 s8Var3 = (s8) u8Var2;
                            Parcel ZcicS3 = s8Var3.ZcicS();
                            ZcicS3.writeInt(i7);
                            s8Var3.WAs82OgJ(ZcicS3, 7);
                            s8 s8Var4 = (s8) ((u8) jFQRMx.QVd7WzeM);
                            Parcel ZcicS4 = s8Var4.ZcicS();
                            ZcicS4.writeIntArray(null);
                            s8Var4.WAs82OgJ(ZcicS4, 4);
                            s8 s8Var5 = (s8) ((u8) jFQRMx.QVd7WzeM);
                            s8Var5.WAs82OgJ(s8Var5.ZcicS(), 3);
                        }
                    } catch (RemoteException unused7) {
                        s90.AAWjF6fH(3);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ UI_Q0IZm(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_Q0IZm(WorkMgr_vCFGrxQ vcfgrxq, String str) {
        this.ADIKda = 9;
        this.AAWjF6fH = vcfgrxq;
    }
}
