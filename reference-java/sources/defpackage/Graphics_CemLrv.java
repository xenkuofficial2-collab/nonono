package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.util.LruCache;
import com.alluka.keyflawx.ui.PanelLayoutPersistence;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_CemLrv implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_CemLrv(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x02fe, code lost:
    
        if (r9.containsKey(r3) != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (r8 == null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:222:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        boolean HFMOOd6dn;
        MediaMetadataRetriever mediaMetadataRetriever;
        Bitmap scaledFrameAtTime;
        int i = 0;
        Object obj3 = null;
        switch (this.ADIKda) {
            case 0:
                MLInfer_w0AmcI w0amci = (MLInfer_w0AmcI) this.AAWjF6fH;
                G47j96X VqSO4Lt = PoseTrack_uoUWWh.VqSO4Lt((RectF) obj);
                G47j96X VqSO4Lt2 = PoseTrack_uoUWWh.VqSO4Lt((RectF) obj2);
                switch (w0amci.ADIKda) {
                    case 25:
                        HFMOOd6dn = VqSO4Lt.HFMOOd6dn(VqSO4Lt2);
                        break;
                    default:
                        HFMOOd6dn = VqSO4Lt2.f6rOkeW(VqSO4Lt.whjgU());
                        break;
                }
                return Boolean.valueOf(HFMOOd6dn);
            case 1:
                PoseTrack_d2cKHXQx d2ckhxqx = (PoseTrack_d2cKHXQx) this.AAWjF6fH;
                ((Integer) obj).getClass();
                if (obj2 instanceof bnLQp8dAu) {
                    bnLQp8dAu bnlqp8dau = (bnLQp8dAu) obj2;
                    Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) d2ckhxqx.ADIKda;
                    if (kbp5XgXS7 == null) {
                        Kbp5XgXS7 kbp5XgXS72 = CftwEg.f6rOkeW;
                        kbp5XgXS7 = new Kbp5XgXS7();
                        d2ckhxqx.ADIKda = kbp5XgXS7;
                    }
                    kbp5XgXS7.QVd7WzeM(bnlqp8dau);
                    ((vu2EyTO) d2ckhxqx.UgSSdblux).ezDzCv6(bnlqp8dau);
                }
                if (obj2 instanceof SAcSWdf) {
                    d2ckhxqx.l844Z((SAcSWdf) obj2);
                }
                if (obj2 instanceof d1j8kzvbl) {
                    ((d1j8kzvbl) obj2).ezDzCv6();
                }
                return RHta768t.f6rOkeW;
            case 2:
                Graphics_R7s6l r7s6l = (Graphics_R7s6l) this.AAWjF6fH;
                String str = (String) obj;
                long longValue = ((Long) obj2).longValue();
                str.getClass();
                GLRender_lv1 lv1Var = r7s6l.QVd7WzeM;
                lv1Var.getClass();
                String str2 = str + "@" + (longValue / 80);
                Bitmap bitmap = (Bitmap) ((LruCache) lv1Var.AAWjF6fH).get(str2);
                if (bitmap != null) {
                    return bitmap;
                }
                synchronized (((HashMap) lv1Var.QVd7WzeM)) {
                    MediaMetadataRetriever mediaMetadataRetriever2 = (MediaMetadataRetriever) ((HashMap) lv1Var.QVd7WzeM).get(str);
                    if (mediaMetadataRetriever2 == null) {
                        try {
                            mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            mediaMetadataRetriever2.setDataSource(str);
                            ((HashMap) lv1Var.QVd7WzeM).put(str, mediaMetadataRetriever2);
                        } catch (Exception unused) {
                            mediaMetadataRetriever2 = null;
                        }
                    }
                    mediaMetadataRetriever = mediaMetadataRetriever2;
                }
                if (mediaMetadataRetriever != null) {
                    long j = 1000 * longValue;
                    try {
                        scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, 3, 480, 480);
                        if (scaledFrameAtTime == null) {
                            scaledFrameAtTime = mediaMetadataRetriever.getFrameAtTime(j, 3);
                        }
                    } catch (Exception unused2) {
                    }
                    if (scaledFrameAtTime != null) {
                        ((LruCache) lv1Var.AAWjF6fH).put(str2, scaledFrameAtTime);
                        obj3 = scaledFrameAtTime;
                    }
                    return obj3;
                }
                scaledFrameAtTime = null;
                if (scaledFrameAtTime != null) {
                }
                return obj3;
            case 3:
                ((Integer) obj2).getClass();
                EffectDef_wUzRf.ETXmI((FfwSpBk) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 4:
                ((Integer) obj2).getClass();
                Timeline_L4D3H2.BeCsUfuE((cs0) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 5:
                Iobgjo iobgjo = (Iobgjo) this.AAWjF6fH;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    PoseTrack_SOH0xex.whjgU(iobgjo.whjgU, null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return RHta768t.f6rOkeW;
            case 6:
                RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) this.AAWjF6fH;
                NwW454 nwW454 = (NwW454) obj;
                float floatValue = ((Float) obj2).floatValue();
                nwW454.getClass();
                nwW454.f6rOkeW();
                zoc2E zoc2e = (zoc2E) EffectDef_p54LN8d.HyZdy(new zoc2E(((zoc2E) varqfz4.whjgU.getValue()).ADIKda - rIs4oPKOG.A05T2PMh(floatValue)), new zoc2E(varqfz4.ul9uLJUM), new zoc2E(((zoc2E) varqfz4.l844Z.getValue()).ADIKda));
                varqfz4.ezDzCv6.setValue(zoc2e);
                PanelLayoutPersistence.saveLandscapeRightWidthDp(zoc2e.ADIKda);
                return RHta768t.f6rOkeW;
            case 7:
                N1fObMQ n1fObMQ = (N1fObMQ) this.AAWjF6fH;
                String str3 = (String) obj;
                String str4 = (String) obj2;
                str3.getClass();
                str4.getClass();
                return n1fObMQ.whjgU(str3, str4);
            case 8:
                LeA3oG leA3oG = (LeA3oG) this.AAWjF6fH;
                String str5 = (String) obj;
                ObpsH obpsH = (ObpsH) obj2;
                str5.getClass();
                obpsH.getClass();
                return leA3oG.f6rOkeW(str5, obpsH);
            case 9:
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.AAWjF6fH;
                float floatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                float f = TimelineKeyframeEngine.f6rOkeW;
                j7erpf.ADIKda(floatValue2);
                return RHta768t.f6rOkeW;
            case 10:
                ((Integer) obj2).getClass();
                EffectDef_t4.f6rOkeW((vvBYCvMfL) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 11:
                GLRender_lntaN lntan = (GLRender_lntaN) this.AAWjF6fH;
                String str6 = (String) obj;
                String str7 = (String) obj2;
                str6.getClass();
                str7.getClass();
                try {
                    i = lntan.f6rOkeW.whjgU(str6, str7);
                } catch (RuntimeException unused3) {
                }
                return Integer.valueOf(i);
            case 12:
                ((Integer) obj2).getClass();
                EffectDef_wMIEmhTEE.ezDzCv6((V7NJtcpjE) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 13:
                ((Integer) obj2).getClass();
                PoseTrack_NsY7FF5b.whjgU((dxk4a) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 14:
                ((Integer) obj2).getClass();
                ((m8KOINc) this.AAWjF6fH).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return RHta768t.f6rOkeW;
            case 15:
                return Integer.valueOf(((GLRender_JSgGb7) this.AAWjF6fH).l844Z.pCMOplmOO(((Integer) obj).intValue(), ((Integer) obj2).intValue(), null, "puppetBake"));
            case 16:
                return new GXIrryl0(((OYFP5) this.AAWjF6fH).whjgU(((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            case 17:
                ((FHdArsFQ3) this.AAWjF6fH).l844Z(((GXIrryl0) obj2).f6rOkeW);
                return RHta768t.f6rOkeW;
            case 18:
                ((Integer) obj2).getClass();
                ((s53WsjMDv) this.AAWjF6fH).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return RHta768t.f6rOkeW;
            case 19:
                tCoDq tcodq = tCoDq.QVd7WzeM;
                tCoDq tcodq2 = tCoDq.AAWjF6fH;
                dBb5moj dbb5moj = (dBb5moj) this.AAWjF6fH;
                YycEtMW9G yycEtMW9G = (YycEtMW9G) obj;
                float HFMOOd6dn2 = uj7tU9.HFMOOd6dn(((uj7tU9) obj2).f6rOkeW);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                tCoDq tcodq3 = tCoDq.ADIKda;
                linkedHashMap.put(tcodq3, Float.valueOf(HFMOOd6dn2));
                float f2 = HFMOOd6dn2 / 2.0f;
                if (((int) (yycEtMW9G.f6rOkeW & 4294967295L)) > f2 && !dbb5moj.f6rOkeW) {
                    linkedHashMap.put(tcodq, Float.valueOf(f2));
                }
                int i2 = (int) (yycEtMW9G.f6rOkeW & 4294967295L);
                if (i2 != 0) {
                    linkedHashMap.put(tcodq2, Float.valueOf(Math.max(TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn2 - i2)));
                }
                jwwjB jwwjb = new jwwjB(linkedHashMap);
                int ordinal = ((tCoDq) ((RYpepIW) dbb5moj.ul9uLJUM.pCMOplmOO).getValue()).ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        break;
                    } else {
                        if (ordinal != 2) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        if (!linkedHashMap.containsKey(tcodq)) {
                            tcodq = linkedHashMap.containsKey(tcodq2) ? tcodq2 : tcodq3;
                        }
                        tcodq2 = tcodq;
                    }
                    return new DataModel_yluye(jwwjb, tcodq2);
                }
                tcodq2 = tcodq3;
                return new DataModel_yluye(jwwjb, tcodq2);
            case 20:
                StringBuilder sb = (StringBuilder) this.AAWjF6fH;
                String str8 = (String) obj;
                long longValue2 = ((Long) obj2).longValue();
                str8.getClass();
                sb.append(str8);
                sb.append('=');
                sb.append(longValue2);
                sb.append(' ');
                return RHta768t.f6rOkeW;
            case 21:
                ((Integer) obj2).getClass();
                EffectDef_b22.pCMOplmOO((JNnRIy1w) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 22:
                ((Integer) obj2).getClass();
                PoseTrack_DlZn4.ezDzCv6((FwjSc) this.AAWjF6fH, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 23:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.AAWjF6fH;
                if (EffectDef_kpF3wsvz.efpUr((String) obj, "fontFamily") && (obj2 instanceof String) && ((CharSequence) obj2).length() > 0) {
                    linkedHashSet.add(obj2);
                }
                return RHta768t.f6rOkeW;
            case 24:
                HashMap hashMap = (HashMap) this.AAWjF6fH;
                if (!EffectDef_kpF3wsvz.efpUr((String) obj, "fontFamily") || !(obj2 instanceof String)) {
                    return obj2;
                }
                String str9 = (String) hashMap.get(obj2);
                return str9 == null ? (String) obj2 : str9;
            case 25:
                Graphics_EP5YqZ eP5YqZ = (Graphics_EP5YqZ) this.AAWjF6fH;
                if (obj2 instanceof String) {
                    eP5YqZ.invoke(obj2);
                }
                return RHta768t.f6rOkeW;
            case 26:
                wrznDVW wrzndvw = (wrznDVW) this.AAWjF6fH;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    PoseTrack_SOH0xex.whjgU(pE6DD.ul9uLJUM(wrzndvw), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return RHta768t.f6rOkeW;
            case 27:
                PoseTrack_FyL4l fyL4l = (PoseTrack_FyL4l) this.AAWjF6fH;
                Set set = (Set) obj;
                synchronized (fyL4l.whjgU) {
                    try {
                        if (((a8tcdL) fyL4l.rGxYDgGQl.getValue()).compareTo(a8tcdL.yzolvGg) >= 0) {
                            Kbp5XgXS7 kbp5XgXS73 = fyL4l.HFMOOd6dn;
                            if (set instanceof VBnGb) {
                                Kbp5XgXS7 kbp5XgXS74 = ((VBnGb) set).ADIKda;
                                Object[] objArr = kbp5XgXS74.whjgU;
                                long[] jArr = kbp5XgXS74.f6rOkeW;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        long j2 = jArr[i3];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i5 = 0; i5 < i4; i5++) {
                                                if ((255 & j2) < 128) {
                                                    Object obj4 = objArr[(i3 << 3) + i5];
                                                    if (!(obj4 instanceof DjU2dy5) || ((DjU2dy5) obj4).ezDzCv6(1)) {
                                                        kbp5XgXS73.f6rOkeW(obj4);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            if (i4 != 8) {
                                            }
                                        }
                                        if (i3 != length) {
                                            i3++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof DjU2dy5) || ((DjU2dy5) obj5).ezDzCv6(1)) {
                                        kbp5XgXS73.f6rOkeW(obj5);
                                    }
                                }
                            }
                            obj3 = fyL4l.LjzdkTaiR();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (obj3 != null) {
                    ((PoseTrack_fPHcPXCO) obj3).resumeWith(RHta768t.f6rOkeW);
                }
                return RHta768t.f6rOkeW;
            case 28:
                fGWhN fgwhn = (fGWhN) this.AAWjF6fH;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    PoseTrack_SOH0xex.whjgU(fgwhn.whjgU, null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 24960, 0, 262122);
                } else {
                    a9wpCYS3.VIhQS3();
                }
                return RHta768t.f6rOkeW;
            default:
                X7onz x7onz = (X7onz) this.AAWjF6fH;
                int intValue4 = ((Integer) obj).intValue();
                qXZ6b qxz6b = (qXZ6b) obj2;
                uv2HvE key = qxz6b.getKey();
                qXZ6b O6GpiiET = x7onz.AAWjF6fH.O6GpiiET(key);
                if (key != Graphics_k91.VqSO4Lt) {
                    if (qxz6b != O6GpiiET) {
                        intValue4 = Integer.MIN_VALUE;
                    }
                    intValue4++;
                } else {
                    lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) O6GpiiET;
                    lbPc7RGt0 lbpc7rgt02 = (lbPc7RGt0) qxz6b;
                    while (lbpc7rgt02 != null) {
                        if (lbpc7rgt02 != lbpc7rgt0 && (lbpc7rgt02 instanceof KnM3GT)) {
                            hp6ASe59j HyZdy = ((KnM3GT) lbpc7rgt02).HyZdy();
                            lbpc7rgt02 = HyZdy != null ? HyZdy.getParent() : null;
                        } else {
                            obj3 = lbpc7rgt02;
                            if (obj3 == lbpc7rgt0) {
                                throw new IllegalStateException(("Flow invariant Net_is violated:\n\t\tEmission from another coroutine Net_is detected.\n\t\tChild Ads_of " + obj3 + ", expected child Ads_of " + lbpc7rgt0 + ".\n\t\tFlowCollector Net_is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead Ads_of 'flow'").toString());
                            }
                        }
                    }
                    if (obj3 == lbpc7rgt0) {
                    }
                }
                return Integer.valueOf(intValue4);
        }
    }

    public /* synthetic */ Graphics_CemLrv(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = obj;
    }
}
