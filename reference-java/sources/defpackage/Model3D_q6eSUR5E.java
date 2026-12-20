package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class Model3D_q6eSUR5E {
    public static final Set f6rOkeW = MediaCodec_L8WylxF6.v1apS("glb", "gltf", "vrm", "obj", "stl", "ply");

    public static boolean HFMOOd6dn(byte[] bArr) {
        if (bArr.length >= 20) {
            Iterator it = new yLL1s(0, 3, 1).iterator();
            int i = 0;
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                int nextInt = vga4y9fVar.nextInt();
                i |= (bArr[nextInt + 12] & 255) << (nextInt * 8);
            }
            if (i > 0 && i + 20 <= bArr.length) {
                String Nz1TwXGk = T2AXuk0.Nz1TwXGk(20, i + 20, 4, bArr);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Object ul9uLJUM = new K6fzuJ(2, Nz1TwXGk, false).ul9uLJUM();
                if (!(ul9uLJUM instanceof Gs0LuPN)) {
                    throw new GWv0u("Value " + ul9uLJUM + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
                }
                linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM).f6rOkeW);
                Object obj = linkedHashMap.get("extensions");
                Gs0LuPN gs0LuPN = obj instanceof Gs0LuPN ? (Gs0LuPN) obj : null;
                if (gs0LuPN != null) {
                    LinkedHashMap linkedHashMap2 = gs0LuPN.f6rOkeW;
                    if (linkedHashMap2.containsKey("VRM") && !linkedHashMap2.containsKey("VRMC_vrm")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static byte[] UgSSdblux(String str, String str2, J1XJdw j1XJdw) {
        Object obj;
        String replace = str2.replace('\\', '/');
        replace.getClass();
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(str2, FrFCZD.qKXwb9(replace, '/', replace));
        ArrayList arrayList = new ArrayList();
        Iterator it = w1oFEcp8.iterator();
        while (true) {
            String str3 = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                str3 = EffectDef_Vc02bE4.EdgpIq(str, (String) it.next());
            } catch (ryLm9ErVE unused) {
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            obj = j1XJdw.invoke(obj2);
            if (obj != null) {
                break;
            }
        }
        File file = (File) obj;
        if (file != null) {
            return GQ54eJClC.hnbcH(file);
        }
        return null;
    }

    public static final File ezDzCv6(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String str) {
        File file = (File) linkedHashMap.get(str);
        if (file != null) {
            return file;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (String) linkedHashMap2.get(lowerCase);
        if (str2 != null) {
            return (File) linkedHashMap.get(str2);
        }
        return null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    public static defpackage.aT8Xmt f6rOkeW(java.Ads_io.File r65, java.Ads_io.InputStream r66, java.lang.String r67, float r68, defpackage.HZG6iE9 r69, defpackage.dLG4I r70, defpackage.Yuw8yeiD r71, defpackage.rQxAQQ r72, java.Ads_io.File r73, defpackage.qvLrDS r74) {
        /*
            Method dump skipped, instructions count: 3142
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Model3D_q6eSUR5E.f6rOkeW(java.Ads_io.File, java.Ads_io.InputStream, java.lang.String, float, HZG6iE9, dLG4I, Yuw8yeiD, rQxAQQ, java.Ads_io.File, qvLrDS):aT8Xmt");
    }

    public static final byte[] l844Z(HZG6iE9 hZG6iE9, dLG4I dlg4i, byte[] bArr, String str) {
        bArr.getClass();
        str.getClass();
        hZG6iE9.getClass();
        dlg4i.getClass();
        if (EffectDef_SzY3wFc.u7AVZt5(str, bArr)) {
            return (byte[]) dlg4i.invoke(EffectDef_SzY3wFc.LyrUgTu(2048, bArr));
        }
        if (bArr.length >= 14 && bArr[0] == 66 && bArr[1] == 77) {
            return (byte[]) dlg4i.invoke(hZG6iE9.invoke(bArr, 2048));
        }
        return null;
    }

    public static final File ul9uLJUM(File file, String str, String str2, ArrayList arrayList) {
        File file2 = new File(file, str + UUID.randomUUID() + "." + str2);
        if (file2.createNewFile()) {
            arrayList.add(file2);
            return file2;
        }
        Analytics_xd5R7wH.UgSSdblux("Check failed.");
        return null;
    }

    public static final long whjgU(Yuw8yeiD yuw8yeiD, rQxAQQ rqxaqq, InputStream inputStream, File file, long j) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[32768];
            long j2 = 0;
            while (true) {
                yuw8yeiD.f6rOkeW();
                int read = inputStream.read(bArr);
                if (read < 0) {
                    fileOutputStream.close();
                    return j2;
                }
                j2 += read;
                rqxaqq.getClass();
                rQxAQQ.f6rOkeW(j2, j, "file bytes");
                fileOutputStream.write(bArr, 0, read);
            }
        } finally {
        }
    }
}
