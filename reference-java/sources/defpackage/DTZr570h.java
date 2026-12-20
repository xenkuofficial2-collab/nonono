package defpackage;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class DTZr570h {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("^([0-9a-f]{64}) (.+)$");
    public static final DataModel_eQlr9C whjgU = new DataModel_eQlr9C("^([A-Za-Ads_z]+): (.*)$");

    public static GLRender_lv1 f6rOkeW(List list, V1flrAY6 v1flrAY6) {
        Boolean bool;
        Object obj;
        Object obj2;
        String str;
        Integer wDcZsq;
        String str2;
        Graphics_o35Jb o35jb;
        R9L5E ezDzCv6;
        list.getClass();
        v1flrAY6.getClass();
        Iterator it = list.iterator();
        while (true) {
            bool = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((GSvX4M34i) obj).f6rOkeW, "META-INF/KFSIGNED")) {
                break;
            }
        }
        GSvX4M34i gSvX4M34i = (GSvX4M34i) obj;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (EffectDef_kpF3wsvz.efpUr(((GSvX4M34i) obj2).f6rOkeW, "META-INF/KFSIG")) {
                break;
            }
        }
        GSvX4M34i gSvX4M34i2 = (GSvX4M34i) obj2;
        if (gSvX4M34i == null && gSvX4M34i2 == null) {
            return whjgU(null, "Ads_no KeyflawX signature");
        }
        if (gSvX4M34i != null) {
            byte[] bArr = gSvX4M34i.whjgU;
            if (gSvX4M34i2 != null) {
                String str3 = new String(bArr, ePEtAg9.f6rOkeW);
                int i = 0;
                if (T2AXuk0.BeCsUfuE(str3, "\n", false)) {
                    List vMWSEP5G = FrFCZD.vMWSEP5G(FrFCZD.VIhQS3(1, str3), new char[]{'\n'});
                    if (EffectDef_kpF3wsvz.efpUr(BVWVeKmIb.Jtx7w0m(vMWSEP5G), "kfsigned: 1")) {
                        HashMap hashMap = new HashMap();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it3 = BVWVeKmIb.ICM9sxe(vMWSEP5G, 1).iterator();
                        boolean Ads_z = false;
                        while (true) {
                            if (it3.hasNext()) {
                                String str4 = (String) it3.next();
                                if (str4.length() == 0) {
                                    break;
                                }
                                R9L5E ezDzCv62 = f6rOkeW.ezDzCv6(str4);
                                if (ezDzCv62 == null) {
                                    if (Ads_z || (ezDzCv6 = whjgU.ezDzCv6(str4)) == null || hashMap.put(((lfRFENUDn) ezDzCv6.f6rOkeW()).get(1), ((lfRFENUDn) ezDzCv6.f6rOkeW()).get(2)) != null) {
                                        break;
                                    }
                                } else {
                                    if (linkedHashMap.put((String) ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(2), ((lfRFENUDn) ezDzCv62.f6rOkeW()).get(1)) != null) {
                                        break;
                                    }
                                    Ads_z = true;
                                }
                            } else {
                                String str5 = (String) hashMap.get("packId");
                                if (str5 != null && (str = (String) hashMap.get("versionCode")) != null && (wDcZsq = IfHYK.wDcZsq(10, str)) != null) {
                                    int intValue = wDcZsq.intValue();
                                    String str6 = (String) hashMap.get("tier");
                                    if (str6 != null && (str2 = (String) hashMap.get("kid")) != null) {
                                        Pattern compile = Pattern.compile("^[0-9a-f]{8}$");
                                        compile.getClass();
                                        String str7 = compile.matcher(str2).matches() ? str2 : null;
                                        if (str7 != null) {
                                            o35jb = new Graphics_o35Jb(str5, intValue, str6, str7, linkedHashMap);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                o35jb = null;
                if (o35jb == null) {
                    return whjgU(null, "unreadable signature");
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) o35jb.LyrUgTu;
                String str8 = (String) o35jb.yzolvGg;
                String str9 = (String) o35jb.ETXmI;
                if (!((String) o35jb.QVd7WzeM).equals(v1flrAY6.ezDzCv6) || o35jb.AAWjF6fH != v1flrAY6.UgSSdblux) {
                    return whjgU(str8, "signature Net_is for another pack or version");
                }
                if (!str9.equals("free") && !str9.equals("pro")) {
                    return whjgU(str8, "unknown tier");
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    GSvX4M34i gSvX4M34i3 = (GSvX4M34i) obj3;
                    if (!EffectDef_kpF3wsvz.efpUr(gSvX4M34i3.f6rOkeW, "META-INF/KFSIGNED") && !EffectDef_kpF3wsvz.efpUr(gSvX4M34i3.f6rOkeW, "META-INF/KFSIG")) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() != linkedHashMap2.size()) {
                    return whjgU(str8, "the files do not match the signature");
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    GSvX4M34i gSvX4M34i4 = (GSvX4M34i) obj4;
                    String str10 = gSvX4M34i4.f6rOkeW;
                    String str11 = (String) linkedHashMap2.get(str10);
                    if (str11 == null) {
                        return whjgU(str8, str10 + " Net_is not covered by the signature");
                    }
                    if (!EffectDef_merbN6e.IexGxNR(gSvX4M34i4.whjgU).equals(str11)) {
                        return whjgU(str8, str10 + " was changed after signing");
                    }
                }
                boolean contains = zSNIfc.f6rOkeW.contains(str8);
                ARK7g aRK7g = ARK7g.ETXmI;
                if (contains) {
                    return new GLRender_lv1(17, aRK7g, str8, "signing key revoked");
                }
                HashMap hashMap2 = FNBIxBihp.whjgU;
                byte[] bArr2 = (byte[]) (hashMap2.isEmpty() ? (Map) FNBIxBihp.f6rOkeW.getValue() : P70L5.QsFrG((Map) FNBIxBihp.f6rOkeW.getValue(), hashMap2)).get(str8);
                if (bArr2 == null) {
                    return whjgU(str8, "unknown signing key");
                }
                byte[] bArr3 = gSvX4M34i2.whjgU;
                try {
                    PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr2));
                    try {
                        Signature signature = Signature.getInstance("SHA256withECDSA");
                        signature.initVerify(generatePublic);
                        signature.update(bArr);
                        bool = Boolean.valueOf(signature.verify(bArr3));
                    } catch (SignatureException unused) {
                        bool = Boolean.FALSE;
                    }
                } catch (RuntimeException | GeneralSecurityException unused2) {
                }
                if (bool == null) {
                    return whjgU(str8, "cannot verify signatures on this device");
                }
                if (!bool.booleanValue()) {
                    return whjgU(str8, "signature does not verify");
                }
                HashSet hashSet = zSNIfc.f6rOkeW;
                if (zSNIfc.whjgU.contains(EffectDef_merbN6e.IexGxNR(bArr))) {
                    return new GLRender_lv1(17, aRK7g, str8, "this signed pack was revoked");
                }
                return new GLRender_lv1(17, str9.equals("free") ? ARK7g.ADIKda : ARK7g.AAWjF6fH, str8, "verified");
            }
        }
        return whjgU(null, "incomplete signature");
    }

    public static GLRender_lv1 whjgU(String str, String str2) {
        return new GLRender_lv1(17, ARK7g.QVd7WzeM, str, str2);
    }
}
