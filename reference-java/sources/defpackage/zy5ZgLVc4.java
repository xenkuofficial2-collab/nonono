package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.nio.channels.FileLock;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class zy5ZgLVc4 implements mRDEOdekU {
    public final xTCUf4aI ADIKda;
    public final IIKfq5vsI HFMOOd6dn;
    public final String UgSSdblux;
    public final FWIPNX5 ezDzCv6;
    public final URTwCe9Pt f6rOkeW;
    public final String l844Z;
    public final xTCUf4aI pCMOplmOO;
    public final String ul9uLJUM;
    public final File whjgU;

    public zy5ZgLVc4(URTwCe9Pt uRTwCe9Pt, File file) {
        uRTwCe9Pt.getClass();
        file.getClass();
        this.f6rOkeW = uRTwCe9Pt;
        this.whjgU = file;
        Object obj = sa3EFmEoM.whjgU;
        this.ezDzCv6 = new FWIPNX5(new eC9x0(file, null, 3), eNIMli.ADIKda, -2, cLucnww.ADIKda);
        this.ul9uLJUM = ".lock";
        this.l844Z = ".version";
        this.UgSSdblux = "fcntl failed: EAGAIN";
        this.HFMOOd6dn = new IIKfq5vsI();
        this.pCMOplmOO = new xTCUf4aI(new dMK98(this, 1));
        this.ADIKda = new xTCUf4aI(new dMK98(this, 0));
    }

    public static final void UgSSdblux(zy5ZgLVc4 zy5zglvc4, File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Analytics_hLre3N.LyrUgTu(file, "Unable to create parent directories Ads_of ");
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // defpackage.mRDEOdekU
    public final Object ezDzCv6(ZaccrRF zaccrRF) {
        xTCUf4aI xtcuf4ai = this.ADIKda;
        if (xtcuf4ai.f6rOkeW()) {
            return new Integer(P146zyBuY.whjgU.nativeIncrementAndGetCounterValue(((P146zyBuY) xtcuf4ai.getValue()).f6rOkeW));
        }
        return EffectDef_kpF3wsvz.K54fJgGL(this.f6rOkeW, new TWjDZmDNT(this, null, 1), zaccrRF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
    
        if (r1 == UI_r6) goto L38;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b9 A[Catch: all -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00bd, blocks: (B:16:0x00b9, B:30:0x00d9, B:31:0x00dc), top: B:7:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: all -> 0x00bd, TRY_ENTER, TryCatch #6 {all -> 0x00bd, blocks: (B:16:0x00b9, B:30:0x00d9, B:31:0x00dc), top: B:7:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.mRDEOdekU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        zxOGS zxogs;
        Object obj;
        int i;
        cHVQD chvqd;
        dLG4I dlg4i2;
        Throwable th;
        Object yzolvGg;
        Object obj2;
        Object obj3;
        dLG4I dlg4i3;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object invoke;
        Object obj4;
        Object obj5;
        try {
            try {
                try {
                    if (zoQjxgQI instanceof zxOGS) {
                        zxogs = (zxOGS) zoQjxgQI;
                        int i2 = zxogs.LyrUgTu;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            zxogs.LyrUgTu = i2 - Integer.MIN_VALUE;
                            obj = zxogs.ETXmI;
                            i = zxogs.LyrUgTu;
                            chvqd = cHVQD.ADIKda;
                            if (i != 0) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                zxogs.ADIKda = this;
                                zxogs.AAWjF6fH = dlg4i;
                                IIKfq5vsI iIKfq5vsI = this.HFMOOd6dn;
                                zxogs.QVd7WzeM = iIKfq5vsI;
                                zxogs.LyrUgTu = 1;
                                Object l844Z = iIKfq5vsI.l844Z(zxogs);
                                dlg4i2 = dlg4i;
                                obj = iIKfq5vsI;
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        fileLock = (FileLock) zxogs.QVd7WzeM;
                                        closeable = (Closeable) zxogs.AAWjF6fH;
                                        obj4 = (Mutex) zxogs.ADIKda;
                                        try {
                                            UI_s6jImW7A.rGxYDgGQl(obj);
                                            obj5 = obj;
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            try {
                                                EffectDef_ts0.DeqBrqJkz(closeable, null);
                                                ((IIKfq5vsI) obj4).pCMOplmOO(null);
                                                return obj5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = obj4;
                                                ((IIKfq5vsI) obj).pCMOplmOO(null);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (fileLock != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    closeable = (Closeable) zxogs.QVd7WzeM;
                                    obj3 = (Mutex) zxogs.AAWjF6fH;
                                    dlg4i3 = (dLG4I) zxogs.ADIKda;
                                    try {
                                        UI_s6jImW7A.rGxYDgGQl(obj);
                                        obj2 = obj;
                                        fileLock2 = (FileLock) obj2;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileLock = null;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                    try {
                                        zxogs.ADIKda = obj3;
                                        zxogs.AAWjF6fH = closeable;
                                        zxogs.QVd7WzeM = fileLock2;
                                        zxogs.LyrUgTu = 3;
                                        invoke = dlg4i3.invoke(zxogs);
                                        if (invoke != chvqd) {
                                            obj4 = obj3;
                                            fileLock = fileLock2;
                                            obj5 = invoke;
                                            if (fileLock != null) {
                                            }
                                            EffectDef_ts0.DeqBrqJkz(closeable, null);
                                            ((IIKfq5vsI) obj4).pCMOplmOO(null);
                                            return obj5;
                                        }
                                        return chvqd;
                                    } catch (Throwable th5) {
                                        fileLock = fileLock2;
                                        th = th5;
                                        if (fileLock != null) {
                                        }
                                        throw th;
                                    }
                                }
                                Mutex mutex = (Mutex) zxogs.QVd7WzeM;
                                dLG4I dlg4i4 = (dLG4I) zxogs.AAWjF6fH;
                                zy5ZgLVc4 zy5zglvc4 = (zy5ZgLVc4) zxogs.ADIKda;
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                obj = mutex;
                                this = zy5zglvc4;
                                dlg4i2 = dlg4i4;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.pCMOplmOO.getValue());
                            zxogs.ADIKda = dlg4i2;
                            zxogs.AAWjF6fH = obj;
                            zxogs.QVd7WzeM = fileOutputStream;
                            zxogs.LyrUgTu = 2;
                            yzolvGg = Graphics_gYOzq72AO.yzolvGg(fileOutputStream, zxogs);
                            if (yzolvGg != chvqd) {
                                Object obj6 = obj;
                                obj2 = yzolvGg;
                                obj3 = obj6;
                                dlg4i3 = dlg4i2;
                                closeable = fileOutputStream;
                                fileLock2 = (FileLock) obj2;
                                zxogs.ADIKda = obj3;
                                zxogs.AAWjF6fH = closeable;
                                zxogs.QVd7WzeM = fileLock2;
                                zxogs.LyrUgTu = 3;
                                invoke = dlg4i3.invoke(zxogs);
                                if (invoke != chvqd) {
                                }
                            }
                            return chvqd;
                        }
                    }
                    zxogs.ADIKda = dlg4i2;
                    zxogs.AAWjF6fH = obj;
                    zxogs.QVd7WzeM = fileOutputStream;
                    zxogs.LyrUgTu = 2;
                    yzolvGg = Graphics_gYOzq72AO.yzolvGg(fileOutputStream, zxogs);
                    if (yzolvGg != chvqd) {
                    }
                    return chvqd;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream((File) this.pCMOplmOO.getValue());
            } catch (Throwable th7) {
                th = th7;
                ((IIKfq5vsI) obj).pCMOplmOO(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (Throwable th8) {
            obj = zxogs;
            try {
                throw th8;
            } catch (Throwable th9) {
                EffectDef_ts0.DeqBrqJkz(dlg4i, th8);
                throw th9;
            }
        }
        zxogs = new zxOGS(this, zoQjxgQI);
        obj = zxogs.ETXmI;
        i = zxogs.LyrUgTu;
        chvqd = cHVQD.ADIKda;
    }

    @Override // defpackage.mRDEOdekU
    public final nioH8zx l844Z() {
        return this.ezDzCv6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00de A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e2, blocks: (B:15:0x00de, B:31:0x00f9, B:32:0x00fc), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f9 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #2 {all -> 0x00e2, blocks: (B:15:0x00de, B:31:0x00f9, B:32:0x00fc), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r18v0, types: [HZG6iE9] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, wSwY812j] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [IIKfq5vsI] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.Ads_io.Closeable] */
    @Override // defpackage.mRDEOdekU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        ?? r3;
        ?? r4;
        ?? r1;
        IIKfq5vsI iIKfq5vsI;
        FileLock fileLock;
        FileLock fileLock2;
        FileInputStream fileInputStream;
        boolean Ads_z;
        try {
            if (zoQjxgQI instanceof wSwY812j) {
                wSwY812j wswy812j = (wSwY812j) zoQjxgQI;
                int i = wswy812j.wZgCypW;
                if ((i & Integer.MIN_VALUE) != 0) {
                    wswy812j.wZgCypW = i - Integer.MIN_VALUE;
                    r3 = wswy812j;
                    Object obj = r3.yzolvGg;
                    r4 = r3.wZgCypW;
                    if (r4 == 0) {
                        if (r4 == 1) {
                            r1 = r3.ETXmI;
                            iIKfq5vsI = r3.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                Ads_z = r1;
                                if (Ads_z) {
                                    iIKfq5vsI.pCMOplmOO(null);
                                }
                                return obj;
                            } catch (Throwable th) {
                                th = th;
                                if (r1 != 0) {
                                }
                                throw th;
                            }
                        }
                        if (r4 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = r3.ETXmI;
                        fileLock2 = r3.QVd7WzeM;
                        fileInputStream = r3.AAWjF6fH;
                        IIKfq5vsI iIKfq5vsI2 = r3.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            r1 = z2;
                            r3 = iIKfq5vsI2;
                            if (fileLock2 != null) {
                                fileLock2.release();
                            }
                            try {
                                EffectDef_ts0.DeqBrqJkz(fileInputStream, null);
                                if (r1 != 0) {
                                    r3.pCMOplmOO(null);
                                }
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                iIKfq5vsI = r3;
                                if (r1 != 0) {
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileLock2 != null) {
                            }
                            throw th;
                        }
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    IIKfq5vsI iIKfq5vsI3 = this.HFMOOd6dn;
                    boolean UgSSdblux = iIKfq5vsI3.UgSSdblux();
                    cHVQD chvqd = cHVQD.ADIKda;
                    try {
                        if (UgSSdblux) {
                            FileInputStream fileInputStream2 = new FileInputStream((File) this.pCMOplmOO.getValue());
                            try {
                                try {
                                    fileLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileLock2 = null;
                                    if (fileLock2 != null) {
                                    }
                                    throw th;
                                }
                            } catch (IOException e) {
                                String message = e.getMessage();
                                if (message != null) {
                                    String str = this.UgSSdblux;
                                    str.getClass();
                                    if (message.startsWith(str)) {
                                        fileLock = null;
                                    }
                                }
                                String message2 = e.getMessage();
                                if (message2 == null || !message2.startsWith("Resource deadlock would occur")) {
                                    throw e;
                                }
                                fileLock = null;
                            }
                            try {
                                Boolean valueOf = Boolean.valueOf(fileLock != null);
                                r3.ADIKda = iIKfq5vsI3;
                                r3.AAWjF6fH = fileInputStream2;
                                r3.QVd7WzeM = fileLock;
                                r3.ETXmI = UgSSdblux;
                                r3.wZgCypW = 2;
                                obj = hZG6iE9.invoke(valueOf, r3);
                                if (obj != chvqd) {
                                    fileLock2 = fileLock;
                                    r3 = iIKfq5vsI3;
                                    r1 = UgSSdblux;
                                    fileInputStream = fileInputStream2;
                                    if (fileLock2 != null) {
                                    }
                                    EffectDef_ts0.DeqBrqJkz(fileInputStream, null);
                                    if (r1 != 0) {
                                    }
                                    return obj;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileLock2 = fileLock;
                                if (fileLock2 != null) {
                                    fileLock2.release();
                                }
                                throw th;
                            }
                        } else {
                            Boolean bool = Boolean.FALSE;
                            r3.ADIKda = iIKfq5vsI3;
                            r3.ETXmI = UgSSdblux;
                            r3.wZgCypW = 1;
                            obj = hZG6iE9.invoke(bool, r3);
                            if (obj != chvqd) {
                                iIKfq5vsI = iIKfq5vsI3;
                                Ads_z = UgSSdblux;
                                if (Ads_z) {
                                }
                                return obj;
                            }
                        }
                        return chvqd;
                    } catch (Throwable th6) {
                        th = th6;
                        iIKfq5vsI = iIKfq5vsI3;
                        r1 = UgSSdblux;
                        if (r1 != 0) {
                            iIKfq5vsI.pCMOplmOO(null);
                        }
                        throw th;
                    }
                }
            }
            if (r4 == 0) {
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    EffectDef_ts0.DeqBrqJkz(r4, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                    iIKfq5vsI = r3;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        }
        r3 = new wSwY812j(this, zoQjxgQI);
        Object obj2 = r3.yzolvGg;
        r4 = r3.wZgCypW;
    }

    @Override // defpackage.mRDEOdekU
    public final Object whjgU(ZoQjxgQI zoQjxgQI) {
        xTCUf4aI xtcuf4ai = this.ADIKda;
        if (xtcuf4ai.f6rOkeW()) {
            return new Integer(P146zyBuY.whjgU.nativeGetCounterValue(((P146zyBuY) xtcuf4ai.getValue()).f6rOkeW));
        }
        return EffectDef_kpF3wsvz.K54fJgGL(this.f6rOkeW, new TWjDZmDNT(this, null, 0), zoQjxgQI);
    }
}
