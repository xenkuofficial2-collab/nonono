package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.eureka.keytools.R;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class UI_un0 implements hykPaUvU, xN5HsWy5r, lo4IEC, aeJj2uU, INDktqpx {
    public static final yykFTH K9OlLG;
    public static volatile UI_un0 LyrUgTu;
    public static final yykFTH VqSO4Lt;
    public static final Object wZgCypW = new Object();
    public static UI_un0 yzolvGg;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;

    static {
        long j = -9223372036854775807L;
        K9OlLG = new yykFTH(2, j);
        VqSO4Lt = new yykFTH(3, j);
    }

    public UI_un0(int i) {
        this.ADIKda = i;
        switch (i) {
            case 4:
                this.AAWjF6fH = new aTQs3(16);
                long[] jArr = aJJ4oDESN.f6rOkeW;
                this.QVd7WzeM = new J0ipPBO();
                this.ETXmI = new Graphics_eUIIUBuip(11);
                break;
            case 17:
                long[] jArr2 = aJJ4oDESN.f6rOkeW;
                this.AAWjF6fH = new J0ipPBO();
                break;
            case 25:
                this.AAWjF6fH = new WeakHashMap();
                this.QVd7WzeM = new WeakHashMap();
                this.ETXmI = new WeakHashMap();
                break;
            case 26:
                List list = Collections.EMPTY_LIST;
                this.AAWjF6fH = list;
                this.QVd7WzeM = list;
                break;
            default:
                String str = to0.f6rOkeW;
                this.AAWjF6fH = new e8Y0wrb(Executors.newSingleThreadExecutor(new y9q3WS4ut(2, "ExoPlayer:Loader:ProgressiveMediaPeriod")), 1);
                break;
        }
    }

    public static final void ETXmI() {
        String name = Thread.currentThread().getName();
        name.getClass();
        if (FrFCZD.UhKhm3qDn(name, "Firebase Background Thread #", false)) {
            return;
        }
        Thread.currentThread().getName();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    public static boolean LyrUgTu(Editable editable, KeyEvent keyEvent, boolean Ads_z) {
        Graphics_eneUEb2z9[] eneueb2z9Arr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (eneueb2z9Arr = (Graphics_eneUEb2z9[]) editable.getSpans(selectionStart, selectionEnd, Graphics_eneUEb2z9.class)) != null && eneueb2z9Arr.length > 0) {
                for (Graphics_eneUEb2z9 eneueb2z9 : eneueb2z9Arr) {
                    int spanStart = editable.getSpanStart(eneueb2z9);
                    int spanEnd = editable.getSpanEnd(eneueb2z9);
                    if ((Ads_z && spanStart == selectionStart) || ((!Ads_z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static UI_un0 j8bBm6Bc(Context context) {
        synchronized (UI_un0.class) {
            try {
                UI_un0 un0Var = yzolvGg;
                if (un0Var != null) {
                    return un0Var;
                }
                Context applicationContext = context.getApplicationContext();
                long longValue = ((Long) be.whjgU.udFZ2CUi()).longValue();
                gx gxVar = null;
                if (longValue > 0 && longValue <= 263305000) {
                    try {
                        gxVar = Ads_qw.asInterface((IBinder) applicationContext.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(applicationContext));
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                        int i = s90.whjgU;
                        s90.l844Z();
                    }
                }
                UI_un0 un0Var2 = new UI_un0(applicationContext, gxVar);
                yzolvGg = un0Var2;
                return un0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void nccOKIk2y() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }

    public static UI_un0 v1apS(Context context) {
        if (LyrUgTu == null) {
            synchronized (wZgCypW) {
                try {
                    if (LyrUgTu == null) {
                        LyrUgTu = new UI_un0(context);
                    }
                } finally {
                }
            }
        }
        return LyrUgTu;
    }

    public static final void yzolvGg() {
        String name = Thread.currentThread().getName();
        name.getClass();
        if (FrFCZD.UhKhm3qDn(name, "Firebase Blocking Thread #", false)) {
            return;
        }
        Thread.currentThread().getName();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    public void AAWjF6fH(String str) {
        String str2 = (String) this.AAWjF6fH;
        Object obj = ((z3SpmYI) this.QVd7WzeM).f6rOkeW.get(str2.concat(str));
        ((Bundle) this.ETXmI).putInt(str, obj instanceof Integer ? ((Integer) obj).intValue() : 0);
    }

    public RHzaV3u ADIKda() {
        RHzaV3u rHzaV3u = new RHzaV3u((UUID) this.AAWjF6fH, (WorkMgr_JfxwV) this.QVd7WzeM, (Set) this.ETXmI);
        Eq0h9UWZu eq0h9UWZu = ((WorkMgr_JfxwV) this.QVd7WzeM).AAWjF6fH;
        boolean Ads_z = !eq0h9UWZu.pCMOplmOO.isEmpty() || eq0h9UWZu.ul9uLJUM || eq0h9UWZu.whjgU || eq0h9UWZu.ezDzCv6;
        WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) this.QVd7WzeM;
        if (jfxwV.VqSO4Lt) {
            if (Ads_z) {
                Analytics_hLre3N.wZgCypW("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (jfxwV.HFMOOd6dn > 0) {
                Analytics_hLre3N.wZgCypW("Expedited jobs cannot be delayed");
                return null;
            }
        }
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        this.AAWjF6fH = randomUUID;
        String uuid = randomUUID.toString();
        uuid.getClass();
        WorkMgr_JfxwV jfxwV2 = (WorkMgr_JfxwV) this.QVd7WzeM;
        jfxwV2.getClass();
        this.QVd7WzeM = new WorkMgr_JfxwV(uuid, jfxwV2.whjgU, jfxwV2.ezDzCv6, jfxwV2.ul9uLJUM, new z3SpmYI(jfxwV2.l844Z), new z3SpmYI(jfxwV2.UgSSdblux), jfxwV2.HFMOOd6dn, jfxwV2.pCMOplmOO, jfxwV2.ADIKda, new Eq0h9UWZu(jfxwV2.AAWjF6fH), jfxwV2.QVd7WzeM, jfxwV2.ETXmI, jfxwV2.yzolvGg, jfxwV2.LyrUgTu, jfxwV2.wZgCypW, jfxwV2.K9OlLG, jfxwV2.VqSO4Lt, jfxwV2.qLct9R1Ik, jfxwV2.rj2oTU, jfxwV2.O6GpiiET, jfxwV2.v1apS, jfxwV2.LjzdkTaiR, 524288);
        return rHzaV3u;
    }

    @Override // defpackage.hykPaUvU
    public Float HFMOOd6dn(String str, PiPCnBQ piPCnBQ) {
        str.getClass();
        piPCnBQ.getClass();
        return ((hykPaUvU) this.AAWjF6fH).HFMOOd6dn(str, piPCnBQ);
    }

    public void JDp16(bf7HG bf7hg) {
        ((IPZeZUvD1) this.ETXmI).ADIKda.whjgU = bf7hg;
    }

    public Object K9OlLG(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.QVd7WzeM;
        if (PoseTrack_fr1.HFMOOd6dn()) {
            try {
                PoseTrack_fr1.ezDzCv6(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                Q2uPu3dxP q2uPu3dxP = (Q2uPu3dxP) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> f6rOkeW = q2uPu3dxP.f6rOkeW();
                if (!f6rOkeW.isEmpty()) {
                    for (Class cls2 : f6rOkeW) {
                        if (!hashMap.containsKey(cls2)) {
                            K9OlLG(cls2, hashSet);
                        }
                    }
                }
                obj = q2uPu3dxP.whjgU((Context) this.AAWjF6fH);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new FVZOGnye(7, th);
            }
        }
        return obj;
    }

    public bf7HG LjzdkTaiR() {
        return ((IPZeZUvD1) this.ETXmI).ADIKda.whjgU;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Nz1TwXGk(pj pjVar) {
        pj adapterCreator;
        AtomicReference atomicReference = (AtomicReference) this.ETXmI;
        if (!((Boolean) be.f6rOkeW.udFZ2CUi()).booleanValue()) {
            lwH0w.u7AVZt5(atomicReference, null, pjVar);
            return;
        }
        gx gxVar = (gx) this.QVd7WzeM;
        if (gxVar != null) {
            try {
                adapterCreator = gxVar.getAdapterCreator();
            } catch (RemoteException unused) {
            }
            if (adapterCreator != null) {
                pjVar = adapterCreator;
            }
            lwH0w.u7AVZt5(atomicReference, null, pjVar);
        }
        adapterCreator = null;
        if (adapterCreator != null) {
        }
        lwH0w.u7AVZt5(atomicReference, null, pjVar);
    }

    public RIs4oPKOG O6GpiiET() {
        return ((IPZeZUvD1) this.ETXmI).ADIKda.f6rOkeW;
    }

    @Override // defpackage.hykPaUvU
    public List QVd7WzeM(String str) {
        str.getClass();
        return ((hykPaUvU) this.AAWjF6fH).QVd7WzeM(str);
    }

    @Override // defpackage.hykPaUvU
    public List UgSSdblux(String str, String str2) {
        str.getClass();
        str2.getClass();
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.ETXmI;
        return str.equals(ecfmv.whjgU) ? ecfmv.DVehOvVpO(str2) : ((hykPaUvU) this.QVd7WzeM).UgSSdblux(str, str2);
    }

    public void VqSO4Lt(final int i, final int i2, final boolean Ads_z) {
        this.ETXmI = null;
        this.ETXmI = (WfefWIz4) ((WorkMgr_w0) this.QVd7WzeM).K9OlLG(new DataModel_ghIqyIBc(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(Ads_z)), new OeH2scV0n() { // from class: rTZiuv
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                GLRender_y6W7x y6w7x = (GLRender_y6W7x) UI_un0.this.AAWjF6fH;
                WfefWIz4 wfefWIz4 = new WfefWIz4(y6w7x);
                int i3 = i;
                Integer valueOf = Integer.valueOf(i3);
                int i4 = i2;
                Integer valueOf2 = Integer.valueOf(i4);
                int i5 = Ads_z;
                DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(valueOf, valueOf2, Boolean.valueOf((boolean) i5));
                if (EffectDef_kpF3wsvz.efpUr(wfefWIz4.l844Z, ghiqyibc)) {
                    return wfefWIz4;
                }
                wfefWIz4.f6rOkeW();
                try {
                    GLRender_lg0 lg0Var = (GLRender_lg0) y6w7x.ETXmI;
                    wfefWIz4.whjgU = lg0Var.f6rOkeW("framebuffer");
                    wfefWIz4.ezDzCv6 = lg0Var.f6rOkeW("texture");
                    wfefWIz4.ul9uLJUM = lg0Var.f6rOkeW("buffer");
                    rE0U8N.UgSSdblux(y6w7x, "activeTexture", new int[]{33984}, null, 4);
                    rE0U8N.UgSSdblux(y6w7x, "bindTexture", new int[]{3553, wfefWIz4.ezDzCv6}, null, 4);
                    rE0U8N.UgSSdblux(y6w7x, "mbStorage", new int[]{i3, i4, i5}, null, 4);
                    Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(10241, 9728), new DataModel_yluye(10240, 9728), new DataModel_yluye(10242, 33071), new DataModel_yluye(10243, 33071)).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        GLRender_y6W7x y6w7x2 = wfefWIz4.f6rOkeW;
                        if (!hasNext) {
                            rE0U8N.UgSSdblux(y6w7x2, "bindFramebuffer", new int[]{wfefWIz4.whjgU}, null, 4);
                            rE0U8N.UgSSdblux(y6w7x2, "attachTexture", new int[]{wfefWIz4.ezDzCv6}, null, 4);
                            rE0U8N.UgSSdblux(y6w7x2, "checkFramebuffer", null, null, 6);
                            rE0U8N.UgSSdblux(y6w7x2, "bindBuffer", new int[]{34962, wfefWIz4.ul9uLJUM}, null, 4);
                            rE0U8N.UgSSdblux(y6w7x2, "uploadVertices", null, new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}, 2);
                            rE0U8N.UgSSdblux(y6w7x2, "bindBuffer", new int[]{34962, 0}, null, 4);
                            y6w7x.AAWjF6fH();
                            rE0U8N.UgSSdblux(y6w7x2, "checkError", null, null, 6);
                            wfefWIz4.l844Z = ghiqyibc;
                            return wfefWIz4;
                        }
                        DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
                        rE0U8N.UgSSdblux(y6w7x2, "textureParameter", new int[]{((Number) yluyeVar.ADIKda).intValue(), ((Number) yluyeVar.AAWjF6fH).intValue()}, null, 4);
                    }
                } catch (Throwable th) {
                    wfefWIz4.f6rOkeW();
                    throw th;
                }
            }
        });
    }

    public void YjE2wtb2(aj7olK aj7olk) {
        ((IPZeZUvD1) this.ETXmI).ADIKda.ezDzCv6 = aj7olk;
    }

    public Object efpUr(CharSequence charSequence, int i, int i2, int i3, boolean Ads_z, F4MuqHD70 f4MuqHD70) {
        int i4;
        char c;
        GLRender_hcmnrU0q hcmnru0q = new GLRender_hcmnrU0q((M0K7zeX) ((Graphics_hp) this.QVd7WzeM).ETXmI);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                SparseArray sparseArray = ((M0K7zeX) hcmnru0q.l844Z).f6rOkeW;
                M0K7zeX m0K7zeX = sparseArray == null ? null : (M0K7zeX) sparseArray.get(codePointAt);
                if (hcmnru0q.f6rOkeW == 2) {
                    if (m0K7zeX != null) {
                        hcmnru0q.l844Z = m0K7zeX;
                        hcmnru0q.ezDzCv6++;
                    } else {
                        if (codePointAt == 65038) {
                            hcmnru0q.ezDzCv6();
                        } else if (codePointAt != 65039) {
                            M0K7zeX m0K7zeX2 = (M0K7zeX) hcmnru0q.l844Z;
                            if (m0K7zeX2.whjgU != null) {
                                if (hcmnru0q.ezDzCv6 != 1) {
                                    hcmnru0q.UgSSdblux = m0K7zeX2;
                                    hcmnru0q.ezDzCv6();
                                } else if (hcmnru0q.ul9uLJUM()) {
                                    hcmnru0q.UgSSdblux = (M0K7zeX) hcmnru0q.l844Z;
                                    hcmnru0q.ezDzCv6();
                                } else {
                                    hcmnru0q.ezDzCv6();
                                }
                                c = 3;
                            } else {
                                hcmnru0q.ezDzCv6();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (m0K7zeX == null) {
                    hcmnru0q.ezDzCv6();
                    c = 1;
                } else {
                    hcmnru0q.f6rOkeW = 2;
                    hcmnru0q.l844Z = m0K7zeX;
                    hcmnru0q.ezDzCv6 = 1;
                    c = 2;
                }
                hcmnru0q.whjgU = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (Ads_z || !u7AVZt5(charSequence, i4, i6, ((M0K7zeX) hcmnru0q.UgSSdblux).whjgU)) {
                        z2 = f4MuqHD70.QVd7WzeM(charSequence, i4, i6, ((M0K7zeX) hcmnru0q.UgSSdblux).whjgU);
                        i5++;
                    }
                }
            }
        }
        if (hcmnru0q.f6rOkeW == 2 && ((M0K7zeX) hcmnru0q.l844Z).whjgU != null && ((hcmnru0q.ezDzCv6 > 1 || hcmnru0q.ul9uLJUM()) && i5 < i3 && z2 && (Ads_z || !u7AVZt5(charSequence, i4, i6, ((M0K7zeX) hcmnru0q.l844Z).whjgU)))) {
            f4MuqHD70.QVd7WzeM(charSequence, i4, i6, ((M0K7zeX) hcmnru0q.l844Z).whjgU);
        }
        return f4MuqHD70.HFMOOd6dn();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
    @Override // defpackage.INDktqpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ezDzCv6() {
        String str;
        Bundle bundle;
        int i = 18;
        switch (this.ADIKda) {
            case 28:
                return new nhEnV((l9r0jK) ((VEpzW) this.AAWjF6fH).ezDzCv6(), new VEpzW(new Ads_rg0(i, (N8df0) this.QVd7WzeM)), (SKWcI1I) ((VEpzW) this.ETXmI).ezDzCv6());
            default:
                Context context = ((xPgZWIjS) ((UI_uv0) this.AAWjF6fH).AAWjF6fH).AAWjF6fH;
                VEpzW vEpzW = new VEpzW(new Ads_rg0(i, (VEpzW) this.QVd7WzeM));
                VEpzW vEpzW2 = new VEpzW(new Ads_rg0(i, (VEpzW) this.ETXmI));
                try {
                    bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), Token.CATCH).metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (bundle != null) {
                    str = bundle.getString("local_testing_dir");
                    MeRGqQgH meRGqQgH = str != null ? (MeRGqQgH) vEpzW.ezDzCv6() : (MeRGqQgH) vEpzW2.ezDzCv6();
                    EffectDef_L2rF0s4.qLct9R1Ik(meRGqQgH);
                    return meRGqQgH;
                }
                str = null;
                if (str != null) {
                }
                EffectDef_L2rF0s4.qLct9R1Ik(meRGqQgH);
                return meRGqQgH;
        }
    }

    @Override // defpackage.hykPaUvU
    public Float f6rOkeW(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return ((hykPaUvU) this.AAWjF6fH).f6rOkeW(str, str2, str3);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 11:
                Context context = (Context) ((UGWua6aB9) this.AAWjF6fH).ADIKda;
                URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) ((J64n9) this.QVd7WzeM).get();
                l8pw8 l8pw8Var = (l8pw8) ((J64n9) this.ETXmI).get();
                context.getClass();
                uRTwCe9Pt.getClass();
                l8pw8Var.getClass();
                return Timeline_t78RT.ETXmI(l8pw8Var, new UI_ld9AgrP2i(12, new knpFlr2(2, l8pw8Var)), EffectDef_VVuLd.whjgU(uRTwCe9Pt), new Analytics_XYyjqFp(context, 1));
            case 22:
                return new TvLxgeYn((URTwCe9Pt) ((J64n9) this.AAWjF6fH).get(), (XtwijCz6z) ((J64n9) this.QVd7WzeM).get(), (GyiDYV3) ((J64n9) this.ETXmI).get());
            default:
                return new HJNK3PWbq(new Graphics_gYOzq72AO(15), new PoseTrack_SidGeT8(14), (r6cqR2q) ((Graphics_VfGLH9F) this.AAWjF6fH).get(), (MLInfer_uJAF4F) ((Graphics_vIPEtc6) this.QVd7WzeM).get(), (Graphics_hp) ((UI_ktUO5n5xH) this.ETXmI).get());
        }
    }

    public long kYyJL6z() {
        return ((IPZeZUvD1) this.ETXmI).ADIKda.ul9uLJUM;
    }

    @Override // defpackage.hykPaUvU
    public List l844Z(String str, hdYbi hdybi) {
        str.getClass();
        hdybi.getClass();
        return UgSSdblux(str, hdybi.ADIKda);
    }

    public void lfEweIeJ() {
        J0ipPBO j0ipPBO = (J0ipPBO) this.AAWjF6fH;
        String str = (String) this.QVd7WzeM;
        List list = (List) j0ipPBO.QVd7WzeM(str);
        if (list != null) {
            list.remove((OeH2scV0n) this.ETXmI);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        j0ipPBO.yzolvGg(str, list);
    }

    public synchronized void pCMOplmOO() {
        if (!((LinkedHashSet) this.AAWjF6fH).isEmpty()) {
            ((Net_tKiDvJSY) this.QVd7WzeM).l844Z(0L);
        }
    }

    public void qLct9R1Ik(long j, String str) {
        String str2 = (String) this.AAWjF6fH;
        z3SpmYI z3spmyi = (z3SpmYI) this.QVd7WzeM;
        Object obj = z3spmyi.f6rOkeW.get(str2.concat(str));
        if (obj instanceof Long) {
            j = ((Long) obj).longValue();
        }
        ((Bundle) this.ETXmI).putLong(str, j);
    }

    public void rDKpR1(long j) {
        ((IPZeZUvD1) this.ETXmI).ADIKda.ul9uLJUM = j;
    }

    public aj7olK rGxYDgGQl() {
        return ((IPZeZUvD1) this.ETXmI).ADIKda.ezDzCv6;
    }

    public void rj2oTU(String str) {
        ((Bundle) this.ETXmI).putString(str, ((z3SpmYI) this.QVd7WzeM).whjgU(((String) this.AAWjF6fH).concat(str)));
    }

    public boolean u7AVZt5(CharSequence charSequence, int i, int i2, KiIzc kiIzc) {
        if ((kiIzc.ezDzCv6 & 3) == 0) {
            LrCnl63QB lrCnl63QB = (LrCnl63QB) this.ETXmI;
            OIAo3v5bP whjgU = kiIzc.whjgU();
            int f6rOkeW = whjgU.f6rOkeW(8);
            if (f6rOkeW != 0) {
                ((ByteBuffer) whjgU.ETXmI).getShort(f6rOkeW + whjgU.ADIKda);
            }
            lrCnl63QB.getClass();
            ThreadLocal threadLocal = LrCnl63QB.whjgU;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = lrCnl63QB.f6rOkeW;
            String sb2 = sb.toString();
            int i3 = Xq1rBpv.f6rOkeW;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i4 = kiIzc.ezDzCv6 & 4;
            kiIzc.ezDzCv6 = hasGlyph ? i4 | 2 : i4 | 1;
        }
        return (kiIzc.ezDzCv6 & 3) == 2;
    }

    public boolean ul9uLJUM(yLL1s yll1s, dLG4I dlg4i, dLG4I dlg4i2) {
        WfefWIz4 wfefWIz4 = (WfefWIz4) this.ETXmI;
        if (wfefWIz4 == null) {
            Analytics_xd5R7wH.UgSSdblux("Motion blur accumulator not ensured");
            return false;
        }
        DataModel_ghIqyIBc ghiqyibc = wfefWIz4.l844Z;
        if (ghiqyibc == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return false;
        }
        int i = yll1s.ADIKda;
        int i2 = yll1s.AAWjF6fH;
        if (i > i2) {
            return true;
        }
        int i3 = i;
        while (true) {
            Integer num = (Integer) dlg4i2.invoke(Integer.valueOf(i3));
            if (num == null) {
                return false;
            }
            yLL1s yll1s2 = yll1s;
            dlg4i.invoke(new RfM1ySsz(wfefWIz4, i3, yll1s2, num.intValue(), ghiqyibc));
            if (i3 == i2) {
                return true;
            }
            i3++;
            yll1s = yll1s2;
        }
    }

    public void wDcZsq(RIs4oPKOG rIs4oPKOG) {
        ((IPZeZUvD1) this.ETXmI).ADIKda.f6rOkeW = rIs4oPKOG;
    }

    public void wG8XtF(nq7dCf nq7dcf, int i, boolean Ads_z) {
        B3etKRo4Q b3etKRo4Q = (B3etKRo4Q) this.ETXmI;
        Context context = (Context) this.AAWjF6fH;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nq7dcf.f6rOkeW;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        lQsc9bML5 lqsc9bml5 = nq7dcf.ezDzCv6;
        adler32.update(allocate.putInt(qiHTQ.f6rOkeW(lqsc9bml5)).array());
        byte[] bArr = nq7dcf.whjgU;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!Ads_z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        EffectDef_Vc02bE4.yzolvGg("JobInfoScheduler", "Upload for context %s Net_is already scheduled. Returning...", nq7dcf);
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((pcD6QGD1) this.QVd7WzeM).f6rOkeW().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(qiHTQ.f6rOkeW(lqsc9bml5))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(b3etKRo4Q.f6rOkeW(lqsc9bml5, longValue, i));
            Set set = ((moC3pc) b3etKRo4Q.whjgU.get(lqsc9bml5)).ezDzCv6;
            if (set.contains(KEWFip.ADIKda)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(KEWFip.QVd7WzeM)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(KEWFip.AAWjF6fH)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", qiHTQ.f6rOkeW(lqsc9bml5));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {nq7dcf, Integer.valueOf(value), Long.valueOf(b3etKRo4Q.f6rOkeW(lqsc9bml5, longValue, i)), valueOf, Integer.valueOf(i)};
            if (Log.isLoggable("TRuntime.".concat("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public void wZgCypW(Bundle bundle) {
        HashSet hashSet = (HashSet) this.ETXmI;
        String string = ((Context) this.AAWjF6fH).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (Q2uPu3dxP.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    K9OlLG((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new FVZOGnye(7, e);
            }
        }
    }

    public ArrayList whjgU(String str) {
        Object obj = ((z3SpmYI) this.QVd7WzeM).f6rOkeW.get(((String) this.AAWjF6fH).concat(str));
        String[] strArr = obj instanceof String[] ? (String[]) obj : null;
        if (strArr == null) {
            return new ArrayList();
        }
        ArrayList<String> arrayList = new ArrayList<>(strArr.length);
        for (String str2 : strArr) {
            if (true == str2.isEmpty()) {
                str2 = null;
            }
            arrayList.add(str2);
        }
        ((Bundle) this.ETXmI).putStringArrayList(str, arrayList);
        return arrayList;
    }

    public /* synthetic */ UI_un0(int i, boolean Ads_z) {
        this.ADIKda = i;
    }

    public UI_un0(VEpzW vEpzW, N8df0 n8df0, VEpzW vEpzW2, VEpzW vEpzW3) {
        this.ADIKda = 28;
        this.AAWjF6fH = vEpzW;
        this.QVd7WzeM = n8df0;
        this.ETXmI = vEpzW2;
    }

    public /* synthetic */ UI_un0(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public UI_un0(Context context, gx gxVar) {
        this.ADIKda = 0;
        this.ETXmI = new AtomicReference();
        this.AAWjF6fH = context;
        this.QVd7WzeM = gxVar;
    }

    public /* synthetic */ UI_un0(String str, z3SpmYI z3spmyi) {
        this.ADIKda = 27;
        this.ETXmI = new Bundle();
        this.AAWjF6fH = str;
        this.QVd7WzeM = z3spmyi;
    }

    public UI_un0(ExecutorService executorService, ExecutorService executorService2) {
        this.ADIKda = 2;
        executorService.getClass();
        executorService2.getClass();
        this.AAWjF6fH = new oTeQW(executorService);
        this.QVd7WzeM = new oTeQW(executorService);
        PoseTrack_RG1xsfDXV.wZgCypW(null);
        this.ETXmI = new oTeQW(executorService2);
    }

    public UI_un0(Analytics_xAHeaZ xaheaz, oPISZ opisz, Net_bTOPMZH btopmzh, Ynvd67L ynvd67L, Context context, bCaxHSD bcaxhsd, ScheduledExecutorService scheduledExecutorService) {
        this.ADIKda = 7;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.AAWjF6fH = linkedHashSet;
        this.QVd7WzeM = new Net_tKiDvJSY(xaheaz, opisz, btopmzh, ynvd67L, context, linkedHashSet, bcaxhsd, scheduledExecutorService);
        this.ETXmI = scheduledExecutorService;
    }

    public UI_un0(View view) {
        this.ADIKda = 12;
        this.AAWjF6fH = view;
        this.QVd7WzeM = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new UI_XLz1l(6, this));
        this.ETXmI = new UI_ld9AgrP2i(view);
    }

    public UI_un0(IPZeZUvD1 iPZeZUvD1) {
        this.ADIKda = 5;
        this.ETXmI = iPZeZUvD1;
        this.AAWjF6fH = new UI_UCRH6ME(5, this);
    }

    public UI_un0(Class cls) {
        this.ADIKda = 16;
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        this.AAWjF6fH = randomUUID;
        String uuid = ((UUID) this.AAWjF6fH).toString();
        uuid.getClass();
        this.QVd7WzeM = new WorkMgr_JfxwV(uuid, 0, cls.getName(), (String) null, (z3SpmYI) null, (z3SpmYI) null, 0L, 0L, 0L, (Eq0h9UWZu) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        this.ETXmI = MediaCodec_L8WylxF6.pCMOplmOO(cls.getName());
    }

    public UI_un0(ArrayList arrayList, String str, EhLcTT ehLcTT) {
        this.ADIKda = 18;
        str.getClass();
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = str;
        this.ETXmI = ehLcTT;
    }

    public UI_un0(Context context) {
        this.ADIKda = 1;
        this.AAWjF6fH = context.getApplicationContext();
        this.ETXmI = new HashSet();
        this.QVd7WzeM = new HashMap();
    }

    public UI_un0(hykPaUvU hykpauvu, Model3D_eCfmV ecfmv) {
        this.ADIKda = 8;
        this.QVd7WzeM = hykpauvu;
        this.ETXmI = ecfmv;
        this.AAWjF6fH = hykpauvu;
    }

    public UI_un0(Graphics_hp hpVar, ss1 ss1Var, LrCnl63QB lrCnl63QB, Set set) {
        this.ADIKda = 10;
        this.AAWjF6fH = ss1Var;
        this.QVd7WzeM = hpVar;
        this.ETXmI = lrCnl63QB;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            efpUr(str, 0, str.length(), 1, true, new w91(str, 3));
        }
    }

    public UI_un0(GLRender_y6W7x y6w7x) {
        this.ADIKda = 15;
        this.AAWjF6fH = y6w7x;
        this.QVd7WzeM = new WorkMgr_w0(new qvLrDS(23), 2);
    }

    public UI_un0(String str, String str2, dLG4I dlg4i) {
        this.ADIKda = 9;
        str.getClass();
        dlg4i.getClass();
        this.AAWjF6fH = str;
        this.QVd7WzeM = str2;
        this.ETXmI = dlg4i;
    }
}
