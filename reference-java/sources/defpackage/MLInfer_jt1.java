package defpackage;

import android.text.TextUtils;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class MLInfer_jt1 implements cx1 {
    public static final l51 K9OlLG;
    public final long AAWjF6fH;
    public final long ADIKda;
    public final long ETXmI;
    public final long HFMOOd6dn;
    public final ConcurrentHashMap LyrUgTu;
    public final long QVd7WzeM;
    public final long UgSSdblux;
    public final ZsGXTw2sM ezDzCv6;
    public final o7 f6rOkeW;
    public final long l844Z;
    public final long pCMOplmOO;
    public final long ul9uLJUM;
    public long wZgCypW;
    public final a7 whjgU;
    public final r51 yzolvGg;

    static {
        d41 d41Var = h41.AAWjF6fH;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_ASSET};
        PoseTrack_Ws70Ncn.YjE2wtb2(6, objArr);
        K9OlLG = h41.LjzdkTaiR(6, objArr);
    }

    public MLInfer_jt1() {
        ZsGXTw2sM zsGXTw2sM = new ZsGXTw2sM(5);
        this.f6rOkeW = new o7();
        this.whjgU = new a7();
        this.ezDzCv6 = zsGXTw2sM;
        long O6GpiiET = to0.O6GpiiET(50000L);
        this.ul9uLJUM = O6GpiiET;
        long O6GpiiET2 = to0.O6GpiiET(1000L);
        this.l844Z = O6GpiiET2;
        this.UgSSdblux = O6GpiiET;
        this.HFMOOd6dn = O6GpiiET;
        this.pCMOplmOO = O6GpiiET2;
        this.ADIKda = O6GpiiET2;
        this.AAWjF6fH = to0.O6GpiiET(2000L);
        this.QVd7WzeM = O6GpiiET2;
        this.ETXmI = to0.O6GpiiET(0L);
        this.LyrUgTu = new ConcurrentHashMap();
        this.yzolvGg = r51.f6rOkeW(r51.ETXmI);
        this.wZgCypW = -1L;
    }

    public final void AAWjF6fH() {
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        boolean isEmpty = concurrentHashMap.isEmpty();
        ZsGXTw2sM zsGXTw2sM = this.ezDzCv6;
        int i = 0;
        if (isEmpty) {
            synchronized (zsGXTw2sM) {
                zsGXTw2sM.ZcicS(0);
            }
        } else {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                i += ((ht1) it.next()).ezDzCv6;
            }
            zsGXTw2sM.ZcicS(i);
        }
    }

    @Override // defpackage.cx1
    public final void ADIKda(s02 s02Var) {
        long id = Thread.currentThread().getId();
        long j = this.wZgCypW;
        PoseTrack_ATPsxy9L.rinpGNjq6("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        this.wZgCypW = id;
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        ht1 ht1Var = (ht1) concurrentHashMap.get(s02Var);
        if (ht1Var == null) {
            ht1 ht1Var2 = new ht1();
            ht1Var2.f6rOkeW = 1;
            concurrentHashMap.put(s02Var, ht1Var2);
        } else {
            ht1Var.f6rOkeW++;
        }
        ht1 ht1Var3 = (ht1) concurrentHashMap.get(s02Var);
        ht1Var3.getClass();
        Integer num = (Integer) this.yzolvGg.get(s02Var.f6rOkeW);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ht1Var3.ezDzCv6 = intValue;
        ht1Var3.whjgU = false;
    }

    @Override // defpackage.cx1
    public final void HFMOOd6dn(bx1 bx1Var, LyWrbTPVj[] lyWrbTPVjArr) {
        s02 s02Var = bx1Var.f6rOkeW;
        Integer num = (Integer) this.yzolvGg.get(s02Var.f6rOkeW);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ht1 ht1Var = (ht1) this.LyrUgTu.get(s02Var);
        ht1Var.getClass();
        if (intValue == -1) {
            boolean QVd7WzeM = QVd7WzeM(bx1Var);
            int length = lyWrbTPVjArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i >= length) {
                    break;
                }
                LyWrbTPVj lyWrbTPVj = lyWrbTPVjArr[i];
                if (lyWrbTPVj != null) {
                    int i4 = lyWrbTPVj.f6rOkeW().ezDzCv6;
                    if (i4 != -1) {
                        if (i4 == 0) {
                            i3 = 144310272;
                        } else if (i4 != 1) {
                            i3 = i4 != 2 ? i4 != 4 ? 131072 : 26214400 : QVd7WzeM ? 19660800 : 131072000;
                        }
                    }
                    i2 += i3;
                }
                i++;
            }
            String str = to0.f6rOkeW;
            intValue = Math.max(13107200, Math.min(i2, 210239488));
        }
        ht1Var.ezDzCv6 = intValue;
        AAWjF6fH();
    }

    public final boolean QVd7WzeM(bx1 bx1Var) {
        g8 g8Var = bx1Var.whjgU;
        hu1BIISQ hu1biisq = g8Var.whjgU(g8Var.wZgCypW(bx1Var.ezDzCv6.f6rOkeW, this.whjgU).ezDzCv6, this.f6rOkeW, 0L).whjgU.whjgU;
        if (hu1biisq == null) {
            return false;
        }
        String scheme = hu1biisq.f6rOkeW.getScheme();
        return TextUtils.isEmpty(scheme) || K9OlLG.contains(scheme);
    }

    @Override // defpackage.cx1
    public final void UgSSdblux(s02 s02Var) {
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        ht1 ht1Var = (ht1) concurrentHashMap.get(s02Var);
        if (ht1Var != null) {
            int i = ht1Var.f6rOkeW - 1;
            ht1Var.f6rOkeW = i;
            if (i == 0) {
                concurrentHashMap.remove(s02Var);
                AAWjF6fH();
            }
        }
    }

    @Override // defpackage.cx1
    public final long ezDzCv6() {
        return this.ETXmI;
    }

    @Override // defpackage.cx1
    public final void f6rOkeW(s02 s02Var) {
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        ht1 ht1Var = (ht1) concurrentHashMap.get(s02Var);
        if (ht1Var != null) {
            int i = ht1Var.f6rOkeW - 1;
            ht1Var.f6rOkeW = i;
            if (i == 0) {
                concurrentHashMap.remove(s02Var);
                AAWjF6fH();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.wZgCypW = -1L;
        }
    }

    @Override // defpackage.cx1
    public final boolean l844Z(bx1 bx1Var) {
        long j;
        boolean Ads_z;
        int i;
        boolean z2 = bx1Var.UgSSdblux;
        long j2 = bx1Var.ul9uLJUM;
        float f = bx1Var.l844Z;
        boolean QVd7WzeM = QVd7WzeM(bx1Var);
        String str = to0.f6rOkeW;
        if (f != 1.0f) {
            j2 = Math.round(j2 / f);
        }
        if (z2) {
            if (QVd7WzeM) {
                j = this.QVd7WzeM;
                Ads_z = true;
            } else {
                j = this.AAWjF6fH;
                Ads_z = false;
            }
        } else if (QVd7WzeM) {
            j = this.ADIKda;
            Ads_z = true;
        } else {
            j = this.pCMOplmOO;
            Ads_z = false;
        }
        long j3 = bx1Var.HFMOOd6dn;
        if (j3 != -9223372036854775807L) {
            j = Math.min(j3 / 2, j);
        }
        if (j > 0 && j2 < j) {
            if (!Ads_z) {
                s02 s02Var = bx1Var.f6rOkeW;
                ht1 ht1Var = (ht1) this.LyrUgTu.get(s02Var);
                ht1Var.getClass();
                synchronized (ht1Var) {
                    i = ht1Var.ul9uLJUM;
                }
                int i2 = i * Parser.ARGC_LIMIT;
                ht1 ht1Var2 = (ht1) this.LyrUgTu.get(s02Var);
                ht1Var2.getClass();
                if (i2 >= ht1Var2.ezDzCv6) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.cx1
    public final boolean pCMOplmOO() {
        Iterator it = this.LyrUgTu.values().iterator();
        while (it.hasNext()) {
            if (((ht1) it.next()).whjgU) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.cx1
    public final mbcmDHmU ul9uLJUM(s02 s02Var) {
        return new Net_M1A8Hm7(this, s02Var);
    }

    @Override // defpackage.cx1
    public final boolean whjgU(bx1 bx1Var) {
        int i;
        long j;
        boolean Ads_z;
        boolean z2;
        int i2;
        ConcurrentHashMap concurrentHashMap = this.LyrUgTu;
        s02 s02Var = bx1Var.f6rOkeW;
        ht1 ht1Var = (ht1) concurrentHashMap.get(s02Var);
        ht1Var.getClass();
        ht1 ht1Var2 = (ht1) this.LyrUgTu.get(s02Var);
        ht1Var2.getClass();
        synchronized (ht1Var2) {
            i = ht1Var2.ul9uLJUM;
        }
        int i3 = i * Parser.ARGC_LIMIT;
        ht1 ht1Var3 = (ht1) this.LyrUgTu.get(s02Var);
        ht1Var3.getClass();
        int i4 = ht1Var3.ezDzCv6;
        if (s02Var.equals(s02.ezDzCv6)) {
            return i3 < i4;
        }
        boolean QVd7WzeM = QVd7WzeM(bx1Var);
        long j2 = QVd7WzeM ? this.l844Z : this.ul9uLJUM;
        long j3 = QVd7WzeM ? this.HFMOOd6dn : this.UgSSdblux;
        float f = bx1Var.l844Z;
        if (f > 1.0f) {
            j2 = Math.min(to0.u7AVZt5(j2, f), j3);
        }
        long j4 = bx1Var.ul9uLJUM;
        if (j4 < Math.max(j2, 500000L)) {
            Runtime runtime = Runtime.getRuntime();
            long maxMemory = runtime.maxMemory();
            if (runtime.totalMemory() >= maxMemory) {
                long freeMemory = runtime.freeMemory();
                ZsGXTw2sM zsGXTw2sM = this.ezDzCv6;
                synchronized (zsGXTw2sM) {
                    i2 = zsGXTw2sM.ETXmI * Parser.ARGC_LIMIT;
                }
                j = 500000;
                if (freeMemory + i2 < maxMemory / 25) {
                    Ads_z = false;
                    z2 = QVd7WzeM ? i3 < i4 : !(!Ads_z && i3 >= i4);
                    ht1Var.whjgU = z2;
                    if (!z2 && QVd7WzeM && !Ads_z) {
                        EffectDef_ZbzY8.UhKhm3qDn("Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                    }
                    if (!ht1Var.whjgU && j4 < j) {
                        EffectDef_ZbzY8.EdgpIq("Target buffer size reached with less than 500ms Ads_of buffered media data.");
                    }
                }
            } else {
                j = 500000;
            }
            Ads_z = true;
            if (QVd7WzeM) {
            }
            ht1Var.whjgU = z2;
            if (!z2) {
                EffectDef_ZbzY8.UhKhm3qDn("Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!ht1Var.whjgU) {
                EffectDef_ZbzY8.EdgpIq("Target buffer size reached with less than 500ms Ads_of buffered media data.");
            }
        } else if (j4 >= j3 || i3 >= i4) {
            ht1Var.whjgU = false;
        }
        return ht1Var.whjgU;
    }
}
