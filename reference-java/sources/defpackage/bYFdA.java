package defpackage;

import java.Ads_io.FileOutputStream;

/* loaded from: classes.dex */
public final class bYFdA extends BWP59mVuu {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Object obj, ZoQjxgQI zoQjxgQI) {
        JakHBsr jakHBsr;
        int i;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (zoQjxgQI instanceof JakHBsr) {
            jakHBsr = (JakHBsr) zoQjxgQI;
            int i2 = jakHBsr.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jakHBsr.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj2 = jakHBsr.QVd7WzeM;
                i = jakHBsr.yzolvGg;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    if (this.ezDzCv6.get()) {
                        Analytics_xd5R7wH.UgSSdblux("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.f6rOkeW);
                    try {
                        djjszFd djjszfd = this.whjgU;
                        thljBJY thljbjy = new thljBJY(fileOutputStream3);
                        jakHBsr.ADIKda = fileOutputStream3;
                        jakHBsr.AAWjF6fH = fileOutputStream3;
                        jakHBsr.yzolvGg = 1;
                        djjszfd.whjgU(obj, thljbjy);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (rHta768t == chvqd) {
                            return chvqd;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = jakHBsr.AAWjF6fH;
                    fileOutputStream = jakHBsr.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            EffectDef_ts0.DeqBrqJkz(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                EffectDef_ts0.DeqBrqJkz(fileOutputStream, null);
                return rHta768t;
            }
        }
        jakHBsr = new JakHBsr(this, zoQjxgQI);
        Object obj22 = jakHBsr.QVd7WzeM;
        i = jakHBsr.yzolvGg;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        EffectDef_ts0.DeqBrqJkz(fileOutputStream, null);
        return rHta768t2;
    }
}
