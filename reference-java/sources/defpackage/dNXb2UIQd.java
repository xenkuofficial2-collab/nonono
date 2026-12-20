package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class dNXb2UIQd {
    public static final String HFMOOd6dn;
    public static final HashMap UgSSdblux;
    public final Net_bTOPMZH ezDzCv6;
    public final Context f6rOkeW;
    public final MLInfer_uJAF4F l844Z;
    public final WorkMgr_kKz4q ul9uLJUM;
    public final Analytics_VTCCSLK whjgU;

    static {
        HashMap hashMap = new HashMap();
        UgSSdblux = hashMap;
        cJndfciT.v1apS(5, hashMap, "armeabi", 6, "armeabi-v7a");
        cJndfciT.v1apS(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        HFMOOd6dn = "Crashlytics Android SDK/20.1.0";
    }

    public dNXb2UIQd(Context context, Analytics_VTCCSLK vtccslk, Net_bTOPMZH btopmzh, WorkMgr_kKz4q kkz4q, MLInfer_uJAF4F ujaf4f) {
        this.f6rOkeW = context;
        this.whjgU = vtccslk;
        this.ezDzCv6 = btopmzh;
        this.ul9uLJUM = kkz4q;
        this.l844Z = ujaf4f;
    }

    public static mqfeEJ88 ezDzCv6(Graphics_hp hpVar, int i) {
        String str = (String) hpVar.QVd7WzeM;
        String str2 = (String) hpVar.AAWjF6fH;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hpVar.ETXmI;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        Graphics_hp hpVar2 = (Graphics_hp) hpVar.yzolvGg;
        if (i >= 8) {
            Graphics_hp hpVar3 = hpVar2;
            while (hpVar3 != null) {
                hpVar3 = (Graphics_hp) hpVar3.yzolvGg;
                i2++;
            }
        }
        int i3 = i2;
        List ul9uLJUM = ul9uLJUM(stackTraceElementArr, 4);
        if (ul9uLJUM == null) {
            Analytics_hLre3N.HFMOOd6dn("Null frames");
            return null;
        }
        byte Ads_b = (byte) (0 | 1);
        mqfeEJ88 ezDzCv6 = (hpVar2 == null || i3 != 0) ? null : ezDzCv6(hpVar2, i + 1);
        if (Ads_b == 1) {
            return new mqfeEJ88(str, str2, ul9uLJUM, ezDzCv6, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((Ads_b & 1) == 0) {
            sb.append(" overflowCount");
        }
        Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.O6GpiiET("Missing required properties:", sb));
        return null;
    }

    public static UcNYi51T l844Z() {
        return new UcNYi51T(0L, "0", "0");
    }

    public static List ul9uLJUM(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            paPkNiTPh papknitph = new paPkNiTPh();
            papknitph.l844Z = i;
            papknitph.UgSSdblux = (byte) (papknitph.UgSSdblux | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            papknitph.f6rOkeW = max;
            byte Ads_b = (byte) (papknitph.UgSSdblux | 1);
            papknitph.whjgU = str;
            papknitph.ezDzCv6 = fileName;
            papknitph.ul9uLJUM = j;
            papknitph.UgSSdblux = (byte) (Ads_b | 2);
            arrayList.add(papknitph.f6rOkeW());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List f6rOkeW() {
        byte Ads_b = (byte) (((byte) (0 | 1)) | 2);
        Net_bTOPMZH btopmzh = this.ezDzCv6;
        String str = (String) btopmzh.yzolvGg;
        if (str == null) {
            Analytics_hLre3N.HFMOOd6dn("Null name");
            return null;
        }
        String str2 = (String) btopmzh.AAWjF6fH;
        if (Ads_b == 3) {
            return Collections.singletonList(new MwzWB35LY(0L, 0L, str, str2));
        }
        StringBuilder sb = new StringBuilder();
        if ((Ads_b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((Ads_b & 2) == 0) {
            sb.append(" size");
        }
        Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.O6GpiiET("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final OhizkMf whjgU(int i) {
        boolean Ads_z;
        Float f;
        long j;
        Intent registerReceiver;
        int intExtra;
        int intExtra2;
        Context context = this.f6rOkeW;
        boolean z2 = false;
        try {
            registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (IllegalStateException unused) {
        }
        if (registerReceiver != null) {
            int intExtra3 = registerReceiver.getIntExtra("status", -1);
            Ads_z = intExtra3 != -1 && (intExtra3 == 2 || intExtra3 == 5);
            try {
                intExtra = registerReceiver.getIntExtra("level", -1);
                intExtra2 = registerReceiver.getIntExtra("scale", -1);
            } catch (IllegalStateException unused2) {
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f != null ? Double.valueOf(f.doubleValue()) : null;
                int i2 = (Ads_z || f == null) ? 1 : ((double) f.floatValue()) < 0.99d ? 2 : 3;
                if (!EffectDef_wUzRf.BeCsUfuE() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long LyrUgTu = EffectDef_wUzRf.LyrUgTu(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = LyrUgTu - memoryInfo.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                tPQg8xqJI tpqg8xqji = new tPQg8xqJI();
                tpqg8xqji.f6rOkeW = valueOf;
                tpqg8xqji.whjgU = i2;
                byte Ads_b = (byte) (1 | tpqg8xqji.HFMOOd6dn);
                tpqg8xqji.ezDzCv6 = z2;
                tpqg8xqji.ul9uLJUM = i;
                tpqg8xqji.l844Z = j;
                tpqg8xqji.UgSSdblux = (UI_r6.getBlockCount() * blockSize) - (blockSize * UI_r6.getAvailableBlocks());
                tpqg8xqji.HFMOOd6dn = (byte) (((byte) (((byte) (((byte) (2 | Ads_b)) | 4)) | 8)) | 16);
                return tpqg8xqji.f6rOkeW();
            }
            f = null;
            if (f != null) {
            }
            if (Ads_z) {
            }
            if (!EffectDef_wUzRf.BeCsUfuE()) {
                z2 = true;
            }
            long LyrUgTu2 = EffectDef_wUzRf.LyrUgTu(context);
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
            j = LyrUgTu2 - memoryInfo2.availMem;
            if (j <= 0) {
            }
            long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
            tPQg8xqJI tpqg8xqji2 = new tPQg8xqJI();
            tpqg8xqji2.f6rOkeW = valueOf;
            tpqg8xqji2.whjgU = i2;
            byte b2 = (byte) (1 | tpqg8xqji2.HFMOOd6dn);
            tpqg8xqji2.ezDzCv6 = z2;
            tpqg8xqji2.ul9uLJUM = i;
            tpqg8xqji2.l844Z = j;
            tpqg8xqji2.UgSSdblux = (UI_r6.getBlockCount() * blockSize2) - (blockSize2 * UI_r6.getAvailableBlocks());
            tpqg8xqji2.HFMOOd6dn = (byte) (((byte) (((byte) (((byte) (2 | b2)) | 4)) | 8)) | 16);
            return tpqg8xqji2.f6rOkeW();
        }
        Ads_z = false;
        f = null;
        if (f != null) {
        }
        if (Ads_z) {
        }
        if (!EffectDef_wUzRf.BeCsUfuE()) {
        }
        long LyrUgTu22 = EffectDef_wUzRf.LyrUgTu(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = LyrUgTu22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        tPQg8xqJI tpqg8xqji22 = new tPQg8xqJI();
        tpqg8xqji22.f6rOkeW = valueOf;
        tpqg8xqji22.whjgU = i2;
        byte EffectDef_b22 = (byte) (1 | tpqg8xqji22.HFMOOd6dn);
        tpqg8xqji22.ezDzCv6 = z2;
        tpqg8xqji22.ul9uLJUM = i;
        tpqg8xqji22.l844Z = j;
        tpqg8xqji22.UgSSdblux = (UI_r6.getBlockCount() * blockSize22) - (blockSize22 * UI_r6.getAvailableBlocks());
        tpqg8xqji22.HFMOOd6dn = (byte) (((byte) (((byte) (((byte) (2 | EffectDef_b22)) | 4)) | 8)) | 16);
        return tpqg8xqji22.f6rOkeW();
    }
}
