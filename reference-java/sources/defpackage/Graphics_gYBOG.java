package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class Graphics_gYBOG {
    public static volatile File AAWjF6fH;
    public static volatile boolean ul9uLJUM;
    public static final Graphics_gYBOG f6rOkeW = new Graphics_gYBOG();
    public static final ZiYF2Xle whjgU = new ZiYF2Xle(0.75f, 16, 3, true);
    public static final long ezDzCv6 = EffectDef_p54LN8d.BeCsUfuE(Runtime.getRuntime().maxMemory() / 12, 16777216, 67108864);
    public static final ConcurrentHashMap.KeySetView l844Z = ConcurrentHashMap.newKeySet();
    public static final ConcurrentHashMap UgSSdblux = new ConcurrentHashMap();
    public static final ExecutorService HFMOOd6dn = Executors.newSingleThreadExecutor(new sQ0XsBTfx(11));
    public static final ExecutorService pCMOplmOO = Executors.newSingleThreadExecutor(new sQ0XsBTfx(12));
    public static final xTCUf4aI ADIKda = new xTCUf4aI(new dkKfU6DeM(3));

    public static void UgSSdblux(File file) {
        File[] listFiles = file.listFiles(new VfysDNL(5));
        if (listFiles == null) {
            return;
        }
        long j = 0;
        for (File file2 : listFiles) {
            j += file2.length();
        }
        if (j <= 33554432) {
            return;
        }
        for (File file3 : vgE25n5N.vw9q9qHLp(listFiles, new sYPHYbc(29))) {
            if (j <= 33554432) {
                return;
            }
            j -= file3.length();
            file3.delete();
        }
    }

    public static void ezDzCv6(String str, Graphics_TPxUs2i tPxUs2i) {
        List list;
        if (tPxUs2i != null) {
            ZiYF2Xle ziYF2Xle = whjgU;
            synchronized (ziYF2Xle) {
                ziYF2Xle.put(str, tPxUs2i);
            }
        }
        List list2 = (List) UgSSdblux.remove(str);
        if (list2 != null) {
            synchronized (list2) {
                list = BVWVeKmIb.ChGta(list2);
            }
        } else {
            list = null;
        }
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        l844Z.remove(str);
        if (tPxUs2i == null || list.isEmpty()) {
            return;
        }
        ((Handler) ADIKda.getValue()).post(new Graphics_gSRIzyH7(list, 27, tPxUs2i));
    }

    public static void l844Z(String str, Graphics_TPxUs2i tPxUs2i) {
        File whjgU2 = whjgU(str);
        if (whjgU2 == null) {
            return;
        }
        File parentFile = whjgU2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(v9PYFr2V.AAWjF6fH(whjgU2.getPath(), ".tmp"));
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
        try {
            dataOutputStream.writeInt(1262900052);
            dataOutputStream.writeInt(1);
            long j = tPxUs2i.whjgU;
            ArrayList arrayList = tPxUs2i.f6rOkeW;
            dataOutputStream.writeLong(j);
            dataOutputStream.writeFloat(tPxUs2i.ezDzCv6);
            dataOutputStream.writeInt(arrayList.size());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                byteArrayOutputStream.reset();
                ((Bitmap) obj).compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                dataOutputStream.writeInt(byteArrayOutputStream.size());
                byteArrayOutputStream.writeTo(dataOutputStream);
            }
            dataOutputStream.close();
            if (!file.renameTo(whjgU2)) {
                file.delete();
            }
            File parentFile2 = whjgU2.getParentFile();
            if (parentFile2 != null) {
                try {
                    UgSSdblux(parentFile2);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(dataOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Graphics_TPxUs2i ul9uLJUM(String str) {
        Object qTFpCLH;
        Graphics_TPxUs2i tPxUs2i;
        DataInputStream dataInputStream;
        File whjgU2 = whjgU(str);
        if (whjgU2 != null) {
            if (!whjgU2.isFile()) {
                whjgU2 = null;
            }
            if (whjgU2 != null) {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(whjgU2)));
                    try {
                    } finally {
                    }
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (dataInputStream.readInt() == 1262900052 && dataInputStream.readInt() == 1) {
                    long readLong = dataInputStream.readLong();
                    float readFloat = dataInputStream.readFloat();
                    int readInt = dataInputStream.readInt();
                    if (readLong > 0 && 1 <= readInt && readInt < 121 && readFloat > TimelineKeyframeEngine.ezDzCv6) {
                        ArrayList arrayList = new ArrayList(readInt);
                        for (int i = 0; i < readInt; i++) {
                            int readInt2 = dataInputStream.readInt();
                            if (1 <= readInt2 && readInt2 < 262145) {
                                byte[] bArr = new byte[readInt2];
                                dataInputStream.readFully(bArr);
                                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, readInt2);
                                if (decodeByteArray != null) {
                                    arrayList.add(decodeByteArray);
                                }
                            }
                        }
                        qTFpCLH = new Graphics_TPxUs2i(arrayList, readLong, readFloat);
                        dataInputStream.close();
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = null;
                        }
                        tPxUs2i = (Graphics_TPxUs2i) qTFpCLH;
                        if (tPxUs2i != null) {
                            whjgU2.delete();
                            return null;
                        }
                        whjgU2.setLastModified(System.currentTimeMillis());
                        return tPxUs2i;
                    }
                }
                qTFpCLH = null;
                dataInputStream.close();
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
                tPxUs2i = (Graphics_TPxUs2i) qTFpCLH;
                if (tPxUs2i != null) {
                }
            }
        }
        return null;
    }

    public static File whjgU(String str) {
        File file = AAWjF6fH;
        if (file == null) {
            return null;
        }
        File file2 = new File(str);
        if (!file2.isFile()) {
            return null;
        }
        String str2 = str + "|" + file2.length() + "|" + file2.lastModified();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = str2.getBytes(ePEtAg9.f6rOkeW);
        bytes.getClass();
        byte[] digest = messageDigest.digest(bytes);
        digest.getClass();
        return new File(file, vgE25n5N.qKXwb9(digest, "", new JXCpp(11), 30).concat(".fs"));
    }

    /* JADX WARN: Finally extract failed */
    public final Graphics_TPxUs2i f6rOkeW(String str) {
        Object qTFpCLH;
        Bitmap bitmap;
        Object obj;
        Integer wDcZsq;
        Long rDKpR1;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
            long longValue = (extractMetadata == null || (rDKpR1 = IfHYK.rDKpR1(10, extractMetadata)) == null) ? 0L : rDKpR1.longValue();
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
            int intValue = (extractMetadata2 == null || (wDcZsq = IfHYK.wDcZsq(10, extractMetadata2)) == null) ? 0 : wDcZsq.intValue();
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable unused) {
            }
            if (longValue <= 0) {
                return null;
            }
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (longValue / 250), 10, 120);
            List list = MediaCodec_DL0F56nYJ.f6rOkeW;
            String str2 = "";
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount());
                ArrayList arrayList = new ArrayList();
                Iterator it = rinpGNjq6.iterator();
                while (((vga4y9f) it).QVd7WzeM) {
                    String string = mediaExtractor.getTrackFormat(((vga4y9f) it).nextInt()).getString("mime");
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                    if (T2AXuk0.w1oFEcp8((String) obj, "video/")) {
                        break;
                    }
                }
                String str3 = (String) obj;
                if (str3 != null) {
                    str2 = str3;
                }
            } catch (Exception unused2) {
            } catch (Throwable th) {
                try {
                    mediaExtractor.release();
                    throw th;
                } catch (Throwable unused3) {
                    throw th;
                }
            }
            try {
                mediaExtractor.release();
            } catch (Throwable unused4) {
            }
            if (MediaCodec_DL0F56nYJ.f6rOkeW(str2)) {
                try {
                    qTFpCLH = new Graphics_mjEeK(str, intValue, new dkKfU6DeM(2)).ezDzCv6(Nz1TwXGk, longValue);
                } catch (Throwable th2) {
                    qTFpCLH = new DataModel_QTFpCLH(th2);
                }
                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                    FrFCZD.qKXwb9(str, '/', str);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                AMJkj aMJkj = (AMJkj) qTFpCLH;
                if (aMJkj != null) {
                    return new Graphics_TPxUs2i(aMJkj.f6rOkeW, longValue, aMJkj.whjgU);
                }
            }
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever2.setDataSource(str);
                    ArrayList arrayList2 = new ArrayList(Nz1TwXGk);
                    int i2 = Nz1TwXGk - 1;
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    for (int i3 = 0; i3 < Nz1TwXGk; i3++) {
                        while (ul9uLJUM) {
                            Thread.sleep(100L);
                        }
                        long j = ((1000 * longValue) * i3) / i2;
                        try {
                            bitmap = mediaMetadataRetriever2.getScaledFrameAtTime(j, 2, 192, 48);
                            if (bitmap == null) {
                                bitmap = mediaMetadataRetriever2.getFrameAtTime(j, 2);
                            }
                        } catch (Exception unused5) {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            arrayList2.add(bitmap);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Graphics_TPxUs2i tPxUs2i = new Graphics_TPxUs2i(arrayList2, longValue, ((Bitmap) BVWVeKmIb.K54fJgGL(arrayList2)).getHeight() > 0 ? r13.getWidth() / r13.getHeight() : 1.78f);
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Exception unused6) {
                        }
                        return tPxUs2i;
                    }
                } catch (Exception unused7) {
                }
                try {
                    mediaMetadataRetriever2.release();
                    return null;
                } catch (Exception unused8) {
                    return null;
                }
            } catch (Throwable th3) {
                try {
                    mediaMetadataRetriever2.release();
                    throw th3;
                } catch (Exception unused9) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                mediaMetadataRetriever.release();
                throw th4;
            } catch (Throwable unused10) {
                throw th4;
            }
        }
    }
}
