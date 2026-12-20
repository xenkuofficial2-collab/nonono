package defpackage;

import java.Ads_io.File;
import java.Ads_io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_enhMgvW {
    public static final GB8ig ezDzCv6;
    public static final PoseTrack_enhMgvW f6rOkeW = new PoseTrack_enhMgvW();
    public static final ek2NqIQd l844Z;
    public static final long ul9uLJUM;
    public static final qytRlm whjgU;

    static {
        long min = Math.min(33554432L, Runtime.getRuntime().maxMemory() / 16);
        IybK9 iybK9 = IybK9.K9OlLG;
        whjgU = new qytRlm(min);
        ezDzCv6 = new GB8ig(Math.min(33554432L, Runtime.getRuntime().maxMemory() / 8));
        ul9uLJUM = Runtime.getRuntime().maxMemory() / 8;
        l844Z = new ek2NqIQd(Math.min(201326592L, Math.max(134217728L, Runtime.getRuntime().maxMemory() / 2)), new qvLrDS(17));
    }

    public static iE1Yf3yp UgSSdblux(String str) {
        str.getClass();
        File file = new File(str);
        return new iE1Yf3yp(file.isFile() ? file.length() : -1L, file.lastModified(), str);
    }

    public static ArrayList ezDzCv6(ArrayList arrayList, OeH2scV0n oeH2scV0n, int i, ArrayList arrayList2) {
        Integer valueOf;
        char c;
        FloatBuffer asReadOnlyBuffer;
        String str;
        float[] fArr;
        int i2;
        int i3;
        QdZT73 qdZT73;
        GLRender_hcmnrU0q HyZdy;
        float[] fArr2;
        Iterator it;
        String str2;
        int i4;
        int i5;
        H2ruV h2ruV;
        char c2;
        char c3;
        Object obj;
        float f;
        float f2;
        float f3;
        float f4;
        ArrayList arrayList3;
        ArrayList arrayList4 = arrayList;
        oeH2scV0n.getClass();
        oeH2scV0n.f6rOkeW();
        Iterator it2 = arrayList4.iterator();
        if (it2.hasNext()) {
            valueOf = Integer.valueOf(((HCty0) it2.next()).f6rOkeW.size());
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((HCty0) it2.next()).f6rOkeW.size());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        float[] fArr3 = new float[(valueOf != null ? valueOf.intValue() : 0) * 18];
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
        int size = arrayList4.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList4.get(i7);
            int Ads_i8 = i7 + 1;
            int UI_i9 = i6 + 1;
            if (i6 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            HCty0 hCty0 = (HCty0) obj2;
            oeH2scV0n.f6rOkeW();
            List list = hCty0.f6rOkeW;
            short[] sArr = hCty0.whjgU;
            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(list.size() * 72).order(ByteOrder.nativeOrder()).asFloatBuffer();
            int i10 = 0;
            for (Object obj3 : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                bLo1z0 blo1z0 = (bLo1z0) obj3;
                if (i10 % 4096 == 0) {
                    oeH2scV0n.f6rOkeW();
                }
                int i12 = i10 * 18;
                H2ruV h2ruV2 = blo1z0.f6rOkeW;
                fArr3[i12] = h2ruV2.f6rOkeW;
                fArr3[i12 + 1] = h2ruV2.whjgU;
                fArr3[i12 + 2] = h2ruV2.ezDzCv6;
                fArr3[i12 + 3] = blo1z0.HFMOOd6dn;
                fArr3[i12 + 4] = blo1z0.pCMOplmOO;
                fArr3[i12 + 5] = blo1z0.ADIKda;
                fArr3[i12 + 6] = blo1z0.AAWjF6fH;
                fArr3[i12 + 7] = blo1z0.l844Z;
                fArr3[i12 + 8] = blo1z0.UgSSdblux;
                fArr3[i12 + 9] = blo1z0.QVd7WzeM;
                fArr3[i12 + 10] = blo1z0.ETXmI;
                int i13 = i12 + 11;
                H2ruV h2ruV3 = blo1z0.whjgU;
                float f5 = h2ruV3.f6rOkeW;
                float f6 = h2ruV3.whjgU;
                fArr3[i13] = f5;
                fArr3[i12 + 12] = f6;
                float UI_f7 = h2ruV3.ezDzCv6;
                fArr3[i12 + 13] = UI_f7;
                H2ruV h2ruV4 = blo1z0.ezDzCv6;
                if (h2ruV4 != null) {
                    fArr3[i12 + 14] = h2ruV4.f6rOkeW;
                    fArr3[i12 + 15] = h2ruV4.whjgU;
                    fArr3[i12 + 16] = h2ruV4.ezDzCv6;
                    arrayList3 = arrayList5;
                } else {
                    if (Math.abs(f5) < 0.9f) {
                        f2 = (f6 * TimelineKeyframeEngine.ezDzCv6) - (UI_f7 * TimelineKeyframeEngine.ezDzCv6);
                        f4 = TimelineKeyframeEngine.ezDzCv6 * f5;
                        f3 = (UI_f7 * 1.0f) - f4;
                        f = f6 * 1.0f;
                    } else {
                        f = f6 * TimelineKeyframeEngine.ezDzCv6;
                        f2 = f - (UI_f7 * 1.0f);
                        f3 = (UI_f7 * TimelineKeyframeEngine.ezDzCv6) - (TimelineKeyframeEngine.ezDzCv6 * f5);
                        f4 = f5 * 1.0f;
                    }
                    float f8 = f4 - f;
                    arrayList3 = arrayList5;
                    float sqrt = (float) Math.sqrt((f8 * f8) + (f3 * f3) + (f2 * f2));
                    if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                        Analytics_hLre3N.wZgCypW("Degenerate model normal");
                        return null;
                    }
                    float Ads_f9 = 1.0f / sqrt;
                    fArr3[i12 + 14] = f2 * Ads_f9;
                    fArr3[i12 + 15] = f3 * Ads_f9;
                    fArr3[i12 + 16] = f8 * Ads_f9;
                }
                fArr3[i12 + 17] = blo1z0.ul9uLJUM;
                i10 = i11;
                arrayList5 = arrayList3;
            }
            ArrayList arrayList6 = arrayList5;
            float f10 = TimelineKeyframeEngine.ezDzCv6;
            asFloatBuffer.put(fArr3, 0, list.size() * 18);
            asFloatBuffer.position(0);
            char c4 = 2;
            ShortBuffer put = ByteBuffer.allocateDirect(sArr.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer().put(sArr);
            put.position(0);
            String str3 = "Required value was null.";
            if (((bLo1z0) BVWVeKmIb.K54fJgGL(list)).yzolvGg == null) {
                c = 2;
                asReadOnlyBuffer = null;
            } else {
                FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(list.size() * 32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                int i14 = 0;
                for (Object obj4 : list) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    char c5 = c4;
                    bLo1z0 blo1z02 = (bLo1z0) obj4;
                    if (i14 % 4096 == 0) {
                        oeH2scV0n.f6rOkeW();
                    }
                    Lkzhp lkzhp = blo1z02.yzolvGg;
                    if (lkzhp == null) {
                        Analytics_hLre3N.wZgCypW("Required value was null.");
                        return null;
                    }
                    asFloatBuffer2.put(lkzhp.f6rOkeW).put(lkzhp.whjgU);
                    i14 = i15;
                    c4 = c5;
                }
                c = c4;
                asFloatBuffer2.position(0);
                asReadOnlyBuffer = asFloatBuffer2.asReadOnlyBuffer();
            }
            FloatBuffer asReadOnlyBuffer2 = asFloatBuffer.asReadOnlyBuffer();
            asReadOnlyBuffer2.getClass();
            ShortBuffer asReadOnlyBuffer3 = put.asReadOnlyBuffer();
            asReadOnlyBuffer3.getClass();
            String str4 = hCty0.ezDzCv6;
            H2ruV whjgU2 = EffectDef_IbZHUkiv.ABtCvv(list).whjgU();
            if (asReadOnlyBuffer != null) {
                HashMap hashMap = new HashMap();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    bLo1z0 blo1z03 = (bLo1z0) it3.next();
                    Lkzhp lkzhp2 = blo1z03.yzolvGg;
                    if (lkzhp2 == null) {
                        Analytics_hLre3N.wZgCypW(str3);
                        return null;
                    }
                    String str5 = str4;
                    int i16 = 0;
                    while (i16 < 4) {
                        if (lkzhp2.whjgU[i16] > f10) {
                            H2ruV h2ruV5 = blo1z03.f6rOkeW;
                            fArr2 = fArr3;
                            wwyyjYs wwyyjys = blo1z03.LyrUgTu;
                            if (wwyyjys == null) {
                                it = it3;
                                float f11 = f10;
                                h2ruV = new H2ruV(f11, f11, f11);
                                str2 = str3;
                                i4 = size;
                                i5 = Ads_i8;
                            } else {
                                it = it3;
                                QzRysbhjI qzRysbhjI = wwyyjys.f6rOkeW;
                                int i17 = wwyyjys.whjgU;
                                Iterator it4 = qzRysbhjI.whjgU.iterator();
                                str2 = str3;
                                i4 = size;
                                float f12 = TimelineKeyframeEngine.ezDzCv6;
                                float f13 = TimelineKeyframeEngine.ezDzCv6;
                                float f14 = TimelineKeyframeEngine.ezDzCv6;
                                int i18 = 0;
                                while (it4.hasNext()) {
                                    int i19 = i18 + 1;
                                    float[] fArr4 = (float[]) it4.next();
                                    int i20 = Ads_i8;
                                    float abs = Math.abs(qzRysbhjI.ezDzCv6[i18]) + 2.0f;
                                    int DataModel_i21 = i17 * 9;
                                    f12 = (Math.abs(fArr4[DataModel_i21]) * abs) + f12;
                                    f13 = (Math.abs(fArr4[DataModel_i21 + 1]) * abs) + f13;
                                    f14 = (Math.abs(fArr4[DataModel_i21 + 2]) * abs) + f14;
                                    i18 = i19;
                                    Ads_i8 = i20;
                                }
                                i5 = Ads_i8;
                                h2ruV = new H2ruV(f12, f13, f14);
                            }
                            Integer valueOf3 = Integer.valueOf((int) lkzhp2.f6rOkeW[i16]);
                            Object obj5 = hashMap.get(valueOf3);
                            if (obj5 == null) {
                                c2 = 5;
                                float[] fArr5 = new float[6];
                                float f15 = h2ruV5.f6rOkeW;
                                fArr5[0] = f15;
                                c3 = 3;
                                float f16 = h2ruV5.whjgU;
                                fArr5[1] = f16;
                                float f17 = h2ruV5.ezDzCv6;
                                fArr5[c] = f17;
                                fArr5[3] = f15;
                                fArr5[4] = f16;
                                fArr5[5] = f17;
                                hashMap.put(valueOf3, fArr5);
                                obj = fArr5;
                            } else {
                                c2 = 5;
                                c3 = 3;
                                obj = obj5;
                            }
                            float[] fArr6 = (float[]) obj;
                            float f18 = fArr6[0];
                            float f19 = h2ruV5.f6rOkeW;
                            float f20 = h2ruV5.ezDzCv6;
                            float f21 = h2ruV5.whjgU;
                            float f22 = h2ruV.f6rOkeW;
                            fArr6[0] = Math.min(f18, f19 - f22);
                            float f23 = fArr6[1];
                            float f24 = h2ruV.whjgU;
                            fArr6[1] = Math.min(f23, f21 - f24);
                            float f25 = fArr6[c];
                            float f26 = h2ruV.ezDzCv6;
                            fArr6[c] = Math.min(f25, f20 - f26);
                            fArr6[c3] = Math.max(fArr6[c3], h2ruV5.f6rOkeW + f22);
                            fArr6[4] = Math.max(fArr6[4], f21 + f24);
                            fArr6[c2] = Math.max(fArr6[c2], f20 + f26);
                        } else {
                            fArr2 = fArr3;
                            it = it3;
                            str2 = str3;
                            i4 = size;
                            i5 = Ads_i8;
                        }
                        i16++;
                        it3 = it;
                        fArr3 = fArr2;
                        str3 = str2;
                        size = i4;
                        Ads_i8 = i5;
                        f10 = TimelineKeyframeEngine.ezDzCv6;
                    }
                    str4 = str5;
                    f10 = TimelineKeyframeEngine.ezDzCv6;
                }
                str = str4;
                fArr = fArr3;
                i2 = size;
                i3 = Ads_i8;
                Set keySet = hashMap.keySet();
                keySet.getClass();
                int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(BVWVeKmIb.kpJ6UDC(keySet));
                float[] fArr7 = new float[VlVBNV4cW.length * 6];
                int length = VlVBNV4cW.length;
                int i22 = 0;
                int i23 = 0;
                while (i22 < length) {
                    vgE25n5N.vm8bbaTX(i23 * 6, 12, (float[]) P70L5.EdgpIq(Integer.valueOf(VlVBNV4cW[i22]), hashMap), fArr7);
                    i22++;
                    i23++;
                }
                qdZT73 = new QdZT73(VlVBNV4cW, fArr7);
            } else {
                str = str4;
                fArr = fArr3;
                i2 = size;
                i3 = Ads_i8;
                qdZT73 = null;
            }
            arrayList6.add(new NgIcUzJPz(asReadOnlyBuffer2, asReadOnlyBuffer3, str, whjgU2, asReadOnlyBuffer, qdZT73, hCty0.ul9uLJUM, (arrayList2 == null || (HyZdy = GLRender_Nah0nt.HyZdy((dmUs4G) arrayList2.get(i6), oeH2scV0n)) == null) ? GLRender_Nah0nt.HyZdy(GLRender_Nah0nt.DeqBrqJkz(list, i, oeH2scV0n), oeH2scV0n) : HyZdy));
            arrayList5 = arrayList6;
            i6 = UI_i9;
            fArr3 = fArr;
            size = i2;
            i7 = i3;
            arrayList4 = arrayList;
        }
        return arrayList5;
    }

    public static void f6rOkeW() {
        l844Z.f6rOkeW();
        ezDzCv6.f6rOkeW();
        qytRlm qytrlm = whjgU;
        synchronized (qytrlm.ezDzCv6) {
            qytrlm.UgSSdblux++;
            qytrlm.ul9uLJUM.clear();
        }
        synchronized (hT5x66.f6rOkeW) {
            hT5x66.whjgU.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0283 A[LOOP:0: B:35:0x0281->B:36:0x0283, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final c26mc ul9uLJUM(OeH2scV0n oeH2scV0n, PoseTrack_WS0kg wS0kg, PoseTrack_gUo9vfan guo9vfan, File file, byte[] bArr, Graphics_CemLrv cemLrv, int i, boolean Ads_z, VJErO4 vJErO4) {
        rQxAQQ rqxaqq;
        PoseTrack_gUo9vfan guo9vfan2;
        int i2;
        int i3;
        zCcrOzCJ3 zccrozcj3;
        OeH2scV0n oeH2scV0n2;
        int size;
        int i4;
        int size2;
        int i5;
        int size3;
        int i6;
        long j;
        F6ohoFf f6ohoFf;
        R7ZJN r7zjn;
        zCcrOzCJ3 zccrozcj32;
        Object obj;
        qkDvyY qkdvyy;
        oeH2scV0n.f6rOkeW();
        Integer num = wS0kg.LyrUgTu;
        rQxAQQ rqxaqq2 = wS0kg.yzolvGg;
        if (num != null) {
            if (!Ads_z && !EffectDef_P7QN3tBz.DeqBrqJkz(guo9vfan)) {
                num = null;
            }
            if (num != null) {
                int intValue = num.intValue();
                guo9vfan.getClass();
                float f = guo9vfan.pCMOplmOO;
                float f2 = guo9vfan.HFMOOd6dn;
                H2ruV h2ruV = guo9vfan.l844Z;
                float f3 = guo9vfan.UgSSdblux;
                PoseTrack_p9iBoa4Xc p9iboa4xc = guo9vfan.LyrUgTu;
                String str = guo9vfan.O6GpiiET;
                Map map = guo9vfan.LjzdkTaiR;
                rqxaqq2.getClass();
                vIMA6 vima6 = guo9vfan.v1apS;
                if (EffectDef_kpF3wsvz.efpUr((vima6 == null || (qkdvyy = vima6.wZgCypW) == null) ? null : qkdvyy.whjgU, "relief") && str != null) {
                    EffectDef_mkhcLAB.Je7HgT("photo_relief_rig");
                    throw null;
                }
                if (str == null || PoseLandmarkData.rGxYDgGQl.kYyJL6z(guo9vfan)) {
                    i3 = 0;
                    Model3D_VosXimm vosXimm = Model3D_VosXimm.f6rOkeW;
                    Integer num2 = guo9vfan.qLct9R1Ik.f6rOkeW;
                    if (num2 != null) {
                        int intValue2 = num2.intValue();
                        Iterator it = guo9vfan.VqSO4Lt.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (((R7ZJN) obj).f6rOkeW == intValue2) {
                                break;
                            }
                        }
                        r7zjn = (R7ZJN) obj;
                    } else {
                        r7zjn = null;
                    }
                    if (r7zjn != null) {
                        p9iboa4xc = null;
                    }
                    int i7 = 1;
                    boolean z2 = Ads_z && !map.isEmpty();
                    Set keySet = map.keySet();
                    keySet.getClass();
                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    PoseTrack_pMMw90wy whjgU2 = Model3D_VosXimm.whjgU(vosXimm, bArr, oeH2scV0n, rqxaqq2, p9iboa4xc == null ? new PoseTrack_p9iBoa4Xc() : p9iboa4xc, Integer.valueOf(intValue), p9iboa4xc != null, z2, new vrjPa5r(i7, eyVXRY2), Ads_z, keySet, new vrjPa5r(2, eyVXRY), 512);
                    rqxaqq = rqxaqq2;
                    oc864eBag oc864ebag = whjgU2.f6rOkeW;
                    Object obj2 = eyVXRY.ADIKda;
                    if (obj2 == null) {
                        Analytics_hLre3N.wZgCypW("Required value was null.");
                        return null;
                    }
                    F6ohoFf f6ohoFf2 = (F6ohoFf) obj2;
                    faUi95Od faui95od = (faUi95Od) eyVXRY2.ADIKda;
                    oc864ebag.getClass();
                    oc864eBag qLct9R1Ik = EffectDef_vg0.qLct9R1Ik(oc864ebag, h2ruV, f3, f2, f);
                    if (faui95od != null) {
                        qLct9R1Ik = EffectDef_ZbzY8.v1apS(qLct9R1Ik, f3);
                    }
                    guo9vfan2 = guo9vfan;
                    float f4 = guo9vfan2.UgSSdblux;
                    h2ruV.getClass();
                    i2 = 10;
                    float[] fArr = {f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f4, TimelineKeyframeEngine.ezDzCv6, (f2 / 2.0f) - (h2ruV.f6rOkeW * f4), (h2ruV.whjgU * f4) + (f / 2.0f), (-h2ruV.ezDzCv6) * f4, 1.0f};
                    zccrozcj32 = new zCcrOzCJ3(qLct9R1Ik, new F6ohoFf(f6ohoFf2.f6rOkeW, fArr, Timeline_t78RT.rDKpR1(fArr)), faui95od);
                } else if (vima6 == null || (!vima6.LyrUgTu && vima6.QVd7WzeM == null)) {
                    Model3D_ts1 ts1Var = RVJpBz4d8.QVd7WzeM;
                    if (Ads_z && EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb") && !map.isEmpty()) {
                        Model3D_VosXimm vosXimm2 = Model3D_VosXimm.f6rOkeW;
                        Set keySet2 = map.keySet();
                        p9iboa4xc.getClass();
                        keySet2.getClass();
                        DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                        i3 = 0;
                        PoseTrack_pMMw90wy whjgU3 = Model3D_VosXimm.whjgU(vosXimm2, bArr, oeH2scV0n, rqxaqq2, p9iboa4xc, null, false, true, new vrjPa5r(0, eyVXRY3), false, keySet2, null, 2352);
                        Object obj3 = eyVXRY3.ADIKda;
                        if (obj3 == null) {
                            Analytics_hLre3N.wZgCypW("Required value was null.");
                            return null;
                        }
                        zCcrOzCJ3 JDp16 = ts1Var.JDp16(guo9vfan, EffectDef_ZbzY8.v1apS(EffectDef_vg0.qLct9R1Ik(whjgU3.f6rOkeW, h2ruV, f3, f2, f), f3), oeH2scV0n);
                        oc864eBag oc864ebag2 = JDp16.f6rOkeW;
                        F6ohoFf f6ohoFf3 = JDp16.whjgU;
                        oc864ebag2.getClass();
                        f6ohoFf3.getClass();
                        rqxaqq = rqxaqq2;
                        zccrozcj32 = new zCcrOzCJ3(oc864ebag2, f6ohoFf3, (faUi95Od) obj3);
                        guo9vfan2 = guo9vfan;
                    } else {
                        i3 = 0;
                        zccrozcj32 = ts1Var.JDp16(guo9vfan, DepthMeshTextureRenderer.Nz1TwXGk(guo9vfan, oeH2scV0n, rqxaqq2, null, bArr, null, Token.ASSIGN_MOD), oeH2scV0n);
                        guo9vfan2 = guo9vfan;
                        rqxaqq = rqxaqq2;
                    }
                    i2 = 10;
                } else {
                    zccrozcj32 = FTHZT3F.f6rOkeW.f6rOkeW(guo9vfan, oeH2scV0n);
                    rqxaqq = rqxaqq2;
                    guo9vfan2 = guo9vfan;
                    i2 = 10;
                    i3 = 0;
                }
                zccrozcj3 = zccrozcj32;
                if (zccrozcj3 != null || (r0 = zccrozcj3.f6rOkeW) == null) {
                    oeH2scV0n2 = oeH2scV0n;
                    oc864eBag j8bBm6Bc = DepthMeshTextureRenderer.j8bBm6Bc(guo9vfan2, oeH2scV0n2, wS0kg.yzolvGg, file, bArr, wS0kg.whjgU, cemLrv);
                } else {
                    oeH2scV0n2 = oeH2scV0n;
                }
                ArrayList oi1me3gJ = Graphics_k91.oi1me3gJ(j8bBm6Bc, rqxaqq);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(oi1me3gJ, i2));
                size = oi1me3gJ.size();
                i4 = i3;
                while (i4 < size) {
                    Object obj4 = oi1me3gJ.get(i4);
                    i4++;
                    arrayList.add(GLRender_Nah0nt.DeqBrqJkz(((HCty0) obj4).f6rOkeW, i, oeH2scV0n2));
                }
                size2 = oi1me3gJ.size();
                i5 = i3;
                long j2 = 0;
                while (i5 < size2) {
                    Object obj5 = oi1me3gJ.get(i5);
                    i5++;
                    HCty0 hCty0 = (HCty0) obj5;
                    j2 = H6OWkXZ5h.HFMOOd6dn(hCty0.whjgU.length, 2L, hCty0.f6rOkeW.size() * ((zccrozcj3 != null ? 32 : i3) + 72), j2);
                }
                long length = (((zccrozcj3 != null || (f6ohoFf = zccrozcj3.whjgU) == null) ? i3 : ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length) * 64) + j2 + (zccrozcj3 == null ? 0L : 64L);
                size3 = arrayList.size();
                i6 = i3;
                j = 0;
                while (i6 < size3) {
                    Object obj6 = arrayList.get(i6);
                    i6++;
                    dmUs4G dmus4g = (dmUs4G) obj6;
                    j = dmus4g.f6rOkeW() + (dmus4g.whjgU.isEmpty() ? 0L : dmus4g.ezDzCv6.length * 4) + j;
                }
                long j3 = ((rqxaqq.HFMOOd6dn * 3) / 4) - 65536;
                if (j > 0) {
                    long j4 = length + j;
                    if (j4 > j3) {
                        throw new Uq4yXV(new VJErO4(e1tzrtY.AAWjF6fH, "GPU mesh + morph bytes", j4, j3));
                    }
                }
                long j5 = length + j;
                rQxAQQ.f6rOkeW(j5, j3, "GPU mesh bytes");
                return new c26mc(ezDzCv6(oi1me3gJ, oeH2scV0n2, i, arrayList), j5, zccrozcj3 == null ? zccrozcj3.whjgU : null, zccrozcj3 == null ? zccrozcj3.ezDzCv6 : null, vJErO4);
            }
        }
        rqxaqq = rqxaqq2;
        guo9vfan2 = guo9vfan;
        i2 = 10;
        i3 = 0;
        zccrozcj3 = null;
        if (zccrozcj3 != null) {
        }
        oeH2scV0n2 = oeH2scV0n;
        oc864eBag j8bBm6Bc2 = DepthMeshTextureRenderer.j8bBm6Bc(guo9vfan2, oeH2scV0n2, wS0kg.yzolvGg, file, bArr, wS0kg.whjgU, cemLrv);
        ArrayList oi1me3gJ2 = Graphics_k91.oi1me3gJ(j8bBm6Bc2, rqxaqq);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(oi1me3gJ2, i2));
        size = oi1me3gJ2.size();
        i4 = i3;
        while (i4 < size) {
        }
        size2 = oi1me3gJ2.size();
        i5 = i3;
        long j22 = 0;
        while (i5 < size2) {
        }
        long length2 = (((zccrozcj3 != null || (f6ohoFf = zccrozcj3.whjgU) == null) ? i3 : ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length) * 64) + j22 + (zccrozcj3 == null ? 0L : 64L);
        size3 = arrayList2.size();
        i6 = i3;
        j = 0;
        while (i6 < size3) {
        }
        long j32 = ((rqxaqq.HFMOOd6dn * 3) / 4) - 65536;
        if (j > 0) {
        }
        long j52 = length2 + j;
        rQxAQQ.f6rOkeW(j52, j32, "GPU mesh bytes");
        return new c26mc(ezDzCv6(oi1me3gJ2, oeH2scV0n2, i, arrayList2), j52, zccrozcj3 == null ? zccrozcj3.whjgU : null, zccrozcj3 == null ? zccrozcj3.ezDzCv6 : null, vJErO4);
    }

    public final void l844Z(PoseTrack_gUo9vfan guo9vfan, PoseTrack_WS0kg wS0kg) {
        if (Timeline_lw0.ABtCvv(guo9vfan, wS0kg.yzolvGg, new SLua6ZE(1, this, PoseTrack_enhMgvW.class, "stamp", "stamp(Ljava/lang/String;)Lcom/angkin/keyflow/model3d/ModelFileStamp;", 0, 0, 26), wS0kg.LyrUgTu != null).equals(wS0kg)) {
        } else {
            throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, new VF0DVqz("source_changed", null, null), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r1v5, types: [IjieTpI7Y] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable whjgU(PoseTrack_gUo9vfan guo9vfan, PoseTrack_WS0kg wS0kg, final int i, final File file, final boolean Ads_z, final OeH2scV0n oeH2scV0n, ZoQjxgQI zoQjxgQI) {
        n8e3U9rp n8e3u9rp;
        int i2;
        long j;
        final long j2;
        final PoseTrack_gUo9vfan guo9vfan2;
        final PoseTrack_WS0kg wS0kg2 = wS0kg;
        if (zoQjxgQI instanceof n8e3U9rp) {
            n8e3u9rp = (n8e3U9rp) zoQjxgQI;
            int i3 = n8e3u9rp.LyrUgTu;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                n8e3u9rp.LyrUgTu = i3 - Integer.MIN_VALUE;
                n8e3U9rp n8e3u9rp2 = n8e3u9rp;
                Object obj = n8e3u9rp2.ETXmI;
                cHVQD chvqd = cHVQD.ADIKda;
                i2 = n8e3u9rp2.LyrUgTu;
                int i4 = 1;
                if (i2 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ek2NqIQd ek2nqiqd = l844Z;
                    synchronized (ek2nqiqd.UgSSdblux) {
                        j = ek2nqiqd.HFMOOd6dn;
                    }
                    GB8ig gB8ig = ezDzCv6;
                    synchronized (gB8ig.whjgU) {
                        j2 = gB8ig.HFMOOd6dn;
                    }
                    qytRlm qytrlm = whjgU;
                    xpIk6 xpik6 = new xpIk6(wS0kg2, i, Ads_z);
                    guo9vfan2 = guo9vfan;
                    ?? r1 = new OeH2scV0n() { // from class: IjieTpI7Y
                        /* JADX WARN: Code restructure failed: missing block: B:168:0x0768, code lost:
                        
                            if ((r0 & (r0 - 1)) == 0) goto L284;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:101:0x038a A[LOOP:3: B:100:0x0388->B:101:0x038a, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x03a9  */
                        /* JADX WARN: Removed duplicated region for block: B:116:0x03c8  */
                        /* JADX WARN: Removed duplicated region for block: B:130:0x0451  */
                        /* JADX WARN: Removed duplicated region for block: B:133:0x0458  */
                        /* JADX WARN: Removed duplicated region for block: B:136:0x0479  */
                        /* JADX WARN: Removed duplicated region for block: B:140:0x0495 A[LOOP:7: B:138:0x048f->B:140:0x0495, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:144:0x04b1  */
                        /* JADX WARN: Removed duplicated region for block: B:148:0x06ee  */
                        /* JADX WARN: Removed duplicated region for block: B:152:0x06fc  */
                        /* JADX WARN: Removed duplicated region for block: B:175:0x07ae  */
                        /* JADX WARN: Removed duplicated region for block: B:178:0x07ea  */
                        /* JADX WARN: Removed duplicated region for block: B:181:0x0801 A[LOOP:9: B:180:0x07ff->B:181:0x0801, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:185:0x0828  */
                        /* JADX WARN: Removed duplicated region for block: B:189:0x082d  */
                        /* JADX WARN: Removed duplicated region for block: B:190:0x07ef  */
                        /* JADX WARN: Removed duplicated region for block: B:191:0x07b2  */
                        /* JADX WARN: Removed duplicated region for block: B:201:0x04be  */
                        /* JADX WARN: Removed duplicated region for block: B:298:0x047b  */
                        @Override // defpackage.OeH2scV0n
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object f6rOkeW() {
                            byte[] bArr;
                            PoseTrack_WS0kg wS0kg3;
                            c26mc ul9uLJUM2;
                            int size;
                            int i5;
                            int size2;
                            int i6;
                            long min;
                            long min2;
                            long j3;
                            ArrayList arrayList;
                            Iterator it;
                            rQxAQQ rqxaqq;
                            double d;
                            kGh0L kgh0l;
                            GB8ig gB8ig2;
                            iE1Yf3yp ie1yf3yp;
                            OeH2scV0n oeH2scV0n2;
                            int size3;
                            dLG4I rvWCw2Mv;
                            PoseTrack_gUo9vfan guo9vfan3;
                            Map map;
                            int i7;
                            int Ads_i8;
                            ArrayList arrayList2;
                            BybCU bybCU;
                            Iterator it2;
                            Object obj2;
                            c26mc c26mcVar;
                            iE1Yf3yp ie1yf3yp2;
                            kGh0L kgh0l2;
                            OeH2scV0n oeH2scV0n3;
                            int UI_i9;
                            dLG4I dlg4i;
                            lSDO98 lsdo98;
                            Integer num;
                            int ABtCvv;
                            Iterator it3;
                            Integer valueOf;
                            int size4;
                            int i10;
                            Object obj3;
                            VJErO4 vJErO4;
                            Long l;
                            Long l2;
                            VJErO4 vJErO42;
                            c26mc ul9uLJUM3;
                            zCcrOzCJ3 zccrozcj3;
                            F6ohoFf f6ohoFf;
                            oc864eBag oc864ebag;
                            qkDvyY qkdvyy;
                            PoseTrack_gUo9vfan guo9vfan4 = PoseTrack_gUo9vfan.this;
                            PoseTrack_WS0kg wS0kg4 = wS0kg2;
                            OeH2scV0n oeH2scV0n4 = oeH2scV0n;
                            int i11 = i;
                            File file2 = file;
                            boolean z2 = Ads_z;
                            long j4 = j2;
                            int i12 = 0;
                            if (guo9vfan4.rj2oTU != null) {
                                rQxAQQ rqxaqq2 = wS0kg4.yzolvGg;
                                rqxaqq2.getClass();
                                oeH2scV0n4.getClass();
                                long nanoTime = System.nanoTime();
                                oc864eBag udFZ2CUi = EffectDef_ahYTF0COw.udFZ2CUi(guo9vfan4, oeH2scV0n4);
                                long nanoTime2 = System.nanoTime();
                                ArrayList oi1me3gJ = Graphics_k91.oi1me3gJ(udFZ2CUi, rQxAQQ.whjgU(rqxaqq2, udFZ2CUi.ezDzCv6.size() + rqxaqq2.ul9uLJUM, 0, Token.CASE));
                                int size5 = oi1me3gJ.size();
                                long j5 = 0;
                                while (i12 < size5) {
                                    Object obj4 = oi1me3gJ.get(i12);
                                    i12++;
                                    HCty0 hCty0 = (HCty0) obj4;
                                    j5 = H6OWkXZ5h.HFMOOd6dn(hCty0.whjgU.length, 2L, hCty0.f6rOkeW.size() * 72, j5);
                                }
                                rQxAQQ.f6rOkeW(j5, ((rqxaqq2.HFMOOd6dn * 3) / 4) - 65536, "GPU mesh bytes");
                                PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
                                ArrayList ezDzCv62 = PoseTrack_enhMgvW.ezDzCv6(oi1me3gJ, oeH2scV0n4, 2048, null);
                                long nanoTime3 = (System.nanoTime() - nanoTime2) / 1000000;
                                int size6 = udFZ2CUi.f6rOkeW.size();
                                int length = udFZ2CUi.whjgU.length / 3;
                                StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt((nanoTime2 - nanoTime) / 1000000, "text=", " pack=");
                                VqSO4Lt.append(nanoTime3);
                                VqSO4Lt.append(" verts=");
                                VqSO4Lt.append(size6);
                                return new SuirMGP(ezDzCv62, H6OWkXZ5h.wZgCypW(" tris=", length, VqSO4Lt), null, 56);
                            }
                            vIMA6 vima6 = guo9vfan4.v1apS;
                            if (EffectDef_kpF3wsvz.efpUr((vima6 == null || (qkdvyy = vima6.wZgCypW) == null) ? null : qkdvyy.whjgU, "relief")) {
                                rQxAQQ rqxaqq3 = wS0kg4.yzolvGg;
                                rqxaqq3.getClass();
                                oeH2scV0n4.getClass();
                                oc864eBag JDp16 = EffectDef_lr.JDp16(guo9vfan4, rqxaqq3, oeH2scV0n4);
                                ArrayList oi1me3gJ2 = Graphics_k91.oi1me3gJ(JDp16, rqxaqq3);
                                int size7 = oi1me3gJ2.size();
                                long j6 = 0;
                                while (i12 < size7) {
                                    Object obj5 = oi1me3gJ2.get(i12);
                                    i12++;
                                    HCty0 hCty02 = (HCty0) obj5;
                                    j6 = H6OWkXZ5h.HFMOOd6dn(hCty02.whjgU.length, 2L, hCty02.f6rOkeW.size() * 72, j6);
                                }
                                rQxAQQ.f6rOkeW(j6, ((rqxaqq3.HFMOOd6dn * 3) / 4) - 65536, "GPU mesh bytes");
                                PoseTrack_enhMgvW enhmgvw2 = PoseTrack_enhMgvW.f6rOkeW;
                                ArrayList ezDzCv63 = PoseTrack_enhMgvW.ezDzCv6(oi1me3gJ2, oeH2scV0n4, 2048, null);
                                int i13 = rqxaqq3.whjgU;
                                int i14 = i13 <= 100000 ? Token.CATCH : i13 <= 300000 ? 256 : i13 <= 1000000 ? 384 : 512;
                                int size8 = JDp16.f6rOkeW.size();
                                int length2 = JDp16.whjgU.length / 3;
                                StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("photo relief side=", " verts=", i14, " tris=", size8);
                                qLct9R1Ik.append(length2);
                                return new SuirMGP(ezDzCv63, qLct9R1Ik.toString(), null, 56);
                            }
                            if (guo9vfan4.v1apS != null) {
                                rQxAQQ rqxaqq4 = wS0kg4.yzolvGg;
                                boolean z3 = wS0kg4.LyrUgTu != null;
                                rqxaqq4.getClass();
                                oeH2scV0n4.getClass();
                                oc864eBag vnhhF08tq = EffectDef_wUzRf.vnhhF08tq(guo9vfan4, oeH2scV0n4);
                                if (!z3 || guo9vfan4.O6GpiiET == null) {
                                    zccrozcj3 = null;
                                } else {
                                    vIMA6 vima62 = guo9vfan4.v1apS;
                                    if (vima62 == null || !vima62.LyrUgTu) {
                                        if ((vima62 != null ? vima62.QVd7WzeM : null) == null) {
                                            zccrozcj3 = RVJpBz4d8.QVd7WzeM.JDp16(guo9vfan4, vnhhF08tq, oeH2scV0n4);
                                        }
                                    }
                                    zccrozcj3 = FTHZT3F.f6rOkeW.f6rOkeW(guo9vfan4, oeH2scV0n4);
                                }
                                if (zccrozcj3 != null && (oc864ebag = zccrozcj3.f6rOkeW) != null) {
                                    vnhhF08tq = oc864ebag;
                                }
                                ArrayList oi1me3gJ3 = Graphics_k91.oi1me3gJ(vnhhF08tq, rqxaqq4);
                                int size9 = oi1me3gJ3.size();
                                int i15 = 0;
                                long j7 = 0;
                                while (i15 < size9) {
                                    Object obj6 = oi1me3gJ3.get(i15);
                                    i15++;
                                    HCty0 hCty03 = (HCty0) obj6;
                                    j7 = H6OWkXZ5h.HFMOOd6dn(hCty03.whjgU.length, 2L, hCty03.f6rOkeW.size() * ((zccrozcj3 != null ? 32 : 0) + 72), j7);
                                }
                                if (zccrozcj3 != null && (f6ohoFf = zccrozcj3.whjgU) != null) {
                                    i12 = ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length;
                                }
                                rQxAQQ.f6rOkeW((i12 * 64) + j7, ((rqxaqq4.HFMOOd6dn * 3) / 4) - 65536, "GPU mesh bytes");
                                PoseTrack_enhMgvW enhmgvw3 = PoseTrack_enhMgvW.f6rOkeW;
                                return new SuirMGP(PoseTrack_enhMgvW.ezDzCv6(oi1me3gJ3, oeH2scV0n4, 2048, null), lwH0w.AAWjF6fH("shape verts=", vnhhF08tq.f6rOkeW.size(), " tris=", vnhhF08tq.whjgU.length / 3), zccrozcj3 != null ? zccrozcj3.whjgU : null, 48);
                            }
                            rQxAQQ rqxaqq5 = wS0kg4.yzolvGg;
                            long nanoTime4 = System.nanoTime();
                            oeH2scV0n4.f6rOkeW();
                            File file3 = new File(guo9vfan4.whjgU);
                            if (!file3.isFile()) {
                                throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
                            }
                            Object obj7 = null;
                            rQxAQQ.f6rOkeW(file3.length(), rqxaqq5.l844Z, "file bytes");
                            PoseTrack_enhMgvW enhmgvw4 = PoseTrack_enhMgvW.f6rOkeW;
                            long length3 = file3.length();
                            Runtime runtime = Runtime.getRuntime();
                            long j8 = (length3 / 2) + length3 + 50331648;
                            if (j8 > runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory())) {
                                PoseTrack_enhMgvW.l844Z.f6rOkeW();
                                PoseTrack_enhMgvW.ezDzCv6.f6rOkeW();
                                Runtime.getRuntime().gc();
                                Runtime runtime2 = Runtime.getRuntime();
                                long maxMemory = runtime2.maxMemory() - (runtime2.totalMemory() - runtime2.freeMemory());
                                if (j8 > maxMemory) {
                                    throw new ryLm9ErVE(ODAl9zR2E.rj2oTU, null, new VF0DVqz("free heap bytes", Long.valueOf(maxMemory), Long.valueOf(j8)), 2);
                                }
                            }
                            byte[] hnbcH = GQ54eJClC.hnbcH(file3);
                            oeH2scV0n4.f6rOkeW();
                            enhmgvw4.l844Z(guo9vfan4, wS0kg4);
                            StringBuilder sb = new StringBuilder();
                            Graphics_CemLrv cemLrv = new Graphics_CemLrv(20, sb);
                            if (z2 && wS0kg4.LyrUgTu != null && EffectDef_kpF3wsvz.efpUr(guo9vfan4.ezDzCv6, "glb")) {
                                try {
                                    try {
                                        try {
                                            bArr = hnbcH;
                                        } catch (Uq4yXV e) {
                                            e = e;
                                            bArr = hnbcH;
                                        }
                                    } catch (Uq4yXV e2) {
                                        e = e2;
                                        bArr = hnbcH;
                                    }
                                } catch (OutOfMemoryError unused) {
                                    bArr = hnbcH;
                                } catch (ryLm9ErVE e3) {
                                    e = e3;
                                    bArr = hnbcH;
                                }
                                try {
                                    ul9uLJUM3 = PoseTrack_enhMgvW.ul9uLJUM(oeH2scV0n4, wS0kg4, guo9vfan4, file2, bArr, cemLrv, i11, true, new VJErO4());
                                } catch (Uq4yXV e4) {
                                    e = e4;
                                    vJErO42 = e.ADIKda;
                                    O9qLqebju.f6rOkeW.whjgU(guo9vfan4, vJErO42);
                                    oeH2scV0n4.f6rOkeW();
                                    ul9uLJUM3 = PoseTrack_enhMgvW.ul9uLJUM(oeH2scV0n4, wS0kg4, guo9vfan4, file2, bArr, cemLrv, i11, false, vJErO42);
                                    ul9uLJUM2 = ul9uLJUM3;
                                    wS0kg3 = wS0kg4;
                                    long nanoTime5 = System.nanoTime();
                                    ArrayList arrayList3 = ul9uLJUM2.f6rOkeW;
                                    long j9 = ul9uLJUM2.whjgU;
                                    c26mc c26mcVar2 = ul9uLJUM2;
                                    long j10 = ((rqxaqq5.HFMOOd6dn * 3) / 4) - 65536;
                                    long nanoTime6 = System.nanoTime();
                                    HashSet hashSet = new HashSet();
                                    size = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size) {
                                    }
                                    List list = guo9vfan4.ADIKda;
                                    ArrayList arrayList4 = new ArrayList();
                                    while (r2.hasNext()) {
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    size2 = arrayList4.size();
                                    i6 = 0;
                                    while (i6 < size2) {
                                    }
                                    List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList5));
                                    ArrayList arrayList6 = arrayList3;
                                    long j11 = rqxaqq5.UgSSdblux;
                                    long maxMemory2 = Runtime.getRuntime().maxMemory();
                                    Runtime runtime3 = Runtime.getRuntime();
                                    OeH2scV0n oeH2scV0n5 = oeH2scV0n4;
                                    min = Math.min(j11, Math.min(maxMemory2 / 4, ((runtime3.maxMemory() - (runtime3.totalMemory() - runtime3.freeMemory())) - 50331648) / 2));
                                    min2 = Math.min(j11, 4194304L);
                                    if (min < min2) {
                                    }
                                    j3 = j10 - j9;
                                    if (j3 < 0) {
                                    }
                                    int sqrt = (int) Math.sqrt(Math.min(min, j3) / ((Math.max(1, ChGta.size()) * 4) * 1.3333333333333333d));
                                    int min3 = Math.min(i11, sqrt >= 1 ? 1 : sqrt);
                                    arrayList = new ArrayList(vughN.nRQYckxJL(ChGta, 10));
                                    it = ChGta.iterator();
                                    while (it.hasNext()) {
                                    }
                                    GB8ig gB8ig3 = PoseTrack_enhMgvW.ezDzCv6;
                                    iE1Yf3yp ie1yf3yp3 = wS0kg3.whjgU;
                                    Long valueOf2 = Long.valueOf(j4);
                                    kGh0L kgh0l3 = kGh0L.VqSO4Lt;
                                    if (arrayList.isEmpty()) {
                                    }
                                    ArrayList arrayList7 = arrayList6;
                                    c26mc c26mcVar3 = c26mcVar2;
                                    ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta, 10));
                                    if (ABtCvv < 16) {
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                                    while (r11.hasNext()) {
                                    }
                                    Map map2 = map;
                                    long nanoTime7 = System.nanoTime();
                                    long j12 = (nanoTime5 - nanoTime4) / 1000000;
                                    long j13 = (nanoTime6 - nanoTime5) / 1000000;
                                    int size10 = ChGta.size();
                                    it3 = linkedHashMap.values().iterator();
                                    if (it3.hasNext()) {
                                    }
                                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                                    if (valueOf == null) {
                                    }
                                    long j14 = (nanoTime7 - nanoTime6) / 1000000;
                                    int size11 = map2.size();
                                    size4 = arrayList7.size();
                                    int i16 = 0;
                                    i10 = 0;
                                    while (i10 < size4) {
                                    }
                                    ArrayList arrayList8 = arrayList7;
                                    int i17 = i16 / 3;
                                    boolean Ads_z4 = guo9vfan3.wZgCypW;
                                    PoseTrack_gUo9vfan guo9vfan5 = guo9vfan3;
                                    if (c26mcVar3.ezDzCv6 == null) {
                                    }
                                    PoseTrack_WS0kg wS0kg5 = wS0kg3;
                                    StringBuilder VqSO4Lt2 = x81uH1X.VqSO4Lt(j12, "mesh=", " split=");
                                    VqSO4Lt2.append(j13);
                                    VqSO4Lt2.append(" textures=");
                                    VqSO4Lt2.append(size10);
                                    VqSO4Lt2.append("@");
                                    VqSO4Lt2.append(r3);
                                    VqSO4Lt2.append(" decode=");
                                    VqSO4Lt2.append(j14);
                                    VqSO4Lt2.append(" imageCache=");
                                    VqSO4Lt2.append(Ads_i8);
                                    VqSO4Lt2.append("/");
                                    VqSO4Lt2.append(size11);
                                    VqSO4Lt2.append(" ");
                                    VqSO4Lt2.append((Object) sb);
                                    x81uH1X.rGxYDgGQl(VqSO4Lt2, "geometry=", j12, " tris=");
                                    VqSO4Lt2.append(i17);
                                    VqSO4Lt2.append(" pose=");
                                    VqSO4Lt2.append(Ads_z4);
                                    VqSO4Lt2.append(" skin=");
                                    VqSO4Lt2.append(r12);
                                    SuirMGP suirMGP = new SuirMGP(arrayList8, linkedHashMap2, VqSO4Lt2.toString(), c26mcVar3.ezDzCv6, c26mcVar3.ul9uLJUM, c26mcVar3.l844Z);
                                    PoseTrack_enhMgvW.f6rOkeW.l844Z(guo9vfan5, wS0kg5);
                                    return suirMGP;
                                } catch (OutOfMemoryError unused2) {
                                    vJErO4 = new VJErO4(e1tzrtY.ETXmI, "CPU allocation", 1L, 0L);
                                    vJErO42 = vJErO4;
                                    O9qLqebju.f6rOkeW.whjgU(guo9vfan4, vJErO42);
                                    oeH2scV0n4.f6rOkeW();
                                    ul9uLJUM3 = PoseTrack_enhMgvW.ul9uLJUM(oeH2scV0n4, wS0kg4, guo9vfan4, file2, bArr, cemLrv, i11, false, vJErO42);
                                    ul9uLJUM2 = ul9uLJUM3;
                                    wS0kg3 = wS0kg4;
                                    long nanoTime52 = System.nanoTime();
                                    ArrayList arrayList32 = ul9uLJUM2.f6rOkeW;
                                    long j92 = ul9uLJUM2.whjgU;
                                    c26mc c26mcVar22 = ul9uLJUM2;
                                    long j102 = ((rqxaqq5.HFMOOd6dn * 3) / 4) - 65536;
                                    long nanoTime62 = System.nanoTime();
                                    HashSet hashSet2 = new HashSet();
                                    size = arrayList32.size();
                                    i5 = 0;
                                    while (i5 < size) {
                                    }
                                    List list2 = guo9vfan4.ADIKda;
                                    ArrayList arrayList42 = new ArrayList();
                                    while (r2.hasNext()) {
                                    }
                                    ArrayList arrayList52 = new ArrayList();
                                    size2 = arrayList42.size();
                                    i6 = 0;
                                    while (i6 < size2) {
                                    }
                                    List ChGta2 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList52));
                                    ArrayList arrayList62 = arrayList32;
                                    long j112 = rqxaqq5.UgSSdblux;
                                    long maxMemory22 = Runtime.getRuntime().maxMemory();
                                    Runtime runtime32 = Runtime.getRuntime();
                                    OeH2scV0n oeH2scV0n52 = oeH2scV0n4;
                                    min = Math.min(j112, Math.min(maxMemory22 / 4, ((runtime32.maxMemory() - (runtime32.totalMemory() - runtime32.freeMemory())) - 50331648) / 2));
                                    min2 = Math.min(j112, 4194304L);
                                    if (min < min2) {
                                    }
                                    j3 = j102 - j92;
                                    if (j3 < 0) {
                                    }
                                    int sqrt2 = (int) Math.sqrt(Math.min(min, j3) / ((Math.max(1, ChGta2.size()) * 4) * 1.3333333333333333d));
                                    int min32 = Math.min(i11, sqrt2 >= 1 ? 1 : sqrt2);
                                    arrayList = new ArrayList(vughN.nRQYckxJL(ChGta2, 10));
                                    it = ChGta2.iterator();
                                    while (it.hasNext()) {
                                    }
                                    GB8ig gB8ig32 = PoseTrack_enhMgvW.ezDzCv6;
                                    iE1Yf3yp ie1yf3yp32 = wS0kg3.whjgU;
                                    Long valueOf22 = Long.valueOf(j4);
                                    kGh0L kgh0l32 = kGh0L.VqSO4Lt;
                                    if (arrayList.isEmpty()) {
                                    }
                                    ArrayList arrayList72 = arrayList62;
                                    c26mc c26mcVar32 = c26mcVar22;
                                    ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta2, 10));
                                    if (ABtCvv < 16) {
                                    }
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
                                    while (r11.hasNext()) {
                                    }
                                    Map map22 = map;
                                    long nanoTime72 = System.nanoTime();
                                    long j122 = (nanoTime52 - nanoTime4) / 1000000;
                                    long j132 = (nanoTime62 - nanoTime52) / 1000000;
                                    int size102 = ChGta2.size();
                                    it3 = linkedHashMap3.values().iterator();
                                    if (it3.hasNext()) {
                                    }
                                    LinkedHashMap linkedHashMap22 = linkedHashMap3;
                                    if (valueOf == null) {
                                    }
                                    long j142 = (nanoTime72 - nanoTime62) / 1000000;
                                    int size112 = map22.size();
                                    size4 = arrayList72.size();
                                    int i162 = 0;
                                    i10 = 0;
                                    while (i10 < size4) {
                                    }
                                    ArrayList arrayList82 = arrayList72;
                                    int i172 = i162 / 3;
                                    boolean MediaCodec_z42 = guo9vfan3.wZgCypW;
                                    PoseTrack_gUo9vfan guo9vfan52 = guo9vfan3;
                                    if (c26mcVar32.ezDzCv6 == null) {
                                    }
                                    PoseTrack_WS0kg wS0kg52 = wS0kg3;
                                    StringBuilder VqSO4Lt22 = x81uH1X.VqSO4Lt(j122, "mesh=", " split=");
                                    VqSO4Lt22.append(j132);
                                    VqSO4Lt22.append(" textures=");
                                    VqSO4Lt22.append(size102);
                                    VqSO4Lt22.append("@");
                                    VqSO4Lt22.append(r3);
                                    VqSO4Lt22.append(" decode=");
                                    VqSO4Lt22.append(j142);
                                    VqSO4Lt22.append(" imageCache=");
                                    VqSO4Lt22.append(Ads_i8);
                                    VqSO4Lt22.append("/");
                                    VqSO4Lt22.append(size112);
                                    VqSO4Lt22.append(" ");
                                    VqSO4Lt22.append((Object) sb);
                                    x81uH1X.rGxYDgGQl(VqSO4Lt22, "geometry=", j122, " tris=");
                                    VqSO4Lt22.append(i172);
                                    VqSO4Lt22.append(" pose=");
                                    VqSO4Lt22.append(MediaCodec_z42);
                                    VqSO4Lt22.append(" skin=");
                                    VqSO4Lt22.append(r12);
                                    SuirMGP suirMGP2 = new SuirMGP(arrayList82, linkedHashMap22, VqSO4Lt22.toString(), c26mcVar32.ezDzCv6, c26mcVar32.ul9uLJUM, c26mcVar32.l844Z);
                                    PoseTrack_enhMgvW.f6rOkeW.l844Z(guo9vfan52, wS0kg52);
                                    return suirMGP2;
                                } catch (ryLm9ErVE e5) {
                                    e = e5;
                                    VF0DVqz vF0DVqz = e.AAWjF6fH;
                                    ODAl9zR2E oDAl9zR2E = e.ADIKda;
                                    ODAl9zR2E oDAl9zR2E2 = ODAl9zR2E.AAWjF6fH;
                                    if (oDAl9zR2E != oDAl9zR2E2 && oDAl9zR2E != ODAl9zR2E.QVd7WzeM) {
                                        throw e;
                                    }
                                    e1tzrtY e1tzrty = oDAl9zR2E == oDAl9zR2E2 ? e1tzrtY.AAWjF6fH : e1tzrtY.LyrUgTu;
                                    String str = vF0DVqz != null ? vF0DVqz.f6rOkeW : null;
                                    if (str == null) {
                                        str = "";
                                    }
                                    vJErO4 = new VJErO4(e1tzrty, str, (vF0DVqz == null || (l2 = vF0DVqz.whjgU) == null) ? 0L : l2.longValue(), (vF0DVqz == null || (l = vF0DVqz.ezDzCv6) == null) ? 0L : l.longValue());
                                    vJErO42 = vJErO4;
                                    O9qLqebju.f6rOkeW.whjgU(guo9vfan4, vJErO42);
                                    oeH2scV0n4.f6rOkeW();
                                    ul9uLJUM3 = PoseTrack_enhMgvW.ul9uLJUM(oeH2scV0n4, wS0kg4, guo9vfan4, file2, bArr, cemLrv, i11, false, vJErO42);
                                    ul9uLJUM2 = ul9uLJUM3;
                                    wS0kg3 = wS0kg4;
                                    long nanoTime522 = System.nanoTime();
                                    ArrayList arrayList322 = ul9uLJUM2.f6rOkeW;
                                    long j922 = ul9uLJUM2.whjgU;
                                    c26mc c26mcVar222 = ul9uLJUM2;
                                    long j1022 = ((rqxaqq5.HFMOOd6dn * 3) / 4) - 65536;
                                    long nanoTime622 = System.nanoTime();
                                    HashSet hashSet22 = new HashSet();
                                    size = arrayList322.size();
                                    i5 = 0;
                                    while (i5 < size) {
                                    }
                                    List list22 = guo9vfan4.ADIKda;
                                    ArrayList arrayList422 = new ArrayList();
                                    while (r2.hasNext()) {
                                    }
                                    ArrayList arrayList522 = new ArrayList();
                                    size2 = arrayList422.size();
                                    i6 = 0;
                                    while (i6 < size2) {
                                    }
                                    List ChGta22 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList522));
                                    ArrayList arrayList622 = arrayList322;
                                    long j1122 = rqxaqq5.UgSSdblux;
                                    long maxMemory222 = Runtime.getRuntime().maxMemory();
                                    Runtime runtime322 = Runtime.getRuntime();
                                    OeH2scV0n oeH2scV0n522 = oeH2scV0n4;
                                    min = Math.min(j1122, Math.min(maxMemory222 / 4, ((runtime322.maxMemory() - (runtime322.totalMemory() - runtime322.freeMemory())) - 50331648) / 2));
                                    min2 = Math.min(j1122, 4194304L);
                                    if (min < min2) {
                                    }
                                    j3 = j1022 - j922;
                                    if (j3 < 0) {
                                    }
                                    int sqrt22 = (int) Math.sqrt(Math.min(min, j3) / ((Math.max(1, ChGta22.size()) * 4) * 1.3333333333333333d));
                                    int min322 = Math.min(i11, sqrt22 >= 1 ? 1 : sqrt22);
                                    arrayList = new ArrayList(vughN.nRQYckxJL(ChGta22, 10));
                                    it = ChGta22.iterator();
                                    while (it.hasNext()) {
                                    }
                                    GB8ig gB8ig322 = PoseTrack_enhMgvW.ezDzCv6;
                                    iE1Yf3yp ie1yf3yp322 = wS0kg3.whjgU;
                                    Long valueOf222 = Long.valueOf(j4);
                                    kGh0L kgh0l322 = kGh0L.VqSO4Lt;
                                    if (arrayList.isEmpty()) {
                                    }
                                    ArrayList arrayList722 = arrayList622;
                                    c26mc c26mcVar322 = c26mcVar222;
                                    ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta22, 10));
                                    if (ABtCvv < 16) {
                                    }
                                    LinkedHashMap linkedHashMap32 = new LinkedHashMap(ABtCvv);
                                    while (r11.hasNext()) {
                                    }
                                    Map map222 = map;
                                    long nanoTime722 = System.nanoTime();
                                    long j1222 = (nanoTime522 - nanoTime4) / 1000000;
                                    long j1322 = (nanoTime622 - nanoTime522) / 1000000;
                                    int size1022 = ChGta22.size();
                                    it3 = linkedHashMap32.values().iterator();
                                    if (it3.hasNext()) {
                                    }
                                    LinkedHashMap linkedHashMap222 = linkedHashMap32;
                                    if (valueOf == null) {
                                    }
                                    long j1422 = (nanoTime722 - nanoTime622) / 1000000;
                                    int size1122 = map222.size();
                                    size4 = arrayList722.size();
                                    int i1622 = 0;
                                    i10 = 0;
                                    while (i10 < size4) {
                                    }
                                    ArrayList arrayList822 = arrayList722;
                                    int i1722 = i1622 / 3;
                                    boolean z422 = guo9vfan3.wZgCypW;
                                    PoseTrack_gUo9vfan guo9vfan522 = guo9vfan3;
                                    if (c26mcVar322.ezDzCv6 == null) {
                                    }
                                    PoseTrack_WS0kg wS0kg522 = wS0kg3;
                                    StringBuilder VqSO4Lt222 = x81uH1X.VqSO4Lt(j1222, "mesh=", " split=");
                                    VqSO4Lt222.append(j1322);
                                    VqSO4Lt222.append(" textures=");
                                    VqSO4Lt222.append(size1022);
                                    VqSO4Lt222.append("@");
                                    VqSO4Lt222.append(r3);
                                    VqSO4Lt222.append(" decode=");
                                    VqSO4Lt222.append(j1422);
                                    VqSO4Lt222.append(" imageCache=");
                                    VqSO4Lt222.append(Ads_i8);
                                    VqSO4Lt222.append("/");
                                    VqSO4Lt222.append(size1122);
                                    VqSO4Lt222.append(" ");
                                    VqSO4Lt222.append((Object) sb);
                                    x81uH1X.rGxYDgGQl(VqSO4Lt222, "geometry=", j1222, " tris=");
                                    VqSO4Lt222.append(i1722);
                                    VqSO4Lt222.append(" pose=");
                                    VqSO4Lt222.append(z422);
                                    VqSO4Lt222.append(" skin=");
                                    VqSO4Lt222.append(r12);
                                    SuirMGP suirMGP22 = new SuirMGP(arrayList822, linkedHashMap222, VqSO4Lt222.toString(), c26mcVar322.ezDzCv6, c26mcVar322.ul9uLJUM, c26mcVar322.l844Z);
                                    PoseTrack_enhMgvW.f6rOkeW.l844Z(guo9vfan522, wS0kg522);
                                    return suirMGP22;
                                }
                                ul9uLJUM2 = ul9uLJUM3;
                                wS0kg3 = wS0kg4;
                            } else {
                                VJErO4 vJErO43 = z2 ? new VJErO4() : O9qLqebju.f6rOkeW.ezDzCv6(guo9vfan4);
                                bArr = hnbcH;
                                wS0kg3 = wS0kg4;
                                ul9uLJUM2 = PoseTrack_enhMgvW.ul9uLJUM(oeH2scV0n4, wS0kg4, guo9vfan4, file2, bArr, cemLrv, i11, false, vJErO43);
                            }
                            long nanoTime5222 = System.nanoTime();
                            ArrayList arrayList3222 = ul9uLJUM2.f6rOkeW;
                            long j9222 = ul9uLJUM2.whjgU;
                            c26mc c26mcVar2222 = ul9uLJUM2;
                            long j10222 = ((rqxaqq5.HFMOOd6dn * 3) / 4) - 65536;
                            long nanoTime6222 = System.nanoTime();
                            HashSet hashSet222 = new HashSet();
                            size = arrayList3222.size();
                            i5 = 0;
                            while (i5 < size) {
                                Object obj8 = arrayList3222.get(i5);
                                i5++;
                                hashSet222.add(((NgIcUzJPz) obj8).ezDzCv6);
                            }
                            List list222 = guo9vfan4.ADIKda;
                            ArrayList arrayList4222 = new ArrayList();
                            for (Object obj9 : list222) {
                                if (hashSet222.contains(((kwxop) obj9).f6rOkeW)) {
                                    arrayList4222.add(obj9);
                                }
                            }
                            ArrayList arrayList5222 = new ArrayList();
                            size2 = arrayList4222.size();
                            i6 = 0;
                            while (i6 < size2) {
                                Object obj10 = arrayList4222.get(i6);
                                i6++;
                                kwxop kwxopVar = (kwxop) obj10;
                                List list3 = Model3D_skFP3.f6rOkeW;
                                int i18 = size2;
                                ArrayList arrayList9 = new ArrayList();
                                Iterator it4 = list3.iterator();
                                while (it4.hasNext()) {
                                    ArrayList arrayList10 = arrayList4222;
                                    int i19 = i6;
                                    tvAmOQAiJ tvamoqaij = (tvAmOQAiJ) kwxopVar.l844Z.get(((l9QR6) it4.next()).f6rOkeW);
                                    if (tvamoqaij != null) {
                                        arrayList9.add(tvamoqaij);
                                    }
                                    i6 = i19;
                                    arrayList4222 = arrayList10;
                                }
                                kD6XDyk.rinpGNjq6(arrayList9, arrayList5222);
                                size2 = i18;
                            }
                            List ChGta222 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList5222));
                            ArrayList arrayList6222 = arrayList3222;
                            long j11222 = rqxaqq5.UgSSdblux;
                            long maxMemory2222 = Runtime.getRuntime().maxMemory();
                            Runtime runtime3222 = Runtime.getRuntime();
                            OeH2scV0n oeH2scV0n5222 = oeH2scV0n4;
                            min = Math.min(j11222, Math.min(maxMemory2222 / 4, ((runtime3222.maxMemory() - (runtime3222.totalMemory() - runtime3222.freeMemory())) - 50331648) / 2));
                            min2 = Math.min(j11222, 4194304L);
                            if (min < min2) {
                                min = min2;
                            }
                            j3 = j10222 - j9222;
                            if (j3 < 0) {
                                j3 = 0;
                            }
                            int sqrt222 = (int) Math.sqrt(Math.min(min, j3) / ((Math.max(1, ChGta222.size()) * 4) * 1.3333333333333333d));
                            int min3222 = Math.min(i11, sqrt222 >= 1 ? 1 : sqrt222);
                            arrayList = new ArrayList(vughN.nRQYckxJL(ChGta222, 10));
                            it = ChGta222.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((tvAmOQAiJ) it.next()).f6rOkeW);
                            }
                            GB8ig gB8ig3222 = PoseTrack_enhMgvW.ezDzCv6;
                            iE1Yf3yp ie1yf3yp3222 = wS0kg3.whjgU;
                            Long valueOf2222 = Long.valueOf(j4);
                            kGh0L kgh0l3222 = kGh0L.VqSO4Lt;
                            if (arrayList.isEmpty()) {
                                if (EffectDef_kpF3wsvz.efpUr(guo9vfan4.ezDzCv6, "glb")) {
                                    if (ie1yf3yp3222 == null || gB8ig3222 == null) {
                                        num = null;
                                    } else {
                                        synchronized (gB8ig3222.whjgU) {
                                            num = (Integer) gB8ig3222.l844Z.get(ie1yf3yp3222);
                                        }
                                    }
                                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                                    size3 = num != null ? num.intValue() : DepthMeshTextureRenderer.kYyJL6z(eyVXRY, bArr, guo9vfan4, oeH2scV0n5222, rqxaqq5).size();
                                    if (gB8ig3222 == null || ie1yf3yp3222 == null) {
                                        d = 1.3333333333333333d;
                                    } else {
                                        synchronized (gB8ig3222.whjgU) {
                                            d = 1.3333333333333333d;
                                            if (j4 == gB8ig3222.HFMOOd6dn) {
                                                gB8ig3222.l844Z.remove(ie1yf3yp3222);
                                                gB8ig3222.l844Z.put(ie1yf3yp3222, Integer.valueOf(size3));
                                                while (gB8ig3222.l844Z.size() > 8) {
                                                    LinkedHashMap linkedHashMap4 = gB8ig3222.l844Z;
                                                    Set keySet = linkedHashMap4.keySet();
                                                    keySet.getClass();
                                                    linkedHashMap4.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                                }
                                            }
                                        }
                                    }
                                    ie1yf3yp = ie1yf3yp3222;
                                    byte[] bArr2 = bArr;
                                    rqxaqq = rqxaqq5;
                                    gB8ig2 = gB8ig3222;
                                    kgh0l = kgh0l3222;
                                    rvWCw2Mv = new QdmiphM(eyVXRY, bArr2, guo9vfan4, oeH2scV0n5222, rqxaqq, 9);
                                    oeH2scV0n2 = oeH2scV0n5222;
                                } else {
                                    rqxaqq = rqxaqq5;
                                    d = 1.3333333333333333d;
                                    kgh0l = kgh0l3222;
                                    gB8ig2 = gB8ig3222;
                                    ie1yf3yp = ie1yf3yp3222;
                                    oeH2scV0n2 = oeH2scV0n5222;
                                    List list4 = guo9vfan4.ADIKda;
                                    ArrayList arrayList11 = new ArrayList();
                                    Iterator it5 = list4.iterator();
                                    while (it5.hasNext()) {
                                        Collection values = ((kwxop) it5.next()).l844Z.values();
                                        ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(values, 10));
                                        Iterator it6 = values.iterator();
                                        while (it6.hasNext()) {
                                            arrayList12.add(((tvAmOQAiJ) it6.next()).f6rOkeW);
                                        }
                                        kD6XDyk.rinpGNjq6(arrayList12, arrayList11);
                                    }
                                    size3 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList11)).size();
                                    rvWCw2Mv = new RvWCw2Mv(guo9vfan4, oeH2scV0n2, rqxaqq, 0);
                                }
                                guo9vfan3 = guo9vfan4;
                                int i20 = size3;
                                long j15 = rqxaqq.UgSSdblux;
                                if (i20 < 0 || i20 >= 49 || 1 > min3222 || min3222 >= 2049) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return null;
                                }
                                int DataModel_i21 = min3222;
                                int i22 = 1;
                                while (true) {
                                    int i23 = i22 * 2;
                                    if (i23 > Math.min(DataModel_i21, (int) Math.sqrt(j15 / ((Math.max(1, i20) * 4) * d)))) {
                                        break;
                                    }
                                    i22 = i23;
                                }
                                List ChGta3 = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList));
                                char c = '\n';
                                int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta3, 10));
                                if (ABtCvv2 < 16) {
                                    ABtCvv2 = 16;
                                }
                                LinkedHashMap linkedHashMap5 = new LinkedHashMap(ABtCvv2);
                                Iterator it7 = ChGta3.iterator();
                                int i24 = 0;
                                while (it7.hasNext()) {
                                    Object next = it7.next();
                                    final String str2 = (String) next;
                                    oeH2scV0n2.f6rOkeW();
                                    if (gB8ig2 == null) {
                                        byte[] bArr3 = (byte[]) rvWCw2Mv.invoke(str2);
                                        rQxAQQ rqxaqq6 = rqxaqq;
                                        int i25 = i20;
                                        kgh0l2 = kgh0l;
                                        OeH2scV0n oeH2scV0n6 = oeH2scV0n2;
                                        arrayList2 = arrayList6222;
                                        dLG4I dlg4i2 = rvWCw2Mv;
                                        lSDO98 LjzdkTaiR = DepthMeshTextureRenderer.LjzdkTaiR(bArr3, i25, kgh0l2, DataModel_i21, oeH2scV0n6, rqxaqq6);
                                        rqxaqq = rqxaqq6;
                                        it2 = it7;
                                        lsdo98 = LjzdkTaiR;
                                        oeH2scV0n3 = oeH2scV0n6;
                                        obj2 = next;
                                        dlg4i = dlg4i2;
                                        UI_i9 = i25;
                                        c26mcVar = c26mcVar2222;
                                        ie1yf3yp2 = ie1yf3yp;
                                    } else {
                                        final kGh0L kgh0l4 = kgh0l;
                                        final OeH2scV0n oeH2scV0n7 = oeH2scV0n2;
                                        arrayList2 = arrayList6222;
                                        final dLG4I dlg4i3 = rvWCw2Mv;
                                        final int i26 = i20;
                                        if (!EffectDef_kpF3wsvz.efpUr(guo9vfan3.ezDzCv6, "glb")) {
                                            PoseTrack_enhMgvW enhmgvw5 = PoseTrack_enhMgvW.f6rOkeW;
                                            String str3 = (String) guo9vfan3.AAWjF6fH.get(str2);
                                            if (str3 == null) {
                                                throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
                                            }
                                            it2 = it7;
                                            bybCU = new BybCU(PoseTrack_enhMgvW.UgSSdblux(str3), "file");
                                        } else {
                                            if (ie1yf3yp == null) {
                                                Analytics_hLre3N.wZgCypW("Required value was null.");
                                                return obj7;
                                            }
                                            bybCU = new BybCU(ie1yf3yp, str2);
                                            it2 = it7;
                                        }
                                        obj2 = next;
                                        c26mcVar = c26mcVar2222;
                                        final rQxAQQ rqxaqq7 = rqxaqq;
                                        ie1yf3yp2 = ie1yf3yp;
                                        final int i27 = DataModel_i21;
                                        OeH2scV0n oeH2scV0n8 = new OeH2scV0n() { // from class: Gsabp0QXc
                                            @Override // defpackage.OeH2scV0n
                                            public final Object f6rOkeW() {
                                                return DepthMeshTextureRenderer.LjzdkTaiR((byte[]) dLG4I.this.invoke(str2), i26, kgh0l4, i27, oeH2scV0n7, rqxaqq7);
                                            }
                                        };
                                        kgh0l2 = kgh0l4;
                                        oeH2scV0n3 = oeH2scV0n7;
                                        UI_i9 = i26;
                                        DataModel_i21 = i27;
                                        dlg4i = dlg4i3;
                                        rqxaqq = rqxaqq7;
                                        DataModel_yluye ezDzCv64 = gB8ig2.ezDzCv6(bybCU, i22, false, valueOf2222, oeH2scV0n8);
                                        if (((Boolean) ezDzCv64.AAWjF6fH).booleanValue()) {
                                            i24++;
                                        }
                                        lsdo98 = (lSDO98) ezDzCv64.ADIKda;
                                    }
                                    linkedHashMap5.put(obj2, lsdo98);
                                    kgh0l = kgh0l2;
                                    rvWCw2Mv = dlg4i;
                                    ie1yf3yp = ie1yf3yp2;
                                    it7 = it2;
                                    c26mcVar2222 = c26mcVar;
                                    c = '\n';
                                    obj7 = null;
                                    arrayList6222 = arrayList2;
                                    oeH2scV0n2 = oeH2scV0n3;
                                    i20 = UI_i9;
                                }
                                oeH2scV0n5222 = oeH2scV0n2;
                                map = linkedHashMap5;
                                i7 = i22;
                                Ads_i8 = i24;
                            } else {
                                map = LQieKsISC.ADIKda;
                                guo9vfan3 = guo9vfan4;
                                Ads_i8 = 0;
                                i7 = 1;
                            }
                            ArrayList arrayList7222 = arrayList6222;
                            c26mc c26mcVar3222 = c26mcVar2222;
                            ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ChGta222, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap322 = new LinkedHashMap(ABtCvv);
                            for (Object obj11 : ChGta222) {
                                tvAmOQAiJ tvamoqaij2 = (tvAmOQAiJ) obj11;
                                oeH2scV0n5222.f6rOkeW();
                                BybCU bybCU2 = EffectDef_kpF3wsvz.efpUr(guo9vfan3.ezDzCv6, "glb") ? new BybCU(wS0kg3.whjgU, tvamoqaij2.f6rOkeW) : new BybCU((iE1Yf3yp) P70L5.EdgpIq(tvamoqaij2.f6rOkeW, wS0kg3.ezDzCv6), "file");
                                GB8ig gB8ig4 = PoseTrack_enhMgvW.ezDzCv6;
                                lSDO98 lsdo982 = (lSDO98) P70L5.EdgpIq(tvamoqaij2.f6rOkeW, map);
                                Long valueOf3 = Long.valueOf(j4);
                                gB8ig4.getClass();
                                lsdo982.getClass();
                                Map map3 = map;
                                if (tvamoqaij2.ul9uLJUM != 33071 || tvamoqaij2.l844Z != 33071 || tvamoqaij2.UgSSdblux >= 9984) {
                                    int i28 = lsdo982.f6rOkeW;
                                    if ((i28 & (i28 - 1)) == 0) {
                                        int i29 = lsdo982.whjgU;
                                    }
                                    oeH2scV0n5222.f6rOkeW();
                                    obj3 = obj11;
                                    lsdo982 = (lSDO98) gB8ig4.ezDzCv6(bybCU2, i7, true, valueOf3, new GLRender_p0i3W26S(23, lsdo982, tvamoqaij2, oeH2scV0n5222)).ADIKda;
                                    linkedHashMap322.put(obj3, lsdo982);
                                    map = map3;
                                }
                                obj3 = obj11;
                                linkedHashMap322.put(obj3, lsdo982);
                                map = map3;
                            }
                            Map map2222 = map;
                            long nanoTime7222 = System.nanoTime();
                            long j12222 = (nanoTime5222 - nanoTime4) / 1000000;
                            long j13222 = (nanoTime6222 - nanoTime5222) / 1000000;
                            int size10222 = ChGta222.size();
                            it3 = linkedHashMap322.values().iterator();
                            if (it3.hasNext()) {
                                valueOf = null;
                            } else {
                                lSDO98 lsdo983 = (lSDO98) it3.next();
                                valueOf = Integer.valueOf(Math.max(lsdo983.f6rOkeW, lsdo983.whjgU));
                                while (it3.hasNext()) {
                                    lSDO98 lsdo984 = (lSDO98) it3.next();
                                    LinkedHashMap linkedHashMap6 = linkedHashMap322;
                                    Integer valueOf4 = Integer.valueOf(Math.max(lsdo984.f6rOkeW, lsdo984.whjgU));
                                    if (valueOf.compareTo(valueOf4) < 0) {
                                        valueOf = valueOf4;
                                    }
                                    linkedHashMap322 = linkedHashMap6;
                                }
                            }
                            LinkedHashMap linkedHashMap2222 = linkedHashMap322;
                            int intValue = valueOf == null ? valueOf.intValue() : 0;
                            long j14222 = (nanoTime7222 - nanoTime6222) / 1000000;
                            int size11222 = map2222.size();
                            size4 = arrayList7222.size();
                            int i16222 = 0;
                            i10 = 0;
                            while (i10 < size4) {
                                Object obj12 = arrayList7222.get(i10);
                                i10++;
                                i16222 = ((NgIcUzJPz) obj12).whjgU.capacity() + i16222;
                                arrayList7222 = arrayList7222;
                            }
                            ArrayList arrayList8222 = arrayList7222;
                            int i17222 = i16222 / 3;
                            boolean z4222 = guo9vfan3.wZgCypW;
                            PoseTrack_gUo9vfan guo9vfan5222 = guo9vfan3;
                            boolean z5 = c26mcVar3222.ezDzCv6 == null;
                            PoseTrack_WS0kg wS0kg5222 = wS0kg3;
                            StringBuilder VqSO4Lt2222 = x81uH1X.VqSO4Lt(j12222, "mesh=", " split=");
                            VqSO4Lt2222.append(j13222);
                            VqSO4Lt2222.append(" textures=");
                            VqSO4Lt2222.append(size10222);
                            VqSO4Lt2222.append("@");
                            VqSO4Lt2222.append(intValue);
                            VqSO4Lt2222.append(" decode=");
                            VqSO4Lt2222.append(j14222);
                            VqSO4Lt2222.append(" imageCache=");
                            VqSO4Lt2222.append(Ads_i8);
                            VqSO4Lt2222.append("/");
                            VqSO4Lt2222.append(size11222);
                            VqSO4Lt2222.append(" ");
                            VqSO4Lt2222.append((Object) sb);
                            x81uH1X.rGxYDgGQl(VqSO4Lt2222, "geometry=", j12222, " tris=");
                            VqSO4Lt2222.append(i17222);
                            VqSO4Lt2222.append(" pose=");
                            VqSO4Lt2222.append(z4222);
                            VqSO4Lt2222.append(" skin=");
                            VqSO4Lt2222.append(z5);
                            SuirMGP suirMGP222 = new SuirMGP(arrayList8222, linkedHashMap2222, VqSO4Lt2222.toString(), c26mcVar3222.ezDzCv6, c26mcVar3222.ul9uLJUM, c26mcVar3222.l844Z);
                            PoseTrack_enhMgvW.f6rOkeW.l844Z(guo9vfan5222, wS0kg5222);
                            return suirMGP222;
                        }
                    };
                    n8e3u9rp2.ADIKda = guo9vfan2;
                    n8e3u9rp2.AAWjF6fH = wS0kg2;
                    n8e3u9rp2.QVd7WzeM = j;
                    n8e3u9rp2.LyrUgTu = 1;
                    obj = qytrlm.f6rOkeW(xpik6, oeH2scV0n, r1, n8e3u9rp2);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j3 = n8e3u9rp2.QVd7WzeM;
                    PoseTrack_WS0kg wS0kg3 = n8e3u9rp2.AAWjF6fH;
                    PoseTrack_gUo9vfan guo9vfan3 = n8e3u9rp2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j = j3;
                    wS0kg2 = wS0kg3;
                    guo9vfan2 = guo9vfan3;
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                l844Z(guo9vfan2, wS0kg2);
                if (wS0kg2.LyrUgTu != null) {
                    O9qLqebju.f6rOkeW.whjgU(guo9vfan2, ((SuirMGP) yluyeVar.ADIKda).UgSSdblux);
                }
                if (wS0kg2.LyrUgTu != null) {
                    return yluyeVar;
                }
                ek2NqIQd ek2nqiqd2 = l844Z;
                Object obj2 = yluyeVar.ADIKda;
                ek2nqiqd2.getClass();
                obj2.getClass();
                synchronized (ek2nqiqd2.UgSSdblux) {
                    try {
                        if (j == ek2nqiqd2.HFMOOd6dn) {
                            OeH2scV0n oeH2scV0n2 = ek2nqiqd2.AAWjF6fH;
                            if (oeH2scV0n2 != null) {
                                oeH2scV0n2.f6rOkeW();
                            }
                            ek2nqiqd2.AAWjF6fH = null;
                            long j4 = ek2nqiqd2.pCMOplmOO + 1;
                            ek2nqiqd2.pCMOplmOO = j4;
                            Object obj3 = ((Number) ek2nqiqd2.whjgU.invoke(obj2)).longValue() <= ek2nqiqd2.f6rOkeW ? obj2 : null;
                            ek2nqiqd2.ADIKda = obj3;
                            if (obj3 != null) {
                                ((Number) ek2nqiqd2.ul9uLJUM.f6rOkeW()).longValue();
                                ek2nqiqd2.AAWjF6fH = (OeH2scV0n) ek2nqiqd2.l844Z.invoke(Long.valueOf(ek2nqiqd2.ezDzCv6), new b3qBX(ek2nqiqd2, j4, i4));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return yluyeVar;
            }
        }
        n8e3u9rp = new n8e3U9rp(this, zoQjxgQI);
        n8e3U9rp n8e3u9rp22 = n8e3u9rp;
        Object obj4 = n8e3u9rp22.ETXmI;
        cHVQD chvqd2 = cHVQD.ADIKda;
        i2 = n8e3u9rp22.LyrUgTu;
        int i42 = 1;
        if (i2 != 0) {
        }
        DataModel_yluye yluyeVar2 = (DataModel_yluye) obj4;
        l844Z(guo9vfan2, wS0kg2);
        if (wS0kg2.LyrUgTu != null) {
        }
        if (wS0kg2.LyrUgTu != null) {
        }
    }
}
