package defpackage;

import android.os.SystemClock;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public final class Net_ds extends cs {
    public static final Set LyrUgTu = Collections.synchronizedSet(new HashSet());
    public static final DecimalFormat wZgCypW = new DecimalFormat("#,###");
    public File ETXmI;
    public boolean yzolvGg;

    @Override // defpackage.cs
    public final void VqSO4Lt() {
        this.yzolvGg = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x03e3, code lost:
    
        r8 = r3;
        r22 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03e7, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03ef, code lost:
    
        if (defpackage.s90.AAWjF6fH(3) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03f1, code lost:
    
        r1 = r10.format(r0);
        r4 = new java.lang.StringBuilder((java.lang.String.valueOf(r1).length() + 22) + java.lang.String.valueOf(r37).length());
        r4.append("Preloaded ");
        r4.append(r1);
        r4.append(" bytes from ");
        r4.append(r37);
        defpackage.s90.ezDzCv6(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0423, code lost:
    
        r14.setReadable(true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x042c, code lost:
    
        if (r15.isFile() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x042e, code lost:
    
        r15.setLastModified(java.lang.System.currentTimeMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x043a, code lost:
    
        r15.createNewFile();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c8 A[LOOP:0: B:3:0x0022->B:12:0x00c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v20, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // defpackage.cs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean pCMOplmOO(String str) {
        int i;
        File file;
        String str2;
        String str3;
        int i2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        FileOutputStream fileOutputStream;
        String str9;
        HttpURLConnection f6rOkeW;
        int responseCode;
        String str10;
        FileChannel channel;
        ByteBuffer allocate;
        long currentTimeMillis;
        long longValue;
        Object obj;
        long longValue2;
        long j;
        int i3;
        String str11;
        String str12;
        String str13;
        long elapsedRealtime;
        boolean Ads_z;
        ReadableByteChannel readableByteChannel;
        String str14;
        int i4;
        boolean delete;
        Net_ds dsVar = this;
        String str15 = " at ";
        String str16 = "HTTP status code ";
        if (dsVar.ETXmI == null) {
            dsVar.qLct9R1Ik(str, null, "noCacheDir", null);
            return false;
        }
        while (true) {
            File file2 = dsVar.ETXmI;
            if (file2 == null) {
                i = 0;
            } else {
                File[] listFiles = file2.listFiles();
                int length = listFiles.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    int i7 = i5;
                    int Ads_i8 = length;
                    if (!listFiles[i5].getName().endsWith(".done")) {
                        i6++;
                    }
                    i5 = i7 + 1;
                    length = Ads_i8;
                }
                i = i6;
            }
            qc qcVar = PoseTrack_tc.u7AVZt5;
            String str17 = str15;
            g5 g5Var = g5.l844Z;
            String str18 = str16;
            if (i <= ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue()) {
                file = new File(new File(dsVar.ETXmI, pj0.ul9uLJUM(str, "MD5")).getPath());
                File rGxYDgGQl = dsVar.rGxYDgGQl(file);
                if (file.isFile() && rGxYDgGQl.isFile()) {
                    int length2 = (int) file.length();
                    String valueOf = String.valueOf(str);
                    int UI_i9 = s90.whjgU;
                    s90.ezDzCv6("Stream cache hit at ".concat(valueOf));
                    pj0.whjgU.post(new UI_bWaezeV(dsVar, str, file.getAbsolutePath(), length2, 1));
                    return true;
                }
                String valueOf2 = String.valueOf(dsVar.ETXmI.getAbsolutePath());
                String valueOf3 = String.valueOf(str);
                Set set = LyrUgTu;
                String concat = valueOf2.concat(valueOf3);
                synchronized (set) {
                    try {
                        if (set.contains(concat)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
                            sb.append("Stream cache already in progress at ");
                            sb.append(str);
                            String sb2 = sb.toString();
                            int i10 = s90.whjgU;
                            s90.HFMOOd6dn(sb2);
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), "inProgress", null);
                            return false;
                        }
                        set.add(concat);
                        try {
                            str3 = "error";
                        } catch (IOException | RuntimeException e) {
                            e = e;
                            str2 = concat;
                            str3 = "error";
                        }
                        try {
                            MLInfer_cn cnVar = MLInfer_cn.nccOKIk2y;
                            Net_uu0 uu0Var = new Net_uu0();
                            uu0Var.ADIKda = cnVar;
                            uu0Var.AAWjF6fH = null;
                            try {
                                f6rOkeW = uu0Var.f6rOkeW(new z81(str, 5));
                                responseCode = f6rOkeW.getResponseCode();
                            } catch (IOException | RuntimeException e2) {
                                e = e2;
                                i2 = 5;
                                str4 = concat;
                                str5 = str3;
                                str6 = str4;
                                str7 = null;
                                str8 = str6;
                                fileOutputStream = null;
                                str9 = str8;
                                if (e instanceof RuntimeException) {
                                }
                                try {
                                    fileOutputStream.close();
                                } catch (IOException | NullPointerException unused) {
                                }
                                if (dsVar.yzolvGg) {
                                }
                                if (file.exists()) {
                                }
                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                LyrUgTu.remove(str9);
                                return false;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            str2 = concat;
                            i2 = 5;
                            str4 = str2;
                            str5 = str3;
                            str6 = str4;
                            str7 = null;
                            str8 = str6;
                            fileOutputStream = null;
                            str9 = str8;
                            if (e instanceof RuntimeException) {
                            }
                            fileOutputStream.close();
                            if (dsVar.yzolvGg) {
                            }
                            if (file.exists()) {
                            }
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                            LyrUgTu.remove(str9);
                            return false;
                        } catch (RuntimeException e4) {
                            e = e4;
                            str2 = concat;
                            i2 = 5;
                            str4 = str2;
                            str5 = str3;
                            str6 = str4;
                            str7 = null;
                            str8 = str6;
                            fileOutputStream = null;
                            str9 = str8;
                            if (e instanceof RuntimeException) {
                            }
                            fileOutputStream.close();
                            if (dsVar.yzolvGg) {
                            }
                            if (file.exists()) {
                            }
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                            LyrUgTu.remove(str9);
                            return false;
                        }
                        if (responseCode >= 400) {
                            String str19 = concat;
                            i2 = 5;
                            try {
                                String num = Integer.toString(responseCode);
                                StringBuilder sb3 = new StringBuilder(String.valueOf(num).length() + 27);
                                sb3.append("HTTP request failed. Code: ");
                                sb3.append(num);
                                str7 = sb3.toString();
                            } catch (IOException | RuntimeException e5) {
                                e = e5;
                                str5 = "badUrl";
                                str6 = str19;
                                str7 = null;
                                str8 = str6;
                                fileOutputStream = null;
                                str9 = str8;
                                if (e instanceof RuntimeException) {
                                }
                                fileOutputStream.close();
                                if (dsVar.yzolvGg) {
                                }
                                if (file.exists()) {
                                }
                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                LyrUgTu.remove(str9);
                                return false;
                            }
                            try {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(responseCode).length() + 21 + String.valueOf(str).length());
                                sb4.append(str18);
                                sb4.append(responseCode);
                                sb4.append(str17);
                                sb4.append(str);
                                throw new IOException(sb4.toString());
                            } catch (IOException | RuntimeException PoseTrack_e6) {
                                e = PoseTrack_e6;
                                str5 = "badUrl";
                                str8 = str19;
                                fileOutputStream = null;
                                str9 = str8;
                                if (e instanceof RuntimeException) {
                                }
                                fileOutputStream.close();
                                if (dsVar.yzolvGg) {
                                }
                                if (file.exists()) {
                                }
                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                LyrUgTu.remove(str9);
                                return false;
                            }
                        }
                        ?? contentLength = f6rOkeW.getContentLength();
                        if (contentLength < 0) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 55);
                            sb5.append("Stream cache aborted, missing content-length header at ");
                            sb5.append(str);
                            String sb6 = sb5.toString();
                            int i11 = s90.whjgU;
                            s90.HFMOOd6dn(sb6);
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), "contentLengthMissing", null);
                            set.remove(concat);
                            return false;
                        }
                        DecimalFormat decimalFormat = wZgCypW;
                        String format = decimalFormat.format((long) contentLength);
                        int intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nccOKIk2y)).intValue();
                        str5 = "File too big for full file cache. Size: ";
                        if (contentLength > intValue) {
                            StringBuilder sb7 = new StringBuilder(String.valueOf(format).length() + 33 + String.valueOf(str).length());
                            sb7.append("Content length ");
                            sb7.append(format);
                            sb7.append(" exceeds limit at ");
                            sb7.append(str);
                            String sb8 = sb7.toString();
                            int i12 = s90.whjgU;
                            s90.HFMOOd6dn(sb8);
                            StringBuilder sb9 = new StringBuilder(String.valueOf(format).length() + 40);
                            sb9.append("File too big for full file cache. Size: ");
                            sb9.append(format);
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), "sizeExceeded", sb9.toString());
                            set.remove(concat);
                            return false;
                        }
                        StringBuilder sb10 = new StringBuilder(String.valueOf(format).length() + 20 + String.valueOf(str).length());
                        sb10.append("Caching ");
                        sb10.append(format);
                        sb10.append(" bytes from ");
                        sb10.append(str);
                        String sb11 = sb10.toString();
                        int i13 = s90.whjgU;
                        s90.ezDzCv6(sb11);
                        ReadableByteChannel newChannel = Channels.newChannel(f6rOkeW.getInputStream());
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            channel = fileOutputStream2.getChannel();
                            allocate = ByteBuffer.allocate(1048576);
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            currentTimeMillis = System.currentTimeMillis();
                            longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.OR3ZV9Ue)).longValue();
                            obj = new Object();
                            longValue2 = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nATouEU)).longValue();
                            j = Long.MIN_VALUE;
                            i3 = 0;
                            str11 = contentLength;
                        } catch (IOException | RuntimeException e7) {
                            e = e7;
                            str10 = concat;
                            i2 = 5;
                        }
                        while (true) {
                            int read = newChannel.read(allocate);
                            if (read < 0) {
                                break;
                            }
                            int i14 = i3 + read;
                            if (i14 <= intValue) {
                                try {
                                    allocate.flip();
                                    while (channel.write(allocate) > 0) {
                                        i2 = 5;
                                        dsVar = this;
                                        intValue = intValue;
                                    }
                                    allocate.clear();
                                    try {
                                        if (System.currentTimeMillis() - currentTimeMillis > 1000 * longValue2) {
                                            str13 = concat;
                                            i2 = 5;
                                            str5 = "downloadTimeout";
                                            String l = Long.toString(longValue2);
                                            StringBuilder sb12 = new StringBuilder(String.valueOf(l).length() + 29);
                                            sb12.append("Timeout exceeded. Limit: ");
                                            sb12.append(l);
                                            sb12.append(" sec");
                                            String sb13 = sb12.toString();
                                            try {
                                                throw new IOException("stream cache time limit exceeded");
                                            } catch (IOException | RuntimeException e8) {
                                                e = e8;
                                                dsVar = this;
                                                str7 = sb13;
                                            }
                                        } else {
                                            if (dsVar.yzolvGg) {
                                                throw new IOException("abort requested");
                                            }
                                            try {
                                                synchronized (obj) {
                                                    try {
                                                        h32.YjE2wtb2.QVd7WzeM.getClass();
                                                        elapsedRealtime = SystemClock.elapsedRealtime();
                                                        if (j + longValue > elapsedRealtime) {
                                                            elapsedRealtime = j;
                                                            Ads_z = false;
                                                        } else {
                                                            Ads_z = true;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        while (true) {
                                                            try {
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (Ads_z) {
                                                    String str20 = concat;
                                                    try {
                                                        String absolutePath = file.getAbsolutePath();
                                                        PtZjJ ptZjJ = pj0.whjgU;
                                                        readableByteChannel = newChannel;
                                                        i2 = 5;
                                                        ?? r5 = str11;
                                                        str10 = str20;
                                                        i4 = intValue;
                                                        try {
                                                            try {
                                                                wr wrVar = new wr(dsVar, str, absolutePath, i14, r5);
                                                                i3 = i14;
                                                                str14 = r5;
                                                                ptZjJ.post(wrVar);
                                                            } catch (RuntimeException e9) {
                                                                e = e9;
                                                                dsVar = this;
                                                                fileOutputStream = fileOutputStream2;
                                                                str5 = str3;
                                                                str7 = null;
                                                                str9 = str10;
                                                                if (e instanceof RuntimeException) {
                                                                }
                                                                fileOutputStream.close();
                                                                if (dsVar.yzolvGg) {
                                                                }
                                                                if (file.exists()) {
                                                                }
                                                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                                                LyrUgTu.remove(str9);
                                                                return false;
                                                            }
                                                        } catch (IOException e10) {
                                                            e = e10;
                                                            dsVar = this;
                                                            fileOutputStream = fileOutputStream2;
                                                            str5 = str3;
                                                            str7 = null;
                                                            str9 = str10;
                                                            if (e instanceof RuntimeException) {
                                                            }
                                                            fileOutputStream.close();
                                                            if (dsVar.yzolvGg) {
                                                            }
                                                            if (file.exists()) {
                                                            }
                                                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                                            LyrUgTu.remove(str9);
                                                            return false;
                                                        }
                                                    } catch (IOException | RuntimeException UI_e11) {
                                                        e = UI_e11;
                                                        str10 = str20;
                                                        i2 = 5;
                                                        dsVar = this;
                                                        fileOutputStream = fileOutputStream2;
                                                        str5 = str3;
                                                        str7 = null;
                                                        str9 = str10;
                                                        if (e instanceof RuntimeException) {
                                                        }
                                                        fileOutputStream.close();
                                                        if (dsVar.yzolvGg) {
                                                        }
                                                        if (file.exists()) {
                                                        }
                                                        dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                                        LyrUgTu.remove(str9);
                                                        return false;
                                                    }
                                                } else {
                                                    readableByteChannel = newChannel;
                                                    str14 = str11;
                                                    i3 = i14;
                                                    i2 = 5;
                                                    str10 = concat;
                                                    i4 = intValue;
                                                }
                                                concat = str10;
                                                newChannel = readableByteChannel;
                                                intValue = i4;
                                                j = elapsedRealtime;
                                                str11 = str14;
                                                dsVar = this;
                                            } catch (IOException e12) {
                                                e = e12;
                                                str10 = concat;
                                                i2 = 5;
                                                dsVar = this;
                                                fileOutputStream = fileOutputStream2;
                                                str5 = str3;
                                                str7 = null;
                                                str9 = str10;
                                                if (e instanceof RuntimeException) {
                                                }
                                                fileOutputStream.close();
                                                if (dsVar.yzolvGg) {
                                                }
                                                if (file.exists()) {
                                                }
                                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                                LyrUgTu.remove(str9);
                                                return false;
                                            } catch (RuntimeException e13) {
                                                e = e13;
                                                str10 = concat;
                                                i2 = 5;
                                                dsVar = this;
                                                fileOutputStream = fileOutputStream2;
                                                str5 = str3;
                                                str7 = null;
                                                str9 = str10;
                                                if (e instanceof RuntimeException) {
                                                }
                                                fileOutputStream.close();
                                                if (dsVar.yzolvGg) {
                                                }
                                                if (file.exists()) {
                                                }
                                                dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                                                LyrUgTu.remove(str9);
                                                return false;
                                            }
                                        }
                                    } catch (IOException | RuntimeException e14) {
                                        e = e14;
                                        str7 = null;
                                        str12 = str11;
                                    }
                                } catch (IOException | RuntimeException e15) {
                                    e = e15;
                                    str10 = concat;
                                }
                            } else {
                                String str21 = concat;
                                i2 = 5;
                                try {
                                    String num2 = Integer.toString(i14);
                                    StringBuilder sb14 = new StringBuilder(String.valueOf(num2).length() + 40);
                                    sb14.append("File too big for full file cache. Size: ");
                                    sb14.append(num2);
                                    String sb15 = sb14.toString();
                                    try {
                                        throw new IOException("stream cache file size limit exceeded");
                                    } catch (IOException | RuntimeException e16) {
                                        e = e16;
                                        str5 = "sizeExceeded";
                                        str7 = sb15;
                                        str12 = str21;
                                    }
                                } catch (IOException | RuntimeException e17) {
                                    e = e17;
                                    str5 = "sizeExceeded";
                                    fileOutputStream = fileOutputStream2;
                                    str7 = null;
                                    dsVar = this;
                                    str9 = str21;
                                }
                            }
                            dsVar = this;
                            str13 = str12;
                            fileOutputStream = fileOutputStream2;
                            str9 = str13;
                            if (e instanceof RuntimeException) {
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("VideoStreamFullFileCache.preload", e);
                            }
                            fileOutputStream.close();
                            if (dsVar.yzolvGg) {
                                new StringBuilder(String.valueOf(str).length() + 25);
                                int i15 = s90.whjgU;
                                s90.AAWjF6fH(i2);
                            } else {
                                String LyrUgTu2 = lwH0w.LyrUgTu("Preload aborted for URL \"", str, "\"", new StringBuilder(String.valueOf(str).length() + 26));
                                int i16 = s90.whjgU;
                                s90.UgSSdblux(LyrUgTu2);
                            }
                            if (file.exists() && !file.delete()) {
                                s90.HFMOOd6dn("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                            }
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                            LyrUgTu.remove(str9);
                            return false;
                            fileOutputStream = fileOutputStream2;
                            str5 = str3;
                            str7 = null;
                            str9 = str10;
                            if (e instanceof RuntimeException) {
                            }
                            fileOutputStream.close();
                            if (dsVar.yzolvGg) {
                            }
                            if (file.exists()) {
                                s90.HFMOOd6dn("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                            }
                            dsVar.qLct9R1Ik(str, file.getAbsolutePath(), str5, str7);
                            LyrUgTu.remove(str9);
                            return false;
                        }
                    } finally {
                    }
                }
            }
            File file3 = dsVar.ETXmI;
            if (file3 != null) {
                File[] listFiles2 = file3.listFiles();
                int length3 = listFiles2.length;
                long j2 = Long.MAX_VALUE;
                int i17 = 0;
                File file4 = null;
                while (i17 < length3) {
                    File file5 = listFiles2[i17];
                    i2 = i17;
                    int i18 = length3;
                    if (!file5.getName().endsWith(".done")) {
                        long lastModified = file5.lastModified();
                        if (lastModified < j2) {
                            file4 = file5;
                            j2 = lastModified;
                        }
                    }
                    i17 = i2 + 1;
                    length3 = i18;
                }
                if (file4 != null) {
                    delete = file4.delete();
                    File rGxYDgGQl2 = dsVar.rGxYDgGQl(file4);
                    if (rGxYDgGQl2.isFile()) {
                        delete &= rGxYDgGQl2.delete();
                    }
                    if (delete) {
                        int i19 = s90.whjgU;
                        s90.HFMOOd6dn("Unable to expire stream cache");
                        dsVar.qLct9R1Ik(str, null, "expireFailed", null);
                        return false;
                    }
                    str15 = str17;
                    str16 = str18;
                }
            }
            delete = false;
            if (delete) {
            }
        }
        dsVar = this;
        try {
            pj0.whjgU.post(new UI_bWaezeV(dsVar, str, file.getAbsolutePath(), i3, 1));
            LyrUgTu.remove(str10);
            return true;
        } catch (IOException e18) {
            e = e18;
        } catch (RuntimeException e19) {
            e = e19;
        }
    }

    public final File rGxYDgGQl(File file) {
        return new File(new File(this.ETXmI, String.valueOf(file.getName()).concat(".done")).getPath());
    }
}
