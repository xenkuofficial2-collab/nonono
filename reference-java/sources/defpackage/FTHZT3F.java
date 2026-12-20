package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class FTHZT3F {
    public static final FTHZT3F f6rOkeW = new FTHZT3F();
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    public final synchronized zCcrOzCJ3 f6rOkeW(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n) {
        MLInfer_qojzka YjE2wtb2;
        faUi95Od faui95od;
        oc864eBag O6GpiiET;
        try {
            guo9vfan.getClass();
            oeH2scV0n.getClass();
            vIMA6 vima6 = guo9vfan.v1apS;
            if (vima6 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str = guo9vfan.O6GpiiET;
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Model3D_ts1 ts1Var = RVJpBz4d8.QVd7WzeM;
            YjE2wtb2 = Model3D_ts1.YjE2wtb2(str);
            vIMA6 f6rOkeW2 = vIMA6.f6rOkeW(vima6.ezDzCv6(), v9PYFr2V.wG8XtF(Math.min(vima6.f6rOkeW, vima6.whjgU), 0.06f, 4.0f, 1.0f), TimelineKeyframeEngine.ezDzCv6, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, true, null, null, 0L, null, 3940);
            MEZxeXi mEZxeXi = new MEZxeXi(str, YjE2wtb2, f6rOkeW2);
            LinkedHashMap linkedHashMap = whjgU;
            XkvuHAP7 xkvuHAP7 = (XkvuHAP7) linkedHashMap.remove(mEZxeXi);
            if (xkvuHAP7 != null) {
                linkedHashMap.put(mEZxeXi, xkvuHAP7);
                faui95od = null;
            } else {
                gUgBW1mY gugbw1my = LIjGp.f6rOkeW;
                Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(f6rOkeW2, 20, oeH2scV0n);
                vIMA6 ezDzCv6 = f6rOkeW2.ezDzCv6();
                float f = f6rOkeW2.ul9uLJUM;
                float f2 = f6rOkeW2.l844Z;
                oc864eBag f6rOkeW3 = LIjGp.f6rOkeW(new qFHqO44H(ezDzCv6, Math.max(f, 2.0f * f2), f2), f6rOkeW2.VqSO4Lt * 24, d7qc5z58);
                if (f6rOkeW3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                Hgara j8bBm6Bc = ts1Var.j8bBm6Bc(str, f6rOkeW3, YjE2wtb2, oeH2scV0n);
                HashMap hashMap = new HashMap();
                ArrayList arrayList = f6rOkeW3.f6rOkeW;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    boolean Ads_z = true;
                    if (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        int i3 = i + 1;
                        if (i < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        bLo1z0 blo1z0 = (bLo1z0) obj;
                        if (i % 4096 == 0) {
                            oeH2scV0n.f6rOkeW();
                        }
                        Float valueOf = Float.valueOf(blo1z0.f6rOkeW.f6rOkeW);
                        Float valueOf2 = Float.valueOf(blo1z0.f6rOkeW.whjgU);
                        if (blo1z0.f6rOkeW.ezDzCv6 >= TimelineKeyframeEngine.ezDzCv6) {
                            Ads_z = false;
                        }
                        hashMap.putIfAbsent(new DataModel_ghIqyIBc(valueOf, valueOf2, Boolean.valueOf(Ads_z)), j8bBm6Bc.whjgU(i));
                        i = i3;
                    } else {
                        faui95od = null;
                        xkvuHAP7 = new XkvuHAP7((vima6.VqSO4Lt * 32) + (hashMap.size() * 160), hashMap);
                        whjgU.put(mEZxeXi, xkvuHAP7);
                        while (true) {
                            LinkedHashMap linkedHashMap2 = whjgU;
                            if (linkedHashMap2.size() <= 1) {
                                break;
                            }
                            if (linkedHashMap2.size() <= 16) {
                                Collection values = linkedHashMap2.values();
                                values.getClass();
                                Iterator it = values.iterator();
                                long j = 0;
                                while (it.hasNext()) {
                                    j += ((XkvuHAP7) it.next()).whjgU;
                                }
                                if (j <= 8388608) {
                                    break;
                                }
                            }
                            LinkedHashMap linkedHashMap3 = whjgU;
                            Set keySet = linkedHashMap3.keySet();
                            keySet.getClass();
                            linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet));
                        }
                    }
                }
            }
            O6GpiiET = Timeline_an1.O6GpiiET(vima6, oeH2scV0n, new PoseTrack_aKkBB3WU(xkvuHAP7, 4, vima6.ul9uLJUM().f6rOkeW().f6rOkeW));
            if (O6GpiiET == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return new zCcrOzCJ3(O6GpiiET, YjE2wtb2.ezDzCv6(), faui95od);
    }
}
