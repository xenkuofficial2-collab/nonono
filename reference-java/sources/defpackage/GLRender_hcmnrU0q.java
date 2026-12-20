package defpackage;

import android.opengl.GLES20;
import java.Ads_io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class GLRender_hcmnrU0q {
    public Object UgSSdblux;
    public int ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public final Object ul9uLJUM;
    public int whjgU;

    public GLRender_hcmnrU0q(int i, int i2, int i3) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = new int[i3];
        long[] jArr = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            jArr[i4] = -1;
        }
        this.l844Z = jArr;
        int i5 = this.ezDzCv6;
        long[] jArr2 = new long[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            jArr2[i6] = -1;
        }
        this.UgSSdblux = jArr2;
    }

    public static void f6rOkeW(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(pqWKCi4q.ezDzCv6(obj));
        sb.append("]");
    }

    public void ezDzCv6() {
        this.f6rOkeW = 1;
        this.l844Z = (M0K7zeX) this.ul9uLJUM;
        this.ezDzCv6 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l844Z(Object obj, SHmmHsEMm sHmmHsEMm, DstDaMV dstDaMV) {
        boolean Ads_z;
        DstDaMV dstDaMV2;
        int i = sHmmHsEMm.AAWjF6fH;
        String str = sHmmHsEMm.ETXmI;
        if (i != 1) {
            if (i == 2) {
                Ads_z = obj instanceof Boolean;
            } else if (i != 3) {
                if (i == 4) {
                }
            } else if (!(obj instanceof Character)) {
                if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    Ads_z = Character.isValidCodePoint(((Number) obj).intValue());
                }
                Ads_z = false;
            }
            StringBuilder sb = (StringBuilder) this.UgSSdblux;
            if (Ads_z) {
                f6rOkeW(sb, obj, str);
                return;
            }
            int ordinal = sHmmHsEMm.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal == 5) {
                                int i2 = dstDaMV.ezDzCv6;
                                int i3 = dstDaMV.whjgU;
                                if (!dstDaMV.whjgU()) {
                                    int i4 = dstDaMV.f6rOkeW;
                                    int i5 = 128 & i4;
                                    if (i5 == 0) {
                                        dstDaMV2 = DstDaMV.l844Z;
                                    } else if (i5 != i4 || -1 != i3 || -1 != i2) {
                                        dstDaMV2 = new DstDaMV(i5, -1, -1);
                                    }
                                    if (dstDaMV2.equals(dstDaMV)) {
                                        Number number = (Number) obj;
                                        Locale locale = pqWKCi4q.f6rOkeW;
                                        boolean ul9uLJUM = dstDaMV.ul9uLJUM();
                                        long longValue = number.longValue();
                                        if (number instanceof Long) {
                                            pqWKCi4q.f6rOkeW(sb, longValue, ul9uLJUM);
                                            return;
                                        }
                                        if (number instanceof Integer) {
                                            pqWKCi4q.f6rOkeW(sb, longValue & 4294967295L, ul9uLJUM);
                                            return;
                                        }
                                        if (number instanceof Byte) {
                                            pqWKCi4q.f6rOkeW(sb, longValue & 255, ul9uLJUM);
                                            return;
                                        }
                                        if (number instanceof Short) {
                                            pqWKCi4q.f6rOkeW(sb, longValue & 65535, ul9uLJUM);
                                            return;
                                        }
                                        if (!(number instanceof BigInteger)) {
                                            MLInfer_w0AmcI.O6GpiiET(number.getClass(), "unsupported number type: ");
                                            return;
                                        }
                                        String bigInteger = ((BigInteger) number).toString(16);
                                        if (ul9uLJUM) {
                                            bigInteger = bigInteger.toUpperCase(pqWKCi4q.f6rOkeW);
                                        }
                                        sb.append(bigInteger);
                                        return;
                                    }
                                }
                                dstDaMV2 = dstDaMV;
                                if (dstDaMV2.equals(dstDaMV)) {
                                }
                            }
                        }
                    } else if (dstDaMV.whjgU()) {
                        if (obj instanceof Character) {
                            sb.append(obj);
                            return;
                        }
                        int intValue = ((Number) obj).intValue();
                        if ((intValue >>> 16) == 0) {
                            sb.append((char) intValue);
                            return;
                        } else {
                            sb.append(Character.toChars(intValue));
                            return;
                        }
                    }
                }
                if (dstDaMV.whjgU()) {
                    sb.append(obj);
                    return;
                }
            } else {
                if (obj instanceof Formattable) {
                    Formattable formattable = (Formattable) obj;
                    Locale locale2 = pqWKCi4q.f6rOkeW;
                    int i6 = dstDaMV.f6rOkeW;
                    int i7 = i6 & Token.LETEXPR;
                    if (i7 != 0) {
                        i7 = ((i6 & Token.CATCH) != 0 ? 2 : 0) | ((i6 & 32) == 0 ? 0 : 1) | ((i6 & 2) == 0 ? 0 : 4);
                    }
                    int length = sb.length();
                    Formatter formatter = new Formatter(sb, pqWKCi4q.f6rOkeW);
                    try {
                        formattable.formatTo(formatter, i7, dstDaMV.whjgU, dstDaMV.ezDzCv6);
                        return;
                    } catch (RuntimeException e) {
                        sb.setLength(length);
                        try {
                            formatter.out().append(pqWKCi4q.whjgU(formattable, e));
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                }
                if (dstDaMV.whjgU()) {
                    sb.append(pqWKCi4q.ezDzCv6(obj));
                    return;
                }
            }
            if (!dstDaMV.whjgU()) {
                char c = sHmmHsEMm.ADIKda;
                if (dstDaMV.ul9uLJUM()) {
                    c = (char) (c & 65503);
                }
                StringBuilder sb2 = new StringBuilder("%");
                dstDaMV.f6rOkeW(sb2);
                sb2.append(c);
                str = sb2.toString();
            }
            sb.append(String.format(pqWKCi4q.f6rOkeW, str, obj));
            return;
        }
        Ads_z = true;
        StringBuilder sb3 = (StringBuilder) this.UgSSdblux;
        if (Ads_z) {
        }
    }

    public boolean ul9uLJUM() {
        OIAo3v5bP whjgU = ((M0K7zeX) this.l844Z).whjgU.whjgU();
        int f6rOkeW = whjgU.f6rOkeW(6);
        return !(f6rOkeW == 0 || ((ByteBuffer) whjgU.ETXmI).get(f6rOkeW + whjgU.ADIKda) == 0) || this.whjgU == 65039;
    }

    public void whjgU(GLRender_eiF65DCY eif65dcy, boolean Ads_z) {
        int[] iArr = (int[]) this.ul9uLJUM;
        eif65dcy.getClass();
        if (Ads_z) {
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i != 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
            if (VlVBNV4cW.length != 0) {
                GLES20.glDeleteTextures(VlVBNV4cW.length, VlVBNV4cW, 0);
            }
        }
        Arrays.fill(iArr, 0, iArr.length, 0);
        long[] jArr = (long[]) this.l844Z;
        Arrays.fill(jArr, 0, jArr.length, -1L);
        long[] jArr2 = (long[]) this.UgSSdblux;
        Arrays.fill(jArr2, 0, jArr2.length, -1L);
    }

    public GLRender_hcmnrU0q(List list, int i, int i2, int i3, float[] fArr, float[] fArr2) {
        this.ul9uLJUM = list;
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.l844Z = fArr;
        this.UgSSdblux = fArr2;
    }

    public GLRender_hcmnrU0q(u54skNWn u54sknwn, Object[] objArr, StringBuilder sb) {
        this.f6rOkeW = 0;
        this.whjgU = -1;
        EffectDef_merbN6e.O6GpiiET(u54sknwn, "context");
        this.ul9uLJUM = u54sknwn;
        this.ezDzCv6 = 0;
        EffectDef_merbN6e.O6GpiiET(objArr, "arguments");
        this.l844Z = objArr;
        this.UgSSdblux = sb;
    }

    public GLRender_hcmnrU0q(M0K7zeX m0K7zeX) {
        this.f6rOkeW = 1;
        this.ul9uLJUM = m0K7zeX;
        this.l844Z = m0K7zeX;
    }
}
