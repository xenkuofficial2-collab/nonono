package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class Ads_gVIUJhq implements y71 {
    public final String AAWjF6fH;
    public final long ADIKda;
    public final Object ETXmI;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object wZgCypW;
    public final Object yzolvGg;

    public Ads_gVIUJhq(String str, r6tv99dhV r6tv99dhv, BiWD0 biWD0, p1HJVeMJ1 p1hjvemj1, dLG4I dlg4i, long j) {
        dlg4i.getClass();
        this.AAWjF6fH = str;
        this.QVd7WzeM = r6tv99dhv;
        this.ETXmI = biWD0;
        this.yzolvGg = p1hjvemj1;
        this.LyrUgTu = dlg4i;
        this.ADIKda = j;
        List ICM9sxe = Graphics_yhKfRoIU.ICM9sxe(p1hjvemj1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : ICM9sxe) {
            if (T2AXuk0.w1oFEcp8(((pqQzwqi3) obj).f6rOkeW, "color.")) {
                arrayList.add(obj);
            }
        }
        this.wZgCypW = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.y71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void efpUr(Throwable th) {
        int i;
        Ads_q90 q90Var;
        Integer valueOf;
        Ads_q90 q90Var2;
        ag0 ag0Var = (ag0) this.wZgCypW;
        ag0Var.f6rOkeW.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.ADIKda;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof sf0) {
            i = 3;
        } else if (th instanceof CancellationException) {
            i = 4;
        } else if (th instanceof on0) {
            i = 5;
        } else if (th instanceof gc0) {
            i = PoseTrack_qaKvrPKX.wDcZsq(th).ADIKda == 3 ? 1 : 6;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.H1QG77gck)).booleanValue() && (th instanceof se0) && (q90Var = ((se0) th).AAWjF6fH) != null) {
                valueOf = Integer.valueOf(q90Var.ADIKda);
                synchronized (ag0Var) {
                    try {
                        if (ag0Var.l844Z) {
                            int i2 = i;
                            ag0Var.whjgU.ETXmI((bn0) this.QVd7WzeM, (zm0) this.ETXmI, i2, th instanceof se0 ? (se0) th : null, elapsedRealtime);
                            i = i2;
                            elapsedRealtime = elapsedRealtime;
                        }
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pou64uGr)).booleanValue()) {
                            rq0 rq0Var = ag0Var.ezDzCv6;
                            qq0 qq0Var = (qq0) this.yzolvGg;
                            in0 in0Var = (in0) this.LyrUgTu;
                            zm0 zm0Var = (zm0) this.ETXmI;
                            rq0Var.f6rOkeW(qq0Var.f6rOkeW(in0Var, zm0Var, false, "", "", zm0Var.LyrUgTu, null, null), zm0Var.qKXwb9);
                        }
                        if (ag0Var.HFMOOd6dn) {
                            return;
                        }
                        LinkedHashMap linkedHashMap = ag0Var.ul9uLJUM;
                        zm0 zm0Var2 = (zm0) this.ETXmI;
                        long j = elapsedRealtime;
                        linkedHashMap.put(zm0Var2, new zf0(this.AAWjF6fH, zm0Var2.tGbU5au, i, j, valueOf));
                        Ads_q90 wDcZsq = PoseTrack_qaKvrPKX.wDcZsq(th);
                        int i3 = wDcZsq.ADIKda;
                        if ((i3 == 3 || i3 == 0) && (q90Var2 = wDcZsq.ETXmI) != null && !q90Var2.QVd7WzeM.equals("com.google.android.gms.ads")) {
                            wDcZsq = PoseTrack_qaKvrPKX.wDcZsq(new se0(13, wDcZsq.ETXmI));
                        }
                        ag0Var.UgSSdblux.ezDzCv6(zm0Var2, j, wDcZsq, false);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } else {
            i = 6;
        }
        valueOf = null;
        synchronized (ag0Var) {
        }
    }

    public boolean ezDzCv6(long j, long j2) {
        ArrayList arrayList = (ArrayList) this.wZgCypW;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (DepthMeshTextureRenderer.jFnKp(j, j2, ((BiWD0) this.ETXmI).ADIKda(this.AAWjF6fH, ((pqQzwqi3) obj).f6rOkeW())) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public long f6rOkeW(long j) {
        ArrayList arrayList = (ArrayList) this.wZgCypW;
        int size = arrayList.size();
        long j2 = 4278190080L;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pqQzwqi3 pqqzwqi3 = (pqQzwqi3) obj;
            r6tv99dhV r6tv99dhv = (r6tv99dhV) this.QVd7WzeM;
            String f6rOkeW = pqqzwqi3.f6rOkeW();
            float f = pqqzwqi3.whjgU;
            float f2 = pqqzwqi3.ezDzCv6;
            float f3 = pqqzwqi3.ul9uLJUM;
            j2 |= EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj((EffectDef_p54LN8d.j8bBm6Bc(EffectDef_p54LN8d.j8bBm6Bc(Timeline_t78RT.ADIKda(r6tv99dhv, this.AAWjF6fH, f6rOkeW, false, f, f2, f3, j), f2, f3), TimelineKeyframeEngine.ezDzCv6, 1.0f) <= 0.0031308f ? r8 * 12.92f : (((float) Math.pow(r8, 0.4166666567325592d)) * 1.055f) - 0.055f) * 255.0f), 0, 255) << (16 - (arrayList.indexOf(pqqzwqi3) * 8));
        }
        return j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[Catch: all -> 0x002b, TRY_ENTER, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0012, B:6:0x0016, B:7:0x002f, B:9:0x0033, B:12:0x0035, B:13:0x0039, B:18:0x004f, B:21:0x0054, B:22:0x006b, B:23:0x0075, B:25:0x005d, B:29:0x004c, B:35:0x007a, B:15:0x003a, B:26:0x0046), top: B:3:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x0012, B:6:0x0016, B:7:0x002f, B:9:0x0033, B:12:0x0035, B:13:0x0039, B:18:0x004f, B:21:0x0054, B:22:0x006b, B:23:0x0075, B:25:0x005d, B:29:0x004c, B:35:0x007a, B:15:0x003a, B:26:0x0046), top: B:3:0x0012, inners: #0 }] */
    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo311rGxYDgGQl(Object obj) {
        long j;
        ag0 ag0Var = (ag0) this.wZgCypW;
        ag0Var.f6rOkeW.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.ADIKda;
        synchronized (ag0Var) {
            try {
                if (ag0Var.l844Z) {
                    ag0Var.whjgU.ETXmI((bn0) this.QVd7WzeM, (zm0) this.ETXmI, 0, null, elapsedRealtime);
                    j = elapsedRealtime;
                } else {
                    j = elapsedRealtime;
                }
                if (ag0Var.HFMOOd6dn) {
                    return;
                }
                zm0 zm0Var = (zm0) this.ETXmI;
                synchronized (ag0Var) {
                    zf0 zf0Var = (zf0) ag0Var.ul9uLJUM.get(zm0Var);
                    boolean Ads_z = false;
                    if (zf0Var != null) {
                        if (zf0Var.ezDzCv6 == 8) {
                            Ads_z = true;
                            LinkedHashMap linkedHashMap = ag0Var.ul9uLJUM;
                            if (Ads_z) {
                                linkedHashMap.put(zm0Var, new zf0(this.AAWjF6fH, zm0Var.tGbU5au, 0, j, null));
                            } else {
                                ((zf0) linkedHashMap.get(zm0Var)).ul9uLJUM = j;
                            }
                            ag0Var.UgSSdblux.ezDzCv6(zm0Var, j, null, true);
                        }
                    }
                    LinkedHashMap linkedHashMap2 = ag0Var.ul9uLJUM;
                    if (Ads_z) {
                    }
                    ag0Var.UgSSdblux.ezDzCv6(zm0Var, j, null, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean whjgU() {
        ArrayList arrayList = (ArrayList) this.wZgCypW;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((BiWD0) this.ETXmI).ADIKda(this.AAWjF6fH, ((pqQzwqi3) obj).f6rOkeW()).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public Ads_gVIUJhq(ag0 ag0Var, long j, bn0 bn0Var, zm0 zm0Var, String str, qq0 qq0Var, in0 in0Var) {
        this.ADIKda = j;
        this.QVd7WzeM = bn0Var;
        this.ETXmI = zm0Var;
        this.AAWjF6fH = str;
        this.yzolvGg = qq0Var;
        this.LyrUgTu = in0Var;
        Objects.requireNonNull(ag0Var);
        this.wZgCypW = ag0Var;
    }
}
