package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.eureka.keytools.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class kJmvDcAZS {
    public static final ThreadLocal f6rOkeW = new ThreadLocal();

    public static ColorStateList f6rOkeW(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return whjgU(resources, xmlResourceParser, asAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0139  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList whjgU(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        float f;
        int attributeCount;
        int i;
        char c;
        int alpha;
        int i2;
        int[] iArr;
        int i3;
        int A05T2PMh;
        float f2;
        int i4;
        TypedValue typedValue;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean Ads_z = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr2 = new int[20][];
        int[] iArr3 = new int[20];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == Ads_z || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr4 = BzknUw7s.f6rOkeW;
                ?? obtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i5, i5);
                int resourceId = obtainAttributes.getResourceId(i5, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f6rOkeW;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r0.getValue(resourceId, typedValue, Ads_z);
                    int i7 = typedValue.type;
                    if (i7 < 28 || i7 > 31) {
                        try {
                            color = f6rOkeW(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = obtainAttributes.getColor(i5, -65281);
                        }
                        f = !obtainAttributes.hasValue(Ads_z) ? obtainAttributes.getFloat(Ads_z, 1.0f) : obtainAttributes.hasValue(3) ? obtainAttributes.getFloat(3, 1.0f) : 1.0f;
                        char c2 = Ads_z;
                        float f3 = (Build.VERSION.SDK_INT >= 31 || !obtainAttributes.hasValue(2)) ? obtainAttributes.getFloat(4, -1.0f) : obtainAttributes.getFloat(2, -1.0f);
                        obtainAttributes.recycle();
                        attributeCount = attributeSet2.getAttributeCount();
                        int[] iArr5 = new int[attributeCount];
                        i = i5;
                        int Ads_i8 = i;
                        while (i < attributeCount) {
                            int attributeNameResource = attributeSet2.getAttributeNameResource(i);
                            if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                int UI_i9 = Ads_i8 + 1;
                                if (!attributeSet2.getAttributeBooleanValue(i, false)) {
                                    attributeNameResource = -attributeNameResource;
                                }
                                iArr5[Ads_i8] = attributeNameResource;
                                Ads_i8 = UI_i9;
                            }
                            i++;
                        }
                        int[] trimStateSet = StateSet.trimStateSet(iArr5, Ads_i8);
                        float f4 = TimelineKeyframeEngine.ezDzCv6;
                        float f5 = 100.0f;
                        c = (f3 >= TimelineKeyframeEngine.ezDzCv6 || f3 > 100.0f) ? (char) 0 : c2;
                        if (f == 1.0f || c != 0) {
                            alpha = (int) ((Color.alpha(color) * f) + 0.5f);
                            if (alpha >= 0) {
                                i2 = 0;
                            } else {
                                i2 = 255;
                                if (alpha <= 255) {
                                    i2 = alpha;
                                }
                            }
                            if (c == 0) {
                                NAQmzX ezDzCv6 = NAQmzX.ezDzCv6(color);
                                float f6 = ezDzCv6.f6rOkeW;
                                float UI_f7 = ezDzCv6.whjgU;
                                BVTLqjNS bVTLqjNS = BVTLqjNS.QVd7WzeM;
                                if (UI_f7 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
                                    iArr = trimStateSet;
                                    i3 = depth2;
                                    A05T2PMh = ModelVideoImportPipeline.A05T2PMh(f3);
                                } else {
                                    float min = f6 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : Math.min(360.0f, f6);
                                    float f8 = UI_f7;
                                    char c3 = c2;
                                    NAQmzX nAQmzX = null;
                                    while (true) {
                                        if (Math.abs(f4 - UI_f7) >= 0.4f) {
                                            float Ads_f9 = 1000.0f;
                                            iArr = trimStateSet;
                                            float f10 = f5;
                                            float f11 = 0.0f;
                                            float f12 = 1000.0f;
                                            NAQmzX nAQmzX2 = null;
                                            while (true) {
                                                if (Math.abs(f11 - f10) <= 0.01f) {
                                                    i3 = depth2;
                                                    break;
                                                }
                                                float nccOKIk2y = v9PYFr2V.nccOKIk2y(f10, f11, 2.0f, f11);
                                                float f13 = f10;
                                                int HFMOOd6dn = NAQmzX.ul9uLJUM(nccOKIk2y, f8, min).HFMOOd6dn(BVTLqjNS.QVd7WzeM);
                                                float nRQYckxJL = ModelVideoImportPipeline.nRQYckxJL(Color.red(HFMOOd6dn));
                                                float nRQYckxJL2 = ModelVideoImportPipeline.nRQYckxJL(Color.green(HFMOOd6dn));
                                                float nRQYckxJL3 = ModelVideoImportPipeline.nRQYckxJL(Color.blue(HFMOOd6dn));
                                                float[] fArr = ModelVideoImportPipeline.ul9uLJUM[c2];
                                                float f14 = (nRQYckxJL2 * fArr[c2]) + (nRQYckxJL * fArr[0]);
                                                float f15 = fArr[2];
                                                i3 = depth2;
                                                float efpUr = x81uH1X.efpUr(nRQYckxJL3, f15, f14, 100.0f);
                                                float cbrt = efpUr <= 0.008856452f ? efpUr * 903.2963f : (((float) Math.cbrt(efpUr)) * 116.0f) - 16.0f;
                                                float abs = Math.abs(f3 - cbrt);
                                                if (abs < 0.2f) {
                                                    NAQmzX ezDzCv62 = NAQmzX.ezDzCv6(HFMOOd6dn);
                                                    f2 = cbrt;
                                                    NAQmzX ul9uLJUM = NAQmzX.ul9uLJUM(ezDzCv62.ezDzCv6, ezDzCv62.whjgU, min);
                                                    float f16 = ezDzCv62.ul9uLJUM - ul9uLJUM.ul9uLJUM;
                                                    float f17 = ezDzCv62.l844Z - ul9uLJUM.l844Z;
                                                    float f18 = ezDzCv62.UgSSdblux - ul9uLJUM.UgSSdblux;
                                                    float pow = (float) (Math.pow(Math.sqrt((f18 * f18) + (f17 * f17) + (f16 * f16)), 0.63d) * 1.41d);
                                                    if (pow <= 1.0f) {
                                                        f12 = pow;
                                                        Ads_f9 = abs;
                                                        nAQmzX2 = ezDzCv62;
                                                    }
                                                } else {
                                                    f2 = cbrt;
                                                }
                                                if (Ads_f9 == TimelineKeyframeEngine.ezDzCv6 && f12 == TimelineKeyframeEngine.ezDzCv6) {
                                                    break;
                                                }
                                                if (f2 < f3) {
                                                    f10 = f13;
                                                    f11 = nccOKIk2y;
                                                } else {
                                                    f10 = nccOKIk2y;
                                                }
                                                depth2 = i3;
                                            }
                                            NAQmzX nAQmzX3 = nAQmzX2;
                                            if (c3 == 0) {
                                                if (nAQmzX3 == null) {
                                                    UI_f7 = f8;
                                                } else {
                                                    nAQmzX = nAQmzX3;
                                                    f4 = f8;
                                                }
                                                f8 = v9PYFr2V.nccOKIk2y(UI_f7, f4, 2.0f, f4);
                                                trimStateSet = iArr;
                                                depth2 = i3;
                                                f5 = 100.0f;
                                            } else {
                                                if (nAQmzX3 != null) {
                                                    A05T2PMh = nAQmzX3.HFMOOd6dn(bVTLqjNS);
                                                    break;
                                                }
                                                f8 = v9PYFr2V.nccOKIk2y(UI_f7, f4, 2.0f, f4);
                                                trimStateSet = iArr;
                                                depth2 = i3;
                                                f5 = 100.0f;
                                                c3 = 0;
                                            }
                                        } else {
                                            iArr = trimStateSet;
                                            i3 = depth2;
                                            A05T2PMh = nAQmzX == null ? ModelVideoImportPipeline.A05T2PMh(f3) : nAQmzX.HFMOOd6dn(bVTLqjNS);
                                        }
                                    }
                                }
                                color = A05T2PMh;
                            } else {
                                iArr = trimStateSet;
                                i3 = depth2;
                            }
                            color = (16777215 & color) | (i2 << 24);
                        } else {
                            iArr = trimStateSet;
                            i3 = depth2;
                        }
                        i4 = i6 + 1;
                        if (i4 > iArr3.length) {
                            int[] iArr6 = new int[i6 <= 4 ? 8 : i6 * 2];
                            System.arraycopy(iArr3, 0, iArr6, 0, i6);
                            iArr3 = iArr6;
                        }
                        iArr3[i6] = color;
                        if (i4 > iArr2.length) {
                            ?? r1 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                            System.arraycopy(iArr2, 0, r1, 0, i6);
                            iArr2 = r1;
                        }
                        iArr2[i6] = iArr;
                        iArr2 = iArr2;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i6 = i4;
                        Ads_z = c2;
                        depth2 = i3;
                        i5 = 0;
                        r0 = resources;
                    }
                }
                color = obtainAttributes.getColor(i5, -65281);
                if (!obtainAttributes.hasValue(Ads_z)) {
                }
                char c22 = Ads_z;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                obtainAttributes.recycle();
                attributeCount = attributeSet2.getAttributeCount();
                int[] iArr52 = new int[attributeCount];
                i = i5;
                int i82 = i;
                while (i < attributeCount) {
                }
                int[] trimStateSet2 = StateSet.trimStateSet(iArr52, i82);
                float f42 = TimelineKeyframeEngine.ezDzCv6;
                float f52 = 100.0f;
                if (f3 >= TimelineKeyframeEngine.ezDzCv6) {
                }
                if (f == 1.0f) {
                }
                alpha = (int) ((Color.alpha(color) * f) + 0.5f);
                if (alpha >= 0) {
                }
                if (c == 0) {
                }
                color = (16777215 & color) | (i2 << 24);
                i4 = i6 + 1;
                if (i4 > iArr3.length) {
                }
                iArr3[i6] = color;
                if (i4 > iArr2.length) {
                }
                iArr2[i6] = iArr;
                iArr2 = iArr2;
                attributeSet2 = attributeSet;
                theme2 = theme;
                i6 = i4;
                Ads_z = c22;
                depth2 = i3;
                i5 = 0;
                r0 = resources;
            } else {
                r0 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                Ads_z = Ads_z;
                depth2 = depth2;
                i5 = 0;
            }
        }
        int[] iArr7 = new int[i6];
        int[][] iArr8 = new int[i6][];
        System.arraycopy(iArr3, 0, iArr7, 0, i6);
        System.arraycopy(iArr2, 0, iArr8, 0, i6);
        return new ColorStateList(iArr8, iArr7);
    }
}
