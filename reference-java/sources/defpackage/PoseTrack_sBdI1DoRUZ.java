package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.alluka.keyflawx.security.NativeGuardBridge;

/* loaded from: classes3.dex */
public abstract class PoseTrack_sBdI1DoRUZ {
    public static volatile int GKq38MfC;
    public static volatile long UHRdfFZU;
    public static volatile boolean c3kDDFvK3;
    public static final byte[] VjuiSz15 = {-76, 112, 68, 114, -48, 113, -94, -1, 58, 48, 40, -74, Byte.MAX_VALUE, -24, -104, -107, -30, 101, 58};
    public static final byte[] GNJJJSAf = {122, -59, 67, 53, 23, 79, 82, 113, 82, 4, 21, -43, -15, -90, -64, 109, 75, -35, -86, -96, -14, -37, 111, -36, 14, -77, -110, -90, 110, 106, 0, -71};
    public static final byte[] CGCJaHsiIM = {21, -13, -88, -19, 62, 8, -72, -45};
    public static final long gF9zmS4 = SystemClock.uptimeMillis();

    public static final String CGCJaHsiIM(String str) {
        boolean Ads_z = NativeGuardBridge.VjuiSz15;
        if (NativeGuardBridge.VjuiSz15) {
            try {
                String nativeGetConfig = NativeGuardBridge.nativeGetConfig(1);
                if (!DtCPkAhvHS.Zzys6L4(nativeGetConfig, "https://")) {
                    nativeGetConfig = null;
                }
                if (nativeGetConfig != null) {
                    return nativeGetConfig;
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:252)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:55)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 48, instructions: 88 */
    public static final void GKq38MfC(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.PoseTrack_sBdI1DoRUZ.GKq38MfC(android.content.Context):void");
    }

    public static byte[] GNJJJSAf(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length];
        int i2 = i ^ 1923332846;
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            i2 = (i2 * 1664525) + 1013904223;
            bArr2[i3] = (byte) (((i2 >>> 16) & 255) ^ bArr[i3]);
        }
        return bArr2;
    }

    public static void UHRdfFZU(boolean Ads_z) {
        if (Ads_z) {
            gF9zmS4();
            throw null;
        }
        if (c3kDDFvK3) {
            return;
        }
        c3kDDFvK3 = true;
        new Handler(Looper.getMainLooper()).postDelayed(new UI_rfDOEE8y6(0), (SystemClock.uptimeMillis() & 4095) + 2500);
    }

    /* JADX WARN: Unreachable blocks removed: 14, instructions: 36 */
    public static boolean VjuiSz15() {
        return true;
    }

    public static void gF9zmS4() {
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable unused) {
        }
        System.exit(1);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
