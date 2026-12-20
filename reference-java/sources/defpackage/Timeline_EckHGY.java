package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes.dex */
public final class Timeline_EckHGY {
    public static final HashSet ADIKda;
    public static int HFMOOd6dn;
    public static String UgSSdblux;
    public static final bW8tfPp ezDzCv6;
    public static final LinkedHashMap l844Z;
    public static final JAvXTOIr7 pCMOplmOO;
    public static final WOEy44YKY ul9uLJUM;
    public static final Timeline_EckHGY f6rOkeW = new Timeline_EckHGY();
    public static final gUgBW1mY whjgU = new gUgBW1mY(7);

    static {
        bW8tfPp l844Z2 = GLRender_Nah0nt.l844Z(iSrlW8ZYG.ADIKda);
        ezDzCv6 = l844Z2;
        ul9uLJUM = new WOEy44YKY(l844Z2);
        l844Z = new LinkedHashMap();
        pCMOplmOO = new JAvXTOIr7();
        ADIKda = new HashSet();
    }

    public static DataModel_yluye UgSSdblux(String str) {
        String IlzY9q;
        int OR3ZV9Ue;
        str.getClass();
        if (str.startsWith("plg:") && (OR3ZV9Ue = FrFCZD.OR3ZV9Ue((IlzY9q = FrFCZD.IlzY9q(str, "plg:")), '/')) > 0 && OR3ZV9Ue != IlzY9q.length() - 1) {
            return new DataModel_yluye(IlzY9q.substring(OR3ZV9Ue + 1), IlzY9q.substring(0, OR3ZV9Ue));
        }
        return null;
    }

