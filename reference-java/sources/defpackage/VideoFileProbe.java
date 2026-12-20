package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import java.Ads_io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class VideoFileProbe {
    public static final ConcurrentHashMap ADIKda;
    public static final AtomicInteger HFMOOd6dn;
    public static final WOEy44YKY UgSSdblux;
    public static volatile File f6rOkeW;
    public static final bW8tfPp l844Z;
    public static final AtomicBoolean pCMOplmOO;
    public static final ConcurrentHashMap whjgU = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView ezDzCv6 = ConcurrentHashMap.newKeySet();
    public static final ExecutorService ul9uLJUM = Executors.newSingleThreadExecutor(new sQ0XsBTfx(8));

    static {
        bW8tfPp l844Z2 = GLRender_Nah0nt.l844Z(null);
        l844Z = l844Z2;
        UgSSdblux = new WOEy44YKY(l844Z2);
        HFMOOd6dn = new AtomicInteger(0);
        pCMOplmOO = new AtomicBoolean(false);
        ADIKda = new ConcurrentHashMap();
    }

    public static void HFMOOd6dn(File file) {
        Collection values = whjgU.values();
        values.getClass();
        HashSet i7GiwZz = BVWVeKmIb.i7GiwZz(values);
        File[] listFiles = file.listFiles(new VfysDNL(1));
        if (listFiles == null) {
            return;
        }
        long j = 0;
        for (File file2 : listFiles) {
            j += file2.length();
        }
        if (j <= 2147483648L) {
            return;
        }
        for (File file3 : vgE25n5N.vw9q9qHLp(listFiles, new H6eEapd(9))) {
            if (j <= 2147483648L) {
                return;
            }
            if (!i7GiwZz.contains(file3.getPath())) {
                j -= file3.length();
                file3.delete();
            }
        }
    }

    public static void UgSSdblux(int i, String str) {
        str.getClass();
        if (f6rOkeW == null || FrFCZD.M2b6zB(str)) {
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = ezDzCv6;
        if (keySetView.contains(str)) {
            return;
        }
        if (HFMOOd6dn.get() > 0) {
            ADIKda.put(str, Integer.valueOf(i));
        } else if (keySetView.add(str)) {
            ul9uLJUM.execute(new QBrEF(str, i, 1));
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static int ezDzCv6(java.lang.String r46, defpackage.MediaCodec_bUEUb2 r47, int r48, int r49, java.Ads_io.File r50) {
        /*
            Method dump skipped, instructions count: 1368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.VideoFileProbe.ezDzCv6(java.lang.String, MediaCodec_bUEUb2, int, int, java.Ads_io.File):int");
    }

    public static void f6rOkeW(int i, String str) {
        Integer num;
        ezDzCv6.remove(str);
        Integer valueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = ADIKda;
        concurrentHashMap.put(str, valueOf);
        if (HFMOOd6dn.get() != 0 || (num = (Integer) concurrentHashMap.remove(str)) == null) {
            return;
        }
        UgSSdblux(num.intValue(), str);
    }

    public static void l844Z(int i, boolean Ads_z) {
        YXHoPRu yXHoPRu = new YXHoPRu(i, Ads_z);
        bW8tfPp bw8tfpp = l844Z;
        if (EffectDef_kpF3wsvz.efpUr(bw8tfpp.getValue(), yXHoPRu)) {
            return;
        }
        bw8tfpp.AAWjF6fH(null, yXHoPRu);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:17|18|(3:19|20|(2:22|(1:284)(2:27|28))(2:286|287))|29|(4:31|(3:277|278|279)(17:33|(1:35)(2:250|(3:252|(2:253|(6:255|(1:257)(1:273)|258|(1:260)|261|(1:264)(1:263))(2:274|275))|(2:268|269)(2:266|267))(1:276))|36|37|38|39|(1:41)|42|(3:44|(1:46)(1:49)|(1:48))|50|(1:52)(5:237|238|239|(1:241)|242)|53|(3:55|(1:229)(1:59)|(4:61|62|63|(2:65|(10:67|(1:69)(1:223)|70|(2:72|(2:74|(1:76)(1:204))(9:205|(1:207)(1:221)|208|(1:210)(1:220)|211|(1:213)|214|215|(1:217)(2:218|219)))(1:222)|77|78|79|80|81|(1:201)(2:83|(1:199)(1:(10:93|(5:191|(1:193)|194|(1:196)|197)(5:96|(1:98)|99|(1:101)|102)|103|104|105|106|(1:108)|109|(1:113)(2:150|(1:152)(8:153|154|(1:(3:156|(3:158|(2:160|(2:163|164)(1:162))|180)(1:182)|181)(2:183|184))|165|166|(1:168)|169|(1:171)(2:172|(1:174)(2:175|(1:177)(1:178)))))|(1:146)(4:115|116|117|(4:136|137|138|139)(4:119|120|121|(2:123|(2:125|126)(1:127))(4:128|129|130|132))))(1:198)))))))|(3:231|(1:233)(1:235)|234)(1:236)|62|63|(0))|270|(0)(0))(1:282)|224|225|226|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020a A[Catch: all -> 0x00e2, TryCatch #2 {all -> 0x00e2, blocks: (B:18:0x00aa, B:19:0x00ba, B:22:0x00c4, B:25:0x00d9, B:29:0x00e6, B:31:0x00ea, B:33:0x0105, B:35:0x010b, B:39:0x0187, B:42:0x018d, B:44:0x0191, B:48:0x019d, B:50:0x01a1, B:52:0x01a9, B:55:0x01d1, B:61:0x01e1, B:63:0x0202, B:65:0x020a, B:67:0x0216, B:69:0x0222, B:70:0x0228, B:72:0x0230, B:78:0x029d, B:205:0x0247, B:208:0x0253, B:211:0x025c, B:213:0x0267, B:215:0x027b, B:217:0x0280, B:218:0x028e, B:219:0x0295, B:221:0x024b, B:231:0x01ea, B:234:0x01f8, B:239:0x01c3, B:242:0x01c9, B:245:0x01bd, B:249:0x0181, B:250:0x011b, B:252:0x0124, B:253:0x012f, B:255:0x0137, B:257:0x013f, B:258:0x014b, B:261:0x0153, B:266:0x0165, B:238:0x01b3, B:37:0x0171), top: B:17:0x00aa, inners: #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bc  */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ul9uLJUM(int i, String str) {
        File file;
        Object obj;
        boolean Ads_z;
        long j;
        MediaCodec_bUEUb2 bueub2;
        File parentFile;
        DataModel_yluye yluyeVar;
        Object qTFpCLH;
        Object qTFpCLH2;
        String str2;
        boolean z2;
        long j2;
        int i2;
        long j3;
        long[] jArr;
        Object qTFpCLH3;
        Object qTFpCLH4;
        Float f;
        float j8bBm6Bc;
        Integer j8bBm6Bc2;
        int i3;
        int i4;
        long j4;
        File file2 = f6rOkeW;
        int i5 = 6;
        if (file2 != null) {
            File file3 = new File(str);
            if (file3.isFile()) {
                String str3 = str + "|" + file3.length() + "|" + file3.lastModified() + "|" + i;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bytes = str3.getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                byte[] digest = messageDigest.digest(bytes);
                digest.getClass();
                file = new File(file2, vgE25n5N.qKXwb9(digest, "", new PoseTrack_rr7SV(i5), 30).concat(".mp4"));
                if (file != null) {
                    return;
                }
                FrFCZD.qKXwb9(str, '/', str);
                if (file.isFile() && file.length() > 0) {
                    file.setLastModified(System.currentTimeMillis());
                    whjgU.put(str, file.getPath());
                    return;
                }
                if (HFMOOd6dn.get() > 0) {
                    f6rOkeW(i, str);
                    return;
                }
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(str);
                    Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount()).iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.QVd7WzeM) {
                            obj = null;
                            break;
                        }
                        obj = vga4y9fVar.next();
                        String string = mediaExtractor.getTrackFormat(((Number) obj).intValue()).getString("mime");
                        if (string != null && string.startsWith("video/")) {
                            break;
                        }
                    }
                    Integer num = (Integer) obj;
                    if (num != null) {
                        int intValue = num.intValue();
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(intValue);
                        trackFormat.getClass();
                        String string2 = trackFormat.getString("mime");
                        if (string2 == null) {
                            try {
                                mediaExtractor.release();
                            } catch (Throwable unused) {
                            }
                            Ads_z = true;
                        } else {
                            DF1fcU l844Z2 = JdticLK5.l844Z(str);
                            if (l844Z2 != null) {
                                long[] jArr2 = l844Z2.whjgU;
                                j2 = 0;
                                i2 = l844Z2.f6rOkeW;
                                j3 = l844Z2.ezDzCv6;
                                Ads_z = true;
                                jArr = jArr2;
                            } else {
                                j2 = 0;
                                boolean z3 = true;
                                if (MediaCodec_DL0F56nYJ.f6rOkeW(string2)) {
                                    mediaExtractor.selectTrack(intValue);
                                    ArrayList arrayList = new ArrayList();
                                    i2 = 0;
                                    j3 = 0;
                                    while (true) {
                                        long sampleTime = mediaExtractor.getSampleTime();
                                        if (sampleTime < 0) {
                                            Ads_z = z3;
                                            break;
                                        }
                                        if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                                            Ads_z = z3;
                                            arrayList.add(Long.valueOf(sampleTime));
                                        } else {
                                            Ads_z = z3;
                                        }
                                        i2++;
                                        if (sampleTime > j3) {
                                            j3 = sampleTime;
                                        }
                                        if (!mediaExtractor.advance()) {
                                            break;
                                        } else {
                                            z3 = Ads_z;
                                        }
                                    }
                                    if (i2 == 0) {
                                        try {
                                            mediaExtractor.release();
                                        } catch (Throwable unused2) {
                                        }
                                    } else {
                                        jArr = BVWVeKmIb.eV98xC0(arrayList);
                                    }
                                } else {
                                    Ads_z = true;
                                    i2 = 0;
                                    j3 = 0;
                                    jArr = null;
                                }
                            }
                            try {
                                qTFpCLH3 = Long.valueOf(trackFormat.getLong("durationUs"));
                                j = 1;
                            } catch (Throwable th) {
                                j = 1;
                                qTFpCLH3 = new DataModel_QTFpCLH(th);
                            }
                            if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                                qTFpCLH3 = null;
                            }
                            Long l = (Long) qTFpCLH3;
                            if (l != null) {
                                if (l.longValue() <= j2) {
                                    l = null;
                                }
                                if (l != null) {
                                    j3 = l.longValue();
                                }
                            }
                            long j5 = j3;
                            if (Timeline_lEaEuxc.j8bBm6Bc(trackFormat, "frame-rate") != null) {
                                f = Float.valueOf(r0.intValue());
                            } else {
                                try {
                                    qTFpCLH4 = Float.valueOf(trackFormat.getFloat("frame-rate"));
                                } catch (Throwable th2) {
                                    qTFpCLH4 = new DataModel_QTFpCLH(th2);
                                }
                                if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
                                    qTFpCLH4 = null;
                                }
                                f = (Float) qTFpCLH4;
                            }
                            if (f != null) {
                                float floatValue = f.floatValue();
                                if (1.0f > floatValue || floatValue > 240.0f) {
                                    f = null;
                                }
                                if (f != null) {
                                    j8bBm6Bc = f.floatValue();
                                    float f2 = j8bBm6Bc;
                                    j8bBm6Bc2 = Timeline_lEaEuxc.j8bBm6Bc(trackFormat, "width");
                                    if (j8bBm6Bc2 != null) {
                                        int intValue2 = j8bBm6Bc2.intValue();
                                        Integer j8bBm6Bc3 = Timeline_lEaEuxc.j8bBm6Bc(trackFormat, "height");
                                        if (j8bBm6Bc3 != null) {
                                            int intValue3 = j8bBm6Bc3.intValue();
                                            Integer j8bBm6Bc4 = Timeline_lEaEuxc.j8bBm6Bc(trackFormat, "rotation-degrees");
                                            int intValue4 = (((j8bBm6Bc4 != null ? j8bBm6Bc4.intValue() : 0) % 360) + 360) % 360;
                                            if (jArr == null) {
                                                i3 = intValue3;
                                                i4 = intValue;
                                                j4 = -1;
                                            } else if (jArr.length != 0) {
                                                if (jArr.length != 0) {
                                                    jArr = Arrays.copyOf(jArr, jArr.length);
                                                    vgE25n5N.ZcicS(jArr);
                                                }
                                                long j6 = jArr[0];
                                                if (j6 >= j2) {
                                                    j2 = j6;
                                                }
                                                int length = jArr.length;
                                                i3 = intValue3;
                                                long j7 = j2;
                                                for (?? r14 = Ads_z; r14 < length; r14++) {
                                                    j7 = Math.max(j7, jArr[r14] - jArr[r14 - 1]);
                                                    intValue = intValue;
                                                }
                                                i4 = intValue;
                                                if (jArr.length == 0) {
                                                    throw new NoSuchElementException("Array Net_is empty.");
                                                }
                                                j4 = Math.max(j7, j5 - jArr[jArr.length - 1]);
                                            } else if (j5 < j2) {
                                                i3 = intValue3;
                                                j4 = j2;
                                                i4 = intValue;
                                            } else {
                                                i3 = intValue3;
                                                i4 = intValue;
                                                j4 = j5;
                                            }
                                            MediaCodec_bUEUb2 bueub22 = new MediaCodec_bUEUb2(string2, intValue2, i3, f2, j5, intValue4, trackFormat, i4, j4);
                                            try {
                                                mediaExtractor.release();
                                            } catch (Throwable unused3) {
                                            }
                                            bueub2 = bueub22;
                                            if (bueub2 == null) {
                                                return;
                                            }
                                            List list = MediaCodec_DL0F56nYJ.f6rOkeW;
                                            boolean f6rOkeW2 = MediaCodec_DL0F56nYJ.f6rOkeW(bueub2.f6rOkeW);
                                            long j8 = bueub2.ADIKda;
                                            long j9 = bueub2.l844Z;
                                            if (j > j9 || j9 >= 300000001) {
                                                return;
                                            }
                                            if ((f6rOkeW2 && j8 <= 2000000) || (parentFile = file.getParentFile()) == null) {
                                                return;
                                            }
                                            int i6 = bueub2.whjgU;
                                            int i7 = bueub2.ezDzCv6;
                                            int max = Math.max(i6, i7);
                                            if (i <= 0 || max <= i) {
                                                int Ads_i8 = i6 & (-2);
                                                if (Ads_i8 < 2) {
                                                    Ads_i8 = 2;
                                                }
                                                int UI_i9 = i7 & (-2);
                                                yluyeVar = new DataModel_yluye(Integer.valueOf(Ads_i8), Integer.valueOf(UI_i9 >= 2 ? UI_i9 : 2));
                                            } else {
                                                double d = i / max;
                                                int round = ((int) Math.round(i6 * d)) & (-2);
                                                if (round < 2) {
                                                    round = 2;
                                                }
                                                Integer valueOf = Integer.valueOf(round);
                                                int round2 = ((int) Math.round(i7 * d)) & (-2);
                                                yluyeVar = new DataModel_yluye(valueOf, Integer.valueOf(round2 >= 2 ? round2 : 2));
                                            }
                                            int intValue5 = ((Number) yluyeVar.ADIKda).intValue();
                                            int intValue6 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                            String str4 = bueub2.f6rOkeW;
                                            try {
                                                qTFpCLH = Integer.valueOf(bueub2.HFMOOd6dn.getInteger("color-transfer"));
                                            } catch (Throwable th3) {
                                                qTFpCLH = new DataModel_QTFpCLH(th3);
                                            }
                                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                qTFpCLH = null;
                                            }
                                            Integer num2 = (Integer) qTFpCLH;
                                            if ((num2 != null && num2.intValue() == 6) || (num2 != null && num2.intValue() == 7)) {
                                                str2 = "HDR source";
                                            } else {
                                                int i10 = bueub2.UgSSdblux;
                                                if (i10 % 90 != 0) {
                                                    str2 = lwH0w.pCMOplmOO(i10, "rotation ");
                                                } else {
                                                    try {
                                                        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                                                        codecInfos.getClass();
                                                        int length2 = codecInfos.length;
                                                        int i11 = 0;
                                                        loop1: while (true) {
                                                            if (i11 >= length2) {
                                                                z2 = false;
                                                                break;
                                                            }
                                                            MediaCodecInfo mediaCodecInfo = codecInfos[i11];
                                                            if (!mediaCodecInfo.isEncoder()) {
                                                                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                                                supportedTypes.getClass();
                                                                int length3 = supportedTypes.length;
                                                                int i12 = 0;
                                                                while (i12 < length3) {
                                                                    if (T2AXuk0.HyZdy(supportedTypes[i12], str4, Ads_z)) {
                                                                        z2 = true;
                                                                        break loop1;
                                                                    } else {
                                                                        i12++;
                                                                        Ads_z = true;
                                                                    }
                                                                }
                                                            }
                                                            i11++;
                                                            Ads_z = true;
                                                        }
                                                        qTFpCLH2 = Boolean.valueOf(z2);
                                                    } catch (Throwable th4) {
                                                        qTFpCLH2 = new DataModel_QTFpCLH(th4);
                                                    }
                                                    Object obj2 = Boolean.FALSE;
                                                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                                        qTFpCLH2 = obj2;
                                                    }
                                                    if (((Boolean) qTFpCLH2).booleanValue()) {
                                                        if (Timeline_lEaEuxc.rGxYDgGQl(bueub2, intValue5, intValue6) == null) {
                                                            str2 = lwH0w.AAWjF6fH("Ads_no hardware encoder for ", intValue5, "x", intValue6);
                                                        } else {
                                                            long j10 = (r0.ezDzCv6 * bueub2.l844Z) / 8000000;
                                                            parentFile.mkdirs();
                                                            str2 = parentFile.getUsableSpace() < (j10 * 2) + 209715200 ? "not enough free space" : null;
                                                        }
                                                    } else {
                                                        str2 = "Ads_no decoder for ".concat(str4);
                                                    }
                                                }
                                            }
                                            if (str2 != null) {
                                                return;
                                            }
                                            String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(bueub2.ul9uLJUM)}, 1));
                                            SystemClock.uptimeMillis();
                                            AtomicBoolean atomicBoolean = pCMOplmOO;
                                            atomicBoolean.set(true);
                                            try {
                                                AtomicInteger atomicInteger = HFMOOd6dn;
                                                if (atomicInteger.get() > 0) {
                                                    try {
                                                        f6rOkeW(i, str);
                                                        atomicBoolean.set(false);
                                                        l844Z.ADIKda(null);
                                                        return;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        pCMOplmOO.set(false);
                                                        l844Z.ADIKda(null);
                                                        throw th;
                                                    }
                                                }
                                                Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
                                                l844Z(0, Graphics_gYBOG.ul9uLJUM);
                                                int ezDzCv62 = ezDzCv6(str, bueub2, intValue5, intValue6, file);
                                                atomicBoolean.set(false);
                                                l844Z.ADIKda(null);
                                                if (ezDzCv62 <= 0) {
                                                    if (atomicInteger.get() > 0) {
                                                        f6rOkeW(i, str);
                                                        return;
                                                    }
                                                    return;
                                                } else {
                                                    file.length();
                                                    SystemClock.uptimeMillis();
                                                    try {
                                                        HFMOOd6dn(parentFile);
                                                        return;
                                                    } catch (Throwable unused4) {
                                                        return;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        }
                                    }
                                }
                            }
                            j8bBm6Bc = i2 > 0 ? EffectDef_p54LN8d.j8bBm6Bc((i2 * 1000000.0f) / (j5 < j ? j : j5), 1.0f, 240.0f) : 30.0f;
                            float f22 = j8bBm6Bc;
                            j8bBm6Bc2 = Timeline_lEaEuxc.j8bBm6Bc(trackFormat, "width");
                            if (j8bBm6Bc2 != null) {
                            }
                        }
                        bueub2 = null;
                        j = 1;
                        if (bueub2 == null) {
                        }
                    } else {
                        Ads_z = true;
                        j = 1;
                    }
                    mediaExtractor.release();
                    bueub2 = null;
                    if (bueub2 == null) {
                    }
                } finally {
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused5) {
                    }
                }
            }
        }
        file = null;
        if (file != null) {
        }
    }

    public static GQLkfXa whjgU() {
        HFMOOd6dn.incrementAndGet();
        long uptimeMillis = SystemClock.uptimeMillis() + 2000;
        while (pCMOplmOO.get() && SystemClock.uptimeMillis() < uptimeMillis) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return new GQLkfXa();
    }
}
