package defpackage;

import android.os.Build;
import android.util.Base64;
import android.util.Pair;
import android.view.inputmethod.ExtractedText;
import android.webkit.WebView;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.Ads_io.RandomAccessFile;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class PoseTrack_ATPsxy9L {
    public static byte[][] A05T2PMh(int[] iArr, a0[] a0VarArr) {
        long j;
        int i;
        int length;
        char c;
        byte[][] bArr;
        String str;
        int i2 = 0;
        long j2 = 0;
        while (true) {
            j = 1048576;
            if (i2 >= 3) {
                break;
            }
            j2 += (a0VarArr[i2].f6rOkeW() + 1048575) / 1048576;
            i2++;
        }
        if (j2 >= 2097151) {
            StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 17);
            sb.append("Too many chunks: ");
            sb.append(j2);
            throw new DigestException(sb.toString());
        }
        byte[][] bArr2 = new byte[iArr.length][];
        int i3 = 0;
        while (true) {
            length = iArr.length;
            c = 5;
            if (i3 >= length) {
                break;
            }
            int i4 = (int) j2;
            byte[] bArr3 = new byte[(vm8bbaTX(iArr[i3]) * i4) + 5];
            bArr3[0] = 90;
            nATouEU(i4, bArr3);
            bArr2[i3] = bArr3;
            i3++;
        }
        byte[] bArr4 = new byte[5];
        bArr4[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i5 = 0;
        while (true) {
            bArr = null;
            str = " digest not supported";
            if (i5 >= iArr.length) {
                break;
            }
            String nRQYckxJL = nRQYckxJL(iArr[i5]);
            try {
                messageDigestArr[i5] = MessageDigest.getInstance(nRQYckxJL);
                i5++;
            } catch (NoSuchAlgorithmException e) {
                MLInfer_w0AmcI.yzolvGg(nRQYckxJL.concat(" digest not supported"), e);
                return null;
            }
        }
        int i6 = 0;
        int i7 = 0;
        int Ads_i8 = 0;
        for (i = 3; i6 < i; i = 3) {
            a0 a0Var = a0VarArr[i6];
            int UI_i9 = i6;
            long f6rOkeW = a0Var.f6rOkeW();
            long j3 = 0;
            while (f6rOkeW > 0) {
                byte[][] bArr5 = bArr;
                String str2 = str;
                int min = (int) Math.min(f6rOkeW, j);
                nATouEU(min, bArr4);
                for (int i10 = 0; i10 < length; i10++) {
                    messageDigestArr[i10].update(bArr4);
                }
                try {
                    a0Var.UgSSdblux(messageDigestArr, j3, min);
                    int i11 = 0;
                    while (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        byte[] bArr6 = bArr2[i11];
                        int vm8bbaTX = vm8bbaTX(i12);
                        char c2 = c;
                        MessageDigest messageDigest = messageDigestArr[i11];
                        a0 a0Var2 = a0Var;
                        int digest = messageDigest.digest(bArr6, (i7 * vm8bbaTX) + 5, vm8bbaTX);
                        if (digest != vm8bbaTX) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(algorithm).length() + 35 + String.valueOf(digest).length());
                            sb2.append("Unexpected output size Ads_of ");
                            sb2.append(algorithm);
                            sb2.append(" digest: ");
                            sb2.append(digest);
                            throw new RuntimeException(sb2.toString());
                        }
                        i11++;
                        c = c2;
                        a0Var = a0Var2;
                    }
                    long j4 = min;
                    j3 += j4;
                    f6rOkeW -= j4;
                    i7++;
                    bArr = bArr5;
                    str = str2;
                    j = 1048576;
                } catch (IOException e2) {
                    throw new DigestException(x81uH1X.pCMOplmOO(i7, Ads_i8, "Failed to digest chunk #", " Ads_of section #", new StringBuilder(String.valueOf(i7).length() + 37 + String.valueOf(Ads_i8).length())), e2);
                }
            }
            Ads_i8++;
            i6 = UI_i9 + 1;
            j = 1048576;
        }
        byte[][] bArr7 = bArr;
        String str3 = str;
        byte[][] bArr8 = new byte[iArr.length][];
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            byte[] bArr9 = bArr2[i13];
            String nRQYckxJL2 = nRQYckxJL(i14);
            try {
                bArr8[i13] = MessageDigest.getInstance(nRQYckxJL2).digest(bArr9);
            } catch (NoSuchAlgorithmException e3) {
                MLInfer_w0AmcI.yzolvGg(nRQYckxJL2.concat(str3), e3);
                return bArr7;
            }
        }
        return bArr8;
    }

    public static final void AAWjF6fH(y7TgmE y7tgme, NwW454 nwW454, long j) {
        boolean yzolvGg = EffectDef_AzTh91e.yzolvGg(nwW454);
        long j2 = nwW454.whjgU;
        if (yzolvGg) {
            y7tgme.ul9uLJUM();
        }
        if (!EffectDef_AzTh91e.wZgCypW(nwW454)) {
            List list = nwW454.QVd7WzeM;
            if (list == null) {
                list = iSrlW8ZYG.ADIKda;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                TecYJ tecYJ = (TecYJ) list.get(i);
                y7tgme.f6rOkeW(tecYJ.f6rOkeW, GXIrryl0.pCMOplmOO(tecYJ.ezDzCv6, j));
            }
            y7tgme.f6rOkeW(j2, GXIrryl0.pCMOplmOO(nwW454.ETXmI, j));
        }
        if (EffectDef_AzTh91e.wZgCypW(nwW454) && j2 - y7tgme.f6rOkeW > 40) {
            y7tgme.ul9uLJUM();
        }
        y7tgme.f6rOkeW = j2;
    }

    public static void ABtCvv(long j, String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR(str, Long.valueOf(j)));
    }

    public static final ExtractedText ADIKda(TYxuuP tYxuuP) {
        ExtractedText extractedText = new ExtractedText();
        String str = tYxuuP.f6rOkeW.AAWjF6fH;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = tYxuuP.whjgU;
        extractedText.selectionStart = daAp3zg.UgSSdblux(j);
        extractedText.selectionEnd = daAp3zg.l844Z(j);
        extractedText.flags = !FrFCZD.EdgpIq(tYxuuP.f6rOkeW.AAWjF6fH, '\n') ? 1 : 0;
        return extractedText;
    }

    public static X509Certificate[][] BeCsUfuE(String str) {
        RandomAccessFile randomAccessFile;
        Pair kYyJL6z;
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
        try {
            if (randomAccessFile2.length() < 22) {
                kYyJL6z = null;
            } else {
                kYyJL6z = PoseTrack_uoUWWh.kYyJL6z(randomAccessFile2, 0);
                if (kYyJL6z == null) {
                    kYyJL6z = PoseTrack_uoUWWh.kYyJL6z(randomAccessFile2, 65535);
                }
            }
        } catch (Throwable th) {
            th = th;
            randomAccessFile = randomAccessFile2;
        }
        try {
            if (kYyJL6z == null) {
                long length = randomAccessFile2.length();
                StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 82);
                sb.append("Not an APK file: ZIP End Ads_of Central Directory record not found in file with ");
                sb.append(length);
                sb.append(" bytes");
                throw new c0(sb.toString());
            }
            ByteBuffer byteBuffer = (ByteBuffer) kYyJL6z.first;
            long longValue = ((Long) kYyJL6z.second).longValue();
            long j = (-20) + longValue;
            if (j >= 0) {
                randomAccessFile2.seek(j);
                if (randomAccessFile2.readInt() == 1347094023) {
                    throw new c0("ZIP64 APK not supported");
                }
            }
            PoseTrack_uoUWWh.nccOKIk2y(byteBuffer);
            long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
            if (j2 >= longValue) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 82 + String.valueOf(longValue).length());
                sb2.append("ZIP Central Directory offset out Ads_of range: ");
                sb2.append(j2);
                sb2.append(". ZIP End Ads_of Central Directory offset: ");
                sb2.append(longValue);
                throw new c0(sb2.toString());
            }
            PoseTrack_uoUWWh.nccOKIk2y(byteBuffer);
            if ((byteBuffer.getInt(byteBuffer.position() + 12) & 4294967295L) + j2 != longValue) {
                throw new c0("ZIP Central Directory Net_is not immediately followed by End Ads_of Central Directory");
            }
            if (j2 < 32) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(j2).length() + 67);
                sb3.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                sb3.append(j2);
                throw new c0(sb3.toString());
            }
            ByteBuffer allocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            randomAccessFile2.seek(j2 - allocate.capacity());
            randomAccessFile2.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            if (allocate.getLong(8) != 2334950737559900225L || allocate.getLong(16) != 3617552046287187010L) {
                throw new c0("No APK Signing Block before ZIP Central Directory");
            }
            long j3 = allocate.getLong(0);
            if (j3 < allocate.capacity() || j3 > 2147483639) {
                StringBuilder sb4 = new StringBuilder(String.valueOf(j3).length() + 37);
                sb4.append("APK Signing Block size out Ads_of range: ");
                sb4.append(j3);
                throw new c0(sb4.toString());
            }
            int i = (int) (8 + j3);
            long j4 = j2 - i;
            if (j4 < 0) {
                StringBuilder sb5 = new StringBuilder(String.valueOf(j4).length() + 39);
                sb5.append("APK Signing Block offset out Ads_of range: ");
                sb5.append(j4);
                throw new c0(sb5.toString());
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i);
            allocate2.order(byteOrder);
            randomAccessFile2.seek(j4);
            long j5 = j2;
            randomAccessFile2.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
            long j6 = allocate2.getLong(0);
            if (j6 != j3) {
                StringBuilder sb6 = new StringBuilder(String.valueOf(j6).length() + 63 + String.valueOf(j3).length());
                sb6.append("APK Signing Block sizes in header and footer do not match: ");
                sb6.append(j6);
                sb6.append(" UI_vs ");
                sb6.append(j3);
                throw new c0(sb6.toString());
            }
            Pair create = Pair.create(allocate2, Long.valueOf(j4));
            ByteBuffer byteBuffer2 = (ByteBuffer) create.first;
            long longValue2 = ((Long) create.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int capacity = byteBuffer2.capacity() - 24;
            randomAccessFile = randomAccessFile2;
            if (capacity < 8) {
                StringBuilder sb7 = new StringBuilder(String.valueOf(capacity).length() + 17);
                sb7.append("end < start: ");
                sb7.append(capacity);
                sb7.append(" < 8");
                throw new IllegalArgumentException(sb7.toString());
            }
            int capacity2 = byteBuffer2.capacity();
            if (capacity > byteBuffer2.capacity()) {
                StringBuilder sb8 = new StringBuilder(String.valueOf(capacity).length() + 19 + String.valueOf(capacity2).length());
                sb8.append("end > capacity: ");
                sb8.append(capacity);
                sb8.append(" > ");
                sb8.append(capacity2);
                throw new IllegalArgumentException(sb8.toString());
            }
            int limit = byteBuffer2.limit();
            int position = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(capacity);
                byteBuffer2.position(8);
                ByteBuffer slice = byteBuffer2.slice();
                slice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(limit);
                byteBuffer2.position(position);
                int i2 = 0;
                while (slice.hasRemaining()) {
                    i2++;
                    if (slice.remaining() < 8) {
                        StringBuilder sb9 = new StringBuilder(String.valueOf(i2).length() + 59);
                        sb9.append("Insufficient data to read size Ads_of APK Signing Block entry #");
                        sb9.append(i2);
                        throw new c0(sb9.toString());
                    }
                    long j7 = slice.getLong();
                    if (j7 < 4 || j7 > 2147483647L) {
                        StringBuilder sb10 = new StringBuilder(String.valueOf(i2).length() + 45 + String.valueOf(j7).length());
                        sb10.append("APK Signing Block entry #");
                        sb10.append(i2);
                        sb10.append(" size out Ads_of range: ");
                        sb10.append(j7);
                        throw new c0(sb10.toString());
                    }
                    int i3 = (int) j7;
                    int position2 = slice.position() + i3;
                    if (i3 > slice.remaining()) {
                        int remaining = slice.remaining();
                        StringBuilder sb11 = new StringBuilder(String.valueOf(i2).length() + 45 + String.valueOf(i3).length() + 13 + String.valueOf(remaining).length());
                        sb11.append("APK Signing Block entry #");
                        sb11.append(i2);
                        sb11.append(" size out Ads_of range: ");
                        sb11.append(i3);
                        sb11.append(", available: ");
                        sb11.append(remaining);
                        throw new c0(sb11.toString());
                    }
                    if (slice.getInt() == 1896449818) {
                        X509Certificate[][] DeqBrqJkz = DeqBrqJkz(randomAccessFile.getChannel(), new b0(CaRhJh1(slice, i3 - 4), longValue2, j5, longValue, byteBuffer));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return DeqBrqJkz;
                    }
                    long j8 = j5;
                    slice.position(position2);
                    j5 = j8;
                }
                throw new c0("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th2) {
                byteBuffer2.position(0);
                byteBuffer2.limit(limit);
                byteBuffer2.position(position);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    public static ByteBuffer CaRhJh1(ByteBuffer byteBuffer, int i) {
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        int i2 = i + position;
        if (i2 < position || i2 > limit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer slice = byteBuffer.slice();
            slice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return slice;
        } finally {
            byteBuffer.limit(limit);
        }
    }

    public static X509Certificate[][] DeqBrqJkz(FileChannel fileChannel, b0 b0Var) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer oi1me3gJ = oi1me3gJ((ByteBuffer) b0Var.ul9uLJUM);
                int i = 0;
                while (oi1me3gJ.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(udFZ2CUi(oi1me3gJ(oi1me3gJ), hashMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i).length() + 37), "Failed to parse/verify signer #", i, " block"), e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (hashMap.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                long j = b0Var.f6rOkeW;
                long j2 = b0Var.whjgU;
                long j3 = b0Var.ezDzCv6;
                ByteBuffer byteBuffer = (ByteBuffer) b0Var.l844Z;
                if (hashMap.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                Rpx5juwcg rpx5juwcg = new Rpx5juwcg(fileChannel, 0L, j);
                Rpx5juwcg rpx5juwcg2 = new Rpx5juwcg(fileChannel, j2, j3 - j2);
                ByteBuffer duplicate = byteBuffer.duplicate();
                duplicate.order(ByteOrder.LITTLE_ENDIAN);
                PoseTrack_uoUWWh.nccOKIk2y(duplicate);
                int position = duplicate.position() + 16;
                if (j < 0 || j > 4294967295L) {
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 27);
                    sb.append("uint32 value Ads_of out range: ");
                    sb.append(j);
                    throw new IllegalArgumentException(sb.toString());
                }
                duplicate.putInt(duplicate.position() + position, (int) j);
                Ads_rg0 rg0Var = new Ads_rg0(duplicate);
                int size = hashMap.size();
                int[] iArr = new int[size];
                Iterator it = hashMap.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    iArr[i2] = ((Integer) it.next()).intValue();
                    i2++;
                }
                try {
                    byte[][] A05T2PMh = A05T2PMh(iArr, new a0[]{rpx5juwcg, rpx5juwcg2, rg0Var});
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = iArr[i3];
                        if (!MessageDigest.isEqual((byte[]) hashMap.get(Integer.valueOf(i4)), A05T2PMh[i3])) {
                            throw new SecurityException(nRQYckxJL(i4).concat(" digest Ads_of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e2) {
                    throw new SecurityException("Failed to compute digest(s) Ads_of contents", e2);
                }
            } catch (IOException e3) {
                throw new SecurityException("Failed to read list Ads_of signers", e3);
            }
        } catch (CertificateException e4) {
            MLInfer_w0AmcI.yzolvGg("Failed to obtain X.509 CertificateFactory", e4);
            return null;
        }
    }

    public static void ETXmI(ArrayList arrayList, float f, float f2, float f3, float f4, float f5, int i) {
        if (f5 <= 0.25f) {
            return;
        }
        float f6 = -f4;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            arrayList.add(Float.valueOf(((f6 + f3) * f5) + f));
            arrayList.add(Float.valueOf(((f3 + f4) * f5) + f2));
            arrayList.add(Float.valueOf(((f3 - f6) * f5) + f));
            arrayList.add(Float.valueOf(((f4 - f3) * f5) + f2));
            return;
        }
        for (int i2 = 1; i2 < 8; i2++) {
            double d = (i2 * 3.1415927f) / 8.0f;
            arrayList.add(Float.valueOf((((((float) Math.sin(d)) * f3) + (((float) Math.cos(d)) * f6)) * f5) + f));
            arrayList.add(Float.valueOf((((((float) Math.sin(d)) * f4) + (((float) Math.cos(d)) * f3)) * f5) + f2));
        }
    }

    public static String EdgpIq(int i, int i2, String str) {
        if (i < 0) {
            return EffectDef_SzY3wFc.rDKpR1("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return EffectDef_SzY3wFc.rDKpR1("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("negative size: ", i2, new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }

    public static final long HFMOOd6dn(int i, int i2) {
        if (i < 0 || i2 < 0) {
            ZI9iNdU.f6rOkeW("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (i2 & 4294967295L) | (i << 32);
        int i3 = daAp3zg.ezDzCv6;
        return j;
    }

    public static void HyZdy(String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(str);
    }

    public static void IexGxNR(boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.whjgU();
    }

    public static void JDp16(float[] fArr, m9fuUr m9fuur) {
        double radians = Math.toRadians(m9fuur.AAWjF6fH);
        if (radians != 0.0d) {
            float cos = (float) Math.cos(radians);
            float sin = (float) Math.sin(radians);
            float f = fArr[1];
            float f2 = fArr[2];
            fArr[1] = (f * cos) - (f2 * sin);
            fArr[2] = (f2 * cos) + (f * sin);
        }
        double radians2 = Math.toRadians(m9fuur.QVd7WzeM);
        if (radians2 != 0.0d) {
            float cos2 = (float) Math.cos(radians2);
            float sin2 = (float) Math.sin(radians2);
            float f3 = fArr[0];
            float f4 = fArr[2];
            fArr[0] = (f4 * sin2) + (f3 * cos2);
            fArr[2] = (f4 * cos2) + ((-f3) * sin2);
        }
        double radians3 = Math.toRadians(m9fuur.l844Z);
        if (radians3 == 0.0d) {
            return;
        }
        float cos3 = (float) Math.cos(radians3);
        float sin3 = (float) Math.sin(radians3);
        float f5 = fArr[0];
        float f6 = fArr[1];
        fArr[0] = (f5 * cos3) - (f6 * sin3);
        fArr[1] = (f6 * cos3) + (f5 * sin3);
    }

    public static void JYycKj(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? RJNeFuOXC(i, i3, "start index") : (i2 < 0 || i2 > i3) ? RJNeFuOXC(i2, i3, "end index") : PoseTrack_uoUWWh.LjzdkTaiR("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void Je7HgT(boolean Ads_z, String str, Object obj) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR(str, obj));
    }

    public static ArrayList K9OlLG(wrznDVW wrzndvw, Map map, dLG4I dlg4i, LinkedHashMap linkedHashMap, dLG4I dlg4i2) {
        dlg4i.getClass();
        dlg4i2.getClass();
        ArrayList arrayList = new ArrayList(2);
        int i = 0;
        wrznDVW wrzndvw2 = wrzndvw;
        while (wrzndvw2 != null) {
            String str = wrzndvw2.f6rOkeW;
            int i2 = i + 1;
            if (i >= 32 || !((Boolean) dlg4i.invoke(str)).booleanValue()) {
                break;
            }
            m9fuUr m9fuur = (m9fuUr) linkedHashMap.get(str);
            if (m9fuur == null) {
                m9fuur = wrzndvw2.l844Z;
            }
            DataModel_yluye yluyeVar = (DataModel_yluye) dlg4i2.invoke(wrzndvw2);
            arrayList.add(new gxyqcTMAJ(u7AVZt5(m9fuur, ((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue()), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, LyrUgTu(m9fuur)));
            String str2 = wrzndvw2.AAWjF6fH;
            if (str2 == null || str2.equals(str)) {
                break;
            }
            wrzndvw2 = (wrznDVW) map.get(str2);
            i = i2;
        }
        return arrayList;
    }

    public static final p8Co9j LjzdkTaiR(p8Co9j p8co9j, p8Co9j p8co9j2, p8Co9j p8co9j3, float f, float f2) {
        return p8co9j.UgSSdblux(p8co9j2.HFMOOd6dn(f)).UgSSdblux(p8co9j3.HFMOOd6dn(f2));
    }

    public static float LyrUgTu(m9fuUr m9fuur) {
        m9fuur.getClass();
        return (float) Math.sqrt(Math.abs(m9fuur.ezDzCv6 * m9fuur.ul9uLJUM));
    }

    public static byte[] M2b6zB(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt();
        if (i < 0) {
            Analytics_hLre3N.ETXmI("Negative length");
            return null;
        }
        if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        }
        int remaining = byteBuffer.remaining();
        Analytics_hLre3N.ETXmI(x81uH1X.pCMOplmOO(i, remaining, "Underflow while reading length-prefixed value. Length: ", ", available: ", new StringBuilder(String.valueOf(i).length() + 68 + String.valueOf(remaining).length())));
        return null;
    }

    public static String NypfFTf(int i, int i2, String str) {
        if (i < 0) {
            return PoseTrack_uoUWWh.qLct9R1Ik("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return PoseTrack_uoUWWh.qLct9R1Ik("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
        return null;
    }

    public static void Nz1TwXGk(int i, int i2) {
        String qLct9R1Ik;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                qLct9R1Ik = PoseTrack_uoUWWh.qLct9R1Ik("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
                    return;
                }
                qLct9R1Ik = PoseTrack_uoUWWh.qLct9R1Ik("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(qLct9R1Ik);
        }
    }

    public static m9fuUr O6GpiiET(m9fuUr m9fuur) {
        return (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6) ? m9fuur : m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
    }

    public static void OR3ZV9Ue(int i, int i2) {
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(RJNeFuOXC(i, i2, "index"));
        }
    }

    public static float[] QVd7WzeM(m9fuUr m9fuur, float f, float f2) {
        float[] fArr = {m9fuur.ezDzCv6 * f, m9fuur.ul9uLJUM * f2, TimelineKeyframeEngine.ezDzCv6};
        JDp16(fArr, m9fuur);
        return new float[]{fArr[0] - f, fArr[1] - f2, -fArr[2]};
    }

    public static void QsFrG(boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_xd5R7wH.ADIKda();
    }

    public static String RJNeFuOXC(int i, int i2, String str) {
        if (i < 0) {
            return PoseTrack_uoUWWh.LjzdkTaiR("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return PoseTrack_uoUWWh.LjzdkTaiR("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("negative size: ", i2, new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }

    public static final void UgSSdblux(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, PoseTrack_A9wpCYS a9wpCYS, int i) {
        d1j8kzvbl v1apS;
        rZUCQ rzucq;
        Skjdi skjdi;
        Object obj;
        eCD0vO1o ecd0vo1o;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(-153970649);
        int i2 = 2;
        int i3 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            bBuM7W7Q bbum7w7q = (bBuM7W7Q) gkvO8DQb.pCMOplmOO.getValue();
            if (bbum7w7q == null) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    return;
                } else {
                    rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 10);
                }
            } else {
                ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    skjdi = null;
                    if (!l3yuamda6.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, bbum7w7q.f6rOkeW)) {
                            break;
                        }
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj;
                fGWhN ezDzCv6 = (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(bbum7w7q.whjgU);
                if (wrzndvw == null || ezDzCv6 == null) {
                    a9wpCYS.rinpGNjq6(85732790);
                    boolean ADIKda = a9wpCYS.ADIKda(gkvO8DQb) | a9wpCYS.HFMOOd6dn(bbum7w7q);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new EoC7Goa(gkvO8DQb, bbum7w7q, skjdi, i2);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, bbum7w7q);
                    a9wpCYS.VqSO4Lt(false);
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                        return;
                    } else {
                        rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 11);
                    }
                } else {
                    a9wpCYS.rinpGNjq6(82330075);
                    a9wpCYS.VqSO4Lt(false);
                    a9wpCYS.QsFrG(-1936890745, a9wpCYS.Nz1TwXGk(wrzndvw.f6rOkeW, ezDzCv6.f6rOkeW));
                    ul9uLJUM(wcEWMG, gkvO8DQb, wrzndvw, ezDzCv6, a9wpCYS, i3 & Token.VAR);
                    a9wpCYS.VqSO4Lt(false);
                }
            }
            v1apS.ul9uLJUM = rzucq;
        }
        a9wpCYS.VIhQS3();
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            rzucq = new rZUCQ(wcEWMG, gkvO8DQb, i, 12);
            v1apS.ul9uLJUM = rzucq;
        }
    }

    public static void UhKhm3qDn(int i, String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR(str, Integer.valueOf(i)));
    }

    public static int VIhQS3(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                Analytics_hLre3N.wZgCypW("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                return 0;
        }
    }

    public static float[] VqSO4Lt(double[] dArr) {
        double atan2;
        double d;
        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(-dArr[6], -1.0d, 1.0d);
        double asin = Math.asin(lfEweIeJ);
        if (Math.abs(lfEweIeJ) < 0.999999d) {
            d = Math.atan2(dArr[7], dArr[8]);
            atan2 = Math.atan2(dArr[3], dArr[0]);
        } else {
            atan2 = Math.atan2(-dArr[1], dArr[4]);
            d = 0.0d;
        }
        return new float[]{(float) Math.toDegrees(d), (float) Math.toDegrees(asin), (float) Math.toDegrees(atan2)};
    }

    public static void WfEYtijf(int i, int i2) {
        String LjzdkTaiR;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                LjzdkTaiR = PoseTrack_uoUWWh.LjzdkTaiR("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("negative size: ", i2, new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                LjzdkTaiR = PoseTrack_uoUWWh.LjzdkTaiR("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(LjzdkTaiR);
        }
    }

    public static float[] YjE2wtb2(float[] fArr, float[] fArr2, float[] fArr3, boolean Ads_z, int i) {
        float f;
        float f2;
        float f3;
        float f4;
        int length = fArr.length;
        if (length < 2) {
            return new float[0];
        }
        float[] fArr4 = new float[length];
        float[] fArr5 = new float[length];
        int i2 = length - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 + 1;
            float f5 = fArr[i4] - fArr[i3];
            float f6 = fArr2[i4] - fArr2[i3];
            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
            if (sqrt > 1.0E-6f) {
                f5 /= sqrt;
                f6 /= sqrt;
            } else if (i3 > 0) {
                int i5 = i3 - 1;
                float UI_f7 = fArr4[i5];
                f6 = fArr5[i5];
                f5 = UI_f7;
            }
            fArr4[i3] = f5;
            fArr5[i3] = f6;
            i3 = i4;
        }
        int i6 = length - 2;
        fArr4[i2] = fArr4[i6];
        fArr5[i2] = fArr5[i6];
        int i7 = length * 2;
        float[] fArr6 = new float[i7];
        float[] fArr7 = new float[i7];
        int Ads_i8 = 0;
        while (true) {
            boolean z2 = true;
            if (Ads_i8 >= length) {
                break;
            }
            boolean z3 = Ads_i8 > 0 || Ads_z;
            if (Ads_i8 >= i2 && !Ads_z) {
                z2 = false;
            }
            int UI_i9 = Ads_i8 > 0 ? Ads_i8 - 1 : i6;
            int i10 = Ads_i8 < i2 ? Ads_i8 : 0;
            if (z3 && z2) {
                float f8 = -fArr5[UI_i9];
                float Ads_f9 = fArr4[UI_i9];
                float f10 = (-fArr5[i10]) + f8;
                float f11 = fArr4[i10] + Ads_f9;
                float sqrt2 = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                if (sqrt2 < 1.0E-4f) {
                    f3 = f8;
                    f4 = Ads_f9;
                } else {
                    f3 = f10 / sqrt2;
                    f4 = f11 / sqrt2;
                }
                float f12 = (Ads_f9 * f4) + (f8 * f3);
                if (f12 < 0.5f) {
                    f12 = 0.5f;
                }
                f2 = f3 / f12;
                f = f4 / f12;
            } else {
                if (z2) {
                    UI_i9 = i10;
                }
                float f13 = -fArr5[UI_i9];
                f = fArr4[UI_i9];
                f2 = f13;
            }
            int i11 = Ads_i8 * 2;
            fArr6[i11] = (fArr3[Ads_i8] * f2) + fArr[Ads_i8];
            int i12 = i11 + 1;
            fArr6[i12] = (fArr3[Ads_i8] * f) + fArr2[Ads_i8];
            fArr7[i11] = fArr[Ads_i8] - (f2 * fArr3[Ads_i8]);
            fArr7[i12] = fArr2[Ads_i8] - (f * fArr3[Ads_i8]);
            Ads_i8++;
        }
        ArrayList arrayList = new ArrayList((length * 4) + 40);
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = i13 * 2;
            arrayList.add(Float.valueOf(fArr6[i14]));
            arrayList.add(Float.valueOf(fArr6[i14 + 1]));
        }
        if (!Ads_z) {
            ETXmI(arrayList, fArr[i2], fArr2[i2], fArr4[i2], fArr5[i2], fArr3[i2], i);
        }
        while (-1 < i2) {
            int i15 = i2 * 2;
            arrayList.add(Float.valueOf(fArr7[i15]));
            arrayList.add(Float.valueOf(fArr7[i15 + 1]));
            i2--;
        }
        if (!Ads_z) {
            ETXmI(arrayList, fArr[0], fArr2[0], -fArr4[0], -fArr5[0], fArr3[0], i);
            arrayList = arrayList;
        }
        return BVWVeKmIb.yAWRFT8N(arrayList);
    }

    public static float efpUr(float f, float f2, Float f3) {
        return f3 != null ? f3.floatValue() : f * f2;
    }

    public static final void ezDzCv6(String str, int i, yLL1s yll1s, boolean Ads_z, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-2049624503);
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.ADIKda(yll1s) ? 256 : Token.CATCH) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 AAWjF6fH = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 36.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, AAWjF6fH);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            long j = Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf;
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 104.0f), j, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, (i3 & 14) | 27696, 992);
            a9wpCYS2 = a9wpCYS;
            EffectDef_sZJ9jWcP.f6rOkeW(EffectDef_p54LN8d.IexGxNR(i, yll1s), dlg4i2, yll1s, null, dlg4i, 0, false, XcKdE5p6S.LyrUgTu, new LayoutWeightElement(1.0f, true), a9wpCYS2, (i3 & 896) | 12607536, Token.ASSIGN_MOD);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new dFDrTw0(str, i, yll1s, Ads_z, dlg4i, dlg4i2, i2);
        }
    }

    public static final void f6rOkeW(final clnTCv2M clntcv2m, final wrznDVW wrzndvw, final fGWhN fgwhn, final eLs9D els9d, final dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-576315683);
        int i2 = 4;
        int i3 = i | (a9wpCYS2.HFMOOd6dn(clntcv2m) ? 4 : 2) | (a9wpCYS2.ADIKda(wrzndvw) ? 32 : 16) | (a9wpCYS2.ADIKda(fgwhn) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(els9d) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            List list = els9d.whjgU;
            if (list.size() >= 8) {
                a9wpCYS2.rinpGNjq6(-2036032452);
                PoseTrack_SOH0xex.whjgU(clntcv2m.nk5V1(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS.VqSO4Lt(false);
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                    return;
                }
                final int i4 = 0;
                hZG6iE9 = new HZG6iE9(clntcv2m, wrzndvw, fgwhn, els9d, dlg4i, i, i4) { // from class: tNh0qx
                    public final /* synthetic */ clnTCv2M AAWjF6fH;
                    public final /* synthetic */ int ADIKda;
                    public final /* synthetic */ fGWhN ETXmI;
                    public final /* synthetic */ dLG4I LyrUgTu;
                    public final /* synthetic */ wrznDVW QVd7WzeM;
                    public final /* synthetic */ eLs9D yzolvGg;

                    {
                        this.ADIKda = i4;
                    }

                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.ADIKda;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj, YjE2wtb22);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj, YjE2wtb23);
                                break;
                        }
                        return rHta768t;
                    }
                };
            } else {
                a9wpCYS2.rinpGNjq6(-2046435835);
                a9wpCYS2.VqSO4Lt(false);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((eNP8ABdjK) obj).f6rOkeW == a5hMyo.PARAM) {
                        arrayList.add(obj);
                    }
                }
                HashSet hashSet = new HashSet();
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    String str = ((eNP8ABdjK) obj2).whjgU;
                    if (str != null) {
                        hashSet.add(str);
                    }
                }
                HashSet hashSet2 = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet2.add(((eNP8ABdjK) it.next()).f6rOkeW);
                }
                ArrayList arrayList2 = new ArrayList();
                eCD0vO1o ecd0vo1o = wrzndvw.VqSO4Lt;
                String str2 = null;
                List<fGWhN> list2 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
                if (list2 == null) {
                    list2 = iSrlW8ZYG.ADIKda;
                }
                for (fGWhN fgwhn2 : list2) {
                    String str3 = fgwhn2.f6rOkeW;
                    String str4 = fgwhn2.f6rOkeW;
                    if (!EffectDef_kpF3wsvz.efpUr(str3, fgwhn.f6rOkeW) && !hashSet.contains(str4)) {
                        arrayList2.add(new DataModel_yluye(fgwhn2.whjgU, new eNP8ABdjK(a5hMyo.PARAM, str4, i2)));
                    }
                }
                Iterator it2 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(a5hMyo.MOVE_X, clntcv2m.EqMcJppq()), new DataModel_yluye(a5hMyo.MOVE_Y, clntcv2m.oPX98s()), new DataModel_yluye(a5hMyo.ROTATE, clntcv2m.getRotation())).iterator();
                while (true) {
                    int i6 = 6;
                    if (!it2.hasNext()) {
                        break;
                    }
                    DataModel_yluye yluyeVar = (DataModel_yluye) it2.next();
                    a5hMyo a5hmyo = (a5hMyo) yluyeVar.ADIKda;
                    String str5 = (String) yluyeVar.AAWjF6fH;
                    if (!hashSet2.contains(a5hmyo)) {
                        arrayList2.add(new DataModel_yluye(str5, new eNP8ABdjK(a5hmyo, str2, i6)));
                    }
                }
                if (arrayList2.isEmpty()) {
                    v1apS = a9wpCYS2.v1apS();
                    if (v1apS == null) {
                        return;
                    }
                    final int i7 = 1;
                    hZG6iE9 = new HZG6iE9(clntcv2m, wrzndvw, fgwhn, els9d, dlg4i, i, i7) { // from class: tNh0qx
                        public final /* synthetic */ clnTCv2M AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ fGWhN ETXmI;
                        public final /* synthetic */ dLG4I LyrUgTu;
                        public final /* synthetic */ wrznDVW QVd7WzeM;
                        public final /* synthetic */ eLs9D yzolvGg;

                        {
                            this.ADIKda = i7;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj3, Object obj22) {
                            int UI_i52 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (UI_i52) {
                                case 0:
                                    ((Integer) obj22).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                    PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                                    break;
                                case 1:
                                    ((Integer) obj22).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                    PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                                    break;
                                default:
                                    ((Integer) obj22).getClass();
                                    int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                                    PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb23);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                } else {
                    String dh902MtP9 = clntcv2m.dh902MtP9();
                    long j = XcKdE5p6S.nxY6Wnl;
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    PoseTrack_SOH0xex.whjgU(dh902MtP9, MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx1, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), j, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597872, 0, 262056);
                    a9wpCYS2 = a9wpCYS;
                    int Ads_i8 = 3;
                    byte Ads_b = 0;
                    float f = 6.0f;
                    uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(Ads_i8, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                    a9wpCYS2.rinpGNjq6(-1047704594);
                    ArrayList krCyMP = BVWVeKmIb.krCyMP(arrayList2, 3);
                    int size2 = krCyMP.size();
                    int UI_i9 = 0;
                    while (UI_i9 < size2) {
                        int i10 = UI_i9 + 1;
                        List list3 = (List) krCyMP.get(UI_i9);
                        float f2 = 1.0f;
                        xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                        wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(f, true, new EffectDef_bnwYWoiN(Ads_i8, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        int i11 = Ads_i8;
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi2);
                        }
                        Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS2, hnbcH2, aeKBw8qF.ul9uLJUM, -1655477143, list3);
                        while (qLct9R1Ik.hasNext()) {
                            DataModel_yluye yluyeVar2 = (DataModel_yluye) qLct9R1Ik.next();
                            String str6 = (String) yluyeVar2.ADIKda;
                            eNP8ABdjK enp8abdjk = (eNP8ABdjK) yluyeVar2.AAWjF6fH;
                            int i12 = size2;
                            PKZt48 udFZ2CUi = EffectDef_a21.udFZ2CUi();
                            long j2 = XcKdE5p6S.LjzdkTaiR;
                            if (f2 <= 0.0d) {
                                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                            }
                            ArrayList arrayList3 = krCyMP;
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(f2 > Float.MAX_VALUE ? Float.MAX_VALUE : f2, true);
                            boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(enp8abdjk);
                            Object NypfFTf = a9wpCYS2.NypfFTf();
                            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                                NypfFTf = new NjTMcn(11, dlg4i, enp8abdjk);
                                a9wpCYS2.IlzY9q(NypfFTf);
                            }
                            EffectDef_a21.LjzdkTaiR(str6, udFZ2CUi, true, j2, layoutWeightElement, (OeH2scV0n) NypfFTf, a9wpCYS2, 3456, 0);
                            f2 = f2;
                            krCyMP = arrayList3;
                            size2 = i12;
                            list3 = list3;
                        }
                        ArrayList arrayList4 = krCyMP;
                        int i13 = size2;
                        float f3 = f2;
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.rinpGNjq6(-1655469699);
                        int size3 = 3 - list3.size();
                        for (int i14 = 0; i14 < size3; i14++) {
                            if (f3 <= 0.0d) {
                                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                            }
                            wu3fxQOM.f6rOkeW(new LayoutWeightElement(f3 > Float.MAX_VALUE ? Float.MAX_VALUE : f3, true), a9wpCYS2, 0);
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2.VqSO4Lt(true);
                        UI_i9 = i10;
                        Ads_i8 = i11;
                        krCyMP = arrayList4;
                        size2 = i13;
                        f = 6.0f;
                    }
                    a9wpCYS2.VqSO4Lt(false);
                    a9wpCYS2.VqSO4Lt(true);
                }
            }
            v1apS.ul9uLJUM = hZG6iE9;
        }
        a9wpCYS2.VIhQS3();
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final int i15 = 2;
            hZG6iE9 = new HZG6iE9(clntcv2m, wrzndvw, fgwhn, els9d, dlg4i, i, i15) { // from class: tNh0qx
                public final /* synthetic */ clnTCv2M AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ fGWhN ETXmI;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ wrznDVW QVd7WzeM;
                public final /* synthetic */ eLs9D yzolvGg;

                {
                    this.ADIKda = i15;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj22) {
                    int UI_i52 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                            PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                            break;
                        case 1:
                            ((Integer) obj22).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                            PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb22);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int YjE2wtb23 = PoseTrack_m6rBuRHqC.YjE2wtb2(24577);
                            PoseTrack_ATPsxy9L.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (PoseTrack_A9wpCYS) obj3, YjE2wtb23);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static DataModel_yluye j8bBm6Bc(m9fuUr m9fuur, float f, float f2, float f3, float f4, b828m b828mVar, float f5) {
        m9fuur.getClass();
        float[] fArr = {f3 - (efpUr(m9fuur.HFMOOd6dn, f, b828mVar != null ? Float.valueOf(b828mVar.f6rOkeW) : null) + m9fuur.f6rOkeW), f4 - (efpUr(m9fuur.pCMOplmOO, f2, b828mVar != null ? Float.valueOf(b828mVar.whjgU) : null) + m9fuur.whjgU), (m9fuur.ADIKda + (b828mVar != null ? b828mVar.ezDzCv6 : 0.0f)) - f5};
        lfEweIeJ(fArr, m9fuur);
        float f6 = m9fuur.ezDzCv6;
        if (f6 == TimelineKeyframeEngine.ezDzCv6) {
            f6 = 1.0E-4f;
        }
        float UI_f7 = m9fuur.ul9uLJUM;
        return new DataModel_yluye(Float.valueOf(fArr[0] / f6), Float.valueOf(fArr[1] / (UI_f7 != TimelineKeyframeEngine.ezDzCv6 ? UI_f7 : 1.0E-4f)));
    }

    public static void jFnKp(int i, int i2) {
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(NypfFTf(i, i2, "index"));
        }
    }

    public static final p8Co9j kYyJL6z(float f, ArrayList arrayList, float f2, float f3) {
        m9fuUr m9fuur = new m9fuUr(f2, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1596);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m9fuur = ((gxyqcTMAJ) obj).ezDzCv6(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null);
        }
        return new p8Co9j(m9fuur.f6rOkeW, m9fuur.whjgU, -m9fuur.ADIKda);
    }

    public static final void l844Z(AdiWBdA adiWBdA, wrznDVW wrzndvw, fGWhN fgwhn, bcOBOeMNL bcoboemnl, eLs9D els9d) {
        if (((eLs9D) bcoboemnl.getValue()) == null && EffectDef_kpF3wsvz.efpUr(els9d, new eLs9D())) {
            els9d = null;
        }
        if (EffectDef_kpF3wsvz.efpUr(els9d, (eLs9D) bcoboemnl.getValue())) {
            return;
        }
        bcoboemnl.setValue(els9d);
        String str = wrzndvw.f6rOkeW;
        String str2 = fgwhn.f6rOkeW;
        PoseTrack_XWtVkYo xWtVkYo = new PoseTrack_XWtVkYo(15, els9d);
        adiWBdA.getClass();
        str.getClass();
        str2.getClass();
        adiWBdA.whjgU(str, str2, new Graphics_HFC7p(adiWBdA, 7, xWtVkYo));
    }

    public static void lfEweIeJ(float[] fArr, m9fuUr m9fuur) {
        double radians = Math.toRadians(-m9fuur.l844Z);
        if (radians != 0.0d) {
            float cos = (float) Math.cos(radians);
            float sin = (float) Math.sin(radians);
            float f = fArr[0];
            float f2 = fArr[1];
            fArr[0] = (f * cos) - (f2 * sin);
            fArr[1] = (f2 * cos) + (f * sin);
        }
        double radians2 = Math.toRadians(-m9fuur.QVd7WzeM);
        if (radians2 != 0.0d) {
            float cos2 = (float) Math.cos(radians2);
            float sin2 = (float) Math.sin(radians2);
            float f3 = fArr[0];
            float f4 = fArr[2];
            fArr[0] = (f4 * sin2) + (f3 * cos2);
            fArr[2] = (f4 * cos2) + ((-f3) * sin2);
        }
        double radians3 = Math.toRadians(-m9fuur.AAWjF6fH);
        if (radians3 == 0.0d) {
            return;
        }
        float cos3 = (float) Math.cos(radians3);
        float sin3 = (float) Math.sin(radians3);
        float f5 = fArr[1];
        float f6 = fArr[2];
        fArr[1] = (f5 * cos3) - (f6 * sin3);
        fArr[2] = (f6 * cos3) + (f5 * sin3);
    }

    public static void nATouEU(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }

    public static String nRQYckxJL(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("Unknown content digest algorthm: ", i, new StringBuilder(String.valueOf(i).length() + 33)));
        return null;
    }

    public static double[] nccOKIk2y(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[9];
        for (int i = 0; i < 3; i++) {
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = i * 3;
                dArr3[i3 + i2] = (dArr[i3 + 2] * dArr2[i2 + 6]) + (dArr[i3 + 1] * dArr2[i2 + 3]) + (dArr[i3] * dArr2[i2]);
            }
        }
        return dArr3;
    }

    public static void nxY6Wnl(int i, int i2) {
        String rDKpR1;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                rDKpR1 = EffectDef_SzY3wFc.rDKpR1("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("negative size: ", i2, new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                rDKpR1 = EffectDef_SzY3wFc.rDKpR1("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(rDKpR1);
        }
    }

    public static ByteBuffer oi1me3gJ(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < 4) {
            int remaining = byteBuffer.remaining();
            Analytics_hLre3N.ETXmI(H6OWkXZ5h.wZgCypW("Remaining buffer too short to contain length Ads_of length-prefixed field. Remaining: ", remaining, new StringBuilder(String.valueOf(remaining).length() + 82)));
            return null;
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            Analytics_hLre3N.wZgCypW("Negative length");
            return null;
        }
        if (i <= byteBuffer.remaining()) {
            return CaRhJh1(byteBuffer, i);
        }
        int remaining2 = byteBuffer.remaining();
        Analytics_hLre3N.ETXmI(x81uH1X.pCMOplmOO(i, remaining2, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ", new StringBuilder(String.valueOf(i).length() + 79 + String.valueOf(remaining2).length())));
        return null;
    }

    public static String pCMOplmOO(List list) {
        int read;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
        byte[] bArr = new byte[8192];
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FileInputStream fileInputStream = new FileInputStream((File) it.next());
            do {
                try {
                    read = fileInputStream.read(bArr);
                    if (read > 0) {
                        messageDigest.update(bArr, 0, read);
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } while (read != -1);
            fileInputStream.close();
        }
        return Base64.encodeToString(messageDigest.digest(), 11);
    }

    public static final float qLct9R1Ik(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = TimelineKeyframeEngine.ezDzCv6;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final void rDKpR1(TOx3m tOx3m, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, float[] fArr, float f) {
        float[] fArr2;
        float[] fArr3 = tOx3m.f6rOkeW;
        int i = 1;
        while (true) {
            fArr2 = tOx3m.ezDzCv6;
            if (i >= fArr3.length - 1 || fArr2[i] >= f) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i - 1;
        float f2 = fArr2[i2];
        float f3 = fArr2[i];
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        if (f3 > f2) {
            f4 = EffectDef_p54LN8d.j8bBm6Bc((f - f2) / (f3 - f2), TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        float f5 = fArr3[i2];
        arrayList.add(Float.valueOf(((fArr3[i] - f5) * f4) + f5));
        float[] fArr4 = tOx3m.whjgU;
        float f6 = fArr4[i2];
        arrayList2.add(Float.valueOf(((fArr4[i] - f6) * f4) + f6));
        float UI_f7 = fArr[i2];
        arrayList3.add(Float.valueOf(((fArr[i] - UI_f7) * f4) + UI_f7));
    }

    public static InvocationHandler rGxYDgGQl() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                MLInfer_w0AmcI.wZgCypW(e);
                return null;
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static void rinpGNjq6(String str, boolean Ads_z) {
        if (Ads_z) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux(str);
    }

    public static double[] rj2oTU(float f, float f2, float f3) {
        double radians = Math.toRadians(f);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double radians2 = Math.toRadians(f2);
        double cos2 = Math.cos(radians2);
        double sin2 = Math.sin(radians2);
        double radians3 = Math.toRadians(f3);
        double cos3 = Math.cos(radians3);
        double sin3 = Math.sin(radians3);
        double d = cos3 * sin2;
        double d2 = (d * sin) - (sin3 * cos);
        double d3 = (sin3 * sin) + (d * cos);
        double d4 = sin3 * cos2;
        double d5 = sin3 * sin2;
        return new double[]{cos3 * cos2, d2, d3, d4, (cos3 * cos) + (d5 * sin), (d5 * cos) - (cos3 * sin), -sin2, sin * cos2, cos2 * cos};
    }

    public static void tGbU5au(Object obj, String str) {
        if (obj != null) {
            return;
        }
        Analytics_hLre3N.HFMOOd6dn(str);
    }

    public static m9fuUr u7AVZt5(m9fuUr m9fuur, float f, float f2) {
        m9fuur.getClass();
        float[] fArr = {m9fuur.ezDzCv6 * f, m9fuur.ul9uLJUM * f2, TimelineKeyframeEngine.ezDzCv6};
        JDp16(fArr, m9fuur);
        return new m9fuUr((f + m9fuur.f6rOkeW) - fArr[0], (f2 + m9fuur.whjgU) - fArr[1], m9fuur.ezDzCv6, m9fuur.ul9uLJUM, m9fuur.l844Z, m9fuur.ADIKda + fArr[2], m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        r11 = VIhQS3(UI_r6);
        r12 = VIhQS3(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r11 == 1) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (r12 == 1) goto L141;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X509Certificate[] udFZ2CUi(ByteBuffer byteBuffer, HashMap hashMap, CertificateFactory certificateFactory) {
        String str;
        Pair create;
        ByteBuffer oi1me3gJ = oi1me3gJ(byteBuffer);
        ByteBuffer oi1me3gJ2 = oi1me3gJ(byteBuffer);
        byte[] M2b6zB = M2b6zB(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i = -1;
        int i2 = 0;
        while (oi1me3gJ2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer oi1me3gJ3 = oi1me3gJ(oi1me3gJ2);
                if (oi1me3gJ3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i3 = oi1me3gJ3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 != 513 && i3 != 514 && i3 != 769) {
                    switch (i3) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                bArr2 = M2b6zB(oi1me3gJ3);
                i = i3;
            } catch (IOException e) {
                e = e;
                throw new SecurityException(H6OWkXZ5h.wZgCypW("Failed to parse signature record #", i2, new StringBuilder(String.valueOf(i2).length() + 34)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException(H6OWkXZ5h.wZgCypW("Failed to parse signature record #", i2, new StringBuilder(String.valueOf(i2).length() + 34)), e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i == 513 || i == 514) {
            str = "EC";
        } else if (i != 769) {
            switch (i) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    Analytics_hLre3N.wZgCypW("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i == 513) {
            create = Pair.create("SHA256withECDSA", null);
        } else if (i == 514) {
            create = Pair.create("SHA512withECDSA", null);
        } else if (i != 769) {
            switch (i) {
                case 257:
                    create = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    create = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    create = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    create = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    Analytics_hLre3N.wZgCypW("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                    return null;
            }
        } else {
            create = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) create.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) create.second;
        try {
            PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(M2b6zB));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(generatePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(oi1me3gJ);
            if (!signature.verify(bArr2)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            oi1me3gJ.clear();
            ByteBuffer oi1me3gJ4 = oi1me3gJ(oi1me3gJ);
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (oi1me3gJ4.hasRemaining()) {
                i4++;
                try {
                    ByteBuffer oi1me3gJ5 = oi1me3gJ(oi1me3gJ4);
                    if (oi1me3gJ5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i5 = oi1me3gJ5.getInt();
                    arrayList2.add(Integer.valueOf(i5));
                    if (i5 == i) {
                        bArr = M2b6zB(oi1me3gJ5);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new IOException(H6OWkXZ5h.wZgCypW("Failed to parse digest record #", i4, new StringBuilder(String.valueOf(i4).length() + 31)), e);
                } catch (BufferUnderflowException e4) {
                    e = e4;
                    throw new IOException(H6OWkXZ5h.wZgCypW("Failed to parse digest record #", i4, new StringBuilder(String.valueOf(i4).length() + 31)), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int VIhQS3 = VIhQS3(i);
            byte[] bArr3 = (byte[]) hashMap.put(Integer.valueOf(VIhQS3), bArr);
            if (bArr3 != null && !MessageDigest.isEqual(bArr3, bArr)) {
                throw new SecurityException(nRQYckxJL(VIhQS3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer oi1me3gJ6 = oi1me3gJ(oi1me3gJ);
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (oi1me3gJ6.hasRemaining()) {
                i6++;
                byte[] M2b6zB2 = M2b6zB(oi1me3gJ6);
                try {
                    arrayList3.add(new d0((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(M2b6zB2)), M2b6zB2));
                } catch (CertificateException e5) {
                    throw new SecurityException(H6OWkXZ5h.wZgCypW("Failed to decode certificate #", i6, new StringBuilder(String.valueOf(i6).length() + 30)), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(M2b6zB, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException PoseTrack_e6) {
            e = PoseTrack_e6;
            throw new SecurityException(lwH0w.LyrUgTu("Failed to verify ", str2, " signature", new StringBuilder(String.valueOf(str2).length() + 27)), e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException(lwH0w.LyrUgTu("Failed to verify ", str2, " signature", new StringBuilder(String.valueOf(str2).length() + 27)), e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException(lwH0w.LyrUgTu("Failed to verify ", str2, " signature", new StringBuilder(String.valueOf(str2).length() + 27)), e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException(lwH0w.LyrUgTu("Failed to verify ", str2, " signature", new StringBuilder(String.valueOf(str2).length() + 27)), e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException(lwH0w.LyrUgTu("Failed to verify ", str2, " signature", new StringBuilder(String.valueOf(str2).length() + 27)), e);
        }
    }

    public static final void ul9uLJUM(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, wrznDVW wrzndvw, fGWhN fgwhn, PoseTrack_A9wpCYS a9wpCYS, int i) {
        bcOBOeMNL bcoboemnl;
        Object qenqfz4;
        AdiWBdA adiWBdA;
        wrznDVW wrzndvw2;
        bcOBOeMNL bcoboemnl2;
        fGWhN fgwhn2 = fgwhn;
        eLs9D els9d = fgwhn2.pCMOplmOO;
        a9wpCYS.tGbU5au(-268620455);
        int i2 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(fgwhn2) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(gkvO8DQb) | ((i2 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn || NypfFTf == ss1Var) {
                NypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            AdiWBdA adiWBdA2 = (AdiWBdA) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(els9d);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(els9d == null ? new eLs9D() : els9d);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf3;
            boolean ADIKda = a9wpCYS.ADIKda(fgwhn2);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf4 == ss1Var) {
                bcoboemnl = bcoboemnl4;
                VHWC9g vHWC9g = new VHWC9g(fgwhn2, bcoboemnl3, bcoboemnl, null, 2);
                a9wpCYS.IlzY9q(vHWC9g);
                NypfFTf4 = vHWC9g;
            } else {
                bcoboemnl = bcoboemnl4;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf4, els9d);
            eLs9D els9d2 = (eLs9D) bcoboemnl.getValue();
            boolean ADIKda2 = a9wpCYS.ADIKda(adiWBdA2) | a9wpCYS.ADIKda(wrzndvw) | a9wpCYS.ADIKda(fgwhn2);
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf5 == ss1Var) {
                bcOBOeMNL bcoboemnl5 = bcoboemnl;
                adiWBdA = adiWBdA2;
                qenqfz4 = new PoseTrack_qenqFZ4(bcoboemnl5, bcoboemnl3, adiWBdA, wrzndvw, fgwhn2, (Skjdi) null, 13);
                bcoboemnl = bcoboemnl5;
                wrzndvw2 = wrzndvw;
                bcoboemnl2 = bcoboemnl3;
                fgwhn2 = fgwhn2;
                a9wpCYS.IlzY9q(qenqfz4);
            } else {
                wrzndvw2 = wrzndvw;
                qenqfz4 = NypfFTf5;
                bcoboemnl2 = bcoboemnl3;
                adiWBdA = adiWBdA2;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) qenqfz4, els9d2);
            dBb5moj UgSSdblux = PoseTrack_rfFmAGly.UgSSdblux(6, 2, a9wpCYS);
            long j = XcKdE5p6S.LyrUgTu;
            tjvwl ezDzCv6 = kw71SC.ezDzCv6(16.0f, 16.0f, 12);
            boolean ADIKda3 = a9wpCYS.ADIKda(adiWBdA) | a9wpCYS.ADIKda(wrzndvw2) | a9wpCYS.ADIKda(fgwhn2) | a9wpCYS.ADIKda(gkvO8DQb);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf6 == ss1Var) {
                AdiWBdA adiWBdA3 = adiWBdA;
                wrznDVW wrzndvw3 = wrzndvw2;
                bcOBOeMNL bcoboemnl6 = bcoboemnl;
                LMY0lHDq lMY0lHDq = new LMY0lHDq(gkvO8DQb, bcoboemnl6, adiWBdA3, wrzndvw3, fgwhn2, bcoboemnl2);
                bcoboemnl = bcoboemnl6;
                a9wpCYS.IlzY9q(lMY0lHDq);
                NypfFTf6 = lMY0lHDq;
            }
            PoseTrack_rfFmAGly.f6rOkeW((OeH2scV0n) NypfFTf6, null, UgSSdblux, TimelineKeyframeEngine.ezDzCv6, false, ezDzCv6, j, 0L, 0L, Timeline_xc1.f6rOkeW, null, null, EffectDef_ahYTF0COw.ABtCvv(-1883863493, new PoseTrack_DVVBRCex(clntcv2m, wrzndvw, fgwhn, bcoboemnl, 5), a9wpCYS), a9wpCYS, 1572864, 7066);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new R9qz2(wcEWMG, gkvO8DQb, wrzndvw, fgwhn, i, 3);
        }
    }

    public static final Object v1apS(ve0l8Zy8R ve0l8zy8r, y2rNGlqb y2rnglqb) {
        Object HFMOOd6dn = ve0l8zy8r.ADIKda.HFMOOd6dn(y2rnglqb);
        if (HFMOOd6dn == null) {
            return null;
        }
        return HFMOOd6dn;
    }

    public static int vm8bbaTX(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW("Unknown content digest algorthm: ", i, new StringBuilder(String.valueOf(i).length() + 33)));
        return 0;
    }

    public static void vnhhF08tq(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? NypfFTf(i, i3, "start index") : (i2 < 0 || i2 > i3) ? NypfFTf(i2, i3, "end index") : PoseTrack_uoUWWh.qLct9R1Ik("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void w1oFEcp8(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? EdgpIq(i, i3, "start index") : (i2 < 0 || i2 > i3) ? EdgpIq(i2, i3, "end index") : EffectDef_SzY3wFc.rDKpR1("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        r4 = O6GpiiET(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final m9fuUr wDcZsq(HashMap hashMap, Map map, HashSet hashSet, aCbh91Rx acbh91rx, aCbh91Rx acbh91rx2, aCbh91Rx acbh91rx3, aCbh91Rx acbh91rx4, String str, int i) {
        dLG4I dlg4i;
        aCbh91Rx acbh91rx5;
        m9fuUr m9fuur = (m9fuUr) hashMap.get(str);
        if (m9fuur != null) {
            return m9fuur;
        }
        m9fuUr m9fuur2 = (m9fuUr) map.get(str);
        m9fuUr m9fuur3 = null;
        if (m9fuur2 == null) {
            return null;
        }
        if (i >= 32 || !hashSet.add(str)) {
            return m9fuur2;
        }
        try {
            String str2 = (String) acbh91rx.invoke(str);
            boolean Ads_z = true;
            if (str2 == null || str2.equals(str)) {
                dlg4i = acbh91rx2;
                acbh91rx5 = acbh91rx3;
            } else {
                acbh91rx5 = acbh91rx3;
                dlg4i = acbh91rx2;
                m9fuur3 = wDcZsq(hashMap, map, hashSet, acbh91rx, acbh91rx2, acbh91rx5, acbh91rx4, str2, i + 1);
            }
            if (m9fuur3 != null) {
                str2.getClass();
                DataModel_yluye yluyeVar = (DataModel_yluye) dlg4i.invoke(str2);
                float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
                float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                DataModel_yluye yluyeVar2 = (DataModel_yluye) dlg4i.invoke(str);
                float floatValue3 = ((Number) yluyeVar2.ADIKda).floatValue();
                float floatValue4 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                if (!((Boolean) acbh91rx5.invoke(str2)).booleanValue() && !((Boolean) acbh91rx5.invoke(str)).booleanValue()) {
                    Ads_z = false;
                }
                b828m b828mVar = (b828m) acbh91rx4.invoke(str2);
                if (Ads_z && b828mVar != null && b828mVar.ezDzCv6 != TimelineKeyframeEngine.ezDzCv6) {
                    b828mVar = new b828m(b828mVar.f6rOkeW, b828mVar.whjgU, TimelineKeyframeEngine.ezDzCv6);
                }
                m9fuur2 = wZgCypW(m9fuur3, floatValue, floatValue2, m9fuur2, floatValue3, floatValue4, b828mVar, (b828m) acbh91rx4.invoke(str), 1.0f);
            }
            hashMap.put(str, m9fuur2);
            hashSet.remove(str);
            return m9fuur2;
        } catch (Throwable th) {
            hashSet.remove(str);
            throw th;
        }
    }

    public static final void wG8XtF(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            C7CkTP.f6rOkeW("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int Ads_i8 = 0; Ads_i8 < i3; Ads_i8++) {
            fArr6[Ads_i8] = new float[i3];
        }
        int UI_i9 = 0;
        while (UI_i9 < i3) {
            float[] fArr7 = fArr5[UI_i9];
            vgE25n5N.A05T2PMh(fArr4[UI_i9], fArr7, 0, 0, i);
            for (int i10 = 0; i10 < UI_i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float qLct9R1Ik = qLct9R1Ik(fArr7, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr8[i11] * qLct9R1Ik);
                }
            }
            float sqrt = (float) Math.sqrt(qLct9R1Ik(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f = 1.0f / sqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr9 = fArr6[UI_i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < UI_i9 ? TimelineKeyframeEngine.ezDzCv6 : qLct9R1Ik(fArr7, fArr4[i13]);
                i13++;
            }
            UI_i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float qLct9R1Ik2 = qLct9R1Ik(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    qLct9R1Ik2 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = qLct9R1Ik2 / fArr10[i14];
        }
    }

    public static m9fuUr wZgCypW(m9fuUr m9fuur, float f, float f2, m9fuUr m9fuur2, float f3, float f4, b828m b828mVar, b828m b828mVar2, float f5) {
        char c;
        boolean Ads_z;
        float[] fArr;
        m9fuur.getClass();
        float f6 = m9fuur.ul9uLJUM;
        float UI_f7 = m9fuur.ezDzCv6;
        m9fuur2.getClass();
        float f8 = m9fuur2.l844Z;
        float efpUr = efpUr(m9fuur2.HFMOOd6dn, f3, b828mVar2 != null ? Float.valueOf(b828mVar2.f6rOkeW) : null);
        float efpUr2 = efpUr(m9fuur2.pCMOplmOO, f4, b828mVar2 != null ? Float.valueOf(b828mVar2.whjgU) : null);
        float Ads_f9 = b828mVar2 != null ? b828mVar2.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6;
        float[] fArr2 = {(m9fuur2.f6rOkeW + efpUr) * UI_f7, (m9fuur2.whjgU + efpUr2) * f6, (-(m9fuur2.ADIKda + Ads_f9)) * f5};
        JDp16(fArr2, m9fuur);
        float f10 = m9fuur.AAWjF6fH;
        float f11 = m9fuur.l844Z;
        float f12 = m9fuur.QVd7WzeM;
        if (f10 == TimelineKeyframeEngine.ezDzCv6 && f12 == TimelineKeyframeEngine.ezDzCv6) {
            c = 1;
            Ads_z = false;
        } else {
            c = 1;
            Ads_z = true;
        }
        float f13 = m9fuur2.QVd7WzeM;
        float f14 = m9fuur2.AAWjF6fH;
        char c2 = (f8 == TimelineKeyframeEngine.ezDzCv6 && f14 == TimelineKeyframeEngine.ezDzCv6 && f13 == TimelineKeyframeEngine.ezDzCv6) ? (char) 0 : c;
        if (!Ads_z || c2 == 0) {
            float f15 = f11 + f8;
            fArr = new float[3];
            fArr[0] = f10 + f14;
            fArr[c] = f12 + f13;
            fArr[2] = f15;
        } else {
            fArr = VqSO4Lt(nccOKIk2y(rj2oTU(f10, f12, f11), rj2oTU(f14, f13, f8)));
        }
        return m9fuUr.f6rOkeW(m9fuur2, ((efpUr(m9fuur.HFMOOd6dn, f, b828mVar != null ? Float.valueOf(b828mVar.f6rOkeW) : null) + m9fuur.f6rOkeW) + fArr2[0]) - efpUr, ((efpUr(m9fuur.pCMOplmOO, f2, b828mVar != null ? Float.valueOf(b828mVar.whjgU) : null) + m9fuur.whjgU) + fArr2[c]) - efpUr2, UI_f7 * m9fuur2.ezDzCv6, f6 * m9fuur2.ul9uLJUM, fArr[2], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((m9fuur.ADIKda + (b828mVar != null ? b828mVar.ezDzCv6 : 0.0f)) - fArr2[2]) - Ads_f9, fArr[0], fArr[c], 224);
    }

    public static final void whjgU(String str, float f, boolean Ads_z, String str2, dLG4I dlg4i, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str3;
        String str4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1153166855);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS2.HFMOOd6dn(str2) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 AAWjF6fH = K1RHrz.AAWjF6fH(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 36.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, AAWjF6fH);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int i3 = i2 & 14;
            AudioDecodeAAC_Merged.pCMOplmOO(str, K1RHrz.rj2oTU(ag92vGOx1, 104.0f), Ads_z ? XcKdE5p6S.IexGxNR : XcKdE5p6S.NypfFTf, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i3 | 27696, 992);
            a9wpCYS2 = a9wpCYS;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Math.abs(f) <= Float.MAX_VALUE ? ModelVideoImportPipeline.JYycKj(f) : 100, -500, 500);
            boolean z2 = (i2 & 57344) == 16384;
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z2 || NypfFTf == ss1Var) {
                NypfFTf = new iQi7puyI(dlg4i, 20);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            dLG4I dlg4i2 = (dLG4I) NypfFTf;
            yLL1s yll1s = new yLL1s(-500, 500, 1);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new kyv9TVr(25);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_sZJ9jWcP.f6rOkeW(Nz1TwXGk, dlg4i2, yll1s, null, (dLG4I) NypfFTf2, 0, false, XcKdE5p6S.LyrUgTu, new LayoutWeightElement(1.0f, true), a9wpCYS2, 12607488, Token.ASSIGN_MOD);
            str3 = str;
            xxxBs8 HFMOOd6dn = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 32.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.qLct9R1Ik, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15);
            boolean z3 = (i3 == 4) | ((i2 & 7168) == 2048);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (z3 || NypfFTf3 == ss1Var) {
                str4 = str2;
                NypfFTf3 = new QWMqfsBp(str4, str3, 2);
                a9wpCYS2.IlzY9q(NypfFTf3);
            } else {
                str4 = str2;
            }
            xxxBs8 f6rOkeW2 = PoseTrack_JJERC.f6rOkeW(HFMOOd6dn, false, (dLG4I) NypfFTf3);
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, f6rOkeW2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            PoseTrack_kDhNd.f6rOkeW(EffectDef_vg0.wDcZsq(), null, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str3 = str;
            str4 = str2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new oLz3O9A(str3, f, Ads_z, str4, dlg4i, oeH2scV0n, i);
        }
    }

    public static final long yzolvGg(int i, long j) {
        int i2 = daAp3zg.ezDzCv6;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : HFMOOd6dn(i4, i);
    }
}
