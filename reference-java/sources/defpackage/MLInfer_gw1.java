package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class MLInfer_gw1 extends UI_wm1 {
    public static final /* synthetic */ int OR3ZV9Ue = 0;
    public final kz A05T2PMh;
    public final Graphics_o35Jb AAWjF6fH;
    public gj0 ABtCvv;
    public final v01 BeCsUfuE;
    public boolean CaRhJh1;
    public int DeqBrqJkz;
    public final p60 ETXmI;
    public final int EdgpIq;
    public int HyZdy;
    public final UI_SfPYoFu IexGxNR;
    public final ss89Nh JDp16;
    public boolean Je7HgT;
    public final MediaCodec_z42[] K9OlLG;
    public final ArrayList LjzdkTaiR;
    public final ry1 LyrUgTu;
    public long M2b6zB;
    public TzURBIbsr NypfFTf;
    public final MLInfer_uJAF4F Nz1TwXGk;
    public final kc0 O6GpiiET;
    public final o2 QVd7WzeM;
    public final int QsFrG;
    public Surface UhKhm3qDn;
    public float VIhQS3;
    public final nMQlWfB VqSO4Lt;
    public long WfEYtijf;
    public final su1 YjE2wtb2;
    public final O2Vci efpUr;
    public final Graphics_YAHK1u j8bBm6Bc;
    public final v01 jFnKp;
    public final boolean kYyJL6z;
    public final long lfEweIeJ;
    public w62 nATouEU;
    public final boolean nRQYckxJL;
    public final Looper nccOKIk2y;
    public boolean nxY6Wnl;
    public dy1 oi1me3gJ;
    public final rm0 qLct9R1Ik;
    public final pR1mssnZ rDKpR1;
    public final MediaCodec_yw1 rGxYDgGQl;
    public TzURBIbsr rinpGNjq6;
    public final l10 rj2oTU;
    public int tGbU5au;
    public final MLInfer_a02 u7AVZt5;
    public o2 udFZ2CUi;
    public final a7 v1apS;
    public boolean vm8bbaTX;
    public final py1 vnhhF08tq;
    public Object w1oFEcp8;
    public final MediaCodec_NjLMM wDcZsq;
    public final Timeline_t78RT wG8XtF;
    public final MediaCodec_z42[] wZgCypW;
    public final Context yzolvGg;

    static {
        rLT2732.f6rOkeW("media3.exoplayer");
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MLInfer_gw1(gu1 gu1Var, ry1 ry1Var) {
        super(10);
        gu1 gu1Var2;
        Handler.Callback callback;
        Looper looper = gu1Var.pCMOplmOO;
        this.ETXmI = new p60();
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = to0.f6rOkeW;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 31 + String.valueOf(str).length() + 1);
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [AndroidXMedia3/1.11.0] [");
            sb.append(str);
            sb.append("]");
            EffectDef_ZbzY8.UhKhm3qDn(sb.toString());
            Context context = gu1Var.f6rOkeW;
            Timeline_t78RT t78rt = gu1Var.whjgU;
            this.yzolvGg = context.getApplicationContext();
            this.u7AVZt5 = new MLInfer_a02(t78rt);
            this.QsFrG = gu1Var.ADIKda;
            this.A05T2PMh = gu1Var.AAWjF6fH;
            this.EdgpIq = gu1Var.QVd7WzeM;
            this.Je7HgT = false;
            this.lfEweIeJ = gu1Var.K9OlLG;
            su1 su1Var = new su1(this);
            this.YjE2wtb2 = su1Var;
            this.wDcZsq = new MediaCodec_NjLMM(1);
            Handler handler = new Handler(looper);
            Billing_jm jmVar = gu1Var.ezDzCv6;
            int i = gu1.efpUr;
            this.wZgCypW = ((UI_ld9AgrP2i) jmVar.AAWjF6fH).qLct9R1Ik(handler, su1Var, su1Var);
            this.K9OlLG = new MediaCodec_z42[2];
            int i2 = 0;
            while (true) {
                MediaCodec_z42[] z42VarArr = this.K9OlLG;
                int length = z42VarArr.length;
                if (i2 >= 2) {
                    break;
                }
                MediaCodec_z42 z42Var = this.wZgCypW[i2];
                z42VarArr[i2] = null;
                i2++;
            }
            nMQlWfB nmqlwfb = (nMQlWfB) gu1Var.l844Z.mo308f6rOkeW();
            this.VqSO4Lt = nmqlwfb;
            gu1Var.ul9uLJUM.mo308f6rOkeW();
            O2Vci o2Vci = (O2Vci) gu1Var.HFMOOd6dn.mo308f6rOkeW();
            this.efpUr = o2Vci;
            this.kYyJL6z = gu1Var.ETXmI;
            qy1 qy1Var = gu1Var.yzolvGg;
            this.vnhhF08tq = gu1Var.LyrUgTu;
            this.nccOKIk2y = looper;
            this.wG8XtF = t78rt;
            this.LyrUgTu = ry1Var;
            this.WfEYtijf = -9223372036854775807L;
            this.O6GpiiET = new kc0(new CopyOnWriteArraySet(), looper, looper.getThread(), t78rt, new bb1(this), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.LjzdkTaiR = new ArrayList();
            this.nATouEU = new w62();
            int length2 = this.wZgCypW.length;
            Graphics_o35Jb o35jb = new Graphics_o35Jb(new ly1[2], new LyWrbTPVj[2], cf.whjgU, null);
            this.AAWjF6fH = o35jb;
            this.v1apS = new a7();
            q1 q1Var = new q1();
            GLRender_NOXDWhz nOXDWhz = q1Var.f6rOkeW;
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            nOXDWhz.getClass();
            int i3 = 0;
            for (int i4 = 20; i3 < i4; i4 = 20) {
                nOXDWhz.v1apS(iArr[i3]);
                i3++;
            }
            nmqlwfb.getClass();
            q1Var.f6rOkeW(29, true);
            e22 u7AVZt5 = nOXDWhz.u7AVZt5();
            this.QVd7WzeM = new o2(u7AVZt5);
            GLRender_NOXDWhz nOXDWhz2 = new q1().f6rOkeW;
            SparseBooleanArray sparseBooleanArray = u7AVZt5.f6rOkeW;
            for (int i5 = 0; i5 < sparseBooleanArray.size(); i5++) {
                PoseTrack_ATPsxy9L.WfEYtijf(i5, sparseBooleanArray.size());
                nOXDWhz2.v1apS(sparseBooleanArray.keyAt(i5));
            }
            nOXDWhz2.v1apS(4);
            nOXDWhz2.v1apS(10);
            this.udFZ2CUi = new o2(nOXDWhz2.u7AVZt5());
            this.qLct9R1Ik = t78rt.nATouEU(looper, null);
            l10 l10Var = new l10(19, this);
            this.rj2oTU = l10Var;
            this.oi1me3gJ = dy1.f6rOkeW(o35jb);
            this.u7AVZt5.wG8XtF(ry1Var, looper);
            final s02 s02Var = new s02(gu1Var.LjzdkTaiR);
            MediaCodec_yw1 yw1Var = new MediaCodec_yw1(this.yzolvGg, this.wZgCypW, this.K9OlLG, nmqlwfb, o35jb, (cx1) gu1Var.UgSSdblux.mo308f6rOkeW(), o2Vci, this.u7AVZt5, qy1Var, gu1Var.nccOKIk2y, gu1Var.wZgCypW, gu1Var.kYyJL6z, looper, t78rt, l10Var, s02Var, gu1Var.u7AVZt5);
            Looper looper2 = yw1Var.VqSO4Lt;
            rm0 rm0Var = yw1Var.wZgCypW;
            this.rGxYDgGQl = yw1Var;
            this.VIhQS3 = 1.0f;
            TzURBIbsr tzURBIbsr = TzURBIbsr.YjE2wtb2;
            this.NypfFTf = tzURBIbsr;
            this.rinpGNjq6 = tzURBIbsr;
            this.tGbU5au = -1;
            DataModel_o31 o31Var = tz.f6rOkeW;
            this.nRQYckxJL = true;
            MLInfer_a02 a02Var = this.u7AVZt5;
            a02Var.getClass();
            this.O6GpiiET.f6rOkeW(a02Var);
            Handler handler2 = new Handler(looper);
            MLInfer_a02 a02Var2 = this.u7AVZt5;
            o2Vci.getClass();
            a02Var2.getClass();
            Ads_rg0 rg0Var = o2Vci.QVd7WzeM;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) rg0Var.AAWjF6fH;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                W2zr6Vu w2zr6Vu = (W2zr6Vu) it.next();
                if (w2zr6Vu.whjgU == a02Var2) {
                    w2zr6Vu.ezDzCv6 = true;
                    copyOnWriteArrayList.remove(w2zr6Vu);
                }
            }
            ((CopyOnWriteArrayList) rg0Var.AAWjF6fH).add(new W2zr6Vu(handler2, a02Var2));
            copyOnWriteArraySet.add(this.YjE2wtb2);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 31) {
                final Context context2 = this.yzolvGg;
                gu1Var2 = gu1Var;
                final boolean Ads_z = gu1Var2.O6GpiiET;
                callback = null;
                t78rt.nATouEU(looper2, null).HFMOOd6dn(new Runnable() { // from class: ku1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaCodec_p02 p02Var;
                        PlaybackSession createPlaybackSession;
                        LogSessionId sessionId;
                        boolean equals;
                        LogSessionId unused;
                        Context context3 = context2;
                        MediaMetricsManager ADIKda = drwz0HZ.ADIKda(context3.getSystemService("media_metrics"));
                        if (ADIKda == null) {
                            p02Var = null;
                        } else {
                            createPlaybackSession = ADIKda.createPlaybackSession();
                            p02Var = new MediaCodec_p02(context3, createPlaybackSession);
                        }
                        if (p02Var == null) {
                            EffectDef_ZbzY8.EdgpIq("MediaMetricsService unavailable.");
                            return;
                        }
                        if (Ads_z) {
                            this.A18VK(p02Var);
                        }
                        s02 s02Var2 = s02Var;
                        sessionId = p02Var.ETXmI.getSessionId();
                        synchronized (s02Var2) {
                            l10 l10Var2 = s02Var2.whjgU;
                            if (l10Var2 == null) {
                                throw null;
                            }
                            LogSessionId logSessionId = (LogSessionId) l10Var2.AAWjF6fH;
                            unused = LogSessionId.LOG_SESSION_ID_NONE;
                            equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                            PoseTrack_ATPsxy9L.QsFrG(equals);
                            l10Var2.AAWjF6fH = sessionId;
                        }
                    }
                });
            } else {
                gu1Var2 = gu1Var;
                callback = null;
            }
            zk zkVar = new zk(18, this);
            Graphics_YAHK1u yAHK1u = new Graphics_YAHK1u();
            yAHK1u.whjgU = t78rt.nATouEU(looper2, callback);
            yAHK1u.ezDzCv6 = t78rt.nATouEU(looper, callback);
            yAHK1u.l844Z = 0;
            yAHK1u.UgSSdblux = 0;
            yAHK1u.ul9uLJUM = zkVar;
            this.j8bBm6Bc = yAHK1u;
            Net_rs0 rs0Var = new Net_rs0(14, this);
            rm0 rm0Var2 = (rm0) yAHK1u.whjgU;
            if (rm0Var2.f6rOkeW.getLooper().getThread().isAlive()) {
                rm0Var2.HFMOOd6dn(rs0Var);
            }
            QU1NFV qu1nfv = new QU1NFV(29);
            context.getApplicationContext();
            t78rt.nATouEU(looper2, callback);
            new YBWyI1m(qu1nfv, t78rt.nATouEU(looper, callback));
            boolean z2 = (gu1Var2.qLct9R1Ik == Integer.MAX_VALUE || gu1Var2.rj2oTU == Integer.MAX_VALUE) ? false : true;
            ss89Nh ss89nh = new ss89Nh(context, looper2, t78rt);
            this.JDp16 = ss89nh;
            if (ss89nh.QVd7WzeM != z2) {
                ss89nh.QVd7WzeM = z2;
                ss89nh.l844Z(z2, ss89nh.ETXmI);
            }
            pR1mssnZ pr1mssnz = new pR1mssnZ(4);
            context.getApplicationContext();
            t78rt.nATouEU(looper2, callback);
            t78rt.nATouEU(Looper.getMainLooper(), callback);
            this.rDKpR1 = pr1mssnz;
            int i7 = vw1.f6rOkeW;
            zi ziVar = zi.ul9uLJUM;
            this.ABtCvv = gj0.ezDzCv6;
            this.IexGxNR = i6 >= 34 ? new UI_SfPYoFu(this, context) : callback;
            this.BeCsUfuE = new v01(this);
            this.jFnKp = new v01(this);
            this.Nz1TwXGk = new MLInfer_uJAF4F(this, this.YjE2wtb2, t78rt, gu1Var2.VqSO4Lt, gu1Var2.qLct9R1Ik, gu1Var2.rj2oTU, gu1Var2.rGxYDgGQl);
            rm0Var.ezDzCv6(38, this.vnhhF08tq).f6rOkeW();
            kz kzVar = this.A05T2PMh;
            Handler handler3 = rm0Var.f6rOkeW;
            nm0 ADIKda = rm0.ADIKda();
            ADIKda.f6rOkeW = handler3.obtainMessage(31, 0, 0, kzVar);
            ADIKda.f6rOkeW();
            aAVitH(1, 3, this.A05T2PMh);
            aAVitH(2, 4, Integer.valueOf(this.EdgpIq));
            aAVitH(2, 5, 0);
            aAVitH(1, 9, Boolean.valueOf(this.Je7HgT));
            aAVitH(6, 8, this.wDcZsq);
            aAVitH(-1, 16, Integer.valueOf(this.QsFrG));
            this.ETXmI.f6rOkeW();
        } catch (Throwable th) {
            this.ETXmI.f6rOkeW();
            throw th;
        }
    }

    public static long H1QG77gck(dy1 dy1Var) {
        o7 o7Var = new o7();
        a7 a7Var = new a7();
        g8 g8Var = dy1Var.f6rOkeW;
        g8Var.wZgCypW(dy1Var.whjgU.f6rOkeW, a7Var);
        long j = dy1Var.ezDzCv6;
        if (j != -9223372036854775807L) {
            return j;
        }
        g8Var.whjgU(a7Var.ezDzCv6, o7Var, 0L).getClass();
        return 0L;
    }

    public static dy1 b8aw51l(dy1 dy1Var, int i) {
        dy1 ul9uLJUM = dy1Var.ul9uLJUM(i);
        return (i == 1 || i == 4) ? ul9uLJUM.UgSSdblux(false) : ul9uLJUM;
    }

    public final void A18VK(wy1 wy1Var) {
        this.u7AVZt5.UgSSdblux.f6rOkeW(wy1Var);
    }

    public final void E9Jdjt(rs rsVar) {
        QEqajtNvz();
        this.u7AVZt5.UgSSdblux.whjgU(rsVar);
    }

    public final int IBQujCqNK() {
        QEqajtNvz();
        if (mTwSo6MX3()) {
            return this.oi1me3gJ.whjgU.ezDzCv6;
        }
        return -1;
    }

    public final void ISKYepzJ() {
        String str;
        boolean Ads_z;
        Context context;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = to0.f6rOkeW;
        HashSet hashSet = rLT2732.f6rOkeW;
        synchronized (rLT2732.class) {
            str = rLT2732.whjgU;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 34 + String.valueOf(str2).length() + 3 + String.valueOf(str).length() + 1);
        x81uH1X.O6GpiiET(sb, "Release ", hexString, " [AndroidXMedia3/1.11.0] [", str2);
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        EffectDef_ZbzY8.UhKhm3qDn(sb.toString());
        QEqajtNvz();
        this.JDp16.whjgU(false);
        pR1mssnZ pr1mssnz = this.rDKpR1;
        if (pr1mssnz.AAWjF6fH) {
            pr1mssnz.AAWjF6fH = false;
        }
        UI_SfPYoFu sfPYoFu = this.IexGxNR;
        if (sfPYoFu != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) sfPYoFu.AAWjF6fH).get()) != null) {
            context.unregisterDeviceIdChangeListener((cw1) sfPYoFu.QVd7WzeM);
        }
        MLInfer_uJAF4F ujaf4f = this.Nz1TwXGk;
        ((rm0) ujaf4f.LyrUgTu).f6rOkeW.removeCallbacksAndMessages(null);
        MLInfer_gw1 gw1Var = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        sj0 sj0Var = (sj0) ujaf4f.QVd7WzeM;
        gw1Var.QEqajtNvz();
        sj0Var.getClass();
        gw1Var.O6GpiiET.whjgU(sj0Var);
        MediaCodec_yw1 yw1Var = this.rGxYDgGQl;
        if (yw1Var.udFZ2CUi || !yw1Var.VqSO4Lt.getThread().isAlive()) {
            Ads_z = true;
        } else {
            yw1Var.udFZ2CUi = true;
            p60 p60Var = new p60();
            yw1Var.wZgCypW.ezDzCv6(7, p60Var).f6rOkeW();
            Ads_z = p60Var.ezDzCv6(yw1Var.efpUr);
        }
        if (!Ads_z) {
            kc0 kc0Var = this.O6GpiiET;
            kc0Var.ezDzCv6(10, MLInfer_gb1.wDcZsq);
            kc0Var.ul9uLJUM();
        }
        this.O6GpiiET.l844Z();
        this.qLct9R1Ik.f6rOkeW.removeCallbacksAndMessages(null);
        O2Vci o2Vci = this.efpUr;
        MLInfer_a02 a02Var = this.u7AVZt5;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) o2Vci.QVd7WzeM.AAWjF6fH;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            W2zr6Vu w2zr6Vu = (W2zr6Vu) it.next();
            if (w2zr6Vu.whjgU == a02Var) {
                w2zr6Vu.ezDzCv6 = true;
                copyOnWriteArrayList.remove(w2zr6Vu);
            }
        }
        dy1 dy1Var = this.oi1me3gJ;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (dy1Var.K9OlLG) {
            dy1Var = dy1Var.ADIKda(elapsedRealtime);
        }
        this.oi1me3gJ = dy1Var;
        dy1 b8aw51l = b8aw51l(dy1Var, 1);
        this.oi1me3gJ = b8aw51l;
        dy1 HFMOOd6dn = b8aw51l.HFMOOd6dn(b8aw51l.whjgU);
        this.oi1me3gJ = HFMOOd6dn;
        HFMOOd6dn.VqSO4Lt = HFMOOd6dn.rj2oTU;
        this.oi1me3gJ.qLct9R1Ik = 0L;
        rm0 rm0Var = a02Var.pCMOplmOO;
        rm0Var.getClass();
        rm0Var.HFMOOd6dn(new Net_rs0(17, a02Var));
        Surface surface = this.UhKhm3qDn;
        if (surface != null) {
            surface.release();
            this.UhKhm3qDn = null;
        }
        DataModel_o31 o31Var = tz.f6rOkeW;
        this.CaRhJh1 = true;
        if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
            return;
        }
        dy1 dy1Var2 = this.oi1me3gJ;
        boolean z2 = dy1Var2.f6rOkeW.l844Z(dy1Var2.whjgU.f6rOkeW) != -1;
        Locale locale = Locale.US;
        dy1 dy1Var3 = this.oi1me3gJ;
        PoseTrack_ATPsxy9L.rinpGNjq6(String.format(locale, "periodUid %s not found in timeline %s with size %d", dy1Var3.whjgU.f6rOkeW, dy1Var3.f6rOkeW.getClass().getName(), Integer.valueOf(this.oi1me3gJ.f6rOkeW.f6rOkeW())), z2);
    }

    public final int JYMJURE(dy1 dy1Var) {
        g8 g8Var = dy1Var.f6rOkeW;
        return g8Var.HFMOOd6dn() ? this.tGbU5au : g8Var.wZgCypW(dy1Var.whjgU.f6rOkeW, this.v1apS).ezDzCv6;
    }

    public final Pair OgsYTs(g8 g8Var, int i, long j) {
        if (g8Var.HFMOOd6dn()) {
            this.tGbU5au = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.M2b6zB = j;
            return null;
        }
        if (i == -1 || i >= g8Var.f6rOkeW()) {
            i = g8Var.QVd7WzeM(false);
            g8Var.whjgU(i, (o7) this.ADIKda, 0L).getClass();
            j = to0.rGxYDgGQl(0L);
        }
        return g8Var.yzolvGg((o7) this.ADIKda, this.v1apS, i, to0.O6GpiiET(j));
    }

    public final long OpqCGLpaz() {
        QEqajtNvz();
        return to0.rGxYDgGQl(cj4w5rcop(this.oi1me3gJ));
    }

    public final void Q6NpCu(Surface surface) {
        Object obj = this.w1oFEcp8;
        boolean Ads_z = false;
        boolean z2 = true;
        if (obj != null && obj != surface) {
            Ads_z = true;
        }
        long j = Ads_z ? this.lfEweIeJ : -9223372036854775807L;
        MediaCodec_yw1 yw1Var = this.rGxYDgGQl;
        if (!yw1Var.udFZ2CUi && yw1Var.VqSO4Lt.getThread().isAlive()) {
            p60 p60Var = new p60();
            yw1Var.wZgCypW.ezDzCv6(30, new Pair(surface, p60Var)).f6rOkeW();
            if (j != -9223372036854775807L) {
                z2 = p60Var.ezDzCv6(j);
            }
        }
        if (Ads_z) {
            Object obj2 = this.w1oFEcp8;
            Surface surface2 = this.UhKhm3qDn;
            if (obj2 == surface2) {
                surface2.release();
                this.UhKhm3qDn = null;
            }
        }
        this.w1oFEcp8 = surface;
        if (z2) {
            return;
        }
        ZvcCxQJ(ot1.f6rOkeW(new FVZOGnye("Detaching surface timed out.", 15), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
    }

    public final void QEqajtNvz() {
        this.ETXmI.whjgU();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.nccOKIk2y;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = to0.f6rOkeW;
            Locale locale = Locale.US;
            String qLct9R1Ik = cJndfciT.qLct9R1Ik("Player Net_is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.nRQYckxJL) {
                Analytics_xd5R7wH.UgSSdblux(qLct9R1Ik);
            } else {
                EffectDef_ZbzY8.ABtCvv(qLct9R1Ik, this.vm8bbaTX ? null : new IllegalStateException());
                this.vm8bbaTX = true;
            }
        }
    }

    @Override // defpackage.UI_wm1
    public final void QVd7WzeM() {
        QEqajtNvz();
    }

    public final void TgaWQ() {
        QEqajtNvz();
        ZvcCxQJ(null);
        l51 l51Var = l51.yzolvGg;
        long j = this.oi1me3gJ.rj2oTU;
        new tz(l51Var);
    }

    @Override // defpackage.UI_wm1
    public final g8 VDagiOUD() {
        QEqajtNvz();
        return this.oi1me3gJ.f6rOkeW;
    }

    public final long WEXH8() {
        QEqajtNvz();
        if (!mTwSo6MX3()) {
            g8 VDagiOUD = VDagiOUD();
            if (VDagiOUD.HFMOOd6dn()) {
                return -9223372036854775807L;
            }
            return to0.rGxYDgGQl(VDagiOUD.whjgU(vzmVbI(), (o7) this.ADIKda, 0L).AAWjF6fH);
        }
        dy1 dy1Var = this.oi1me3gJ;
        w52 w52Var = dy1Var.whjgU;
        g8 g8Var = dy1Var.f6rOkeW;
        Object obj = w52Var.f6rOkeW;
        a7 a7Var = this.v1apS;
        g8Var.wZgCypW(obj, a7Var);
        return to0.rGxYDgGQl(a7Var.whjgU(w52Var.whjgU, w52Var.ezDzCv6));
    }

    public final long WNWt17i() {
        QEqajtNvz();
        if (mTwSo6MX3()) {
            dy1 dy1Var = this.oi1me3gJ;
            return dy1Var.QVd7WzeM.equals(dy1Var.whjgU) ? to0.rGxYDgGQl(this.oi1me3gJ.VqSO4Lt) : WEXH8();
        }
        QEqajtNvz();
        if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
            return this.M2b6zB;
        }
        dy1 dy1Var2 = this.oi1me3gJ;
        long j = 0;
        if (dy1Var2.QVd7WzeM.ul9uLJUM != dy1Var2.whjgU.ul9uLJUM) {
            return to0.rGxYDgGQl(dy1Var2.f6rOkeW.whjgU(vzmVbI(), (o7) this.ADIKda, 0L).AAWjF6fH);
        }
        long j2 = dy1Var2.VqSO4Lt;
        if (this.oi1me3gJ.QVd7WzeM.whjgU()) {
            dy1 dy1Var3 = this.oi1me3gJ;
            dy1Var3.f6rOkeW.wZgCypW(dy1Var3.QVd7WzeM.f6rOkeW, this.v1apS).UgSSdblux.f6rOkeW(this.oi1me3gJ.QVd7WzeM.whjgU).getClass();
        } else {
            j = j2;
        }
        dy1 dy1Var4 = this.oi1me3gJ;
        dy1Var4.f6rOkeW.wZgCypW(dy1Var4.QVd7WzeM.f6rOkeW, this.v1apS);
        return to0.rGxYDgGQl(j);
    }

    @Override // defpackage.UI_wm1
    public final void YOD5Gbn6z(int i, long j) {
        QEqajtNvz();
        if (i == -1) {
            return;
        }
        int i2 = 1;
        PoseTrack_ATPsxy9L.IexGxNR(i >= 0);
        g8 g8Var = this.oi1me3gJ.f6rOkeW;
        if (g8Var.HFMOOd6dn() || i < g8Var.f6rOkeW()) {
            MLInfer_a02 a02Var = this.u7AVZt5;
            if (!a02Var.ADIKda) {
                ty1 rGxYDgGQl = a02Var.rGxYDgGQl();
                a02Var.ADIKda = true;
                a02Var.rj2oTU(rGxYDgGQl, -1, new xa1(28));
            }
            this.HyZdy++;
            if (mTwSo6MX3()) {
                EffectDef_ZbzY8.EdgpIq("seekTo ignored because an ad Net_is playing");
                f fVar = new f(this.oi1me3gJ);
                fVar.whjgU(1);
                MLInfer_gw1 gw1Var = (MLInfer_gw1) this.rj2oTU.AAWjF6fH;
                gw1Var.qLct9R1Ik.HFMOOd6dn(new wt1(gw1Var, i2, fVar));
                return;
            }
            dy1 dy1Var = this.oi1me3gJ;
            int i3 = dy1Var.l844Z;
            if (i3 == 3 || (i3 == 4 && !g8Var.HFMOOd6dn())) {
                dy1Var = this.oi1me3gJ.ul9uLJUM(2);
            }
            int vzmVbI = vzmVbI();
            dy1 ywkS2 = ywkS2(dy1Var, g8Var, OgsYTs(g8Var, i, j));
            long O6GpiiET = to0.O6GpiiET(j);
            MediaCodec_yw1 yw1Var = this.rGxYDgGQl;
            yw1Var.getClass();
            yw1Var.wZgCypW.ezDzCv6(3, new ww1(g8Var, i, O6GpiiET)).f6rOkeW();
            rHZZw(ywkS2, 0, true, 1, cj4w5rcop(ywkS2), vzmVbI);
        }
    }

    public final void ZvcCxQJ(ot1 ot1Var) {
        dy1 dy1Var = this.oi1me3gJ;
        dy1 HFMOOd6dn = dy1Var.HFMOOd6dn(dy1Var.whjgU);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (HFMOOd6dn.K9OlLG) {
            HFMOOd6dn = HFMOOd6dn.ADIKda(elapsedRealtime);
        }
        HFMOOd6dn.VqSO4Lt = HFMOOd6dn.rj2oTU;
        HFMOOd6dn.qLct9R1Ik = 0L;
        dy1 b8aw51l = b8aw51l(HFMOOd6dn, 1);
        if (ot1Var != null) {
            b8aw51l = b8aw51l.l844Z(ot1Var);
        }
        this.HyZdy++;
        this.rGxYDgGQl.wZgCypW.whjgU(6).f6rOkeW();
        rHZZw(b8aw51l, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void aAVitH(int i, int i2, Object obj) {
        MediaCodec_yw1 yw1Var;
        MediaCodec_z42[] z42VarArr = this.wZgCypW;
        int length = z42VarArr.length;
        int i3 = 0;
        while (true) {
            yw1Var = this.rGxYDgGQl;
            if (i3 >= 2) {
                break;
            }
            MediaCodec_z42 z42Var = z42VarArr[i3];
            if (i == -1 || z42Var.AAWjF6fH == i) {
                JYMJURE(this.oi1me3gJ);
                g8 g8Var = this.oi1me3gJ.f6rOkeW;
                gy1 gy1Var = new gy1(yw1Var, z42Var, yw1Var.VqSO4Lt);
                PoseTrack_ATPsxy9L.QsFrG(!gy1Var.UgSSdblux);
                gy1Var.ezDzCv6 = i2;
                PoseTrack_ATPsxy9L.QsFrG(!gy1Var.UgSSdblux);
                gy1Var.ul9uLJUM = obj;
                gy1Var.f6rOkeW();
            }
            i3++;
        }
        MediaCodec_z42[] z42VarArr2 = this.K9OlLG;
        int length2 = z42VarArr2.length;
        for (int i4 = 0; i4 < 2; i4++) {
            MediaCodec_z42 z42Var2 = z42VarArr2[i4];
            if (z42Var2 != null && (i == -1 || z42Var2.AAWjF6fH == i)) {
                JYMJURE(this.oi1me3gJ);
                g8 g8Var2 = this.oi1me3gJ.f6rOkeW;
                gy1 gy1Var2 = new gy1(yw1Var, z42Var2, yw1Var.VqSO4Lt);
                PoseTrack_ATPsxy9L.QsFrG(!gy1Var2.UgSSdblux);
                gy1Var2.ezDzCv6 = i2;
                PoseTrack_ATPsxy9L.QsFrG(!gy1Var2.UgSSdblux);
                gy1Var2.ul9uLJUM = obj;
                gy1Var2.f6rOkeW();
            }
        }
    }

    public final void bIrYQZnc(int i, int i2) {
        gj0 gj0Var = this.ABtCvv;
        if (i == gj0Var.f6rOkeW && i2 == gj0Var.whjgU) {
            return;
        }
        this.ABtCvv = new gj0(i, i2);
        xa1 xa1Var = new xa1(i, i2);
        kc0 kc0Var = this.O6GpiiET;
        kc0Var.ezDzCv6(24, xa1Var);
        kc0Var.ul9uLJUM();
        aAVitH(2, 14, new gj0(i, i2));
    }

    public final long cj4w5rcop(dy1 dy1Var) {
        g8 g8Var = dy1Var.f6rOkeW;
        if (g8Var.HFMOOd6dn()) {
            return to0.O6GpiiET(this.M2b6zB);
        }
        long AAWjF6fH = dy1Var.K9OlLG ? dy1Var.AAWjF6fH(SystemClock.elapsedRealtime()) : dy1Var.rj2oTU;
        if (dy1Var == this.oi1me3gJ) {
            long j = this.WfEYtijf;
            if (j == -9223372036854775807L || AAWjF6fH >= j) {
                this.WfEYtijf = AAWjF6fH;
            } else {
                AAWjF6fH = j;
            }
        }
        w52 w52Var = dy1Var.whjgU;
        if (w52Var.whjgU()) {
            return AAWjF6fH;
        }
        g8Var.wZgCypW(w52Var.f6rOkeW, this.v1apS);
        return AAWjF6fH;
    }

    @Override // defpackage.UI_wm1
    public final int cjTGaAf() {
        QEqajtNvz();
        return this.oi1me3gJ.LyrUgTu;
    }

    @Override // defpackage.UI_wm1
    public final boolean czBZ9f() {
        QEqajtNvz();
        return this.oi1me3gJ.ETXmI;
    }

    public final int g3Qmkc9() {
        QEqajtNvz();
        if (!this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
            dy1 dy1Var = this.oi1me3gJ;
            return dy1Var.f6rOkeW.l844Z(dy1Var.whjgU.f6rOkeW);
        }
        int i = this.tGbU5au;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final long hI1BdXh() {
        QEqajtNvz();
        return to0.rGxYDgGQl(this.oi1me3gJ.qLct9R1Ik);
    }

    @Override // defpackage.UI_wm1
    public final void jiev3() {
        QEqajtNvz();
    }

    @Override // defpackage.UI_wm1
    public final int jtb1B() {
        QEqajtNvz();
        return this.oi1me3gJ.l844Z;
    }

    public final boolean mTwSo6MX3() {
        QEqajtNvz();
        return this.oi1me3gJ.whjgU.whjgU();
    }

    public final long qoO48dx(dy1 dy1Var) {
        long rGxYDgGQl = to0.rGxYDgGQl(0L);
        w52 w52Var = dy1Var.whjgU;
        if (!w52Var.whjgU()) {
            return to0.rGxYDgGQl(cj4w5rcop(dy1Var));
        }
        g8 g8Var = dy1Var.f6rOkeW;
        g8Var.wZgCypW(w52Var.f6rOkeW, this.v1apS);
        long j = dy1Var.ezDzCv6;
        if (j != -9223372036854775807L) {
            return to0.rGxYDgGQl(j) + rGxYDgGQl;
        }
        g8Var.whjgU(JYMJURE(dy1Var), (o7) this.ADIKda, 0L).getClass();
        return rGxYDgGQl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r7 == false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x05c2 A[LOOP:0: B:121:0x05bc->B:123:0x05c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0603 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x060f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0627 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0635 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04e1  */
    /* JADX WARN: Type inference failed for: r13v6, types: [ss89Nh] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [int] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.util.SparseBooleanArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void rHZZw(final dy1 dy1Var, int i, boolean Ads_z, int i2, long j, int i3) {
        g8 g8Var;
        g8 g8Var2;
        int i4;
        Pair pair;
        int i5;
        boolean booleanValue;
        ufeb9o ufeb9oVar;
        List list;
        int i6;
        g8 VDagiOUD;
        TzURBIbsr tzURBIbsr;
        int i7;
        pR1mssnZ pr1mssnz;
        ?? r13;
        int jtb1B;
        boolean czBZ9f;
        boolean z2;
        int Ads_i8;
        boolean z3;
        final int UI_i9;
        ot1 ot1Var;
        ot1 ot1Var2;
        Graphics_o35Jb o35jb;
        Graphics_o35Jb o35jb2;
        o2 o2Var;
        ry1 ry1Var;
        g8 VDagiOUD2;
        boolean Ads_z4;
        boolean z5;
        g8 VDagiOUD3;
        int i10;
        boolean z6;
        g8 VDagiOUD4;
        boolean z7;
        boolean z8;
        g8 VDagiOUD5;
        boolean z9;
        boolean z10;
        boolean HFMOOd6dn;
        ?? r7;
        ?? r14;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        o2 o2Var2;
        int i14;
        int i15;
        Object obj;
        ufeb9o ufeb9oVar2;
        Object obj2;
        long j2;
        long H1QG77gck;
        int i16;
        Object obj3;
        ufeb9o ufeb9oVar3;
        Object obj4;
        int i17 = i2;
        dy1 dy1Var2 = this.oi1me3gJ;
        this.oi1me3gJ = dy1Var;
        if (!Ads_z) {
            w52 w52Var = dy1Var2.whjgU;
            w52 w52Var2 = dy1Var.whjgU;
            if (w52Var.equals(w52Var2)) {
                g8 g8Var3 = dy1Var2.f6rOkeW;
                if (!g8Var3.HFMOOd6dn()) {
                    g8 g8Var4 = dy1Var.f6rOkeW;
                    if (!g8Var4.HFMOOd6dn()) {
                        Object obj5 = w52Var.f6rOkeW;
                        a7 a7Var = this.v1apS;
                        boolean z14 = g8Var3.wZgCypW(obj5, a7Var).l844Z;
                        boolean z15 = g8Var4.wZgCypW(w52Var2.f6rOkeW, a7Var).l844Z;
                        if (z14) {
                        }
                    }
                }
                g8Var = dy1Var.f6rOkeW;
                if (!g8Var.HFMOOd6dn()) {
                    Object obj6 = dy1Var.whjgU.f6rOkeW;
                    PoseTrack_ATPsxy9L.rinpGNjq6(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", obj6, g8Var.getClass().getName(), Integer.valueOf(g8Var.f6rOkeW())), g8Var.l844Z(obj6) != -1);
                }
                g8Var2 = dy1Var2.f6rOkeW;
                boolean equals = g8Var2.equals(g8Var);
                if (!g8Var.HFMOOd6dn() && g8Var2.HFMOOd6dn()) {
                    pair = new Pair(Boolean.FALSE, -1);
                } else {
                    if (g8Var.HFMOOd6dn() != g8Var2.HFMOOd6dn()) {
                        w52 w52Var3 = dy1Var2.whjgU;
                        Object obj7 = w52Var3.f6rOkeW;
                        i4 = 0;
                        a7 a7Var2 = this.v1apS;
                        int i18 = g8Var2.wZgCypW(obj7, a7Var2).ezDzCv6;
                        o7 o7Var = (o7) this.ADIKda;
                        Object obj8 = g8Var2.whjgU(i18, o7Var, 0L).f6rOkeW;
                        w52 w52Var4 = dy1Var.whjgU;
                        if (obj8.equals(g8Var.whjgU(g8Var.wZgCypW(w52Var4.f6rOkeW, a7Var2).ezDzCv6, o7Var, 0L).f6rOkeW)) {
                            if (Ads_z && i17 == 0) {
                                if (w52Var3.ul9uLJUM < w52Var4.ul9uLJUM) {
                                    pair = new Pair(Boolean.TRUE, 0);
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            }
                            pair = new Pair(Boolean.FALSE, -1);
                        } else {
                            if (Ads_z) {
                                if (i17 == 0) {
                                    i17 = 0;
                                    i5 = 1;
                                } else if (i17 == 1) {
                                    i5 = 2;
                                }
                                pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                            }
                            if (equals) {
                                Analytics_xd5R7wH.ADIKda();
                                return;
                            } else {
                                i5 = 3;
                                pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                            }
                        }
                        booleanValue = ((Boolean) pair.first).booleanValue();
                        int intValue = ((Integer) pair.second).intValue();
                        if (booleanValue) {
                            ufeb9oVar = null;
                        } else {
                            ufeb9oVar = !g8Var.HFMOOd6dn() ? g8Var.whjgU(g8Var.wZgCypW(dy1Var.whjgU.f6rOkeW, this.v1apS).ezDzCv6, (o7) this.ADIKda, 0L).whjgU : null;
                            this.rinpGNjq6 = TzURBIbsr.YjE2wtb2;
                        }
                        if (!booleanValue || !dy1Var2.AAWjF6fH.equals(dy1Var.AAWjF6fH)) {
                            kLzv3a0 f6rOkeW = this.rinpGNjq6.f6rOkeW();
                            list = dy1Var.AAWjF6fH;
                            for (i6 = i4; i6 < list.size(); i6++) {
                                KQeVqO kQeVqO = (KQeVqO) list.get(i6);
                                int i19 = i4;
                                while (true) {
                                    b0RV0Gzu[] b0rv0gzuArr = kQeVqO.f6rOkeW;
                                    if (i19 < b0rv0gzuArr.length) {
                                        b0rv0gzuArr[i19].f6rOkeW(f6rOkeW);
                                        i19++;
                                    }
                                }
                            }
                            this.rinpGNjq6 = new TzURBIbsr(f6rOkeW);
                        }
                        VDagiOUD = VDagiOUD();
                        if (VDagiOUD.HFMOOd6dn()) {
                            ufeb9o ufeb9oVar4 = VDagiOUD.whjgU(vzmVbI(), (o7) this.ADIKda, 0L).whjgU;
                            kLzv3a0 f6rOkeW2 = this.rinpGNjq6.f6rOkeW();
                            TzURBIbsr tzURBIbsr2 = ufeb9oVar4.ul9uLJUM;
                            if (tzURBIbsr2 != null) {
                                CharSequence charSequence = tzURBIbsr2.f6rOkeW;
                                if (charSequence != null) {
                                    f6rOkeW2.f6rOkeW = charSequence;
                                }
                                CharSequence charSequence2 = tzURBIbsr2.whjgU;
                                if (charSequence2 != null) {
                                    f6rOkeW2.whjgU = charSequence2;
                                }
                                CharSequence charSequence3 = tzURBIbsr2.ezDzCv6;
                                if (charSequence3 != null) {
                                    f6rOkeW2.ezDzCv6 = charSequence3;
                                }
                                CharSequence charSequence4 = tzURBIbsr2.ul9uLJUM;
                                if (charSequence4 != null) {
                                    f6rOkeW2.ul9uLJUM = charSequence4;
                                }
                                CharSequence charSequence5 = tzURBIbsr2.l844Z;
                                if (charSequence5 != null) {
                                    f6rOkeW2.l844Z = charSequence5;
                                }
                                byte[] bArr = tzURBIbsr2.UgSSdblux;
                                if (bArr != null) {
                                    Integer num = tzURBIbsr2.HFMOOd6dn;
                                    f6rOkeW2.UgSSdblux = (byte[]) bArr.clone();
                                    f6rOkeW2.HFMOOd6dn = num;
                                }
                                Integer num2 = tzURBIbsr2.pCMOplmOO;
                                if (num2 != null) {
                                    f6rOkeW2.pCMOplmOO = num2;
                                }
                                Integer num3 = tzURBIbsr2.ADIKda;
                                if (num3 != null) {
                                    f6rOkeW2.ADIKda = num3;
                                }
                                Integer num4 = tzURBIbsr2.AAWjF6fH;
                                if (num4 != null) {
                                    f6rOkeW2.AAWjF6fH = num4;
                                }
                                Boolean bool = tzURBIbsr2.QVd7WzeM;
                                if (bool != null) {
                                    f6rOkeW2.QVd7WzeM = bool;
                                }
                                Integer num5 = tzURBIbsr2.ETXmI;
                                if (num5 != null) {
                                    f6rOkeW2.ETXmI = num5;
                                }
                                Integer num6 = tzURBIbsr2.yzolvGg;
                                if (num6 != null) {
                                    f6rOkeW2.ETXmI = num6;
                                }
                                Integer num7 = tzURBIbsr2.LyrUgTu;
                                if (num7 != null) {
                                    f6rOkeW2.yzolvGg = num7;
                                }
                                Integer num8 = tzURBIbsr2.wZgCypW;
                                if (num8 != null) {
                                    f6rOkeW2.LyrUgTu = num8;
                                }
                                Integer num9 = tzURBIbsr2.K9OlLG;
                                if (num9 != null) {
                                    f6rOkeW2.wZgCypW = num9;
                                }
                                Integer num10 = tzURBIbsr2.VqSO4Lt;
                                if (num10 != null) {
                                    f6rOkeW2.K9OlLG = num10;
                                }
                                Integer num11 = tzURBIbsr2.qLct9R1Ik;
                                if (num11 != null) {
                                    f6rOkeW2.VqSO4Lt = num11;
                                }
                                CharSequence charSequence6 = tzURBIbsr2.rj2oTU;
                                if (charSequence6 != null) {
                                    f6rOkeW2.qLct9R1Ik = charSequence6;
                                }
                                CharSequence charSequence7 = tzURBIbsr2.rGxYDgGQl;
                                if (charSequence7 != null) {
                                    f6rOkeW2.rj2oTU = charSequence7;
                                }
                                CharSequence charSequence8 = tzURBIbsr2.O6GpiiET;
                                if (charSequence8 != null) {
                                    f6rOkeW2.rGxYDgGQl = charSequence8;
                                }
                                CharSequence charSequence9 = tzURBIbsr2.v1apS;
                                if (charSequence9 != null) {
                                    f6rOkeW2.O6GpiiET = charSequence9;
                                }
                                Integer num12 = tzURBIbsr2.LjzdkTaiR;
                                if (num12 != null) {
                                    f6rOkeW2.v1apS = num12;
                                }
                                Integer num13 = tzURBIbsr2.kYyJL6z;
                                if (num13 != null) {
                                    f6rOkeW2.LjzdkTaiR = num13;
                                }
                                CharSequence charSequence10 = tzURBIbsr2.u7AVZt5;
                                if (charSequence10 != null) {
                                    f6rOkeW2.kYyJL6z = charSequence10;
                                }
                                CharSequence charSequence11 = tzURBIbsr2.nccOKIk2y;
                                if (charSequence11 != null) {
                                    f6rOkeW2.u7AVZt5 = charSequence11;
                                }
                                Integer num14 = tzURBIbsr2.efpUr;
                                if (num14 != null) {
                                    f6rOkeW2.nccOKIk2y = num14;
                                }
                                h41 h41Var = tzURBIbsr2.wG8XtF;
                                if (!h41Var.isEmpty()) {
                                    f6rOkeW2.efpUr = h41.O6GpiiET(h41Var);
                                }
                            }
                            tzURBIbsr = new TzURBIbsr(f6rOkeW2);
                        } else {
                            tzURBIbsr = this.rinpGNjq6;
                        }
                        boolean equals2 = tzURBIbsr.equals(this.NypfFTf);
                        this.NypfFTf = tzURBIbsr;
                        int i20 = dy1Var2.ETXmI == dy1Var.ETXmI ? 1 : i4;
                        i7 = dy1Var2.l844Z == dy1Var.l844Z ? 1 : i4;
                        if (i7 == 0 || i20 != 0) {
                            pr1mssnz = this.rDKpR1;
                            r13 = this.JDp16;
                            jtb1B = jtb1B();
                            if (jtb1B != 2 || jtb1B == 3) {
                                QEqajtNvz();
                                this.oi1me3gJ.getClass();
                                r13.whjgU(czBZ9f());
                                czBZ9f = czBZ9f();
                                if (pr1mssnz.AAWjF6fH != czBZ9f) {
                                    pr1mssnz.AAWjF6fH = czBZ9f;
                                }
                            } else {
                                ?? r142 = i4;
                                r13.whjgU(r142);
                                if (pr1mssnz.AAWjF6fH) {
                                    pr1mssnz.AAWjF6fH = r142;
                                }
                            }
                        }
                        z2 = dy1Var2.HFMOOd6dn == dy1Var.HFMOOd6dn;
                        if (!equals) {
                            this.O6GpiiET.ezDzCv6(0, new xu1(dy1Var, i));
                        }
                        if (Ads_z) {
                            Ads_i8 = i20;
                            z3 = equals2;
                        } else {
                            a7 a7Var3 = new a7();
                            if (g8Var2.HFMOOd6dn()) {
                                Ads_i8 = i20;
                                z3 = equals2;
                                i14 = i3;
                                i15 = i14;
                                obj = null;
                                ufeb9oVar2 = null;
                                obj2 = null;
                            } else {
                                Object obj9 = dy1Var2.whjgU.f6rOkeW;
                                g8Var2.wZgCypW(obj9, a7Var3);
                                int DataModel_i21 = a7Var3.ezDzCv6;
                                int l844Z = g8Var2.l844Z(obj9);
                                o7 o7Var2 = (o7) this.ADIKda;
                                Ads_i8 = i20;
                                z3 = equals2;
                                obj = g8Var2.whjgU(DataModel_i21, o7Var2, 0L).f6rOkeW;
                                ufeb9oVar2 = o7Var2.whjgU;
                                obj2 = obj9;
                                i14 = DataModel_i21;
                                i15 = l844Z;
                            }
                            w52 w52Var5 = dy1Var2.whjgU;
                            if (i17 != 0) {
                                boolean whjgU = w52Var5.whjgU();
                                long j3 = dy1Var2.rj2oTU;
                                if (whjgU) {
                                    j2 = j3;
                                    H1QG77gck = H1QG77gck(dy1Var2);
                                    String str = to0.f6rOkeW;
                                    w52 w52Var6 = dy1Var2.whjgU;
                                    d5 d5Var = new d5(obj, i14, ufeb9oVar2, obj2, i15, to0.rGxYDgGQl(j2), to0.rGxYDgGQl(H1QG77gck), w52Var6.whjgU, w52Var6.ezDzCv6);
                                    int vzmVbI = vzmVbI();
                                    int g3Qmkc9 = g3Qmkc9();
                                    if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
                                    }
                                    long rGxYDgGQl = to0.rGxYDgGQl(j);
                                    if (!this.oi1me3gJ.whjgU.whjgU()) {
                                    }
                                    w52 w52Var7 = this.oi1me3gJ.whjgU;
                                    this.O6GpiiET.ezDzCv6(11, new WorkMgr_w0(i17, d5Var, new d5(obj3, vzmVbI, ufeb9oVar3, obj4, i16, rGxYDgGQl, r28, w52Var7.whjgU, w52Var7.ezDzCv6)));
                                } else {
                                    j2 = j3;
                                    H1QG77gck = j2;
                                    String str2 = to0.f6rOkeW;
                                    w52 w52Var62 = dy1Var2.whjgU;
                                    d5 d5Var2 = new d5(obj, i14, ufeb9oVar2, obj2, i15, to0.rGxYDgGQl(j2), to0.rGxYDgGQl(H1QG77gck), w52Var62.whjgU, w52Var62.ezDzCv6);
                                    int vzmVbI2 = vzmVbI();
                                    int g3Qmkc92 = g3Qmkc9();
                                    if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
                                    }
                                    long rGxYDgGQl2 = to0.rGxYDgGQl(j);
                                    if (!this.oi1me3gJ.whjgU.whjgU()) {
                                    }
                                    w52 w52Var72 = this.oi1me3gJ.whjgU;
                                    this.O6GpiiET.ezDzCv6(11, new WorkMgr_w0(i17, d5Var2, new d5(obj3, vzmVbI2, ufeb9oVar3, obj4, i16, rGxYDgGQl2, r28, w52Var72.whjgU, w52Var72.ezDzCv6)));
                                }
                            } else if (w52Var5.whjgU()) {
                                j2 = a7Var3.whjgU(w52Var5.whjgU, w52Var5.ezDzCv6);
                                H1QG77gck = H1QG77gck(dy1Var2);
                                String str22 = to0.f6rOkeW;
                                w52 w52Var622 = dy1Var2.whjgU;
                                d5 d5Var22 = new d5(obj, i14, ufeb9oVar2, obj2, i15, to0.rGxYDgGQl(j2), to0.rGxYDgGQl(H1QG77gck), w52Var622.whjgU, w52Var622.ezDzCv6);
                                int vzmVbI22 = vzmVbI();
                                int g3Qmkc922 = g3Qmkc9();
                                if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
                                    dy1 dy1Var3 = this.oi1me3gJ;
                                    Object obj10 = dy1Var3.whjgU.f6rOkeW;
                                    dy1Var3.f6rOkeW.wZgCypW(obj10, this.v1apS);
                                    int l844Z2 = this.oi1me3gJ.f6rOkeW.l844Z(obj10);
                                    g8 g8Var5 = this.oi1me3gJ.f6rOkeW;
                                    o7 o7Var3 = (o7) this.ADIKda;
                                    i16 = l844Z2;
                                    obj3 = g8Var5.whjgU(vzmVbI22, o7Var3, 0L).f6rOkeW;
                                    ufeb9oVar3 = o7Var3.whjgU;
                                    obj4 = obj10;
                                } else {
                                    i16 = g3Qmkc922;
                                    obj3 = null;
                                    ufeb9oVar3 = null;
                                    obj4 = null;
                                }
                                long rGxYDgGQl22 = to0.rGxYDgGQl(j);
                                long rGxYDgGQl3 = !this.oi1me3gJ.whjgU.whjgU() ? to0.rGxYDgGQl(H1QG77gck(this.oi1me3gJ)) : rGxYDgGQl22;
                                w52 w52Var722 = this.oi1me3gJ.whjgU;
                                this.O6GpiiET.ezDzCv6(11, new WorkMgr_w0(i17, d5Var22, new d5(obj3, vzmVbI22, ufeb9oVar3, obj4, i16, rGxYDgGQl22, rGxYDgGQl3, w52Var722.whjgU, w52Var722.ezDzCv6)));
                            } else {
                                j2 = w52Var5.l844Z != -1 ? H1QG77gck(this.oi1me3gJ) : a7Var3.ul9uLJUM;
                                H1QG77gck = j2;
                                String str222 = to0.f6rOkeW;
                                w52 w52Var6222 = dy1Var2.whjgU;
                                d5 d5Var222 = new d5(obj, i14, ufeb9oVar2, obj2, i15, to0.rGxYDgGQl(j2), to0.rGxYDgGQl(H1QG77gck), w52Var6222.whjgU, w52Var6222.ezDzCv6);
                                int vzmVbI222 = vzmVbI();
                                int g3Qmkc9222 = g3Qmkc9();
                                if (this.oi1me3gJ.f6rOkeW.HFMOOd6dn()) {
                                }
                                long rGxYDgGQl222 = to0.rGxYDgGQl(j);
                                if (!this.oi1me3gJ.whjgU.whjgU()) {
                                }
                                w52 w52Var7222 = this.oi1me3gJ.whjgU;
                                this.O6GpiiET.ezDzCv6(11, new WorkMgr_w0(i17, d5Var222, new d5(obj3, vzmVbI222, ufeb9oVar3, obj4, i16, rGxYDgGQl222, rGxYDgGQl3, w52Var7222.whjgU, w52Var7222.ezDzCv6)));
                            }
                        }
                        if (booleanValue) {
                            UI_i9 = 1;
                        } else {
                            kc0 kc0Var = this.O6GpiiET;
                            xa1 xa1Var = new xa1(ufeb9oVar, intValue);
                            UI_i9 = 1;
                            kc0Var.ezDzCv6(1, xa1Var);
                        }
                        ot1Var = dy1Var2.UgSSdblux;
                        ot1Var2 = dy1Var.UgSSdblux;
                        if (ot1Var != ot1Var2) {
                            kc0 kc0Var2 = this.O6GpiiET;
                            kc0Var2.ezDzCv6(10, new ga0() { // from class: zu1
                                @Override // defpackage.ga0
                                /* renamed from: wZgCypW */
                                public final /* synthetic */ void mo305wZgCypW(Object obj11) {
                                    int i22 = UI_i9;
                                    dy1 dy1Var4 = dy1Var;
                                    w3 w3Var = (w3) obj11;
                                    switch (i22) {
                                        case 0:
                                            int i23 = MLInfer_gw1.OR3ZV9Ue;
                                            boolean z16 = dy1Var4.ETXmI;
                                            w3Var.HFMOOd6dn();
                                            break;
                                        default:
                                            int i24 = MLInfer_gw1.OR3ZV9Ue;
                                            w3Var.CaRhJh1(dy1Var4.UgSSdblux);
                                            break;
                                    }
                                }
                            });
                            if (ot1Var2 != null) {
                                final int i22 = 0;
                                kc0Var2.ezDzCv6(10, new ga0() { // from class: uu1
                                    @Override // defpackage.ga0
                                    /* renamed from: wZgCypW */
                                    public final /* synthetic */ void mo305wZgCypW(Object obj11) {
                                        int i23 = i22;
                                        dy1 dy1Var4 = dy1Var;
                                        w3 w3Var = (w3) obj11;
                                        switch (i23) {
                                            case 0:
                                                int i24 = MLInfer_gw1.OR3ZV9Ue;
                                                w3Var.QsFrG(dy1Var4.UgSSdblux);
                                                break;
                                            default:
                                                int i25 = MLInfer_gw1.OR3ZV9Ue;
                                                b1 b1Var = dy1Var4.wZgCypW;
                                                w3Var.VqSO4Lt();
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                        o35jb = dy1Var2.ADIKda;
                        o35jb2 = dy1Var.ADIKda;
                        if (o35jb != o35jb2) {
                            nMQlWfB nmqlwfb = this.VqSO4Lt;
                            Object obj11 = o35jb2.LyrUgTu;
                            nmqlwfb.getClass();
                            this.O6GpiiET.ezDzCv6(2, new zk(17, dy1Var));
                        }
                        int i23 = 14;
                        if (!z3) {
                            this.O6GpiiET.ezDzCv6(14, new MLInfer_gb1(23, this.NypfFTf));
                        }
                        if (z2) {
                            this.O6GpiiET.ezDzCv6(3, new xu1(dy1Var));
                        }
                        if (i7 == 0 || Ads_i8 != 0) {
                            final int i24 = 0;
                            this.O6GpiiET.ezDzCv6(-1, new ga0() { // from class: zu1
                                @Override // defpackage.ga0
                                /* renamed from: wZgCypW */
                                public final /* synthetic */ void mo305wZgCypW(Object obj112) {
                                    int i222 = i24;
                                    dy1 dy1Var4 = dy1Var;
                                    w3 w3Var = (w3) obj112;
                                    switch (i222) {
                                        case 0:
                                            int i232 = MLInfer_gw1.OR3ZV9Ue;
                                            boolean z16 = dy1Var4.ETXmI;
                                            w3Var.HFMOOd6dn();
                                            break;
                                        default:
                                            int i242 = MLInfer_gw1.OR3ZV9Ue;
                                            w3Var.CaRhJh1(dy1Var4.UgSSdblux);
                                            break;
                                    }
                                }
                            });
                        }
                        if (i7 != 0) {
                            this.O6GpiiET.ezDzCv6(4, new MediaCodec_q20(i23, dy1Var));
                        }
                        if (Ads_i8 == 0 || dy1Var2.yzolvGg != dy1Var.yzolvGg) {
                            this.O6GpiiET.ezDzCv6(5, new Billing_jm(18, dy1Var));
                        }
                        if (dy1Var2.LyrUgTu != dy1Var.LyrUgTu) {
                            this.O6GpiiET.ezDzCv6(6, new UI_c30(11, dy1Var));
                        }
                        if (dy1Var2.QVd7WzeM() != dy1Var.QVd7WzeM()) {
                            this.O6GpiiET.ezDzCv6(7, new l10(20, dy1Var));
                        }
                        if (dy1Var2.wZgCypW.equals(dy1Var.wZgCypW)) {
                            final int i25 = 1;
                            this.O6GpiiET.ezDzCv6(12, new ga0() { // from class: uu1
                                @Override // defpackage.ga0
                                /* renamed from: wZgCypW */
                                public final /* synthetic */ void mo305wZgCypW(Object obj112) {
                                    int i232 = i25;
                                    dy1 dy1Var4 = dy1Var;
                                    w3 w3Var = (w3) obj112;
                                    switch (i232) {
                                        case 0:
                                            int i242 = MLInfer_gw1.OR3ZV9Ue;
                                            w3Var.QsFrG(dy1Var4.UgSSdblux);
                                            break;
                                        default:
                                            int i252 = MLInfer_gw1.OR3ZV9Ue;
                                            b1 b1Var = dy1Var4.wZgCypW;
                                            w3Var.VqSO4Lt();
                                            break;
                                    }
                                }
                            });
                        }
                        o2Var = this.udFZ2CUi;
                        ry1Var = this.LyrUgTu;
                        o2 o2Var3 = this.QVd7WzeM;
                        String str3 = to0.f6rOkeW;
                        boolean ZvcCxQJ = ry1Var.ZvcCxQJ();
                        VDagiOUD2 = ry1Var.VDagiOUD();
                        if (VDagiOUD2.HFMOOd6dn()) {
                            Ads_z4 = ZvcCxQJ;
                            if (VDagiOUD2.whjgU(ry1Var.vzmVbI(), (o7) ry1Var.ADIKda, 0L).UgSSdblux) {
                                z5 = true;
                                VDagiOUD3 = ry1Var.VDagiOUD();
                                if (VDagiOUD3.HFMOOd6dn()) {
                                    z6 = false;
                                    i10 = -1;
                                } else {
                                    int vzmVbI3 = ry1Var.vzmVbI();
                                    ry1Var.QVd7WzeM();
                                    ry1Var.jiev3();
                                    int ADIKda = VDagiOUD3.ADIKda(vzmVbI3);
                                    i10 = -1;
                                    z6 = ADIKda != -1;
                                }
                                VDagiOUD4 = ry1Var.VDagiOUD();
                                if (VDagiOUD4.HFMOOd6dn()) {
                                    z7 = false;
                                    z8 = false;
                                } else {
                                    int vzmVbI4 = ry1Var.vzmVbI();
                                    ry1Var.QVd7WzeM();
                                    ry1Var.jiev3();
                                    z7 = false;
                                    z8 = VDagiOUD4.pCMOplmOO(vzmVbI4, 0, false) != i10;
                                }
                                g8 VDagiOUD6 = ry1Var.VDagiOUD();
                                boolean z16 = (VDagiOUD6.HFMOOd6dn() && VDagiOUD6.whjgU(ry1Var.vzmVbI(), (o7) ry1Var.ADIKda, 0L).whjgU()) ? true : z7;
                                VDagiOUD5 = ry1Var.VDagiOUD();
                                if (VDagiOUD5.HFMOOd6dn()) {
                                    z9 = z5;
                                } else {
                                    z9 = z5;
                                    if (VDagiOUD5.whjgU(ry1Var.vzmVbI(), (o7) ry1Var.ADIKda, 0L).HFMOOd6dn) {
                                        z10 = true;
                                        HFMOOd6dn = ry1Var.VDagiOUD().HFMOOd6dn();
                                        q1 q1Var = new q1();
                                        r7 = o2Var3.f6rOkeW.f6rOkeW;
                                        for (r14 = z7; r14 < r7.size(); r14++) {
                                            GLRender_NOXDWhz nOXDWhz = q1Var.f6rOkeW;
                                            PoseTrack_ATPsxy9L.WfEYtijf(r14, r7.size());
                                            nOXDWhz.v1apS(r7.keyAt(r14));
                                        }
                                        boolean z17 = !Ads_z4;
                                        q1Var.f6rOkeW(4, z17);
                                        q1Var.f6rOkeW(5, (z9 || Ads_z4) ? z7 : true);
                                        q1Var.f6rOkeW(6, (z6 || Ads_z4) ? z7 : true);
                                        if (!HFMOOd6dn || (!(z6 || !z16 || z9) || Ads_z4)) {
                                            z11 = z7;
                                            i11 = 7;
                                        } else {
                                            i11 = 7;
                                            z11 = true;
                                        }
                                        q1Var.f6rOkeW(i11, z11);
                                        q1Var.f6rOkeW(8, (z8 || Ads_z4) ? z7 : true);
                                        q1Var.f6rOkeW(9, (!HFMOOd6dn || !(z8 || (z16 && z10)) || Ads_z4) ? z7 : true);
                                        q1Var.f6rOkeW(10, z17);
                                        if (z9 || Ads_z4) {
                                            z12 = z7;
                                            i12 = 11;
                                        } else {
                                            i12 = 11;
                                            z12 = true;
                                        }
                                        q1Var.f6rOkeW(i12, z12);
                                        if (z9 || Ads_z4) {
                                            z13 = z7;
                                            i13 = 12;
                                        } else {
                                            i13 = 12;
                                            z13 = true;
                                        }
                                        q1Var.f6rOkeW(i13, z13);
                                        o2Var2 = new o2(q1Var.f6rOkeW.u7AVZt5());
                                        this.udFZ2CUi = o2Var2;
                                        if (!o2Var2.equals(o2Var)) {
                                            this.O6GpiiET.ezDzCv6(13, new Ads_wa1(this));
                                        }
                                        this.O6GpiiET.ul9uLJUM();
                                        return;
                                    }
                                }
                                z10 = z7;
                                HFMOOd6dn = ry1Var.VDagiOUD().HFMOOd6dn();
                                q1 q1Var2 = new q1();
                                r7 = o2Var3.f6rOkeW.f6rOkeW;
                                while (r14 < r7.size()) {
                                }
                                boolean z172 = !Ads_z4;
                                q1Var2.f6rOkeW(4, z172);
                                q1Var2.f6rOkeW(5, (z9 || Ads_z4) ? z7 : true);
                                q1Var2.f6rOkeW(6, (z6 || Ads_z4) ? z7 : true);
                                if (HFMOOd6dn) {
                                }
                                z11 = z7;
                                i11 = 7;
                                q1Var2.f6rOkeW(i11, z11);
                                q1Var2.f6rOkeW(8, (z8 || Ads_z4) ? z7 : true);
                                q1Var2.f6rOkeW(9, (!HFMOOd6dn || !(z8 || (z16 && z10)) || Ads_z4) ? z7 : true);
                                q1Var2.f6rOkeW(10, z172);
                                if (z9) {
                                }
                                z12 = z7;
                                i12 = 11;
                                q1Var2.f6rOkeW(i12, z12);
                                if (z9) {
                                }
                                z13 = z7;
                                i13 = 12;
                                q1Var2.f6rOkeW(i13, z13);
                                o2Var2 = new o2(q1Var2.f6rOkeW.u7AVZt5());
                                this.udFZ2CUi = o2Var2;
                                if (!o2Var2.equals(o2Var)) {
                                }
                                this.O6GpiiET.ul9uLJUM();
                                return;
                            }
                        } else {
                            Ads_z4 = ZvcCxQJ;
                        }
                        z5 = false;
                        VDagiOUD3 = ry1Var.VDagiOUD();
                        if (VDagiOUD3.HFMOOd6dn()) {
                        }
                        VDagiOUD4 = ry1Var.VDagiOUD();
                        if (VDagiOUD4.HFMOOd6dn()) {
                        }
                        g8 VDagiOUD62 = ry1Var.VDagiOUD();
                        if (VDagiOUD62.HFMOOd6dn()) {
                        }
                        VDagiOUD5 = ry1Var.VDagiOUD();
                        if (VDagiOUD5.HFMOOd6dn()) {
                        }
                        z10 = z7;
                        HFMOOd6dn = ry1Var.VDagiOUD().HFMOOd6dn();
                        q1 q1Var22 = new q1();
                        r7 = o2Var3.f6rOkeW.f6rOkeW;
                        while (r14 < r7.size()) {
                        }
                        boolean z1722 = !Ads_z4;
                        q1Var22.f6rOkeW(4, z1722);
                        q1Var22.f6rOkeW(5, (z9 || Ads_z4) ? z7 : true);
                        q1Var22.f6rOkeW(6, (z6 || Ads_z4) ? z7 : true);
                        if (HFMOOd6dn) {
                        }
                        z11 = z7;
                        i11 = 7;
                        q1Var22.f6rOkeW(i11, z11);
                        q1Var22.f6rOkeW(8, (z8 || Ads_z4) ? z7 : true);
                        q1Var22.f6rOkeW(9, (!HFMOOd6dn || !(z8 || (z16 && z10)) || Ads_z4) ? z7 : true);
                        q1Var22.f6rOkeW(10, z1722);
                        if (z9) {
                        }
                        z12 = z7;
                        i12 = 11;
                        q1Var22.f6rOkeW(i12, z12);
                        if (z9) {
                        }
                        z13 = z7;
                        i13 = 12;
                        q1Var22.f6rOkeW(i13, z13);
                        o2Var2 = new o2(q1Var22.f6rOkeW.u7AVZt5());
                        this.udFZ2CUi = o2Var2;
                        if (!o2Var2.equals(o2Var)) {
                        }
                        this.O6GpiiET.ul9uLJUM();
                        return;
                    }
                    pair = new Pair(Boolean.TRUE, 3);
                }
                i4 = 0;
                booleanValue = ((Boolean) pair.first).booleanValue();
                int intValue2 = ((Integer) pair.second).intValue();
                if (booleanValue) {
                }
                if (!booleanValue) {
                }
                kLzv3a0 f6rOkeW3 = this.rinpGNjq6.f6rOkeW();
                list = dy1Var.AAWjF6fH;
                while (i6 < list.size()) {
                }
                this.rinpGNjq6 = new TzURBIbsr(f6rOkeW3);
                VDagiOUD = VDagiOUD();
                if (VDagiOUD.HFMOOd6dn()) {
                }
                boolean equals22 = tzURBIbsr.equals(this.NypfFTf);
                this.NypfFTf = tzURBIbsr;
                if (dy1Var2.ETXmI == dy1Var.ETXmI) {
                }
                if (dy1Var2.l844Z == dy1Var.l844Z) {
                }
                if (i7 == 0) {
                }
                pr1mssnz = this.rDKpR1;
                r13 = this.JDp16;
                jtb1B = jtb1B();
                if (jtb1B != 2) {
                }
                QEqajtNvz();
                this.oi1me3gJ.getClass();
                r13.whjgU(czBZ9f());
                czBZ9f = czBZ9f();
                if (pr1mssnz.AAWjF6fH != czBZ9f) {
                }
                if (dy1Var2.HFMOOd6dn == dy1Var.HFMOOd6dn) {
                }
                if (!equals) {
                }
                if (Ads_z) {
                }
                if (booleanValue) {
                }
                ot1Var = dy1Var2.UgSSdblux;
                ot1Var2 = dy1Var.UgSSdblux;
                if (ot1Var != ot1Var2) {
                }
                o35jb = dy1Var2.ADIKda;
                o35jb2 = dy1Var.ADIKda;
                if (o35jb != o35jb2) {
                }
                int i232 = 14;
                if (!z3) {
                }
                if (z2) {
                }
                if (i7 == 0) {
                }
                final int i242 = 0;
                this.O6GpiiET.ezDzCv6(-1, new ga0() { // from class: zu1
                    @Override // defpackage.ga0
                    /* renamed from: wZgCypW */
                    public final /* synthetic */ void mo305wZgCypW(Object obj112) {
                        int i222 = i242;
                        dy1 dy1Var4 = dy1Var;
                        w3 w3Var = (w3) obj112;
                        switch (i222) {
                            case 0:
                                int i2322 = MLInfer_gw1.OR3ZV9Ue;
                                boolean z162 = dy1Var4.ETXmI;
                                w3Var.HFMOOd6dn();
                                break;
                            default:
                                int i2422 = MLInfer_gw1.OR3ZV9Ue;
                                w3Var.CaRhJh1(dy1Var4.UgSSdblux);
                                break;
                        }
                    }
                });
                if (i7 != 0) {
                }
                if (Ads_i8 == 0) {
                }
                this.O6GpiiET.ezDzCv6(5, new Billing_jm(18, dy1Var));
                if (dy1Var2.LyrUgTu != dy1Var.LyrUgTu) {
                }
                if (dy1Var2.QVd7WzeM() != dy1Var.QVd7WzeM()) {
                }
                if (dy1Var2.wZgCypW.equals(dy1Var.wZgCypW)) {
                }
                o2Var = this.udFZ2CUi;
                ry1Var = this.LyrUgTu;
                o2 o2Var32 = this.QVd7WzeM;
                String str32 = to0.f6rOkeW;
                boolean ZvcCxQJ2 = ry1Var.ZvcCxQJ();
                VDagiOUD2 = ry1Var.VDagiOUD();
                if (VDagiOUD2.HFMOOd6dn()) {
                }
                z5 = false;
                VDagiOUD3 = ry1Var.VDagiOUD();
                if (VDagiOUD3.HFMOOd6dn()) {
                }
                VDagiOUD4 = ry1Var.VDagiOUD();
                if (VDagiOUD4.HFMOOd6dn()) {
                }
                g8 VDagiOUD622 = ry1Var.VDagiOUD();
                if (VDagiOUD622.HFMOOd6dn()) {
                }
                VDagiOUD5 = ry1Var.VDagiOUD();
                if (VDagiOUD5.HFMOOd6dn()) {
                }
                z10 = z7;
                HFMOOd6dn = ry1Var.VDagiOUD().HFMOOd6dn();
                q1 q1Var222 = new q1();
                r7 = o2Var32.f6rOkeW.f6rOkeW;
                while (r14 < r7.size()) {
                }
                boolean z17222 = !Ads_z4;
                q1Var222.f6rOkeW(4, z17222);
                q1Var222.f6rOkeW(5, (z9 || Ads_z4) ? z7 : true);
                q1Var222.f6rOkeW(6, (z6 || Ads_z4) ? z7 : true);
                if (HFMOOd6dn) {
                }
                z11 = z7;
                i11 = 7;
                q1Var222.f6rOkeW(i11, z11);
                q1Var222.f6rOkeW(8, (z8 || Ads_z4) ? z7 : true);
                q1Var222.f6rOkeW(9, (!HFMOOd6dn || !(z8 || (z16 && z10)) || Ads_z4) ? z7 : true);
                q1Var222.f6rOkeW(10, z17222);
                if (z9) {
                }
                z12 = z7;
                i12 = 11;
                q1Var222.f6rOkeW(i12, z12);
                if (z9) {
                }
                z13 = z7;
                i13 = 12;
                q1Var222.f6rOkeW(i13, z13);
                o2Var2 = new o2(q1Var222.f6rOkeW.u7AVZt5());
                this.udFZ2CUi = o2Var2;
                if (!o2Var2.equals(o2Var)) {
                }
                this.O6GpiiET.ul9uLJUM();
                return;
            }
        }
        this.WfEYtijf = -9223372036854775807L;
        g8Var = dy1Var.f6rOkeW;
        if (!g8Var.HFMOOd6dn()) {
        }
        g8Var2 = dy1Var2.f6rOkeW;
        boolean equals3 = g8Var2.equals(g8Var);
        if (!g8Var.HFMOOd6dn()) {
        }
        if (g8Var.HFMOOd6dn() != g8Var2.HFMOOd6dn()) {
        }
    }

    public final void v3ytl(boolean Ads_z) {
        QEqajtNvz();
        dy1 dy1Var = this.oi1me3gJ;
        int i = dy1Var.LyrUgTu;
        int i2 = 0;
        if (i == 1) {
            if (Ads_z) {
                i = 1;
            } else {
                i = 1;
                i2 = 1;
            }
        }
        if (dy1Var.ETXmI == Ads_z && i == i2 && dy1Var.yzolvGg == 1) {
            return;
        }
        this.HyZdy++;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (dy1Var.K9OlLG) {
            dy1Var = dy1Var.ADIKda(elapsedRealtime);
        }
        dy1 pCMOplmOO = dy1Var.pCMOplmOO(1, i2, Ads_z);
        int i3 = (i2 << 4) | 1;
        Handler handler = this.rGxYDgGQl.wZgCypW.f6rOkeW;
        nm0 ADIKda = rm0.ADIKda();
        ADIKda.f6rOkeW = handler.obtainMessage(1, Ads_z ? 1 : 0, i3);
        ADIKda.f6rOkeW();
        rHZZw(pCMOplmOO, 0, false, 5, -9223372036854775807L, -1);
    }

    @Override // defpackage.UI_wm1
    public final int vzmVbI() {
        QEqajtNvz();
        int JYMJURE = JYMJURE(this.oi1me3gJ);
        if (JYMJURE == -1) {
            return 0;
        }
        return JYMJURE;
    }

    @Override // defpackage.UI_wm1
    public final int wG8XtF() {
        QEqajtNvz();
        if (mTwSo6MX3()) {
            return this.oi1me3gJ.whjgU.whjgU;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dy1 ywkS2(dy1 dy1Var, g8 g8Var, Pair pair) {
        boolean Ads_z;
        List list;
        PoseTrack_ATPsxy9L.IexGxNR(g8Var.HFMOOd6dn() || pair != null);
        g8 g8Var2 = dy1Var.f6rOkeW;
        long qoO48dx = qoO48dx(dy1Var);
        dy1 ezDzCv6 = dy1Var.ezDzCv6(g8Var);
        if (g8Var.HFMOOd6dn()) {
            w52 w52Var = dy1.v1apS;
            long O6GpiiET = to0.O6GpiiET(this.M2b6zB);
            dy1 HFMOOd6dn = ezDzCv6.whjgU(w52Var, O6GpiiET, O6GpiiET, O6GpiiET, 0L, SystemClock.elapsedRealtime(), b72.ul9uLJUM, this.AAWjF6fH, l51.yzolvGg).HFMOOd6dn(w52Var);
            HFMOOd6dn.VqSO4Lt = HFMOOd6dn.rj2oTU;
            return HFMOOd6dn;
        }
        w52 w52Var2 = ezDzCv6.whjgU;
        Object obj = w52Var2.f6rOkeW;
        String str = to0.f6rOkeW;
        boolean equals = obj.equals(pair.first);
        w52 w52Var3 = !equals ? new w52(pair.first, -1L) : w52Var2;
        long longValue = ((Long) pair.second).longValue();
        long O6GpiiET2 = to0.O6GpiiET(qoO48dx);
        if (!g8Var2.HFMOOd6dn()) {
            a7 a7Var = this.v1apS;
            g8Var2.wZgCypW(obj, a7Var);
            if (equals && O6GpiiET2 - longValue == 1) {
                a7 wZgCypW = g8Var2.wZgCypW(obj, a7Var);
                Ads_z = true;
                if (O6GpiiET2 == wZgCypW.ul9uLJUM) {
                    O6GpiiET2--;
                }
                if (equals || longValue < O6GpiiET2) {
                    PoseTrack_ATPsxy9L.QsFrG(w52Var3.whjgU() ^ Ads_z);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    b72 b72Var = equals ? b72.ul9uLJUM : ezDzCv6.pCMOplmOO;
                    Graphics_o35Jb o35jb = equals ? this.AAWjF6fH : ezDzCv6.ADIKda;
                    if (equals) {
                        d41 d41Var = h41.AAWjF6fH;
                        list = l51.yzolvGg;
                    } else {
                        list = ezDzCv6.AAWjF6fH;
                    }
                    w52 w52Var4 = w52Var3;
                    dy1 HFMOOd6dn2 = ezDzCv6.whjgU(w52Var4, longValue, longValue, longValue, 0L, elapsedRealtime, b72Var, o35jb, list).HFMOOd6dn(w52Var4);
                    HFMOOd6dn2.VqSO4Lt = longValue;
                    return HFMOOd6dn2;
                }
                if (longValue != O6GpiiET2) {
                    PoseTrack_ATPsxy9L.QsFrG(w52Var3.whjgU() ^ Ads_z);
                    long max = Math.max(0L, ezDzCv6.qLct9R1Ik - (longValue - O6GpiiET2));
                    long j = ezDzCv6.VqSO4Lt;
                    if (ezDzCv6.QVd7WzeM.equals(w52Var2)) {
                        j = longValue + max;
                    }
                    dy1 whjgU = ezDzCv6.whjgU(w52Var3, longValue, longValue, longValue, max, SystemClock.elapsedRealtime(), ezDzCv6.pCMOplmOO, ezDzCv6.ADIKda, ezDzCv6.AAWjF6fH);
                    whjgU.VqSO4Lt = j;
                    return whjgU;
                }
                int l844Z = g8Var.l844Z(ezDzCv6.QVd7WzeM.f6rOkeW);
                if (l844Z != -1) {
                    a7 a7Var2 = this.v1apS;
                    if (g8Var.ul9uLJUM(l844Z, a7Var2, false).ezDzCv6 == g8Var.wZgCypW(w52Var3.f6rOkeW, a7Var2).ezDzCv6) {
                        return ezDzCv6;
                    }
                }
                Object obj2 = w52Var3.f6rOkeW;
                a7 a7Var3 = this.v1apS;
                g8Var.wZgCypW(obj2, a7Var3);
                long whjgU2 = w52Var3.whjgU() ? a7Var3.whjgU(w52Var3.whjgU, w52Var3.ezDzCv6) : a7Var3.ul9uLJUM;
                w52 w52Var5 = w52Var3;
                dy1 HFMOOd6dn3 = ezDzCv6.whjgU(w52Var5, ezDzCv6.rj2oTU, ezDzCv6.rj2oTU, ezDzCv6.ul9uLJUM, whjgU2 - ezDzCv6.rj2oTU, SystemClock.elapsedRealtime(), ezDzCv6.pCMOplmOO, ezDzCv6.ADIKda, ezDzCv6.AAWjF6fH).HFMOOd6dn(w52Var5);
                HFMOOd6dn3.VqSO4Lt = whjgU2;
                return HFMOOd6dn3;
            }
        }
        Ads_z = true;
        if (equals) {
        }
        PoseTrack_ATPsxy9L.QsFrG(w52Var3.whjgU() ^ Ads_z);
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        b72 b72Var2 = equals ? b72.ul9uLJUM : ezDzCv6.pCMOplmOO;
        Graphics_o35Jb o35jb2 = equals ? this.AAWjF6fH : ezDzCv6.ADIKda;
        if (equals) {
        }
        w52 w52Var42 = w52Var3;
        dy1 HFMOOd6dn22 = ezDzCv6.whjgU(w52Var42, longValue, longValue, longValue, 0L, elapsedRealtime2, b72Var2, o35jb2, list).HFMOOd6dn(w52Var42);
        HFMOOd6dn22.VqSO4Lt = longValue;
        return HFMOOd6dn22;
    }

    public final void zPZt4ZDH(float f) {
        QEqajtNvz();
        String str = to0.f6rOkeW;
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f, 1.0f));
        if (this.VIhQS3 == max) {
            return;
        }
        this.VIhQS3 = max;
        this.rGxYDgGQl.wZgCypW.ezDzCv6(32, Float.valueOf(max)).f6rOkeW();
        Ads_wa1 wa1Var = new Ads_wa1(max);
        kc0 kc0Var = this.O6GpiiET;
        kc0Var.ezDzCv6(22, wa1Var);
        kc0Var.ul9uLJUM();
    }
}
