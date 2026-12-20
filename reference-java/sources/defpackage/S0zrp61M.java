package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import android.view.textclassifier.TextClassifier;
import java.Ads_io.BufferedReader;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import javax.net.ssl.HttpsURLConnection;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class S0zrp61M extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public Object QVd7WzeM;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ S0zrp61M(Object obj, Object obj2, Object obj3, Object obj4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
    }

    private final Object QVd7WzeM(Object obj) {
        Throwable th;
        Mutex mutex;
        int i = this.AAWjF6fH;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i != 0) {
            if (i != 1) {
                mutex = (Mutex) this.QVd7WzeM;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } catch (Throwable th2) {
                    th = th2;
                    Mutex.unlock$default(mutex, null, 1, null);
                    throw th;
                }
            } else {
                HZG6iE9 hZG6iE9 = (HZG6iE9) ((ml5g8EE) this.ETXmI);
                Mutex mutex2 = (Mutex) this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    this.QVd7WzeM = mutex2;
                    this.ETXmI = null;
                    this.AAWjF6fH = 2;
                    obj = EffectDef_VVuLd.AAWjF6fH(hZG6iE9, this);
                    if (obj != chvqd) {
                        mutex = mutex2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mutex = mutex2;
                    Mutex.unlock$default(mutex, null, 1, null);
                    throw th;
                }
            }
            Mutex.unlock$default(mutex, null, 1, null);
            return obj;
        }
        UI_s6jImW7A.rGxYDgGQl(obj);
        EffectDef_VVuLd.rj2oTU((umLoksz) this.QVd7WzeM);
        z30 z30Var = (z30) this.yzolvGg;
        EevsR eevsR = (HZG6iE9) this.LyrUgTu;
        IIKfq5vsI iIKfq5vsI = (IIKfq5vsI) z30Var.AAWjF6fH;
        this.QVd7WzeM = iIKfq5vsI;
        this.ETXmI = (ml5g8EE) eevsR;
        this.AAWjF6fH = 1;
        if (EffectDef_ahYTF0COw.nRQYckxJL(z11.VqSO4Lt, iIKfq5vsI, this) != chvqd) {
            EffectDef_ahYTF0COw.HyZdy(this).resumeWith(RHta768t.f6rOkeW);
        }
        return chvqd;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        switch (i) {
            case 0:
                S0zrp61M s0zrp61M = new S0zrp61M((dLG4I) this.ETXmI, (UI_aDP1pn6EH) this.yzolvGg, (RNXFoiq01) obj2, skjdi, 0);
                s0zrp61M.QVd7WzeM = obj;
                return s0zrp61M;
            case 1:
                return new S0zrp61M(this.QVd7WzeM, (trRDpaY) this.ETXmI, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 1);
            case 2:
                return new S0zrp61M((Graphics_YhKCKO03) this.QVd7WzeM, (ScrollCaptureSession) this.ETXmI, (Rect) this.yzolvGg, (Consumer) obj2, skjdi, 2);
            case 3:
                S0zrp61M s0zrp61M2 = new S0zrp61M((PgWMtC) this.ETXmI, (Hf7UDa) this.yzolvGg, (Pis48) obj2, skjdi, 3);
                s0zrp61M2.QVd7WzeM = obj;
                return s0zrp61M2;
            case 4:
                S0zrp61M s0zrp61M3 = new S0zrp61M((Map) this.yzolvGg, (j3Y7HY) obj2, skjdi, 4);
                s0zrp61M3.QVd7WzeM = obj;
                return s0zrp61M3;
            case 5:
                return new S0zrp61M((bcOBOeMNL) this.ETXmI, (Context) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 5);
            case 6:
                S0zrp61M s0zrp61M4 = new S0zrp61M((VyuNBw) this.yzolvGg, (PoseTrack_gUo9vfan) obj2, skjdi, 6);
                s0zrp61M4.QVd7WzeM = obj;
                return s0zrp61M4;
            case 7:
                S0zrp61M s0zrp61M5 = new S0zrp61M((Map) this.yzolvGg, (VyuNBw) obj2, skjdi, 7);
                s0zrp61M5.QVd7WzeM = obj;
                return s0zrp61M5;
            case 8:
                return new S0zrp61M((Context) this.QVd7WzeM, (INj0gv) this.ETXmI, (clnTCv2M) this.yzolvGg, (INj0gv) obj2, skjdi, 8);
            case 9:
                S0zrp61M s0zrp61M6 = new S0zrp61M((nioH8zx) this.ETXmI, (bW8tfPp) this.yzolvGg, (Float) obj2, skjdi, 9);
                s0zrp61M6.QVd7WzeM = obj;
                return s0zrp61M6;
            case 10:
                return new S0zrp61M((XnPHA) this.QVd7WzeM, (nioH8zx) this.ETXmI, (bW8tfPp) this.yzolvGg, (Float) obj2, skjdi, 10);
            case 11:
                return new S0zrp61M((Context) this.QVd7WzeM, (List) this.ETXmI, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 11);
            case 12:
                S0zrp61M s0zrp61M7 = new S0zrp61M((bcOBOeMNL) this.yzolvGg, (m8KOINc) obj2, skjdi, 12);
                s0zrp61M7.QVd7WzeM = obj;
                return s0zrp61M7;
            case 13:
                return new S0zrp61M((String) this.QVd7WzeM, (bcOBOeMNL) this.ETXmI, (BR5hKZl9) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 13);
            case 14:
                S0zrp61M s0zrp61M8 = new S0zrp61M((XNqlM46) this.ETXmI, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 14);
                s0zrp61M8.QVd7WzeM = obj;
                return s0zrp61M8;
            case 15:
                return new S0zrp61M((J6Ksu1) this.yzolvGg, (HZG6iE9) obj2, skjdi, 15);
            case 16:
                return new S0zrp61M((RbHtkTk) this.QVd7WzeM, (clnTCv2M) this.ETXmI, (FwjSc) this.yzolvGg, (Context) obj2, skjdi, 16);
            case 17:
                S0zrp61M s0zrp61M9 = new S0zrp61M((PoseTrack_gUo9vfan) obj2, skjdi);
                s0zrp61M9.QVd7WzeM = obj;
                return s0zrp61M9;
            case 18:
                return new S0zrp61M((utsFAYc) this.QVd7WzeM, (bcOBOeMNL) this.ETXmI, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) obj2, skjdi, 18);
            case 19:
                return new S0zrp61M((Analytics_Os0hQh) this.QVd7WzeM, (Map) this.ETXmI, (Graphics_cGuGna) this.yzolvGg, (QNWcsaL3) obj2, skjdi, 19);
            case 20:
                S0zrp61M s0zrp61M10 = new S0zrp61M((dLG4I) this.ETXmI, (AtomicReference) this.yzolvGg, (HZG6iE9) obj2, skjdi, 20);
                s0zrp61M10.QVd7WzeM = obj;
                return s0zrp61M10;
            default:
                S0zrp61M s0zrp61M11 = new S0zrp61M((z30) this.yzolvGg, (HZG6iE9) obj2, skjdi, 21);
                s0zrp61M11.QVd7WzeM = obj;
                return s0zrp61M11;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((S0zrp61M) create((UI_XvJm1Q0P) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
            case 12:
                ((S0zrp61M) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
        }
        return ((S0zrp61M) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x025f, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.K54fJgGL(r1, r2, r23) == r11) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02c8, code lost:
    
        if (r8 != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02bd, code lost:
    
        if (r2 == r11) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x04e1, code lost:
    
        if (defpackage.ModelVideoImportPipeline.HyZdy(r1, r3, r23) == r11) goto L233;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0226  */
    /* JADX WARN: Type inference failed for: r13v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r3v4, types: [g6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x03f8 -> B:169:0x0415). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x0412 -> B:169:0x0415). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object f6rOkeW;
        Object K54fJgGL;
        zmkw5BaB zmkw5bab;
        bcOBOeMNL bcoboemnl;
        Object K54fJgGL2;
        Object K54fJgGL3;
        Object K54fJgGL4;
        zmkw5BaB zmkw5bab2;
        Object pCMOplmOO;
        Object K54fJgGL5;
        umLoksz umloksz;
        DataModel_aPtHE apthe;
        umLoksz umloksz2;
        DataModel_aPtHE apthe2;
        Object K54fJgGL6;
        J6Ksu1 j6Ksu1;
        Mutex mutex;
        Object O6GpiiET;
        boolean isDestroyed;
        Object obj2;
        Object O6GpiiET2;
        Boolean bool;
        Object K54fJgGL7;
        Throwable th;
        Object qTFpCLH;
        y4otwT y4otwt;
        Object invoke;
        int i = this.ADIKda;
        Object obj3 = LQieKsISC.ADIKda;
        y4otwT y4otwt2 = null;
        int i2 = 7;
        int i3 = 6;
        int i4 = 3;
        int i5 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.LyrUgTu;
        cHVQD chvqd = cHVQD.ADIKda;
        int i6 = 1;
        ?? r13 = 0;
        r13 = 0;
        switch (i) {
            case 0:
                int i7 = this.AAWjF6fH;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_qenqFZ4 qenqfz4 = new PoseTrack_qenqFZ4((UI_XvJm1Q0P) this.QVd7WzeM, (dLG4I) this.ETXmI, (UI_aDP1pn6EH) this.yzolvGg, (RNXFoiq01) obj4, null, 0);
                    this.AAWjF6fH = 1;
                    if (EffectDef_VVuLd.AAWjF6fH(qenqfz4, this) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
            case 1:
                trRDpaY trrdpay = (trRDpaY) this.ETXmI;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, trrdpay.l844Z.getValue())) {
                        return rHta768t;
                    }
                    trRDpaY trrdpay2 = (trRDpaY) this.ETXmI;
                    Object obj5 = this.QVd7WzeM;
                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.yzolvGg;
                    xrwK4I xrwk4i = eg233.f6rOkeW;
                    OKFRHO okfrho = (OKFRHO) bcoboemnl2.getValue();
                    this.AAWjF6fH = 1;
                    if (trRDpaY.ezDzCv6(trrdpay2, obj5, okfrho, null, this, 12) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (Ads_i8 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                xrwK4I xrwk4i2 = eg233.f6rOkeW;
                dLG4I dlg4i = (dLG4I) ((bcOBOeMNL) obj4).getValue();
                if (dlg4i == null) {
                    return rHta768t;
                }
                dlg4i.invoke(trrdpay.ul9uLJUM());
                return rHta768t;
            case 2:
                int UI_i9 = this.AAWjF6fH;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_YhKCKO03 yhKCKO03 = (Graphics_YhKCKO03) this.QVd7WzeM;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.ETXmI;
                    Rect rect = (Rect) this.yzolvGg;
                    ulLZ5hwB ullz5hwb = new ulLZ5hwB(rect.left, rect.top, rect.right, rect.bottom);
                    this.AAWjF6fH = 1;
                    f6rOkeW = Graphics_YhKCKO03.f6rOkeW(yhKCKO03, scrollCaptureSession, ullz5hwb, this);
                    if (f6rOkeW == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (UI_i9 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    f6rOkeW = obj;
                }
                ((Consumer) obj4).accept(PoseTrack_uoUWWh.yzolvGg((ulLZ5hwB) f6rOkeW));
                return rHta768t;
            case 3:
                PgWMtC pgWMtC = (PgWMtC) this.ETXmI;
                ?? r3 = pgWMtC.efpUr;
                int i10 = this.AAWjF6fH;
                try {
                    try {
                        if (i10 == 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            lbPc7RGt0 ABtCvv = EffectDef_gFtJR2g0.ABtCvv(((umLoksz) this.QVd7WzeM).wZgCypW());
                            pgWMtC.rDKpR1 = true;
                            PoseTrack_J2kBrMUc2 j2kBrMUc2 = pgWMtC.kYyJL6z;
                            ThEksu thEksu = ThEksu.ADIKda;
                            try {
                                PoseTrack_qenqFZ4 qenqfz42 = new PoseTrack_qenqFZ4((Hf7UDa) this.yzolvGg, pgWMtC, (Pis48) obj4, ABtCvv, null, 1);
                                this.AAWjF6fH = 1;
                                if (j2kBrMUc2.UgSSdblux(thEksu, qenqfz42, this) == chvqd) {
                                    return chvqd;
                                }
                            } catch (CancellationException e) {
                                e = e;
                                pgWMtC = pgWMtC;
                                r13 = e;
                                throw r13;
                            } catch (Throwable th2) {
                                th = th2;
                                pgWMtC = pgWMtC;
                                pgWMtC.rDKpR1 = false;
                                r3.f6rOkeW(r13);
                                pgWMtC.YjE2wtb2 = false;
                                throw th;
                            }
                        } else {
                            if (i10 != 1) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                        r3.LyrUgTu();
                        pgWMtC.rDKpR1 = false;
                        r3.f6rOkeW(null);
                        pgWMtC.YjE2wtb2 = false;
                        return rHta768t;
                    } catch (CancellationException e2) {
                        e = e2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 4:
                zmkw5BaB zmkw5bab3 = (zmkw5BaB) this.QVd7WzeM;
                int i11 = this.AAWjF6fH;
                if (i11 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5bab3.setValue(obj3);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Znp5wG znp5wG = new Znp5wG((Map) this.yzolvGg, (j3Y7HY) obj4, null);
                    this.QVd7WzeM = null;
                    this.ETXmI = zmkw5bab3;
                    this.AAWjF6fH = 1;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, znp5wG, this);
                    zmkw5bab = zmkw5bab3;
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i11 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5BaB zmkw5bab4 = (zmkw5BaB) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL = obj;
                    zmkw5bab = zmkw5bab4;
                }
                zmkw5bab.setValue(K54fJgGL);
                return rHta768t;
            case 5:
                int i12 = this.AAWjF6fH;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                    List list = EffectDef_NDs8Sf.f6rOkeW;
                    if (!((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                        return rHta768t;
                    }
                    bcoboemnl = (bcOBOeMNL) obj4;
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    DeviceTrustCheck lFDtkYYx = new DeviceTrustCheck((Context) this.yzolvGg, r13, i6);
                    this.QVd7WzeM = bcoboemnl;
                    this.AAWjF6fH = 1;
                    K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd2, lFDtkYYx, this);
                    if (K54fJgGL2 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL2 = obj;
                }
                List list2 = EffectDef_NDs8Sf.f6rOkeW;
                bcoboemnl.setValue((List) K54fJgGL2);
                return rHta768t;
            case 6:
                zmkw5BaB zmkw5bab5 = (zmkw5BaB) this.QVd7WzeM;
                int i13 = this.AAWjF6fH;
                if (i13 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5bab5.setValue(new C1rnDE(null, 7));
                    NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
                    Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc((VyuNBw) this.yzolvGg, (PoseTrack_gUo9vfan) obj4, r13, 5);
                    this.QVd7WzeM = null;
                    this.ETXmI = zmkw5bab5;
                    this.AAWjF6fH = 1;
                    K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd3, ryQn1YFc, this);
                    if (K54fJgGL3 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i13 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5bab5 = (zmkw5BaB) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL3 = obj;
                }
                zmkw5bab5.setValue(K54fJgGL3);
                return rHta768t;
            case 7:
                zmkw5BaB zmkw5bab6 = (zmkw5BaB) this.QVd7WzeM;
                int i14 = this.AAWjF6fH;
                if (i14 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5bab6.setValue(obj3);
                    NYQxJsd nYQxJsd4 = c3510L.f6rOkeW;
                    Graphics_RyQn1YFc ryQn1YFc2 = new Graphics_RyQn1YFc((Map) this.yzolvGg, (VyuNBw) obj4, r13, i3);
                    this.QVd7WzeM = null;
                    this.ETXmI = zmkw5bab6;
                    this.AAWjF6fH = 1;
                    K54fJgGL4 = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd4, ryQn1YFc2, this);
                    zmkw5bab2 = zmkw5bab6;
                    if (K54fJgGL4 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i14 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zmkw5BaB zmkw5bab7 = (zmkw5BaB) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL4 = obj;
                    zmkw5bab2 = zmkw5bab7;
                }
                zmkw5bab2.setValue(K54fJgGL4);
                return rHta768t;
            case 8:
                Context context = (Context) this.QVd7WzeM;
                int i15 = this.AAWjF6fH;
                if (i15 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    oEHRlpc oehrlpc = oEHRlpc.f6rOkeW;
                    INj0gv iNj0gv = (INj0gv) this.ETXmI;
                    this.AAWjF6fH = 1;
                    pCMOplmOO = oehrlpc.pCMOplmOO(context, iNj0gv, this);
                    if (pCMOplmOO == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i15 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    pCMOplmOO = obj;
                }
                boolean booleanValue = ((Boolean) pCMOplmOO).booleanValue();
                clnTCv2M clntcv2m = (clnTCv2M) this.yzolvGg;
                UI_exqX7Ra.whjgU(context, booleanValue ? clntcv2m.Ze6oUn(((INj0gv) obj4).whjgU) : clntcv2m.K54fJgGL(), !booleanValue);
                return rHta768t;
            case 9:
                bW8tfPp bw8tfpp = (bW8tfPp) this.yzolvGg;
                int i16 = this.AAWjF6fH;
                if (i16 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    int ordinal = ((Is3lbj) this.QVd7WzeM).ordinal();
                    if (ordinal == 0) {
                        nioH8zx nioh8zx = (nioH8zx) this.ETXmI;
                        this.AAWjF6fH = 1;
                        return nioh8zx.f6rOkeW(bw8tfpp, this) == chvqd ? chvqd : rHta768t;
                    }
                    if (ordinal == 1) {
                        return rHta768t;
                    }
                    if (ordinal == 2) {
                        Float f = (Float) obj4;
                        if (f == EffectDef_kg2B870dM.ul9uLJUM) {
                            throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache Net_is not supported");
                        }
                        bw8tfpp.AAWjF6fH(null, f);
                        return rHta768t;
                    }
                    Analytics_hLre3N.ADIKda();
                } else {
                    if (i16 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 10:
                nioH8zx nioh8zx2 = (nioH8zx) this.ETXmI;
                bW8tfPp bw8tfpp2 = (bW8tfPp) this.yzolvGg;
                int i17 = this.AAWjF6fH;
                int i18 = 4;
                if (i17 != 0) {
                    if (i17 != 1) {
                        if (i17 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        } else if (i17 != 3 && i17 != 4) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                XnPHA xnPHA = (XnPHA) this.QVd7WzeM;
                if (xnPHA == MBId0VMUb.f6rOkeW) {
                    this.AAWjF6fH = 1;
                    if (nioh8zx2.f6rOkeW(bw8tfpp2, this) != chvqd) {
                        return rHta768t;
                    }
                } else {
                    Skjdi skjdi = null;
                    if (xnPHA == MBId0VMUb.whjgU) {
                        cJPcii97 pCMOplmOO2 = bw8tfpp2.pCMOplmOO();
                        dsWbGlE dswbgle = new dsWbGlE(i5, skjdi, i18);
                        this.AAWjF6fH = 2;
                        break;
                    } else {
                        cJPcii97 pCMOplmOO3 = bw8tfpp2.pCMOplmOO();
                        mRapLZ8D mraplz8d = new mRapLZ8D(xnPHA, null);
                        int i19 = LLZtAsc.f6rOkeW;
                        nioH8zx Nz1TwXGk = ModelVideoImportPipeline.Nz1TwXGk(ModelVideoImportPipeline.Nz1TwXGk(new DZageedPZ(new VYxHGpMK(mraplz8d, pCMOplmOO3, eNIMli.ADIKda, -2, cLucnww.ADIKda), new QNWcsaL3(i5, skjdi, i4), i5)));
                        S0zrp61M s0zrp61M = new S0zrp61M(nioh8zx2, bw8tfpp2, (Float) obj4, skjdi, 9);
                        this.AAWjF6fH = 4;
                        if (ModelVideoImportPipeline.JDp16(Nz1TwXGk, s0zrp61M, this) != chvqd) {
                            return rHta768t;
                        }
                    }
                }
                return chvqd;
                this.AAWjF6fH = 3;
                if (nioh8zx2.f6rOkeW(bw8tfpp2, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 11:
                Context context2 = (Context) this.QVd7WzeM;
                int i20 = this.AAWjF6fH;
                if (i20 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    List list3 = Y8dQu.f6rOkeW;
                    List list4 = (List) this.ETXmI;
                    this.AAWjF6fH = 1;
                    NYQxJsd nYQxJsd5 = c3510L.f6rOkeW;
                    K54fJgGL5 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Graphics_Xh2PCzxk(list4, context2, (Skjdi) r13, 12), this);
                    if (K54fJgGL5 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i20 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL5 = obj;
                }
                VT3OcW vT3OcW = (VT3OcW) K54fJgGL5;
                ArrayList arrayList = vT3OcW.f6rOkeW;
                int DataModel_i21 = vT3OcW.whjgU;
                if (!arrayList.isEmpty()) {
                    ((dLG4I) ((bcOBOeMNL) this.yzolvGg).getValue()).invoke(arrayList);
                }
                if (DataModel_i21 <= 0) {
                    return rHta768t;
                }
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj4;
                UI_exqX7Ra.whjgU(context2, arrayList.isEmpty() ? ((clnTCv2M) bcoboemnl4.getValue()).wL8I2CKnm() : ((clnTCv2M) bcoboemnl4.getValue()).k8Nyrg(arrayList.size(), DataModel_i21), false);
                return rHta768t;
            case 12:
                int i22 = this.AAWjF6fH;
                if (i22 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz3 = (umLoksz) this.QVd7WzeM;
                    DataModel_aPtHE apthe3 = new DataModel_aPtHE();
                    apthe3.ADIKda = 1.0f;
                    umloksz = umloksz3;
                    apthe = apthe3;
                    UI_vCrHxP vcrhxp = new UI_vCrHxP((bcOBOeMNL) this.yzolvGg, (m8KOINc) obj4, apthe, umloksz, 28);
                    DataModel_aPtHE apthe4 = apthe;
                    umLoksz umloksz4 = umloksz;
                    this.QVd7WzeM = umloksz4;
                    this.ETXmI = apthe4;
                    this.AAWjF6fH = 1;
                    if (getContext().O6GpiiET(DepthMeshTextureRenderer.wDcZsq) != null) {
                    }
                } else if (i22 == 1) {
                    apthe2 = (DataModel_aPtHE) this.ETXmI;
                    umloksz2 = (umLoksz) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (apthe2.ADIKda == TimelineKeyframeEngine.ezDzCv6) {
                    }
                    apthe = apthe2;
                    umloksz = umloksz2;
                    UI_vCrHxP vcrhxp2 = new UI_vCrHxP((bcOBOeMNL) this.yzolvGg, (m8KOINc) obj4, apthe, umloksz, 28);
                    DataModel_aPtHE apthe42 = apthe;
                    umLoksz umloksz42 = umloksz;
                    this.QVd7WzeM = umloksz42;
                    this.ETXmI = apthe42;
                    this.AAWjF6fH = 1;
                    if (getContext().O6GpiiET(DepthMeshTextureRenderer.wDcZsq) != null) {
                    }
                } else {
                    if (i22 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    apthe2 = (DataModel_aPtHE) this.ETXmI;
                    umloksz2 = (umLoksz) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    apthe = apthe2;
                    umloksz = umloksz2;
                    UI_vCrHxP vcrhxp22 = new UI_vCrHxP((bcOBOeMNL) this.yzolvGg, (m8KOINc) obj4, apthe, umloksz, 28);
                    DataModel_aPtHE apthe422 = apthe;
                    umLoksz umloksz422 = umloksz;
                    this.QVd7WzeM = umloksz422;
                    this.ETXmI = apthe422;
                    this.AAWjF6fH = 1;
                    if (getContext().O6GpiiET(DepthMeshTextureRenderer.wDcZsq) != null) {
                        Analytics_hLre3N.K9OlLG();
                        return null;
                    }
                    if (EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(vcrhxp22, this) == chvqd) {
                        return chvqd;
                    }
                    umloksz2 = umloksz422;
                    apthe2 = apthe422;
                    if (apthe2.ADIKda == TimelineKeyframeEngine.ezDzCv6) {
                        NkUGF udFZ2CUi = EffectDef_lpDEzQ097.udFZ2CUi(new Uu1AN(umloksz2, i6));
                        BtlFXG btlFXG = new BtlFXG(2, null);
                        this.QVd7WzeM = umloksz2;
                        this.ETXmI = apthe2;
                        this.AAWjF6fH = 2;
                        if (ModelVideoImportPipeline.HyZdy(udFZ2CUi, btlFXG, this) == chvqd) {
                            return chvqd;
                        }
                    }
                    apthe = apthe2;
                    umloksz = umloksz2;
                    UI_vCrHxP vcrhxp222 = new UI_vCrHxP((bcOBOeMNL) this.yzolvGg, (m8KOINc) obj4, apthe, umloksz, 28);
                    DataModel_aPtHE apthe4222 = apthe;
                    umLoksz umloksz4222 = umloksz;
                    this.QVd7WzeM = umloksz4222;
                    this.ETXmI = apthe4222;
                    this.AAWjF6fH = 1;
                    if (getContext().O6GpiiET(DepthMeshTextureRenderer.wDcZsq) != null) {
                    }
                }
            case 13:
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.ETXmI;
                int i23 = this.AAWjF6fH;
                if (i23 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    String str = (String) this.QVd7WzeM;
                    if (str == null) {
                        bcoboemnl5.setValue(Boolean.TRUE);
                        return rHta768t;
                    }
                    NYQxJsd nYQxJsd6 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    Graphics_RyQn1YFc ryQn1YFc3 = new Graphics_RyQn1YFc(str, (BR5hKZl9) this.yzolvGg, r13, 22);
                    this.AAWjF6fH = 1;
                    K54fJgGL6 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, ryQn1YFc3, this);
                    if (K54fJgGL6 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i23 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    K54fJgGL6 = obj;
                }
                ((bcOBOeMNL) obj4).setValue((bI7TBFTZ) K54fJgGL6);
                bcoboemnl5.setValue(Boolean.TRUE);
                return rHta768t;
            case 14:
                umLoksz umloksz5 = (umLoksz) this.QVd7WzeM;
                int i24 = this.AAWjF6fH;
                if (i24 != 0) {
                    if (i24 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                XNqlM46 xNqlM46 = (XNqlM46) this.ETXmI;
                h4H6InyB h4h6inyb = new h4H6InyB(umloksz5, (bcOBOeMNL) this.yzolvGg, (bcOBOeMNL) obj4, null);
                this.QVd7WzeM = null;
                this.AAWjF6fH = 1;
                return EffectDef_a21.j8bBm6Bc(xNqlM46, h4h6inyb, this) == chvqd ? chvqd : rHta768t;
            case 15:
                int i25 = this.AAWjF6fH;
                try {
                    if (i25 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        j6Ksu1 = (J6Ksu1) this.yzolvGg;
                        IIKfq5vsI iIKfq5vsI = j6Ksu1.l844Z;
                        this.QVd7WzeM = iIKfq5vsI;
                        this.ETXmI = j6Ksu1;
                        this.AAWjF6fH = 1;
                        Object l844Z = iIKfq5vsI.l844Z(this);
                        mutex = iIKfq5vsI;
                        break;
                    } else {
                        if (i25 != 1) {
                            if (i25 != 2) {
                                if (i25 == 3) {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    return obj;
                                }
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Mutex mutex2 = (Mutex) this.QVd7WzeM;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            O6GpiiET = obj;
                            obj3 = mutex2;
                            r2 = (TextClassifier) O6GpiiET;
                            obj2 = obj3;
                            ((IIKfq5vsI) obj2).pCMOplmOO(null);
                            Graphics_cGuGna cgugna = new Graphics_cGuGna(r2, (HZG6iE9) obj4, (Skjdi) r13, i2);
                            this.QVd7WzeM = null;
                            this.ETXmI = null;
                            this.AAWjF6fH = 3;
                            O6GpiiET2 = UI_s6jImW7A.O6GpiiET(200L, cgugna, this);
                            if (O6GpiiET2 != chvqd) {
                                return O6GpiiET2;
                            }
                            return chvqd;
                        }
                        j6Ksu1 = (J6Ksu1) this.ETXmI;
                        Mutex mutex3 = (Mutex) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        mutex = mutex3;
                    }
                    TextClassifier textClassifier = j6Ksu1.UgSSdblux;
                    if (textClassifier != null) {
                        isDestroyed = textClassifier.isDestroyed();
                        obj2 = mutex;
                        break;
                    }
                    YI9iFzkso yI9iFzkso = new YI9iFzkso(j6Ksu1, r13, i3);
                    this.QVd7WzeM = mutex;
                    this.ETXmI = null;
                    this.AAWjF6fH = 2;
                    O6GpiiET = UI_s6jImW7A.O6GpiiET(300L, yI9iFzkso, this);
                    obj3 = mutex;
                    if (O6GpiiET == chvqd) {
                        return chvqd;
                    }
                    textClassifier = (TextClassifier) O6GpiiET;
                    obj2 = obj3;
                    ((IIKfq5vsI) obj2).pCMOplmOO(null);
                    Graphics_cGuGna cgugna2 = new Graphics_cGuGna(textClassifier, (HZG6iE9) obj4, (Skjdi) r13, i2);
                    this.QVd7WzeM = null;
                    this.ETXmI = null;
                    this.AAWjF6fH = 3;
                    O6GpiiET2 = UI_s6jImW7A.O6GpiiET(200L, cgugna2, this);
                    if (O6GpiiET2 != chvqd) {
                    }
                    return chvqd;
                } catch (Throwable th4) {
                    ((IIKfq5vsI) obj3).pCMOplmOO(null);
                    throw th4;
                }
            case 16:
                FwjSc fwjSc = (FwjSc) this.yzolvGg;
                int i26 = this.AAWjF6fH;
                if (i26 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd7 = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                    Graphics_RyQn1YFc ryQn1YFc4 = new Graphics_RyQn1YFc((Context) obj4, fwjSc, r13, 24);
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i26 != 1) {
                        if (i26 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                RbHtkTk rbHtkTk = (RbHtkTk) this.QVd7WzeM;
                String CXeYg = ((clnTCv2M) this.ETXmI).CXeYg(fwjSc.whjgU);
                this.AAWjF6fH = 2;
                if (RbHtkTk.whjgU(rbHtkTk, CXeYg, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            case 17:
                zmkw5BaB zmkw5bab8 = (zmkw5BaB) this.QVd7WzeM;
                int i27 = this.AAWjF6fH;
                if (i27 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5bab8.setValue(new DataModel_yluye(Boolean.TRUE, null));
                    bool = Boolean.FALSE;
                    PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) obj4;
                    try {
                        this.QVd7WzeM = null;
                        this.ETXmI = zmkw5bab8;
                        this.yzolvGg = bool;
                        this.AAWjF6fH = 1;
                        K54fJgGL7 = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new Graphics_Xh2PCzxk(Ac1xaIjt9.f6rOkeW, guo9vfan, (Skjdi) r13, 17), this);
                        if (K54fJgGL7 == chvqd) {
                            return chvqd;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        zmkw5bab8.setValue(new DataModel_yluye(bool, qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH));
                        return rHta768t;
                    }
                } else {
                    if (i27 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Boolean bool2 = (Boolean) this.yzolvGg;
                    zmkw5BaB zmkw5bab9 = (zmkw5BaB) this.ETXmI;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        bool = bool2;
                        zmkw5bab8 = zmkw5bab9;
                        K54fJgGL7 = obj;
                    } catch (Throwable th6) {
                        th = th6;
                        bool = bool2;
                        zmkw5bab8 = zmkw5bab9;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        zmkw5bab8.setValue(new DataModel_yluye(bool, qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH));
                        return rHta768t;
                    }
                }
                qTFpCLH = (AQxJ86p36) K54fJgGL7;
                zmkw5bab8.setValue(new DataModel_yluye(bool, qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH));
                return rHta768t;
            case 18:
                int i28 = this.AAWjF6fH;
                if (i28 != 0) {
                    if (i28 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.ETXmI;
                DataModel_eQlr9C eqlr9c = Yd2KZ.f6rOkeW;
                bcoboemnl6.setValue(null);
                utsFAYc utsfayc = (utsFAYc) this.QVd7WzeM;
                if (utsfayc == null) {
                    return rHta768t;
                }
                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                float[] fArr = new float[utsfayc.whjgU() * 2];
                nioH8zx efpUr = ModelVideoImportPipeline.efpUr(EffectDef_lpDEzQ097.udFZ2CUi(new PnLjT((bcOBOeMNL) this.yzolvGg, 27)), -1);
                YT6xWT yT6xWT = new YT6xWT(utsfayc, (bcOBOeMNL) this.ETXmI, eyVXRY, fArr, (bcOBOeMNL) obj4);
                this.AAWjF6fH = 1;
                return efpUr.f6rOkeW(yT6xWT, this) == chvqd ? chvqd : rHta768t;
            case 19:
                QNWcsaL3 qNWcsaL3 = (QNWcsaL3) obj4;
                int i29 = this.AAWjF6fH;
                try {
                } catch (Exception e3) {
                    String message = e3.getMessage();
                    if (message == null) {
                        message = e3.toString();
                    }
                    this.AAWjF6fH = 3;
                    qNWcsaL3.invoke(message, this);
                    if (rHta768t != chvqd) {
                        return rHta768t;
                    }
                }
                if (i29 != 0) {
                    if (i29 == 1 || i29 == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    if (i29 == 3) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                URLConnection openConnection = Analytics_Os0hQh.f6rOkeW((Analytics_Os0hQh) this.QVd7WzeM).openConnection();
                openConnection.getClass();
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry entry : ((Map) this.ETXmI).entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                        } else {
                            bufferedReader.close();
                            inputStream.close();
                            JSONObject jSONObject = new JSONObject(sb.toString());
                            Graphics_cGuGna cgugna3 = (Graphics_cGuGna) this.yzolvGg;
                            this.AAWjF6fH = 1;
                            if (cgugna3.invoke(jSONObject, this) != chvqd) {
                                return rHta768t;
                            }
                        }
                    }
                } else {
                    this.AAWjF6fH = 2;
                    qNWcsaL3.invoke("Bad response code: " + responseCode, this);
                    if (rHta768t != chvqd) {
                        return rHta768t;
                    }
                }
                return chvqd;
            case 20:
                AtomicReference atomicReference = (AtomicReference) this.yzolvGg;
                int i30 = this.AAWjF6fH;
                try {
                    if (i30 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        umLoksz umloksz6 = (umLoksz) this.QVd7WzeM;
                        y4otwt2 = new y4otwT(EffectDef_gFtJR2g0.ABtCvv(umloksz6.wZgCypW()), ((dLG4I) this.ETXmI).invoke(umloksz6));
                        y4otwT y4otwt3 = (y4otwT) atomicReference.getAndSet(y4otwt2);
                        if (y4otwt3 != null) {
                            lbPc7RGt0 lbpc7rgt0 = y4otwt3.f6rOkeW;
                            this.QVd7WzeM = y4otwt2;
                            this.AAWjF6fH = 1;
                            if (EffectDef_gFtJR2g0.LjzdkTaiR(lbpc7rgt0, this) == chvqd) {
                                return chvqd;
                            }
                            y4otwt = y4otwt2;
                        }
                        Object obj6 = y4otwt2.whjgU;
                        this.QVd7WzeM = y4otwt2;
                        this.AAWjF6fH = 2;
                        invoke = ((HZG6iE9) obj4).invoke(obj6, this);
                        if (invoke == chvqd) {
                            return chvqd;
                        }
                        lwH0w.u7AVZt5(atomicReference, y4otwt2, null);
                        return invoke;
                    }
                    if (i30 != 1) {
                        if (i30 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        y4otwt2 = (y4otwT) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        invoke = obj;
                        lwH0w.u7AVZt5(atomicReference, y4otwt2, null);
                        return invoke;
                    }
                    y4otwt = (y4otwT) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    y4otwt2 = y4otwt;
                    Object obj62 = y4otwt2.whjgU;
                    this.QVd7WzeM = y4otwt2;
                    this.AAWjF6fH = 2;
                    invoke = ((HZG6iE9) obj4).invoke(obj62, this);
                    if (invoke == chvqd) {
                    }
                    lwH0w.u7AVZt5(atomicReference, y4otwt2, null);
                    return invoke;
                } catch (Throwable th7) {
                    lwH0w.u7AVZt5(atomicReference, y4otwt2, null);
                    throw th7;
                }
            default:
                return QVd7WzeM(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ S0zrp61M(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.LyrUgTu = obj2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ S0zrp61M(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.LyrUgTu = obj3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public S0zrp61M(PoseTrack_gUo9vfan guo9vfan, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 17;
        this.LyrUgTu = guo9vfan;
    }
}
