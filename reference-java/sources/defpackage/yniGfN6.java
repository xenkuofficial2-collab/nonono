package defpackage;

import com.google.android.play.core.assetpacks.bs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final /* synthetic */ class yniGfN6 implements Function {
    public final /* synthetic */ int f6rOkeW;
    public static final /* synthetic */ yniGfN6 whjgU = new yniGfN6(6);
    public static final /* synthetic */ yniGfN6 ezDzCv6 = new yniGfN6(7);

    public /* synthetic */ yniGfN6(int i) {
        this.f6rOkeW = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x031f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v26, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.lang.Object[]] */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        int length;
        int whjgU2;
        DataModel_rEtn1 retn1;
        boolean Ads_z;
        char c;
        short[] sArr;
        boolean z2;
        byte[] bArr;
        boolean z3;
        ?? r16;
        KOhSKqo kOhSKqo;
        boolean Ads_z4 = false;
        Object obj2 = null;
        switch (this.f6rOkeW) {
            case 0:
                return (String) ((Map.Entry) obj).getKey();
            case 1:
                bs bsVar = (bs) ((Map.Entry) obj).getValue();
                return new oZ6wXW(bsVar.f6rOkeW, bsVar.whjgU, bsVar.ezDzCv6, bsVar.ul9uLJUM, bsVar.l844Z, (int) Math.rint(bsVar.UgSSdblux * 100.0d));
            case 2:
                ArrayList arrayList = ((Uoyxg2) obj).f6rOkeW;
                int size = arrayList.size();
                PoseTrack_uoUWWh.l844Z(size, "initialCapacity");
                Object[] objArr = new Object[size];
                DataModel_rEtn1 retn12 = DataModel_rEtn1.QVd7WzeM;
                Collections.sort(arrayList, DataModel_GWQUwc.QVd7WzeM);
                Iterator it = arrayList.iterator();
                B8GHEhVT b8GHEhVT = it instanceof B8GHEhVT ? (B8GHEhVT) it : new B8GHEhVT(it);
                int i = 0;
                while (b8GHEhVT.hasNext()) {
                    DataModel_rEtn1 retn13 = (DataModel_rEtn1) b8GHEhVT.next();
                    while (b8GHEhVT.hasNext()) {
                        if (!b8GHEhVT.AAWjF6fH) {
                            b8GHEhVT.QVd7WzeM = b8GHEhVT.ADIKda.next();
                            b8GHEhVT.AAWjF6fH = true;
                        }
                        DataModel_rEtn1 retn14 = (DataModel_rEtn1) b8GHEhVT.QVd7WzeM;
                        yTtnOUT9 yttnout9 = retn13.ADIKda;
                        yTtnOUT9 yttnout92 = retn13.AAWjF6fH;
                        yTtnOUT9 yttnout93 = retn14.AAWjF6fH;
                        yTtnOUT9 yttnout94 = retn14.ADIKda;
                        if (yttnout9.f6rOkeW(yttnout93) <= 0 && yttnout94.f6rOkeW(yttnout92) <= 0) {
                            int f6rOkeW = yttnout9.f6rOkeW(yttnout94);
                            yTtnOUT9 yttnout95 = retn14.AAWjF6fH;
                            int f6rOkeW2 = yttnout92.f6rOkeW(yttnout95);
                            if (f6rOkeW >= 0 && f6rOkeW2 <= 0) {
                                retn1 = retn13;
                            } else if (f6rOkeW > 0 || f6rOkeW2 < 0) {
                                if (f6rOkeW >= 0) {
                                    yttnout94 = yttnout9;
                                }
                                if (f6rOkeW2 <= 0) {
                                    yttnout95 = yttnout92;
                                }
                                if (!(yttnout94.f6rOkeW(yttnout95) <= 0)) {
                                    Analytics_hLre3N.wZgCypW(PoseTrack_m6rBuRHqC.AAWjF6fH("intersection Net_is undefined for disconnected ranges %s and %s", retn13, retn14));
                                    return null;
                                }
                                retn1 = new DataModel_rEtn1(yttnout94, yttnout95);
                            } else {
                                retn1 = retn14;
                            }
                            if (!retn1.ADIKda.equals(retn1.AAWjF6fH)) {
                                Analytics_hLre3N.wZgCypW(PoseTrack_m6rBuRHqC.AAWjF6fH("Overlapping ranges not permitted but found %s overlapping %s", retn13, retn14));
                                return null;
                            }
                            DataModel_rEtn1 retn15 = (DataModel_rEtn1) b8GHEhVT.next();
                            int f6rOkeW3 = yttnout9.f6rOkeW(retn15.ADIKda);
                            int f6rOkeW4 = yttnout92.f6rOkeW(retn15.AAWjF6fH);
                            if (f6rOkeW3 > 0 || f6rOkeW4 < 0) {
                                if (f6rOkeW3 < 0 || f6rOkeW4 > 0) {
                                    if (f6rOkeW3 > 0) {
                                        yttnout9 = retn15.ADIKda;
                                    }
                                    if (f6rOkeW4 < 0) {
                                        retn13 = retn15;
                                    }
                                    retn15 = new DataModel_rEtn1(yttnout9, retn13.AAWjF6fH);
                                }
                                retn13 = retn15;
                            }
                        }
                        retn13.getClass();
                        length = objArr.length;
                        int i2 = i + 1;
                        whjgU2 = dLVDzdc.whjgU(length, i2);
                        if (whjgU2 <= length) {
                            objArr = Arrays.copyOf(objArr, whjgU2);
                        }
                        objArr[i] = retn13;
                        i = i2;
                    }
                    retn13.getClass();
                    length = objArr.length;
                    int i22 = i + 1;
                    whjgU2 = dLVDzdc.whjgU(length, i22);
                    if (whjgU2 <= length) {
                    }
                    objArr[i] = retn13;
                    i = i22;
                }
                epw3CfO3 v1apS = L79aD8.v1apS(i, objArr);
                if (v1apS.isEmpty()) {
                    return DataModel_GymCo.AAWjF6fH;
                }
                if (v1apS.wZgCypW == 1) {
                    PqVCd7KsE listIterator = v1apS.listIterator(0);
                    Object next = listIterator.next();
                    if (listIterator.hasNext()) {
                        StringBuilder sb = new StringBuilder("expected one element but was: <");
                        sb.append(next);
                        for (int i3 = 0; i3 < 4 && listIterator.hasNext(); i3++) {
                            sb.append(", ");
                            sb.append(listIterator.next());
                        }
                        if (listIterator.hasNext()) {
                            sb.append(", ...");
                        }
                        sb.append('>');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    if (((DataModel_rEtn1) next).equals(DataModel_rEtn1.QVd7WzeM)) {
                        return DataModel_GymCo.QVd7WzeM;
                    }
                }
                return new DataModel_GymCo(v1apS);
            case 3:
                uyCfth6qX uycfth6qx = (uyCfth6qX) obj;
                uycfth6qx.ezDzCv6 = true;
                return L79aD8.v1apS(uycfth6qx.whjgU, uycfth6qx.f6rOkeW);
            case 4:
                inAHlDi4 inahldi4 = (inAHlDi4) obj;
                int i4 = inahldi4.whjgU;
                if (i4 == 0) {
                    return nuyLfMEtr.rGxYDgGQl;
                }
                Object[] objArr2 = inahldi4.f6rOkeW;
                if (i4 == 1) {
                    Object obj3 = objArr2[0];
                    Objects.requireNonNull(obj3);
                    return new HlPShFSm(obj3);
                }
                R22RVSsJi O6GpiiET = R22RVSsJi.O6GpiiET(i4, objArr2);
                inahldi4.whjgU = O6GpiiET.size();
                inahldi4.ezDzCv6 = true;
                return O6GpiiET;
            case 5:
                ypVoBde ypvobde = (ypVoBde) obj;
                VZec3yRV vZec3yRV = ypvobde.ezDzCv6;
                if (vZec3yRV != null) {
                    throw vZec3yRV.f6rOkeW();
                }
                int i5 = ypvobde.whjgU;
                Object[] objArr3 = ypvobde.f6rOkeW;
                if (i5 == 0) {
                    kOhSKqo = KOhSKqo.wZgCypW;
                } else if (i5 == 1) {
                    Objects.requireNonNull(objArr3[0]);
                    Objects.requireNonNull(objArr3[1]);
                    kOhSKqo = new KOhSKqo(1, null, objArr3);
                } else {
                    EffectDef_lpDEzQ097.ETXmI(i5, objArr3.length >> 1);
                    int rGxYDgGQl = R22RVSsJi.rGxYDgGQl(i5);
                    if (i5 == 1) {
                        Objects.requireNonNull(objArr3[0]);
                        Objects.requireNonNull(objArr3[1]);
                        r16 = 0;
                        i5 = 1;
                        c = 2;
                    } else {
                        int i6 = rGxYDgGQl - 1;
                        char c2 = 65535;
                        if (rGxYDgGQl <= 128) {
                            byte[] bArr2 = new byte[rGxYDgGQl];
                            Arrays.fill(bArr2, (byte) -1);
                            int i7 = 0;
                            int Ads_i8 = 0;
                            while (i7 < i5) {
                                int UI_i9 = Ads_i8 + Ads_i8;
                                int i10 = i7 + i7;
                                Object obj4 = objArr3[i10];
                                Objects.requireNonNull(obj4);
                                Object obj5 = objArr3[i10 ^ 1];
                                Objects.requireNonNull(obj5);
                                int f6rOkeW5 = PoseTrack_fr1.f6rOkeW(obj4.hashCode());
                                while (true) {
                                    int i11 = f6rOkeW5 & i6;
                                    z3 = Ads_z4;
                                    int i12 = bArr2[i11] & 255;
                                    if (i12 == 255) {
                                        bArr2[i11] = (byte) UI_i9;
                                        if (Ads_i8 < i7) {
                                            objArr3[UI_i9] = obj4;
                                            objArr3[UI_i9 ^ 1] = obj5;
                                        }
                                        Ads_i8++;
                                    } else if (obj4.equals(objArr3[i12])) {
                                        int i13 = i12 ^ 1;
                                        Object obj6 = objArr3[i13];
                                        Objects.requireNonNull(obj6);
                                        obj2 = new VZec3yRV(obj4, obj5, obj6);
                                        objArr3[i13] = obj5;
                                    } else {
                                        f6rOkeW5 = i11 + 1;
                                        Ads_z4 = z3;
                                    }
                                }
                                i7++;
                                Ads_z4 = z3;
                            }
                            Ads_z = Ads_z4;
                            c = 2;
                            bArr = bArr2;
                            z2 = Ads_z;
                            if (Ads_i8 != i5) {
                                sArr = new Object[3];
                                sArr[Ads_z ? 1 : 0] = bArr2;
                                sArr[1] = Integer.valueOf(Ads_i8);
                                sArr[2] = obj2;
                                obj2 = sArr;
                                r16 = Ads_z;
                            }
                            obj2 = bArr;
                            r16 = z2;
                        } else {
                            Ads_z = false;
                            c = 2;
                            if (rGxYDgGQl <= 32768) {
                                sArr = new short[rGxYDgGQl];
                                Arrays.fill(sArr, (short) -1);
                                int i14 = 0;
                                for (int i15 = 0; i15 < i5; i15++) {
                                    int i16 = i14 + i14;
                                    int i17 = i15 + i15;
                                    Object obj7 = objArr3[i17];
                                    Objects.requireNonNull(obj7);
                                    Object obj8 = objArr3[i17 ^ 1];
                                    Objects.requireNonNull(obj8);
                                    int f6rOkeW6 = PoseTrack_fr1.f6rOkeW(obj7.hashCode());
                                    while (true) {
                                        int i18 = f6rOkeW6 & i6;
                                        char c3 = (char) sArr[i18];
                                        if (c3 == 65535) {
                                            sArr[i18] = (short) i16;
                                            if (i14 < i15) {
                                                objArr3[i16] = obj7;
                                                objArr3[i16 ^ 1] = obj8;
                                            }
                                            i14++;
                                        } else if (obj7.equals(objArr3[c3])) {
                                            int i19 = c3 ^ 1;
                                            Object obj9 = objArr3[i19];
                                            Objects.requireNonNull(obj9);
                                            VZec3yRV vZec3yRV2 = new VZec3yRV(obj7, obj8, obj9);
                                            objArr3[i19] = obj8;
                                            obj2 = vZec3yRV2;
                                        } else {
                                            f6rOkeW6 = i18 + 1;
                                        }
                                    }
                                }
                                if (i14 != i5) {
                                    bArr = new Object[]{sArr, Integer.valueOf(i14), obj2};
                                    z2 = Ads_z;
                                    obj2 = bArr;
                                    r16 = z2;
                                }
                                obj2 = sArr;
                                r16 = Ads_z;
                            } else {
                                sArr = new int[rGxYDgGQl];
                                Arrays.fill((int[]) sArr, -1);
                                int i20 = 0;
                                int DataModel_i21 = 0;
                                while (i20 < i5) {
                                    int i23 = DataModel_i21 + DataModel_i21;
                                    int i24 = i20 + i20;
                                    Object obj10 = objArr3[i24];
                                    Objects.requireNonNull(obj10);
                                    Object obj11 = objArr3[i24 ^ 1];
                                    Objects.requireNonNull(obj11);
                                    int f6rOkeW7 = PoseTrack_fr1.f6rOkeW(obj10.hashCode());
                                    while (true) {
                                        int i25 = f6rOkeW7 & i6;
                                        ?? r15 = sArr[i25];
                                        if (r15 == c2) {
                                            sArr[i25] = i23;
                                            if (DataModel_i21 < i20) {
                                                objArr3[i23] = obj10;
                                                objArr3[i23 ^ 1] = obj11;
                                            }
                                            DataModel_i21++;
                                        } else if (obj10.equals(objArr3[r15])) {
                                            int i26 = r15 ^ 1;
                                            Object obj12 = objArr3[i26];
                                            Objects.requireNonNull(obj12);
                                            VZec3yRV vZec3yRV3 = new VZec3yRV(obj10, obj11, obj12);
                                            objArr3[i26] = obj11;
                                            obj2 = vZec3yRV3;
                                        } else {
                                            f6rOkeW7 = i25 + 1;
                                            c2 = 65535;
                                        }
                                    }
                                    i20++;
                                    c2 = 65535;
                                }
                                if (DataModel_i21 != i5) {
                                    bArr = new Object[]{sArr, Integer.valueOf(DataModel_i21), obj2};
                                    z2 = Ads_z;
                                    obj2 = bArr;
                                    r16 = z2;
                                }
                                obj2 = sArr;
                                r16 = Ads_z;
                            }
                        }
                    }
                    boolean z5 = obj2 instanceof Object[];
                    Object obj13 = obj2;
                    if (z5) {
                        Object[] objArr4 = (Object[]) obj2;
                        ypvobde.ezDzCv6 = (VZec3yRV) objArr4[c];
                        Object obj14 = objArr4[r16];
                        i5 = ((Integer) objArr4[1]).intValue();
                        objArr3 = Arrays.copyOf(objArr3, i5 + i5);
                        obj13 = obj14;
                    }
                    kOhSKqo = new KOhSKqo(i5, obj13, objArr3);
                }
                VZec3yRV vZec3yRV4 = ypvobde.ezDzCv6;
                if (vZec3yRV4 == null) {
                    return kOhSKqo;
                }
                throw vZec3yRV4.f6rOkeW();
            case 6:
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
            default:
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
        }
    }
}
