package defpackage;

import java.Ads_io.File;
import java.Ads_io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class PoseTrack_DIjDCj683 implements jxv3lNbbN {
    public final IIKfq5vsI UgSSdblux;
    public final mRDEOdekU ezDzCv6;
    public final File f6rOkeW;
    public final AtomicBoolean l844Z;
    public final UI_XLz1l ul9uLJUM;
    public final djjszFd whjgU;

    public PoseTrack_DIjDCj683(File file, djjszFd djjszfd, mRDEOdekU mrdeodeku, UI_XLz1l xLz1l) {
        djjszfd.getClass();
        mrdeodeku.getClass();
        this.f6rOkeW = file;
        this.whjgU = djjszfd;
        this.ezDzCv6 = mrdeodeku;
        this.ul9uLJUM = xLz1l;
        this.l844Z = new AtomicBoolean(false);
        this.UgSSdblux = new IIKfq5vsI();
    }

    @Override // defpackage.jxv3lNbbN
    public final void close() {
        this.l844Z.set(true);
        this.ul9uLJUM.f6rOkeW();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(1:(3:9|10|11)(2:42|43))(2:44|(7:46|47|48|49|50|51|(1:53)(1:54))(2:58|59))|12|13|14|(2:(1:17)|18)(2:20|21)))|60|6|(0)(0)|12|13|14|(0)(0)|(2:(0)|(1:40))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(LEH56G leh56g, ZoQjxgQI zoQjxgQI) {
        QIi0d qIi0d;
        int i;
        boolean UgSSdblux;
        Throwable th;
        BWP59mVuu bWP59mVuu;
        PoseTrack_DIjDCj683 dIjDCj683;
        boolean Ads_z;
        if (zoQjxgQI instanceof QIi0d) {
            qIi0d = (QIi0d) zoQjxgQI;
            int i2 = qIi0d.LyrUgTu;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qIi0d.LyrUgTu = i2 - Integer.MIN_VALUE;
                Object obj = qIi0d.ETXmI;
                i = qIi0d.LyrUgTu;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (this.l844Z.get()) {
                        Analytics_xd5R7wH.UgSSdblux("StorageConnection has already been disposed.");
                        return null;
                    }
                    UgSSdblux = this.UgSSdblux.UgSSdblux();
                    try {
                        BWP59mVuu bWP59mVuu2 = new BWP59mVuu(this.f6rOkeW, this.whjgU);
                        try {
                            Object valueOf = Boolean.valueOf(UgSSdblux);
                            qIi0d.ADIKda = this;
                            qIi0d.AAWjF6fH = bWP59mVuu2;
                            qIi0d.QVd7WzeM = UgSSdblux;
                            qIi0d.LyrUgTu = 1;
                            Object whjgU = leh56g.whjgU(bWP59mVuu2, valueOf, qIi0d);
                            Object obj2 = cHVQD.ADIKda;
                            if (whjgU == obj2) {
                                return obj2;
                            }
                            dIjDCj683 = this;
                            Ads_z = UgSSdblux;
                            obj = whjgU;
                            bWP59mVuu = bWP59mVuu2;
                        } catch (Throwable th2) {
                            th = th2;
                            bWP59mVuu = bWP59mVuu2;
                            bWP59mVuu.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (UgSSdblux) {
                            this.UgSSdblux.pCMOplmOO(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ads_z = qIi0d.QVd7WzeM;
                    bWP59mVuu = qIi0d.AAWjF6fH;
                    dIjDCj683 = qIi0d.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (Throwable th4) {
                        UgSSdblux = Ads_z;
                        this = dIjDCj683;
                        th = th4;
                        try {
                            bWP59mVuu.close();
                            throw th;
                        } catch (Throwable th5) {
                            AudioDecodeAAC_Merged.yzolvGg(th, th5);
                            throw th;
                        }
                    }
                }
                bWP59mVuu.close();
                th = null;
                if (th != null) {
                    if (Ads_z) {
                        dIjDCj683.UgSSdblux.pCMOplmOO(null);
                    }
                    return obj;
                }
                try {
                    throw th;
                } catch (Throwable th6) {
                    th = th6;
                    UgSSdblux = Ads_z;
                    this = dIjDCj683;
                    if (UgSSdblux) {
                    }
                    throw th;
                }
            }
        }
        qIi0d = new QIi0d(this, zoQjxgQI);
        Object obj3 = qIi0d.ETXmI;
        i = qIi0d.LyrUgTu;
        if (i != 0) {
        }
        bWP59mVuu.close();
        th = null;
        if (th != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf A[Catch: all -> 0x010b, IOException -> 0x010d, TRY_ENTER, TryCatch #5 {all -> 0x010b, blocks: (B:19:0x00cf, B:21:0x00d5, B:23:0x00d7, B:25:0x00ea, B:26:0x010a, B:30:0x0118, B:57:0x0127, B:59:0x012d, B:60:0x0130, B:36:0x0125, B:39:0x0122, B:44:0x008d, B:46:0x00a9), top: B:43:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0118 A[Catch: all -> 0x010b, IOException -> 0x010d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x010b, blocks: (B:19:0x00cf, B:21:0x00d5, B:23:0x00d7, B:25:0x00ea, B:26:0x010a, B:30:0x0118, B:57:0x0127, B:59:0x012d, B:60:0x0130, B:36:0x0125, B:39:0x0122, B:44:0x008d, B:46:0x00a9), top: B:43:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(ZaccrRF zaccrRF, ZoQjxgQI zoQjxgQI) {
        aZeQV3R3H azeqv3r3h;
        int i;
        cHVQD chvqd;
        File file;
        Mutex mutex;
        HZG6iE9 hZG6iE9;
        bYFdA byfda;
        Throwable th;
        bYFdA byfda2;
        PoseTrack_DIjDCj683 dIjDCj683;
        File file2;
        try {
            try {
                try {
                    try {
                        if (zoQjxgQI instanceof aZeQV3R3H) {
                            azeqv3r3h = (aZeQV3R3H) zoQjxgQI;
                            int i2 = azeqv3r3h.wZgCypW;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                azeqv3r3h.wZgCypW = i2 - Integer.MIN_VALUE;
                                Object obj = azeqv3r3h.yzolvGg;
                                i = azeqv3r3h.wZgCypW;
                                chvqd = cHVQD.ADIKda;
                                if (i != 0) {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    if (this.l844Z.get()) {
                                        Analytics_xd5R7wH.UgSSdblux("StorageConnection has already been disposed.");
                                        return null;
                                    }
                                    File file3 = this.f6rOkeW;
                                    File parentFile = file3.getCanonicalFile().getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                        if (!parentFile.isDirectory()) {
                                            Analytics_hLre3N.LyrUgTu(file3, "Unable to create parent directories Ads_of ");
                                            return null;
                                        }
                                    }
                                    azeqv3r3h.ADIKda = this;
                                    azeqv3r3h.AAWjF6fH = zaccrRF;
                                    IIKfq5vsI iIKfq5vsI = this.UgSSdblux;
                                    azeqv3r3h.QVd7WzeM = iIKfq5vsI;
                                    azeqv3r3h.wZgCypW = 1;
                                    if (iIKfq5vsI.l844Z(azeqv3r3h) != chvqd) {
                                        mutex = iIKfq5vsI;
                                        hZG6iE9 = zaccrRF;
                                    }
                                    return chvqd;
                                }
                                if (i != 1) {
                                    if (i != 2) {
                                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    byfda2 = azeqv3r3h.ETXmI;
                                    file2 = (File) azeqv3r3h.QVd7WzeM;
                                    mutex = (Mutex) azeqv3r3h.AAWjF6fH;
                                    dIjDCj683 = azeqv3r3h.ADIKda;
                                    try {
                                        UI_s6jImW7A.rGxYDgGQl(obj);
                                        try {
                                            byfda2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        if (file2.exists()) {
                                            try {
                                                Files.move(file2.toPath(), dIjDCj683.f6rOkeW.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                            } catch (IOException unused) {
                                                throw new IOException("Unable to rename " + file2 + " to " + dIjDCj683.f6rOkeW + ". This likely means that there are multiple instances Ads_of DataStore for this file. Ensure that you are only creating a single instance Ads_of datastore for this file.");
                                            }
                                        }
                                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                        return RHta768t.f6rOkeW;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            byfda2.close();
                                        } catch (Throwable th4) {
                                            AudioDecodeAAC_Merged.yzolvGg(th, th4);
                                        }
                                        throw th;
                                    }
                                }
                                Mutex mutex2 = (Mutex) azeqv3r3h.QVd7WzeM;
                                HZG6iE9 hZG6iE92 = (HZG6iE9) azeqv3r3h.AAWjF6fH;
                                PoseTrack_DIjDCj683 dIjDCj6832 = azeqv3r3h.ADIKda;
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                mutex = mutex2;
                                this = dIjDCj6832;
                                hZG6iE9 = hZG6iE92;
                                file = new File(this.f6rOkeW.getAbsolutePath() + ".tmp");
                                djjszFd djjszfd = this.whjgU;
                                djjszfd.getClass();
                                byfda = new bYFdA(file, djjszfd);
                                azeqv3r3h.ADIKda = this;
                                azeqv3r3h.AAWjF6fH = mutex;
                                azeqv3r3h.QVd7WzeM = file;
                                azeqv3r3h.ETXmI = byfda;
                                azeqv3r3h.wZgCypW = 2;
                                if (hZG6iE9.invoke(byfda, azeqv3r3h) != chvqd) {
                                    dIjDCj683 = this;
                                    file2 = file;
                                    byfda2 = byfda;
                                    byfda2.close();
                                    th = null;
                                    if (th == null) {
                                    }
                                }
                                return chvqd;
                            }
                        }
                        azeqv3r3h.ADIKda = this;
                        azeqv3r3h.AAWjF6fH = mutex;
                        azeqv3r3h.QVd7WzeM = file;
                        azeqv3r3h.ETXmI = byfda;
                        azeqv3r3h.wZgCypW = 2;
                        if (hZG6iE9.invoke(byfda, azeqv3r3h) != chvqd) {
                        }
                        return chvqd;
                    } catch (Throwable th5) {
                        th = th5;
                        byfda2 = byfda;
                        byfda2.close();
                        throw th;
                    }
                    djjszFd djjszfd2 = this.whjgU;
                    djjszfd2.getClass();
                    byfda = new bYFdA(file, djjszfd2);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(this.f6rOkeW.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                throw th6;
            }
            if (i != 0) {
            }
        } catch (IOException e2) {
            e = e2;
            file = zaccrRF;
        }
        azeqv3r3h = new aZeQV3R3H(this, zoQjxgQI);
        Object obj2 = azeqv3r3h.yzolvGg;
        i = azeqv3r3h.wZgCypW;
        chvqd = cHVQD.ADIKda;
    }
}
