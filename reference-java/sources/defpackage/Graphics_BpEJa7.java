package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.File;
import java.Ads_io.FileFilter;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.Ads_io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public abstract class Graphics_BpEJa7 {
    public static final AtomicLong f6rOkeW = new AtomicLong(0);
    public static final Set whjgU = MediaCodec_L8WylxF6.v1apS("image/vnd.adobe.photoshop", "application/x-photoshop", "application/photoshop", "application/psd", "image/psd", "image/x-photoshop");

    public static Long UgSSdblux(String str) {
        MediaFormat mediaFormat;
        MediaExtractor mediaExtractor = new MediaExtractor();
        Long l = null;
        try {
            mediaExtractor.setDataSource(str);
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount());
            rinpGNjq6.getClass();
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                if (!it.hasNext()) {
                    mediaFormat = null;
                    break;
                }
                mediaFormat = mediaExtractor.getTrackFormat(((Integer) it.next()).intValue());
                String string = mediaFormat.getString("mime");
                if (string != null && string.startsWith("video/")) {
                    break;
                }
            }
            if (mediaFormat != null) {
                if (!mediaFormat.containsKey("durationUs")) {
                    mediaFormat = null;
                }
                if (mediaFormat != null) {
                    long j = mediaFormat.getLong("durationUs") / 1000;
                    Long valueOf = Long.valueOf(j);
                    if (j > 0) {
                        l = valueOf;
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            try {
                mediaExtractor.release();
            } catch (Exception unused2) {
            }
            throw th;
        }
        try {
            mediaExtractor.release();
        } catch (Exception unused3) {
        }
        return l;
    }

    public static DZDmmINF ezDzCv6(Context context, Uri uri, int i, int i2) {
        String l844Z = l844Z(context, uri);
        if (l844Z == null) {
            l844Z = "PSD";
        }
        String str = l844Z;
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(filesDir, new GLRender_PvFTkx0(16));
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                return new PkHtwnD3I(null);
            }
            BufferedInputStream bufferedInputStream = openInputStream instanceof BufferedInputStream ? (BufferedInputStream) openInputStream : new BufferedInputStream(openInputStream, Parser.ARGC_LIMIT);
            try {
                UI_uv0 uv0Var = new UI_uv0(10, bufferedInputStream);
                qvLrDS qvlrds = new qvLrDS(10);
                ArrayList arrayList = new ArrayList();
                try {
                    TlaClQvXQ tlaClQvXQ = new TlaClQvXQ(EffectDef_merbN6e.NypfFTf(uv0Var, str, i, i2, rzxh6a5, qvlrds, arrayList));
                    bufferedInputStream.close();
                    return tlaClQvXQ;
                } catch (Throwable th) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        try {
                            str2.getClass();
                            new File(str2).delete();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    EffectDef_ts0.DeqBrqJkz(bufferedInputStream, th2);
                    throw th3;
                }
            }
        } catch (OutOfMemoryError unused2) {
            return new PkHtwnD3I(XD4qzL8.LyrUgTu);
        } catch (keeKZkM e) {
            e.getMessage();
            XD4qzL8 xD4qzL8 = e.ADIKda;
            Objects.toString(xD4qzL8);
            return new PkHtwnD3I(xD4qzL8);
        } catch (Exception unused3) {
            return new PkHtwnD3I(null);
        }
    }

    public static void f6rOkeW(Context context, Uri uri, File file) {
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                EffectDef_wMIEmhTEE.IlzY9q(openInputStream, fileOutputStream);
                fileOutputStream.close();
                openInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    public static String l844Z(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        try {
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("_display_name");
                    String string = (columnIndex < 0 || !query.moveToFirst()) ? null : query.getString(columnIndex);
                    query.close();
                    if (string != null) {
                        return string;
                    }
                } finally {
                }
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                return FrFCZD.qKXwb9(lastPathSegment, '/', lastPathSegment);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static boolean ul9uLJUM(Context context, Uri uri) {
        String str;
        uri.getClass();
        String l844Z = l844Z(context, uri);
        String str2 = null;
        if (l844Z != null) {
            str = FrFCZD.qKXwb9(l844Z, '.', "").toLowerCase(Locale.ROOT);
            str.getClass();
        } else {
            str = null;
        }
        if (EffectDef_kpF3wsvz.efpUr(str, "psd") || EffectDef_kpF3wsvz.efpUr(str, "psb")) {
            return true;
        }
        try {
            str2 = context.getContentResolver().getType(uri);
        } catch (Exception unused) {
        }
        if (str2 == null) {
            return false;
        }
        return whjgU.contains(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0293, code lost:
    
        r8 = (java.Ads_io.File) r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wrznDVW whjgU(Context context, Uri uri) {
        long j;
        File[] listFiles;
        Object obj;
        boolean Ads_z;
        Object qTFpCLH;
        RandomAccessFile randomAccessFile;
        boolean z2;
        int i;
        int i2;
        Long l;
        long j2;
        String str;
        Long valueOf;
        String str2;
        Long rDKpR1;
        Integer wDcZsq;
        Integer wDcZsq2;
        Integer wDcZsq3;
        long j3;
        Long rDKpR12;
        String type = context.getContentResolver().getType(uri);
        String str3 = "";
        if (type == null) {
            type = "";
        }
        String l844Z = l844Z(context, uri);
        if (l844Z != null) {
            str3 = FrFCZD.qKXwb9(l844Z, '.', "").toLowerCase(Locale.ROOT);
            str3.getClass();
        }
        long updateAndGet = f6rOkeW.updateAndGet(new yZr6WWeHK());
        if (type.startsWith("image") || MediaCodec_L8WylxF6.v1apS("png", "jpg", "jpeg", "webp").contains(str3)) {
            File filesDir = context.getFilesDir();
            if (str3.length() <= 0) {
                str3 = "jpg";
            }
            File file = new File(filesDir, "img_" + updateAndGet + "." + str3);
            f6rOkeW(context, uri, file);
            String absolutePath = file.getAbsolutePath();
            absolutePath.getClass();
            DataModel_yluye efpUr = EffectDef_vg0.efpUr(absolutePath);
            if (efpUr == null) {
                efpUr = new DataModel_yluye(1920, 1080);
            }
            int intValue = ((Number) efpUr.ADIKda).intValue();
            int intValue2 = ((Number) efpUr.AAWjF6fH).intValue();
            String str4 = "img_" + updateAndGet;
            if (l844Z == null) {
                l844Z = "Image Layer";
            }
            rMiNPd rminpd = rMiNPd.IMAGE;
            String absolutePath2 = file.getAbsolutePath();
            absolutePath2.getClass();
            return new wrznDVW(str4, l844Z, rminpd, new bDB2c(absolutePath2, intValue, intValue2, 17), null, false, null, 0L, 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
        }
        if (type.startsWith("video")) {
            j = 0;
        } else {
            j = 0;
            if (!MediaCodec_L8WylxF6.v1apS("mp4", "mov", "mkv", "webm").contains(str3)) {
                if (!type.startsWith("audio") && !MediaCodec_L8WylxF6.v1apS("mp3", "wav", "m4a", "aac", "ogg").contains(str3)) {
                    return null;
                }
                File filesDir2 = context.getFilesDir();
                if (str3.length() <= 0) {
                    str3 = "mp3";
                }
                File file2 = new File(filesDir2, "aud_" + updateAndGet + "." + str3);
                f6rOkeW(context, uri, file2);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(file2.getAbsolutePath());
                        String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                        j3 = (extractMetadata == null || (rDKpR12 = IfHYK.rDKpR1(10, extractMetadata)) == null) ? 5000L : rDKpR12.longValue();
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        j3 = 5000;
                        File file3 = GZJKf1Pc.f6rOkeW;
                        String absolutePath3 = file2.getAbsolutePath();
                        absolutePath3.getClass();
                        GZJKf1Pc.ezDzCv6(context);
                        GZJKf1Pc.f6rOkeW(absolutePath3, true);
                        if (l844Z == null) {
                        }
                        String NrZbcH = FrFCZD.NrZbcH(l844Z, '.', l844Z);
                        String str5 = "aud_" + updateAndGet;
                        rMiNPd rminpd2 = rMiNPd.AUDIO;
                        String absolutePath4 = file2.getAbsolutePath();
                        absolutePath4.getClass();
                        long j4 = j3;
                        hXQHzPE1 hxqhzpe1 = new hXQHzPE1(17, j4, 0L, absolutePath4, NrZbcH);
                        if (j4 > 0) {
                        }
                        return new wrznDVW(str5, NrZbcH, rminpd2, hxqhzpe1, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
                    }
                } catch (Exception unused3) {
                    mediaMetadataRetriever.release();
                    j3 = 5000;
                    File file32 = GZJKf1Pc.f6rOkeW;
                    String absolutePath32 = file2.getAbsolutePath();
                    absolutePath32.getClass();
                    GZJKf1Pc.ezDzCv6(context);
                    GZJKf1Pc.f6rOkeW(absolutePath32, true);
                    if (l844Z == null) {
                    }
                    String NrZbcH2 = FrFCZD.NrZbcH(l844Z, '.', l844Z);
                    String str52 = "aud_" + updateAndGet;
                    rMiNPd rminpd22 = rMiNPd.AUDIO;
                    String absolutePath42 = file2.getAbsolutePath();
                    absolutePath42.getClass();
                    long j42 = j3;
                    hXQHzPE1 hxqhzpe12 = new hXQHzPE1(17, j42, 0L, absolutePath42, NrZbcH2);
                    if (j42 > 0) {
                    }
                    return new wrznDVW(str52, NrZbcH2, rminpd22, hxqhzpe12, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
                File file322 = GZJKf1Pc.f6rOkeW;
                String absolutePath322 = file2.getAbsolutePath();
                absolutePath322.getClass();
                GZJKf1Pc.ezDzCv6(context);
                GZJKf1Pc.f6rOkeW(absolutePath322, true);
                if (l844Z == null) {
                    l844Z = "Audio";
                }
                String NrZbcH22 = FrFCZD.NrZbcH(l844Z, '.', l844Z);
                String str522 = "aud_" + updateAndGet;
                rMiNPd rminpd222 = rMiNPd.AUDIO;
                String absolutePath422 = file2.getAbsolutePath();
                absolutePath422.getClass();
                long j422 = j3;
                hXQHzPE1 hxqhzpe122 = new hXQHzPE1(17, j422, 0L, absolutePath422, NrZbcH22);
                valueOf = j422 > 0 ? Long.valueOf(j422) : null;
                return new wrznDVW(str522, NrZbcH22, rminpd222, hxqhzpe122, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
            }
        }
        File filesDir3 = context.getFilesDir();
        if (str3.length() <= 0) {
            str3 = "mp4";
        }
        final File file4 = new File(filesDir3, "vid_" + updateAndGet + "." + str3);
        f6rOkeW(context, uri, file4);
        if (!AssetFileNaming.ezDzCv6.get() || AssetFileNaming.ul9uLJUM.await(5000L, TimeUnit.MILLISECONDS)) {
            final long length = file4.length();
            if (length > j && (listFiles = context.getFilesDir().listFiles(new FileFilter() { // from class: zRIY2dW
                @Override // java.Ads_io.FileFilter
                public final boolean accept(File file5) {
                    if (!file5.isFile()) {
                        return false;
                    }
                    String name = file5.getName();
                    name.getClass();
                    return name.startsWith("vid_") && !EffectDef_kpF3wsvz.efpUr(file5.getName(), file4.getName()) && file5.length() == length;
                }
            })) != null) {
                Iterator it = vgE25n5N.vw9q9qHLp(listFiles, new hmdnWs(23)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    File file5 = (File) obj;
                    file5.getClass();
                    long length2 = file4.length();
                    if (length2 <= j || length2 != file5.length()) {
                        Ads_z = false;
                    } else {
                        try {
                            randomAccessFile = new RandomAccessFile(file4, "r");
                            try {
                                randomAccessFile = new RandomAccessFile(file5, "r");
                            } finally {
                            }
                        } catch (Throwable th2) {
                            qTFpCLH = new DataModel_QTFpCLH(th2);
                        }
                        try {
                            List<DataModel_yluye> WfEYtijf = Timeline_lw0.WfEYtijf(length2);
                            if (!WfEYtijf.isEmpty()) {
                                for (DataModel_yluye yluyeVar : WfEYtijf) {
                                    long longValue = ((Number) yluyeVar.ADIKda).longValue();
                                    int intValue3 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                    byte[] bArr = new byte[intValue3];
                                    byte[] bArr2 = new byte[intValue3];
                                    randomAccessFile.seek(longValue);
                                    randomAccessFile.readFully(bArr);
                                    randomAccessFile.seek(longValue);
                                    randomAccessFile.readFully(bArr2);
                                    if (!Arrays.equals(bArr, bArr2)) {
                                        z2 = false;
                                        break;
                                    }
                                }
                            }
                            z2 = true;
                            randomAccessFile.close();
                            randomAccessFile.close();
                            qTFpCLH = Boolean.valueOf(z2);
                            Object obj2 = Boolean.FALSE;
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = obj2;
                            }
                            Ads_z = ((Boolean) qTFpCLH).booleanValue();
                        } finally {
                        }
                    }
                    if (Ads_z) {
                        break;
                    }
                }
            }
        }
        File file6 = null;
        if (file6 != null) {
            file4.delete();
            file4 = file6;
        }
        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever2.setDataSource(file4.getAbsolutePath());
                String extractMetadata2 = mediaMetadataRetriever2.extractMetadata(18);
                i = (extractMetadata2 == null || (wDcZsq3 = IfHYK.wDcZsq(10, extractMetadata2)) == null) ? 1920 : wDcZsq3.intValue();
                try {
                    String extractMetadata3 = mediaMetadataRetriever2.extractMetadata(19);
                    int intValue4 = (extractMetadata3 == null || (wDcZsq2 = IfHYK.wDcZsq(10, extractMetadata3)) == null) ? 1080 : wDcZsq2.intValue();
                    try {
                        String extractMetadata4 = mediaMetadataRetriever2.extractMetadata(24);
                        int intValue5 = (extractMetadata4 == null || (wDcZsq = IfHYK.wDcZsq(10, extractMetadata4)) == null) ? 0 : wDcZsq.intValue();
                        if (intValue5 == 90 || intValue5 == 270) {
                            i2 = i;
                            i = intValue4;
                        } else {
                            i2 = intValue4;
                        }
                    } catch (Exception unused5) {
                        i2 = intValue4;
                    }
                } catch (Exception unused6) {
                    i2 = 1080;
                    l = null;
                    j2 = 5000;
                    try {
                        mediaMetadataRetriever2.release();
                    } catch (Exception unused7) {
                    }
                    str = null;
                    int i3 = i2;
                    int i4 = i;
                    long j5 = j2;
                    String str6 = "vid_" + updateAndGet;
                    if (l844Z == null) {
                    }
                    rMiNPd rminpd3 = rMiNPd.VIDEO;
                    String absolutePath5 = file4.getAbsolutePath();
                    absolutePath5.getClass();
                    FLGIkr fLGIkr = new FLGIkr(absolutePath5, i4, i3, j5, 0L, 0L, str, (nyPG7) null, (pbcfT) null, 865);
                    if (l != null) {
                    }
                    if (j5 > 0) {
                    }
                    return new wrznDVW(str6, l844Z, rminpd3, fLGIkr, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
                }
            } catch (Exception unused8) {
                i = 1920;
            }
            try {
                String extractMetadata5 = mediaMetadataRetriever2.extractMetadata(9);
                j2 = (extractMetadata5 == null || (rDKpR1 = IfHYK.rDKpR1(10, extractMetadata5)) == null) ? 5000L : rDKpR1.longValue();
                try {
                    String absolutePath6 = file4.getAbsolutePath();
                    absolutePath6.getClass();
                    l = UgSSdblux(absolutePath6);
                } catch (Exception unused9) {
                    l = null;
                }
                try {
                    Bitmap frameAtTime = mediaMetadataRetriever2.getFrameAtTime(j, 2);
                    if (frameAtTime != null) {
                        File file7 = new File(context.getFilesDir(), "vidthumb_" + updateAndGet + ".jpg");
                        FileOutputStream fileOutputStream = new FileOutputStream(file7);
                        try {
                            frameAtTime.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                            fileOutputStream.close();
                            str2 = file7.getAbsolutePath();
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                EffectDef_ts0.DeqBrqJkz(fileOutputStream, th3);
                                throw th4;
                            }
                        }
                    } else {
                        str2 = null;
                    }
                    str = str2;
                } catch (Exception unused10) {
                    mediaMetadataRetriever2.release();
                    str = null;
                    int i32 = i2;
                    int i42 = i;
                    long j52 = j2;
                    String str62 = "vid_" + updateAndGet;
                    if (l844Z == null) {
                    }
                    rMiNPd rminpd32 = rMiNPd.VIDEO;
                    String absolutePath52 = file4.getAbsolutePath();
                    absolutePath52.getClass();
                    FLGIkr fLGIkr2 = new FLGIkr(absolutePath52, i42, i32, j52, 0L, 0L, str, (nyPG7) null, (pbcfT) null, 865);
                    if (l != null) {
                    }
                    if (j52 > 0) {
                    }
                    return new wrznDVW(str62, l844Z, rminpd32, fLGIkr2, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
                }
            } catch (Exception unused11) {
                l = null;
                j2 = 5000;
                mediaMetadataRetriever2.release();
                str = null;
                int i322 = i2;
                int i422 = i;
                long j522 = j2;
                String str622 = "vid_" + updateAndGet;
                if (l844Z == null) {
                }
                rMiNPd rminpd322 = rMiNPd.VIDEO;
                String absolutePath522 = file4.getAbsolutePath();
                absolutePath522.getClass();
                FLGIkr fLGIkr22 = new FLGIkr(absolutePath522, i422, i322, j522, 0L, 0L, str, (nyPG7) null, (pbcfT) null, 865);
                if (l != null) {
                }
                if (j522 > 0) {
                }
                return new wrznDVW(str622, l844Z, rminpd322, fLGIkr22, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
            }
            int i3222 = i2;
            int i4222 = i;
            long j5222 = j2;
            String str6222 = "vid_" + updateAndGet;
            if (l844Z == null) {
                l844Z = "Video Layer";
            }
            rMiNPd rminpd3222 = rMiNPd.VIDEO;
            String absolutePath5222 = file4.getAbsolutePath();
            absolutePath5222.getClass();
            FLGIkr fLGIkr222 = new FLGIkr(absolutePath5222, i4222, i3222, j5222, 0L, 0L, str, (nyPG7) null, (pbcfT) null, 865);
            if (l != null) {
                j5222 = l.longValue();
            }
            valueOf = j5222 > 0 ? Long.valueOf(j5222) : null;
            return new wrznDVW(str6222, l844Z, rminpd3222, fLGIkr222, null, false, null, 0L, valueOf != null ? valueOf.longValue() : 5000L, null, null, false, false, false, null, null, null, null, null, false, null, 2096752);
        } finally {
            try {
                mediaMetadataRetriever2.release();
            } catch (Exception unused12) {
            }
        }
    }
}
