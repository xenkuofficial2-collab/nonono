package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Model3D_OZONsd7K {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("data:application/octet-stream;base64,", "data:application/gltf-buffer;base64,");
    public static final List whjgU = oq9Xze3p.w1oFEcp8("data:image/png;base64,", "data:image/jpeg;base64,", "data:image/webp;base64,");

    public static String HFMOOd6dn(String str) {
        str.getClass();
        if (!FrFCZD.EdgpIq(str, '%')) {
            return str;
        }
        ArrayList arrayList = new ArrayList(str.length());
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != '%') {
                for (byte Ads_b : T2AXuk0.IexGxNR(String.valueOf(charAt))) {
                    arrayList.add(Byte.valueOf(Ads_b));
                }
                i++;
            } else {
                if (i + 2 > str.length() - 1) {
                    Analytics_hLre3N.wZgCypW("Bad percent escape");
                    return null;
                }
                int i2 = i + 1;
                i += 3;
                Integer wDcZsq = IfHYK.wDcZsq(16, str.substring(i2, i));
                if (wDcZsq == null) {
                    Analytics_hLre3N.wZgCypW("Bad percent escape");
                    return null;
                }
                arrayList.add(Byte.valueOf((byte) wDcZsq.intValue()));
            }
        }
        return T2AXuk0.Nz1TwXGk(0, 0, 3, BVWVeKmIb.GzHHoVv(arrayList));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0122, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0127, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] UgSSdblux(String str, String str2, fSs51 fss51, rQxAQQ rqxaqq, Yuw8yeiD yuw8yeiD, PoseTrack_vnB3UC vnb3uc) {
        owCtUf owctuf;
        Integer num;
        int i;
        String str3;
        String str4 = str2;
        fSs51 fss512 = fss51;
        int i2 = 0;
        Integer num2 = 0;
        str4.getClass();
        rqxaqq.getClass();
        rQxAQQ.f6rOkeW(str.length(), 8388608L, "JSON bytes");
        Gs0LuPN gs0LuPN = new Gs0LuPN(str);
        HashMap hashMap = new HashMap();
        WorkMgr_w0 w0Var = new WorkMgr_w0(rqxaqq);
        String str5 = "buffers";
        owCtUf l844Z = gs0LuPN.l844Z("buffers");
        ArrayList arrayList = l844Z.f6rOkeW;
        int size = arrayList.size();
        String str6 = "Failed requirement.";
        if (1 > size || size >= 4097) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int size2 = arrayList.size();
        int[] iArr = new int[size2];
        int[] iArr2 = new int[arrayList.size()];
        int size3 = arrayList.size();
        while (true) {
            String str7 = "byteLength";
            String str8 = str6;
            if (i2 >= size3) {
                owCtUf LyrUgTu = gs0LuPN.LyrUgTu("bufferViews");
                if (LyrUgTu == null) {
                    LyrUgTu = new owCtUf();
                    gs0LuPN.v1apS(LyrUgTu, "bufferViews");
                }
                ArrayList arrayList2 = LyrUgTu.f6rOkeW;
                int size4 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    int[] iArr3 = iArr;
                    if (i3 >= size4) {
                        String str9 = str5;
                        String str10 = str7;
                        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("images");
                        int size5 = LyrUgTu2 != null ? LyrUgTu2.f6rOkeW.size() : 0;
                        int i4 = 0;
                        while (i4 < size5) {
                            yuw8yeiD.f6rOkeW();
                            LyrUgTu2.getClass();
                            Gs0LuPN ul9uLJUM = LyrUgTu2.ul9uLJUM(i4);
                            LinkedHashMap linkedHashMap = ul9uLJUM.f6rOkeW;
                            if (linkedHashMap.containsKey("uri")) {
                                String str11 = str10;
                                String pCMOplmOO = ul9uLJUM.pCMOplmOO("uri");
                                owctuf = LyrUgTu2;
                                i = size5;
                                byte[] ul9uLJUM2 = ul9uLJUM(pCMOplmOO, whjgU, new M362Sd3(str4, hashMap, fss512, 1));
                                if (l844Z(ul9uLJUM2) == null && !pCMOplmOO.startsWith("data:")) {
                                    byte[] bArr = (byte[]) vnb3uc.invoke(ul9uLJUM2, HFMOOd6dn(pCMOplmOO));
                                    if (bArr != null) {
                                        ul9uLJUM2 = bArr;
                                    }
                                }
                                String l844Z2 = l844Z(ul9uLJUM2);
                                if (l844Z2 == null) {
                                    EffectDef_mkhcLAB.Je7HgT("image encoding");
                                    throw null;
                                }
                                int l844Z3 = w0Var.l844Z(ul9uLJUM2.length, ul9uLJUM2);
                                Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                                LinkedHashMap linkedHashMap2 = gs0LuPN2.f6rOkeW;
                                linkedHashMap2.put("buffer", num2);
                                num = num2;
                                linkedHashMap2.put("byteOffset", Integer.valueOf(l844Z3));
                                str3 = str11;
                                linkedHashMap2.put(str3, Integer.valueOf(ul9uLJUM2.length));
                                LyrUgTu.LyrUgTu(gs0LuPN2);
                                GLRender_Nah0nt.AAWjF6fH(linkedHashMap).remove("uri");
                                linkedHashMap.put("bufferView", Integer.valueOf(arrayList2.size() - 1));
                                ul9uLJUM.v1apS(l844Z2, "mimeType");
                            } else {
                                owctuf = LyrUgTu2;
                                num = num2;
                                i = size5;
                                str3 = str10;
                            }
                            i4++;
                            str4 = str2;
                            fss512 = fss51;
                            str10 = str3;
                            LyrUgTu2 = owctuf;
                            size5 = i;
                            num2 = num;
                        }
                        owCtUf owctuf2 = new owCtUf();
                        Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                        gs0LuPN3.f6rOkeW.put(str10, Integer.valueOf(w0Var.AAWjF6fH));
                        owctuf2.f6rOkeW.add(gs0LuPN3);
                        gs0LuPN.v1apS(owctuf2, str9);
                        return whjgU(gs0LuPN, Arrays.copyOf((byte[]) w0Var.ETXmI, w0Var.AAWjF6fH), rqxaqq);
                    }
                    int i5 = size4;
                    Gs0LuPN ul9uLJUM3 = LyrUgTu.ul9uLJUM(i3);
                    int i6 = i3;
                    LinkedHashMap linkedHashMap3 = ul9uLJUM3.f6rOkeW;
                    String str12 = str5;
                    int efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM3, "buffer", null);
                    if (efpUr >= 0 && efpUr < size2) {
                        int efpUr2 = EffectDef_Vc02bE4.efpUr(ul9uLJUM3, "byteOffset", num2);
                        int efpUr3 = EffectDef_Vc02bE4.efpUr(ul9uLJUM3, str7, null);
                        if (efpUr2 < 0 || efpUr3 <= 0) {
                            break;
                        }
                        int i7 = size2;
                        String str13 = str7;
                        if (efpUr2 + efpUr3 > iArr2[efpUr]) {
                            break;
                        }
                        linkedHashMap3.put("buffer", num2);
                        linkedHashMap3.put("byteOffset", Integer.valueOf(iArr3[efpUr] + efpUr2));
                        i3 = i6 + 1;
                        str7 = str13;
                        iArr = iArr3;
                        size4 = i5;
                        str5 = str12;
                        size2 = i7;
                    } else {
                        break;
                    }
                }
                Analytics_hLre3N.wZgCypW(str8);
                return null;
            }
            yuw8yeiD.f6rOkeW();
            int Ads_i8 = size3;
            Gs0LuPN ul9uLJUM4 = l844Z.ul9uLJUM(i2);
            int UI_i9 = i2;
            int efpUr4 = EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "byteLength", null);
            if (efpUr4 <= 0) {
                Analytics_hLre3N.wZgCypW(str8);
                return null;
            }
            if (!ul9uLJUM4.f6rOkeW.containsKey("uri")) {
                Analytics_hLre3N.wZgCypW(str8);
                return null;
            }
            byte[] ul9uLJUM5 = ul9uLJUM(ul9uLJUM4.pCMOplmOO("uri"), f6rOkeW, new M362Sd3(str4, hashMap, fss512, 0));
            if (ul9uLJUM5.length < efpUr4) {
                Analytics_hLre3N.wZgCypW("glTF buffer shorter than byteLength");
                return null;
            }
            iArr[UI_i9] = w0Var.l844Z(efpUr4, ul9uLJUM5);
            iArr2[UI_i9] = efpUr4;
            i2 = UI_i9 + 1;
            str6 = str8;
            size3 = Ads_i8;
        }
    }

    public static final void ezDzCv6(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            bArr[i + i3] = (byte) (i2 >>> (i3 * 8));
        }
    }

    public static final byte[] f6rOkeW(String str, HashMap hashMap, fSs51 fss51, String str2) {
        String EdgpIq = EffectDef_Vc02bE4.EdgpIq(str, HFMOOd6dn(str2));
        Object obj = hashMap.get(EdgpIq);
        if (obj == null) {
            obj = (byte[]) fss51.invoke(EdgpIq);
            if (obj == null) {
                throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, new VF0DVqz("glTF buffer or image", null, null), 2);
            }
            hashMap.put(EdgpIq, obj);
        }
        return (byte[]) obj;
    }

    public static String l844Z(byte[] bArr) {
        bArr.getClass();
        if (bArr.length >= 8 && (bArr[0] & 255) == 137 && (bArr[1] & 255) == 80 && (bArr[2] & 255) == 78 && (bArr[3] & 255) == 71) {
            return "image/png";
        }
        if (bArr.length >= 3 && (bArr[0] & 255) == 255 && (bArr[1] & 255) == 216 && (bArr[2] & 255) == 255) {
            return "image/jpeg";
        }
        if (bArr.length >= 12 && T2AXuk0.Nz1TwXGk(0, 4, 4, bArr).equals("RIFF") && T2AXuk0.Nz1TwXGk(8, 12, 4, bArr).equals("WEBP")) {
            return "image/webp";
        }
        return null;
    }

    public static byte[] ul9uLJUM(String str, List list, dLG4I dlg4i) {
        Object obj;
        if (!str.startsWith("data:")) {
            return (byte[]) dlg4i.invoke(str);
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str2 = (String) obj;
            str2.getClass();
            if (str.startsWith(str2)) {
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 != null) {
            return aIIaXcdE.f6rOkeW(aIIaXcdE.ezDzCv6, str, str3.length(), 4);
        }
        EffectDef_mkhcLAB.Je7HgT("data URI encoding");
        throw null;
    }

    public static byte[] whjgU(Gs0LuPN gs0LuPN, byte[] bArr, rQxAQQ rqxaqq) {
        rqxaqq.getClass();
        byte[] IexGxNR = T2AXuk0.IexGxNR(gs0LuPN.toString());
        rQxAQQ.f6rOkeW(IexGxNR.length, 8388608L, "JSON bytes");
        int length = ((IexGxNR.length + 3) / 4) * 4;
        int length2 = ((bArr.length + 3) / 4) * 4;
        long j = length + 28 + length2;
        rQxAQQ.f6rOkeW(j, rqxaqq.l844Z, "file bytes");
        int i = (int) j;
        byte[] bArr2 = new byte[i];
        ezDzCv6(bArr2, 0, 1179937895);
        ezDzCv6(bArr2, 4, 2);
        ezDzCv6(bArr2, 8, i);
        ezDzCv6(bArr2, 12, length);
        ezDzCv6(bArr2, 16, 1313821514);
        vgE25n5N.QsFrG(IexGxNR, bArr2, 20, 12);
        int i2 = length + 20;
        for (int length3 = IexGxNR.length + 20; length3 < i2; length3++) {
            bArr2[length3] = 32;
        }
        ezDzCv6(bArr2, i2, length2);
        ezDzCv6(bArr2, length + 24, 5130562);
        vgE25n5N.QsFrG(bArr, bArr2, length + 28, 12);
        return bArr2;
    }
}