    public static FwjSc ezDzCv6(V1flrAY6 v1flrAY6, ARK7g aRK7g, ArrayList arrayList, long j, boolean Ads_z, long j2, String str) {
        String str2;
        String str3 = v1flrAY6.ezDzCv6;
        String str4 = v1flrAY6.ul9uLJUM;
        String str5 = v1flrAY6.l844Z;
        int i = v1flrAY6.UgSSdblux;
        String str6 = v1flrAY6.HFMOOd6dn;
        String str7 = v1flrAY6.pCMOplmOO;
        String str8 = v1flrAY6.ADIKda;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ObpsH obpsH = (ObpsH) obj;
            DataModel_yluye UgSSdblux2 = UgSSdblux(obpsH.f6rOkeW);
            if (UgSSdblux2 == null || (str2 = (String) UgSSdblux2.ADIKda) == null) {
                str2 = obpsH.f6rOkeW;
            }
            arrayList2.add(new SboVj(str2, obpsH.f6rOkeW, obpsH.whjgU, obpsH.l844Z.size(), obpsH.ezDzCv6, obpsH.ul9uLJUM.size()));
            str8 = str8;
        }
        return new FwjSc(str3, str4, str5, i, str6, str7, str8, aRK7g, arrayList2, j, Ads_z, j2, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x03ac, code lost:
    
        if ((r11 != null ? r11.f6rOkeW.pCMOplmOO : null) == r10) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x00c4, code lost:
    
        r0 = new defpackage.v01(r7, 8, new defpackage.rZajfrK("zip.too_large_extracted", "more than 8 MB when extracted", 12, (java.lang.String) null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x00d4, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x00d7, code lost:
    
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x008b, code lost:
    
        r0 = new defpackage.v01(r7, r10, new defpackage.rZajfrK("zip.too_many_entries", "more than 64 entries", 12, (java.lang.String) null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0099, code lost:
    
        r4.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x064d A[Catch: all -> 0x065a, TryCatch #30 {all -> 0x065a, blocks: (B:153:0x0643, B:155:0x064d, B:156:0x0660), top: B:152:0x0643 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0688 A[Catch: all -> 0x06ab, TryCatch #8 {all -> 0x06ab, blocks: (B:159:0x0681, B:161:0x0688, B:162:0x068c, B:164:0x0690, B:165:0x0694, B:167:0x069b), top: B:158:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0690 A[Catch: all -> 0x06ab, TryCatch #8 {all -> 0x06ab, blocks: (B:159:0x0681, B:161:0x0688, B:162:0x068c, B:164:0x0690, B:165:0x0694, B:167:0x069b), top: B:158:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x069b A[Catch: all -> 0x06ab, LOOP:6: B:166:0x0699->B:167:0x069b, LOOP_END, TRY_LEAVE, TryCatch #8 {all -> 0x06ab, blocks: (B:159:0x0681, B:161:0x0688, B:162:0x068c, B:164:0x0690, B:165:0x0694, B:167:0x069b), top: B:158:0x0681 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0260 A[LOOP:0: B:54:0x025a->B:56:0x0260, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0278  */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UI_ktUO5n5xH f6rOkeW(Context context, byte[] bArr) {
        String str;
        String str2;
        v01 v01Var;
        Throwable th;
        byte[] bArr2;
        int i;
        long j;
        List list;
        boolean Ads_z;
        List list2;
        ARK7g aRK7g;
        List list3;
        Iterator it;
        e1XgQsvpp e1xgqsvpp;
        List<rZajfrK> LjzdkTaiR;
        List list4;
        GLRender_lv1 lv1Var;
        ArrayList arrayList;
        int[] iArr;
        int[] iArr2;
        ArrayList arrayList2;
        List list5;
        EGLSurface eGLSurface;
        String message;
        int size;
        int i2;
        int i3;
        ?? r9;
        ArrayList arrayList3;
        int i4;
        String str3;
        int ABtCvv;
        int size2;
        int i5;
        LinkedHashMap linkedHashMap;
        V1flrAY6 v1flrAY6;
        int i6;
        int i7;
        GLRender_lv1 lv1Var2;
        uPO8W upo8w;
        ObpsH obpsH;
        String str4;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int length = bArr.length;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        Object obj = null;
        if (length > 2097152) {
            arrayList4.add(new rZajfrK("zip.too_large", "the file Net_is larger than 2 MB", 12, (String) null));
            return new UI_ktUO5n5xH(new MMkv7(null, arrayList4, arrayList5, null), isrlw8zyg, (V1flrAY6) null, (GLRender_lv1) null, isrlw8zyg);
        }
        int Ads_i8 = 8;
        String str5 = "zip.unreadable";
        int UI_i9 = 1;
        if (bArr.length > 2097152) {
            v01Var = new v01(obj, Ads_i8, new rZajfrK("zip.too_large", "the file Net_is larger than 2 MB", 12, (String) null));
        } else {
            ArrayList arrayList6 = new ArrayList();
            try {
                ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
                try {
                    try {
                        bArr2 = new byte[16384];
                        i = 0;
                        j = 0;
                    } catch (Exception e) {
                        e = e;
                        String message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = DHsPDwe.f6rOkeW(e.getClass()).f6rOkeW();
                        }
                        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("not a readable zip file (", message2, ")");
                        str2 = str;
                        v01Var = new v01(obj, 8, new rZajfrK(str2, VqSO4Lt, 12, (String) null));
                        list = (List) v01Var.AAWjF6fH;
                        if (list != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str = str5;
                }
                loop15: while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream.close();
                        v01Var = arrayList6.isEmpty() ? new v01(obj, Ads_i8, new rZajfrK(str5, "not a plugin file (Ads_no entries)", 12, (String) null)) : new v01(arrayList6, Ads_i8, obj);
                    } else {
                        i += UI_i9;
                        try {
                            if (i > 64) {
                                break;
                            }
                            if (!nextEntry.isDirectory()) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                while (true) {
                                    int read = zipInputStream.read(bArr2);
                                    if (read < 0) {
                                        String str6 = str5;
                                        String name = nextEntry.getName();
                                        name.getClass();
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArray.getClass();
                                        arrayList6.add(new GSvX4M34i(name, byteArray));
                                        zipInputStream.closeEntry();
                                        str5 = str6;
                                        Ads_i8 = 8;
                                        UI_i9 = 1;
                                        break;
                                    }
                                    str = str5;
                                    j += read;
                                    if (j > 8388608) {
                                        break loop15;
                                    }
                                    try {
                                        byteArrayOutputStream.write(bArr2, 0, read);
                                        str5 = str;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    th = th3;
                                    th = th;
                                    throw th;
                                }
                            }
                            try {
                                zipInputStream.closeEntry();
                            } catch (Throwable th4) {
                                th = th4;
                                str = str5;
                            }
                            throw th;
                        } catch (Throwable th5) {
                            EffectDef_ts0.DeqBrqJkz(zipInputStream, th);
                            throw th5;
                        }
                        th = th4;
                        str = str5;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                str = str5;
            }
        }
        str2 = str5;
        list = (List) v01Var.AAWjF6fH;
        if (list != null) {
            rZajfrK rzajfrk = (rZajfrK) v01Var.QVd7WzeM;
            if (rzajfrk == null) {
                rzajfrk = new rZajfrK(str2, "not a zip file", 12, (String) null);
            }
            arrayList4.add(rzajfrk);
            return new UI_ktUO5n5xH(new MMkv7(null, arrayList4, arrayList5, null), isrlw8zyg, (V1flrAY6) null, (GLRender_lv1) null, isrlw8zyg);
        }
        PoseTrack_BwRocq ul9uLJUM2 = MLInfer_uQWw0DwbQ.ul9uLJUM(list);
        List list6 = (List) ul9uLJUM2.AAWjF6fH;
        kD6XDyk.rinpGNjq6((ArrayList) ul9uLJUM2.QVd7WzeM, arrayList4);
        kD6XDyk.rinpGNjq6((ArrayList) ul9uLJUM2.ETXmI, arrayList5);
        V1flrAY6 v1flrAY62 = (V1flrAY6) ul9uLJUM2.ADIKda;
        if (v1flrAY62 == null) {
            return new UI_ktUO5n5xH(new MMkv7(null, arrayList4, arrayList5, null), isrlw8zyg, (V1flrAY6) null, (GLRender_lv1) null, isrlw8zyg);
        }
        String str7 = v1flrAY62.ezDzCv6;
        GLRender_lv1 f6rOkeW2 = DTZr570h.f6rOkeW(list, v1flrAY62);
        ARK7g aRK7g2 = (ARK7g) f6rOkeW2.AAWjF6fH;
        String str8 = (String) f6rOkeW2.ETXmI;
        int ordinal = aRK7g2.ordinal();
        if (ordinal == 2) {
            arrayList5.add(new rZajfrK("trust.unverified", H6OWkXZ5h.VqSO4Lt("not verified by Keyflow (", str8, ")"), 12, (String) null));
        } else if (ordinal == 3) {
            arrayList4.add(new rZajfrK("trust.revoked", H6OWkXZ5h.VqSO4Lt("this pack's signature was revoked (", str8, ")"), 12, (String) null));
        }
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            e1XgQsvpp e1xgqsvpp2 = (e1XgQsvpp) l844Z.get(str7);
            gugbw1my.A05T2PMh();
            gugbw1my.DeqBrqJkz();
            try {
                boolean contains = ADIKda.contains(str7);
                gugbw1my.A05T2PMh();
                ARK7g aRK7g3 = ARK7g.ADIKda;
                ARK7g aRK7g4 = ARK7g.AAWjF6fH;
                if (e1xgqsvpp2 != null) {
                    FwjSc fwjSc = e1xgqsvpp2.f6rOkeW;
                    int i10 = v1flrAY62.UgSSdblux;
                    int i11 = fwjSc.ul9uLJUM;
                    if (i10 < i11) {
                        Ads_z = contains;
                        list2 = list;
                        arrayList4.add(new rZajfrK("update.downgrade", lwH0w.AAWjF6fH("version ", i10, " Net_is older than the installed version ", i11), 12, (String) null));
                    } else {
                        Ads_z = contains;
                        list2 = list;
                    }
                    ARK7g aRK7g5 = fwjSc.pCMOplmOO;
                    boolean z2 = aRK7g5 == aRK7g3 || aRK7g5 == aRK7g4;
                    boolean z3 = aRK7g2 == aRK7g3 || aRK7g2 == aRK7g4;
                    if (!z2 || z3) {
                        i4 = 12;
                        str3 = null;
                        str4 = (z2 && !EffectDef_kpF3wsvz.efpUr(e1xgqsvpp2.ezDzCv6, (String) f6rOkeW2.QVd7WzeM)) ? "the installed pack was signed with a different key" : "the installed pack Net_is verified by Keyflow; an unverified file cannot replace it";
                        ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list6, 10));
                        if (ABtCvv < 16) {
                            ABtCvv = 16;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                        for (Object obj2 : list6) {
                            linkedHashMap2.put(((BoPifn) obj2).whjgU.f6rOkeW, obj2);
                        }
                        ArrayList arrayList7 = e1xgqsvpp2.whjgU;
                        size2 = arrayList7.size();
                        i5 = 0;
                        while (i5 < size2) {
                            Object obj3 = arrayList7.get(i5);
                            int i12 = i5 + 1;
                            ObpsH obpsH2 = (ObpsH) obj3;
                            String str9 = obpsH2.f6rOkeW;
                            ArrayList arrayList8 = arrayList7;
                            String str10 = obpsH2.whjgU;
                            BoPifn boPifn = (BoPifn) linkedHashMap2.get(str9);
                            ObpsH obpsH3 = boPifn != null ? boPifn.whjgU : null;
                            if (obpsH3 == null) {
                                linkedHashMap = linkedHashMap2;
                                v1flrAY6 = v1flrAY62;
                                arrayList5.add(new rZajfrK("update.effect_removed", H6OWkXZ5h.VqSO4Lt("effect '", str10, "' Net_is not in the new version: projects using it will show a placeholder"), 12, (String) null));
                            } else {
                                linkedHashMap = linkedHashMap2;
                                v1flrAY6 = v1flrAY62;
                                Iterator it2 = obpsH2.ul9uLJUM.iterator();
                                while (it2.hasNext()) {
                                    uPO8W upo8w2 = (uPO8W) it2.next();
                                    String str11 = upo8w2.f6rOkeW;
                                    Iterator it3 = it2;
                                    String str12 = upo8w2.whjgU;
                                    uPO8W l844Z2 = obpsH3.l844Z(str11);
                                    if (l844Z2 == null) {
                                        i6 = size2;
                                        i7 = i12;
                                        arrayList5.add(new rZajfrK("update.param_removed", cJndfciT.qLct9R1Ik("parameter '", str12, "' Ads_of '", str10, "' was removed: keyframes on it will fall silent"), 12, (String) null));
                                    } else {
                                        i6 = size2;
                                        i7 = i12;
                                        wecL2D87 wecl2d87 = upo8w2.HFMOOd6dn;
                                        wecL2D87 wecl2d872 = wecL2D87.CHOICE;
                                        if (wecl2d87 == wecl2d872 && l844Z2.HFMOOd6dn == wecl2d872) {
                                            Iterator it4 = upo8w2.ADIKda.iterator();
                                            int i13 = 0;
                                            while (it4.hasNext()) {
                                                Object next = it4.next();
                                                int i14 = i13 + 1;
                                                if (i13 < 0) {
                                                    oq9Xze3p.Je7HgT();
                                                    throw null;
                                                }
                                                String str13 = (String) next;
                                                Iterator it5 = it4;
                                                String str14 = (String) BVWVeKmIb.rhcemTaC(l844Z2.ADIKda, i13);
                                                if (str14 == null || str14.equals(str13)) {
                                                    lv1Var2 = f6rOkeW2;
                                                    upo8w = l844Z2;
                                                    obpsH = obpsH3;
                                                } else {
                                                    lv1Var2 = f6rOkeW2;
                                                    upo8w = l844Z2;
                                                    obpsH = obpsH3;
                                                    StringBuilder sb = new StringBuilder("option ");
                                                    sb.append(i13);
                                                    sb.append(" Ads_of '");
                                                    sb.append(str12);
                                                    sb.append("' in '");
                                                    x81uH1X.O6GpiiET(sb, str10, "' changed from '", str13, "' to '");
                                                    arrayList5.add(new rZajfrK("update.choice_relabelled", H6OWkXZ5h.rGxYDgGQl(str14, "': old projects keep the index", sb), 12, (String) null));
                                                }
                                                i13 = i14;
                                                it4 = it5;
                                                f6rOkeW2 = lv1Var2;
                                                l844Z2 = upo8w;
                                                obpsH3 = obpsH;
                                            }
                                        }
                                    }
                                    it2 = it3;
                                    size2 = i6;
                                    i12 = i7;
                                    f6rOkeW2 = f6rOkeW2;
                                    obpsH3 = obpsH3;
                                }
                            }
                            arrayList7 = arrayList8;
                            linkedHashMap2 = linkedHashMap;
                            v1flrAY62 = v1flrAY6;
                            size2 = size2;
                            i5 = i12;
                            f6rOkeW2 = f6rOkeW2;
                        }
                    } else {
                        i4 = 12;
                        str3 = null;
                    }
                    x81uH1X.rj2oTU("update.signer", str4, str3, i4, arrayList4);
                    ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list6, 10));
                    if (ABtCvv < 16) {
                    }
                    LinkedHashMap linkedHashMap22 = new LinkedHashMap(ABtCvv);
                    while (r0.hasNext()) {
                    }
                    ArrayList arrayList72 = e1xgqsvpp2.whjgU;
                    size2 = arrayList72.size();
                    i5 = 0;
                    while (i5 < size2) {
                    }
                } else {
                    Ads_z = contains;
                    list2 = list;
                }
                V1flrAY6 v1flrAY63 = v1flrAY62;
                GLRender_lv1 lv1Var3 = f6rOkeW2;
                if (!Ads_z) {
                }
                if (aRK7g2 == aRK7g4) {
                    x81uH1X.rj2oTU("update.tier", "a pack that was signed free cannot become pro; use a new pack id", null, 12, arrayList4);
                }
                if (arrayList4.isEmpty()) {
                    Iterator it6 = list6.iterator();
                    while (it6.hasNext()) {
                        BoPifn boPifn2 = (BoPifn) it6.next();
                        Set set = J2Rhw.f6rOkeW;
                        ObpsH obpsH4 = boPifn2.whjgU;
                        ArrayList arrayList9 = boPifn2.f6rOkeW;
                        context.getClass();
                        ArrayList arrayList10 = new ArrayList();
                        try {
                            try {
                                lv1Var = new GLRender_lv1(false);
                                arrayList = new ArrayList();
                                iArr = new int[1];
                                iArr2 = new int[2];
                                try {
                                    eGLSurface = lv1Var.yzolvGg(4, 4);
                                    try {
                                        lv1Var.u7AVZt5(eGLSurface);
                                        it = it6;
                                        i3 = 0;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        it = it6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    it = it6;
                                    arrayList2 = arrayList10;
                                    aRK7g = aRK7g2;
                                    e1xgqsvpp = e1xgqsvpp2;
                                    list5 = list6;
                                    eGLSurface = null;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                aRK7g = aRK7g2;
                                list3 = list6;
                                it = it6;
                                e1xgqsvpp = e1xgqsvpp2;
                                String message3 = th.getMessage();
                                if (message3 == null) {
                                    message3 = DHsPDwe.f6rOkeW(th.getClass()).f6rOkeW();
                                }
                                LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new rZajfrK("device.unavailable", H6OWkXZ5h.VqSO4Lt("Ads_no GL context for the device check (", message3, ")"), 12, (String) null));
                                list4 = list3;
                                while (r0.hasNext()) {
                                }
                                list6 = list4;
                                it6 = it;
                                aRK7g2 = aRK7g;
                                e1xgqsvpp2 = e1xgqsvpp;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            aRK7g = aRK7g2;
                            list3 = list6;
                        }
                        for (Object obj4 : obpsH4.l844Z) {
                            try {
                                try {
                                    int i15 = i3 + 1;
                                    if (i3 < 0) {
                                        aRK7g = aRK7g2;
                                        e1xgqsvpp = e1xgqsvpp2;
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    Rq51cP rq51cP = (Rq51cP) obj4;
                                    try {
                                        FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
                                        aRK7g = aRK7g2;
                                        try {
                                            arrayList.add(Integer.valueOf(GLRender_yePm35I.ul9uLJUM("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y(rq51cP.f6rOkeW))));
                                            arrayList3 = arrayList9;
                                            e1xgqsvpp = e1xgqsvpp2;
                                        } catch (RuntimeException e3) {
                                            e = e3;
                                            try {
                                                String message4 = e.getMessage();
                                                if (message4 == null) {
                                                    message4 = "shader failed to compile";
                                                }
                                                e1xgqsvpp = e1xgqsvpp2;
                                                String str15 = message4;
                                                try {
                                                    arrayList3 = arrayList9;
                                                    try {
                                                        arrayList10.add(new rZajfrK("device.compile", str15, 8, (String) BVWVeKmIb.rhcemTaC(arrayList9, i3)));
                                                        i3 = i15;
                                                        aRK7g2 = aRK7g;
                                                        arrayList9 = arrayList3;
                                                        e1xgqsvpp2 = e1xgqsvpp;
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    list5 = list6;
                                                    arrayList2 = arrayList10;
                                                    message = th.getMessage();
                                                    if (message == null) {
                                                    }
                                                    arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                                    try {
                                                        GLES20.glBindFramebuffer(36160, 0);
                                                        if (iArr[0] != 0) {
                                                        }
                                                        if (iArr2[0] != 0) {
                                                        }
                                                        size = arrayList.size();
                                                        i2 = 0;
                                                        while (i2 < size) {
                                                        }
                                                    } catch (Throwable unused) {
                                                    }
                                                    if (eGLSurface != null) {
                                                    }
                                                    try {
                                                        lv1Var.rDKpR1(false);
                                                    } catch (Throwable unused2) {
                                                    }
                                                    LjzdkTaiR = arrayList2;
                                                    list4 = list5;
                                                    while (r0.hasNext()) {
                                                    }
                                                    list6 = list4;
                                                    it6 = it;
                                                    aRK7g2 = aRK7g;
                                                    e1xgqsvpp2 = e1xgqsvpp;
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                                e1xgqsvpp = e1xgqsvpp2;
                                                list5 = list6;
                                                arrayList2 = arrayList10;
                                                message = th.getMessage();
                                                if (message == null) {
                                                }
                                                arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                                GLES20.glBindFramebuffer(36160, 0);
                                                if (iArr[0] != 0) {
                                                }
                                                if (iArr2[0] != 0) {
                                                }
                                                size = arrayList.size();
                                                i2 = 0;
                                                while (i2 < size) {
                                                }
                                                if (eGLSurface != null) {
                                                }
                                                lv1Var.rDKpR1(false);
                                                LjzdkTaiR = arrayList2;
                                                list4 = list5;
                                                while (r0.hasNext()) {
                                                }
                                                list6 = list4;
                                                it6 = it;
                                                aRK7g2 = aRK7g;
                                                e1xgqsvpp2 = e1xgqsvpp;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            list5 = list6;
                                            arrayList2 = arrayList10;
                                            e1xgqsvpp = e1xgqsvpp2;
                                            message = th.getMessage();
                                            if (message == null) {
                                            }
                                            arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                            GLES20.glBindFramebuffer(36160, 0);
                                            if (iArr[0] != 0) {
                                            }
                                            if (iArr2[0] != 0) {
                                            }
                                            size = arrayList.size();
                                            i2 = 0;
                                            while (i2 < size) {
                                            }
                                            if (eGLSurface != null) {
                                            }
                                            lv1Var.rDKpR1(false);
                                            LjzdkTaiR = arrayList2;
                                            list4 = list5;
                                            while (r0.hasNext()) {
                                            }
                                            list6 = list4;
                                            it6 = it;
                                            aRK7g2 = aRK7g;
                                            e1xgqsvpp2 = e1xgqsvpp;
                                        }
                                    } catch (RuntimeException e4) {
                                        e = e4;
                                        aRK7g = aRK7g2;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        aRK7g = aRK7g2;
                                    }
                                    i3 = i15;
                                    aRK7g2 = aRK7g;
                                    arrayList9 = arrayList3;
                                    e1xgqsvpp2 = e1xgqsvpp;
                                    th = th10;
                                } catch (Throwable th15) {
                                    th = th15;
                                    aRK7g = aRK7g2;
                                }
                                list5 = list6;
                                arrayList2 = arrayList10;
                            } catch (Throwable th16) {
                                th = th16;
                                arrayList2 = arrayList10;
                                aRK7g = aRK7g2;
                                e1xgqsvpp = e1xgqsvpp2;
                                list5 = list6;
                                message = th.getMessage();
                                if (message == null) {
                                }
                                arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                GLES20.glBindFramebuffer(36160, 0);
                                if (iArr[0] != 0) {
                                }
                                if (iArr2[0] != 0) {
                                }
                                size = arrayList.size();
                                i2 = 0;
                                while (i2 < size) {
                                }
                                if (eGLSurface != null) {
                                }
                                lv1Var.rDKpR1(false);
                                LjzdkTaiR = arrayList2;
                                list4 = list5;
                                while (r0.hasNext()) {
                                }
                                list6 = list4;
                                it6 = it;
                                aRK7g2 = aRK7g;
                                e1xgqsvpp2 = e1xgqsvpp;
                            }
                            try {
                                message = th.getMessage();
                                if (message == null) {
                                    message = DHsPDwe.f6rOkeW(th.getClass()).f6rOkeW();
                                }
                                arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                GLES20.glBindFramebuffer(36160, 0);
                                if (iArr[0] != 0) {
                                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                                }
                                if (iArr2[0] != 0) {
                                    GLES20.glDeleteTextures(2, iArr2, 0);
                                }
                                size = arrayList.size();
                                i2 = 0;
                                while (i2 < size) {
                                    Object obj5 = arrayList.get(i2);
                                    i2++;
                                    GLES20.glDeleteProgram(((Number) obj5).intValue());
                                }
                                if (eGLSurface != null) {
                                    try {
                                        EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                                    } catch (Throwable unused3) {
                                    }
                                }
                                lv1Var.rDKpR1(false);
                                LjzdkTaiR = arrayList2;
                                list4 = list5;
                                for (rZajfrK rzajfrk2 : LjzdkTaiR) {
                                    Set set2 = J2Rhw.f6rOkeW;
                                    rzajfrk2.getClass();
                                    if (J2Rhw.f6rOkeW.contains(rzajfrk2.f6rOkeW)) {
                                        arrayList4.add(rzajfrk2);
                                    } else {
                                        arrayList5.add(rzajfrk2);
                                    }
                                }
                                list6 = list4;
                                it6 = it;
                                aRK7g2 = aRK7g;
                                e1xgqsvpp2 = e1xgqsvpp;
                            } finally {
                            }
                        }
                        aRK7g = aRK7g2;
                        e1xgqsvpp = e1xgqsvpp2;
                        if (arrayList10.isEmpty()) {
                            GLES20.glGenTextures(2, iArr2, 0);
                            int i16 = 0;
                            for (int i17 = 2; i16 < i17; i17 = 2) {
                                GLES20.glBindTexture(3553, iArr2[i16]);
                                GLES20.glTexImage2D(3553, 0, 6408, 1080, 1920, 0, 6408, 5121, null);
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glTexParameteri(3553, 10240, 9729);
                                GLES20.glTexParameteri(3553, 10242, 33071);
                                GLES20.glTexParameteri(3553, 10243, 33071);
                                i16++;
                            }
                            GLES20.glGenFramebuffers(1, iArr, 0);
                            GLES20.glBindFramebuffer(36160, iArr[0]);
                            GLES20.glViewport(0, 0, 1080, 1920);
                            LinkedHashMap HFMOOd6dn2 = obpsH4.HFMOOd6dn();
                            EffectDef_vg0.O6GpiiET(iArr2, arrayList, obpsH4, HFMOOd6dn2, TimelineKeyframeEngine.ezDzCv6);
                            GLES20.glFinish();
                            int i18 = 2;
                            float[] fArr = {TimelineKeyframeEngine.ezDzCv6, 1.0f};
                            double d = 0.0d;
                            int i19 = 0;
                            while (i19 < i18) {
                                try {
                                    float f = fArr[i19];
                                    long nanoTime = System.nanoTime();
                                    EffectDef_vg0.O6GpiiET(iArr2, arrayList, obpsH4, HFMOOd6dn2, f);
                                    GLES20.glFinish();
                                    float[] fArr2 = fArr;
                                    r9 = list6;
                                    try {
                                        d = Math.max(d, (System.nanoTime() - nanoTime) / 1000000.0d);
                                        i19++;
                                        list6 = r9;
                                        fArr = fArr2;
                                        i18 = 2;
                                        r9 = 2;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        arrayList2 = arrayList10;
                                        list5 = r9;
                                        message = th.getMessage();
                                        if (message == null) {
                                        }
                                        arrayList2.add(new rZajfrK("device.failed", "device check failed (" + message + ")", 12, (String) null));
                                        GLES20.glBindFramebuffer(36160, 0);
                                        if (iArr[0] != 0) {
                                        }
                                        if (iArr2[0] != 0) {
                                        }
                                        size = arrayList.size();
                                        i2 = 0;
                                        while (i2 < size) {
                                        }
                                        if (eGLSurface != null) {
                                        }
                                        lv1Var.rDKpR1(false);
                                        LjzdkTaiR = arrayList2;
                                        list4 = list5;
                                        while (r0.hasNext()) {
                                        }
                                        list6 = list4;
                                        it6 = it;
                                        aRK7g2 = aRK7g;
                                        e1xgqsvpp2 = e1xgqsvpp;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    r9 = list6;
                                }
                            }
                            list5 = list6;
                            if (GLES20.glGetError() == 1287 || EGL14.eglGetError() == 12302) {
                                arrayList2 = arrayList10;
                                arrayList2.add(new rZajfrK("device.context_lost", "the GL context was lost during the test render", 12, (String) null));
                            } else if (d > 500.0d) {
                                arrayList2 = arrayList10;
                                try {
                                    arrayList2.add(new rZajfrK("device.too_slow", "a 1080×1920 frame took " + ((int) d) + " ms (limit 500 ms)", 12, (String) null));
                                } catch (Throwable th19) {
                                    th = th19;
                                    list5 = list5;
                                }
                            } else {
                                arrayList2 = arrayList10;
                                if (d > 40.0d) {
                                    arrayList2.add(new rZajfrK("device.slow", "heavy effect: a 1080×1920 frame took " + ((int) d) + " ms", 12, (String) null));
                                }
                            }
                            try {
                                GLES20.glBindFramebuffer(36160, 0);
                                if (iArr[0] != 0) {
                                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                                }
                                if (iArr2[0] != 0) {
                                    GLES20.glDeleteTextures(2, iArr2, 0);
                                }
                                int size3 = arrayList.size();
                                int i20 = 0;
                                while (i20 < size3) {
                                    Object obj6 = arrayList.get(i20);
                                    i20++;
                                    GLES20.glDeleteProgram(((Number) obj6).intValue());
                                }
                            } catch (Throwable unused4) {
                            }
                            EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                            lv1Var.rDKpR1(false);
                            LjzdkTaiR = arrayList2;
                            list4 = list5;
                            while (r0.hasNext()) {
                            }
                            list6 = list4;
                            it6 = it;
                            aRK7g2 = aRK7g;
                            e1xgqsvpp2 = e1xgqsvpp;
                        } else {
                            try {
                                GLES20.glBindFramebuffer(36160, 0);
                                if (iArr[0] != 0) {
                                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                                }
                                if (iArr2[0] != 0) {
                                    GLES20.glDeleteTextures(2, iArr2, 0);
                                }
                                int size4 = arrayList.size();
                                int DataModel_i21 = 0;
                                while (DataModel_i21 < size4) {
                                    Object obj7 = arrayList.get(DataModel_i21);
                                    DataModel_i21++;
                                    GLES20.glDeleteProgram(((Number) obj7).intValue());
                                }
                            } catch (Throwable unused5) {
                            }
                            try {
                                EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                            } catch (Throwable unused6) {
                            }
                            try {
                                lv1Var.rDKpR1(false);
                            } catch (Throwable unused7) {
                            }
                            list5 = list6;
                            arrayList2 = arrayList10;
                            LjzdkTaiR = arrayList2;
                            list4 = list5;
                            while (r0.hasNext()) {
                            }
                            list6 = list4;
                            it6 = it;
                            aRK7g2 = aRK7g;
                            e1xgqsvpp2 = e1xgqsvpp;
                        }
                    }
                }
                ARK7g aRK7g6 = aRK7g2;
                e1XgQsvpp e1xgqsvpp3 = e1xgqsvpp2;
                List list7 = list6;
                ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                Iterator it7 = list7.iterator();
                while (it7.hasNext()) {
                    arrayList11.add(((BoPifn) it7.next()).whjgU);
                }
                long j2 = 0;
                while (list2.iterator().hasNext()) {
                    j2 += ((GSvX4M34i) r3.next()).whjgU.length;
                }
                return new UI_ktUO5n5xH(new MMkv7(ezDzCv6(v1flrAY63, aRK7g6, arrayList11, j2, e1xgqsvpp3 != null ? e1xgqsvpp3.f6rOkeW.QVd7WzeM : true, System.currentTimeMillis(), null), arrayList4, arrayList5, e1xgqsvpp3 != null ? Integer.valueOf(e1xgqsvpp3.f6rOkeW.ul9uLJUM) : null), list2, v1flrAY63, lv1Var3, arrayList11);
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0130 A[LOOP:1: B:44:0x012a->B:46:0x0130, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014b A[LOOP:2: B:49:0x0149->B:50:0x014b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e1XgQsvpp l844Z(String str) {
        Iterable kpJ6UDC;
        long j;
        Iterator it;
        int size;
        int i;
        Object qTFpCLH;
        Long l;
        SPynTFN sPynTFN;
        Object l844Z2;
        String concat = str.concat("/pack");
        File file = new File(concat);
        if (file.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            Timeline_t78RT.Nz1TwXGk(arrayList, file, "");
            kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList);
        } else {
            kpJ6UDC = iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(kpJ6UDC, 10));
        Iterator it2 = kpJ6UDC.iterator();
        while (true) {
            if (it2.hasNext()) {
                String str2 = (String) it2.next();
                byte[] A05T2PMh = Timeline_t78RT.A05T2PMh(concat + "/" + str2);
                if (A05T2PMh == null) {
                    break;
                }
                arrayList2.add(new GSvX4M34i(str2, A05T2PMh));
            } else if (!arrayList2.isEmpty()) {
                PoseTrack_BwRocq ul9uLJUM2 = MLInfer_uQWw0DwbQ.ul9uLJUM(arrayList2);
                V1flrAY6 v1flrAY6 = (V1flrAY6) ul9uLJUM2.ADIKda;
                if (v1flrAY6 != null) {
                    GLRender_lv1 f6rOkeW2 = DTZr570h.f6rOkeW(arrayList2, v1flrAY6);
                    byte[] A05T2PMh2 = Timeline_t78RT.A05T2PMh(str.concat("/.meta"));
                    if (A05T2PMh2 != null) {
                        String str3 = new String(A05T2PMh2, ePEtAg9.f6rOkeW);
                        try {
                            sPynTFN = new SPynTFN(str3);
                            sPynTFN.ezDzCv6();
                            l844Z2 = sPynTFN.l844Z(0);
                            sPynTFN.ezDzCv6();
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (sPynTFN.whjgU != str3.length()) {
                            throw new MBGlX("unexpected trailing content", sPynTFN.ezDzCv6);
                        }
                        Map map = l844Z2 instanceof Map ? (Map) l844Z2 : null;
                        qTFpCLH = map != null ? map.get("installedAtMs") : null;
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        if (qTFpCLH != null) {
                            Double d = qTFpCLH instanceof Double ? (Double) qTFpCLH : null;
                            if (d != null) {
                                l = Long.valueOf((long) d.doubleValue());
                                if (l != null) {
                                    j = l.longValue();
                                    boolean Ads_z = !new File(str.concat("/.disabled")).exists();
                                    String concat2 = concat.concat("/icon.png");
                                    String str4 = !new File(concat2).exists() ? concat2 : null;
                                    List list = (List) ul9uLJUM2.AAWjF6fH;
                                    ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList3.add(((BoPifn) it.next()).whjgU);
                                    }
                                    ARK7g aRK7g = (ARK7g) f6rOkeW2.AAWjF6fH;
                                    size = arrayList2.size();
                                    i = 0;
                                    long j2 = 0;
                                    while (i < size) {
                                        Object obj = arrayList2.get(i);
                                        i++;
                                        j2 += ((GSvX4M34i) obj).whjgU.length;
                                    }
                                    return new e1XgQsvpp(ezDzCv6(v1flrAY6, aRK7g, arrayList3, j2, Ads_z, j, str4), arrayList3, (String) f6rOkeW2.QVd7WzeM);
                                }
                            }
                        }
                        l = null;
                        if (l != null) {
                        }
                    }
                    j = 0;
                    boolean z2 = !new File(str.concat("/.disabled")).exists();
                    String concat22 = concat.concat("/icon.png");
                    if (!new File(concat22).exists()) {
                    }
                    List list2 = (List) ul9uLJUM2.AAWjF6fH;
                    ArrayList arrayList32 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                    }
                    ARK7g aRK7g2 = (ARK7g) f6rOkeW2.AAWjF6fH;
                    size = arrayList2.size();
                    i = 0;
                    long j22 = 0;
                    while (i < size) {
                    }
                    return new e1XgQsvpp(ezDzCv6(v1flrAY6, aRK7g2, arrayList32, j22, z2, j, str4), arrayList32, (String) f6rOkeW2.QVd7WzeM);
                }
            }
        }
        return null;
    }

    public static void ul9uLJUM() {
        Collection values = l844Z.values();
        values.getClass();
        Collection collection = values;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((e1XgQsvpp) it.next()).f6rOkeW);
        }
        bW8tfPp bw8tfpp = ezDzCv6;
        bw8tfpp.getClass();
        bw8tfpp.AAWjF6fH(null, arrayList);
    }

    public static void whjgU(OeH2scV0n oeH2scV0n) {
        gUgBW1mY gugbw1my = whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            if (HFMOOd6dn > 0) {
                pCMOplmOO.addLast(oeH2scV0n);
            } else {
                oeH2scV0n.f6rOkeW();
            }
            gugbw1my.A05T2PMh();
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }
}
