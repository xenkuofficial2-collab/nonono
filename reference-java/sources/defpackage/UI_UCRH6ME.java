package defpackage;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Supplier;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public class UI_UCRH6ME implements LEYyc0cf, aeJj2uU, e5Ajv, xN5HsWy5r, osvhnIn, m6fd1, INDktqpx, o32, m32, z0, vCWrI7s, rq, dPByL, tg1, h30 {
    public static UI_UCRH6ME QVd7WzeM;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public static final HD8eqgbgE ETXmI = new HD8eqgbgE(0, 0, 0, false, false);
    public static final UI_UCRH6ME yzolvGg = new UI_UCRH6ME(1, new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});

    public UI_UCRH6ME(int i) {
        this.ADIKda = i;
        switch (i) {
            case 9:
                this.AAWjF6fH = new vu2EyTO(new G8BXUPk[16]);
                break;
        }
    }

    public static synchronized UI_UCRH6ME AAWjF6fH() {
        UI_UCRH6ME ucrh6me;
        synchronized (UI_UCRH6ME.class) {
            try {
                if (QVd7WzeM == null) {
                    QVd7WzeM = new UI_UCRH6ME(0);
                }
                ucrh6me = QVd7WzeM;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ucrh6me;
    }

    @Override // defpackage.e5Ajv
    public void ADIKda(int i, Object obj) {
        if (i == 6 || i == 7 || i == 8) {
        }
        ((ProfileInstallReceiver) this.AAWjF6fH).setResultCode(i);
    }

    @Override // defpackage.LEYyc0cf
    public void ETXmI(OeH2scV0n oeH2scV0n) {
        ((GLRender_qcMlACWN) this.AAWjF6fH).YjE2wtb2.post(new yXJDR7(11, oeH2scV0n));
    }

    @Override // defpackage.hKeKKE8J
    public long HFMOOd6dn(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((UI_ktUO5n5xH) this.AAWjF6fH).HFMOOd6dn(dr4CJZP, dr4CJZP2, dr4CJZP3);
    }

    @Override // defpackage.vCWrI7s
    public void K9OlLG(w91 w91Var) {
        ((v93Itrtl) this.AAWjF6fH).f6rOkeW();
    }

    public void LjzdkTaiR(BemFWjc bemFWjc) {
        bemFWjc.getClass();
        PoseTrack_fPHcPXCO fphcpxco = (PoseTrack_fPHcPXCO) this.AAWjF6fH;
        if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
            fphcpxco.resumeWith(bemFWjc);
        }
    }

    public void LyrUgTu() {
        View view = (View) this.AAWjF6fH;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP O6GpiiET(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((UI_ktUO5n5xH) this.AAWjF6fH).O6GpiiET(j, dr4CJZP, dr4CJZP2, dr4CJZP3);
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP QVd7WzeM(long j, Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((UI_ktUO5n5xH) this.AAWjF6fH).QVd7WzeM(j, dr4CJZP, dr4CJZP2, dr4CJZP3);
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        l9r0jK l9r0jk = (l9r0jK) this.AAWjF6fH;
        List list = (List) obj;
        int f6rOkeW = l9r0jk.whjgU.f6rOkeW();
        ArrayList UgSSdblux = l9r0jk.UgSSdblux();
        int size = UgSSdblux.size();
        int i = 0;
        while (i < size) {
            Object obj2 = UgSSdblux.get(i);
            i++;
            File file = (File) obj2;
            if (!list.contains(file.getName()) && l9r0jK.whjgU(file, true) != f6rOkeW) {
                l9r0jK.pCMOplmOO(file);
            }
        }
    }

    public void efpUr() {
        View view;
        View view2 = (View) this.AAWjF6fH;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new Graphics_lLZOWzJQI(21, view));
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        Context context = ((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), Token.CATCH).metaData;
            if (bundle == null) {
                return null;
            }
            return bundle.getString("local_testing_dir");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // defpackage.tg1
    /* renamed from: f6rOkeW */
    public /* synthetic */ th1 mo0f6rOkeW() {
        AtomicInteger atomicInteger = rs.YjE2wtb2;
        return new zd1((byte[]) this.AAWjF6fH);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 8:
                String packageName = ((Context) ((fEPHY8l) this.AAWjF6fH).get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                Analytics_hLre3N.HFMOOd6dn("Cannot return null from a non-@Nullable @Provides method");
                return null;
            default:
                return new l8pw8((pTk0s0) ((J64n9) this.AAWjF6fH).get());
        }
    }

    public void kYyJL6z(long j, float f) {
        aj7olK rGxYDgGQl = ((UI_un0) this.AAWjF6fH).rGxYDgGQl();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        rGxYDgGQl.K9OlLG(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        rGxYDgGQl.ezDzCv6(f);
        rGxYDgGQl.K9OlLG(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void l844Z(OEaAD oEaAD, int i) {
        ((UI_un0) this.AAWjF6fH).rGxYDgGQl().ul9uLJUM(oEaAD, i);
    }

    public void nccOKIk2y(boolean Ads_z) {
        UI_AcNHaVO acNHaVO = (UI_AcNHaVO) ((WorkMgr_kKz4q) ((UI_ld9AgrP2i) this.AAWjF6fH).AAWjF6fH).QVd7WzeM;
        if (acNHaVO.QVd7WzeM != Ads_z) {
            if (acNHaVO.AAWjF6fH != null) {
                nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
                UI_jbPmA jbpma = acNHaVO.AAWjF6fH;
                f6rOkeW.getClass();
                EffectDef_merbN6e.v1apS(jbpma, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = f6rOkeW.f6rOkeW;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    f6rOkeW.whjgU.remove(jbpma);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            acNHaVO.QVd7WzeM = Ads_z;
            if (Ads_z) {
                UI_AcNHaVO.f6rOkeW(acNHaVO.ADIKda, nJkLoz.f6rOkeW().ezDzCv6());
            }
        }
    }

    public void pCMOplmOO(float f, float f2, float f3, float f4, int i) {
        ((UI_un0) this.AAWjF6fH).rGxYDgGQl().wZgCypW(f, f2, f3, f4, i);
    }

    public void qLct9R1Ik(float f, float f2, float f3, float f4) {
        UI_un0 un0Var = (UI_un0) this.AAWjF6fH;
        aj7olK rGxYDgGQl = un0Var.rGxYDgGQl();
        float intBitsToFloat = Float.intBitsToFloat((int) (un0Var.kYyJL6z() >> 32)) - (f3 + f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (un0Var.kYyJL6z() & 4294967295L)) - (f4 + f2);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) < TimelineKeyframeEngine.ezDzCv6 || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) < TimelineKeyframeEngine.ezDzCv6) {
            Wk35dzA.f6rOkeW("Width and height must be greater than or equal to zero");
        }
        un0Var.rDKpR1(floatToRawIntBits);
        rGxYDgGQl.K9OlLG(f, f2);
    }

    public void rGxYDgGQl(View view, int i, boolean Ads_z) {
        ((AutofillManager) this.AAWjF6fH).notifyViewVisibilityChanged(view, i, Ads_z);
    }

    public String toString() {
        switch (this.ADIKda) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public void u7AVZt5(float f, float f2, long j) {
        aj7olK rGxYDgGQl = ((UI_un0) this.AAWjF6fH).rGxYDgGQl();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        rGxYDgGQl.K9OlLG(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        rGxYDgGQl.whjgU(f, f2);
        rGxYDgGQl.K9OlLG(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        switch (this.ADIKda) {
            case 20:
                return new Ads_rg0(21, (MLInfer_uJAF4F) ((MLInfer_uJAF4F) this.AAWjF6fH).AAWjF6fH);
            default:
                return new ce280h((Application) ((MediaCodec_q20) this.AAWjF6fH).AAWjF6fH);
        }
    }

    @Override // defpackage.hKeKKE8J
    public Dr4CJZP v1apS(Dr4CJZP dr4CJZP, Dr4CJZP dr4CJZP2, Dr4CJZP dr4CJZP3) {
        return ((UI_ktUO5n5xH) this.AAWjF6fH).v1apS(dr4CJZP, dr4CJZP2, dr4CJZP3);
    }

    @Override // defpackage.dPByL
    public void wDcZsq(kYvkGUN kyvkgun) {
        try {
            ((nk) this.AAWjF6fH).rGxYDgGQl(kyvkgun.UgSSdblux());
        } catch (RemoteException unused) {
            s90.l844Z();
        }
    }

    public void wG8XtF(float f, float f2) {
        ((UI_un0) this.AAWjF6fH).rGxYDgGQl().K9OlLG(f, f2);
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo303wZgCypW(Object obj) {
        switch (this.ADIKda) {
            case 25:
                s90.f6rOkeW("Releasing engine reference.");
                ((vi) this.AAWjF6fH).l844Z.qLct9R1Ik();
                break;
            case 28:
                ((j10) obj).Dvw0y((Ads_q90) this.AAWjF6fH);
                break;
            default:
                ((a20) obj).Jtx7w0m((xy) this.AAWjF6fH);
                break;
        }
    }

    @Override // defpackage.osvhnIn, defpackage.hKeKKE8J
    public boolean whjgU() {
        ((UI_ktUO5n5xH) this.AAWjF6fH).getClass();
        return false;
    }

    public KeyListener yzolvGg(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((WorkMgr_kKz4q) ((UI_ld9AgrP2i) this.AAWjF6fH).AAWjF6fH).getClass();
        if (keyListener instanceof UI_W4rBK) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new UI_W4rBK(keyListener);
    }

    @Override // defpackage.z0
    public File f6rOkeW() {
        return (File) this.AAWjF6fH;
    }

    public /* synthetic */ UI_UCRH6ME(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
    }

    public UI_UCRH6ME(vi viVar) {
        this.ADIKda = 25;
        Objects.requireNonNull(viVar);
        this.AAWjF6fH = viVar;
    }

    public UI_UCRH6ME(final OeH2scV0n oeH2scV0n) {
        this.ADIKda = 15;
        ThreadLocal withInitial = ThreadLocal.withInitial(new Supplier() { // from class: FdsxW
            @Override // java.util.function.Supplier
            public final Object get() {
                return OeH2scV0n.this.f6rOkeW();
            }
        });
        withInitial.getClass();
        this.AAWjF6fH = withInitial;
    }

    public /* synthetic */ UI_UCRH6ME(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public UI_UCRH6ME(Graphics_hsVucIx hsvucix) {
        this.ADIKda = 3;
        this.AAWjF6fH = new UI_ld9AgrP2i(hsvucix);
    }

    public UI_UCRH6ME(Graphics_lLZOWzJQI llzowzjqi) {
        this.ADIKda = 10;
        this.AAWjF6fH = new CopyOnWriteArrayList();
        new HashMap();
    }

    public UI_UCRH6ME(float f, float f2, Dr4CJZP dr4CJZP) {
        zueg7c qv0Var;
        this.ADIKda = 16;
        int[] iArr = jltb8.f6rOkeW;
        if (dr4CJZP != null) {
            qv0Var = new Ads_rg0(f, f2, dr4CJZP);
        } else {
            qv0Var = new GLRender_qv0(f, f2);
        }
        this.AAWjF6fH = new UI_ktUO5n5xH(qv0Var);
    }
}
