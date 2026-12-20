package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.IOException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class iVNFQzFR extends Handler implements Runnable {
    public p62 AAWjF6fH;
    public final l62 ADIKda;
    public int ETXmI;
    public final /* synthetic */ UI_un0 K9OlLG;
    public boolean LyrUgTu;
    public IOException QVd7WzeM;
    public volatile boolean wZgCypW;
    public Thread yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public iVNFQzFR(UI_un0 un0Var, Looper looper, l62 l62Var, p62 p62Var, long j) {
        super(looper);
        Objects.requireNonNull(un0Var);
        this.K9OlLG = un0Var;
        this.ADIKda = l62Var;
        this.AAWjF6fH = p62Var;
    }

    public final void f6rOkeW(boolean Ads_z) {
        this.wZgCypW = Ads_z;
        this.QVd7WzeM = null;
        if (hasMessages(1)) {
            this.LyrUgTu = true;
            removeMessages(1);
            if (!Ads_z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.LyrUgTu = true;
                    this.ADIKda.HFMOOd6dn = true;
                    Thread thread = this.yzolvGg;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (Ads_z) {
            this.K9OlLG.QVd7WzeM = null;
            SystemClock.elapsedRealtime();
            p62 p62Var = this.AAWjF6fH;
            p62Var.getClass();
            p62Var.ezDzCv6(this.ADIKda, true);
            this.AAWjF6fH = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        long min;
        p62 p62Var;
        int i;
        int i2;
        int i3;
        yykFTH yykfth;
        q9tsaq q9tsaqVar;
        int i4;
        if (this.wZgCypW) {
            return;
        }
        int i5 = message.what;
        if (i5 == 1) {
            whjgU();
            return;
        }
        if (i5 == 4) {
            throw ((Error) message.obj);
        }
        UI_un0 un0Var = this.K9OlLG;
        un0Var.QVd7WzeM = null;
        SystemClock.elapsedRealtime();
        p62 p62Var2 = this.AAWjF6fH;
        p62Var2.getClass();
        if (this.LyrUgTu) {
            p62Var2.ezDzCv6(this.ADIKda, false);
            return;
        }
        int i6 = message.what;
        if (i6 == 2) {
            try {
                p62Var2.LyrUgTu(this.ADIKda);
                return;
            } catch (RuntimeException e) {
                EffectDef_ZbzY8.VIhQS3("Unexpected exception handling load completed", e);
                this.K9OlLG.ETXmI = new n3R36x(e);
                return;
            }
        }
        if (i6 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.QVd7WzeM = iOException;
        int i7 = this.ETXmI;
        this.ETXmI = i7 + 1;
        l62 l62Var = this.ADIKda;
        m62 m62Var = p62Var2.u7AVZt5;
        l62Var.getClass();
        Uri uri = l62Var.AAWjF6fH.f6rOkeW;
        p52 p52Var = new p52();
        String str = to0.f6rOkeW;
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof y) || (th instanceof FileNotFoundException) || (th instanceof yo1) || (th instanceof n3R36x) || ((th instanceof ui1) && ((ui1) th).ADIKda == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min(i7 * 1000, 5000);
        if (min == -9223372036854775807L) {
            yykFTH yykfth2 = UI_un0.VqSO4Lt;
            m62Var.f6rOkeW = 6;
            yykfth = yykfth2;
            p62Var = p62Var2;
        } else {
            int O6GpiiET = p62Var2.O6GpiiET();
            if (O6GpiiET > m62Var.ul9uLJUM) {
                p62Var = p62Var2;
                i = 1;
            } else {
                p62Var = p62Var2;
                i = 0;
            }
            boolean Ads_z = p62Var.nxY6Wnl || !((q9tsaqVar = p62Var.IexGxNR) == null || q9tsaqVar.f6rOkeW() == -9223372036854775807L);
            boolean z2 = p62Var.rDKpR1;
            if (!Ads_z) {
                if (!z2 || m62Var.ezDzCv6()) {
                    m62Var.l844Z = z2;
                    m62Var.whjgU = 0L;
                    O6GpiiET = 0;
                } else {
                    m62Var.f6rOkeW = 5;
                    if (m62Var.f6rOkeW == 5) {
                        if (Ads_z) {
                            i2 = 1;
                            i3 = 0;
                        } else {
                            for (t62 t62Var : p62Var.YjE2wtb2) {
                                t62Var.yzolvGg(false);
                            }
                            i3 = 0;
                            l62Var.UgSSdblux.ADIKda = 0L;
                            l62Var.ADIKda = 0L;
                            i2 = 1;
                            l62Var.pCMOplmOO = true;
                            l62Var.ETXmI = false;
                        }
                        yykfth = new yykFTH(i, min);
                        int Ads_i8 = yykfth.f6rOkeW;
                        int UI_i9 = (Ads_i8 != 0 || Ads_i8 == i2) ? i2 : i3;
                        c62 c62Var = p62Var.ETXmI;
                        c62Var.f6rOkeW(new UI_iu0(c62Var, p52Var, new mhYgwG(-1, null, to0.rGxYDgGQl(l62Var.ADIKda), to0.rGxYDgGQl(p62Var.BeCsUfuE)), iOException, UI_i9 ^ 1));
                        i4 = yykfth.f6rOkeW;
                        if (i4 != 3) {
                            un0Var.ETXmI = this.QVd7WzeM;
                            return;
                        }
                        if (i4 != 2) {
                            if (i4 == 1) {
                                this.ETXmI = 1;
                            }
                            long j = yykfth.whjgU;
                            if (j == -9223372036854775807L) {
                                j = Math.min((this.ETXmI - 1) * 1000, 5000);
                            }
                            UI_un0 un0Var2 = this.K9OlLG;
                            PoseTrack_ATPsxy9L.QsFrG(((iVNFQzFR) un0Var2.QVd7WzeM) == null ? 1 : i3);
                            un0Var2.QVd7WzeM = this;
                            if (j > 0) {
                                sendEmptyMessageDelayed(1, j);
                                return;
                            } else {
                                whjgU();
                                return;
                            }
                        }
                        return;
                    }
                    yykfth = UI_un0.K9OlLG;
                }
            }
            m62Var.ul9uLJUM = O6GpiiET;
            m62Var.f6rOkeW = 2;
            if (m62Var.f6rOkeW == 5) {
            }
        }
        i2 = 1;
        i3 = 0;
        int i82 = yykfth.f6rOkeW;
        if (i82 != 0) {
        }
        c62 c62Var2 = p62Var.ETXmI;
        c62Var2.f6rOkeW(new UI_iu0(c62Var2, p52Var, new mhYgwG(-1, null, to0.rGxYDgGQl(l62Var.ADIKda), to0.rGxYDgGQl(p62Var.BeCsUfuE)), iOException, UI_i9 ^ 1));
        i4 = yykfth.f6rOkeW;
        if (i4 != 3) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean Ads_z;
        try {
            synchronized (this) {
                Ads_z = this.LyrUgTu;
                this.yzolvGg = Thread.currentThread();
            }
            if (!Ads_z) {
                l62 l62Var = this.ADIKda;
                String simpleName = l62Var.getClass().getSimpleName();
                StringBuilder sb = new StringBuilder(simpleName.length() + 5);
                sb.append("load:");
                sb.append(simpleName);
                Trace.beginSection(sb.toString());
                try {
                    l62Var.f6rOkeW();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.yzolvGg = null;
                Thread.interrupted();
            }
            if (this.wZgCypW) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.wZgCypW) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.wZgCypW) {
                return;
            }
            EffectDef_ZbzY8.VIhQS3("Unexpected exception loading stream", e2);
            obtainMessage(3, new n3R36x(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.wZgCypW) {
                return;
            }
            EffectDef_ZbzY8.VIhQS3("OutOfMemory error loading stream", e3);
            obtainMessage(3, new n3R36x(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.wZgCypW) {
                EffectDef_ZbzY8.VIhQS3("Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }

    public final void whjgU() {
        SystemClock.elapsedRealtime();
        p62 p62Var = this.AAWjF6fH;
        p62Var.getClass();
        int i = this.ETXmI;
        l62 l62Var = this.ADIKda;
        l62Var.getClass();
        Uri uri = l62Var.AAWjF6fH.f6rOkeW;
        if (i == 0) {
            i = 0;
        }
        c62 c62Var = p62Var.ETXmI;
        c62Var.f6rOkeW(new kYvkGUN(c62Var, new p52(), new mhYgwG(-1, null, to0.rGxYDgGQl(l62Var.ADIKda), to0.rGxYDgGQl(p62Var.BeCsUfuE)), i));
        this.QVd7WzeM = null;
        UI_un0 un0Var = this.K9OlLG;
        iVNFQzFR ivnfqzfr = (iVNFQzFR) un0Var.QVd7WzeM;
        ivnfqzfr.getClass();
        ((e8Y0wrb) un0Var.AAWjF6fH).execute(ivnfqzfr);
    }
}
