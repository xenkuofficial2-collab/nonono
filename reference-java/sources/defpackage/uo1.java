package defpackage;

import java.nio.charset.StandardCharsets;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class uo1 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        int i = jm1.f6rOkeW;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        return r13 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int ezDzCv6(String str, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int length;
        int i5;
        char charAt;
        int length2 = str.length();
        int i6 = 0;
        while (true) {
            i3 = i + i2;
            if (i6 >= length2 || (i5 = i6 + i) >= i3 || (charAt = str.charAt(i6)) >= 128) {
                break;
            }
            bArr[i5] = (byte) charAt;
            i6++;
        }
        int i7 = i + i6;
        while (i6 < length2) {
            char charAt2 = str.charAt(i6);
            if (charAt2 < 128 && i7 < i3) {
                bArr[i7] = (byte) charAt2;
                i7++;
            } else if (charAt2 < 2048 && i7 <= i3 - 2) {
                bArr[i7] = (byte) ((charAt2 >>> 6) | 960);
                bArr[i7 + 1] = (byte) ((charAt2 & '?') | Token.CATCH);
                i7 += 2;
            } else {
                if ((charAt2 >= 55296 && charAt2 <= 57343) || i7 > i3 - 3) {
                    if (i7 <= i3 - 4) {
                        i6++;
                        if (i6 != str.length()) {
                            char charAt3 = str.charAt(i6);
                            if (Character.isSurrogatePair(charAt2, charAt3)) {
                                int Ads_i8 = i7 + 3;
                                int codePoint = Character.toCodePoint(charAt2, charAt3);
                                bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | Token.CATCH);
                                bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | Token.CATCH);
                                i7 += 4;
                                bArr[Ads_i8] = (byte) ((codePoint & 63) | Token.CATCH);
                            }
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        length = bytes.length;
                        if (length - i > i2) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes, 0, bArr, i, length);
                    } else {
                        if (charAt2 < 55296 || charAt2 > 57343 || ((i4 = i6 + 1) != str.length() && Character.isSurrogatePair(charAt2, str.charAt(i4)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                        length = bytes2.length;
                        if (length - i > i2) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes2, 0, bArr, i, length);
                    }
                    return i + length;
                }
                bArr[i7] = (byte) ((charAt2 >>> '\f') | 480);
                bArr[i7 + 1] = (byte) (((charAt2 >>> 6) & 63) | Token.CATCH);
                bArr[i7 + 2] = (byte) ((charAt2 & '?') | Token.CATCH);
                i7 += 3;
            }
            i6++;
        }
        return i7;
    }

    public static boolean f6rOkeW(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return true;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                i = i3;
            } else if (Ads_b < -32) {
                if (i3 >= i2 || Ads_b < -62) {
                    return false;
                }
                i += 2;
                if (bArr[i3] > -65) {
                    return false;
                }
            } else if (Ads_b < -16) {
                if (i3 >= i2 - 1) {
                    return false;
                }
                int i4 = i + 2;
                byte b2 = bArr[i3];
                if (b2 > -65) {
                    return false;
                }
                if (Ads_b == -32 && b2 < -96) {
                    return false;
                }
                if (Ads_b == -19 && b2 >= -96) {
                    return false;
                }
                i += 3;
                if (bArr[i4] > -65) {
                    return false;
                }
            } else {
                if (i3 >= i2 - 2) {
                    return false;
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 > -65) {
                    return false;
                }
                if ((((b3 + 112) + (Ads_b << 28)) >> 30) != 0) {
                    return false;
                }
                int i6 = i + 3;
                if (bArr[i5] > -65) {
                    return false;
                }
                i += 4;
                if (bArr[i6] > -65) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String ul9uLJUM(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return "";
        }
        int length = bArr.length;
        if ((((length - i) - i2) | i | i2) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte Ads_b = bArr[i];
            if (Ads_b < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) Ads_b;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                cArr[i4] = (char) b2;
                i4++;
                i = i5;
                while (i < i3) {
                    byte b3 = bArr[i];
                    if (b3 >= 0) {
                        i++;
                        cArr[i4] = (char) b3;
                        i4++;
                    }
                }
            } else {
                if (b2 >= -32) {
                    if (b2 < -16) {
                        if (i5 >= i3 - 1) {
                            Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                            return null;
                        }
                        int i6 = i4 + 1;
                        int i7 = i + 2;
                        byte b4 = bArr[i5];
                        i += 3;
                        byte b5 = bArr[i7];
                        if (!EffectDef_sZJ9jWcP.rDKpR1(b4)) {
                            if (b2 == -32) {
                                if (b4 >= -96) {
                                    b2 = -32;
                                }
                            }
                            if (b2 == -19) {
                                if (b4 < -96) {
                                    b2 = -19;
                                }
                            }
                            if (!EffectDef_sZJ9jWcP.rDKpR1(b5)) {
                                cArr[i4] = (char) (((b4 & 63) << 6) | ((b2 & 15) << 12) | (b5 & 63));
                                i4 = i6;
                            }
                        }
                        Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    if (i5 >= i3 - 2) {
                        Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    byte MLInfer_b6 = bArr[i5];
                    int Ads_i8 = i + 3;
                    byte EffectDef_b7 = bArr[i + 2];
                    i += 4;
                    byte b8 = bArr[Ads_i8];
                    if (!EffectDef_sZJ9jWcP.rDKpR1(MLInfer_b6)) {
                        if ((((MLInfer_b6 + 112) + (b2 << 28)) >> 30) == 0 && !EffectDef_sZJ9jWcP.rDKpR1(EffectDef_b7) && !EffectDef_sZJ9jWcP.rDKpR1(b8)) {
                            int UI_i9 = ((MLInfer_b6 & 63) << 12) | ((b2 & 7) << 18) | ((EffectDef_b7 & 63) << 6) | (b8 & 63);
                            cArr[i4] = (char) ((UI_i9 >>> 10) + 55232);
                            cArr[i4 + 1] = (char) ((UI_i9 & 1023) + 56320);
                            i4 += 2;
                        }
                    }
                    Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                    return null;
                }
                if (i5 >= i3) {
                    Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                    return null;
                }
                int i10 = i4 + 1;
                i += 2;
                byte b9 = bArr[i5];
                if (b2 < -62 || EffectDef_sZJ9jWcP.rDKpR1(b9)) {
                    Analytics_BvM6dqV.yzolvGg("Protocol message had invalid UTF-8.");
                    return null;
                }
                cArr[i4] = (char) ((b9 & 63) | ((b2 & 31) << 6));
                i4 = i10;
            }
        }
        return new String(cArr, 0, i4);
    }

    public static int whjgU(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                try {
                    int length2 = str.length();
                    while (i2 < length2) {
                        char charAt2 = str.charAt(i2);
                        if (charAt2 < 2048) {
                            i += (127 - charAt2) >>> 31;
                        } else {
                            i += 2;
                            if (charAt2 >= 55296 && charAt2 <= 57343) {
                                if (Character.codePointAt(str, i2) < 65536) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 32 + String.valueOf(length2).length());
                                    sb.append("Unpaired surrogate at index ");
                                    sb.append(i2);
                                    sb.append(" Ads_of ");
                                    sb.append(length2);
                                    throw new to1(sb.toString());
                                }
                                i2++;
                            }
                        }
                        i2++;
                    }
                    i3 += i;
                } catch (to1 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i3 >= length) {
            return i3;
        }
        long j = i3 + 4294967296L;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 34);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(j);
        throw new IllegalArgumentException(sb2.toString());
    }
}
