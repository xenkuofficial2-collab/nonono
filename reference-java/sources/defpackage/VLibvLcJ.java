package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class VLibvLcJ {
    public static final AW1fgN wZgCypW = EffectDef_VVuLd.whjgU(EffectDef_P7QN3tBz.IexGxNR(Graphics_ucfY3hUbt.whjgU(), c3510L.f6rOkeW));
    public final LinkedHashMap AAWjF6fH;
    public final LinkedHashMap ADIKda;
    public boolean ETXmI;
    public final gUgBW1mY HFMOOd6dn;
    public long LyrUgTu;
    public final LinkedHashMap QVd7WzeM;
    public final dLG4I UgSSdblux;
    public final int ezDzCv6;
    public final vcdmTr f6rOkeW;
    public final dLG4I l844Z;
    public final LinkedHashMap pCMOplmOO;
    public final OeH2scV0n ul9uLJUM;
    public final long whjgU;
    public Object yzolvGg;

    public VLibvLcJ(int i, OeH2scV0n oeH2scV0n) {
        kqYm6ZB kqym6zb = new kqYm6ZB(4, Graphics_negxZ5q.f6rOkeW, Graphics_negxZ5q.class, "snapshot", "snapshot(Lcom/angkin/keyflow/model/LayerContent;Ljava/lang/String;Ljava/lang/String;J)Lcom/angkin/keyflow/model3d/ModelShapeSpec;", 0, 0);
        oeH2scV0n = (i & 8) != 0 ? new GLRender_PvFTkx0(24) : oeH2scV0n;
        qvLrDS qvlrds = new qvLrDS(26);
        aCbh91Rx acbh91rx = new aCbh91Rx(1, Tk7Rnue.f6rOkeW, Tk7Rnue.class, "layout", "layout(Lcom/angkin/keyflow/model3d/ModelTextSpec;)Lcom/angkin/keyflow/model3d/ModelTextLayout;", 0, 0, 2);
        this.f6rOkeW = kqym6zb;
        this.whjgU = 8388608L;
        this.ezDzCv6 = 64;
        this.ul9uLJUM = oeH2scV0n;
        this.l844Z = qvlrds;
        this.UgSSdblux = acbh91rx;
        this.HFMOOd6dn = new gUgBW1mY(7);
        this.pCMOplmOO = new LinkedHashMap();
        this.ADIKda = new LinkedHashMap();
        this.AAWjF6fH = new LinkedHashMap();
        this.QVd7WzeM = new LinkedHashMap();
    }

    public static long ezDzCv6(BR5hKZl9 bR5hKZl9) {
        List list;
        I3SCFW i3scfw = bR5hKZl9 instanceof I3SCFW ? (I3SCFW) bR5hKZl9 : null;
        long j = 0;
        if (i3scfw != null && (list = i3scfw.f6rOkeW) != null) {
            while (list.iterator().hasNext()) {
                j += ((TIe1hOChq) r4.next()).f6rOkeW.size();
            }
        }
        return (j * 160) + 128;
    }

    public final Graphics_bERKTYS2P f6rOkeW(HZG6iE9 hZG6iE9, List list, HZG6iE9 hZG6iE92) {
        list.getClass();
        hZG6iE92.getClass();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        return new Graphics_bERKTYS2P(hZG6iE9, linkedHashMap, this, hZG6iE92, 15);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0110 A[Catch: all -> 0x015a, TRY_ENTER, TryCatch #4 {all -> 0x015a, blocks: (B:59:0x0100, B:62:0x0110, B:64:0x0116, B:164:0x0122, B:166:0x0128, B:168:0x012e, B:169:0x013d, B:171:0x0143, B:173:0x015d, B:186:0x0163, B:176:0x0174, B:182:0x0187), top: B:58:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ae A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #1 {all -> 0x01b2, blocks: (B:70:0x01a6, B:72:0x01ae), top: B:69:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c2 A[Catch: all -> 0x02a7, TRY_LEAVE, TryCatch #3 {all -> 0x02a7, blocks: (B:142:0x0271, B:143:0x0277, B:145:0x027e, B:147:0x0284, B:148:0x0293, B:150:0x0299, B:156:0x02af, B:96:0x02c2), top: B:141:0x0271 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lfMxK whjgU(lfMxK lfmxk, wrznDVW wrzndvw, long j, HZG6iE9 hZG6iE9) {
        boolean Ads_z;
        XL0Roipkb xL0Roipkb;
        BR5hKZl9 bR5hKZl9;
        Object kigalsy;
        gUgBW1mY gugbw1my;
        boolean containsKey;
        vIMA6 vima6;
        VFweMa vFweMa;
        VFweMa vFweMa2;
        BNCXrIt bNCXrIt;
        boolean z2;
        XL0Roipkb xL0Roipkb2;
        vIMA6 vima62;
        Float f;
        Exception exc;
        boolean z3;
        BR5hKZl9 bR5hKZl92;
        LinkedHashMap linkedHashMap = this.pCMOplmOO;
        hZG6iE9.getClass();
        PoseTrack_gUo9vfan guo9vfan = lfmxk.f6rOkeW;
        vIMA6 vima63 = guo9vfan.v1apS;
        String str = guo9vfan.f6rOkeW;
        BNCXrIt bNCXrIt2 = guo9vfan.rj2oTU;
        boolean Ads_z4 = (vima63 == null || guo9vfan.O6GpiiET == null) ? false : true;
        boolean z5 = (vima63 == null || !vima63.AAWjF6fH || Ads_z4) ? false : true;
        try {
            try {
                if ((vima63 != null ? vima63.QVd7WzeM : null) == null) {
                    if ((bNCXrIt2 != null ? bNCXrIt2.AAWjF6fH : null) == null) {
                        Ads_z = false;
                        xL0Roipkb = XL0Roipkb.AAWjF6fH;
                        if (z5 && !Ads_z) {
                            if (!Ads_z4) {
                                xL0Roipkb = XL0Roipkb.ADIKda;
                            }
                            return lfMxK.f6rOkeW(lfmxk, null, false, xL0Roipkb, null, 23);
                        }
                        XL0Roipkb xL0Roipkb3 = !Ads_z4 ? xL0Roipkb : null;
                        XL0Roipkb xL0Roipkb4 = XL0Roipkb.ETXmI;
                        if (z5) {
                            if (wrzndvw != null) {
                                try {
                                    try {
                                        bR5hKZl92 = (BR5hKZl9) hZG6iE9.invoke(wrzndvw, Long.valueOf(j));
                                    } catch (Exception unused) {
                                        bR5hKZl92 = null;
                                        xL0Roipkb3 = xL0Roipkb4;
                                        bR5hKZl9 = bR5hKZl92;
                                        if (bR5hKZl9 != null) {
                                        }
                                        XL0Roipkb xL0Roipkb5 = xL0Roipkb3;
                                        if (bR5hKZl9 != null) {
                                        }
                                        if (vima63 == null) {
                                        }
                                        if (r2 == null) {
                                        }
                                        Object obj = kigalsy;
                                        dXFyw dxfyw = new dXFyw(vima63, r2, r3, obj, this);
                                        LinkedHashMap linkedHashMap2 = this.ADIKda;
                                        gugbw1my = this.HFMOOd6dn;
                                        gugbw1my.DeqBrqJkz();
                                        containsKey = linkedHashMap.containsKey(obj);
                                        boolean z6 = Ads_z;
                                        long j2 = this.whjgU;
                                        int i = this.ezDzCv6;
                                        if (containsKey) {
                                        }
                                        vima6 = vima63;
                                        gugbw1my.DeqBrqJkz();
                                        vFweMa = (VFweMa) linkedHashMap.remove(obj);
                                        if (vFweMa != null) {
                                        }
                                        if (vFweMa == null) {
                                        }
                                        if (vFweMa == null) {
                                        }
                                        vIMA6 vima64 = vima6;
                                        gugbw1my.DeqBrqJkz();
                                        LinkedHashMap linkedHashMap3 = this.AAWjF6fH;
                                        if (vFweMa != null) {
                                        }
                                        if (vFweMa == null) {
                                        }
                                        if (vFweMa2 == null) {
                                        }
                                        if (vFweMa2 != null) {
                                        }
                                        z2 = true;
                                        if (vFweMa == null) {
                                        }
                                        if (!Ads_z4) {
                                        }
                                        xL0Roipkb2 = xL0Roipkb;
                                        return lfMxK.f6rOkeW(lfmxk, guo9vfan, r2, xL0Roipkb2, null, 16);
                                    }
                                } catch (Exception unused2) {
                                }
                                bR5hKZl9 = bR5hKZl92;
                                if (bR5hKZl9 != null && z5 && !Ads_z) {
                                    if (xL0Roipkb3 != null) {
                                        return lfMxK.f6rOkeW(lfmxk, null, false, xL0Roipkb3, null, 21);
                                    }
                                    Analytics_hLre3N.wZgCypW("Required value was null.");
                                    return null;
                                }
                                XL0Roipkb xL0Roipkb52 = xL0Roipkb3;
                                wLxq8ly4U wlxq8ly4u = (bR5hKZl9 != null || vima63 == null) ? null : new wLxq8ly4U(bR5hKZl9, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO, vima63.ETXmI, vima63.yzolvGg);
                                if (vima63 == null) {
                                    kigalsy = new cxMzxoh4(wlxq8ly4u, vima63.ezDzCv6());
                                } else {
                                    List list = Model3D_kWqxv.f6rOkeW;
                                    if (bNCXrIt2 == null) {
                                        Analytics_hLre3N.wZgCypW("Required value was null.");
                                        return null;
                                    }
                                    kigalsy = new kiGAlsY(Model3D_kWqxv.ul9uLJUM(bNCXrIt2));
                                }
                                long ezDzCv6 = wlxq8ly4u == null ? ezDzCv6(wlxq8ly4u.f6rOkeW) : ((vima63 != null ? vima63.VqSO4Lt : 0) * 64) + 128;
                                Object obj2 = kigalsy;
                                dXFyw dxfyw2 = new dXFyw(vima63, wlxq8ly4u, ezDzCv6, obj2, this);
                                LinkedHashMap linkedHashMap22 = this.ADIKda;
                                gugbw1my = this.HFMOOd6dn;
                                gugbw1my.DeqBrqJkz();
                                containsKey = linkedHashMap.containsKey(obj2);
                                boolean z62 = Ads_z;
                                long j22 = this.whjgU;
                                int i2 = this.ezDzCv6;
                                if (!containsKey || linkedHashMap22.containsKey(obj2)) {
                                    vima6 = vima63;
                                } else {
                                    vima6 = vima63;
                                    if (!obj2.equals(this.yzolvGg)) {
                                        while (!linkedHashMap22.isEmpty()) {
                                            if (linkedHashMap22.size() < i2) {
                                                linkedHashMap22.values().getClass();
                                                long j3 = 0;
                                                for (Iterator it = r1.iterator(); it.hasNext(); it = it) {
                                                    j3 += ((Number) ((DataModel_yluye) it.next()).ADIKda).longValue();
                                                }
                                                if (j3 + ezDzCv6 <= j22) {
                                                    break;
                                                }
                                            }
                                            Set keySet = linkedHashMap22.keySet();
                                            keySet.getClass();
                                            linkedHashMap22.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                        }
                                        linkedHashMap22.put(obj2, new DataModel_yluye(Long.valueOf(ezDzCv6), dxfyw2));
                                        if (this.ETXmI) {
                                            z3 = false;
                                        } else {
                                            this.ETXmI = true;
                                            z3 = true;
                                        }
                                        gugbw1my.A05T2PMh();
                                        if (z3) {
                                            this.l844Z.invoke(new GLRender_N2FX9(10, this));
                                        }
                                        gugbw1my.DeqBrqJkz();
                                        vFweMa = (VFweMa) linkedHashMap.remove(obj2);
                                        if (vFweMa != null) {
                                            linkedHashMap.put(obj2, vFweMa);
                                        } else {
                                            vFweMa = null;
                                        }
                                        if (vFweMa == null && (exc = vFweMa.l844Z) != null) {
                                            return lfMxK.f6rOkeW(lfmxk, null, false, XL0Roipkb.K9OlLG, lwH0w.ETXmI("Extrude geometry failed: ", exc.getMessage()), 1);
                                        }
                                        if (vFweMa == null && vFweMa.f6rOkeW == null && vFweMa.whjgU == null) {
                                            if (!z62) {
                                                return lfMxK.f6rOkeW(lfmxk, null, false, xL0Roipkb4, null, 21);
                                            }
                                            PoseTrack_gUo9vfan guo9vfan2 = lfmxk.f6rOkeW;
                                            if (vima6 != null) {
                                                return lfMxK.f6rOkeW(whjgU(lfMxK.f6rOkeW(lfmxk, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, vIMA6.f6rOkeW(vima6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, null, 4087), null, null, null, null, null, 132120575), false, null, null, 30), null, j, hZG6iE9), null, false, xL0Roipkb4, null, 23);
                                            }
                                            Analytics_hLre3N.wZgCypW("Required value was null.");
                                            return null;
                                        }
                                        vIMA6 vima642 = vima6;
                                        gugbw1my.DeqBrqJkz();
                                        LinkedHashMap linkedHashMap32 = this.AAWjF6fH;
                                        if (vFweMa != null) {
                                            try {
                                                linkedHashMap32.remove(str);
                                                linkedHashMap32.put(str, vFweMa);
                                                while (linkedHashMap32.size() > 1) {
                                                    if (linkedHashMap32.size() <= i2) {
                                                        Collection values = linkedHashMap32.values();
                                                        values.getClass();
                                                        Iterator it2 = values.iterator();
                                                        long j4 = 0;
                                                        while (it2.hasNext()) {
                                                            j4 += ((VFweMa) it2.next()).ezDzCv6;
                                                        }
                                                        if (j4 <= j22) {
                                                            break;
                                                        }
                                                    }
                                                    Set keySet2 = linkedHashMap32.keySet();
                                                    keySet2.getClass();
                                                    linkedHashMap32.remove(BVWVeKmIb.vMWSEP5G(keySet2));
                                                }
                                            } finally {
                                            }
                                        }
                                        vFweMa2 = vFweMa == null ? (VFweMa) linkedHashMap32.get(str) : vFweMa;
                                        if (vFweMa2 == null && (vima62 = vFweMa2.f6rOkeW) != null) {
                                            if (vima642 == null) {
                                                Analytics_hLre3N.wZgCypW("Required value was null.");
                                                return null;
                                            }
                                            float f2 = vima642.ul9uLJUM;
                                            Float f3 = vima642.QVd7WzeM;
                                            if (f3 != null) {
                                                float floatValue = f3.floatValue();
                                                float min = Math.min(vima62.f6rOkeW, vima62.whjgU) * 0.06f;
                                                if (floatValue > min) {
                                                    floatValue = min;
                                                }
                                                f = Float.valueOf(floatValue);
                                            } else {
                                                f = null;
                                            }
                                            vIMA6 f6rOkeW = vIMA6.f6rOkeW(vima62, f2, TimelineKeyframeEngine.ezDzCv6, null, vima642.AAWjF6fH, f, vima642.ETXmI, vima642.yzolvGg, vima642.LyrUgTu, vima642.HFMOOd6dn, vima642.pCMOplmOO, vima642.ADIKda, null, 2054);
                                            guo9vfan = PoseTrack_gUo9vfan.f6rOkeW(lfmxk.f6rOkeW, Timeline_an1.qLct9R1Ik(f6rOkeW), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, f6rOkeW, null, null, null, null, null, 132120567);
                                        } else if (vFweMa2 != null && (bNCXrIt = vFweMa2.whjgU) != null) {
                                            if (bNCXrIt2 != null) {
                                                Analytics_hLre3N.wZgCypW("Required value was null.");
                                                return null;
                                            }
                                            z2 = true;
                                            BNCXrIt f6rOkeW2 = BNCXrIt.f6rOkeW(bNCXrIt2, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, bNCXrIt.pCMOplmOO, null, null, 895);
                                            List list2 = Model3D_kWqxv.f6rOkeW;
                                            guo9vfan = Model3D_kWqxv.pCMOplmOO(PoseTrack_gUo9vfan.f6rOkeW(lfmxk.f6rOkeW, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, f6rOkeW2, null, null, null, null, null, null, null, null, 133955583), f6rOkeW2.HFMOOd6dn);
                                            boolean z7 = vFweMa == null ? z2 : false;
                                            if (!Ads_z4) {
                                                if (vFweMa == null) {
                                                    xL0Roipkb = XL0Roipkb.yzolvGg;
                                                } else {
                                                    if (xL0Roipkb52 != null) {
                                                        xL0Roipkb2 = xL0Roipkb52;
                                                        return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
                                                    }
                                                    xL0Roipkb = vFweMa.ul9uLJUM > 1000 ? XL0Roipkb.wZgCypW : XL0Roipkb.LyrUgTu;
                                                }
                                            }
                                            xL0Roipkb2 = xL0Roipkb;
                                            return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
                                        }
                                        z2 = true;
                                        if (vFweMa == null) {
                                        }
                                        if (!Ads_z4) {
                                        }
                                        xL0Roipkb2 = xL0Roipkb;
                                        return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
                                    }
                                }
                                gugbw1my.DeqBrqJkz();
                                vFweMa = (VFweMa) linkedHashMap.remove(obj2);
                                if (vFweMa != null) {
                                }
                                if (vFweMa == null) {
                                }
                                if (vFweMa == null) {
                                }
                                vIMA6 vima6422 = vima6;
                                gugbw1my.DeqBrqJkz();
                                LinkedHashMap linkedHashMap322 = this.AAWjF6fH;
                                if (vFweMa != null) {
                                }
                                if (vFweMa == null) {
                                }
                                if (vFweMa2 == null) {
                                }
                                if (vFweMa2 != null) {
                                    if (bNCXrIt2 != null) {
                                    }
                                }
                                z2 = true;
                                if (vFweMa == null) {
                                }
                                if (!Ads_z4) {
                                }
                                xL0Roipkb2 = xL0Roipkb;
                                return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
                            }
                            xL0Roipkb3 = XL0Roipkb.QVd7WzeM;
                        }
                        bR5hKZl9 = null;
                        if (bR5hKZl9 != null) {
                        }
                        XL0Roipkb xL0Roipkb522 = xL0Roipkb3;
                        if (bR5hKZl9 != null) {
                        }
                        if (vima63 == null) {
                        }
                        if (wlxq8ly4u == null) {
                        }
                        Object obj22 = kigalsy;
                        dXFyw dxfyw22 = new dXFyw(vima63, wlxq8ly4u, ezDzCv6, obj22, this);
                        LinkedHashMap linkedHashMap222 = this.ADIKda;
                        gugbw1my = this.HFMOOd6dn;
                        gugbw1my.DeqBrqJkz();
                        containsKey = linkedHashMap.containsKey(obj22);
                        boolean z622 = Ads_z;
                        long j222 = this.whjgU;
                        int i22 = this.ezDzCv6;
                        if (containsKey) {
                        }
                        vima6 = vima63;
                        gugbw1my.DeqBrqJkz();
                        vFweMa = (VFweMa) linkedHashMap.remove(obj22);
                        if (vFweMa != null) {
                        }
                        if (vFweMa == null) {
                        }
                        if (vFweMa == null) {
                        }
                        vIMA6 vima64222 = vima6;
                        gugbw1my.DeqBrqJkz();
                        LinkedHashMap linkedHashMap3222 = this.AAWjF6fH;
                        if (vFweMa != null) {
                        }
                        if (vFweMa == null) {
                        }
                        if (vFweMa2 == null) {
                        }
                        if (vFweMa2 != null) {
                        }
                        z2 = true;
                        if (vFweMa == null) {
                        }
                        if (!Ads_z4) {
                        }
                        xL0Roipkb2 = xL0Roipkb;
                        return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
                    }
                }
                vFweMa = (VFweMa) linkedHashMap.remove(obj22);
                if (vFweMa != null) {
                }
                if (vFweMa == null) {
                }
                if (vFweMa == null) {
                }
                vIMA6 vima642222 = vima6;
                gugbw1my.DeqBrqJkz();
                LinkedHashMap linkedHashMap32222 = this.AAWjF6fH;
                if (vFweMa != null) {
                }
                if (vFweMa == null) {
                }
                if (vFweMa2 == null) {
                }
                if (vFweMa2 != null) {
                }
                z2 = true;
                if (vFweMa == null) {
                }
                if (!Ads_z4) {
                }
                xL0Roipkb2 = xL0Roipkb;
                return lfMxK.f6rOkeW(lfmxk, guo9vfan, z7, xL0Roipkb2, null, 16);
            } finally {
                gugbw1my.A05T2PMh();
            }
            containsKey = linkedHashMap.containsKey(obj22);
            boolean z6222 = Ads_z;
            long j2222 = this.whjgU;
            int i222 = this.ezDzCv6;
            if (containsKey) {
            }
            vima6 = vima63;
            gugbw1my.DeqBrqJkz();
        } finally {
        }
        Ads_z = true;
        xL0Roipkb = XL0Roipkb.AAWjF6fH;
        if (z5) {
        }
        if (!Ads_z4) {
        }
        XL0Roipkb xL0Roipkb42 = XL0Roipkb.ETXmI;
        if (z5) {
        }
        bR5hKZl9 = null;
        if (bR5hKZl9 != null) {
        }
        XL0Roipkb xL0Roipkb5222 = xL0Roipkb3;
        if (bR5hKZl9 != null) {
        }
        if (vima63 == null) {
        }
        if (wlxq8ly4u == null) {
        }
        Object obj222 = kigalsy;
        dXFyw dxfyw222 = new dXFyw(vima63, wlxq8ly4u, ezDzCv6, obj222, this);
        LinkedHashMap linkedHashMap2222 = this.ADIKda;
        gugbw1my = this.HFMOOd6dn;
        gugbw1my.DeqBrqJkz();
    }
}
