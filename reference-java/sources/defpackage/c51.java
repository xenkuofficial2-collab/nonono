package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioDeviceInfo;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public final /* synthetic */ class c51 implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public c51(y41 y41Var, w42 w42Var) {
        this.ADIKda = 3;
        this.AAWjF6fH = w42Var;
        this.QVd7WzeM = y41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a1, code lost:
    
        if (UI_r6 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01aa, code lost:
    
        UI_r6 = UI_r6 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ab, code lost:
    
        ((java.lang.Runnable) r13.AAWjF6fH).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01ba, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bc, code lost:
    
        r7 = defpackage.k81.LyrUgTu.whjgU();
        r8 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf((java.lang.Runnable) r13.AAWjF6fH);
        r11 = new java.lang.StringBuilder(r0.length() + 35);
        r11.append("Exception while executing runnable ");
        r11.append(r0);
        r7.logp(r8, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r11.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e8, code lost:
    
        r13.AAWjF6fH = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01eb, code lost:
    
        r13.AAWjF6fH = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ed, code lost:
    
        throw r0;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bn bnVar;
        boolean Ads_z = false;
        switch (this.ADIKda) {
            case 0:
                GLRender_lv1 lv1Var = (GLRender_lv1) this.AAWjF6fH;
                pvwaZB pvwazb = (pvwaZB) this.QVd7WzeM;
                w42 w42Var = pvwazb.f6rOkeW;
                Context context = (Context) lv1Var.AAWjF6fH;
                String string = GLRender_lv1.jFnKp(context).getString("app_set_id", null);
                long j = GLRender_lv1.jFnKp(context).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (string == null || System.currentTimeMillis() > j2) {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String valueOf = String.valueOf(context.getPackageName());
                            if (valueOf.length() != 0) {
                                "Failed to store app set ID generated for App ".concat(valueOf);
                            }
                            throw new cu1("Failed to store the app set ID.");
                        }
                        GLRender_lv1.HyZdy(context);
                        if (!context.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String valueOf2 = String.valueOf(context.getPackageName());
                            if (valueOf2.length() != 0) {
                                "Failed to store app set ID creation time for App ".concat(valueOf2);
                            }
                            throw new cu1("Failed to store the app set ID creation time.");
                        }
                    } catch (cu1 e) {
                        w42Var.LyrUgTu(e);
                        return;
                    }
                } else {
                    try {
                        GLRender_lv1.HyZdy(context);
                    } catch (cu1 e2) {
                        w42Var.LyrUgTu(e2);
                        return;
                    }
                }
                pvwazb.f6rOkeW(new sIi4PQFt(string, 1));
                return;
            case 1:
                boolean z2 = false;
                while (true) {
                    try {
                        try {
                            k81 k81Var = (k81) this.QVd7WzeM;
                            synchronized (k81Var.AAWjF6fH) {
                                if (!Ads_z) {
                                    if (k81Var.yzolvGg != 4) {
                                        k81Var.QVd7WzeM++;
                                        k81Var.yzolvGg = 4;
                                    }
                                }
                                Runnable runnable = (Runnable) k81Var.AAWjF6fH.poll();
                                this.AAWjF6fH = runnable;
                                if (runnable == null) {
                                    ((k81) this.QVd7WzeM).yzolvGg = 1;
                                    break;
                                }
                            }
                            if (!z2) {
                                return;
                            }
                            Ads_z = true;
                        } catch (Error e3) {
                            k81 k81Var2 = (k81) this.QVd7WzeM;
                            synchronized (k81Var2.AAWjF6fH) {
                                k81Var2.yzolvGg = 1;
                                throw e3;
                            }
                        }
                    } finally {
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                return;
            case 2:
                ((UI_qPOQV9uC) ((Graphics_dm) this.AAWjF6fH).QVd7WzeM).AAWjF6fH.getWindow().setBackgroundDrawable((BitmapDrawable) this.QVd7WzeM);
                return;
            case 3:
                y41 y41Var = (y41) this.QVd7WzeM;
                synchronized (y41Var.QVd7WzeM) {
                    try {
                        m6fd1 m6fd1Var = (m6fd1) y41Var.ETXmI;
                        if (m6fd1Var != null) {
                            m6fd1Var.UgSSdblux(((w42) this.AAWjF6fH).pCMOplmOO());
                        }
                    } finally {
                    }
                }
                return;
            case 4:
                ((MediaCodec_p02) this.AAWjF6fH).ETXmI.reportNetworkEvent((NetworkEvent) this.QVd7WzeM);
                return;
            case 5:
                ((MediaCodec_p02) this.AAWjF6fH).ETXmI.reportTrackChangeEvent((TrackChangeEvent) this.QVd7WzeM);
                return;
            case 6:
                ((MediaCodec_p02) this.AAWjF6fH).ETXmI.reportPlaybackErrorEvent((PlaybackErrorEvent) this.QVd7WzeM);
                return;
            case 7:
                c62 c62Var = (c62) this.AAWjF6fH;
                at1 at1Var = (at1) this.QVd7WzeM;
                c62Var.getClass();
                String str = to0.f6rOkeW;
                ((su1) c62Var.whjgU).ADIKda.BeCsUfuE.LyrUgTu(at1Var);
                return;
            case 8:
                okjsXjq8 okjsxjq8 = (okjsXjq8) this.AAWjF6fH;
                ((ft0) this.QVd7WzeM).f6rOkeW();
                okjsxjq8.AAWjF6fH();
                return;
            case 9:
                UI_ktUO5n5xH ktuo5n5xh = (UI_ktUO5n5xH) this.AAWjF6fH;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.QVd7WzeM;
                if (((z22) ktuo5n5xh.yzolvGg) == null || (bnVar = ((p32) ((UI_c30) ktuo5n5xh.QVd7WzeM).AAWjF6fH).UgSSdblux) == null || audioDeviceInfo.equals((AudioDeviceInfo) bnVar.qLct9R1Ik)) {
                    return;
                }
                bnVar.qLct9R1Ik = audioDeviceInfo;
                Context context2 = (Context) bnVar.QVd7WzeM;
                kz kzVar = (kz) bnVar.rj2oTU;
                List VqSO4Lt = bnVar.VqSO4Lt();
                l51 l51Var = u02.l844Z;
                bnVar.qLct9R1Ik(u02.f6rOkeW(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), kzVar, audioDeviceInfo, VqSO4Lt));
                return;
            case 10:
                MediaCodec_z42 z42Var = (MediaCodec_z42) this.AAWjF6fH;
                z42Var.jFnKp.set(z42Var.wZgCypW((ax1) this.QVd7WzeM, z42Var.rDKpR1, 0));
                return;
            case 11:
                tdjJqA9 tdjjqa9 = (tdjJqA9) this.AAWjF6fH;
                Bundle bundle = (Bundle) this.QVd7WzeM;
                try {
                    z41 z41Var = (z41) ((IInterface) tdjjqa9.whjgU.rj2oTU);
                    if (z41Var == null) {
                        return;
                    }
                    bwXgxUG bwxgxug = tdjjqa9.ul9uLJUM;
                    nj0 nj0Var = (nj0) z41Var;
                    Parcel rinpGNjq6 = nj0Var.rinpGNjq6();
                    int i = yl.f6rOkeW;
                    rinpGNjq6.writeInt(1);
                    bundle.writeToParcel(rinpGNjq6, 0);
                    if (bwxgxug == null) {
                        rinpGNjq6.writeStrongBinder(null);
                    } else {
                        rinpGNjq6.writeStrongBinder(bwxgxug);
                    }
                    nj0Var.oi1me3gJ(rinpGNjq6, 4);
                    return;
                } catch (DeadObjectException | RemoteException unused) {
                    return;
                }
            default:
                p62 p62Var = (p62) this.AAWjF6fH;
                q9tsaq q9tsaqVar = (q9tsaq) this.QVd7WzeM;
                p62Var.IexGxNR = p62Var.efpUr == null ? q9tsaqVar : new jv67WtL(-9223372036854775807L, 0L);
                p62Var.BeCsUfuE = q9tsaqVar.f6rOkeW();
                if (!p62Var.nxY6Wnl && q9tsaqVar.f6rOkeW() == -9223372036854775807L) {
                    Ads_z = true;
                }
                p62Var.jFnKp = Ads_z;
                p62Var.HyZdy = true == Ads_z ? 7 : 1;
                if (p62Var.rDKpR1) {
                    p62Var.LyrUgTu.rj2oTU(p62Var.BeCsUfuE, q9tsaqVar, Ads_z);
                    return;
                } else {
                    p62Var.rj2oTU();
                    return;
                }
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 1:
                Runnable runnable = (Runnable) this.AAWjF6fH;
                if (runnable != null) {
                    String obj = runnable.toString();
                    return lwH0w.LyrUgTu("SequentialExecutorWorker{running=", obj, "}", new StringBuilder(obj.length() + 34));
                }
                int i = ((k81) this.QVd7WzeM).yzolvGg;
                String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE";
                return lwH0w.LyrUgTu("SequentialExecutorWorker{state=", str, "}", new StringBuilder(str.length() + 32));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c51(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ c51(k81 k81Var) {
        this.ADIKda = 1;
        this.QVd7WzeM = k81Var;
    }
}
