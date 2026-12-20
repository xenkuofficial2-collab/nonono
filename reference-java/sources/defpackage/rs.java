package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import java.Ads_io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class rs implements es1, wy1 {
    public static final AtomicInteger YjE2wtb2 = new AtomicInteger(0);
    public static final AtomicInteger wDcZsq = new AtomicInteger(0);
    public final js AAWjF6fH;
    public final Context ADIKda;
    public final hr ETXmI;
    public ByteBuffer K9OlLG;
    public final int LjzdkTaiR;
    public final kYvkGUN LyrUgTu;
    public long O6GpiiET;
    public final nMQlWfB QVd7WzeM;
    public boolean VqSO4Lt;
    public volatile ks efpUr;
    public final ArrayList nccOKIk2y;
    public dr qLct9R1Ik;
    public int rGxYDgGQl;
    public int rj2oTU;
    public Integer u7AVZt5;
    public final String v1apS;
    public ry1 wZgCypW;
    public final WeakReference yzolvGg;
    public final Object kYyJL6z = new Object();
    public final HashSet wG8XtF = new HashSet();

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0110, code lost:
    
        if (((java.lang.Boolean) r1.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.WNWt17i)).booleanValue() == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARN: Type inference failed for: r1v14, types: [ms] */
    /* JADX WARN: Type inference failed for: r1v18, types: [ms] */
    /* JADX WARN: Type inference failed for: r1v19, types: [ms] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rs(Context context, hr hrVar, UI_zs zsVar, Integer num) {
        final boolean Ads_z;
        ms msVar;
        ms msVar2;
        tg1 rzxh6a5;
        ByteBuffer byteBuffer;
        this.ADIKda = context;
        this.ETXmI = hrVar;
        this.u7AVZt5 = num;
        this.yzolvGg = new WeakReference(zsVar);
        js jsVar = new js();
        this.AAWjF6fH = jsVar;
        nMQlWfB nmqlwfb = new nMQlWfB(context);
        this.QVd7WzeM = nmqlwfb;
        if (s90.whjgU()) {
            s90.f6rOkeW("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        YjE2wtb2.incrementAndGet();
        gu1 gu1Var = new gu1(new UI_ld9AgrP2i(28, this), context);
        final int i = 1;
        PoseTrack_ATPsxy9L.QsFrG(!gu1Var.v1apS);
        gu1Var.l844Z = new UI_kt(17, nmqlwfb);
        PoseTrack_ATPsxy9L.QsFrG(!gu1Var.v1apS);
        gu1Var.UgSSdblux = new MediaCodec_q20(13, jsVar);
        PoseTrack_ATPsxy9L.QsFrG(!gu1Var.v1apS);
        gu1Var.v1apS = true;
        ry1 ry1Var = new ry1(gu1Var);
        this.wZgCypW = ry1Var;
        ry1Var.QVd7WzeM.whjgU();
        ry1Var.AAWjF6fH.A18VK(this);
        final int i2 = 0;
        this.rj2oTU = 0;
        this.O6GpiiET = 0L;
        this.rGxYDgGQl = 0;
        this.nccOKIk2y = new ArrayList();
        this.efpUr = null;
        String K9OlLG = zsVar != null ? zsVar.K9OlLG() : null;
        this.v1apS = (String) (K9OlLG == null ? b21.ADIKda : new o21(K9OlLG)).f6rOkeW();
        this.LjzdkTaiR = zsVar != null ? zsVar.VqSO4Lt() : 0;
        final String wDcZsq2 = h32.YjE2wtb2.ezDzCv6.wDcZsq(context, zsVar.nccOKIk2y().ADIKda);
        if (!this.VqSO4Lt || this.K9OlLG.limit() <= 0) {
            qc qcVar = PoseTrack_tc.wq7KCH8;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            }
            if (hrVar.ADIKda) {
                Ads_z = false;
                if (!hrVar.ETXmI) {
                    msVar2 = new tg1(this) { // from class: ms
                        public final /* synthetic */ rs AAWjF6fH;

                        {
                            this.AAWjF6fH = this;
                        }

                        @Override // defpackage.tg1
                        /* renamed from: f6rOkeW */
                        public final th1 mo0f6rOkeW() {
                            int i3 = i2;
                            boolean z2 = Ads_z;
                            rs rsVar = this.AAWjF6fH;
                            switch (i3) {
                                case 0:
                                    rs rsVar2 = true != z2 ? null : rsVar;
                                    hr hrVar2 = rsVar.ETXmI;
                                    return new Net_ts(wDcZsq2, rsVar2, hrVar2.ul9uLJUM, hrVar2.l844Z, hrVar2.yzolvGg, hrVar2.LyrUgTu);
                                case 1:
                                    AssetMgmt_rZXh6A5 rzxh6a52 = new AssetMgmt_rZXh6A5(29);
                                    rs rsVar3 = true == z2 ? rsVar : null;
                                    hr hrVar3 = rsVar.ETXmI;
                                    Net_dn1 dn1Var = new Net_dn1(wDcZsq2, hrVar3.ul9uLJUM, hrVar3.l844Z, true, rzxh6a52);
                                    if (rsVar3 != null) {
                                        dn1Var.LyrUgTu(rsVar3);
                                    }
                                    return dn1Var;
                                default:
                                    rs rsVar4 = true != z2 ? null : rsVar;
                                    hr hrVar4 = rsVar.ETXmI;
                                    Net_is isVar = new Net_is(wDcZsq2, rsVar4, hrVar4.ul9uLJUM, hrVar4.l844Z, hrVar4.pCMOplmOO);
                                    rsVar.wG8XtF.add(new WeakReference(isVar));
                                    return isVar;
                            }
                        }
                    };
                } else if (hrVar.pCMOplmOO > 0) {
                    final int i3 = 2;
                    msVar2 = msVar;
                    msVar = new tg1(this) { // from class: ms
                        public final /* synthetic */ rs AAWjF6fH;

                        {
                            this.AAWjF6fH = this;
                        }

                        @Override // defpackage.tg1
                        /* renamed from: f6rOkeW */
                        public final th1 mo0f6rOkeW() {
                            int i32 = i3;
                            boolean z2 = Ads_z;
                            rs rsVar = this.AAWjF6fH;
                            switch (i32) {
                                case 0:
                                    rs rsVar2 = true != z2 ? null : rsVar;
                                    hr hrVar2 = rsVar.ETXmI;
                                    return new Net_ts(wDcZsq2, rsVar2, hrVar2.ul9uLJUM, hrVar2.l844Z, hrVar2.yzolvGg, hrVar2.LyrUgTu);
                                case 1:
                                    AssetMgmt_rZXh6A5 rzxh6a52 = new AssetMgmt_rZXh6A5(29);
                                    rs rsVar3 = true == z2 ? rsVar : null;
                                    hr hrVar3 = rsVar.ETXmI;
                                    Net_dn1 dn1Var = new Net_dn1(wDcZsq2, hrVar3.ul9uLJUM, hrVar3.l844Z, true, rzxh6a52);
                                    if (rsVar3 != null) {
                                        dn1Var.LyrUgTu(rsVar3);
                                    }
                                    return dn1Var;
                                default:
                                    rs rsVar4 = true != z2 ? null : rsVar;
                                    hr hrVar4 = rsVar.ETXmI;
                                    Net_is isVar = new Net_is(wDcZsq2, rsVar4, hrVar4.ul9uLJUM, hrVar4.l844Z, hrVar4.pCMOplmOO);
                                    rsVar.wG8XtF.add(new WeakReference(isVar));
                                    return isVar;
                            }
                        }
                    };
                } else {
                    msVar2 = msVar;
                    msVar = new tg1(this) { // from class: ms
                        public final /* synthetic */ rs AAWjF6fH;

                        {
                            this.AAWjF6fH = this;
                        }

                        @Override // defpackage.tg1
                        /* renamed from: f6rOkeW */
                        public final th1 mo0f6rOkeW() {
                            int i32 = i;
                            boolean z2 = Ads_z;
                            rs rsVar = this.AAWjF6fH;
                            switch (i32) {
                                case 0:
                                    rs rsVar2 = true != z2 ? null : rsVar;
                                    hr hrVar2 = rsVar.ETXmI;
                                    return new Net_ts(wDcZsq2, rsVar2, hrVar2.ul9uLJUM, hrVar2.l844Z, hrVar2.yzolvGg, hrVar2.LyrUgTu);
                                case 1:
                                    AssetMgmt_rZXh6A5 rzxh6a52 = new AssetMgmt_rZXh6A5(29);
                                    rs rsVar3 = true == z2 ? rsVar : null;
                                    hr hrVar3 = rsVar.ETXmI;
                                    Net_dn1 dn1Var = new Net_dn1(wDcZsq2, hrVar3.ul9uLJUM, hrVar3.l844Z, true, rzxh6a52);
                                    if (rsVar3 != null) {
                                        dn1Var.LyrUgTu(rsVar3);
                                    }
                                    return dn1Var;
                                default:
                                    rs rsVar4 = true != z2 ? null : rsVar;
                                    hr hrVar4 = rsVar.ETXmI;
                                    Net_is isVar = new Net_is(wDcZsq2, rsVar4, hrVar4.ul9uLJUM, hrVar4.l844Z, hrVar4.pCMOplmOO);
                                    rsVar.wG8XtF.add(new WeakReference(isVar));
                                    return isVar;
                            }
                        }
                    };
                }
                rzxh6a5 = !hrVar.ADIKda ? new AssetMgmt_rZXh6A5(this, msVar2) : msVar2;
                byteBuffer = this.K9OlLG;
                if (byteBuffer != null && byteBuffer.limit() > 0) {
                    byte[] bArr = new byte[this.K9OlLG.limit()];
                    this.K9OlLG.get(bArr);
                    rzxh6a5 = new Analytics_xm(rzxh6a5, 20, bArr);
                }
            }
            Ads_z = true;
            if (!hrVar.ETXmI) {
            }
            if (!hrVar.ADIKda) {
            }
            byteBuffer = this.K9OlLG;
            if (byteBuffer != null) {
                byte[] bArr2 = new byte[this.K9OlLG.limit()];
                this.K9OlLG.get(bArr2);
                rzxh6a5 = new Analytics_xm(rzxh6a5, 20, bArr2);
            }
        } else {
            byte[] bArr3 = new byte[this.K9OlLG.limit()];
            this.K9OlLG.get(bArr3);
            rzxh6a5 = new UI_UCRH6ME(27, bArr3);
        }
        this.LyrUgTu = new kYvkGUN(rzxh6a5, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VqSO4Lt)).booleanValue() ? MLInfer_cn.AAWjF6fH : UI_ap.AAWjF6fH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.es1
    public final void AAWjF6fH(hc1 hc1Var, ek1 ek1Var, boolean Ads_z) {
        if (hc1Var instanceof mr1) {
            synchronized (this.kYyJL6z) {
                this.nccOKIk2y.add((mr1) hc1Var);
            }
        } else if (hc1Var instanceof ks) {
            this.efpUr = (ks) hc1Var;
            UI_zs zsVar = (UI_zs) this.yzolvGg.get();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() && zsVar != null && this.efpUr.LjzdkTaiR) {
                HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.efpUr.u7AVZt5));
                hashMap.put("gcacheDownloaded", String.valueOf(this.efpUr.nccOKIk2y));
                UI_d22.ETXmI.post(new UI_qs(zsVar, 0, hashMap));
            }
        }
    }

    @Override // defpackage.wy1
    public final void ADIKda(zi ziVar) {
        dr drVar = this.qLct9R1Ik;
        if (drVar != null) {
            drVar.l844Z(ziVar.f6rOkeW, ziVar.whjgU);
        }
    }

    @Override // defpackage.es1
    public final void ETXmI(ek1 ek1Var, boolean Ads_z) {
    }

    @Override // defpackage.wy1
    public final void HFMOOd6dn(ot1 ot1Var) {
        dr drVar = this.qLct9R1Ik;
        if (drVar != null) {
            drVar.UgSSdblux(ot1Var, "onPlayerError");
        }
    }

    public final long K9OlLG() {
        if (this.efpUr != null && this.efpUr.kYyJL6z && this.efpUr.u7AVZt5) {
            return Math.min(this.rj2oTU, this.efpUr.efpUr);
        }
        return 0L;
    }

    public final void O6GpiiET(Uri[] uriArr, ByteBuffer byteBuffer, boolean Ads_z) {
        Object h62Var;
        if (this.wZgCypW != null) {
            this.K9OlLG = byteBuffer;
            this.VqSO4Lt = Ads_z;
            int length = uriArr.length;
            if (length == 1) {
                h62Var = rGxYDgGQl(uriArr[0]);
            } else {
                e52[] e52VarArr = new e52[length];
                for (int i = 0; i < uriArr.length; i++) {
                    e52VarArr[i] = rGxYDgGQl(uriArr[i]);
                }
                h62Var = new h62(new kz1(10), e52VarArr);
            }
            ry1 ry1Var = this.wZgCypW;
            ry1Var.QVd7WzeM.whjgU();
            MLInfer_gw1 gw1Var = ry1Var.AAWjF6fH;
            gw1Var.QEqajtNvz();
            List singletonList = Collections.singletonList(h62Var);
            gw1Var.QEqajtNvz();
            gw1Var.QEqajtNvz();
            gw1Var.JYMJURE(gw1Var.oi1me3gJ);
            gw1Var.OpqCGLpaz();
            gw1Var.HyZdy++;
            ArrayList arrayList = gw1Var.LjzdkTaiR;
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < singletonList.size(); i2++) {
                tx1 tx1Var = new tx1((e52) singletonList.get(i2), gw1Var.kYyJL6z);
                arrayList2.add(tx1Var);
                arrayList.add(i2, new aw1(tx1Var.whjgU, tx1Var.f6rOkeW));
            }
            gw1Var.nATouEU = new w62(new Random(gw1Var.nATouEU.f6rOkeW.nextLong())).f6rOkeW(arrayList2.size());
            iy1 iy1Var = new iy1(arrayList, gw1Var.nATouEU);
            boolean HFMOOd6dn = iy1Var.HFMOOd6dn();
            int i3 = iy1Var.ul9uLJUM;
            if (!HFMOOd6dn && i3 < 0) {
                throw new s7BUR();
            }
            int QVd7WzeM = iy1Var.QVd7WzeM(false);
            dy1 ywkS2 = gw1Var.ywkS2(gw1Var.oi1me3gJ, iy1Var, gw1Var.OgsYTs(iy1Var, QVd7WzeM, -9223372036854775807L));
            int i4 = ywkS2.l844Z;
            if (i4 == 1) {
                i4 = 1;
            } else {
                if (!iy1Var.HFMOOd6dn()) {
                    if (QVd7WzeM != -1) {
                        if (QVd7WzeM < i3) {
                            i4 = 2;
                        }
                    }
                }
                i4 = 4;
            }
            dy1 b8aw51l = MLInfer_gw1.b8aw51l(ywkS2, i4);
            MediaCodec_yw1 yw1Var = gw1Var.rGxYDgGQl;
            long O6GpiiET = to0.O6GpiiET(-9223372036854775807L);
            w62 w62Var = gw1Var.nATouEU;
            yw1Var.getClass();
            yw1Var.wZgCypW.ezDzCv6(17, new nw1(arrayList2, w62Var, QVd7WzeM, O6GpiiET)).f6rOkeW();
            gw1Var.rHZZw(b8aw51l, 0, (gw1Var.oi1me3gJ.whjgU.f6rOkeW.equals(b8aw51l.whjgU.f6rOkeW) || gw1Var.oi1me3gJ.f6rOkeW.HFMOOd6dn()) ? false : true, 4, gw1Var.cj4w5rcop(b8aw51l), -1);
            ry1 ry1Var2 = this.wZgCypW;
            ry1Var2.QVd7WzeM.whjgU();
            MLInfer_gw1 gw1Var2 = ry1Var2.AAWjF6fH;
            gw1Var2.QEqajtNvz();
            dy1 dy1Var = gw1Var2.oi1me3gJ;
            if (dy1Var.l844Z == 1) {
                dy1 l844Z = dy1Var.l844Z(null);
                dy1 b8aw51l2 = MLInfer_gw1.b8aw51l(l844Z, true == l844Z.f6rOkeW.HFMOOd6dn() ? 4 : 2);
                gw1Var2.HyZdy++;
                gw1Var2.rGxYDgGQl.wZgCypW.whjgU(29).f6rOkeW();
                gw1Var2.rHZZw(b8aw51l2, 1, false, 5, -9223372036854775807L, -1);
            }
            wDcZsq.incrementAndGet();
        }
    }

    public final long VqSO4Lt() {
        if (this.efpUr != null && this.efpUr.kYyJL6z) {
            ks ksVar = this.efpUr;
            if (ksVar.v1apS != null) {
                AtomicLong atomicLong = ksVar.YjE2wtb2;
                if (atomicLong.get() != -1) {
                    return atomicLong.get();
                }
                synchronized (ksVar) {
                    try {
                        if (ksVar.wG8XtF == null) {
                            ksVar.wG8XtF = kq.f6rOkeW.whjgU(new PoseTrack_e6(5, ksVar));
                        }
                    } finally {
                    }
                }
                if (ksVar.wG8XtF.isDone()) {
                    try {
                        ksVar.YjE2wtb2.compareAndSet(-1L, ((Long) ksVar.wG8XtF.get()).longValue());
                        return ksVar.YjE2wtb2.get();
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
            }
            return -1L;
        }
        synchronized (this.kYyJL6z) {
            while (true) {
                ArrayList arrayList = this.nccOKIk2y;
                if (!arrayList.isEmpty()) {
                    long j = this.O6GpiiET;
                    Map pCMOplmOO = ((mr1) arrayList.remove(0)).pCMOplmOO();
                    long j2 = 0;
                    if (pCMOplmOO != null) {
                        Iterator it = pCMOplmOO.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (entry != null) {
                                try {
                                    if (entry.getKey() != null && EffectDef_p54LN8d.y5Wb1RRUB((CharSequence) entry.getKey(), "content-length") && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                        j2 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused2) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.O6GpiiET = j + j2;
                }
            }
        }
        return this.O6GpiiET;
    }

    @Override // defpackage.wy1
    public final void ezDzCv6(int i) {
        dr drVar = this.qLct9R1Ik;
        if (drVar != null) {
            drVar.NypfFTf(i);
        }
    }

    @Override // defpackage.wy1
    public final void f6rOkeW(i42 i42Var) {
        UI_zs zsVar = (UI_zs) this.yzolvGg.get();
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() || zsVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String str = i42Var.LyrUgTu;
        if (str != null) {
            hashMap.put("audioMime", str);
        }
        String str2 = i42Var.wZgCypW;
        if (str2 != null) {
            hashMap.put("audioSampleMime", str2);
        }
        String str3 = i42Var.QVd7WzeM;
        if (str3 != null) {
            hashMap.put("audioCodec", str3);
        }
        zsVar.ezDzCv6("onMetadataEvent", hashMap);
    }

    public final void finalize() {
        YjE2wtb2.decrementAndGet();
        if (s90.whjgU()) {
            s90.f6rOkeW("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // defpackage.wy1
    public final void l844Z(i42 i42Var) {
        UI_zs zsVar = (UI_zs) this.yzolvGg.get();
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue() || zsVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("frameRate", String.valueOf(i42Var.nccOKIk2y));
        hashMap.put("bitRate", String.valueOf(i42Var.AAWjF6fH));
        int i = i42Var.v1apS;
        int i2 = i42Var.LjzdkTaiR;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        hashMap.put("resolution", sb.toString());
        String str = i42Var.LyrUgTu;
        if (str != null) {
            hashMap.put("videoMime", str);
        }
        String str2 = i42Var.wZgCypW;
        if (str2 != null) {
            hashMap.put("videoSampleMime", str2);
        }
        String str3 = i42Var.QVd7WzeM;
        if (str3 != null) {
            hashMap.put("videoCodec", str3);
        }
        zsVar.ezDzCv6("onMetadataEvent", hashMap);
    }

    @Override // defpackage.wy1
    public final void qLct9R1Ik() {
        dr drVar = this.qLct9R1Ik;
        if (drVar != null) {
            drVar.f6rOkeW();
        }
    }

    public final r62 rGxYDgGQl(Uri uri) {
        d41 d41Var = h41.AAWjF6fH;
        l51 l51Var = l51.yzolvGg;
        List list = Collections.EMPTY_LIST;
        l51 l51Var2 = l51.yzolvGg;
        tcP0hqwPP tcp0hqwpp = tcP0hqwPP.f6rOkeW;
        ufeb9o ufeb9oVar = new ufeb9o("", new gji3oE(), uri != null ? new hu1BIISQ(uri, l51Var2) : null, new PLv4YlV(), TzURBIbsr.YjE2wtb2);
        int i = this.ETXmI.UgSSdblux;
        kYvkGUN kyvkgun = this.LyrUgTu;
        kyvkgun.AAWjF6fH = i;
        ufeb9oVar.whjgU.getClass();
        return new r62(ufeb9oVar, (tg1) kyvkgun.QVd7WzeM, (l10) kyvkgun.ETXmI, (Graphics_eUIIUBuip) kyvkgun.yzolvGg, kyvkgun.AAWjF6fH);
    }

    public final void rj2oTU(boolean Ads_z) {
        if (this.wZgCypW == null) {
            return;
        }
        int i = 0;
        while (true) {
            ry1 ry1Var = this.wZgCypW;
            ry1Var.QVd7WzeM.whjgU();
            MLInfer_gw1 gw1Var = ry1Var.AAWjF6fH;
            gw1Var.QEqajtNvz();
            int length = gw1Var.wZgCypW.length;
            if (i >= 2) {
                return;
            }
            nMQlWfB nmqlwfb = this.QVd7WzeM;
            MLInfer_Ov0u16d9 ov0u16d9 = nmqlwfb.ul9uLJUM;
            ov0u16d9.getClass();
            ThBVgMgl thBVgMgl = new ThBVgMgl(ov0u16d9);
            boolean z2 = !Ads_z;
            SparseBooleanArray sparseBooleanArray = thBVgMgl.JDp16;
            if (sparseBooleanArray.get(i) != z2) {
                if (Ads_z) {
                    sparseBooleanArray.delete(i);
                } else {
                    sparseBooleanArray.put(i, true);
                }
            }
            MLInfer_Ov0u16d9 ov0u16d92 = new MLInfer_Ov0u16d9(thBVgMgl);
            boolean equals = nmqlwfb.ul9uLJUM.equals(ov0u16d92);
            nmqlwfb.ul9uLJUM = ov0u16d92;
            if (!equals) {
                if (ov0u16d92.efpUr && nmqlwfb.ezDzCv6 == null) {
                    EffectDef_ZbzY8.EdgpIq("Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one Ads_of the non-deprecated constructors that take a Context argument.");
                }
                MediaCodec_yw1 yw1Var = nmqlwfb.f6rOkeW;
                if (yw1Var != null) {
                    yw1Var.wZgCypW.ezDzCv6(10, ov0u16d92).f6rOkeW();
                }
            }
            i++;
        }
    }

    @Override // defpackage.es1
    public final void ul9uLJUM(ek1 ek1Var, boolean Ads_z, int i) {
        this.rj2oTU += i;
    }

    @Override // defpackage.wy1
    public final void wZgCypW(IOException iOException) {
        dr drVar = this.qLct9R1Ik;
        if (drVar != null) {
            if (this.ETXmI.AAWjF6fH) {
                drVar.ezDzCv6(iOException);
            } else {
                drVar.UgSSdblux(iOException, "onLoadError");
            }
        }
    }

    @Override // defpackage.wy1
    public final void whjgU(int i) {
        this.rGxYDgGQl += i;
    }
}
