package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class BWP59mVuu implements jxv3lNbbN {
    public final AtomicBoolean ezDzCv6;
    public final File f6rOkeW;
    public final djjszFd whjgU;

    public BWP59mVuu(File file, djjszFd djjszfd) {
        djjszfd.getClass();
        this.f6rOkeW = file;
        this.whjgU = djjszfd;
        this.ezDzCv6 = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|46|47|(1:49)|50)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:36)|(1:21)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x006e, code lost:
    
        r7 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [BWP59mVuu] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object f6rOkeW(BWP59mVuu bWP59mVuu, ZoQjxgQI zoQjxgQI) {
        LokSU lokSU;
        ?? r1;
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th2;
        if (zoQjxgQI instanceof LokSU) {
            lokSU = (LokSU) zoQjxgQI;
            int i = lokSU.yzolvGg;
            if ((i & Integer.MIN_VALUE) != 0) {
                lokSU.yzolvGg = i - Integer.MIN_VALUE;
                Object obj = lokSU.QVd7WzeM;
                r1 = lokSU.yzolvGg;
                cHVQD chvqd = cHVQD.ADIKda;
                if (r1 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (bWP59mVuu.ezDzCv6.get()) {
                        Analytics_xd5R7wH.UgSSdblux("This scope has already been closed.");
                        return null;
                    }
                    try {
                        FileInputStream fileInputStream3 = new FileInputStream(bWP59mVuu.f6rOkeW);
                        try {
                            djjszFd djjszfd = bWP59mVuu.whjgU;
                            lokSU.ADIKda = bWP59mVuu;
                            lokSU.AAWjF6fH = fileInputStream3;
                            lokSU.yzolvGg = 1;
                            Object l844Z = djjszfd.l844Z(fileInputStream3);
                            if (l844Z != chvqd) {
                                fileInputStream2 = fileInputStream3;
                                obj = l844Z;
                            }
                        } catch (Throwable th3) {
                            r1 = bWP59mVuu;
                            fileInputStream2 = fileInputStream3;
                            th2 = th3;
                            throw th;
                        }
                    } catch (FileNotFoundException unused) {
                        File file = bWP59mVuu.f6rOkeW;
                        djjszFd djjszfd2 = bWP59mVuu.whjgU;
                        if (!file.exists()) {
                            return djjszfd2.f6rOkeW();
                        }
                        FileInputStream fileInputStream4 = new FileInputStream(bWP59mVuu.f6rOkeW);
                        try {
                            lokSU.ADIKda = fileInputStream4;
                            lokSU.AAWjF6fH = null;
                            lokSU.yzolvGg = 2;
                            Object l844Z2 = djjszfd2.l844Z(fileInputStream4);
                            if (l844Z2 != chvqd) {
                                obj = l844Z2;
                                fileInputStream = fileInputStream4;
                                EffectDef_ts0.DeqBrqJkz(fileInputStream, null);
                                return obj;
                            }
                            return chvqd;
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = fileInputStream4;
                            throw th;
                        }
                    }
                    return chvqd;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileInputStream = (Closeable) lokSU.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        EffectDef_ts0.DeqBrqJkz(fileInputStream, null);
                        return obj;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream2 = lokSU.AAWjF6fH;
                r1 = (BWP59mVuu) lokSU.ADIKda;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th;
                    } finally {
                    }
                }
                EffectDef_ts0.DeqBrqJkz(fileInputStream2, null);
                return obj;
            }
        }
        lokSU = new LokSU(bWP59mVuu, zoQjxgQI);
        Object obj2 = lokSU.QVd7WzeM;
        r1 = lokSU.yzolvGg;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (r1 != 0) {
        }
        EffectDef_ts0.DeqBrqJkz(fileInputStream2, null);
        return obj2;
    }

    @Override // defpackage.jxv3lNbbN
    public final void close() {
        this.ezDzCv6.set(true);
    }
}
