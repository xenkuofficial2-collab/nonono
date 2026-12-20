package defpackage;

import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class JdticLK5 {
    public static final int f6rOkeW = ezDzCv6("moov");
    public static final int whjgU = ezDzCv6("mvex");
    public static final int ezDzCv6 = ezDzCv6("trak");
    public static final int ul9uLJUM = ezDzCv6("mdia");
    public static final int l844Z = ezDzCv6("mdhd");
    public static final int UgSSdblux = ezDzCv6("hdlr");
    public static final int HFMOOd6dn = ezDzCv6("vide");
    public static final int pCMOplmOO = ezDzCv6("minf");
    public static final int ADIKda = ezDzCv6("stbl");
    public static final int AAWjF6fH = ezDzCv6("stts");
    public static final int QVd7WzeM = ezDzCv6("ctts");
    public static final int ETXmI = ezDzCv6("stss");
    public static final int yzolvGg = ezDzCv6("stsz");

    public static int ezDzCv6(String str) {
        return str.charAt(3) | (str.charAt(0) << 24) | (str.charAt(1) << 16) | (str.charAt(2) << '\Ads_b');
    }

    public static S5RSX f6rOkeW(ByteBuffer byteBuffer, S5RSX s5rsx, int i) {
        Object obj;
        ArrayList whjgU2 = whjgU(byteBuffer, s5rsx.whjgU, s5rsx.ezDzCv6);
        int size = whjgU2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = whjgU2.get(i2);
            i2++;
            if (((S5RSX) obj).f6rOkeW == i) {
                break;
            }
        }
        return (S5RSX) obj;
    }

    public static DF1fcU l844Z(String str) {
        Object qTFpCLH;
        byte[] bArr;
        str.getClass();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(str), "r");
            try {
                long length = randomAccessFile.length();
                long j = 0;
                while (true) {
                    long j2 = 8;
                    if (j + 8 > length) {
                        break;
                    }
                    randomAccessFile.seek(j);
                    long readInt = randomAccessFile.readInt() & 4294967295L;
                    int readInt2 = randomAccessFile.readInt();
                    if (readInt == 1) {
                        readInt = randomAccessFile.readLong();
                        j2 = 16;
                    } else if (readInt == 0) {
                        readInt = length - j;
                    }
                    if (readInt < j2) {
                        break;
                    }
                    j += readInt;
                    if (j > length) {
                        break;
                    }
                    if (readInt2 == f6rOkeW) {
                        long j3 = readInt - j2;
                        if (j3 <= 67108864) {
                            bArr = new byte[(int) j3];
                            randomAccessFile.readFully(bArr);
                        }
                    }
                }
                bArr = null;
                if (bArr != null) {
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    wrap.getClass();
                    qTFpCLH = ul9uLJUM(wrap);
                } else {
                    qTFpCLH = null;
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (DF1fcU) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0129, code lost:
    
        if (((r10 * 8) + (r9.whjgU + 8)) <= r9.ezDzCv6) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0159, code lost:
    
        if (((r2 * 4) + (r1.whjgU + 8)) <= r1.ezDzCv6) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x023f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DF1fcU ul9uLJUM(ByteBuffer byteBuffer) {
        S5RSX f6rOkeW2;
        S5RSX f6rOkeW3;
        int i;
        S5RSX f6rOkeW4;
        S5RSX f6rOkeW5;
        S5RSX f6rOkeW6;
        int i2;
        int i3;
        int i4;
        ArrayList whjgU2 = whjgU(byteBuffer, 0, byteBuffer.limit());
        if (!whjgU2.isEmpty()) {
            int size = whjgU2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = whjgU2.get(i5);
                i5++;
                if (((S5RSX) obj).f6rOkeW == whjgU) {
                    break;
                }
            }
        }
        int size2 = whjgU2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                break;
            }
            Object obj2 = whjgU2.get(i6);
            i6++;
            S5RSX s5rsx = (S5RSX) obj2;
            if (s5rsx.f6rOkeW == ezDzCv6 && (f6rOkeW2 = f6rOkeW(byteBuffer, s5rsx, ul9uLJUM)) != null && (f6rOkeW3 = f6rOkeW(byteBuffer, f6rOkeW2, UgSSdblux)) != null && byteBuffer.getInt(f6rOkeW3.whjgU + 8) == HFMOOd6dn) {
                S5RSX f6rOkeW7 = f6rOkeW(byteBuffer, f6rOkeW2, l844Z);
                if (f6rOkeW7 != null) {
                    int i7 = f6rOkeW7.whjgU;
                    byte Ads_b = byteBuffer.get(i7);
                    if (Ads_b == 0) {
                        i = byteBuffer.getInt(i7 + 12);
                    } else if (Ads_b == 1) {
                        i = byteBuffer.getInt(i7 + 20);
                    }
                    long j = i & 4294967295L;
                    S5RSX f6rOkeW8 = f6rOkeW(byteBuffer, f6rOkeW2, pCMOplmOO);
                    if (f6rOkeW8 != null && (f6rOkeW4 = f6rOkeW(byteBuffer, f6rOkeW8, ADIKda)) != null && j > 0 && (f6rOkeW5 = f6rOkeW(byteBuffer, f6rOkeW4, AAWjF6fH)) != null) {
                        int Ads_i8 = f6rOkeW5.whjgU;
                        int UI_i9 = byteBuffer.getInt(Ads_i8 + 4);
                        if (UI_i9 >= 0) {
                            int i10 = Ads_i8 + 8;
                            if ((UI_i9 * 8) + i10 <= f6rOkeW5.ezDzCv6) {
                                long j2 = 0;
                                for (int i11 = 0; i11 < UI_i9; i11++) {
                                    j2 += byteBuffer.getInt((i11 * 8) + i10) & 4294967295L;
                                }
                                if (j2 > 0 && j2 <= 2000000 && ((f6rOkeW6 = f6rOkeW(byteBuffer, f6rOkeW4, yzolvGg)) == null || (byteBuffer.getInt(f6rOkeW6.whjgU + 8) & 4294967295L) == j2)) {
                                    int i12 = (int) j2;
                                    S5RSX f6rOkeW9 = f6rOkeW(byteBuffer, f6rOkeW4, QVd7WzeM);
                                    int i13 = f6rOkeW9 != null ? byteBuffer.getInt(f6rOkeW9.whjgU + 4) : 0;
                                    if (f6rOkeW9 != null) {
                                        if (i13 >= 0) {
                                            i2 = i12;
                                        }
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        return null;
                                    }
                                    i2 = i12;
                                    S5RSX f6rOkeW10 = f6rOkeW(byteBuffer, f6rOkeW4, ETXmI);
                                    int i14 = f6rOkeW10 != null ? byteBuffer.getInt(f6rOkeW10.whjgU + 4) : 0;
                                    if (f6rOkeW10 != null) {
                                        String str = i14 >= 0 ? "Failed requirement." : "Failed requirement.";
                                        Analytics_hLre3N.wZgCypW(str);
                                        return null;
                                    }
                                    ArrayList arrayList = new ArrayList(f6rOkeW10 != null ? i14 : i2);
                                    long j3 = (f6rOkeW10 == null || i14 <= 0) ? -1L : byteBuffer.getInt(f6rOkeW10.whjgU + 8) & 4294967295L;
                                    long j4 = Long.MIN_VALUE;
                                    int i15 = i2;
                                    if (1 <= i15) {
                                        long j5 = j3;
                                        long j6 = 0;
                                        long j7 = 0;
                                        long j8 = 0;
                                        long j9 = 0;
                                        long j10 = 0;
                                        int i16 = 0;
                                        int i17 = 0;
                                        int i18 = 1;
                                        int i19 = 0;
                                        while (true) {
                                            if (j6 != 0) {
                                                i3 = i10;
                                                if (f6rOkeW9 != null) {
                                                    while (j9 == 0 && i19 < i13) {
                                                        j9 = byteBuffer.getInt(r11) & 4294967295L;
                                                        j7 = byteBuffer.getInt((i19 * 8) + f6rOkeW9.whjgU + 8 + 4);
                                                        i19++;
                                                    }
                                                    int i20 = i19;
                                                    if (j9 > 0) {
                                                        j9--;
                                                        i19 = i20;
                                                    } else {
                                                        i19 = i20;
                                                        j7 = 0;
                                                    }
                                                }
                                                long j11 = j8 + j7;
                                                if (j11 > j4) {
                                                    j4 = j11;
                                                }
                                                i4 = i19;
                                                if (f6rOkeW10 == null || i18 == j5) {
                                                    arrayList.add(Long.valueOf((j11 * 1000000) / j));
                                                    if (f6rOkeW10 != null) {
                                                        i16++;
                                                        j5 = i16 < i14 ? byteBuffer.getInt((i16 * 4) + f6rOkeW10.whjgU + 8) & 4294967295L : -1L;
                                                    }
                                                }
                                                j8 += j10;
                                                j6--;
                                                if (i18 == i15) {
                                                    break;
                                                }
                                                i18++;
                                            } else {
                                                int DataModel_i21 = (i17 * 8) + i10;
                                                i4 = i19;
                                                i3 = i10;
                                                j6 = byteBuffer.getInt(DataModel_i21) & 4294967295L;
                                                j10 = byteBuffer.getInt(DataModel_i21 + 4) & 4294967295L;
                                                i17++;
                                            }
                                            i10 = i3;
                                            i19 = i4;
                                        }
                                    }
                                    return new DF1fcU(i15, (j4 * 1000000) / j, BVWVeKmIb.eV98xC0(arrayList));
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                    }
                }
            }
        }
    }

    public static ArrayList whjgU(ByteBuffer byteBuffer, int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i4 = i + 8;
            if (i4 > i2) {
                return arrayList;
            }
            long j = byteBuffer.getInt(i) & 4294967295L;
            int i5 = byteBuffer.getInt(i + 4);
            if (j != 1) {
                if (j == 0) {
                    j = i2 - i;
                }
                i3 = 8;
            } else {
                if (i + 16 > i2) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                j = byteBuffer.getLong(i4);
                i3 = 16;
            }
            if (j < i3) {
                break;
            }
            long j2 = i + j;
            if (j2 > i2) {
                break;
            }
            int i6 = i + i3;
            int i7 = (int) j2;
            arrayList.add(new S5RSX(i5, i6, i7));
            i = i7;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }
}
