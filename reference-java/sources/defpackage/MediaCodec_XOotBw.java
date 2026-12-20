package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaCodec;
import android.os.SystemClock;
import com.alluka.keyflawx.export.ExportCacheManager;
import com.alluka.keyflawx.export.PreExportAudioHelper;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class MediaCodec_XOotBw {
    public static final MediaCodec_XOotBw f6rOkeW = new MediaCodec_XOotBw();

    public static DataModel_yluye ezDzCv6(xIoW1C xiow1c, GrZwg grZwg) {
        int round;
        xiow1c.getClass();
        grZwg.getClass();
        float f6rOkeW2 = xiow1c.f6rOkeW();
        int i = grZwg.AAWjF6fH;
        if (f6rOkeW2 >= 1.0f) {
            i = Math.round(i * f6rOkeW2);
            round = i;
        } else {
            round = Math.round(i / f6rOkeW2);
        }
        if (i % 2 != 0) {
            i++;
        }
        if (round % 2 != 0) {
            round++;
        }
        return new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(round));
    }

    public static w92sRi2E8 l844Z(wNMyfhe2 wnmyfhe2) {
        HashSet hashSet = jsGAsd.f6rOkeW;
        int i = wnmyfhe2.ADIKda;
        try {
            HashSet hashSet2 = jsGAsd.ezDzCv6;
            synchronized (hashSet2) {
                if (hashSet2.add(Integer.valueOf(i))) {
                    p2R7XI f6rOkeW2 = p2R7XI.f6rOkeW();
                    String valueOf = String.valueOf(i);
                    valueOf.getClass();
                    f6rOkeW2.whjgU(new GWv0u(valueOf, 3));
                }
            }
        } catch (Throwable unused) {
        }
        bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
        return ((Boolean) nz7Qygf.f6rOkeW.getValue()).booleanValue() ? w92sRi2E8.AAWjF6fH : w92sRi2E8.ADIKda;
    }

    public static fHeMXd0 whjgU(Exception exc) {
        boolean Ads_z = exc instanceof aE66pd;
        fHeMXd0 fhemxd0 = fHeMXd0.K9OlLG;
        if (Ads_z) {
            return fhemxd0;
        }
        if (exc instanceof j1bB5) {
            return fHeMXd0.ADIKda;
        }
        if (exc instanceof UbWvtI5) {
            return fHeMXd0.AAWjF6fH;
        }
        if (exc instanceof MediaCodec.CodecException) {
            return fhemxd0;
        }
        String message = exc.getMessage();
        fHeMXd0 fhemxd02 = fHeMXd0.wZgCypW;
        if (message != null && FrFCZD.UhKhm3qDn(message, "ENOSPC", true)) {
            return fhemxd02;
        }
        String message2 = exc.getMessage();
        return (message2 == null || !FrFCZD.UhKhm3qDn(message2, "No space left", true)) ? fHeMXd0.rj2oTU : fhemxd02;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ADIKda(Context context, HObstNi hObstNi, ZoQjxgQI zoQjxgQI) {
        uv6brndR uv6brndr;
        int i;
        boolean booleanValue;
        if (zoQjxgQI instanceof uv6brndR) {
            uv6brndr = (uv6brndR) zoQjxgQI;
            int i2 = uv6brndr.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uv6brndr.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = uv6brndr.AAWjF6fH;
                i = uv6brndr.ETXmI;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    tfBHJ tfbhj = new tfBHJ(context, skjdi, 5);
                    uv6brndr.ADIKda = hObstNi;
                    uv6brndr.ETXmI = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, tfbhj, uv6brndr);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hObstNi = uv6brndr.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                booleanValue = ((Boolean) obj).booleanValue();
                w92sRi2E8 w92sri2e8 = w92sRi2E8.ADIKda;
                if (!booleanValue) {
                    n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
                    return n5w0Vs4q.ezDzCv6(hObstNi) ? new lyDuvIv(hObstNi) : new GlRI1DOhN(w92sri2e8);
                }
                bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                nz7Qygf.l844Z();
                n5w0Vs4q n5w0vs4q2 = n5w0Vs4q.f6rOkeW;
                hObstNi.getClass();
                n5w0vs4q2.f6rOkeW(hObstNi);
                return new GlRI1DOhN(w92sri2e8);
            }
        }
        uv6brndr = new uv6brndR(this, zoQjxgQI);
        Object obj2 = uv6brndr.AAWjF6fH;
        i = uv6brndr.ETXmI;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        booleanValue = ((Boolean) obj2).booleanValue();
        w92sRi2E8 w92sri2e82 = w92sRi2E8.ADIKda;
        if (!booleanValue) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HFMOOd6dn(Context context, String str, String str2, xIoW1C xiow1c, long j, long j2, int i, GrZwg grZwg, RqU3d4l rqU3d4l, ZoQjxgQI zoQjxgQI) {
        z6Ts8kJX z6ts8kjx;
        int i2;
        boolean Ads_z;
        int i3;
        Timeline_CIEeezFy cIEeezFy;
        int i4;
        int i5;
        DataModel_EyVXRY eyVXRY;
        ypHWXh yphwxh;
        File file;
        ExecutorService executorService;
        ypHWXh yphwxh2;
        DataModel_EyVXRY eyVXRY2;
        long j3;
        boolean z2;
        int i6;
        Timeline_CIEeezFy cIEeezFy2;
        String str3;
        int i7;
        ExecutorService executorService2;
        int Ads_i8;
        int UI_i9;
        DataModel_yluye yluyeVar;
        GQLkfXa gQLkfXa;
        GQLkfXa gQLkfXa2;
        GQLkfXa gQLkfXa3;
        GQLkfXa gQLkfXa4;
        try {
            if (zoQjxgQI instanceof z6Ts8kJX) {
                z6ts8kjx = (z6Ts8kJX) zoQjxgQI;
                int i10 = z6ts8kjx.v1apS;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    z6ts8kjx.v1apS = i10 - Integer.MIN_VALUE;
                    Object obj = z6ts8kjx.rGxYDgGQl;
                    i2 = z6ts8kjx.v1apS;
                    if (i2 != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Timeline_CIEeezFy v1apS = EffectDef_kg2B870dM.v1apS(context, str, str2);
                        if (v1apS == null) {
                            return new Mz7uTrIs(fHeMXd0.ETXmI);
                        }
                        List list = v1apS.f6rOkeW;
                        if (list.isEmpty()) {
                            return new Mz7uTrIs(fHeMXd0.QVd7WzeM);
                        }
                        bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                        zB4Pml1Uz f6rOkeW2 = nz7Qygf.f6rOkeW();
                        Long l = new Long(pE6DD.f6rOkeW(null, list));
                        if (list.isEmpty()) {
                            l = null;
                        }
                        long longValue = l != null ? l.longValue() : 5000L;
                        if (longValue <= 0) {
                            return new Mz7uTrIs(fHeMXd0.yzolvGg);
                        }
                        long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j2, EffectDef_p54LN8d.BeCsUfuE(j, 0L, longValue), longValue);
                        long j4 = i;
                        int round = (int) Math.round((r17 * j4) / 1000.0d);
                        int round2 = ((int) Math.round((BeCsUfuE * j4) / 1000.0d)) - round;
                        if (round2 < 1) {
                            round2 = 1;
                        }
                        DataModel_yluye ezDzCv6 = ezDzCv6(xiow1c, grZwg);
                        int intValue = ((Number) ezDzCv6.ADIKda).intValue();
                        int intValue2 = ((Number) ezDzCv6.AAWjF6fH).intValue();
                        try {
                            Object systemService = context.getSystemService("activity");
                            systemService.getClass();
                            Ads_z = ((ActivityManager) systemService).isLowRamDevice();
                        } catch (Exception unused) {
                            Ads_z = false;
                        }
                        if (Ads_z) {
                            xTCUf4aI xtcuf4ai = MediaCodec_PuumZWNyP.f6rOkeW;
                            int min = Math.min(intValue, intValue2);
                            if (min <= 720) {
                                yluyeVar = new DataModel_yluye(Integer.valueOf(intValue), Integer.valueOf(intValue2));
                                i3 = round2;
                                cIEeezFy = v1apS;
                            } else {
                                double d = 720.0d / min;
                                i3 = round2;
                                int round3 = (((int) Math.round(intValue * d)) / 2) * 2;
                                if (round3 < 2) {
                                    round3 = 2;
                                }
                                Integer valueOf = Integer.valueOf(round3);
                                cIEeezFy = v1apS;
                                int round4 = (((int) Math.round(intValue2 * d)) / 2) * 2;
                                yluyeVar = new DataModel_yluye(valueOf, Integer.valueOf(round4 >= 2 ? round4 : 2));
                            }
                            i5 = ((Number) yluyeVar.ADIKda).intValue();
                            i4 = ((Number) yluyeVar.AAWjF6fH).intValue();
                        } else {
                            i3 = round2;
                            cIEeezFy = v1apS;
                            i4 = intValue2;
                            i5 = intValue;
                        }
                        int i11 = (int) (i5 * i4 * j4 * 0.1d);
                        if (i11 < 2000000) {
                            i11 = 2000000;
                        }
                        MqzS0vao f6rOkeW3 = MediaCodec_PuumZWNyP.f6rOkeW(i5, i4, i, i11, null);
                        int i12 = f6rOkeW3.f6rOkeW;
                        int i13 = f6rOkeW3.whjgU;
                        int i14 = f6rOkeW3.UgSSdblux;
                        int i15 = f6rOkeW3.HFMOOd6dn;
                        int i16 = (i12 == intValue && i13 == intValue2) ? 0 : 1;
                        int i17 = i3;
                        QMBjA qMBjA = new QMBjA(f6rOkeW2, i17, null, 12);
                        long j5 = i17 / (i14 < 1 ? 1 : i14);
                        if (j5 < 1) {
                            j5 = 1;
                        }
                        if (context.getCacheDir().getUsableSpace() < ((i15 / 8) * j5 * 2) + 67108864) {
                            return new Mz7uTrIs(fHeMXd0.wZgCypW);
                        }
                        Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
                        compile.getClass();
                        str2.getClass();
                        String replaceAll = compile.matcher(str2).replaceAll("_");
                        replaceAll.getClass();
                        String str4 = "KeyflowPreview_" + replaceAll + "_" + System.currentTimeMillis() + ".mp4";
                        File cacheDir = context.getCacheDir();
                        File file2 = new File(cacheDir, str4);
                        PreExportAudioHelper.cleanupOldPreExports(cacheDir, file2);
                        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                        newSingleThreadExecutor.getClass();
                        ypHWXh yphwxh3 = new ypHWXh(newSingleThreadExecutor);
                        DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                        Ugh3Qh5.f6rOkeW();
                        int i18 = i16;
                        try {
                            Timeline_CIEeezFy cIEeezFy3 = cIEeezFy;
                            yphwxh = yphwxh3;
                            try {
                                MR8tVFy mR8tVFy = new MR8tVFy(eyVXRY3, context, i12, i13, xiow1c, f6rOkeW3, cIEeezFy3, longValue, i14, i15, file2, qMBjA, rqU3d4l, round, i17, null);
                                eyVXRY = eyVXRY3;
                                j3 = longValue;
                                file = file2;
                                try {
                                    z6ts8kjx.ADIKda = cIEeezFy3;
                                    z6ts8kjx.AAWjF6fH = str4;
                                    z6ts8kjx.QVd7WzeM = file;
                                    z6ts8kjx.ETXmI = newSingleThreadExecutor;
                                    z6ts8kjx.yzolvGg = yphwxh;
                                    z6ts8kjx.LyrUgTu = eyVXRY;
                                    z6ts8kjx.wZgCypW = j3;
                                    z6ts8kjx.K9OlLG = i12;
                                    z6ts8kjx.VqSO4Lt = i13;
                                    z6ts8kjx.qLct9R1Ik = i14;
                                    z6ts8kjx.rj2oTU = i18;
                                    z2 = true;
                                    z6ts8kjx.v1apS = 1;
                                    Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(yphwxh, mR8tVFy, z6ts8kjx);
                                    cHVQD chvqd = cHVQD.ADIKda;
                                    if (K54fJgGL == chvqd) {
                                        return chvqd;
                                    }
                                    i6 = i12;
                                    cIEeezFy2 = cIEeezFy3;
                                    str3 = str4;
                                    i7 = i18;
                                    executorService2 = newSingleThreadExecutor;
                                    Ads_i8 = i14;
                                    eyVXRY2 = eyVXRY;
                                    UI_i9 = i13;
                                    yphwxh2 = yphwxh;
                                } catch (OutOfMemoryError unused2) {
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY2 = eyVXRY;
                                    file.delete();
                                    Mz7uTrIs mz7uTrIs = new Mz7uTrIs(fHeMXd0.LyrUgTu);
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                                    if (gQLkfXa3 != null) {
                                    }
                                    yphwxh2.close();
                                    executorService.shutdown();
                                    return mz7uTrIs;
                                } catch (CancellationException e) {
                                    e = e;
                                    file.delete();
                                    throw e;
                                } catch (wNMyfhe2 e2) {
                                    e = e2;
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY2 = eyVXRY;
                                    file.delete();
                                    OUURb oUURb = new OUURb(e.AAWjF6fH, l844Z(e));
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa2 = (GQLkfXa) eyVXRY2.ADIKda;
                                    if (gQLkfXa2 != null) {
                                    }
                                    yphwxh2.close();
                                    executorService.shutdown();
                                    return oUURb;
                                } catch (Exception e3) {
                                    e = e3;
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY2 = eyVXRY;
                                    file.delete();
                                    Mz7uTrIs mz7uTrIs2 = new Mz7uTrIs(whjgU(e), e.getMessage());
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa = (GQLkfXa) eyVXRY2.ADIKda;
                                    if (gQLkfXa != null) {
                                    }
                                    yphwxh2.close();
                                    executorService.shutdown();
                                    return mz7uTrIs2;
                                } catch (Throwable th) {
                                    th = th;
                                    ypHWXh yphwxh4 = yphwxh;
                                    DataModel_EyVXRY eyVXRY4 = eyVXRY;
                                    Ugh3Qh5.whjgU();
                                    GQLkfXa gQLkfXa5 = (GQLkfXa) eyVXRY4.ADIKda;
                                    if (gQLkfXa5 != null) {
                                        gQLkfXa5.close();
                                    }
                                    yphwxh4.close();
                                    newSingleThreadExecutor.shutdown();
                                    throw th;
                                }
                            } catch (OutOfMemoryError unused3) {
                                eyVXRY = eyVXRY3;
                                file = file2;
                            } catch (CancellationException e4) {
                                e = e4;
                                eyVXRY = eyVXRY3;
                                file = file2;
                            } catch (wNMyfhe2 e5) {
                                e = e5;
                                eyVXRY = eyVXRY3;
                                file = file2;
                            } catch (Exception PoseTrack_e6) {
                                e = PoseTrack_e6;
                                eyVXRY = eyVXRY3;
                                file = file2;
                            } catch (Throwable th2) {
                                th = th2;
                                eyVXRY = eyVXRY3;
                            }
                        } catch (OutOfMemoryError unused4) {
                            file = file2;
                            eyVXRY = eyVXRY3;
                            yphwxh = yphwxh3;
                        } catch (CancellationException e7) {
                            e = e7;
                            file = file2;
                            eyVXRY = eyVXRY3;
                            yphwxh = yphwxh3;
                        } catch (wNMyfhe2 e8) {
                            e = e8;
                            file = file2;
                            eyVXRY = eyVXRY3;
                            yphwxh = yphwxh3;
                        } catch (Exception e9) {
                            e = e9;
                            file = file2;
                            eyVXRY = eyVXRY3;
                            yphwxh = yphwxh3;
                        } catch (Throwable th3) {
                            th = th3;
                            eyVXRY = eyVXRY3;
                            yphwxh = yphwxh3;
                        }
                    } else {
                        if (i2 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i7 = z6ts8kjx.rj2oTU;
                        Ads_i8 = z6ts8kjx.qLct9R1Ik;
                        UI_i9 = z6ts8kjx.VqSO4Lt;
                        i6 = z6ts8kjx.K9OlLG;
                        j3 = z6ts8kjx.wZgCypW;
                        eyVXRY2 = z6ts8kjx.LyrUgTu;
                        yphwxh2 = z6ts8kjx.yzolvGg;
                        executorService = z6ts8kjx.ETXmI;
                        file = z6ts8kjx.QVd7WzeM;
                        str3 = z6ts8kjx.AAWjF6fH;
                        cIEeezFy2 = z6ts8kjx.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            executorService2 = executorService;
                            z2 = true;
                        } catch (OutOfMemoryError unused5) {
                            file.delete();
                            Mz7uTrIs mz7uTrIs3 = new Mz7uTrIs(fHeMXd0.LyrUgTu);
                            Ugh3Qh5.whjgU();
                            gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                            if (gQLkfXa3 != null) {
                                gQLkfXa3.close();
                            }
                            yphwxh2.close();
                            executorService.shutdown();
                            return mz7uTrIs3;
                        } catch (CancellationException e10) {
                            e = e10;
                            file.delete();
                            throw e;
                        } catch (wNMyfhe2 UI_e11) {
                            e = UI_e11;
                            file.delete();
                            OUURb oUURb2 = new OUURb(e.AAWjF6fH, l844Z(e));
                            Ugh3Qh5.whjgU();
                            gQLkfXa2 = (GQLkfXa) eyVXRY2.ADIKda;
                            if (gQLkfXa2 != null) {
                                gQLkfXa2.close();
                            }
                            yphwxh2.close();
                            executorService.shutdown();
                            return oUURb2;
                        } catch (Exception e12) {
                            e = e12;
                            file.delete();
                            Mz7uTrIs mz7uTrIs22 = new Mz7uTrIs(whjgU(e), e.getMessage());
                            Ugh3Qh5.whjgU();
                            gQLkfXa = (GQLkfXa) eyVXRY2.ADIKda;
                            if (gQLkfXa != null) {
                                gQLkfXa.close();
                            }
                            yphwxh2.close();
                            executorService.shutdown();
                            return mz7uTrIs22;
                        }
                    }
                    Ugh3Qh5.whjgU();
                    gQLkfXa4 = (GQLkfXa) eyVXRY2.ADIKda;
                    if (gQLkfXa4 != null) {
                        gQLkfXa4.close();
                    }
                    yphwxh2.close();
                    executorService2.shutdown();
                    String absolutePath = file.getAbsolutePath();
                    absolutePath.getClass();
                    if (i7 == 0) {
                        z2 = false;
                    }
                    return new GUZr0BlB(new OtmiHZcyb(i6, UI_i9, Ads_i8, absolutePath, str3, z2, PreExportAudioHelper.resolveAudioDropped(absolutePath, cIEeezFy2, j3), false));
                }
            }
            if (i2 != 0) {
            }
            Ugh3Qh5.whjgU();
            gQLkfXa4 = (GQLkfXa) eyVXRY2.ADIKda;
            if (gQLkfXa4 != null) {
            }
            yphwxh2.close();
            executorService2.shutdown();
            String absolutePath2 = file.getAbsolutePath();
            absolutePath2.getClass();
            if (i7 == 0) {
            }
            return new GUZr0BlB(new OtmiHZcyb(i6, UI_i9, Ads_i8, absolutePath2, str3, z2, PreExportAudioHelper.resolveAudioDropped(absolutePath2, cIEeezFy2, j3), false));
        } catch (Throwable th4) {
            th = th4;
        }
        z6ts8kjx = new z6Ts8kJX(this, zoQjxgQI);
        Object obj2 = z6ts8kjx.rGxYDgGQl;
        i2 = z6ts8kjx.v1apS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0460, code lost:
    
        if (r0 != null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0462, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0465, code lost:
    
        UI_r6.close();
        r7.shutdown();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x046b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x04a3, code lost:
    
        if (r0 != null) goto L147;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0199  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r47v0, types: [MediaCodec_XOotBw] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.Ads_io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object UgSSdblux(Context context, String str, String str2, xIoW1C xiow1c, GrZwg grZwg, int i, oV6mVb ov6mvb, vQg7V vqg7v, ZoQjxgQI zoQjxgQI) {
        TzFy9S tzFy9S;
        long j;
        HObstNi hObstNi;
        Timeline_CIEeezFy v1apS;
        zB4Pml1Uz f6rOkeW2;
        xIoW1C xiow1c2;
        GrZwg grZwg2;
        oV6mVb ov6mvb2;
        vQg7V vqg7v2;
        Context context2;
        long j2;
        int i2;
        String str3;
        String str4;
        long j3;
        List list;
        HObstNi hObstNi2;
        List list2;
        long longValue;
        int i3;
        boolean Ads_z;
        int i4;
        QMBjA qMBjA;
        long j4;
        ypHWXh yphwxh;
        File file;
        File file2;
        ExecutorService executorService;
        ypHWXh yphwxh2;
        DataModel_EyVXRY eyVXRY;
        int i5;
        int i6;
        DataModel_TXEfk3 tXEfk3;
        boolean z2;
        String str5;
        HObstNi hObstNi3;
        DataModel_EyVXRY eyVXRY2;
        Context context3;
        int i7;
        int Ads_i8;
        String str6;
        DataModel_TXEfk3 tXEfk32;
        long j5;
        Object oUURb;
        GQLkfXa gQLkfXa;
        GQLkfXa gQLkfXa2;
        GQLkfXa gQLkfXa3;
        int UI_i9;
        File file3;
        Double d;
        int i10;
        if (!(zoQjxgQI instanceof TzFy9S) || (UI_r6 = (i10 = (tzFy9S = (TzFy9S) zoQjxgQI).Nz1TwXGk) & Integer.MIN_VALUE) == 0) {
            tzFy9S = new TzFy9S(this, zoQjxgQI);
        } else {
            tzFy9S.Nz1TwXGk = i10 - Integer.MIN_VALUE;
        }
        Object obj = tzFy9S.lfEweIeJ;
        int i11 = tzFy9S.Nz1TwXGk;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            if (i11 == 0) {
                j = 0;
                hObstNi = null;
                UI_s6jImW7A.rGxYDgGQl(obj);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                v1apS = EffectDef_kg2B870dM.v1apS(context, str, str2);
                if (v1apS == null) {
                    return new Mz7uTrIs(fHeMXd0.ETXmI);
                }
                if (v1apS.f6rOkeW.isEmpty()) {
                    return new Mz7uTrIs(fHeMXd0.QVd7WzeM);
                }
                bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                f6rOkeW2 = nz7Qygf.f6rOkeW();
                ArrayList arrayList = Timeline_lw0.bZnQgG(v1apS).f6rOkeW;
                if (arrayList.isEmpty()) {
                    xiow1c2 = xiow1c;
                    grZwg2 = grZwg;
                    ov6mvb2 = ov6mvb;
                    vqg7v2 = vqg7v;
                    context2 = context;
                    j2 = elapsedRealtime;
                    i2 = i;
                    str3 = str2;
                    str4 = str;
                    hObstNi2 = hObstNi;
                    v1apS.getClass();
                    list2 = v1apS.f6rOkeW;
                    Long valueOf = Long.valueOf(pE6DD.f6rOkeW(hObstNi, list2));
                    if (list2.isEmpty()) {
                        valueOf = null;
                    }
                    long j6 = j2;
                    longValue = valueOf != null ? valueOf.longValue() : 5000L;
                    if (longValue <= j) {
                        return new Mz7uTrIs(fHeMXd0.yzolvGg);
                    }
                    ExportCacheManager.beginExportLookup(context2, str4, str3, v1apS);
                    OtmiHZcyb lookupCachedResult = ExportCacheManager.lookupCachedResult(xiow1c2, grZwg2, i2, ov6mvb2);
                    if (lookupCachedResult != null) {
                        return new GUZr0BlB(lookupCachedResult);
                    }
                    Y09XYd5v j8bBm6Bc = ModelVideoImportPipeline.j8bBm6Bc(context2, xiow1c2, grZwg2, i2, ov6mvb2);
                    JFQRMx jFQRMx = j8bBm6Bc.ul9uLJUM;
                    MqzS0vao mqzS0vao = j8bBm6Bc.ezDzCv6;
                    Context context4 = context2;
                    int i12 = mqzS0vao.f6rOkeW;
                    int i13 = mqzS0vao.whjgU;
                    int i14 = mqzS0vao.UgSSdblux;
                    xIoW1C xiow1c3 = xiow1c2;
                    int i15 = mqzS0vao.HFMOOd6dn;
                    boolean z3 = j8bBm6Bc.f6rOkeW(null).UgSSdblux;
                    String str7 = ov6mvb2.f6rOkeW.ADIKda;
                    Objects.toString(mqzS0vao.AAWjF6fH);
                    double d2 = longValue;
                    double d3 = d2 / 1000.0d;
                    double d4 = i14;
                    int max = Math.max(1, (int) Math.ceil(d3 * d4));
                    QMBjA qMBjA2 = new QMBjA(f6rOkeW2, max, hObstNi2, 4);
                    int max2 = Math.max(i15, mqzS0vao.ADIKda);
                    int i16 = mqzS0vao.QVd7WzeM;
                    if (max2 <= 0 || longValue <= j || i14 <= 0 || i16 <= 0) {
                        i3 = i15;
                        Ads_z = z3;
                        i4 = max;
                        qMBjA = qMBjA2;
                        j4 = Long.MAX_VALUE;
                    } else {
                        i4 = max;
                        qMBjA = qMBjA2;
                        double d5 = d4 / i16;
                        i3 = i15;
                        Ads_z = z3;
                        j4 = (long) Math.ceil((Math.ceil(((max2 * d2) / 8000.0d) * Math.max(1.0d, d5)) * 2.0d) + 6.7108864E7d);
                    }
                    if (context4.getCacheDir().getUsableSpace() < j4) {
                        return new Mz7uTrIs(fHeMXd0.wZgCypW);
                    }
                    Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
                    compile.getClass();
                    str3.getClass();
                    String replaceAll = compile.matcher(str3).replaceAll("_");
                    replaceAll.getClass();
                    String str8 = "Keyflow_" + replaceAll + "_" + System.currentTimeMillis() + ".mp4";
                    File cacheDir = context4.getCacheDir();
                    File file4 = new File(cacheDir, str8);
                    ExportCacheManager.attachSessionFile(cacheDir, file4);
                    float f = Timeline_vOY1MgJ.wG8XtF(v1apS, longValue) ? 0.1f : TimelineKeyframeEngine.ezDzCv6;
                    sG9PT sg9pt = new sG9PT(f, 0, vqg7v2);
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    newSingleThreadExecutor.getClass();
                    yphwxh = new ypHWXh(newSingleThreadExecutor);
                    DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                    DataModel_TXEfk3 tXEfk33 = new DataModel_TXEfk3();
                    DataModel_TXEfk3 tXEfk34 = new DataModel_TXEfk3();
                    Ugh3Qh5.f6rOkeW();
                    try {
                        try {
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            bkAoTYPI bkaotypi = new bkAoTYPI(eyVXRY3, context4, i12, i13, xiow1c3, mqzS0vao, v1apS, longValue, i14, i3, file4, qMBjA, sg9pt, jFQRMx, tXEfk34, i4, str8, tXEfk33, vqg7v2, f, null);
                            boolean Ads_z4 = Ads_z;
                            i5 = i14;
                            file = file4;
                            i6 = i4;
                            tXEfk3 = tXEfk33;
                            try {
                                tzFy9S.ADIKda = context4;
                                tzFy9S.AAWjF6fH = str4;
                                tzFy9S.QVd7WzeM = null;
                                tzFy9S.ETXmI = null;
                                tzFy9S.yzolvGg = null;
                                tzFy9S.LyrUgTu = null;
                                tzFy9S.wZgCypW = null;
                                tzFy9S.K9OlLG = null;
                                tzFy9S.VqSO4Lt = null;
                                tzFy9S.qLct9R1Ik = hObstNi2;
                                tzFy9S.rj2oTU = str8;
                                tzFy9S.rGxYDgGQl = file;
                                tzFy9S.O6GpiiET = newSingleThreadExecutor;
                                tzFy9S.v1apS = yphwxh;
                                tzFy9S.LjzdkTaiR = eyVXRY3;
                                tzFy9S.kYyJL6z = tXEfk3;
                                tzFy9S.u7AVZt5 = tXEfk34;
                                tzFy9S.nccOKIk2y = i2;
                                eyVXRY3 = eyVXRY3;
                                String str9 = str4;
                                try {
                                    tzFy9S.JDp16 = j6;
                                    tzFy9S.efpUr = i12;
                                    tzFy9S.wG8XtF = i13;
                                    tzFy9S.YjE2wtb2 = i5;
                                    tzFy9S.rDKpR1 = Ads_z4;
                                    tzFy9S.wDcZsq = i6;
                                    HObstNi hObstNi4 = hObstNi2;
                                    tzFy9S.Nz1TwXGk = 2;
                                    if (EffectDef_kpF3wsvz.K54fJgGL(yphwxh, bkaotypi, tzFy9S) == chvqd) {
                                        return chvqd;
                                    }
                                    z2 = Ads_z4;
                                    str5 = str9;
                                    hObstNi3 = hObstNi4;
                                    eyVXRY2 = eyVXRY3;
                                    context3 = context4;
                                    i7 = i13;
                                    Ads_i8 = i12;
                                    str6 = str8;
                                    executorService = newSingleThreadExecutor;
                                    tXEfk32 = tXEfk34;
                                    j5 = j6;
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                                    if (gQLkfXa3 != null) {
                                    }
                                    yphwxh.close();
                                    executorService.shutdown();
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - j5;
                                    context3.getClass();
                                    str5.getClass();
                                    if (Ads_i8 > 0) {
                                    }
                                    UI_i9 = i5;
                                    file3 = file;
                                    d = null;
                                    if (d != null) {
                                    }
                                    if (hObstNi3 != null) {
                                    }
                                    String absolutePath = file3.getAbsolutePath();
                                    absolutePath.getClass();
                                    boolean z5 = tXEfk3.ADIKda;
                                    return new GUZr0BlB(ExportCacheManager.storeExportResult(new OtmiHZcyb(Ads_i8, i7, UI_i9, absolutePath, str6, z2, z5, tXEfk32.ADIKda), str6, Ads_i8, i7, UI_i9, z2, z5));
                                } catch (OutOfMemoryError unused) {
                                    file2 = file;
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY = eyVXRY3;
                                    file2.delete();
                                    Mz7uTrIs mz7uTrIs = new Mz7uTrIs(fHeMXd0.LyrUgTu);
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa2 = (GQLkfXa) eyVXRY.ADIKda;
                                    if (gQLkfXa2 != null) {
                                    }
                                    yphwxh2.close();
                                    executorService.shutdown();
                                    return mz7uTrIs;
                                } catch (CancellationException e) {
                                    e = e;
                                    file2 = file;
                                    file2.delete();
                                    throw e;
                                } catch (wNMyfhe2 e2) {
                                    e = e2;
                                    file2 = file;
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY = eyVXRY3;
                                    file2.delete();
                                    oUURb = new OUURb(e.AAWjF6fH, l844Z(e));
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa = (GQLkfXa) eyVXRY.ADIKda;
                                } catch (Exception e3) {
                                    e = e3;
                                    file2 = file;
                                    executorService = newSingleThreadExecutor;
                                    yphwxh2 = yphwxh;
                                    eyVXRY = eyVXRY3;
                                    file2.delete();
                                    oUURb = new Mz7uTrIs(whjgU(e), e.getMessage());
                                    Ugh3Qh5.whjgU();
                                    gQLkfXa = (GQLkfXa) eyVXRY.ADIKda;
                                }
                            } catch (CancellationException e4) {
                                e = e4;
                                eyVXRY3 = eyVXRY3;
                            } catch (wNMyfhe2 e5) {
                                e = e5;
                                eyVXRY3 = eyVXRY3;
                            } catch (Exception PoseTrack_e6) {
                                e = PoseTrack_e6;
                                eyVXRY3 = eyVXRY3;
                            } catch (OutOfMemoryError unused2) {
                                eyVXRY3 = eyVXRY3;
                            } catch (Throwable th2) {
                                th = th2;
                                eyVXRY3 = eyVXRY3;
                                ?? UI_r6 = yphwxh;
                                DataModel_EyVXRY eyVXRY4 = eyVXRY3;
                                Ugh3Qh5.whjgU();
                                GQLkfXa gQLkfXa4 = (GQLkfXa) eyVXRY4.ADIKda;
                                if (gQLkfXa4 != null) {
                                    gQLkfXa4.close();
                                }
                                UI_r6.close();
                                newSingleThreadExecutor.shutdown();
                                throw th;
                            }
                        } catch (CancellationException e7) {
                            e = e7;
                            file = file4;
                        } catch (Exception e8) {
                            e = e8;
                            file = file4;
                        } catch (OutOfMemoryError unused3) {
                            file = file4;
                        } catch (wNMyfhe2 e9) {
                            e = e9;
                            file = file4;
                        }
                    } catch (CancellationException e10) {
                        e = e10;
                        file = file4;
                    } catch (Exception UI_e11) {
                        e = UI_e11;
                        file = file4;
                    } catch (OutOfMemoryError unused4) {
                        file = file4;
                    } catch (wNMyfhe2 e12) {
                        e = e12;
                        file = file4;
                    }
                } else {
                    tzFy9S.ADIKda = context;
                    tzFy9S.AAWjF6fH = str;
                    tzFy9S.QVd7WzeM = str2;
                    xiow1c2 = xiow1c;
                    tzFy9S.ETXmI = xiow1c2;
                    grZwg2 = grZwg;
                    tzFy9S.yzolvGg = grZwg2;
                    ov6mvb2 = ov6mvb;
                    tzFy9S.LyrUgTu = ov6mvb2;
                    vqg7v2 = vqg7v;
                    tzFy9S.wZgCypW = vqg7v2;
                    tzFy9S.K9OlLG = v1apS;
                    tzFy9S.VqSO4Lt = f6rOkeW2;
                    tzFy9S.qLct9R1Ik = arrayList;
                    tzFy9S.nccOKIk2y = i;
                    tzFy9S.JDp16 = elapsedRealtime;
                    tzFy9S.Nz1TwXGk = 1;
                    obj = ul9uLJUM(context, tzFy9S);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                    context2 = context;
                    j3 = elapsedRealtime;
                    i2 = i;
                    str3 = str2;
                    str4 = str;
                    list = arrayList;
                }
            } else if (i11 == 1) {
                j = 0;
                hObstNi = null;
                j3 = tzFy9S.JDp16;
                i2 = tzFy9S.nccOKIk2y;
                list = (List) tzFy9S.qLct9R1Ik;
                f6rOkeW2 = tzFy9S.VqSO4Lt;
                v1apS = tzFy9S.K9OlLG;
                vQg7V vqg7v3 = tzFy9S.wZgCypW;
                oV6mVb ov6mvb3 = tzFy9S.LyrUgTu;
                GrZwg grZwg3 = tzFy9S.yzolvGg;
                xIoW1C xiow1c4 = tzFy9S.ETXmI;
                str3 = tzFy9S.QVd7WzeM;
                str4 = tzFy9S.AAWjF6fH;
                context2 = tzFy9S.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                vqg7v2 = vqg7v3;
                xiow1c2 = xiow1c4;
                ov6mvb2 = ov6mvb3;
                grZwg2 = grZwg3;
            } else {
                if (i11 != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i17 = tzFy9S.wDcZsq;
                boolean z6 = tzFy9S.rDKpR1;
                int i18 = tzFy9S.YjE2wtb2;
                i7 = tzFy9S.wG8XtF;
                Ads_i8 = tzFy9S.efpUr;
                j5 = tzFy9S.JDp16;
                tXEfk32 = tzFy9S.u7AVZt5;
                tXEfk3 = tzFy9S.kYyJL6z;
                eyVXRY = tzFy9S.LjzdkTaiR;
                j = 0;
                yphwxh2 = tzFy9S.v1apS;
                executorService = tzFy9S.O6GpiiET;
                file2 = tzFy9S.rGxYDgGQl;
                str6 = tzFy9S.rj2oTU;
                HObstNi hObstNi5 = (HObstNi) tzFy9S.qLct9R1Ik;
                str5 = tzFy9S.AAWjF6fH;
                Context context5 = tzFy9S.ADIKda;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    context3 = context5;
                    eyVXRY2 = eyVXRY;
                    yphwxh = yphwxh2;
                    file = file2;
                    i5 = i18;
                    hObstNi3 = hObstNi5;
                    z2 = z6;
                    i6 = i17;
                    Ugh3Qh5.whjgU();
                    gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                    if (gQLkfXa3 != null) {
                        gQLkfXa3.close();
                    }
                    yphwxh.close();
                    executorService.shutdown();
                    long elapsedRealtime22 = SystemClock.elapsedRealtime() - j5;
                    context3.getClass();
                    str5.getClass();
                    if (Ads_i8 > 0 || i7 <= 0 || i6 <= 0) {
                        UI_i9 = i5;
                        file3 = file;
                        d = null;
                    } else {
                        UI_i9 = i5;
                        file3 = file;
                        d = Double.valueOf(i6 * i7 * Ads_i8);
                    }
                    if (d != null) {
                        double doubleValue = d.doubleValue();
                        if (elapsedRealtime22 > j) {
                            try {
                                context3.getSharedPreferences("keyflow_export_speed", 0).edit().putString(str5, "v1|" + doubleValue + "|" + elapsedRealtime22).apply();
                            } catch (Throwable unused5) {
                            }
                        }
                    }
                    if (hObstNi3 != null) {
                        n5w0Vs4q.f6rOkeW.f6rOkeW(hObstNi3);
                    }
                    String absolutePath2 = file3.getAbsolutePath();
                    absolutePath2.getClass();
                    boolean z52 = tXEfk3.ADIKda;
                    return new GUZr0BlB(ExportCacheManager.storeExportResult(new OtmiHZcyb(Ads_i8, i7, UI_i9, absolutePath2, str6, z2, z52, tXEfk32.ADIKda), str6, Ads_i8, i7, UI_i9, z2, z52));
                } catch (Exception e13) {
                    e = e13;
                    file2.delete();
                    oUURb = new Mz7uTrIs(whjgU(e), e.getMessage());
                    Ugh3Qh5.whjgU();
                    gQLkfXa = (GQLkfXa) eyVXRY.ADIKda;
                } catch (OutOfMemoryError unused6) {
                    file2.delete();
                    Mz7uTrIs mz7uTrIs2 = new Mz7uTrIs(fHeMXd0.LyrUgTu);
                    Ugh3Qh5.whjgU();
                    gQLkfXa2 = (GQLkfXa) eyVXRY.ADIKda;
                    if (gQLkfXa2 != null) {
                        gQLkfXa2.close();
                    }
                    yphwxh2.close();
                    executorService.shutdown();
                    return mz7uTrIs2;
                } catch (CancellationException e14) {
                    e = e14;
                    file2.delete();
                    throw e;
                } catch (wNMyfhe2 e15) {
                    e = e15;
                    file2.delete();
                    oUURb = new OUURb(e.AAWjF6fH, l844Z(e));
                    Ugh3Qh5.whjgU();
                    gQLkfXa = (GQLkfXa) eyVXRY.ADIKda;
                }
            }
            Nv5wZA nv5wZA = (Nv5wZA) obj;
            long j7 = j3;
            if (nv5wZA instanceof DgRr5w) {
                f6rOkeW2 = ((DgRr5w) nv5wZA).f6rOkeW;
                j2 = j7;
                hObstNi2 = hObstNi;
                v1apS.getClass();
                list2 = v1apS.f6rOkeW;
                Long valueOf2 = Long.valueOf(pE6DD.f6rOkeW(hObstNi, list2));
                if (list2.isEmpty()) {
                }
                long j62 = j2;
                longValue = valueOf2 != null ? valueOf2.longValue() : 5000L;
                if (longValue <= j) {
                }
            } else {
                if (!(nv5wZA instanceof lyDuvIv)) {
                    if (nv5wZA instanceof GlRI1DOhN) {
                        return new OUURb(list, ((GlRI1DOhN) nv5wZA).f6rOkeW);
                    }
                    Analytics_hLre3N.ADIKda();
                    return hObstNi;
                }
                hObstNi2 = ((lyDuvIv) nv5wZA).f6rOkeW;
                j2 = j7;
                v1apS.getClass();
                list2 = v1apS.f6rOkeW;
                Long valueOf22 = Long.valueOf(pE6DD.f6rOkeW(hObstNi, list2));
                if (list2.isEmpty()) {
                }
                long j622 = j2;
                longValue = valueOf22 != null ? valueOf22.longValue() : 5000L;
                if (longValue <= j) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r34v0, types: [MediaCodec_XOotBw] */
    /* JADX WARN: Type inference failed for: r9v0, types: [cHVQD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [DataModel_EyVXRY] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(Context context, String str, String str2, xIoW1C xiow1c, GrZwg grZwg, int i, long j, ZoQjxgQI zoQjxgQI) {
        HzCk0 hzCk0;
        int i2;
        Timeline_CIEeezFy v1apS;
        Context context2;
        HObstNi hObstNi;
        int i3;
        GrZwg grZwg2;
        zB4Pml1Uz zb4pml1uz;
        long j2;
        String str3;
        xIoW1C xiow1c2;
        ArrayList arrayList;
        int i4;
        long f6rOkeW2;
        String str4;
        File file;
        DataModel_EyVXRY eyVXRY;
        DataModel_EyVXRY eyVXRY2;
        ExecutorService executorService;
        ypHWXh yphwxh;
        Graphics_bamtfkutb bamtfkutbVar;
        int i5;
        int i6;
        int i7;
        HObstNi hObstNi2;
        int Ads_i8;
        long j3;
        Nv5wZA nv5wZA;
        GQLkfXa gQLkfXa;
        GQLkfXa gQLkfXa2;
        GQLkfXa gQLkfXa3;
        GQLkfXa gQLkfXa4;
        Context context3 = context;
        try {
            if (zoQjxgQI instanceof HzCk0) {
                hzCk0 = (HzCk0) zoQjxgQI;
                int UI_i9 = hzCk0.YjE2wtb2;
                if ((UI_i9 & Integer.MIN_VALUE) != 0) {
                    hzCk0.YjE2wtb2 = UI_i9 - Integer.MIN_VALUE;
                    Object obj = hzCk0.efpUr;
                    i2 = hzCk0.YjE2wtb2;
                    ?? r9 = cHVQD.ADIKda;
                    if (i2 != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        v1apS = EffectDef_kg2B870dM.v1apS(context, str, str2);
                        if (v1apS == null) {
                            return new jRVUJdE(fHeMXd0.ETXmI);
                        }
                        if (v1apS.f6rOkeW.isEmpty()) {
                            return new jRVUJdE(fHeMXd0.QVd7WzeM);
                        }
                        bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                        zB4Pml1Uz f6rOkeW3 = nz7Qygf.f6rOkeW();
                        ArrayList arrayList2 = Timeline_lw0.bZnQgG(v1apS).f6rOkeW;
                        if (arrayList2.isEmpty()) {
                            context2 = context3;
                            hObstNi = null;
                            i3 = i;
                            grZwg2 = grZwg;
                            zb4pml1uz = f6rOkeW3;
                            j2 = j;
                            str3 = str2;
                            xiow1c2 = xiow1c;
                            QMBjA qMBjA = new QMBjA(zb4pml1uz, 1, hObstNi, 4);
                            f6rOkeW2 = pE6DD.f6rOkeW(null, v1apS.f6rOkeW);
                            if (f6rOkeW2 <= 0) {
                                return new jRVUJdE(fHeMXd0.yzolvGg);
                            }
                            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j2, 0L, f6rOkeW2 - 1);
                            DataModel_yluye ezDzCv6 = ezDzCv6(xiow1c2, grZwg2);
                            int intValue = ((Number) ezDzCv6.ADIKda).intValue();
                            int intValue2 = ((Number) ezDzCv6.AAWjF6fH).intValue();
                            Integer num = new Integer(intValue);
                            Integer num2 = new Integer(intValue2);
                            int intValue3 = num.intValue();
                            int intValue4 = num2.intValue();
                            int i10 = (intValue3 == intValue && intValue4 == intValue2) ? 0 : 1;
                            Pattern compile = Pattern.compile("[^a-zA-Z0-9_-]");
                            compile.getClass();
                            str3.getClass();
                            String replaceAll = compile.matcher(str3).replaceAll("_");
                            replaceAll.getClass();
                            str4 = "Keyflow_" + replaceAll + "_" + System.currentTimeMillis() + ".png";
                            File file2 = new File(context2.getCacheDir(), str4);
                            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                            newSingleThreadExecutor.getClass();
                            ypHWXh yphwxh2 = new ypHWXh(newSingleThreadExecutor);
                            DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                            Ugh3Qh5.f6rOkeW();
                            try {
                                try {
                                    try {
                                        bamtfkutbVar = new Graphics_bamtfkutb(eyVXRY3, context2, intValue3, intValue4, xiow1c2, v1apS, BeCsUfuE, f6rOkeW2, i3, qMBjA, file2, null);
                                        eyVXRY = eyVXRY3;
                                        i5 = intValue3;
                                        i6 = intValue4;
                                        i7 = i3;
                                        file = file2;
                                    } catch (CancellationException e) {
                                        e = e;
                                        eyVXRY = eyVXRY3;
                                        file = file2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        eyVXRY = eyVXRY3;
                                        file = file2;
                                    } catch (OutOfMemoryError unused) {
                                        eyVXRY = eyVXRY3;
                                        file = file2;
                                    } catch (wNMyfhe2 e3) {
                                        e = e3;
                                        eyVXRY = eyVXRY3;
                                        file = file2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    eyVXRY = eyVXRY3;
                                }
                            } catch (OutOfMemoryError unused2) {
                                file = file2;
                                eyVXRY = eyVXRY3;
                            } catch (CancellationException e4) {
                                e = e4;
                                file = file2;
                                eyVXRY = eyVXRY3;
                            } catch (wNMyfhe2 e5) {
                                e = e5;
                                file = file2;
                                eyVXRY = eyVXRY3;
                            } catch (Exception PoseTrack_e6) {
                                e = PoseTrack_e6;
                                file = file2;
                                eyVXRY = eyVXRY3;
                            }
                            try {
                                hzCk0.ADIKda = null;
                                hzCk0.AAWjF6fH = null;
                                hzCk0.QVd7WzeM = null;
                                hzCk0.ETXmI = null;
                                hzCk0.yzolvGg = null;
                                hzCk0.LyrUgTu = null;
                                hzCk0.wZgCypW = hObstNi;
                                hzCk0.K9OlLG = str4;
                                hzCk0.VqSO4Lt = file;
                                hzCk0.qLct9R1Ik = newSingleThreadExecutor;
                                hzCk0.rj2oTU = yphwxh2;
                                hzCk0.rGxYDgGQl = eyVXRY;
                                hzCk0.O6GpiiET = i7;
                                hzCk0.u7AVZt5 = j2;
                                hzCk0.nccOKIk2y = BeCsUfuE;
                                hzCk0.v1apS = i5;
                                hzCk0.LjzdkTaiR = i6;
                                hzCk0.kYyJL6z = i10;
                                hzCk0.YjE2wtb2 = 2;
                                if (EffectDef_kpF3wsvz.K54fJgGL(yphwxh2, bamtfkutbVar, hzCk0) == r9) {
                                    return r9;
                                }
                                hObstNi2 = hObstNi;
                                Ads_i8 = i10;
                                eyVXRY2 = eyVXRY;
                                executorService = newSingleThreadExecutor;
                                yphwxh = yphwxh2;
                                j3 = BeCsUfuE;
                                Ugh3Qh5.whjgU();
                                gQLkfXa4 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa4 != null) {
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                if (hObstNi2 != null) {
                                }
                                String absolutePath = file.getAbsolutePath();
                                absolutePath.getClass();
                                return new o6kNui(new NIurx(absolutePath, str4, i5, i6, j3, Ads_i8 == 0));
                            } catch (OutOfMemoryError unused3) {
                                eyVXRY2 = eyVXRY;
                                executorService = newSingleThreadExecutor;
                                yphwxh = yphwxh2;
                                file.delete();
                                jRVUJdE jrvujde = new jRVUJdE(fHeMXd0.LyrUgTu);
                                Ugh3Qh5.whjgU();
                                gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa3 != null) {
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return jrvujde;
                            } catch (CancellationException e7) {
                                e = e7;
                                file.delete();
                                throw e;
                            } catch (wNMyfhe2 e8) {
                                e = e8;
                                eyVXRY2 = eyVXRY;
                                executorService = newSingleThreadExecutor;
                                yphwxh = yphwxh2;
                                file.delete();
                                AmuHbwgxH amuHbwgxH = new AmuHbwgxH(e.AAWjF6fH, l844Z(e));
                                Ugh3Qh5.whjgU();
                                gQLkfXa2 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa2 != null) {
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return amuHbwgxH;
                            } catch (Exception e9) {
                                e = e9;
                                eyVXRY2 = eyVXRY;
                                executorService = newSingleThreadExecutor;
                                yphwxh = yphwxh2;
                                file.delete();
                                jRVUJdE jrvujde2 = new jRVUJdE(whjgU(e), e.getMessage());
                                Ugh3Qh5.whjgU();
                                gQLkfXa = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa != null) {
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return jrvujde2;
                            } catch (Throwable th2) {
                                th = th2;
                                r9 = eyVXRY;
                                Ugh3Qh5.whjgU();
                                GQLkfXa gQLkfXa5 = (GQLkfXa) r9.ADIKda;
                                if (gQLkfXa5 != null) {
                                    gQLkfXa5.close();
                                }
                                yphwxh2.close();
                                newSingleThreadExecutor.shutdown();
                                throw th;
                            }
                        }
                        hzCk0.ADIKda = context3;
                        hzCk0.AAWjF6fH = str2;
                        hzCk0.QVd7WzeM = xiow1c;
                        hzCk0.ETXmI = grZwg;
                        hzCk0.yzolvGg = v1apS;
                        hzCk0.LyrUgTu = f6rOkeW3;
                        hzCk0.wZgCypW = arrayList2;
                        hzCk0.O6GpiiET = i;
                        hzCk0.u7AVZt5 = j;
                        hzCk0.YjE2wtb2 = 1;
                        Object ul9uLJUM = ul9uLJUM(context3, hzCk0);
                        if (ul9uLJUM == r9) {
                            return r9;
                        }
                        obj = ul9uLJUM;
                        arrayList = arrayList2;
                        str3 = str2;
                        xiow1c2 = xiow1c;
                        i4 = i;
                        grZwg2 = grZwg;
                        zb4pml1uz = f6rOkeW3;
                        j2 = j;
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Ads_i8 = hzCk0.kYyJL6z;
                            i6 = hzCk0.LjzdkTaiR;
                            i5 = hzCk0.v1apS;
                            j3 = hzCk0.nccOKIk2y;
                            eyVXRY2 = hzCk0.rGxYDgGQl;
                            yphwxh = hzCk0.rj2oTU;
                            executorService = hzCk0.qLct9R1Ik;
                            file = hzCk0.VqSO4Lt;
                            str4 = hzCk0.K9OlLG;
                            hObstNi2 = (HObstNi) hzCk0.wZgCypW;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                Ugh3Qh5.whjgU();
                                gQLkfXa4 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa4 != null) {
                                    gQLkfXa4.close();
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                if (hObstNi2 != null) {
                                    n5w0Vs4q.f6rOkeW.f6rOkeW(hObstNi2);
                                }
                                String absolutePath2 = file.getAbsolutePath();
                                absolutePath2.getClass();
                                return new o6kNui(new NIurx(absolutePath2, str4, i5, i6, j3, Ads_i8 == 0));
                            } catch (OutOfMemoryError unused4) {
                                file.delete();
                                jRVUJdE jrvujde3 = new jRVUJdE(fHeMXd0.LyrUgTu);
                                Ugh3Qh5.whjgU();
                                gQLkfXa3 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa3 != null) {
                                    gQLkfXa3.close();
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return jrvujde3;
                            } catch (CancellationException e10) {
                                e = e10;
                                file.delete();
                                throw e;
                            } catch (wNMyfhe2 UI_e11) {
                                e = UI_e11;
                                file.delete();
                                AmuHbwgxH amuHbwgxH2 = new AmuHbwgxH(e.AAWjF6fH, l844Z(e));
                                Ugh3Qh5.whjgU();
                                gQLkfXa2 = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa2 != null) {
                                    gQLkfXa2.close();
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return amuHbwgxH2;
                            } catch (Exception e12) {
                                e = e12;
                                file.delete();
                                jRVUJdE jrvujde22 = new jRVUJdE(whjgU(e), e.getMessage());
                                Ugh3Qh5.whjgU();
                                gQLkfXa = (GQLkfXa) eyVXRY2.ADIKda;
                                if (gQLkfXa != null) {
                                    gQLkfXa.close();
                                }
                                yphwxh.close();
                                executorService.shutdown();
                                return jrvujde22;
                            }
                        }
                        long j4 = hzCk0.u7AVZt5;
                        i4 = hzCk0.O6GpiiET;
                        ?? r10 = (List) hzCk0.wZgCypW;
                        zB4Pml1Uz zb4pml1uz2 = hzCk0.LyrUgTu;
                        v1apS = hzCk0.yzolvGg;
                        grZwg2 = hzCk0.ETXmI;
                        xiow1c2 = hzCk0.QVd7WzeM;
                        str3 = hzCk0.AAWjF6fH;
                        Context context4 = hzCk0.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        context3 = context4;
                        arrayList = r10;
                        zb4pml1uz = zb4pml1uz2;
                        j2 = j4;
                    }
                    nv5wZA = (Nv5wZA) obj;
                    if (!(nv5wZA instanceof DgRr5w)) {
                        zb4pml1uz = ((DgRr5w) nv5wZA).f6rOkeW;
                        context2 = context3;
                        i3 = i4;
                        hObstNi = null;
                    } else {
                        if (!(nv5wZA instanceof lyDuvIv)) {
                            if (nv5wZA instanceof GlRI1DOhN) {
                                return new AmuHbwgxH(arrayList, ((GlRI1DOhN) nv5wZA).f6rOkeW);
                            }
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        hObstNi = ((lyDuvIv) nv5wZA).f6rOkeW;
                        context2 = context3;
                        i3 = i4;
                    }
                    QMBjA qMBjA2 = new QMBjA(zb4pml1uz, 1, hObstNi, 4);
                    f6rOkeW2 = pE6DD.f6rOkeW(null, v1apS.f6rOkeW);
                    if (f6rOkeW2 <= 0) {
                    }
                }
            }
            if (i2 != 0) {
            }
            nv5wZA = (Nv5wZA) obj;
            if (!(nv5wZA instanceof DgRr5w)) {
            }
            QMBjA qMBjA22 = new QMBjA(zb4pml1uz, 1, hObstNi, 4);
            f6rOkeW2 = pE6DD.f6rOkeW(null, v1apS.f6rOkeW);
            if (f6rOkeW2 <= 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        hzCk0 = new HzCk0(this, zoQjxgQI);
        Object obj2 = hzCk0.efpUr;
        i2 = hzCk0.YjE2wtb2;
        ?? r92 = cHVQD.ADIKda;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00aa, code lost:
    
        if (r11 == r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        if (defpackage.UI_s6jImW7A.O6GpiiET(10000, r11, r0) == r7) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pCMOplmOO(Context context, ZoQjxgQI zoQjxgQI) {
        grr5EbqmS grr5ebqms;
        int i;
        zB4Pml1Uz f6rOkeW2;
        zB4Pml1Uz zb4pml1uz;
        if (zoQjxgQI instanceof grr5EbqmS) {
            grr5ebqms = (grr5EbqmS) zoQjxgQI;
            int i2 = grr5ebqms.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                grr5ebqms.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = grr5ebqms.QVd7WzeM;
                i = grr5ebqms.yzolvGg;
                int i3 = 6;
                w92sRi2E8 w92sri2e8 = w92sRi2E8.AAWjF6fH;
                w92sRi2E8 w92sri2e82 = w92sRi2E8.ADIKda;
                int i4 = 2;
                Skjdi skjdi = null;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                    if (!((Boolean) nz7Qygf.f6rOkeW.getValue()).booleanValue()) {
                        return new GlRI1DOhN(w92sri2e82);
                    }
                    f6rOkeW2 = nz7Qygf.f6rOkeW();
                    if (f6rOkeW2 == null) {
                        dsWbGlE dswbgle = new dsWbGlE(i4, skjdi, i3);
                        grr5ebqms.ADIKda = context;
                        grr5ebqms.AAWjF6fH = null;
                        grr5ebqms.yzolvGg = 1;
                    }
                    Context context2 = context;
                    zb4pml1uz = f6rOkeW2;
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    IrrSe irrSe = new IrrSe(context2, zb4pml1uz, skjdi, i3);
                    grr5ebqms.ADIKda = null;
                    grr5ebqms.AAWjF6fH = zb4pml1uz;
                    grr5ebqms.yzolvGg = 2;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, irrSe, grr5ebqms);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zb4pml1uz = grr5ebqms.AAWjF6fH;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                        boolean booleanValue = ((Boolean) yluyeVar.ADIKda).booleanValue();
                        boolean booleanValue2 = ((Boolean) yluyeVar.AAWjF6fH).booleanValue();
                        if (booleanValue) {
                            return new DgRr5w(zb4pml1uz);
                        }
                        if (booleanValue2) {
                            return new GlRI1DOhN(w92sri2e8);
                        }
                        bW8tfPp bw8tfpp2 = nz7Qygf.f6rOkeW;
                        nz7Qygf.l844Z();
                        return new GlRI1DOhN(w92sri2e82);
                    }
                    context = grr5ebqms.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                bW8tfPp bw8tfpp3 = nz7Qygf.f6rOkeW;
                f6rOkeW2 = nz7Qygf.f6rOkeW();
                if (f6rOkeW2 == null) {
                    if (!((Boolean) nz7Qygf.f6rOkeW.getValue()).booleanValue()) {
                        w92sri2e8 = w92sri2e82;
                    }
                    return new GlRI1DOhN(w92sri2e8);
                }
                Context context22 = context;
                zb4pml1uz = f6rOkeW2;
                NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                Mw1GEbyG mw1GEbyG2 = Mw1GEbyG.QVd7WzeM;
                IrrSe irrSe2 = new IrrSe(context22, zb4pml1uz, skjdi, i3);
                grr5ebqms.ADIKda = null;
                grr5ebqms.AAWjF6fH = zb4pml1uz;
                grr5ebqms.yzolvGg = 2;
                obj = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG2, irrSe2, grr5ebqms);
            }
        }
        grr5ebqms = new grr5EbqmS(this, zoQjxgQI);
        Object obj2 = grr5ebqms.QVd7WzeM;
        i = grr5ebqms.yzolvGg;
        int i32 = 6;
        w92sRi2E8 w92sri2e83 = w92sRi2E8.AAWjF6fH;
        w92sRi2E8 w92sri2e822 = w92sRi2E8.ADIKda;
        int i42 = 2;
        Skjdi skjdi2 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        bW8tfPp bw8tfpp32 = nz7Qygf.f6rOkeW;
        f6rOkeW2 = nz7Qygf.f6rOkeW();
        if (f6rOkeW2 == null) {
        }
        Context context222 = context;
        zb4pml1uz = f6rOkeW2;
        NYQxJsd nYQxJsd22 = c3510L.f6rOkeW;
        Mw1GEbyG mw1GEbyG22 = Mw1GEbyG.QVd7WzeM;
        IrrSe irrSe22 = new IrrSe(context222, zb4pml1uz, skjdi2, i32);
        grr5ebqms.ADIKda = null;
        grr5ebqms.AAWjF6fH = zb4pml1uz;
        grr5ebqms.yzolvGg = 2;
        obj2 = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG22, irrSe22, grr5ebqms);
    }

    /* JADX WARN: Unreachable blocks removed: 17, instructions: 30 */
    public final Object ul9uLJUM(Context context, ZoQjxgQI zoQjxgQI) {
        return new DgRr5w(new zB4Pml1Uz("", ""));
    }
}
