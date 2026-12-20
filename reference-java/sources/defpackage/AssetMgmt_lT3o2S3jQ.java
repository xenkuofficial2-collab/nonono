package defpackage;

import android.content.Context;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AssetMgmt_lT3o2S3jQ {
    public static final AssetMgmt_lT3o2S3jQ f6rOkeW = new AssetMgmt_lT3o2S3jQ();
    public static final List whjgU = oq9Xze3p.w1oFEcp8("img_", "vid_", "vidthumb_", "aud_", "roto_", "model_", "modelaux_", "modeltex_", "modelrig_", "modelrigw_", "puppetmesh_");

    public static String AAWjF6fH(File file, x1tKun x1tkun, float f) {
        Object qTFpCLH;
        LinkedHashMap linkedHashMap;
        Object ul9uLJUM;
        String str = x1tkun.l844Z;
        String str2 = (String) EffectDef_AzTh91e.w1oFEcp8(EffectDef_kg2B870dM.BeCsUfuE(file, str), new lAMYYDs(5));
        if (str2 == null) {
            Timeline_CIEeezFy LjzdkTaiR = EffectDef_kg2B870dM.LjzdkTaiR(file, str, x1tkun.f6rOkeW, f);
            if (LjzdkTaiR == null) {
                return null;
            }
            DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
            return Timeline_NnFHqt.pCMOplmOO(LjzdkTaiR);
        }
        DataModel_eQlr9C eqlr9c2 = Timeline_NnFHqt.f6rOkeW;
        try {
            linkedHashMap = new LinkedHashMap();
            ul9uLJUM = new K6fzuJ(2, str2, false).ul9uLJUM();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (!(ul9uLJUM instanceof Gs0LuPN)) {
            throw new GWv0u("Value " + ul9uLJUM + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
        }
        linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM).f6rOkeW);
        qTFpCLH = Boolean.valueOf(linkedHashMap.containsKey("textPxPerUnit"));
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        if (((Boolean) qTFpCLH).booleanValue()) {
            return str2;
        }
        DataModel_eQlr9C eqlr9c3 = Timeline_NnFHqt.f6rOkeW;
        return Timeline_NnFHqt.pCMOplmOO(Timeline_NnFHqt.UgSSdblux(str2, f));
    }

    public static byte[] ADIKda(ZipFile zipFile, ZipEntry zipEntry) {
        long size = zipEntry.getSize();
        long j = 0;
        if (size < 0) {
            size = 0;
        }
        if (size > 67108864) {
            Analytics_xd5R7wH.UgSSdblux("entry too large");
            return null;
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            inputStream.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray.getClass();
                    inputStream.close();
                    return byteArray;
                }
                j += read;
                if (j > size) {
                    throw new IllegalStateException("entry longer than it declares");
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:91|92|(3:94|95|(11:97|(1:99)(6:126|(1:128)(1:135)|129|(1:131)(1:134)|132|133)|100|101|102|103|(1:105)|106|107|108|(1:110)(1:113)))(1:142)|136|(1:141)(1:140)|(0)(0)|100|101|102|103|(0)|106|107|108|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0277, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0281, code lost:
    
        r0 = new defpackage.DataModel_QTFpCLH(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028b A[Catch: all -> 0x0097, TryCatch #24 {all -> 0x0097, blocks: (B:32:0x0090, B:35:0x00a2, B:49:0x00ec, B:60:0x0122, B:69:0x015f, B:79:0x0185, B:81:0x019b, B:83:0x01a4, B:85:0x01b2, B:87:0x01b8, B:91:0x01c4, B:95:0x01d9, B:97:0x01df, B:99:0x0204, B:108:0x0287, B:110:0x028b, B:113:0x0297, B:125:0x0281, B:126:0x020b, B:128:0x0211, B:129:0x0226, B:131:0x0232, B:132:0x0257, B:134:0x0245, B:136:0x01ea, B:138:0x01f0, B:140:0x01f7, B:143:0x02a8, B:146:0x02ba, B:155:0x02e1, B:158:0x02e8, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x0309, B:172:0x02db, B:173:0x0318, B:179:0x033b, B:191:0x0335, B:176:0x0322, B:178:0x0328, B:185:0x032f, B:186:0x0334, B:101:0x025b, B:107:0x0271, B:122:0x027d, B:123:0x0280, B:103:0x025f, B:106:0x026e, B:118:0x027b, B:152:0x02c8, B:154:0x02ce, B:166:0x02d5, B:167:0x02da), top: B:31:0x0090, inners: #2, #9, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0297 A[Catch: all -> 0x0097, TryCatch #24 {all -> 0x0097, blocks: (B:32:0x0090, B:35:0x00a2, B:49:0x00ec, B:60:0x0122, B:69:0x015f, B:79:0x0185, B:81:0x019b, B:83:0x01a4, B:85:0x01b2, B:87:0x01b8, B:91:0x01c4, B:95:0x01d9, B:97:0x01df, B:99:0x0204, B:108:0x0287, B:110:0x028b, B:113:0x0297, B:125:0x0281, B:126:0x020b, B:128:0x0211, B:129:0x0226, B:131:0x0232, B:132:0x0257, B:134:0x0245, B:136:0x01ea, B:138:0x01f0, B:140:0x01f7, B:143:0x02a8, B:146:0x02ba, B:155:0x02e1, B:158:0x02e8, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x0309, B:172:0x02db, B:173:0x0318, B:179:0x033b, B:191:0x0335, B:176:0x0322, B:178:0x0328, B:185:0x032f, B:186:0x0334, B:101:0x025b, B:107:0x0271, B:122:0x027d, B:123:0x0280, B:103:0x025f, B:106:0x026e, B:118:0x027b, B:152:0x02c8, B:154:0x02ce, B:166:0x02d5, B:167:0x02da), top: B:31:0x0090, inners: #2, #9, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020b A[Catch: all -> 0x0097, TryCatch #24 {all -> 0x0097, blocks: (B:32:0x0090, B:35:0x00a2, B:49:0x00ec, B:60:0x0122, B:69:0x015f, B:79:0x0185, B:81:0x019b, B:83:0x01a4, B:85:0x01b2, B:87:0x01b8, B:91:0x01c4, B:95:0x01d9, B:97:0x01df, B:99:0x0204, B:108:0x0287, B:110:0x028b, B:113:0x0297, B:125:0x0281, B:126:0x020b, B:128:0x0211, B:129:0x0226, B:131:0x0232, B:132:0x0257, B:134:0x0245, B:136:0x01ea, B:138:0x01f0, B:140:0x01f7, B:143:0x02a8, B:146:0x02ba, B:155:0x02e1, B:158:0x02e8, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x0309, B:172:0x02db, B:173:0x0318, B:179:0x033b, B:191:0x0335, B:176:0x0322, B:178:0x0328, B:185:0x032f, B:186:0x0334, B:101:0x025b, B:107:0x0271, B:122:0x027d, B:123:0x0280, B:103:0x025f, B:106:0x026e, B:118:0x027b, B:152:0x02c8, B:154:0x02ce, B:166:0x02d5, B:167:0x02da), top: B:31:0x0090, inners: #2, #9, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c4 A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #18 {all -> 0x00cb, blocks: (B:36:0x00b5, B:405:0x05c4, B:408:0x05d0, B:50:0x00f1, B:61:0x013c, B:70:0x0166, B:195:0x0356, B:196:0x0359, B:198:0x035f, B:204:0x037a, B:207:0x0381, B:209:0x0386, B:210:0x0390, B:216:0x03b8, B:219:0x03bf, B:221:0x03c4, B:238:0x0409, B:241:0x0410, B:243:0x0415, B:257:0x043d, B:259:0x0441, B:272:0x045b, B:273:0x0464, B:275:0x0471, B:278:0x047e, B:281:0x0486, B:283:0x0490, B:286:0x049a, B:289:0x04a7, B:294:0x04b3, B:297:0x04c0, B:300:0x04c8, B:302:0x0502, B:314:0x051e, B:316:0x052d, B:317:0x0535, B:319:0x053b, B:322:0x0553, B:327:0x0557, B:329:0x057a, B:332:0x058c, B:376:0x0437, B:380:0x0403, B:383:0x03b2, B:390:0x0374, B:401:0x05bf, B:402:0x05c2, B:200:0x0365, B:203:0x036f, B:256:0x042d, B:235:0x03e0, B:377:0x03f8), top: B:8:0x0043, inners: #6, #7, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #24 {all -> 0x0097, blocks: (B:32:0x0090, B:35:0x00a2, B:49:0x00ec, B:60:0x0122, B:69:0x015f, B:79:0x0185, B:81:0x019b, B:83:0x01a4, B:85:0x01b2, B:87:0x01b8, B:91:0x01c4, B:95:0x01d9, B:97:0x01df, B:99:0x0204, B:108:0x0287, B:110:0x028b, B:113:0x0297, B:125:0x0281, B:126:0x020b, B:128:0x0211, B:129:0x0226, B:131:0x0232, B:132:0x0257, B:134:0x0245, B:136:0x01ea, B:138:0x01f0, B:140:0x01f7, B:143:0x02a8, B:146:0x02ba, B:155:0x02e1, B:158:0x02e8, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x0309, B:172:0x02db, B:173:0x0318, B:179:0x033b, B:191:0x0335, B:176:0x0322, B:178:0x0328, B:185:0x032f, B:186:0x0334, B:101:0x025b, B:107:0x0271, B:122:0x027d, B:123:0x0280, B:103:0x025f, B:106:0x026e, B:118:0x027b, B:152:0x02c8, B:154:0x02ce, B:166:0x02d5, B:167:0x02da), top: B:31:0x0090, inners: #2, #9, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0204 A[Catch: all -> 0x0097, TryCatch #24 {all -> 0x0097, blocks: (B:32:0x0090, B:35:0x00a2, B:49:0x00ec, B:60:0x0122, B:69:0x015f, B:79:0x0185, B:81:0x019b, B:83:0x01a4, B:85:0x01b2, B:87:0x01b8, B:91:0x01c4, B:95:0x01d9, B:97:0x01df, B:99:0x0204, B:108:0x0287, B:110:0x028b, B:113:0x0297, B:125:0x0281, B:126:0x020b, B:128:0x0211, B:129:0x0226, B:131:0x0232, B:132:0x0257, B:134:0x0245, B:136:0x01ea, B:138:0x01f0, B:140:0x01f7, B:143:0x02a8, B:146:0x02ba, B:155:0x02e1, B:158:0x02e8, B:160:0x02ec, B:161:0x02f0, B:163:0x02f6, B:165:0x0309, B:172:0x02db, B:173:0x0318, B:179:0x033b, B:191:0x0335, B:176:0x0322, B:178:0x0328, B:185:0x032f, B:186:0x0334, B:101:0x025b, B:107:0x0271, B:122:0x027d, B:123:0x0280, B:103:0x025f, B:106:0x026e, B:118:0x027b, B:152:0x02c8, B:154:0x02ce, B:166:0x02d5, B:167:0x02da), top: B:31:0x0090, inners: #2, #9, #22 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ModelVideoImportPipeline ETXmI(AssetMgmt_lT3o2S3jQ lt3o2s3jq, File file, File file2, ArrayList arrayList) {
        String str;
        ModelVideoImportPipeline xoq7ucfn;
        ZipFile zipFile;
        boolean Ads_z;
        qF31JfdI qf31jfdi;
        Object qTFpCLH;
        qF31JfdI qf31jfdi2;
        Exception e;
        int size;
        int i;
        Throwable th;
        Object qTFpCLH2;
        JSONObject jSONObject;
        Object obj;
        int i2;
        Object qTFpCLH3;
        LinkedHashMap linkedHashMap;
        Object qTFpCLH4;
        jqaILr9x4 jqailr9x4;
        Object qTFpCLH5;
        Object qTFpCLH6;
        qF31JfdI qf31jfdi3;
        String str2;
        int i3;
        HashMap hashMap;
        Object obj2;
        HashMap hashMap2;
        Object qTFpCLH7;
        Object qTFpCLH8;
        String ICM9sxe;
        File file3;
        Object qTFpCLH9;
        long size2;
        xoq7ucfN xoq7ucfn2;
        String str3;
        qF31JfdI qf31jfdi4 = qF31JfdI.ETXmI;
        qF31JfdI qf31jfdi5 = qF31JfdI.ADIKda;
        long usableSpace = file.getUsableSpace();
        String str4 = "media/";
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        try {
            str = "";
        } catch (Exception e2) {
            e = e2;
            str = "";
        }
        try {
            zipFile = new ZipFile(file2);
            try {
                try {
                    ZipEntry entry = zipFile.getEntry("manifest.json");
                    if (entry != null) {
                        qf31jfdi = qf31jfdi4;
                        try {
                            qTFpCLH = new String(ADIKda(zipFile, entry), ePEtAg9.f6rOkeW);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                qTFpCLH = new DataModel_QTFpCLH(th);
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                }
                                str3 = (String) qTFpCLH;
                                if (str3 == null) {
                                }
                                qTFpCLH2 = new JSONObject(str3);
                                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                }
                                jSONObject = (JSONObject) qTFpCLH2;
                                if (jSONObject == null) {
                                }
                                if (i2 <= 1) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                qf31jfdi2 = qf31jfdi;
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    try {
                                        EffectDef_ts0.DeqBrqJkz(zipFile, th);
                                        throw th4;
                                    } catch (Exception e3) {
                                        e = e3;
                                        String message = e.getMessage();
                                        xoq7ucfN xoq7ucfn3 = new xoq7ucfN(qf31jfdi2, message != null ? str : message);
                                        size = arrayList3.size();
                                        i = 0;
                                        while (i < size) {
                                        }
                                        return xoq7ucfn3;
                                    }
                                }
                            }
                        }
                    } else {
                        qf31jfdi = qf31jfdi4;
                        qTFpCLH = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    qf31jfdi = qf31jfdi4;
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                try {
                    str3 = (String) qTFpCLH;
                    if (str3 == null) {
                        str3 = "{}";
                    }
                    qTFpCLH2 = new JSONObject(str3);
                } catch (Throwable th6) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th6);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    qTFpCLH2 = null;
                }
                jSONObject = (JSONObject) qTFpCLH2;
                if (jSONObject == null) {
                    obj = qTFpCLH;
                    try {
                        i2 = jSONObject.optInt("format", 1);
                    } catch (Throwable th7) {
                        th = th7;
                        qf31jfdi2 = qf31jfdi;
                        throw th;
                    }
                } else {
                    obj = qTFpCLH;
                    i2 = 1;
                }
                try {
                } catch (Exception e4) {
                    e = e4;
                    qf31jfdi2 = qf31jfdi;
                    String message2 = e.getMessage();
                    xoq7ucfN xoq7ucfn32 = new xoq7ucfN(qf31jfdi2, message2 != null ? str : message2);
                    size = arrayList3.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        try {
                            ((File) obj3).delete();
                        } catch (Throwable unused) {
                        }
                    }
                    return xoq7ucfn32;
                }
            } catch (Throwable th8) {
                th = th8;
                Ads_z = false;
                if (!Ads_z) {
                    int size3 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList3.get(i4);
                        i4++;
                        try {
                            ((File) obj4).delete();
                        } catch (Throwable unused2) {
                        }
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            String message3 = e.getMessage();
            xoq7ucfn = new xoq7ucfN(qf31jfdi5, message3 == null ? str : message3);
            return xoq7ucfn;
        }
        if (i2 <= 1) {
            xoq7ucfN xoq7ucfn4 = new xoq7ucfN(qF31JfdI.AAWjF6fH, "format " + i2);
            zipFile.close();
            int size4 = arrayList3.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = arrayList3.get(i5);
                i5++;
                ((File) obj5).delete();
            }
            return xoq7ucfn4;
        }
        try {
            ZipEntry entry2 = zipFile.getEntry("project.json");
            String str5 = entry2 != null ? new String(ADIKda(zipFile, entry2), ePEtAg9.f6rOkeW) : null;
            if (str5 == null) {
                xoq7ucfn2 = new xoq7ucfN(qf31jfdi5);
                zipFile.close();
                int size5 = arrayList3.size();
                int i6 = 0;
                while (i6 < size5) {
                    Object obj6 = arrayList3.get(i6);
                    i6++;
                    ((File) obj6).delete();
                }
            } else {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                entries.getClass();
                ArrayList list = Collections.list(entries);
                list.getClass();
                int size6 = list.size();
                qF31JfdI qf31jfdi6 = qF31JfdI.QVd7WzeM;
                if (size6 <= 4096) {
                    String str6 = str5;
                    if (!ezDzCv6(list, usableSpace - 268435456)) {
                        xoq7ucfN xoq7ucfn5 = new xoq7ucfN(qF31JfdI.yzolvGg);
                        zipFile.close();
                        int size7 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList3.get(i7);
                            i7++;
                            ((File) obj7).delete();
                        }
                        return xoq7ucfn5;
                    }
                    int size8 = list.size();
                    Object obj8 = null;
                    int Ads_i8 = 0;
                    while (Ads_i8 < size8) {
                        int UI_i9 = Ads_i8 + 1;
                        ZipEntry zipEntry = (ZipEntry) list.get(Ads_i8);
                        ArrayList arrayList5 = list;
                        String name = zipEntry.getName();
                        if (!zipEntry.isDirectory()) {
                            name.getClass();
                            if (name.startsWith(str4)) {
                                String QVd7WzeM = QVd7WzeM(FrFCZD.IlzY9q(name, str4));
                                if (QVd7WzeM.length() > 0) {
                                    if (pCMOplmOO(zipEntry)) {
                                        str2 = str4;
                                        i3 = size8;
                                        obj2 = obj8;
                                        try {
                                            if (QVd7WzeM.startsWith("modelrig_")) {
                                                qf31jfdi3 = qf31jfdi6;
                                                if (T2AXuk0.BeCsUfuE(QVd7WzeM, ".json", false)) {
                                                    ICM9sxe = FrFCZD.ICM9sxe(FrFCZD.IlzY9q(QVd7WzeM, "modelrig_"), ".json");
                                                    if (ICM9sxe != null) {
                                                        file3 = l844Z(file, QVd7WzeM);
                                                        hashMap2 = hashMap4;
                                                    } else {
                                                        Object obj9 = hashMap3.get(ICM9sxe);
                                                        if (obj9 == null) {
                                                            hashMap2 = hashMap4;
                                                            String uuid = UUID.randomUUID().toString();
                                                            uuid.getClass();
                                                            hashMap3.put(ICM9sxe, uuid);
                                                            obj9 = uuid;
                                                        } else {
                                                            hashMap2 = hashMap4;
                                                        }
                                                        String str7 = (String) obj9;
                                                        file3 = new File(file, QVd7WzeM.startsWith("modelrigw_") ? "modelrigw_" + str7 + ".bin" : "modelrig_" + str7 + ".json");
                                                    }
                                                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                                                    inputStream.getClass();
                                                    size2 = zipEntry.getSize();
                                                    if (size2 < 0) {
                                                        size2 = 0;
                                                    }
                                                    whjgU(inputStream, file3, size2);
                                                    inputStream.close();
                                                    qTFpCLH9 = RHta768t.f6rOkeW;
                                                    if (qTFpCLH9 instanceof DataModel_QTFpCLH) {
                                                        arrayList3.add(file3);
                                                        linkedHashMap2.put(QVd7WzeM, file3);
                                                    } else {
                                                        file3.delete();
                                                        arrayList4.add(QVd7WzeM);
                                                    }
                                                }
                                            } else {
                                                qf31jfdi3 = qf31jfdi6;
                                            }
                                            inputStream.getClass();
                                            size2 = zipEntry.getSize();
                                            if (size2 < 0) {
                                            }
                                            whjgU(inputStream, file3, size2);
                                            inputStream.close();
                                            qTFpCLH9 = RHta768t.f6rOkeW;
                                            if (qTFpCLH9 instanceof DataModel_QTFpCLH) {
                                            }
                                        } finally {
                                        }
                                        ICM9sxe = (QVd7WzeM.startsWith("modelrigw_") && T2AXuk0.BeCsUfuE(QVd7WzeM, ".bin", false)) ? FrFCZD.ICM9sxe(FrFCZD.IlzY9q(QVd7WzeM, "modelrigw_"), ".bin") : null;
                                        if (ICM9sxe != null) {
                                        }
                                        InputStream inputStream2 = zipFile.getInputStream(zipEntry);
                                    } else {
                                        arrayList4.add(QVd7WzeM);
                                        qf31jfdi3 = qf31jfdi6;
                                        str2 = str4;
                                        i3 = size8;
                                        hashMap = hashMap4;
                                        hashMap4 = hashMap;
                                        list = arrayList5;
                                        Ads_i8 = UI_i9;
                                        qf31jfdi6 = qf31jfdi3;
                                        str4 = str2;
                                        size8 = i3;
                                    }
                                }
                            } else {
                                qf31jfdi3 = qf31jfdi6;
                                str2 = str4;
                                i3 = size8;
                                obj2 = obj8;
                                hashMap2 = hashMap4;
                                if (name.startsWith("fonts/")) {
                                    String QVd7WzeM2 = QVd7WzeM(FrFCZD.IlzY9q(name, "fonts/"));
                                    if (QVd7WzeM2.length() > 0) {
                                        try {
                                        } catch (Throwable th9) {
                                            qTFpCLH8 = new DataModel_QTFpCLH(th9);
                                        }
                                        if (!pCMOplmOO(zipEntry)) {
                                            throw new IllegalStateException("implausible compression");
                                        }
                                        qTFpCLH8 = ADIKda(zipFile, zipEntry);
                                        if (qTFpCLH8 instanceof DataModel_QTFpCLH) {
                                            qTFpCLH8 = null;
                                        }
                                        byte[] bArr = (byte[]) qTFpCLH8;
                                        if (bArr == null) {
                                            arrayList4.add(QVd7WzeM2);
                                        } else {
                                            File ul9uLJUM = ul9uLJUM(file, QVd7WzeM2, bArr);
                                            if (ul9uLJUM != null) {
                                                GQ54eJClC.Kw4VCW3(ul9uLJUM, bArr);
                                                arrayList3.add(ul9uLJUM);
                                                arrayList2.add(ul9uLJUM);
                                                if (!EffectDef_kpF3wsvz.efpUr(ul9uLJUM.getName(), QVd7WzeM2)) {
                                                    String name2 = ul9uLJUM.getName();
                                                    hashMap = hashMap2;
                                                    hashMap.put(QVd7WzeM2, name2);
                                                }
                                            }
                                        }
                                    }
                                    hashMap = hashMap2;
                                } else {
                                    hashMap = hashMap2;
                                    if (name.equals("thumbnail.jpg")) {
                                        try {
                                        } catch (Throwable th10) {
                                            qTFpCLH7 = new DataModel_QTFpCLH(th10);
                                        }
                                        if (!pCMOplmOO(zipEntry)) {
                                            throw new IllegalStateException("implausible compression");
                                        }
                                        qTFpCLH7 = ADIKda(zipFile, zipEntry);
                                        obj8 = qTFpCLH7 instanceof DataModel_QTFpCLH ? null : qTFpCLH7;
                                        hashMap4 = hashMap;
                                        list = arrayList5;
                                        Ads_i8 = UI_i9;
                                        qf31jfdi6 = qf31jfdi3;
                                        str4 = str2;
                                        size8 = i3;
                                    }
                                }
                                obj8 = obj2;
                                hashMap4 = hashMap;
                                list = arrayList5;
                                Ads_i8 = UI_i9;
                                qf31jfdi6 = qf31jfdi3;
                                str4 = str2;
                                size8 = i3;
                            }
                            obj8 = obj2;
                            hashMap = hashMap2;
                            hashMap4 = hashMap;
                            list = arrayList5;
                            Ads_i8 = UI_i9;
                            qf31jfdi6 = qf31jfdi3;
                            str4 = str2;
                            size8 = i3;
                        }
                        qf31jfdi3 = qf31jfdi6;
                        str2 = str4;
                        i3 = size8;
                        hashMap = hashMap4;
                        hashMap4 = hashMap;
                        list = arrayList5;
                        Ads_i8 = UI_i9;
                        qf31jfdi6 = qf31jfdi3;
                        str4 = str2;
                        size8 = i3;
                    }
                    qF31JfdI qf31jfdi7 = qf31jfdi6;
                    Object obj10 = obj8;
                    HashMap hashMap5 = hashMap4;
                    zipFile.close();
                    if (!arrayList4.isEmpty()) {
                        file2.getName();
                        arrayList4.toString();
                    }
                    try {
                        String str8 = (String) obj;
                        if (str8 == null) {
                            str8 = "{}";
                        }
                        qTFpCLH3 = new JSONObject(str8);
                    } catch (Throwable th11) {
                        qTFpCLH3 = new DataModel_QTFpCLH(th11);
                    }
                    if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                        qTFpCLH3 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) qTFpCLH3;
                    JSONObject optJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject("assets") : null;
                    HashSet hashSet = new HashSet();
                    try {
                        linkedHashMap = linkedHashMap2;
                        try {
                            qTFpCLH4 = EffectDef_ahYTF0COw.DeqBrqJkz(EffectDef_ahYTF0COw.wG8XtF(str6, new lAMYYDs(3)), new GLRender_wD1oe4(linkedHashMap, optJSONObject, hashSet, lt3o2s3jq, file));
                        } catch (Throwable th12) {
                            th = th12;
                            qTFpCLH4 = new DataModel_QTFpCLH(th);
                            if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                            }
                            jqailr9x4 = (jqaILr9x4) qTFpCLH4;
                            if (jqailr9x4 != null) {
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        linkedHashMap = linkedHashMap2;
                    }
                    if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                        qTFpCLH4 = null;
                    }
                    jqailr9x4 = (jqaILr9x4) qTFpCLH4;
                    if (jqailr9x4 != null) {
                        xoq7ucfN xoq7ucfn6 = new xoq7ucfN(qf31jfdi7);
                        int size9 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size9) {
                            Object obj11 = arrayList3.get(i10);
                            i10++;
                            try {
                                ((File) obj11).delete();
                            } catch (Throwable unused3) {
                            }
                        }
                        return xoq7ucfn6;
                    }
                    try {
                        DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
                        String EdgpIq = EffectDef_ahYTF0COw.EdgpIq(jqailr9x4.f6rOkeW, hashMap5);
                        Gs0LuPN gs0LuPN = new Gs0LuPN(EdgpIq);
                        if (gs0LuPN.f6rOkeW.containsKey("textPxPerUnit")) {
                            qTFpCLH5 = EdgpIq;
                        } else {
                            gs0LuPN.LjzdkTaiR("textPxPerUnit", 2.75d);
                            qTFpCLH5 = gs0LuPN.toString();
                        }
                    } catch (Throwable th14) {
                        qTFpCLH5 = new DataModel_QTFpCLH(th14);
                    }
                    boolean z2 = qTFpCLH5 instanceof DataModel_QTFpCLH;
                    Object obj12 = qTFpCLH5;
                    if (z2) {
                        obj12 = null;
                    }
                    String str9 = (String) obj12;
                    if (str9 == null) {
                        xoq7ucfN xoq7ucfn7 = new xoq7ucfN(qf31jfdi7);
                        int size10 = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size10) {
                            Object obj13 = arrayList3.get(i11);
                            i11++;
                            try {
                                ((File) obj13).delete();
                            } catch (Throwable unused4) {
                            }
                        }
                        return xoq7ucfn7;
                    }
                    try {
                        DataModel_eQlr9C eqlr9c2 = Timeline_NnFHqt.f6rOkeW;
                        qTFpCLH6 = Timeline_NnFHqt.UgSSdblux(str9, 2.75f);
                    } catch (Throwable th15) {
                        qTFpCLH6 = new DataModel_QTFpCLH(th15);
                    }
                    if (qTFpCLH6 instanceof DataModel_QTFpCLH) {
                        xoq7ucfN xoq7ucfn8 = new xoq7ucfN(qf31jfdi7);
                        int size11 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size11) {
                            Object obj14 = arrayList3.get(i12);
                            i12++;
                            try {
                                ((File) obj14).delete();
                            } catch (Throwable unused5) {
                            }
                        }
                        return xoq7ucfn8;
                    }
                    JSONObject optJSONObject2 = jSONObject2 != null ? jSONObject2.optJSONObject("project") : null;
                    String uuid2 = UUID.randomUUID().toString();
                    uuid2.getClass();
                    String optString = optJSONObject2 != null ? optJSONObject2.optString("name") : null;
                    if (optString == null) {
                        optString = str;
                    }
                    if (FrFCZD.M2b6zB(optString)) {
                        optString = "Imported project";
                    }
                    String y5Wb1RRUB = EffectDef_kpF3wsvz.y5Wb1RRUB(optString, arrayList);
                    int optInt = optJSONObject2 != null ? optJSONObject2.optInt("fps", 30) : 30;
                    String optString2 = optJSONObject2 != null ? optJSONObject2.optString("ratio") : null;
                    if (optString2 == null) {
                        optString2 = str;
                    }
                    if (FrFCZD.M2b6zB(optString2)) {
                        optString2 = "16:9";
                    }
                    String str10 = optString2;
                    String optString3 = optJSONObject2 != null ? optJSONObject2.optString("resolution") : null;
                    if (optString3 == null) {
                        optString3 = str;
                    }
                    if (FrFCZD.M2b6zB(optString3)) {
                        optString3 = "1080p";
                    }
                    x1tKun x1tkun = new x1tKun(y5Wb1RRUB, optInt, str10, optString3, uuid2, System.currentTimeMillis(), System.currentTimeMillis(), 384, 0);
                    String str11 = x1tkun.l844Z;
                    str11.getClass();
                    DataModel_eQlr9C eqlr9c3 = Timeline_NnFHqt.f6rOkeW;
                    if (!EffectDef_AzTh91e.tGbU5au(new File(file, "proj_" + str11 + "_state.json"), str9)) {
                        xoq7ucfN xoq7ucfn9 = new xoq7ucfN(qf31jfdi, "state write failed");
                        int size12 = arrayList3.size();
                        int i13 = 0;
                        while (i13 < size12) {
                            Object obj15 = arrayList3.get(i13);
                            i13++;
                            try {
                                ((File) obj15).delete();
                            } catch (Throwable unused6) {
                            }
                        }
                        return xoq7ucfn9;
                    }
                    byte[] bArr2 = (byte[]) obj10;
                    if (bArr2 != null) {
                        try {
                            ZiYF2Xle ziYF2Xle = mPlfdLu.f6rOkeW;
                            GQ54eJClC.Kw4VCW3(mPlfdLu.whjgU(file, str11), bArr2);
                        } catch (Throwable unused7) {
                        }
                    }
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str12 = (String) entry3.getKey();
                        File file4 = (File) entry3.getValue();
                        if (!hashSet.contains(str12)) {
                            file4.delete();
                        }
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    EffectDef_ahYTF0COw.Je7HgT(new Graphics_CemLrv(23, linkedHashSet), new Gs0LuPN(str9));
                    Set veVFw0SX = BVWVeKmIb.veVFw0SX(BVWVeKmIb.ChGta(linkedHashSet));
                    int size13 = arrayList2.size();
                    int i14 = 0;
                    while (i14 < size13) {
                        Object obj16 = arrayList2.get(i14);
                        i14++;
                        File file5 = (File) obj16;
                        if (!veVFw0SX.contains(file5.getName())) {
                            file5.delete();
                        }
                    }
                    try {
                        List list2 = jqailr9x4.whjgU;
                        String optString4 = jSONObject2 != null ? jSONObject2.optString("device") : null;
                        String str13 = optString4 == null ? str : optString4;
                        if (FrFCZD.M2b6zB(str13)) {
                            str13 = null;
                        }
                        xoq7ucfn = new uCJCIb1v(x1tkun, list2, str13);
                        return xoq7ucfn;
                    } catch (Throwable th16) {
                        th = th16;
                        Ads_z = true;
                        if (!Ads_z) {
                        }
                        throw th;
                    }
                }
                xoq7ucfn2 = new xoq7ucfN(qf31jfdi6, list.size() + " entries");
                zipFile.close();
                int size14 = arrayList3.size();
                int i15 = 0;
                while (i15 < size14) {
                    Object obj17 = arrayList3.get(i15);
                    i15++;
                    ((File) obj17).delete();
                }
            }
            return xoq7ucfn2;
        } catch (Throwable th17) {
            th = th17;
            qf31jfdi2 = qf31jfdi;
            th = th;
            throw th;
        }
    }

    public static String HFMOOd6dn(String str, x1tKun x1tkun, boolean Ads_z, LinkedHashMap linkedHashMap, ArrayList arrayList) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("format", 1);
        jSONObject.put("exportedAt", System.currentTimeMillis());
        jSONObject.put("app", Timeline_xc1.ADIKda);
        jSONObject.put("build", Timeline_xc1.AAWjF6fH);
        jSONObject.put("includesMedia", Ads_z);
        jSONObject.put("device", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", x1tkun.f6rOkeW);
        jSONObject2.put("fps", x1tkun.whjgU);
        jSONObject2.put("ratio", x1tkun.ezDzCv6);
        jSONObject2.put("resolution", x1tkun.ul9uLJUM);
        jSONObject2.put("createdAt", x1tkun.UgSSdblux);
        jSONObject.put("project", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jSONObject3.put((String) entry.getValue(), (String) entry.getKey());
        }
        jSONObject.put("assets", jSONObject3);
        if (!arrayList.isEmpty()) {
            jSONObject.put("skipped", new JSONArray((Collection) arrayList));
        }
        String jSONObject4 = jSONObject.toString();
        jSONObject4.getClass();
        return jSONObject4;
    }

    public static void LyrUgTu(ZipOutputStream zipOutputStream, String str, File file) {
        ZipEntry zipEntry = new ZipEntry(str);
        zipEntry.setMethod(0);
        zipEntry.setSize(file.length());
        zipEntry.setCompressedSize(file.length());
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[262144];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    crc32.update(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    zipEntry.setCrc(crc32.getValue());
                    zipOutputStream.putNextEntry(zipEntry);
                    fileInputStream = new FileInputStream(file);
                    try {
                        EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, zipOutputStream);
                        fileInputStream.close();
                        zipOutputStream.closeEntry();
                        return;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    public static String QVd7WzeM(String str) {
        String vnhhF08tq = T2AXuk0.vnhhF08tq(str, '\\', '/');
        String qKXwb9 = FrFCZD.qKXwb9(vnhhF08tq, '/', vnhhF08tq);
        return (qKXwb9.equals(".") || qKXwb9.equals("..")) ? "" : qKXwb9;
    }

    public static boolean ezDzCv6(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        long j2 = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ZipEntry zipEntry = (ZipEntry) obj;
            if (!zipEntry.isDirectory()) {
                String name = zipEntry.getName();
                name.getClass();
                if (name.startsWith("media/") || name.startsWith("fonts/") || name.equals("thumbnail.jpg") || name.equals("project.json")) {
                    long size2 = zipEntry.getSize();
                    if (size2 < 0) {
                        size2 = 0;
                    }
                    j2 += size2;
                    if (j2 < 0 || j2 > j) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static dLG4I f6rOkeW(File file) {
        Object qTFpCLH;
        try {
            qTFpCLH = file.getCanonicalFile();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        File file2 = (File) qTFpCLH;
        return file2 == null ? new lAMYYDs(4) : new PoseTrack_XWtVkYo(1, file2);
    }

    public static File l844Z(File file, String str) {
        String str2;
        String str3;
        String NrZbcH = FrFCZD.NrZbcH(str, '.', str);
        String qKXwb9 = FrFCZD.qKXwb9(str, '.', "");
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            if (i == 0) {
                str2 = String.valueOf(currentTimeMillis);
            } else {
                str2 = currentTimeMillis + "_" + i;
            }
            if (qKXwb9.length() == 0) {
                str3 = v9PYFr2V.ETXmI(NrZbcH, "_", str2);
            } else {
                str3 = NrZbcH + "_" + str2 + "." + qKXwb9;
            }
            File file2 = new File(file, str3);
            if (!file2.exists()) {
                return file2;
            }
            i++;
        }
    }

    public static boolean pCMOplmOO(ZipEntry zipEntry) {
        long size = zipEntry.getSize();
        if (size < 0) {
            size = 0;
        }
        return size <= 65536 || size / 100 <= zipEntry.getCompressedSize();
    }

    public static File ul9uLJUM(File file, String str, byte[] bArr) {
        File file2 = new File(file, "fonts");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, str);
        if (!file3.exists()) {
            return file3;
        }
        if (file3.length() == bArr.length && Arrays.equals(GQ54eJClC.hnbcH(file3), bArr)) {
            return null;
        }
        String NrZbcH = FrFCZD.NrZbcH(str, '.', str);
        String qKXwb9 = FrFCZD.qKXwb9(str, '.', "ttf");
        return new File(file2, NrZbcH + "_" + System.currentTimeMillis() + "." + qKXwb9);
    }

    public static void whjgU(InputStream inputStream, File file, long j) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[262144];
            long j2 = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    fileOutputStream.close();
                    return;
                }
                j2 += read;
                if (j2 > j) {
                    throw new IllegalStateException("entry longer than it declares");
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } finally {
        }
    }

    public static void yzolvGg(ZipOutputStream zipOutputStream, String str, File file) {
        zipOutputStream.putNextEntry(new ZipEntry(str));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, zipOutputStream);
            fileInputStream.close();
            zipOutputStream.closeEntry();
        } finally {
        }
    }

    public final ModelVideoImportPipeline UgSSdblux(Context context, InputStream inputStream, ArrayList arrayList) {
        ModelVideoImportPipeline qJYaQJypl;
        BufferedOutputStream bufferedOutputStream;
        context.getClass();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        File file = new File(filesDir, ".import_" + UUID.randomUUID() + ".kf");
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), 8192);
            } catch (Exception e) {
                qF31JfdI qf31jfdi = qF31JfdI.ETXmI;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                xoq7ucfN xoq7ucfn = new xoq7ucfN(qf31jfdi, message);
                file.delete();
                qJYaQJypl = xoq7ucfn;
            }
            try {
                EffectDef_wMIEmhTEE.IlzY9q(inputStream, bufferedOutputStream);
                bufferedOutputStream.close();
                qJYaQJypl = ETXmI(this, filesDir, file, arrayList);
                if (qJYaQJypl instanceof uCJCIb1v) {
                    EffectDef_VVuLd.l844Z(context, ((uCJCIb1v) qJYaQJypl).rGxYDgGQl);
                }
                return qJYaQJypl;
            } finally {
            }
        } finally {
            file.delete();
        }
    }
}
