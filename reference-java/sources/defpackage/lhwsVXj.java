package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class lhwsVXj implements Handler.Callback {
    public static lhwsVXj nccOKIk2y;
    public boolean AAWjF6fH;
    public long ADIKda;
    public OgCcuJ9c ETXmI;
    public final AtomicInteger K9OlLG;
    public final K6RMlE LyrUgTu;
    public final PtZjJ O6GpiiET;
    public jyf5W QVd7WzeM;
    public final AtomicInteger VqSO4Lt;
    public final ConcurrentHashMap qLct9R1Ik;
    public final iCy4id rGxYDgGQl;
    public final iCy4id rj2oTU;
    public volatile boolean v1apS;
    public final AssetMgmt_rZXh6A5 wZgCypW;
    public final Context yzolvGg;
    public static final Status LjzdkTaiR = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status kYyJL6z = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object u7AVZt5 = new Object();

    public lhwsVXj(Context context, Looper looper) {
        K6RMlE k6RMlE = K6RMlE.ul9uLJUM;
        this.ADIKda = 10000L;
        this.AAWjF6fH = false;
        this.K9OlLG = new AtomicInteger(1);
        this.VqSO4Lt = new AtomicInteger(0);
        this.qLct9R1Ik = new ConcurrentHashMap(5, 0.75f, 1);
        this.rj2oTU = new iCy4id(0);
        this.rGxYDgGQl = new iCy4id(0);
        this.v1apS = true;
        this.yzolvGg = context;
        PtZjJ ptZjJ = new PtZjJ(looper, this, 0);
        Looper.getMainLooper();
        this.O6GpiiET = ptZjJ;
        this.LyrUgTu = k6RMlE;
        this.wZgCypW = new AssetMgmt_rZXh6A5(15);
        PackageManager packageManager = context.getPackageManager();
        if (EffectDef_mkhcLAB.K9OlLG == null) {
            EffectDef_mkhcLAB.K9OlLG = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (EffectDef_mkhcLAB.K9OlLG.booleanValue()) {
            this.v1apS = false;
        }
        ptZjJ.sendMessage(ptZjJ.obtainMessage(6));
    }

    public static Status ezDzCv6(tL4bkQ tl4bkq, NmSZyOoG nmSZyOoG) {
        return new Status(17, H6OWkXZ5h.rj2oTU("API: ", (String) tl4bkq.whjgU.AAWjF6fH, " Net_is not available on this device. Connection failed with: ", String.valueOf(nmSZyOoG)), nmSZyOoG.QVd7WzeM, nmSZyOoG);
    }

    public static lhwsVXj l844Z(Context context) {
        lhwsVXj lhwsvxj;
        HandlerThread handlerThread;
        synchronized (u7AVZt5) {
            if (nccOKIk2y == null) {
                synchronized (e02.HFMOOd6dn) {
                    try {
                        handlerThread = e02.ADIKda;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            e02.ADIKda = handlerThread2;
                            handlerThread2.start();
                            handlerThread = e02.ADIKda;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = K6RMlE.ezDzCv6;
                nccOKIk2y = new lhwsVXj(applicationContext, looper);
            }
            lhwsvxj = nccOKIk2y;
        }
        return lhwsvxj;
    }

    public final void UgSSdblux(NmSZyOoG nmSZyOoG, int i) {
        if (whjgU(nmSZyOoG, i)) {
            return;
        }
        PtZjJ ptZjJ = this.O6GpiiET;
        ptZjJ.sendMessage(ptZjJ.obtainMessage(5, i, 0, nmSZyOoG));
    }

    public final boolean f6rOkeW() {
        if (this.AAWjF6fH) {
            return false;
        }
        HD8eqgbgE hD8eqgbgE = (HD8eqgbgE) UI_UCRH6ME.AAWjF6fH().AAWjF6fH;
        if (hD8eqgbgE != null && !hD8eqgbgE.AAWjF6fH) {
            return false;
        }
        int i = ((SparseIntArray) this.wZgCypW.ADIKda).get(203400000, -1);
        return i == -1 || i == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x037a  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        sm6AP4URp sm6ap4urp;
        boolean Ads_z;
        boolean isIsolated;
        MLInfer_WIy18LJq[] whjgU;
        MLInfer_WIy18LJq wIy18LJq = EffectDef_wUzRf.rj2oTU;
        int i = message.what;
        int i2 = 19;
        AssetMgmt_rZXh6A5 rzxh6a5 = OgCcuJ9c.VqSO4Lt;
        sYXXFgbX syxxfgbx = sYXXFgbX.whjgU;
        Context context = this.yzolvGg;
        PtZjJ ptZjJ = this.O6GpiiET;
        ConcurrentHashMap concurrentHashMap = this.qLct9R1Ik;
        switch (i) {
            case 1:
                this.ADIKda = true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L;
                ptZjJ.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ptZjJ.sendMessageDelayed(ptZjJ.obtainMessage(12, (tL4bkQ) it.next()), this.ADIKda);
                }
                return true;
            case 2:
                throw cJndfciT.K9OlLG(message.obj);
            case 3:
                for (sm6AP4URp sm6ap4urp2 : concurrentHashMap.values()) {
                    GLRender_Nah0nt.LyrUgTu(sm6ap4urp2.O6GpiiET.O6GpiiET);
                    sm6ap4urp2.rj2oTU = null;
                    sm6ap4urp2.AAWjF6fH();
                }
                return true;
            case 4:
            case 8:
            case 13:
                uZZaU uzzau = (uZZaU) message.obj;
                kAgIny kaginy = uzzau.ezDzCv6;
                tf5Fi tf5fi = uzzau.f6rOkeW;
                sm6AP4URp sm6ap4urp3 = (sm6AP4URp) concurrentHashMap.get(kaginy.yzolvGg);
                if (sm6ap4urp3 == null) {
                    sm6ap4urp3 = ul9uLJUM(uzzau.ezDzCv6);
                }
                if (!sm6ap4urp3.AAWjF6fH.QVd7WzeM() || this.VqSO4Lt.get() == uzzau.whjgU) {
                    sm6ap4urp3.QVd7WzeM(tf5fi);
                    return true;
                }
                tf5fi.ezDzCv6(LjzdkTaiR);
                sm6ap4urp3.LyrUgTu();
                return true;
            case 5:
                int i3 = message.arg1;
                NmSZyOoG nmSZyOoG = (NmSZyOoG) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        sm6ap4urp = (sm6AP4URp) it2.next();
                        if (sm6ap4urp.wZgCypW == i3) {
                        }
                    } else {
                        sm6ap4urp = null;
                    }
                }
                if (sm6ap4urp == null) {
                    new Exception();
                    return true;
                }
                int i4 = nmSZyOoG.AAWjF6fH;
                if (i4 != 13) {
                    sm6ap4urp.whjgU(ezDzCv6(sm6ap4urp.QVd7WzeM, nmSZyOoG));
                    return true;
                }
                this.LyrUgTu.getClass();
                int i5 = mIuZtFwRG.ezDzCv6;
                sm6ap4urp.whjgU(new Status(17, H6OWkXZ5h.rj2oTU("Error resolution was canceled by the user, original error message: ", NmSZyOoG.f6rOkeW(i4), ": ", nmSZyOoG.ETXmI), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    OzZlm.whjgU((Application) context.getApplicationContext());
                    OzZlm ozZlm = OzZlm.yzolvGg;
                    ozZlm.f6rOkeW(new cD6h7Z(this));
                    AtomicBoolean atomicBoolean = ozZlm.ADIKda;
                    AtomicBoolean atomicBoolean2 = ozZlm.AAWjF6fH;
                    if (!atomicBoolean2.get()) {
                        Boolean bool = EffectDef_wUzRf.YjE2wtb2;
                        if (bool == null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                isIsolated = Process.isIsolated();
                                bool = Boolean.valueOf(isIsolated);
                            } else {
                                try {
                                    Object invoke = Process.class.getDeclaredMethod("isIsolated", null).invoke(null, null);
                                    Object[] objArr = new Object[0];
                                    if (invoke == null) {
                                        throw new FVZOGnye(EffectDef_SzY3wFc.rDKpR1("expected a non-null reference", objArr), 17);
                                    }
                                    bool = (Boolean) invoke;
                                } catch (ReflectiveOperationException unused) {
                                    bool = Boolean.FALSE;
                                }
                            }
                            EffectDef_wUzRf.YjE2wtb2 = bool;
                        }
                        if (bool.booleanValue()) {
                            Ads_z = true;
                            if (!Ads_z) {
                                this.ADIKda = 300000L;
                            }
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean.set(true);
                            }
                        }
                    }
                    Ads_z = atomicBoolean.get();
                    if (!Ads_z) {
                    }
                }
                return true;
            case 7:
                ul9uLJUM((kAgIny) message.obj);
                return true;
            case 9:
                if (!concurrentHashMap.containsKey(message.obj)) {
                    return true;
                }
                sm6AP4URp sm6ap4urp4 = (sm6AP4URp) concurrentHashMap.get(message.obj);
                GLRender_Nah0nt.LyrUgTu(sm6ap4urp4.O6GpiiET.O6GpiiET);
                if (!sm6ap4urp4.VqSO4Lt) {
                    return true;
                }
                sm6ap4urp4.AAWjF6fH();
                return true;
            case 10:
                iCy4id icy4id = this.rGxYDgGQl;
                icy4id.getClass();
                Y6xjphrm y6xjphrm = new Y6xjphrm(icy4id);
                while (y6xjphrm.hasNext()) {
                    sm6AP4URp sm6ap4urp5 = (sm6AP4URp) concurrentHashMap.remove((tL4bkQ) y6xjphrm.next());
                    if (sm6ap4urp5 != null) {
                        sm6ap4urp5.LyrUgTu();
                    }
                }
                icy4id.clear();
                return true;
            case 11:
                if (!concurrentHashMap.containsKey(message.obj)) {
                    return true;
                }
                sm6AP4URp sm6ap4urp6 = (sm6AP4URp) concurrentHashMap.get(message.obj);
                lhwsVXj lhwsvxj = sm6ap4urp6.O6GpiiET;
                GLRender_Nah0nt.LyrUgTu(lhwsvxj.O6GpiiET);
                boolean z2 = sm6ap4urp6.VqSO4Lt;
                if (!z2) {
                    return true;
                }
                tL4bkQ tl4bkq = sm6ap4urp6.QVd7WzeM;
                PtZjJ ptZjJ2 = sm6ap4urp6.O6GpiiET.O6GpiiET;
                if (z2) {
                    ptZjJ2.removeMessages(11, tl4bkq);
                    ptZjJ2.removeMessages(9, tl4bkq);
                    sm6ap4urp6.VqSO4Lt = false;
                }
                sm6ap4urp6.whjgU(lhwsvxj.LyrUgTu.ezDzCv6(lhwsvxj.yzolvGg, eOtbc5OOe.f6rOkeW) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                sm6ap4urp6.AAWjF6fH.ezDzCv6("Timing out connection while resuming.");
                return true;
            case 12:
                if (!concurrentHashMap.containsKey(message.obj)) {
                    return true;
                }
                sm6AP4URp sm6ap4urp7 = (sm6AP4URp) concurrentHashMap.get(message.obj);
                GLRender_Nah0nt.LyrUgTu(sm6ap4urp7.O6GpiiET.O6GpiiET);
                l79ozV l79ozv = sm6ap4urp7.AAWjF6fH;
                if (l79ozv.HFMOOd6dn() && sm6ap4urp7.LyrUgTu.isEmpty()) {
                    WorkMgr_UtE8I3HR0 utE8I3HR0 = sm6ap4urp7.ETXmI;
                    if (((Map) utE8I3HR0.AAWjF6fH).isEmpty() && ((Map) utE8I3HR0.QVd7WzeM).isEmpty()) {
                        l79ozv.ezDzCv6("Timing out service connection.");
                        return true;
                    }
                    sm6ap4urp7.HFMOOd6dn();
                }
                return true;
            case 14:
                throw cJndfciT.K9OlLG(message.obj);
            case 15:
                NFSDS nfsds = (NFSDS) message.obj;
                if (!concurrentHashMap.containsKey(nfsds.f6rOkeW)) {
                    return true;
                }
                sm6AP4URp sm6ap4urp8 = (sm6AP4URp) concurrentHashMap.get(nfsds.f6rOkeW);
                if (!sm6ap4urp8.qLct9R1Ik.contains(nfsds) || sm6ap4urp8.VqSO4Lt) {
                    return true;
                }
                if (sm6ap4urp8.AAWjF6fH.HFMOOd6dn()) {
                    sm6ap4urp8.ul9uLJUM();
                    return true;
                }
                sm6ap4urp8.AAWjF6fH();
                return true;
            case 16:
                NFSDS nfsds2 = (NFSDS) message.obj;
                if (!concurrentHashMap.containsKey(nfsds2.f6rOkeW)) {
                    return true;
                }
                sm6AP4URp sm6ap4urp9 = (sm6AP4URp) concurrentHashMap.get(nfsds2.f6rOkeW);
                ArrayList arrayList = sm6ap4urp9.qLct9R1Ik;
                PtZjJ ptZjJ3 = sm6ap4urp9.O6GpiiET.O6GpiiET;
                LinkedList<BpZA3S2u> linkedList = sm6ap4urp9.ADIKda;
                if (!arrayList.remove(nfsds2)) {
                    return true;
                }
                ptZjJ3.removeMessages(15, nfsds2);
                ptZjJ3.removeMessages(16, nfsds2);
                MLInfer_WIy18LJq wIy18LJq2 = nfsds2.whjgU;
                ArrayList arrayList2 = new ArrayList(linkedList.size());
                for (BpZA3S2u bpZA3S2u : linkedList) {
                    if (bpZA3S2u != null && (whjgU = bpZA3S2u.whjgU(sm6ap4urp9)) != null) {
                        int length = whjgU.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length) {
                                break;
                            }
                            if (!EffectDef_mkhcLAB.IexGxNR(whjgU[i6], wIy18LJq2)) {
                                i6++;
                            } else if (i6 >= 0) {
                                arrayList2.add(bpZA3S2u);
                            }
                        }
                    }
                }
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    BpZA3S2u bpZA3S2u2 = (BpZA3S2u) arrayList2.get(i7);
                    linkedList.remove(bpZA3S2u2);
                    bpZA3S2u2.ul9uLJUM(new gZVzOU(wIy18LJq2));
                }
                return true;
            case 17:
                jyf5W jyf5w = this.QVd7WzeM;
                if (jyf5w == null) {
                    return true;
                }
                if (jyf5w.ADIKda > 0 || f6rOkeW()) {
                    if (this.ETXmI == null) {
                        this.ETXmI = new OgCcuJ9c(context, rzxh6a5, syxxfgbx, etZi9w.whjgU);
                    }
                    OgCcuJ9c ogCcuJ9c = this.ETXmI;
                    ogCcuJ9c.getClass();
                    GLRender_y6W7x y6w7x = new GLRender_y6W7x();
                    y6w7x.QVd7WzeM = 0;
                    MLInfer_WIy18LJq[] wIy18LJqArr = {wIy18LJq};
                    y6w7x.yzolvGg = wIy18LJqArr;
                    y6w7x.AAWjF6fH = false;
                    y6w7x.ETXmI = new Ads_rg0(i2, jyf5w);
                    ogCcuJ9c.whjgU(2, new GLRender_y6W7x(y6w7x, wIy18LJqArr, false, 0));
                }
                this.QVd7WzeM = null;
                return true;
            case 18:
                uJHfVU2qL ujhfvu2ql = (uJHfVU2qL) message.obj;
                long j = ujhfvu2ql.ezDzCv6;
                FGGPMDV fggpmdv = ujhfvu2ql.f6rOkeW;
                int Ads_i8 = ujhfvu2ql.whjgU;
                if (j == 0) {
                    jyf5W jyf5w2 = new jyf5W(Arrays.asList(fggpmdv), Ads_i8);
                    if (this.ETXmI == null) {
                        this.ETXmI = new OgCcuJ9c(context, rzxh6a5, syxxfgbx, etZi9w.whjgU);
                    }
                    OgCcuJ9c ogCcuJ9c2 = this.ETXmI;
                    ogCcuJ9c2.getClass();
                    GLRender_y6W7x y6w7x2 = new GLRender_y6W7x();
                    y6w7x2.QVd7WzeM = 0;
                    MLInfer_WIy18LJq[] wIy18LJqArr2 = {wIy18LJq};
                    y6w7x2.yzolvGg = wIy18LJqArr2;
                    y6w7x2.AAWjF6fH = false;
                    y6w7x2.ETXmI = new Ads_rg0(i2, jyf5w2);
                    ogCcuJ9c2.whjgU(2, new GLRender_y6W7x(y6w7x2, wIy18LJqArr2, false, 0));
                    return true;
                }
                jyf5W jyf5w3 = this.QVd7WzeM;
                if (jyf5w3 != null) {
                    List list = jyf5w3.AAWjF6fH;
                    if (jyf5w3.ADIKda != Ads_i8 || (list != null && list.size() >= ujhfvu2ql.ul9uLJUM)) {
                        ptZjJ.removeMessages(17);
                        jyf5W jyf5w4 = this.QVd7WzeM;
                        if (jyf5w4 != null) {
                            if (jyf5w4.ADIKda > 0 || f6rOkeW()) {
                                if (this.ETXmI == null) {
                                    this.ETXmI = new OgCcuJ9c(context, rzxh6a5, syxxfgbx, etZi9w.whjgU);
                                }
                                OgCcuJ9c ogCcuJ9c3 = this.ETXmI;
                                ogCcuJ9c3.getClass();
                                GLRender_y6W7x y6w7x3 = new GLRender_y6W7x();
                                y6w7x3.QVd7WzeM = 0;
                                MLInfer_WIy18LJq[] wIy18LJqArr3 = {wIy18LJq};
                                y6w7x3.yzolvGg = wIy18LJqArr3;
                                y6w7x3.AAWjF6fH = false;
                                y6w7x3.ETXmI = new Ads_rg0(i2, jyf5w4);
                                ogCcuJ9c3.whjgU(2, new GLRender_y6W7x(y6w7x3, wIy18LJqArr3, false, 0));
                            }
                            this.QVd7WzeM = null;
                        }
                    } else {
                        jyf5W jyf5w5 = this.QVd7WzeM;
                        if (jyf5w5.AAWjF6fH == null) {
                            jyf5w5.AAWjF6fH = new ArrayList();
                        }
                        jyf5w5.AAWjF6fH.add(fggpmdv);
                    }
                }
                if (this.QVd7WzeM != null) {
                    return true;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(fggpmdv);
                this.QVd7WzeM = new jyf5W(arrayList3, Ads_i8);
                ptZjJ.sendMessageDelayed(ptZjJ.obtainMessage(17), ujhfvu2ql.ezDzCv6);
                return true;
            case 19:
                this.AAWjF6fH = false;
                return true;
            default:
                return false;
        }
    }

    public final sm6AP4URp ul9uLJUM(kAgIny kaginy) {
        tL4bkQ tl4bkq = kaginy.yzolvGg;
        ConcurrentHashMap concurrentHashMap = this.qLct9R1Ik;
        sm6AP4URp sm6ap4urp = (sm6AP4URp) concurrentHashMap.get(tl4bkq);
        if (sm6ap4urp == null) {
            sm6ap4urp = new sm6AP4URp(this, kaginy);
            concurrentHashMap.put(tl4bkq, sm6ap4urp);
        }
        if (sm6ap4urp.AAWjF6fH.QVd7WzeM()) {
            this.rGxYDgGQl.add(tl4bkq);
        }
        sm6ap4urp.AAWjF6fH();
        return sm6ap4urp;
    }

    public final boolean whjgU(NmSZyOoG nmSZyOoG, int i) {
        K6RMlE k6RMlE = this.LyrUgTu;
        k6RMlE.getClass();
        Context context = this.yzolvGg;
        if (!Timeline_vOY1MgJ.j8bBm6Bc(context)) {
            int i2 = nmSZyOoG.AAWjF6fH;
            PendingIntent pendingIntent = nmSZyOoG.QVd7WzeM;
            if (!((i2 == 0 || pendingIntent == null) ? false : true)) {
                pendingIntent = null;
                Intent whjgU = k6RMlE.whjgU(i2, context, null);
                if (whjgU != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, whjgU, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.AAWjF6fH;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                k6RMlE.HFMOOd6dn(context, i2, PendingIntent.getActivity(context, 0, intent, B6NqRzxj3.f6rOkeW | 134217728));
                return true;
            }
        }
        return false;
    }
}
