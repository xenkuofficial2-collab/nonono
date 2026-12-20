package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class JFQRMx implements y71 {
    public boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    public JFQRMx(int i) {
        this.ADIKda = i;
        switch (i) {
            case 9:
                this.ETXmI = o4.whjgU;
                break;
            case 13:
                this.QVd7WzeM = new Object();
                break;
            default:
                this.QVd7WzeM = new Object();
                this.ETXmI = null;
                this.AAWjF6fH = false;
                break;
        }
    }

    public static JFQRMx l844Z(d21 d21Var) {
        return new JFQRMx(new Billing_jm(14, d21Var));
    }

    public void AAWjF6fH(g9 g9Var) {
        synchronized (this.QVd7WzeM) {
            try {
                if (((Ads_f9) this.ETXmI) == null) {
                    this.ETXmI = new Ads_f9();
                }
                Ads_f9 f9Var = (Ads_f9) this.ETXmI;
                synchronized (f9Var.QVd7WzeM) {
                    f9Var.LyrUgTu.add(g9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void ADIKda(int i) {
        if (this.AAWjF6fH) {
            return;
        }
        this.AAWjF6fH = true;
        wZgCypW(new Ads_q90(i, og0.ezDzCv6(i, ((re0) this.QVd7WzeM).f6rOkeW), "undefined", null, null));
    }

    public void ETXmI(g9 g9Var) {
        synchronized (this.QVd7WzeM) {
            try {
                Ads_f9 f9Var = (Ads_f9) this.ETXmI;
                if (f9Var == null) {
                    return;
                }
                synchronized (f9Var.QVd7WzeM) {
                    f9Var.LyrUgTu.remove(g9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void HFMOOd6dn(b02 b02Var) {
        synchronized (this.QVd7WzeM) {
            try {
                if (((ArrayDeque) this.ETXmI) == null) {
                    this.ETXmI = new ArrayDeque();
                }
                ((ArrayDeque) this.ETXmI).add(b02Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean K9OlLG() {
        synchronized (this.QVd7WzeM) {
            try {
                Ads_f9 f9Var = (Ads_f9) this.ETXmI;
                if (f9Var == null) {
                    return false;
                }
                return f9Var.ETXmI.get();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JFQRMx LyrUgTu(c21 c21Var) {
        c21Var.getClass();
        return new JFQRMx((s21) this.ETXmI, this.AAWjF6fH, c21Var);
    }

    public void QVd7WzeM(w42 w42Var) {
        b02 b02Var;
        synchronized (this.QVd7WzeM) {
            if (((ArrayDeque) this.ETXmI) != null && !this.AAWjF6fH) {
                this.AAWjF6fH = true;
                while (true) {
                    synchronized (this.QVd7WzeM) {
                        try {
                            b02Var = (b02) ((ArrayDeque) this.ETXmI).poll();
                            if (b02Var == null) {
                                this.AAWjF6fH = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    b02Var.f6rOkeW(w42Var);
                }
            }
        }
    }

    public void UgSSdblux(Context context) {
        synchronized (this.QVd7WzeM) {
            try {
                if (!this.AAWjF6fH) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        int i = s90.whjgU;
                        s90.HFMOOd6dn("Can not cast Context to Application");
                        return;
                    }
                    if (((Ads_f9) this.ETXmI) == null) {
                        this.ETXmI = new Ads_f9();
                    }
                    Ads_f9 f9Var = (Ads_f9) this.ETXmI;
                    if (!f9Var.VqSO4Lt) {
                        application.registerActivityLifecycleCallbacks(f9Var);
                        if (context instanceof Activity) {
                            f9Var.f6rOkeW((Activity) context);
                        }
                        f9Var.AAWjF6fH = application;
                        f9Var.qLct9R1Ik = ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.sUIDbO)).longValue();
                        f9Var.VqSO4Lt = true;
                    }
                    this.AAWjF6fH = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List VqSO4Lt(CharSequence charSequence) {
        charSequence.getClass();
        Iterator QVd7WzeM = ((s21) this.ETXmI).QVd7WzeM(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            r21 r21Var = (r21) QVd7WzeM;
            if (!r21Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) r21Var.next());
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        hp0 hp0Var = (hp0) this.ETXmI;
        if (hp0Var.ul9uLJUM()) {
            kp0 kp0Var = (kp0) this.QVd7WzeM;
            hp0Var.l844Z(th);
            hp0Var.whjgU(false);
            kp0Var.f6rOkeW(hp0Var);
            if (this.AAWjF6fH) {
                kp0Var.pCMOplmOO();
            }
        }
    }

    public void ezDzCv6() {
        if (this.AAWjF6fH) {
            FfwSpBk.f6rOkeW((FfwSpBk) this.ETXmI, (daAp3zg) this.QVd7WzeM);
        }
    }

    public boolean f6rOkeW(long j) {
        Object obj;
        List list = (List) ((WorkMgr_kKz4q) this.ETXmI).AAWjF6fH;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (EffectDef_VVuLd.rGxYDgGQl(((xF2UsvG) obj).f6rOkeW, j)) {
                break;
            }
            i++;
        }
        xF2UsvG xf2usvg = (xF2UsvG) obj;
        if (xf2usvg != null) {
            return xf2usvg.pCMOplmOO;
        }
        return false;
    }

    public /* synthetic */ void pCMOplmOO() {
        synchronized (this.ETXmI) {
            try {
                Ads_ca caVar = (Ads_ca) this.QVd7WzeM;
                if (caVar == null) {
                    return;
                }
                caVar.wZgCypW();
                this.QVd7WzeM = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        hp0 hp0Var = (hp0) this.ETXmI;
        hp0Var.whjgU(true);
        kp0 kp0Var = (kp0) this.QVd7WzeM;
        kp0Var.f6rOkeW(hp0Var);
        if (this.AAWjF6fH) {
            kp0Var.pCMOplmOO();
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 4:
                return "SingleSelectionLayout(isStartHandle=" + this.AAWjF6fH + ", crossed=" + whjgU() + ", info=\n\t" + ((ZsGXTw2sM) this.ETXmI) + ')';
            default:
                return super.toString();
        }
    }

    public long ul9uLJUM(TYxuuP tYxuuP, long j, boolean Ads_z, MLInfer_w0AmcI w0amci) {
        FfwSpBk ffwSpBk = (FfwSpBk) this.ETXmI;
        long ezDzCv6 = FfwSpBk.ezDzCv6(ffwSpBk, tYxuuP, j, Ads_z, false, w0amci, false);
        if (!daAp3zg.f6rOkeW(ezDzCv6, (daAp3zg) this.QVd7WzeM)) {
            this.AAWjF6fH = false;
        }
        ffwSpBk.K9OlLG(daAp3zg.ezDzCv6(ezDzCv6) ? g6ImBxL5.QVd7WzeM : g6ImBxL5.AAWjF6fH);
        return ezDzCv6;
    }

    public synchronized void wZgCypW(Ads_q90 q90Var) {
        int i = 1;
        if (true == ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RuFVU)).booleanValue()) {
            i = 3;
        }
        ((pq) this.ETXmI).whjgU(new se0(i, q90Var));
    }

    public khNjx whjgU() {
        ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) this.ETXmI;
        int i = zsGXTw2sM.AAWjF6fH;
        int i2 = zsGXTw2sM.QVd7WzeM;
        return i < i2 ? khNjx.AAWjF6fH : i > i2 ? khNjx.ADIKda : khNjx.QVd7WzeM;
    }

    public Activity yzolvGg() {
        synchronized (this.QVd7WzeM) {
            try {
                Ads_f9 f9Var = (Ads_f9) this.ETXmI;
                if (f9Var == null) {
                    return null;
                }
                return f9Var.ADIKda;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JFQRMx(Context context, int i) {
        this.ADIKda = i;
        switch (i) {
            case 9:
                ExecutorService executorService = o4.whjgU;
                this.ETXmI = executorService;
                executorService.execute(new Graphics_d10(this, 21, context));
                break;
            default:
                this.ETXmI = new Object();
                break;
        }
    }

    public /* synthetic */ JFQRMx(Cloneable cloneable, Object obj, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = cloneable;
        this.ETXmI = obj;
    }

    public JFQRMx(kp0 kp0Var, hp0 hp0Var, boolean Ads_z) {
        this.ADIKda = 11;
        this.QVd7WzeM = kp0Var;
        this.ETXmI = hp0Var;
        this.AAWjF6fH = Ads_z;
    }

    public JFQRMx(s21 s21Var, boolean Ads_z, c21 c21Var) {
        this.ADIKda = 12;
        this.ETXmI = s21Var;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = c21Var;
    }

    public JFQRMx(y2 y2Var) {
        this.ADIKda = 6;
        this.QVd7WzeM = y2Var.nccOKIk2y();
        this.AAWjF6fH = y2Var.efpUr();
        this.ETXmI = y2Var.wG8XtF();
        y2Var.YjE2wtb2();
    }

    public JFQRMx(og0 og0Var, re0 re0Var, pq pqVar) {
        this.ADIKda = 10;
        this.QVd7WzeM = re0Var;
        this.ETXmI = pqVar;
        this.AAWjF6fH = false;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public JFQRMx(s21 s21Var) {
        this(s21Var, false, (c21) f21.AAWjF6fH);
        this.ADIKda = 12;
    }

    public JFQRMx(boolean Ads_z, oV6mVb ov6mvb) {
        this.ADIKda = 0;
        ov6mvb.getClass();
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = ov6mvb;
    }

    public JFQRMx(UI_wa7yqk wa7yqkVar, wIsBA wisba) {
        this.ADIKda = 1;
        this.QVd7WzeM = new Object();
        this.ETXmI = new ArrayList();
    }

    public JFQRMx(boolean Ads_z, hgDwR hgdwr, ZsGXTw2sM zsGXTw2sM) {
        this.ADIKda = 4;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = hgdwr;
        this.ETXmI = zsGXTw2sM;
    }

    public JFQRMx(FfwSpBk ffwSpBk) {
        this.ADIKda = 5;
        this.ETXmI = ffwSpBk;
        this.AAWjF6fH = true;
    }
}
