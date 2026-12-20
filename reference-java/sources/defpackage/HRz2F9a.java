package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.EOFException;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class HRz2F9a implements hNSQ3YVwM {
    public long AAWjF6fH;
    public int ADIKda;
    public final Object ETXmI;
    public Object QVd7WzeM;

    public HRz2F9a(File file) {
        this.QVd7WzeM = new LinkedHashMap(16, 0.75f, true);
        this.AAWjF6fH = 0L;
        this.ETXmI = new UI_UCRH6ME(this, 23, file);
        this.ADIKda = 20971520;
    }

    public static long AAWjF6fH(y0 y0Var) {
        return (LyrUgTu(y0Var) & 255) | ((LyrUgTu(y0Var) & 255) << 8) | ((LyrUgTu(y0Var) & 255) << 16) | ((LyrUgTu(y0Var) & 255) << 24) | ((LyrUgTu(y0Var) & 255) << 32) | ((LyrUgTu(y0Var) & 255) << 40) | ((LyrUgTu(y0Var) & 255) << 48) | ((LyrUgTu(y0Var) & 255) << 56);
    }

    public static void ADIKda(BufferedOutputStream bufferedOutputStream, long j) {
        bufferedOutputStream.write((byte) j);
        bufferedOutputStream.write((byte) (j >>> 8));
        bufferedOutputStream.write((byte) (j >>> 16));
        bufferedOutputStream.write((byte) (j >>> 24));
        bufferedOutputStream.write((byte) (j >>> 32));
        bufferedOutputStream.write((byte) (j >>> 40));
        bufferedOutputStream.write((byte) (j >>> 48));
        bufferedOutputStream.write((byte) (j >>> 56));
    }

    public static String ETXmI(y0 y0Var) {
        return new String(UgSSdblux(y0Var, AAWjF6fH(y0Var)), "UTF-8");
    }

    public static void HFMOOd6dn(BufferedOutputStream bufferedOutputStream, int i) {
        bufferedOutputStream.write(i & 255);
        bufferedOutputStream.write((i >> 8) & 255);
        bufferedOutputStream.write((i >> 16) & 255);
        bufferedOutputStream.write((i >> 24) & 255);
    }

    public static int LyrUgTu(y0 y0Var) {
        int read = y0Var.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    public static void QVd7WzeM(BufferedOutputStream bufferedOutputStream, String str) {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        ADIKda(bufferedOutputStream, length);
        bufferedOutputStream.write(bytes, 0, length);
    }

    public static byte[] UgSSdblux(y0 y0Var, long j) {
        long j2 = y0Var.AAWjF6fH - y0Var.QVd7WzeM;
        if (j >= 0 && j <= j2) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(y0Var).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 33 + String.valueOf(j2).length());
        x81uH1X.rGxYDgGQl(sb, "streamToBytes length=", j, ", maxLength=");
        sb.append(j2);
        throw new IOException(sb.toString());
    }

    public static int pCMOplmOO(y0 y0Var) {
        return (LyrUgTu(y0Var) << 24) | LyrUgTu(y0Var) | (LyrUgTu(y0Var) << 8) | (LyrUgTu(y0Var) << 16);
    }

    public static final String wZgCypW(String str) {
        int length = str.length() >> 1;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    @Override // defpackage.hNSQ3YVwM
    public Object ezDzCv6() {
        int i;
        nhEnV nhenv = (nhEnV) this.QVd7WzeM;
        String str = (String) this.ETXmI;
        int i2 = this.ADIKda;
        long j = this.AAWjF6fH;
        List asList = Arrays.asList(str);
        nhenv.getClass();
        AydeUOdMD aydeUOdMD = (AydeUOdMD) ((Map) nhenv.whjgU(new WorkMgr_kKz4q(nhenv, 14, asList))).get(str);
        if (aydeUOdMD == null || (i = aydeUOdMD.ezDzCv6.ezDzCv6) == 5 || i == 6 || i == 4) {
            nhEnV.UgSSdblux.whjgU(H6OWkXZ5h.VqSO4Lt("Could not find pack ", str, " while trying to complete it"), new Object[0]);
        }
        l9r0jK l9r0jk = nhenv.f6rOkeW;
        if (l9r0jk.ezDzCv6(i2, j, str).exists()) {
            l9r0jK.pCMOplmOO(l9r0jk.ezDzCv6(i2, j, str));
        }
        aydeUOdMD.ezDzCv6.ezDzCv6 = 4;
        return null;
    }

    public synchronized f0 f6rOkeW(String str) {
        x0 x0Var = (x0) ((LinkedHashMap) this.QVd7WzeM).get(str);
        if (x0Var == null) {
            return null;
        }
        File l844Z = l844Z(str);
        try {
            y0 y0Var = new y0(new BufferedInputStream(new FileInputStream(l844Z)), l844Z.length());
            try {
                String str2 = x0.f6rOkeW(y0Var).whjgU;
                if (!TextUtils.equals(str, str2)) {
                    v0.whjgU("%s: key=%s, found=%s", l844Z.getAbsolutePath(), str, str2);
                    x0 x0Var2 = (x0) ((LinkedHashMap) this.QVd7WzeM).remove(str);
                    if (x0Var2 != null) {
                        this.AAWjF6fH -= x0Var2.f6rOkeW;
                    }
                    return null;
                }
                byte[] UgSSdblux = UgSSdblux(y0Var, y0Var.AAWjF6fH - y0Var.QVd7WzeM);
                f0 f0Var = new f0();
                f0Var.f6rOkeW = UgSSdblux;
                f0Var.whjgU = x0Var.ezDzCv6;
                f0Var.ezDzCv6 = x0Var.ul9uLJUM;
                f0Var.ul9uLJUM = x0Var.l844Z;
                f0Var.l844Z = x0Var.UgSSdblux;
                f0Var.UgSSdblux = x0Var.HFMOOd6dn;
                List<i0> list = x0Var.pCMOplmOO;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (i0 i0Var : list) {
                    treeMap.put(i0Var.f6rOkeW, i0Var.whjgU);
                }
                f0Var.HFMOOd6dn = treeMap;
                f0Var.pCMOplmOO = Collections.unmodifiableList(list);
                return f0Var;
            } finally {
                y0Var.close();
            }
        } catch (IOException e) {
            v0.whjgU("%s: %s", l844Z.getAbsolutePath(), e.toString());
            synchronized (this) {
                boolean delete = l844Z(str).delete();
                x0 x0Var3 = (x0) ((LinkedHashMap) this.QVd7WzeM).remove(str);
                if (x0Var3 != null) {
                    this.AAWjF6fH -= x0Var3.f6rOkeW;
                }
                if (!delete) {
                    v0.whjgU("Could not delete cache entry for key=%s, filename=%s", str, wZgCypW(str));
                }
                return null;
            }
        }
    }

    public File l844Z(String str) {
        return new File(((z0) this.ETXmI).f6rOkeW(), wZgCypW(str));
    }

    public synchronized void ul9uLJUM() {
        long length;
        y0 y0Var;
        File f6rOkeW = ((z0) this.ETXmI).f6rOkeW();
        if (f6rOkeW.exists()) {
            File[] listFiles = f6rOkeW.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    try {
                        length = file.length();
                        y0Var = new y0(new BufferedInputStream(new FileInputStream(file)), length);
                    } catch (IOException unused) {
                        file.delete();
                    }
                    try {
                        x0 f6rOkeW2 = x0.f6rOkeW(y0Var);
                        f6rOkeW2.f6rOkeW = length;
                        yzolvGg(f6rOkeW2.whjgU, f6rOkeW2);
                        y0Var.close();
                    } catch (Throwable th) {
                        y0Var.close();
                        throw th;
                    }
                }
            }
        } else if (!f6rOkeW.mkdirs()) {
            v0.whjgU("Unable to create cache dir %s", f6rOkeW.getAbsolutePath());
        }
    }

    public synchronized void whjgU(String str, f0 f0Var) {
        float f;
        try {
            long j = this.AAWjF6fH;
            int length = f0Var.f6rOkeW.length;
            long j2 = j + length;
            int i = this.ADIKda;
            float f2 = 0.9f;
            if (j2 <= i || length <= i * 0.9f) {
                File l844Z = l844Z(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(l844Z));
                    x0 x0Var = new x0(str, f0Var);
                    try {
                        HFMOOd6dn(bufferedOutputStream, 538247942);
                        QVd7WzeM(bufferedOutputStream, str);
                        String str2 = x0Var.ezDzCv6;
                        if (str2 == null) {
                            str2 = "";
                        }
                        QVd7WzeM(bufferedOutputStream, str2);
                        ADIKda(bufferedOutputStream, x0Var.ul9uLJUM);
                        ADIKda(bufferedOutputStream, x0Var.l844Z);
                        ADIKda(bufferedOutputStream, x0Var.UgSSdblux);
                        ADIKda(bufferedOutputStream, x0Var.HFMOOd6dn);
                        List<i0> list = x0Var.pCMOplmOO;
                        if (list != null) {
                            HFMOOd6dn(bufferedOutputStream, list.size());
                            for (i0 i0Var : list) {
                                QVd7WzeM(bufferedOutputStream, i0Var.f6rOkeW);
                                QVd7WzeM(bufferedOutputStream, i0Var.whjgU);
                            }
                        } else {
                            HFMOOd6dn(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(f0Var.f6rOkeW);
                        bufferedOutputStream.close();
                        x0Var.f6rOkeW = l844Z.length();
                        yzolvGg(str, x0Var);
                        long j3 = this.AAWjF6fH;
                        int i2 = this.ADIKda;
                        if (j3 >= i2) {
                            boolean Ads_z = v0.f6rOkeW;
                            if (Ads_z) {
                                v0.f6rOkeW("Pruning old cache entries.", new Object[0]);
                            }
                            long j4 = this.AAWjF6fH;
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it = ((LinkedHashMap) this.QVd7WzeM).entrySet().iterator();
                            int i3 = 0;
                            while (it.hasNext()) {
                                x0 x0Var2 = (x0) ((Map.Entry) it.next()).getValue();
                                String str3 = x0Var2.whjgU;
                                if (l844Z(str3).delete()) {
                                    f = f2;
                                    this.AAWjF6fH -= x0Var2.f6rOkeW;
                                } else {
                                    f = f2;
                                    v0.whjgU("Could not delete cache entry for key=%s, filename=%s", str3, wZgCypW(str3));
                                }
                                it.remove();
                                i3++;
                                if (this.AAWjF6fH < i2 * f) {
                                    break;
                                } else {
                                    f2 = f;
                                }
                            }
                            if (Ads_z) {
                                v0.f6rOkeW("pruned %d files, %d bytes, %d ms", Integer.valueOf(i3), Long.valueOf(this.AAWjF6fH - j4), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
                            }
                        }
                    } catch (IOException e) {
                        v0.whjgU("%s", e.toString());
                        bufferedOutputStream.close();
                        v0.whjgU("Failed to write header for %s", l844Z.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!l844Z.delete()) {
                        v0.whjgU("Could not clean Ads_up file %s", l844Z.getAbsolutePath());
                    }
                    if (!((z0) this.ETXmI).f6rOkeW().exists()) {
                        v0.whjgU("Re-initializing cache after external clearing.", new Object[0]);
                        ((LinkedHashMap) this.QVd7WzeM).clear();
                        this.AAWjF6fH = 0L;
                        ul9uLJUM();
                    }
                }
            }
        } finally {
        }
    }

    public void yzolvGg(String str, x0 x0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.QVd7WzeM;
        if (linkedHashMap.containsKey(str)) {
            this.AAWjF6fH = (x0Var.f6rOkeW - ((x0) linkedHashMap.get(str)).f6rOkeW) + this.AAWjF6fH;
        } else {
            this.AAWjF6fH += x0Var.f6rOkeW;
        }
        linkedHashMap.put(str, x0Var);
    }

    public /* synthetic */ HRz2F9a(nhEnV nhenv, String str, int i, long j) {
        this.QVd7WzeM = nhenv;
        this.ETXmI = str;
        this.ADIKda = i;
        this.AAWjF6fH = j;
    }

    public HRz2F9a(AssetMgmt_rZXh6A5 rzxh6a5) {
        this.QVd7WzeM = new LinkedHashMap(16, 0.75f, true);
        this.AAWjF6fH = 0L;
        this.ETXmI = rzxh6a5;
        this.ADIKda = 5242880;
    }

    public HRz2F9a(int i, long j, String str, String str2) {
        this.AAWjF6fH = j;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.ADIKda = i;
    }

    public HRz2F9a(MKhzAcm mKhzAcm) {
        mKhzAcm.getClass();
        this.ETXmI = mKhzAcm;
    }
}
