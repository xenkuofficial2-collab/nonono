package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class eC9x0 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ eC9x0(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                return new eC9x0((aUIWPV) obj2, skjdi, 0);
            case 1:
                eC9x0 ec9x0 = new eC9x0((k4hyHiqu) obj2, skjdi, 1);
                ec9x0.ETXmI = obj;
                return ec9x0;
            case 2:
                return new eC9x0((qx9TyZzY) this.QVd7WzeM, (Uri) this.ETXmI, (InputEvent) obj2, skjdi, 2);
            case 3:
                eC9x0 ec9x02 = new eC9x0((File) obj2, skjdi, 3);
                ec9x02.ETXmI = obj;
                return ec9x02;
            case 4:
                eC9x0 ec9x03 = new eC9x0((uHflR) obj2, skjdi, 4);
                ec9x03.ETXmI = obj;
                return ec9x03;
            case 5:
                return new eC9x0((hzRRQgXEW) this.QVd7WzeM, (RbHtkTk) this.ETXmI, (clnTCv2M) obj2, skjdi, 5);
            case 6:
                return new eC9x0((Context) this.QVd7WzeM, (vjAvwZuom) this.ETXmI, (clnTCv2M) obj2, skjdi, 6);
            case 7:
                return new eC9x0((clnTCv2M) this.QVd7WzeM, (RbHtkTk) this.ETXmI, (bcOBOeMNL) obj2, skjdi, 7);
            case 8:
                eC9x0 ec9x04 = new eC9x0((duc929Evb) this.ETXmI, (Mxjmjm2sz) obj2, skjdi, 8);
                ec9x04.QVd7WzeM = obj;
                return ec9x04;
            case 9:
                eC9x0 ec9x05 = new eC9x0((cHE35Yq3) this.ETXmI, (PoseTrack_J2kBrMUc2) obj2, skjdi, 9);
                ec9x05.QVd7WzeM = obj;
                return ec9x05;
            case 10:
                eC9x0 ec9x06 = new eC9x0((PoseTrack_J2kBrMUc2) this.ETXmI, (HZG6iE9) obj2, skjdi, 10);
                ec9x06.QVd7WzeM = obj;
                return ec9x06;
            case 11:
                eC9x0 ec9x07 = new eC9x0((de0C1i) this.ETXmI, (trRDpaY) obj2, skjdi, 11);
                ec9x07.QVd7WzeM = obj;
                return ec9x07;
            case 12:
                eC9x0 ec9x08 = new eC9x0((URTwCe9Pt) this.ETXmI, (nioH8zx) obj2, skjdi, 12);
                ec9x08.QVd7WzeM = obj;
                return ec9x08;
            case 13:
                eC9x0 ec9x09 = new eC9x0((lbPc7RGt0) this.ETXmI, (HZG6iE9) obj2, skjdi, 13);
                ec9x09.QVd7WzeM = obj;
                return ec9x09;
            case 14:
                return new eC9x0((SLGfkW) this.QVd7WzeM, (WHZuh) this.ETXmI, (szmz13q3h) obj2, skjdi, 14);
            case 15:
                return new eC9x0((JdR6a) this.ETXmI, (WHZuh) obj2, skjdi, 15);
            default:
                return new eC9x0((R37qge) this.QVd7WzeM, (WorkMgr_JfxwV) this.ETXmI, (Pfw1zVquz) obj2, skjdi, 16);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
        }
        return ((eC9x0) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x018c, code lost:
    
        if (r2.v1apS(r17) == r0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d9, code lost:
    
        if (r0.f6rOkeW(r1, r17) == UI_r6) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01e9, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.K54fJgGL(r1, r2, r17) == UI_r6) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0326, code lost:
    
        if (defpackage.RbHtkTk.whjgU(r0, r1, r17) == r2) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02f2, code lost:
    
        if (r5 == r2) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03ca, code lost:
    
        if (r0 == r2) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0400, code lost:
    
        if (r0 == r2) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x04fe, code lost:
    
        if (defpackage.EffectDef_rFNUJbAal.wZgCypW(r5, UI_r6, r17) == r0) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x05f4, code lost:
    
        if (r10.l844Z(r17, r0) == r11) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0107, code lost:
    
        if (r1 == r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fb, code lost:
    
        if (r0.f6rOkeW(r2, r17) == r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0156, code lost:
    
        if (r1.f6rOkeW(r2, r17) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0145, code lost:
    
        if (r1.invoke(r17) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019b, code lost:
    
        if (r2.invoke(r1, r17) == r0) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:327:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x064e A[Catch: all -> 0x0622, TryCatch #1 {all -> 0x0622, blocks: (B:342:0x061c, B:344:0x0646, B:346:0x064e, B:347:0x065b, B:354:0x066b, B:356:0x0638, B:360:0x066e, B:364:0x0673, B:365:0x0674, B:372:0x0633, B:349:0x065c, B:351:0x0662), top: B:338:0x0610, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0675  */
    /* JADX WARN: Type inference failed for: r1v26, types: [OKFRHO] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [A9rhusi3U] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [aUIWPV] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [A9rhusi3U] */
    /* JADX WARN: Type inference failed for: r8v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Throwable, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:314:0x0642 -> B:301:0x0646). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        HbTBl hbTBl;
        Object whjgU;
        boolean Ads_z;
        Float f;
        PjObEro pjObEro;
        Object ezDzCv6;
        j02jqM j02jqm;
        mu8dS mu8ds;
        gmEdy1 gmedy1;
        Object whjgU2;
        Object whjgU3;
        Object whjgU4;
        String hpecdqBCZ;
        Object l844Z;
        String XYLT2vRPP;
        umLoksz umloksz;
        int i = 10;
        ?? r3 = 2;
        char c = 2;
        int i2 = 1;
        switch (this.ADIKda) {
            case 0:
                cHVQD chvqd = cHVQD.ADIKda;
                int i3 = this.AAWjF6fH;
                try {
                    if (i3 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        r3 = (aUIWPV) this.yzolvGg;
                        hbTBl = new HbTBl(r3);
                        this.QVd7WzeM = r3;
                        this.ETXmI = hbTBl;
                        this.AAWjF6fH = 1;
                        whjgU = hbTBl.whjgU(this);
                        r3 = r3;
                        if (whjgU == chvqd) {
                        }
                        if (((Boolean) whjgU).booleanValue()) {
                        }
                    } else {
                        if (i3 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hbTBl = (HbTBl) this.ETXmI;
                        A9rhusi3U a9rhusi3U = (A9rhusi3U) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        whjgU = obj;
                        r3 = a9rhusi3U;
                        if (((Boolean) whjgU).booleanValue()) {
                            gR3aq.whjgU.set(false);
                            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                                Kbp5XgXS7 kbp5XgXS7 = PoseTrack_ZdhyOTyW9.AAWjF6fH.pCMOplmOO;
                                Ads_z = kbp5XgXS7 != null && kbp5XgXS7.pCMOplmOO();
                            }
                            if (Ads_z) {
                                PoseTrack_ZdhyOTyW9.f6rOkeW();
                            }
                            this.QVd7WzeM = r3;
                            this.ETXmI = hbTBl;
                            this.AAWjF6fH = 1;
                            whjgU = hbTBl.whjgU(this);
                            r3 = r3;
                            if (whjgU == chvqd) {
                                return chvqd;
                            }
                            if (((Boolean) whjgU).booleanValue()) {
                                r3.f6rOkeW(null);
                                return RHta768t.f6rOkeW;
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        r8 = th instanceof CancellationException ? th : 0;
                        if (r8 == 0) {
                            r8 = new CancellationException("Channel was consumed, consumer had failed");
                            r8.initCause(th);
                        }
                        r3.f6rOkeW(r8);
                        throw th2;
                    }
                }
                break;
            case 1:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                k4hyHiqu k4hyhiqu = (k4hyHiqu) this.yzolvGg;
                trRDpaY trrdpay = k4hyhiqu.rDKpR1;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i4 = this.AAWjF6fH;
                try {
                } catch (Throwable th3) {
                    Float f2 = new Float(TimelineKeyframeEngine.ezDzCv6);
                    this.ETXmI = th3;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 4;
                    if (trrdpay.l844Z(this, f2) != chvqd2) {
                        throw th3;
                    }
                }
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Float f3 = (Float) this.ETXmI;
                    if (f3 != null) {
                        PjObEro pjObEro2 = new PjObEro(new vMk1WY((int) Math.ceil(f3.floatValue() / (Math.abs(EffectDef_ts0.tGbU5au(k4hyhiqu).rDKpR1.JYycKj(k4hyhiqu.kYyJL6z)) / 1000.0f)), 1200, LYqOGN.ezDzCv6), I6jEBWk.ADIKda, ((-1200) + k4hyhiqu.LjzdkTaiR) * (-1));
                        Float f4 = new Float(TimelineKeyframeEngine.ezDzCv6);
                        this.ETXmI = f3;
                        this.QVd7WzeM = pjObEro2;
                        this.AAWjF6fH = 1;
                        if (trrdpay.l844Z(this, f4) != chvqd2) {
                            f = f3;
                            pjObEro = pjObEro2;
                            trRDpaY trrdpay2 = k4hyhiqu.rDKpR1;
                            this.ETXmI = null;
                            this.QVd7WzeM = null;
                            this.AAWjF6fH = 2;
                            ezDzCv6 = trRDpaY.ezDzCv6(trrdpay2, f, pjObEro, null, this, 12);
                            if (ezDzCv6 == chvqd2) {
                            }
                        }
                        return chvqd2;
                    }
                    return rHta768t;
                }
                if (i4 == 1) {
                    ?? r1 = (OKFRHO) this.QVd7WzeM;
                    Float f5 = (Float) this.ETXmI;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    pjObEro = r1;
                    f = f5;
                    trRDpaY trrdpay22 = k4hyhiqu.rDKpR1;
                    this.ETXmI = null;
                    this.QVd7WzeM = null;
                    this.AAWjF6fH = 2;
                    ezDzCv6 = trRDpaY.ezDzCv6(trrdpay22, f, pjObEro, null, this, 12);
                    if (ezDzCv6 == chvqd2) {
                        return chvqd2;
                    }
                } else {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        if (i4 != 4) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th4 = (Throwable) this.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        throw th4;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ezDzCv6 = obj;
                }
                Float f6 = new Float(TimelineKeyframeEngine.ezDzCv6);
                this.AAWjF6fH = 3;
                break;
            case 2:
                cHVQD chvqd3 = cHVQD.ADIKda;
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    faEhE faehe = ((qx9TyZzY) this.QVd7WzeM).f6rOkeW;
                    Uri uri = (Uri) this.ETXmI;
                    InputEvent inputEvent = (InputEvent) this.yzolvGg;
                    this.AAWjF6fH = 1;
                    if (faehe.ezDzCv6(uri, inputEvent, this) == chvqd3) {
                        return chvqd3;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 3:
                cHVQD chvqd4 = cHVQD.ADIKda;
                int i6 = this.AAWjF6fH;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j02jqM j02jqm2 = (j02jqM) this.ETXmI;
                    File file = (File) this.yzolvGg;
                    PoseTrack_SFHymAY sFHymAY = new PoseTrack_SFHymAY(file, 11, j02jqm2);
                    Object obj2 = sa3EFmEoM.whjgU;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (sa3EFmEoM.whjgU) {
                        try {
                            LinkedHashMap linkedHashMap = sa3EFmEoM.ezDzCv6;
                            path.getClass();
                            Object obj3 = linkedHashMap.get(path);
                            Object obj4 = obj3;
                            if (obj3 == null) {
                                sa3EFmEoM sa3efmeom = new sa3EFmEoM(path);
                                linkedHashMap.put(path, sa3efmeom);
                                obj4 = sa3efmeom;
                            }
                            sa3EFmEoM sa3efmeom2 = (sa3EFmEoM) obj4;
                            sa3efmeom2.f6rOkeW.add(sFHymAY);
                            if (sa3efmeom2.f6rOkeW.size() == 1) {
                                sa3efmeom2.startWatching();
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    mu8dS mu8ds2 = new mu8dS(path, i2, sFHymAY);
                    RHta768t rHta768t2 = RHta768t.f6rOkeW;
                    this.ETXmI = j02jqm2;
                    this.QVd7WzeM = mu8ds2;
                    this.AAWjF6fH = 1;
                    if (j02jqm2.LyrUgTu.ul9uLJUM(this, rHta768t2) != chvqd4) {
                        j02jqm = j02jqm2;
                        mu8ds = mu8ds2;
                    }
                    return chvqd4;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return RHta768t.f6rOkeW;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mu8ds = (mu8dS) this.QVd7WzeM;
                j02jqm = (j02jqM) this.ETXmI;
                UI_s6jImW7A.rGxYDgGQl(obj);
                UI_XLz1l xLz1l = new UI_XLz1l(i, mu8ds);
                this.ETXmI = null;
                this.QVd7WzeM = null;
                this.AAWjF6fH = 2;
                break;
            case 4:
                RHta768t rHta768t3 = RHta768t.f6rOkeW;
                uHflR uhflr = (uHflR) this.yzolvGg;
                umLoksz umloksz2 = (umLoksz) this.ETXmI;
                cHVQD chvqd5 = cHVQD.ADIKda;
                int i7 = this.AAWjF6fH;
                if (i7 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new WorkMgr_EZX81a(uhflr, (Skjdi) r8, 16), 3);
                    GrIF41zF grIF41zF = (GrIF41zF) uhflr.ul9uLJUM.getValue();
                    this.ETXmI = null;
                    this.QVd7WzeM = udFZ2CUi;
                    this.AAWjF6fH = 1;
                    o6297 o6297Var = PoseTrack_O0iJc.f6rOkeW;
                    Object O6GpiiET = UI_s6jImW7A.O6GpiiET(1500L, new WorkMgr_EZX81a(grIF41zF, (Skjdi) r8, 15), this);
                    if (O6GpiiET != chvqd5) {
                        O6GpiiET = rHta768t3;
                    }
                    if (O6GpiiET == chvqd5) {
                        return chvqd5;
                    }
                    gmedy1 = udFZ2CUi;
                } else {
                    if (i7 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gmedy1 = (gmEdy1) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                gmedy1.f6rOkeW(null);
                return rHta768t3;
            case 5:
                RbHtkTk rbHtkTk = (RbHtkTk) this.ETXmI;
                clnTCv2M clntcv2m = (clnTCv2M) this.yzolvGg;
                cHVQD chvqd6 = cHVQD.ADIKda;
                int Ads_i8 = this.AAWjF6fH;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hzRRQgXEW hzrrqgxew = (hzRRQgXEW) this.QVd7WzeM;
                    if (!(hzrrqgxew instanceof RrV2oAJL)) {
                        if (!(hzrrqgxew instanceof zqVweP)) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        rZajfrK rzajfrk = (rZajfrK) BVWVeKmIb.Jtx7w0m(((zqVweP) hzrrqgxew).f6rOkeW);
                        String str = rzajfrk != null ? rzajfrk.whjgU : null;
                        String uAph957O = (str == null || FrFCZD.M2b6zB(str)) ? clntcv2m.uAph957O() : v9PYFr2V.ETXmI(clntcv2m.uAph957O(), " ", str);
                        this.AAWjF6fH = 2;
                        whjgU2 = RbHtkTk.whjgU(rbHtkTk, uAph957O, this);
                        break;
                    } else {
                        String yTQFys = clntcv2m.yTQFys(((RrV2oAJL) hzrrqgxew).f6rOkeW.whjgU);
                        this.AAWjF6fH = 1;
                        whjgU3 = RbHtkTk.whjgU(rbHtkTk, yTQFys, this);
                        break;
                    }
                    return chvqd6;
                }
                if (Ads_i8 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU3 = obj;
                } else {
                    if (Ads_i8 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU2 = obj;
                }
                return RHta768t.f6rOkeW;
            case 6:
                clnTCv2M clntcv2m2 = (clnTCv2M) this.yzolvGg;
                Context context = (Context) this.QVd7WzeM;
                cHVQD chvqd7 = cHVQD.ADIKda;
                int UI_i9 = this.AAWjF6fH;
                if (UI_i9 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    oEHRlpc oehrlpc = oEHRlpc.f6rOkeW;
                    ArrayList arrayList = ((vjAvwZuom) this.ETXmI).f6rOkeW.whjgU;
                    this.AAWjF6fH = 1;
                    whjgU4 = oehrlpc.whjgU(context, arrayList, this);
                    if (whjgU4 == chvqd7) {
                        return chvqd7;
                    }
                } else {
                    if (UI_i9 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    whjgU4 = obj;
                }
                int intValue = ((Number) whjgU4).intValue();
                if (intValue > 0) {
                    hpecdqBCZ = clntcv2m2.Uu0YF(intValue);
                } else {
                    oEHRlpc oehrlpc2 = oEHRlpc.f6rOkeW;
                    hpecdqBCZ = !oEHRlpc.UgSSdblux() ? clntcv2m2.hpecdqBCZ() : clntcv2m2.K54fJgGL();
                }
                UI_exqX7Ra.whjgU(context, hpecdqBCZ, intValue == 0);
                return RHta768t.f6rOkeW;
            case 7:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.yzolvGg;
                clnTCv2M clntcv2m3 = (clnTCv2M) this.QVd7WzeM;
                cHVQD chvqd8 = cHVQD.ADIKda;
                int i10 = this.AAWjF6fH;
                if (i10 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl.setValue(Boolean.TRUE);
                    BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                    this.AAWjF6fH = 1;
                    l844Z = zrEd35.l844Z(this);
                    break;
                } else {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    l844Z = obj;
                }
                Boolean bool = (Boolean) l844Z;
                if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE)) {
                    XYLT2vRPP = clntcv2m3.hAKD4YNtH();
                } else if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.FALSE)) {
                    XYLT2vRPP = clntcv2m3.BLW58Hib();
                } else {
                    if (bool != null) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    XYLT2vRPP = clntcv2m3.XYLT2vRPP();
                }
                bcoboemnl.setValue(Boolean.FALSE);
                RbHtkTk rbHtkTk2 = (RbHtkTk) this.ETXmI;
                this.AAWjF6fH = 2;
                break;
            case 8:
                cHVQD chvqd9 = cHVQD.ADIKda;
                int i11 = this.AAWjF6fH;
                if (i11 != 0) {
                    if (i11 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return RHta768t.f6rOkeW;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                umLoksz umloksz3 = (umLoksz) this.QVd7WzeM;
                duc929Evb duc929evb = (duc929Evb) this.ETXmI;
                Mxjmjm2sz mxjmjm2sz = (Mxjmjm2sz) this.yzolvGg;
                this.AAWjF6fH = 1;
                duc929evb.whjgU(umloksz3, mxjmjm2sz, this);
                return chvqd9;
            case 9:
                cHVQD chvqd10 = cHVQD.ADIKda;
                int i12 = this.AAWjF6fH;
                if (i12 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.QVd7WzeM;
                    cHE35Yq3 che35yq3 = (cHE35Yq3) this.ETXmI;
                    Graphics_HFC7p hFC7p = new Graphics_HFC7p(bo0vakw6, 13, (PoseTrack_J2kBrMUc2) this.yzolvGg);
                    this.AAWjF6fH = 1;
                    if (che35yq3.invoke(hFC7p, this) == chvqd10) {
                        return chvqd10;
                    }
                } else {
                    if (i12 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 10:
                cHVQD chvqd11 = cHVQD.ADIKda;
                int i13 = this.AAWjF6fH;
                if (i13 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    LFbKM lFbKM = (LFbKM) this.QVd7WzeM;
                    PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) this.ETXmI;
                    j2kBrMUc2.QVd7WzeM = lFbKM;
                    HZG6iE9 hZG6iE9 = (HZG6iE9) this.yzolvGg;
                    UI_bo0vakW6 bo0vakw62 = j2kBrMUc2.ETXmI;
                    this.AAWjF6fH = 1;
                    if (hZG6iE9.invoke(bo0vakw62, this) == chvqd11) {
                        return chvqd11;
                    }
                } else {
                    if (i13 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 11:
                cHVQD chvqd12 = cHVQD.ADIKda;
                int i14 = this.AAWjF6fH;
                if (i14 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umLoksz umloksz4 = (umLoksz) this.QVd7WzeM;
                    NkUGF udFZ2CUi2 = EffectDef_lpDEzQ097.udFZ2CUi(new A5tzX((de0C1i) this.ETXmI, 19));
                    be7B4w be7b4w = new be7B4w((trRDpaY) this.yzolvGg, 7, umloksz4);
                    this.AAWjF6fH = 1;
                    if (udFZ2CUi2.f6rOkeW(be7b4w, this) == chvqd12) {
                        return chvqd12;
                    }
                } else {
                    if (i14 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 12:
                nioH8zx nioh8zx = (nioH8zx) this.yzolvGg;
                URTwCe9Pt uRTwCe9Pt = (URTwCe9Pt) this.ETXmI;
                cHVQD chvqd13 = cHVQD.ADIKda;
                int i15 = this.AAWjF6fH;
                if (i15 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    zmkw5BaB zmkw5bab = (zmkw5BaB) this.QVd7WzeM;
                    if (EffectDef_kpF3wsvz.efpUr(uRTwCe9Pt, eNIMli.ADIKda)) {
                        YcMXh4ghx ycMXh4ghx = new YcMXh4ghx(zmkw5bab, 0);
                        this.AAWjF6fH = 1;
                        break;
                    } else {
                        Graphics_cGuGna cgugna = new Graphics_cGuGna(nioh8zx, zmkw5bab, (Skjdi) r8, 18);
                        this.AAWjF6fH = 2;
                        break;
                    }
                } else {
                    if (i15 != 1 && i15 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            case 13:
                cHVQD chvqd14 = cHVQD.ADIKda;
                int i16 = this.AAWjF6fH;
                if (i16 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    umloksz = (umLoksz) this.QVd7WzeM;
                    lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) this.ETXmI;
                    this.QVd7WzeM = umloksz;
                    this.AAWjF6fH = 1;
                    break;
                } else {
                    if (i16 != 1) {
                        if (i16 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    umloksz = (umLoksz) this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                HZG6iE9 hZG6iE92 = (HZG6iE9) this.yzolvGg;
                this.QVd7WzeM = null;
                this.AAWjF6fH = 2;
                break;
            case 14:
                cHVQD chvqd15 = cHVQD.ADIKda;
                int i17 = this.AAWjF6fH;
                if (i17 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    inlxaV inlxav = ((SLGfkW) this.QVd7WzeM).u7AVZt5;
                    if (inlxav != null) {
                        this.AAWjF6fH = 1;
                        break;
                    }
                } else {
                    if (i17 != 1) {
                        if (i17 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                WHZuh wHZuh = (WHZuh) this.ETXmI;
                szmz13q3h szmz13q3hVar = (szmz13q3h) this.yzolvGg;
                this.AAWjF6fH = 2;
                break;
            case 15:
                RHta768t rHta768t4 = RHta768t.f6rOkeW;
                JdR6a jdR6a = (JdR6a) this.ETXmI;
                cHVQD chvqd16 = cHVQD.ADIKda;
                int i18 = this.AAWjF6fH;
                try {
                } catch (Throwable th6) {
                    QlyeMVX8a qlyeMVX8a = jdR6a.efpUr;
                    if (qlyeMVX8a == null) {
                        throw th6;
                    }
                    this.QVd7WzeM = th6;
                    this.AAWjF6fH = 4;
                    qlyeMVX8a.invoke(this);
                    if (rHta768t4 != chvqd16) {
                        throw th6;
                    }
                }
                if (i18 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    inlxaV inlxav2 = jdR6a.nccOKIk2y;
                    if (inlxav2 != null) {
                        this.AAWjF6fH = 1;
                        if (inlxav2.invoke(this) == chvqd16) {
                            return chvqd16;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        if (i18 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            QlyeMVX8a qlyeMVX8a2 = jdR6a.efpUr;
                            if (qlyeMVX8a2 != null) {
                                this.AAWjF6fH = 3;
                                qlyeMVX8a2.invoke(this);
                                break;
                            }
                            return rHta768t4;
                        }
                        if (i18 == 3) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t4;
                        }
                        if (i18 != 4) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th7 = (Throwable) this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        throw th7;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                WHZuh wHZuh2 = (WHZuh) this.yzolvGg;
                this.AAWjF6fH = 2;
                break;
            default:
                WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) this.ETXmI;
                cHVQD chvqd17 = cHVQD.ADIKda;
                int i19 = this.AAWjF6fH;
                if (i19 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    R37qge r37qge = (R37qge) this.QVd7WzeM;
                    r37qge.getClass();
                    List list = r37qge.ADIKda;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : list) {
                        if (((IoEzyb) obj5).whjgU(jfxwV)) {
                            arrayList2.add(obj5);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                    int size = arrayList2.size();
                    int i20 = 0;
                    while (i20 < size) {
                        Object obj6 = arrayList2.get(i20);
                        i20++;
                        IoEzyb ioEzyb = (IoEzyb) obj6;
                        ioEzyb.getClass();
                        arrayList3.add(new k6dqfnK(new YxwFqnhGZ(ioEzyb, r8, 12), eNIMli.ADIKda, -2, cLucnww.ADIKda));
                    }
                    nioH8zx Nz1TwXGk = ModelVideoImportPipeline.Nz1TwXGk(new NkUGF(c, (nioH8zx[]) BVWVeKmIb.ChGta(arrayList3).toArray(new nioH8zx[0])));
                    be7B4w be7b4w2 = new be7B4w((Pfw1zVquz) this.yzolvGg, 9, jfxwV);
                    this.AAWjF6fH = 1;
                    if (Nz1TwXGk.f6rOkeW(be7b4w2, this) == chvqd17) {
                        return chvqd17;
                    }
                } else {
                    if (i19 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ eC9x0(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ eC9x0(Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
    }
}
