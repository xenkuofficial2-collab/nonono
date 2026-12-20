package defpackage;

import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public final class PoseLandmarkData implements VyuNBw, A77b6Fzh {
    public final rQxAQQ AAWjF6fH;
    public final /* synthetic */ RVJpBz4d8 ADIKda;
    public final int ETXmI;
    public final LinkedHashMap K9OlLG;
    public Ads_VXsn68o LyrUgTu;
    public final File QVd7WzeM;
    public final HashMap VqSO4Lt;
    public final HashMap qLct9R1Ik;
    public final xTCUf4aI rj2oTU;
    public final Object wZgCypW;
    public final LinkedHashMap yzolvGg;
    public static final Model3D_ts1 rGxYDgGQl = new Model3D_ts1(29);
    public static final LinkedHashMap O6GpiiET = new LinkedHashMap();

    public PoseLandmarkData(rQxAQQ rqxaqq, File file, File file2) {
        rqxaqq.getClass();
        this.ADIKda = new RVJpBz4d8(file2, rqxaqq);
        this.AAWjF6fH = rqxaqq;
        this.QVd7WzeM = file;
        this.ETXmI = 2048;
        this.yzolvGg = new LinkedHashMap();
        this.wZgCypW = new Object();
        this.K9OlLG = new LinkedHashMap();
        this.VqSO4Lt = new HashMap();
        this.qLct9R1Ik = new HashMap();
        this.rj2oTU = new xTCUf4aI(new GLRender_PvFTkx0(20));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    @Override // defpackage.VyuNBw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Map AAWjF6fH(PoseTrack_gUo9vfan guo9vfan) {
        Object obj;
        Object qTFpCLH;
        Ads_VXsn68o K9OlLG;
        guo9vfan.getClass();
        obj = null;
        try {
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb") && ((guo9vfan.O6GpiiET == null || rGxYDgGQl.kYyJL6z(guo9vfan)) && (K9OlLG = K9OlLG(guo9vfan)) != null)) {
            qTFpCLH = (Map) ((xTCUf4aI) K9OlLG.wZgCypW).getValue();
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                obj = qTFpCLH;
            }
        }
        qTFpCLH = null;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
        }
        return (Map) obj;
    }

    @Override // defpackage.VyuNBw
    public final J3bWI ADIKda(PoseTrack_gUo9vfan guo9vfan, Float f, Collection collection, boolean Ads_z) {
        Object qTFpCLH;
        guo9vfan.getClass();
        try {
            PoseTrack_gUo9vfan rj2oTU = EffectDef_P7QN3tBz.rj2oTU(guo9vfan, f);
            if (EffectDef_kpF3wsvz.efpUr(rj2oTU.ezDzCv6, "glb") || rj2oTU.O6GpiiET != null) {
                PoseTrack_WS0kg ABtCvv = Timeline_lw0.ABtCvv(rj2oTU, this.AAWjF6fH, new aCbh91Rx(1, this, PoseLandmarkData.class, "poseStamp", "poseStamp(Ljava/lang/String;)Lcom/angkin/keyflow/model3d/ModelFileStamp;", 0, 0, 0), true);
                if (ABtCvv.LyrUgTu == null) {
                    qTFpCLH = rDFDM.f6rOkeW;
                } else {
                    DataModel_yluye LyrUgTu = LyrUgTu(rj2oTU, ABtCvv, Ads_z);
                    mqafqdI42 mqafqdi42 = (mqafqdI42) LyrUgTu.ADIKda;
                    boolean booleanValue = ((Boolean) LyrUgTu.AAWjF6fH).booleanValue();
                    if (mqafqdi42 == null) {
                        qTFpCLH = booleanValue ? Y5GUatxY.f6rOkeW : rDFDM.f6rOkeW;
                    } else {
                        float nxY6Wnl = EffectDef_P7QN3tBz.nxY6Wnl(rj2oTU, f);
                        PoseTrack_oXtxfp9 AAWjF6fH = QZ1oqTZB.AAWjF6fH(guo9vfan);
                        HashMap hashMap = new HashMap();
                        synchronized (mqafqdi42) {
                            try {
                                if (EffectDef_kpF3wsvz.u7AVZt5(mqafqdi42.whjgU, nxY6Wnl)) {
                                    if (!EffectDef_kpF3wsvz.efpUr(mqafqdi42.ezDzCv6, AAWjF6fH)) {
                                    }
                                    qTFpCLH = new gA2SNIbCA(mqafqdi42.f6rOkeW.whjgU(collection, hashMap), hashMap);
                                }
                                GIicG gIicG = mqafqdi42.f6rOkeW;
                                gIicG.getClass();
                                gIicG.ul9uLJUM(nxY6Wnl, AAWjF6fH.f6rOkeW, AAWjF6fH.whjgU);
                                mqafqdi42.whjgU = Float.valueOf(nxY6Wnl);
                                mqafqdi42.ezDzCv6 = AAWjF6fH;
                                qTFpCLH = new gA2SNIbCA(mqafqdi42.f6rOkeW.whjgU(collection, hashMap), hashMap);
                            } finally {
                            }
                        }
                    }
                }
            } else {
                qTFpCLH = rDFDM.f6rOkeW;
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            qTFpCLH = rDFDM.f6rOkeW;
        }
        return (J3bWI) qTFpCLH;
    }

    @Override // defpackage.VyuNBw
    public final synchronized Map ETXmI(PoseTrack_gUo9vfan guo9vfan, Float f) {
        Object obj;
        Object qTFpCLH;
        guo9vfan.getClass();
        obj = null;
        try {
            Ads_VXsn68o wZgCypW = wZgCypW(guo9vfan, f);
            qTFpCLH = wZgCypW != null ? (CG2OL92Z7) wZgCypW.LyrUgTu : null;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
            obj = qTFpCLH;
        }
        return (Map) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123 A[Catch: all -> 0x002d, LOOP:1: B:52:0x011b->B:54:0x0123, LOOP_END, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x0013, B:9:0x0023, B:17:0x0047, B:20:0x004e, B:21:0x0055, B:23:0x005d, B:31:0x0041, B:32:0x0072, B:36:0x007e, B:38:0x008e, B:48:0x010e, B:51:0x0114, B:52:0x011b, B:54:0x0123, B:85:0x0109, B:42:0x0098, B:47:0x00fd, B:82:0x0105, B:83:0x0108, B:79:0x0103, B:44:0x00a1, B:59:0x00ad, B:61:0x00be, B:64:0x00ca, B:69:0x00d7, B:71:0x00e0, B:74:0x00ee, B:14:0x0030, B:16:0x0038), top: B:2:0x0001, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0 A[Catch: all -> 0x00fb, TryCatch #2 {all -> 0x00fb, blocks: (B:44:0x00a1, B:59:0x00ad, B:61:0x00be, B:64:0x00ca, B:69:0x00d7, B:71:0x00e0, B:74:0x00ee), top: B:43:0x00a1, outer: #0 }] */
    @Override // defpackage.VyuNBw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized AQxJ86p36 HFMOOd6dn(PoseTrack_gUo9vfan guo9vfan) {
        Object qTFpCLH;
        RandomAccessFile randomAccessFile;
        Integer num;
        int WfEYtijf;
        Object qTFpCLH2;
        guo9vfan.getClass();
        Object obj = null;
        if (guo9vfan.O6GpiiET != null && !rGxYDgGQl.kYyJL6z(guo9vfan)) {
            PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
            iE1Yf3yp UgSSdblux = PoseTrack_enhMgvW.UgSSdblux(guo9vfan.O6GpiiET);
            if (this.yzolvGg.containsKey(UgSSdblux)) {
                return (AQxJ86p36) this.yzolvGg.get(UgSSdblux);
            }
            try {
                MLInfer_qojzka l844Z = this.ADIKda.l844Z(guo9vfan);
                qTFpCLH2 = l844Z != null ? l844Z.whjgU() : null;
            } catch (Throwable th) {
                qTFpCLH2 = new DataModel_QTFpCLH(th);
            }
            if (!(qTFpCLH2 instanceof DataModel_QTFpCLH)) {
                obj = qTFpCLH2;
            }
            AQxJ86p36 aQxJ86p36 = (AQxJ86p36) obj;
            this.yzolvGg.put(UgSSdblux, aQxJ86p36);
            while (this.yzolvGg.size() > 8) {
                LinkedHashMap linkedHashMap = this.yzolvGg;
                Set keySet = linkedHashMap.keySet();
                keySet.getClass();
                linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
            }
            return aQxJ86p36;
        }
        if (!EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb")) {
            return null;
        }
        PoseTrack_enhMgvW enhmgvw2 = PoseTrack_enhMgvW.f6rOkeW;
        iE1Yf3yp UgSSdblux2 = PoseTrack_enhMgvW.UgSSdblux(guo9vfan.whjgU);
        if (this.yzolvGg.containsKey(UgSSdblux2)) {
            return (AQxJ86p36) this.yzolvGg.get(UgSSdblux2);
        }
        try {
            randomAccessFile = new RandomAccessFile(UgSSdblux2.f6rOkeW, "r");
            try {
            } finally {
            }
        } catch (Throwable th2) {
            qTFpCLH = new DataModel_QTFpCLH(th2);
        }
        if (randomAccessFile.length() >= 20) {
            byte[] bArr = new byte[20];
            randomAccessFile.readFully(bArr);
            if (EffectDef_s4.WfEYtijf(0, bArr) == 1179937895 && EffectDef_s4.WfEYtijf(16, bArr) == 1313821514 && (WfEYtijf = EffectDef_s4.WfEYtijf(12, bArr)) > 0 && WfEYtijf <= 67108864) {
                num = Integer.valueOf(WfEYtijf + 20);
                if (num != null) {
                    int intValue = num.intValue();
                    if (intValue <= randomAccessFile.length()) {
                        byte[] copyOf = Arrays.copyOf(bArr, intValue);
                        randomAccessFile.readFully(copyOf, 20, intValue - 20);
                        qTFpCLH = EffectDef_lr.rGxYDgGQl(copyOf);
                        randomAccessFile.close();
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            obj = qTFpCLH;
                        }
                        AQxJ86p36 aQxJ86p362 = (AQxJ86p36) obj;
                        this.yzolvGg.put(UgSSdblux2, aQxJ86p362);
                        while (this.yzolvGg.size() > 8) {
                            LinkedHashMap linkedHashMap2 = this.yzolvGg;
                            Set keySet2 = linkedHashMap2.keySet();
                            keySet2.getClass();
                            linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(keySet2));
                        }
                        return aQxJ86p362;
                    }
                }
            }
            num = null;
            if (num != null) {
            }
        }
        qTFpCLH = null;
        randomAccessFile.close();
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
        }
        AQxJ86p36 aQxJ86p3622 = (AQxJ86p36) obj;
        this.yzolvGg.put(UgSSdblux2, aQxJ86p3622);
        while (this.yzolvGg.size() > 8) {
        }
        return aQxJ86p3622;
    }

    public final Ads_VXsn68o K9OlLG(PoseTrack_gUo9vfan guo9vfan) {
        Skjdi skjdi = null;
        if (HFMOOd6dn(guo9vfan) != null) {
            PoseTrack_WS0kg ABtCvv = Timeline_lw0.ABtCvv(guo9vfan, this.AAWjF6fH, new aCbh91Rx(1, PoseTrack_enhMgvW.f6rOkeW, PoseTrack_enhMgvW.class, "stamp", "stamp(Ljava/lang/String;)Lcom/angkin/keyflow/model3d/ModelFileStamp;", 0, 0, 1), true);
            Ads_VXsn68o vXsn68o = this.LyrUgTu;
            if (vXsn68o != null) {
                if (!((PoseTrack_WS0kg) vXsn68o.ADIKda).equals(ABtCvv)) {
                    vXsn68o = null;
                }
                if (vXsn68o != null) {
                    return vXsn68o;
                }
            }
            if (guo9vfan.O6GpiiET != null && !rGxYDgGQl.kYyJL6z(guo9vfan)) {
                MLInfer_qojzka l844Z = this.ADIKda.l844Z(guo9vfan);
                if (l844Z == null) {
                    Analytics_hLre3N.wZgCypW("Required value was null.");
                    return null;
                }
                Ads_VXsn68o vXsn68o2 = new Ads_VXsn68o(ABtCvv, l844Z.ezDzCv6());
                this.LyrUgTu = vXsn68o2;
                return vXsn68o2;
            }
            F6ohoFf f6ohoFf = ((SuirMGP) EffectDef_kpF3wsvz.M2b6zB(eNIMli.ADIKda, new eO29G(guo9vfan, ABtCvv, this, skjdi, 1))).ul9uLJUM;
            if (f6ohoFf != null) {
                Ads_VXsn68o vXsn68o3 = new Ads_VXsn68o(ABtCvv, f6ohoFf);
                this.LyrUgTu = vXsn68o3;
                return vXsn68o3;
            }
        }
        return null;
    }

    public final DataModel_yluye LyrUgTu(PoseTrack_gUo9vfan guo9vfan, PoseTrack_WS0kg wS0kg, boolean Ads_z) {
        Object qTFpCLH;
        synchronized (this.wZgCypW) {
            if (this.K9OlLG.containsKey(wS0kg)) {
                Object remove = this.K9OlLG.remove(wS0kg);
                this.K9OlLG.put(wS0kg, (mqafqdI42) remove);
                return new DataModel_yluye(remove, Boolean.FALSE);
            }
            HashMap hashMap = this.VqSO4Lt;
            Object obj = hashMap.get(wS0kg);
            if (obj == null) {
                obj = ((ExecutorService) this.rj2oTU.getValue()).submit(new WorkMgr_SNmoTzLe(1, this, guo9vfan, wS0kg));
                obj.getClass();
                hashMap.put(wS0kg, obj);
            }
            Future future = (Future) obj;
            if (!Ads_z) {
                return new DataModel_yluye(null, Boolean.TRUE);
            }
            try {
                qTFpCLH = (mqafqdI42) future.get();
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            return new DataModel_yluye(qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH, Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {all -> 0x0059, blocks: (B:6:0x000b, B:18:0x0013, B:20:0x0025, B:22:0x002b, B:24:0x0032, B:26:0x003a, B:29:0x0045, B:32:0x0054), top: B:5:0x000b, outer: #1 }] */
    @Override // defpackage.VyuNBw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized H2ruV QVd7WzeM(PoseTrack_gUo9vfan guo9vfan, Float f, String str, H2ruV h2ruV) {
        Object obj;
        Object qTFpCLH;
        Ads_VXsn68o wZgCypW;
        float[] fArr;
        int intValue;
        guo9vfan.getClass();
        str.getClass();
        h2ruV.getClass();
        obj = null;
        try {
            wZgCypW = wZgCypW(guo9vfan, f);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (wZgCypW != null) {
            F6ohoFf f6ohoFf = (F6ohoFf) wZgCypW.AAWjF6fH;
            GIicG gIicG = (GIicG) wZgCypW.QVd7WzeM;
            wCoRN wcorn = gIicG.whjgU;
            Integer wDcZsq = IfHYK.wDcZsq(10, str);
            if (wDcZsq != null && (intValue = wDcZsq.intValue()) >= 0) {
                String[] strArr = (String[]) wcorn.qLct9R1Ik;
                if (intValue < strArr.length && EffectDef_kpF3wsvz.efpUr(strArr[intValue], str) && vgE25n5N.w1oFEcp8(intValue, (int[]) wcorn.ETXmI)) {
                    int i = intValue * 16;
                    fArr = vgE25n5N.oi1me3gJ(i, i + 16, gIicG.VqSO4Lt);
                    if (fArr == null) {
                        qTFpCLH = Timeline_t78RT.IexGxNR(f6ohoFf, fArr, h2ruV);
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            obj = qTFpCLH;
                        }
                    }
                }
            }
            fArr = null;
            if (fArr == null) {
            }
        }
        qTFpCLH = null;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
        }
        return (H2ruV) obj;
    }

    @Override // defpackage.A77b6Fzh
    public final iXveqO1kj UgSSdblux(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return this.ADIKda.UgSSdblux(guo9vfan);
    }

    @Override // defpackage.A77b6Fzh
    public final String ezDzCv6(PoseTrack_gUo9vfan guo9vfan, MLInfer_qojzka qojzkaVar, oc864eBag oc864ebag, Yuw8yeiD yuw8yeiD, UYBIk uYBIk) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        return this.ADIKda.ezDzCv6(guo9vfan, qojzkaVar, oc864ebag, yuw8yeiD, uYBIk);
    }

    @Override // defpackage.A77b6Fzh
    public final String f6rOkeW(PoseTrack_gUo9vfan guo9vfan, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, Hgara hgara, Yuw8yeiD yuw8yeiD, JXaGP jXaGP) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        hgara.getClass();
        return this.ADIKda.f6rOkeW(guo9vfan, oc864ebag, qojzkaVar, hgara, yuw8yeiD, jXaGP);
    }

    @Override // defpackage.A77b6Fzh
    public final MLInfer_qojzka l844Z(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return this.ADIKda.l844Z(guo9vfan);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    @Override // defpackage.VyuNBw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized H2ruV pCMOplmOO(PoseTrack_gUo9vfan guo9vfan, String str, String str2, H2ruV h2ruV) {
        Object obj;
        Object qTFpCLH;
        guo9vfan.getClass();
        str.getClass();
        str2.getClass();
        h2ruV.getClass();
        obj = null;
        try {
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (guo9vfan.O6GpiiET == null || rGxYDgGQl.kYyJL6z(guo9vfan)) {
            Ads_VXsn68o K9OlLG = K9OlLG(guo9vfan);
            if (K9OlLG != null) {
                F6ohoFf f6ohoFf = (F6ohoFf) K9OlLG.AAWjF6fH;
                Integer wDcZsq = IfHYK.wDcZsq(10, str);
                if (wDcZsq != null) {
                    int intValue = wDcZsq.intValue();
                    Integer wDcZsq2 = IfHYK.wDcZsq(10, str2);
                    if (wDcZsq2 != null) {
                        qTFpCLH = Timeline_t78RT.DeqBrqJkz(f6ohoFf, intValue, wDcZsq2.intValue(), h2ruV);
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            obj = qTFpCLH;
                        }
                    }
                }
            }
            qTFpCLH = null;
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
            }
        } else {
            AQxJ86p36 HFMOOd6dn = HFMOOd6dn(guo9vfan);
            if (HFMOOd6dn != null && HFMOOd6dn.whjgU.containsKey(str) && HFMOOd6dn.whjgU.containsKey(str2)) {
                qTFpCLH = new H2ruV(h2ruV.f6rOkeW, -h2ruV.whjgU, -h2ruV.ezDzCv6);
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
            }
            qTFpCLH = null;
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
            }
        }
        return (H2ruV) obj;
    }

    @Override // defpackage.A77b6Fzh
    public final oc864eBag ul9uLJUM(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n) {
        guo9vfan.getClass();
        return this.ADIKda.ul9uLJUM(guo9vfan, oeH2scV0n);
    }

    public final Ads_VXsn68o wZgCypW(PoseTrack_gUo9vfan guo9vfan, Float f) {
        PoseTrack_gUo9vfan rj2oTU = EffectDef_P7QN3tBz.rj2oTU(guo9vfan, f);
        Ads_VXsn68o K9OlLG = K9OlLG(rj2oTU);
        if (K9OlLG == null) {
            return null;
        }
        GIicG gIicG = (GIicG) K9OlLG.QVd7WzeM;
        float nxY6Wnl = EffectDef_P7QN3tBz.nxY6Wnl(rj2oTU, f);
        PoseTrack_oXtxfp9 AAWjF6fH = QZ1oqTZB.AAWjF6fH(guo9vfan);
        if (EffectDef_kpF3wsvz.u7AVZt5((Float) K9OlLG.ETXmI, nxY6Wnl) && EffectDef_kpF3wsvz.efpUr((PoseTrack_oXtxfp9) K9OlLG.yzolvGg, AAWjF6fH)) {
            return K9OlLG;
        }
        gIicG.getClass();
        gIicG.ul9uLJUM(nxY6Wnl, AAWjF6fH.f6rOkeW, AAWjF6fH.whjgU);
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        wCoRN wcorn = gIicG.whjgU;
        for (int i : (int[]) wcorn.ETXmI) {
            String str = ((String[]) wcorn.qLct9R1Ik)[i];
            if (str != null) {
                int i2 = i * 16;
                float[] fArr = gIicG.f6rOkeW.whjgU;
                float[] fArr2 = gIicG.VqSO4Lt;
                cg2ol92z7.put(str, Timeline_t78RT.UhKhm3qDn(fArr, new H2ruV(fArr2[i2 + 12], fArr2[i2 + 13], fArr2[i2 + 14])));
            }
        }
        K9OlLG.LyrUgTu = cg2ol92z7.whjgU();
        K9OlLG.ETXmI = Float.valueOf(nxY6Wnl);
        K9OlLG.yzolvGg = AAWjF6fH;
        return K9OlLG;
    }

    @Override // defpackage.A77b6Fzh
    public final Hgara whjgU(PoseTrack_gUo9vfan guo9vfan, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, Yuw8yeiD yuw8yeiD) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        return this.ADIKda.whjgU(guo9vfan, oc864ebag, qojzkaVar, yuw8yeiD);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mqafqdI42 yzolvGg(PoseTrack_gUo9vfan guo9vfan, PoseTrack_WS0kg wS0kg) {
        F6ohoFf f6ohoFf;
        Integer num = wS0kg.LyrUgTu;
        Skjdi skjdi = null;
        if (num != null) {
            int intValue = num.intValue();
            String str = guo9vfan.O6GpiiET;
            Model3D_ts1 ts1Var = rGxYDgGQl;
            if (str == null || ts1Var.kYyJL6z(guo9vfan)) {
                if (EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb") && ts1Var.kYyJL6z(guo9vfan)) {
                    f6ohoFf = ((SuirMGP) EffectDef_kpF3wsvz.M2b6zB(eNIMli.ADIKda, new eO29G(guo9vfan, wS0kg, this, skjdi, 0))).ul9uLJUM;
                    if (f6ohoFf != null) {
                        return new mqafqdI42(f6ohoFf, intValue);
                    }
                }
                f6ohoFf = null;
                if (f6ohoFf != null) {
                }
            } else {
                MLInfer_qojzka l844Z = this.ADIKda.l844Z(guo9vfan);
                if (l844Z != null) {
                    f6ohoFf = l844Z.ezDzCv6();
                    if (f6ohoFf != null) {
                    }
                }
                f6ohoFf = null;
                if (f6ohoFf != null) {
                }
            }
        }
        return null;
    }
}
