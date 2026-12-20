package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class lQj42vqeC {
    public static final List f6rOkeW;

    static {
        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
        FLGa5 fLGa5 = new FLGa5(XcKdE5p6S.JDp16);
        FLGa5 fLGa52 = new FLGa5(XcKdE5p6S.rDKpR1);
        FLGa5 fLGa53 = new FLGa5(XcKdE5p6S.efpUr);
        FLGa5 fLGa54 = new FLGa5(XcKdE5p6S.lfEweIeJ);
        FLGa5 fLGa55 = new FLGa5(XcKdE5p6S.wDcZsq);
        int i = tIm1TTabZ.UhKhm3qDn;
        f6rOkeW = oq9Xze3p.w1oFEcp8(fLGa5, fLGa52, fLGa53, fLGa54, fLGa55, new FLGa5(tIm1TTabZ.HyZdy), new FLGa5(tIm1TTabZ.vnhhF08tq), new FLGa5(XcKdE5p6S.LjzdkTaiR));
    }

    public static final long HFMOOd6dn(float f, float f2, float f3, long j) {
        float intBitsToFloat = (f2 * f) + Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = (f3 * f) + Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final List UgSSdblux(Ixl3hV35m ixl3hV35m, long j, float f) {
        ixl3hV35m.getClass();
        int ordinal = ixl3hV35m.ordinal();
        int i = 0;
        if (ordinal == 0) {
            ArrayList arrayList = new ArrayList(40);
            while (i < 40) {
                double d = ((i * 2.0d) * 3.141592653589793d) / 40.0d;
                arrayList.add(new GXIrryl0(HFMOOd6dn(f, (float) Math.cos(d), (float) Math.sin(d), j)));
                i++;
            }
            return arrayList;
        }
        if (ordinal == 1) {
            return oq9Xze3p.w1oFEcp8(new GXIrryl0(HFMOOd6dn(f, -0.86f, -0.86f, j)), new GXIrryl0(HFMOOd6dn(f, 0.86f, -0.86f, j)), new GXIrryl0(HFMOOd6dn(f, 0.86f, 0.86f, j)), new GXIrryl0(HFMOOd6dn(f, -0.86f, 0.86f, j)));
        }
        if (ordinal == 2) {
            return oq9Xze3p.w1oFEcp8(new GXIrryl0(HFMOOd6dn(f, TimelineKeyframeEngine.ezDzCv6, -1.0f, j)), new GXIrryl0(HFMOOd6dn(f, 1.0f, TimelineKeyframeEngine.ezDzCv6, j)), new GXIrryl0(HFMOOd6dn(f, TimelineKeyframeEngine.ezDzCv6, 1.0f, j)), new GXIrryl0(HFMOOd6dn(f, -1.0f, TimelineKeyframeEngine.ezDzCv6, j)));
        }
        if (ordinal == 3) {
            return oq9Xze3p.w1oFEcp8(new GXIrryl0(HFMOOd6dn(f, -0.34f, -1.0f, j)), new GXIrryl0(HFMOOd6dn(f, 0.34f, -1.0f, j)), new GXIrryl0(HFMOOd6dn(f, 0.34f, -0.34f, j)), new GXIrryl0(HFMOOd6dn(f, 1.0f, -0.34f, j)), new GXIrryl0(HFMOOd6dn(f, 1.0f, 0.34f, j)), new GXIrryl0(HFMOOd6dn(f, 0.34f, 0.34f, j)), new GXIrryl0(HFMOOd6dn(f, 0.34f, 1.0f, j)), new GXIrryl0(HFMOOd6dn(f, -0.34f, 1.0f, j)), new GXIrryl0(HFMOOd6dn(f, -0.34f, 0.34f, j)), new GXIrryl0(HFMOOd6dn(f, -1.0f, 0.34f, j)), new GXIrryl0(HFMOOd6dn(f, -1.0f, -0.34f, j)), new GXIrryl0(HFMOOd6dn(f, -0.34f, -0.34f, j)));
        }
        if (ordinal == 4) {
            return oq9Xze3p.w1oFEcp8(new GXIrryl0(HFMOOd6dn(f, -0.16f, -0.5f, j)), new GXIrryl0(HFMOOd6dn(f, -0.42f, -0.5f, j)), new GXIrryl0(HFMOOd6dn(f, TimelineKeyframeEngine.ezDzCv6, -1.0f, j)), new GXIrryl0(HFMOOd6dn(f, 0.42f, -0.5f, j)), new GXIrryl0(HFMOOd6dn(f, 0.16f, -0.5f, j)), new GXIrryl0(HFMOOd6dn(f, 0.16f, -0.16f, j)), new GXIrryl0(HFMOOd6dn(f, 0.5f, -0.16f, j)), new GXIrryl0(HFMOOd6dn(f, 0.5f, -0.42f, j)), new GXIrryl0(HFMOOd6dn(f, 1.0f, TimelineKeyframeEngine.ezDzCv6, j)), new GXIrryl0(HFMOOd6dn(f, 0.5f, 0.42f, j)), new GXIrryl0(HFMOOd6dn(f, 0.5f, 0.16f, j)), new GXIrryl0(HFMOOd6dn(f, 0.16f, 0.16f, j)), new GXIrryl0(HFMOOd6dn(f, 0.16f, 0.5f, j)), new GXIrryl0(HFMOOd6dn(f, 0.42f, 0.5f, j)), new GXIrryl0(HFMOOd6dn(f, TimelineKeyframeEngine.ezDzCv6, 1.0f, j)), new GXIrryl0(HFMOOd6dn(f, -0.42f, 0.5f, j)), new GXIrryl0(HFMOOd6dn(f, -0.16f, 0.5f, j)), new GXIrryl0(HFMOOd6dn(f, -0.16f, 0.16f, j)), new GXIrryl0(HFMOOd6dn(f, -0.5f, 0.16f, j)), new GXIrryl0(HFMOOd6dn(f, -0.5f, 0.42f, j)), new GXIrryl0(HFMOOd6dn(f, -1.0f, TimelineKeyframeEngine.ezDzCv6, j)), new GXIrryl0(HFMOOd6dn(f, -0.5f, -0.42f, j)), new GXIrryl0(HFMOOd6dn(f, -0.5f, -0.16f, j)), new GXIrryl0(HFMOOd6dn(f, -0.16f, -0.16f, j)));
        }
        if (ordinal != 5) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(10);
        while (i < 10) {
            double d2 = ((i * 3.141592653589793d) / 5.0d) - 1.5707963267948966d;
            double d3 = i % 2 == 0 ? 1.0d : 0.45d;
            arrayList2.add(new GXIrryl0(HFMOOd6dn(f, (float) (Math.cos(d2) * d3), (float) (Math.sin(d2) * d3), j)));
            i++;
        }
        return arrayList2;
    }

    public static final long ezDzCv6(int i) {
        List list = f6rOkeW;
        return ((FLGa5) ((i < 0 || i >= list.size()) ? new FLGa5(((FLGa5) list.get(0)).f6rOkeW) : list.get(i))).f6rOkeW;
    }

    public static final void f6rOkeW(Model3D_eCfmV ecfmv, Map map, Rm7UYhg rm7UYhg, float f, String str, G47j96X g47j96X, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        rm7UYhg.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(-800982667);
        int i2 = i | (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS.ADIKda(map) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(g47j96X) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = Z4fwu.f6rOkeW();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            OEaAD oEaAD = (OEaAD) NypfFTf;
            boolean ADIKda = a9wpCYS.ADIKda(ecfmv) | a9wpCYS.ADIKda(map) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((458752 & i2) == 131072) | ((i2 & 57344) == 16384) | a9wpCYS.ADIKda(oEaAD);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf2 == ss1Var) {
                Graphics_szUOpf szuopf = new Graphics_szUOpf(ecfmv, map, rm7UYhg, f, g47j96X, str, oEaAD, 1);
                a9wpCYS.IlzY9q(szuopf);
                NypfFTf2 = szuopf;
            }
            xxxbs82 = xxxbs8;
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf2, a9wpCYS, 6);
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_zNOKuDf(ecfmv, map, rm7UYhg, f, str, g47j96X, xxxbs82, i);
        }
    }

    public static final long l844Z(H2ruV h2ruV) {
        float f = h2ruV.f6rOkeW;
        float f2 = h2ruV.whjgU;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public static final void pCMOplmOO(OEaAD oEaAD, List list) {
        oEaAD.getClass();
        oEaAD.ETXmI();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            long j = ((GXIrryl0) obj).f6rOkeW;
            if (i == 0) {
                oEaAD.AAWjF6fH(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            } else {
                oEaAD.ADIKda(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            }
            i = i2;
        }
        oEaAD.UgSSdblux();
    }

    public static final H2ruV ul9uLJUM(EXcUavk eXcUavk, Map map, String str) {
        H2ruV h2ruV;
        if (str == null || (h2ruV = (H2ruV) map.get(str)) == null) {
            return null;
        }
        return (H2ruV) eXcUavk.invoke(h2ruV);
    }

    public static final List whjgU(Model3D_eCfmV ecfmv, Map map, Rm7UYhg rm7UYhg, float f, float f2, float f3, G47j96X g47j96X, float f4) {
        float f5;
        float f6;
        Iterator it;
        float UI_f7;
        ArrayList arrayList;
        PYCEQX6 pyceqx6;
        H2ruV h2ruV;
        ziZyFV zizyfv;
        float f8;
        float Ads_f9;
        G47j96X ezDzCv6;
        ecfmv.getClass();
        PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
        rm7UYhg.getClass();
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || f3 <= TimelineKeyframeEngine.ezDzCv6 || guo9vfan.u7AVZt5.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        float[] kYyJL6z = EffectDef_b22.kYyJL6z(guo9vfan, rm7UYhg, f, f2, f3);
        List list = guo9vfan.u7AVZt5;
        EXcUavk eXcUavk = new EXcUavk(f2, f3, 0, kYyJL6z);
        list.getClass();
        float f10 = g47j96X.f6rOkeW;
        float f11 = g47j96X.ezDzCv6;
        float f12 = g47j96X.whjgU;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        float f13 = f12;
        while (it2.hasNext()) {
            ziZyFV zizyfv2 = (ziZyFV) it2.next();
            WewPgth wewPgth = zizyfv2.ezDzCv6;
            String str = zizyfv2.f6rOkeW;
            List list2 = zizyfv2.ul9uLJUM;
            float f14 = zizyfv2.HFMOOd6dn;
            int ordinal = wewPgth.ordinal();
            if (ordinal != 0) {
                f6 = f11;
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        f5 = f10;
                        it = it2;
                        UI_f7 = f12;
                        arrayList = arrayList2;
                        H2ruV ul9uLJUM = ul9uLJUM(eXcUavk, map, (String) BVWVeKmIb.Jtx7w0m(list2));
                        if (ul9uLJUM != null) {
                            pyceqx6 = new PYCEQX6(zizyfv2, l844Z(ul9uLJUM), 30.0f * f4 * f14, null, null, null, 56);
                        }
                        pyceqx6 = null;
                    } else if (ordinal == 3) {
                        float f15 = 56.0f * f4 * f14;
                        H2ruV ul9uLJUM2 = ul9uLJUM(eXcUavk, map, (String) BVWVeKmIb.Jtx7w0m(list2));
                        if (ul9uLJUM2 != null) {
                            long l844Z = l844Z(ul9uLJUM2);
                            float f16 = 20.0f * f4;
                            zizyfv = zizyfv2;
                            f8 = 2.0f;
                            int i = (int) (l844Z >> 32);
                            float intBitsToFloat = Float.intBitsToFloat(i) + f16;
                            float f17 = f6 - f10;
                            if (f17 >= f15 && intBitsToFloat + f15 > f6) {
                                intBitsToFloat = (Float.intBitsToFloat(i) - f16) - f15;
                            }
                            Ads_f9 = f14;
                            arrayList = arrayList2;
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (l844Z & 4294967295L)) - (f15 / 2.0f);
                            if (f17 >= f15) {
                                intBitsToFloat = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, f10, f6 - f15);
                            }
                            float f18 = g47j96X.ul9uLJUM;
                            if (f18 - f12 >= f15) {
                                intBitsToFloat2 = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat2, f12, f18 - f15);
                            }
                            it = it2;
                            UI_f7 = f12;
                            f5 = f10;
                            ezDzCv6 = PoseTrack_RG1xsfDXV.ezDzCv6((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f15) << 32));
                        } else {
                            f5 = f10;
                            it = it2;
                            UI_f7 = f12;
                            arrayList = arrayList2;
                            zizyfv = zizyfv2;
                            f8 = 2.0f;
                            Ads_f9 = f14;
                            ezDzCv6 = PoseTrack_RG1xsfDXV.ezDzCv6((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L), (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L));
                            f13 = x81uH1X.kYyJL6z(f4, 8.0f, f15, f13);
                        }
                        H2ruV UhKhm3qDn = ecfmv.UhKhm3qDn(str, "stick");
                        pyceqx6 = new PYCEQX6(zizyfv, (Float.floatToRawIntBits((((ezDzCv6.ezDzCv6 - ezDzCv6.f6rOkeW) * (EffectDef_p54LN8d.j8bBm6Bc(UhKhm3qDn.f6rOkeW, -100.0f, 100.0f) / 100.0f)) / f8) + Float.intBitsToFloat((int) (ezDzCv6.whjgU() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ezDzCv6.whjgU() & 4294967295L)) - (((ezDzCv6.ul9uLJUM - ezDzCv6.whjgU) * (EffectDef_p54LN8d.j8bBm6Bc(UhKhm3qDn.whjgU, -100.0f, 100.0f) / 100.0f)) / f8)) & 4294967295L), 7.0f * f4 * Ads_f9, null, null, ezDzCv6, 24);
                    } else if (ordinal != 4) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                }
                f5 = f10;
                it = it2;
                UI_f7 = f12;
                arrayList = arrayList2;
                H2ruV h2ruV2 = (H2ruV) eXcUavk.invoke(ecfmv.UhKhm3qDn(str, "pos"));
                if (h2ruV2 != null) {
                    boolean Ads_z = zizyfv2.ezDzCv6 == WewPgth.AAWjF6fH;
                    long l844Z2 = l844Z(h2ruV2);
                    float f19 = f4 * 9.0f * f14;
                    GXIrryl0 gXIrryl0 = (!Ads_z || (h2ruV = (H2ruV) eXcUavk.invoke(ecfmv.UhKhm3qDn(str, "pole"))) == null) ? null : new GXIrryl0(l844Z(h2ruV));
                    H2ruV ul9uLJUM3 = ul9uLJUM(eXcUavk, map, (String) (Ads_z ? BVWVeKmIb.rhcemTaC(list2, 1) : BVWVeKmIb.Jtx7w0m(list2)));
                    pyceqx6 = new PYCEQX6(zizyfv2, l844Z2, f19, gXIrryl0, ul9uLJUM3 != null ? new GXIrryl0(l844Z(ul9uLJUM3)) : null, null, 32);
                }
                pyceqx6 = null;
            } else {
                f5 = f10;
                f6 = f11;
                it = it2;
                UI_f7 = f12;
                arrayList = arrayList2;
                H2ruV ul9uLJUM4 = ul9uLJUM(eXcUavk, map, (String) BVWVeKmIb.Jtx7w0m(list2));
                if (ul9uLJUM4 != null) {
                    pyceqx6 = new PYCEQX6(zizyfv2, l844Z(ul9uLJUM4), f4 * 9.0f * f14, null, null, null, 56);
                }
                pyceqx6 = null;
            }
            if (pyceqx6 != null) {
                arrayList.add(pyceqx6);
            }
            f11 = f6;
            arrayList2 = arrayList;
            f12 = UI_f7;
            it2 = it;
            f10 = f5;
        }
        return arrayList2;
    }
}
