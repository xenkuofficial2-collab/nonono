package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class KdoVZ implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ KdoVZ(int i) {
        this.ADIKda = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x02d8, code lost:
    
        if (defpackage.Graphics_ucfY3hUbt.efpUr(r13) != false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0341, code lost:
    
        if (defpackage.Graphics_ucfY3hUbt.efpUr(r13) != false) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021c A[LOOP:3: B:105:0x01e3->B:119:0x021c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02d4  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        byte[] K9OlLG;
        boolean Ads_z;
        byte[] bArr;
        Integer num;
        Set entrySet;
        boolean z2 = true;
        byte[] bArr2 = null;
        switch (this.ADIKda) {
            case 0:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 1:
                ((sBm022Ky) obj).getClass();
                return new ry6iyxaGG(EffectDef_s4.K9OlLG(sBm022Ky.whjgU));
            case 2:
                ((yJVlCeuoc) obj).getClass();
                return RHta768t.f6rOkeW;
            case 3:
                String str = (String) obj;
                str.getClass();
                return str;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 5:
                ((String) obj).getClass();
                return Boolean.FALSE;
            case 6:
                return RHta768t.f6rOkeW;
            case 7:
                zB4Pml1Uz zb4pml1uz = (zB4Pml1Uz) obj;
                zb4pml1uz.getClass();
                String str3 = zb4pml1uz.f6rOkeW;
                PublicKey publicKey = (PublicKey) v4DeuRv.f6rOkeW.getValue();
                RSAPublicKey rSAPublicKey = publicKey instanceof RSAPublicKey ? (RSAPublicKey) publicKey : null;
                if (rSAPublicKey != null) {
                    if (EffectDef_kpF3wsvz.efpUr(rSAPublicKey.getModulus(), (BigInteger) RQt91D.f6rOkeW.getValue()) && EffectDef_kpF3wsvz.efpUr(rSAPublicKey.getPublicExponent(), RQt91D.whjgU) && (K9OlLG = Graphics_ucfY3hUbt.K9OlLG(zb4pml1uz.whjgU)) != null) {
                        try {
                            Signature signature = Signature.getInstance("SHA1withRSA");
                            signature.initVerify(rSAPublicKey);
                            byte[] bytes = str3.getBytes(ePEtAg9.f6rOkeW);
                            bytes.getClass();
                            signature.update(bytes);
                            if (signature.verify(K9OlLG)) {
                                break;
                            }
                        } catch (GeneralSecurityException unused) {
                        }
                    }
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 8:
                zB4Pml1Uz zb4pml1uz2 = (zB4Pml1Uz) obj;
                zb4pml1uz2.getClass();
                String str4 = zb4pml1uz2.f6rOkeW;
                byte[] K9OlLG2 = Graphics_ucfY3hUbt.K9OlLG(zb4pml1uz2.whjgU);
                if (K9OlLG2 != null) {
                    xTCUf4aI xtcuf4ai = RQt91D.f6rOkeW;
                    byte[] bytes2 = str4.getBytes(ePEtAg9.f6rOkeW);
                    bytes2.getClass();
                    BigInteger bigInteger = (BigInteger) RQt91D.f6rOkeW.getValue();
                    BigInteger bigInteger2 = RQt91D.whjgU;
                    bigInteger.getClass();
                    bigInteger2.getClass();
                    int bitLength = (bigInteger.bitLength() + 7) / 8;
                    if (K9OlLG2.length == bitLength) {
                        BigInteger bigInteger3 = new BigInteger(1, K9OlLG2);
                        if (bigInteger3.compareTo(bigInteger) < 0) {
                            BigInteger modPow = bigInteger3.modPow(bigInteger2, bigInteger);
                            modPow.getClass();
                            byte[] byteArray = modPow.toByteArray();
                            int i = (byteArray.length <= 1 || byteArray[0] != 0) ? 0 : 1;
                            int length = byteArray.length - i;
                            if (length > bitLength) {
                                bArr = null;
                            } else {
                                bArr = new byte[bitLength];
                                vgE25n5N.UhKhm3qDn(bitLength - length, i, byteArray.length, byteArray, bArr);
                            }
                            if (bArr != null) {
                                byte[] digest = MessageDigest.getInstance("SHA-1").digest(bytes2);
                                int length2 = RQt91D.ezDzCv6.length + digest.length;
                                if (bitLength >= length2 + 11) {
                                    bArr2 = new byte[bitLength];
                                    bArr2[0] = 0;
                                    bArr2[1] = 1;
                                    int i2 = bitLength - length2;
                                    int i3 = i2 - 1;
                                    for (int i4 = 2; i4 < i3; i4++) {
                                        bArr2[i4] = -1;
                                    }
                                    bArr2[i3] = 0;
                                    vgE25n5N.QsFrG(RQt91D.ezDzCv6, bArr2, i2, 12);
                                    vgE25n5N.QsFrG(digest, bArr2, bitLength - digest.length, 12);
                                }
                                if (bArr2 != null) {
                                    Ads_z = MessageDigest.isEqual(bArr, bArr2);
                                    if (Ads_z) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    Ads_z = false;
                    if (Ads_z) {
                    }
                }
                z2 = false;
                return Boolean.valueOf(z2);
            case 9:
                Fqod6 fqod6 = (Fqod6) obj;
                fqod6.getClass();
                return fqod6.f6rOkeW;
            case 10:
                List list = obj instanceof List ? (List) obj : null;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Object obj2 : list) {
                    Double d = obj2 instanceof Double ? (Double) obj2 : null;
                    if (d != null) {
                        double doubleValue = d.doubleValue();
                        if (doubleValue == Math.floor(doubleValue) && doubleValue >= -2.147483648E9d && doubleValue <= 2.147483647E9d) {
                            num = Integer.valueOf((int) doubleValue);
                            if (num != null) {
                                return null;
                            }
                            arrayList.add(num);
                        }
                    }
                    num = null;
                    if (num != null) {
                    }
                }
                return arrayList;
            case 11:
                Map map = obj instanceof Map ? (Map) obj : null;
                if (map == null || (entrySet = map.entrySet()) == null) {
                    return null;
                }
                Set<Map.Entry> set = entrySet;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(set, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                for (Map.Entry entry : set) {
                    String str5 = (String) entry.getKey();
                    Object value = entry.getValue();
                    Double d2 = value instanceof Double ? (Double) value : null;
                    if (d2 == null) {
                        return null;
                    }
                    linkedHashMap.put(str5, d2);
                }
                return linkedHashMap;
            case 12:
                List list2 = obj instanceof List ? (List) obj : null;
                if (list2 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                for (Object obj3 : list2) {
                    String str6 = obj3 instanceof String ? (String) obj3 : null;
                    if (str6 == null) {
                        return null;
                    }
                    arrayList2.add(str6);
                }
                return arrayList2;
            case 13:
                p6aM5 p6am5 = (p6aM5) obj;
                if (p6am5 != null) {
                    return p6aM5.f6rOkeW(p6am5, false, null, p6am5.ul9uLJUM, p6am5.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 499);
                }
                return null;
            case 14:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.efpUr, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.25f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.75f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.75f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.25f) & 4294967295L), Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.09f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                return RHta768t.f6rOkeW;
            case 15:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), "°");
            case 16:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), "%");
            case 17:
                ((PNYoZZd) obj).getClass();
                return DepthMeshTextureRenderer.NypfFTf;
            case 18:
                ((Float) obj).getClass();
                ObpsH obpsH = goLYXu.f6rOkeW;
                return LQieKsISC.ADIKda;
            case 19:
                return RHta768t.f6rOkeW;
            case 20:
                return RHta768t.f6rOkeW;
            case 21:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), " FPS");
            case 22:
                int intValue = ((Integer) obj).intValue();
                return lwH0w.yzolvGg("uniform float uPoint", "X,uPoint", intValue, "Y;", intValue);
            case 23:
                Float f = (Float) obj;
                f.floatValue();
                Map singletonMap = Collections.singletonMap("completion", f);
                singletonMap.getClass();
                return singletonMap;
            case 24:
                ((Float) obj).getClass();
                List list3 = OGAqC.f6rOkeW;
                return LQieKsISC.ADIKda;
            case 25:
                ((Float) obj).getClass();
                List list4 = OGAqC.f6rOkeW;
                return LQieKsISC.ADIKda;
            case 26:
                Float f2 = (Float) obj;
                f2.floatValue();
                Map singletonMap2 = Collections.singletonMap("completion", f2);
                singletonMap2.getClass();
                return singletonMap2;
            case 27:
                ((faUi95Od) obj).getClass();
                return RHta768t.f6rOkeW;
            case 28:
                ((F6ohoFf) obj).getClass();
                return RHta768t.f6rOkeW;
            default:
                synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                    List list5 = PoseTrack_ZdhyOTyW9.ADIKda;
                    int size = list5.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ((dLG4I) list5.get(i5)).invoke(obj);
                    }
                }
                return RHta768t.f6rOkeW;
        }
    }
}
