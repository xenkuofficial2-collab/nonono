package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class zYXev9 implements HZG6iE9 {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ zYXev9(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        EoAodV eoAodV;
        Object f6rOkeW;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_a21.v1apS(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return rHta768t;
            case 1:
                ((Integer) obj).intValue();
                x1tKun x1tkun = (x1tKun) obj2;
                x1tkun.getClass();
                return x1tkun.l844Z;
            case 2:
                ((Float) obj2).floatValue();
                ((NwW454) obj).f6rOkeW();
                return rHta768t;
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                ((Integer) obj2).getClass();
                EffectDef_bapWYK.ezDzCv6(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return rHta768t;
            case 5:
                Qm9nea qm9nea = (Qm9nea) obj2;
                Map map = qm9nea.ADIKda;
                J0ipPBO j0ipPBO = qm9nea.AAWjF6fH;
                Object[] objArr = j0ipPBO.whjgU;
                Object[] objArr2 = j0ipPBO.ezDzCv6;
                long[] jArr = j0ipPBO.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj3 = objArr[i5];
                                    Map ul9uLJUM = ((DPe15PS) objArr2[i5]).ul9uLJUM();
                                    if (ul9uLJUM.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, ul9uLJUM);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 6:
                return obj2;
            case 7:
                Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) obj2;
                return oq9Xze3p.nxY6Wnl(zmx3Uz2p.AAWjF6fH, R1DwJQ.f6rOkeW(zmx3Uz2p.ADIKda, R1DwJQ.f6rOkeW, (na0xY48) obj));
            case 8:
                return Integer.valueOf(((YTBtfvRE4) obj2).f6rOkeW);
            case 9:
                ecOudK ecoudk = (ecOudK) obj2;
                return oq9Xze3p.nxY6Wnl(Float.valueOf(ecoudk.f6rOkeW), Float.valueOf(ecoudk.whjgU));
            case 10:
                na0xY48 na0xy48 = (na0xY48) obj;
                pouJZwH poujzwh = (pouJZwH) obj2;
                zqRE0 zqre0 = new zqRE0(poujzwh.f6rOkeW);
                JjPPhPYxJ jjPPhPYxJ = R1DwJQ.VqSO4Lt;
                return oq9Xze3p.nxY6Wnl(R1DwJQ.f6rOkeW(zqre0, jjPPhPYxJ, na0xy48), R1DwJQ.f6rOkeW(new zqRE0(poujzwh.whjgU), jjPPhPYxJ, na0xy48));
            case 11:
                return Integer.valueOf(((ZSYDwg6) obj2).ADIKda);
            case 12:
                DtLdCv dtLdCv = (DtLdCv) obj2;
                return oq9Xze3p.nxY6Wnl(dtLdCv.f6rOkeW, R1DwJQ.f6rOkeW(dtLdCv.whjgU, R1DwJQ.ADIKda, (na0xY48) obj));
            case 13:
                return Float.valueOf(((eCyatNGFH) obj2).f6rOkeW);
            case 14:
                na0xY48 na0xy482 = (na0xY48) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList.add(R1DwJQ.f6rOkeW((EMVySC3) list.get(i6), R1DwJQ.whjgU, na0xy482));
                }
                return arrayList;
            case 15:
                daAp3zg daap3zg = (daAp3zg) obj2;
                return oq9Xze3p.nxY6Wnl(Integer.valueOf((int) (daap3zg.f6rOkeW >> 32)), Integer.valueOf((int) (daap3zg.f6rOkeW & 4294967295L)));
            case 16:
                na0xY48 na0xy483 = (na0xY48) obj;
                PjpjxCns pjpjxCns = (PjpjxCns) obj2;
                return oq9Xze3p.nxY6Wnl(R1DwJQ.f6rOkeW(new FLGa5(pjpjxCns.f6rOkeW), R1DwJQ.K9OlLG, na0xy483), R1DwJQ.f6rOkeW(new GXIrryl0(pjpjxCns.whjgU), R1DwJQ.qLct9R1Ik, na0xy483), Float.valueOf(pjpjxCns.ezDzCv6));
            case 17:
                zqRE0 zqre02 = (zqRE0) obj2;
                return zqre02 != null ? zqRE0.f6rOkeW(zqre02.f6rOkeW, zqRE0.ezDzCv6) : false ? Boolean.FALSE : oq9Xze3p.nxY6Wnl(Float.valueOf(zqRE0.ezDzCv6(zqre02.f6rOkeW)), new w7oyHK(zqRE0.whjgU(zqre02.f6rOkeW)));
            case 18:
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj2;
                return gXIrryl0 != null ? GXIrryl0.ul9uLJUM(gXIrryl0.f6rOkeW, 9205357640488583168L) : false ? Boolean.FALSE : oq9Xze3p.nxY6Wnl(Float.valueOf(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32))), Float.valueOf(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L))));
            case 19:
                na0xY48 na0xy484 = (na0xY48) obj;
                List list2 = ((A92Mc) obj2).ADIKda;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    arrayList2.add(R1DwJQ.f6rOkeW((eW4MH2i) list2.get(i7), R1DwJQ.rGxYDgGQl, na0xy484));
                }
                return arrayList2;
            case 20:
                return ((eW4MH2i) obj2).f6rOkeW.toLanguageTag();
            case 21:
                ldNGI9Q ldngi9q = (ldNGI9Q) obj2;
                return oq9Xze3p.nxY6Wnl(new j0eQLLiV6(ldngi9q.f6rOkeW), new VAxUM(ldngi9q.whjgU), new f6oIwkX());
            case 22:
                na0xY48 na0xy485 = (na0xY48) obj;
                EMVySC3 eMVySC3 = (EMVySC3) obj2;
                Object obj4 = eMVySC3.f6rOkeW;
                if (obj4 instanceof DkCIqBJM) {
                    eoAodV = EoAodV.ADIKda;
                } else if (obj4 instanceof lgwbZ1J) {
                    eoAodV = EoAodV.AAWjF6fH;
                } else if (obj4 instanceof NalRU9SBo) {
                    eoAodV = EoAodV.QVd7WzeM;
                } else if (obj4 instanceof jRjEp) {
                    eoAodV = EoAodV.ETXmI;
                } else if (obj4 instanceof DtLdCv) {
                    eoAodV = EoAodV.yzolvGg;
                } else if (obj4 instanceof whm5RL9xi) {
                    eoAodV = EoAodV.LyrUgTu;
                } else {
                    if (!(obj4 instanceof QVMfqpGX2)) {
                        Analytics_xd5R7wH.whjgU();
                        return null;
                    }
                    eoAodV = EoAodV.wZgCypW;
                }
                switch (eoAodV.ordinal()) {
                    case 0:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((DkCIqBJM) obj4, R1DwJQ.HFMOOd6dn, na0xy485);
                        break;
                    case 1:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((lgwbZ1J) obj4, R1DwJQ.pCMOplmOO, na0xy485);
                        break;
                    case 2:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((NalRU9SBo) obj4, R1DwJQ.ezDzCv6, na0xy485);
                        break;
                    case 3:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((jRjEp) obj4, R1DwJQ.ul9uLJUM, na0xy485);
                        break;
                    case 4:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((DtLdCv) obj4, R1DwJQ.l844Z, na0xy485);
                        break;
                    case 5:
                        obj4.getClass();
                        f6rOkeW = R1DwJQ.f6rOkeW((whm5RL9xi) obj4, R1DwJQ.UgSSdblux, na0xy485);
                        break;
                    case 6:
                        obj4.getClass();
                        f6rOkeW = ((QVMfqpGX2) obj4).f6rOkeW;
                        break;
                    default:
                        Analytics_hLre3N.ADIKda();
                        return null;
                }
                return oq9Xze3p.nxY6Wnl(eoAodV, f6rOkeW, Integer.valueOf(eMVySC3.whjgU), Integer.valueOf(eMVySC3.ezDzCv6), eMVySC3.ul9uLJUM);
            case 23:
                whm5RL9xi whm5rl9xi = (whm5RL9xi) obj2;
                return oq9Xze3p.nxY6Wnl(whm5rl9xi.f6rOkeW, R1DwJQ.f6rOkeW(whm5rl9xi.whjgU, R1DwJQ.ADIKda, (na0xY48) obj));
            case 24:
                return ((NalRU9SBo) obj2).f6rOkeW;
            case 25:
                return ((jRjEp) obj2).f6rOkeW;
            case 26:
                na0xY48 na0xy486 = (na0xY48) obj;
                DkCIqBJM dkCIqBJM = (DkCIqBJM) obj2;
                SZcY8lIx sZcY8lIx = new SZcY8lIx(dkCIqBJM.f6rOkeW);
                XtwLroR xtwLroR = new XtwLroR(dkCIqBJM.whjgU);
                Object f6rOkeW2 = R1DwJQ.f6rOkeW(new zqRE0(dkCIqBJM.ezDzCv6), R1DwJQ.VqSO4Lt, na0xy486);
                pouJZwH poujzwh2 = dkCIqBJM.ul9uLJUM;
                pouJZwH poujzwh3 = pouJZwH.ezDzCv6;
                Object f6rOkeW3 = R1DwJQ.f6rOkeW(poujzwh2, R1DwJQ.ETXmI, na0xy486);
                Object f6rOkeW4 = R1DwJQ.f6rOkeW(dkCIqBJM.l844Z, EffectDef_b22.LyrUgTu, na0xy486);
                ldNGI9Q ldngi9q2 = dkCIqBJM.UgSSdblux;
                ldNGI9Q ldngi9q3 = ldNGI9Q.ezDzCv6;
                return oq9Xze3p.nxY6Wnl(sZcY8lIx, xtwLroR, f6rOkeW2, f6rOkeW3, f6rOkeW4, R1DwJQ.f6rOkeW(ldngi9q2, R1DwJQ.O6GpiiET, na0xy486), R1DwJQ.f6rOkeW(new I2KkVdF(dkCIqBJM.HFMOOd6dn), EffectDef_b22.wZgCypW, na0xy486), new S5CVT(dkCIqBJM.pCMOplmOO), R1DwJQ.f6rOkeW(dkCIqBJM.ADIKda, EffectDef_b22.K9OlLG, na0xy486));
            case 27:
                na0xY48 na0xy487 = (na0xY48) obj;
                lgwbZ1J lgwbz1j = (lgwbZ1J) obj2;
                FLGa5 fLGa5 = new FLGa5(lgwbz1j.f6rOkeW.f6rOkeW());
                JjPPhPYxJ jjPPhPYxJ2 = R1DwJQ.K9OlLG;
                Object f6rOkeW5 = R1DwJQ.f6rOkeW(fLGa5, jjPPhPYxJ2, na0xy487);
                zqRE0 zqre03 = new zqRE0(lgwbz1j.whjgU);
                JjPPhPYxJ jjPPhPYxJ3 = R1DwJQ.VqSO4Lt;
                Object f6rOkeW6 = R1DwJQ.f6rOkeW(zqre03, jjPPhPYxJ3, na0xy487);
                ZSYDwg6 zSYDwg6 = lgwbz1j.ezDzCv6;
                ZSYDwg6 zSYDwg62 = ZSYDwg6.AAWjF6fH;
                Object f6rOkeW7 = R1DwJQ.f6rOkeW(zSYDwg6, R1DwJQ.yzolvGg, na0xy487);
                guTeYB guteyb = lgwbz1j.ul9uLJUM;
                WBBd5wyS wBBd5wyS = lgwbz1j.l844Z;
                String str = lgwbz1j.HFMOOd6dn;
                Object f6rOkeW8 = R1DwJQ.f6rOkeW(new zqRE0(lgwbz1j.pCMOplmOO), jjPPhPYxJ3, na0xy487);
                Object f6rOkeW9 = R1DwJQ.f6rOkeW(lgwbz1j.ADIKda, R1DwJQ.LyrUgTu, na0xy487);
                Object f6rOkeW10 = R1DwJQ.f6rOkeW(lgwbz1j.AAWjF6fH, R1DwJQ.QVd7WzeM, na0xy487);
                A92Mc a92Mc = lgwbz1j.QVd7WzeM;
                A92Mc a92Mc2 = A92Mc.QVd7WzeM;
                Object f6rOkeW11 = R1DwJQ.f6rOkeW(a92Mc, R1DwJQ.rj2oTU, na0xy487);
                Object f6rOkeW12 = R1DwJQ.f6rOkeW(new FLGa5(lgwbz1j.ETXmI), jjPPhPYxJ2, na0xy487);
                Object f6rOkeW13 = R1DwJQ.f6rOkeW(lgwbz1j.yzolvGg, R1DwJQ.AAWjF6fH, na0xy487);
                PjpjxCns pjpjxCns2 = lgwbz1j.LyrUgTu;
                PjpjxCns pjpjxCns3 = PjpjxCns.ul9uLJUM;
                return oq9Xze3p.nxY6Wnl(f6rOkeW5, f6rOkeW6, f6rOkeW7, guteyb, wBBd5wyS, -1, str, f6rOkeW8, f6rOkeW9, f6rOkeW10, f6rOkeW11, f6rOkeW12, f6rOkeW13, R1DwJQ.f6rOkeW(pjpjxCns2, R1DwJQ.wZgCypW, na0xy487));
            case 28:
                na0xY48 na0xy488 = (na0xY48) obj;
                mNIwt mniwt = (mNIwt) obj2;
                lgwbZ1J lgwbz1j2 = mniwt.f6rOkeW;
                WorkMgr_kKz4q kkz4q = R1DwJQ.pCMOplmOO;
                return oq9Xze3p.nxY6Wnl(R1DwJQ.f6rOkeW(lgwbz1j2, kkz4q, na0xy488), R1DwJQ.f6rOkeW(mniwt.whjgU, kkz4q, na0xy488), R1DwJQ.f6rOkeW(mniwt.ezDzCv6, kkz4q, na0xy488), R1DwJQ.f6rOkeW(mniwt.ul9uLJUM, kkz4q, na0xy488));
            default:
                Boolean valueOf = Boolean.valueOf(((BWQl4C) obj2).f6rOkeW);
                WorkMgr_kKz4q kkz4q2 = R1DwJQ.f6rOkeW;
                return oq9Xze3p.nxY6Wnl(valueOf, new K4kBv());
        }
    }

    public /* synthetic */ zYXev9(int i, int i2) {
        this.ADIKda = i2;
    }
}
