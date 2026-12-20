package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.draw.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class PoseTrack_nYRA3r {
    public static final Eq1ja f6rOkeW = new Eq1ja(14, true);

    public static final void ezDzCv6(NBD6W1 nbd6w1, HwvrvC6 hwvrvC6, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? a9wpCYS.HFMOOd6dn(nbd6w1) : a9wpCYS.ADIKda(nbd6w1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? a9wpCYS.HFMOOd6dn(hwvrvC6) : a9wpCYS.ADIKda(hwvrvC6) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        boolean Ads_z = false;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            boolean z2 = (i2 & Token.DOT) == 32 || ((i2 & 64) != 0 && a9wpCYS.HFMOOd6dn(hwvrvC6));
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z2 || NypfFTf == ss1Var) {
                NypfFTf = new e7eM0d(new WorkMgr_ODfsaj(5, new b70gUx(hwvrvC6, 14, oeH2scV0n)));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            e7eM0d e7em0d = (e7eM0d) NypfFTf;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && a9wpCYS.ADIKda(nbd6w1))) {
                Ads_z = true;
            }
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (Ads_z || NypfFTf2 == ss1Var) {
                NypfFTf2 = new GLRender_Bf9bOH(10, nbd6w1);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            PoseTrack_M5fnhTK.f6rOkeW(e7em0d, (OeH2scV0n) NypfFTf2, f6rOkeW, EffectDef_ahYTF0COw.ABtCvv(1315155414, new PoseTrack_xxMXqPJ(hwvrvC6, 3, nbd6w1), a9wpCYS), a9wpCYS, 3456, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR((Object) nbd6w1, (Object) hwvrvC6, oeH2scV0n, i, 8);
        }
    }

    public static final void f6rOkeW(NBD6W1 nbd6w1, x1eZIHhAu x1ezihhau, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        Context context;
        a9wpCYS.tGbU5au(1904307118);
        int i2 = (a9wpCYS.HFMOOd6dn(nbd6w1) ? 4 : 2) | i | (a9wpCYS.ADIKda(x1ezihhau) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                a9wpCYS.rinpGNjq6(-1009462744);
                context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-1009413640);
                a9wpCYS.VqSO4Lt(false);
                context = null;
            }
            boolean ADIKda = a9wpCYS.ADIKda(x1ezihhau) | ((i2 & 14) == 4) | a9wpCYS.ADIKda(context);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new f1nT5(8, x1ezihhau, context, nbd6w1);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            a9wpCYS2 = a9wpCYS;
            PoseTrack_bAV3M.whjgU(null, null, (dLG4I) NypfFTf, a9wpCYS2, 0, 3);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(nbd6w1, x1ezihhau, i, 6);
        }
    }

    public static final void ul9uLJUM(xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1392105195);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            jtMa5 jtma5 = blasLsZbZ.f6rOkeW;
            PoseTrack_I5TUgJER i5TUgJER2 = hHi9mQZa.f6rOkeW;
            EffectDef_gFtJR2g0.LyrUgTu(xxxbs8, jtma5, i5TUgJER, a9wpCYS, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LIGBr(xxxbs8, i5TUgJER, i, i3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:229:0x0285, code lost:
    
        r25 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x05f8, code lost:
    
        r2 = new defpackage.P0YxgkR(r22.whjgU(), r8 | r14.whjgU);
        r13.f6rOkeW.put(r15, new java.lang.ref.WeakReference(r2));
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final int i, long j, PoseTrack_A9wpCYS a9wpCYS, final int i2) {
        final int i3;
        int i4;
        TypedValue typedValue;
        int i5;
        int i6;
        boolean Ads_z;
        Object obj;
        bMLWfak7N jCqpS3s1;
        Object aWCbWhO;
        XmlResourceParser xmlResourceParser;
        long j2;
        long j3;
        int i7;
        int Ads_i8;
        int UI_i9;
        char c;
        int i10;
        TypedArray obtainStyledAttributes;
        int i11;
        TypedArray obtainStyledAttributes2;
        int i12;
        char c2;
        int i13;
        ColorStateList colorStateList;
        final long j4 = j;
        a9wpCYS.tGbU5au(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (a9wpCYS.l844Z(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.UgSSdblux(j4) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & 19) != 18)) {
            GYt7G gYt7G = AndroidCompositionLocals_androidKt.whjgU;
            Context context = (Context) a9wpCYS.QVd7WzeM(gYt7G);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(context) | ((i4 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            int intValue = ((Number) NypfFTf).intValue();
            if (intValue == -1) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i14 = 0;
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: UlVlM19
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i15 = i14;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i16 = i2;
                            long j5 = j4;
                            int i17 = i3;
                            PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                            ((Integer) obj3).getClass();
                            switch (i15) {
                                case 0:
                                    PoseTrack_nYRA3r.whjgU(i17, j5, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i16 | 1));
                                    break;
                                default:
                                    PoseTrack_nYRA3r.whjgU(i17, j5, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i16 | 1));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            Context context2 = (Context) a9wpCYS.QVd7WzeM(gYt7G);
            Resources resources = (Resources) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.ezDzCv6);
            NxckT nxckT = (NxckT) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.l844Z);
            synchronized (nxckT) {
                typedValue = (TypedValue) nxckT.f6rOkeW.whjgU(intValue);
                if (typedValue == null) {
                    typedValue = new TypedValue();
                    resources.getValue(intValue, typedValue, true);
                    Gd97N gd97N = nxckT.f6rOkeW;
                    int ul9uLJUM = gd97N.ul9uLJUM(intValue);
                    i5 = 32;
                    Object[] objArr = gd97N.ezDzCv6;
                    Object obj2 = objArr[ul9uLJUM];
                    gd97N.whjgU[ul9uLJUM] = intValue;
                    objArr[ul9uLJUM] = typedValue;
                } else {
                    i5 = 32;
                }
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence == null || !FrFCZD.Je7HgT(charSequence, ".xml")) {
                i6 = i4;
                Ads_z = true;
                a9wpCYS.rinpGNjq6(-1771631096);
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(context2.getTheme()) | a9wpCYS.HFMOOd6dn(charSequence) | a9wpCYS.l844Z(intValue);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf2 == FIgRr.f6rOkeW) {
                    obj = null;
                    try {
                        Drawable drawable = resources.getDrawable(intValue, null);
                        drawable.getClass();
                        Object d1cbl = new Graphics_d1CbL(((BitmapDrawable) drawable).getBitmap());
                        a9wpCYS.IlzY9q(d1cbl);
                        NypfFTf2 = d1cbl;
                    } catch (Exception e) {
                        throw new FVZOGnye(5, "Error attempting to load resource: " + ((Object) charSequence), e);
                    }
                } else {
                    obj = null;
                }
                jCqpS3s1 = new JCqpS3s1((Graphics_d1CbL) NypfFTf2, (r2.f6rOkeW.getHeight() & 4294967295L) | (r2.f6rOkeW.getWidth() << i5));
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-1771786530);
                Resources.Theme theme = context2.getTheme();
                int i15 = typedValue.changingConfigurations;
                LpbzFiZgh lpbzFiZgh = (LpbzFiZgh) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.ul9uLJUM);
                XOtAo xOtAo = new XOtAo(theme, intValue);
                WeakReference weakReference = (WeakReference) lpbzFiZgh.f6rOkeW.get(xOtAo);
                P0YxgkR p0YxgkR = weakReference != null ? (P0YxgkR) weakReference.get() : null;
                if (p0YxgkR == null) {
                    XmlResourceParser xml = resources.getXml(intValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (!EffectDef_kpF3wsvz.efpUr(xml.getName(), "vector")) {
                        Analytics_hLre3N.wZgCypW("Only VectorDrawables and rasterized asset types are supported PoseTrack_ex. PNG, JPG, WEBP");
                        return;
                    }
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    gSqf2 gsqf2 = new gSqf2(xml);
                    int[] iArr = EffectDef_mkhcLAB.f6rOkeW;
                    TypedArray obtainAttributes = theme == null ? resources.obtainAttributes(asAttributeSet, iArr) : theme.obtainStyledAttributes(asAttributeSet, iArr, 0, 0);
                    gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                    boolean z2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null ? obtainAttributes.getBoolean(5, false) : false;
                    gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                    float whjgU = gsqf2.whjgU(obtainAttributes, "viewportWidth", 7, TimelineKeyframeEngine.ezDzCv6);
                    float whjgU2 = gsqf2.whjgU(obtainAttributes, "viewportHeight", 8, TimelineKeyframeEngine.ezDzCv6);
                    if (whjgU <= TimelineKeyframeEngine.ezDzCv6) {
                        throw new XmlPullParserException(obtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
                    }
                    if (whjgU2 <= TimelineKeyframeEngine.ezDzCv6) {
                        throw new XmlPullParserException(obtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
                    }
                    float dimension = obtainAttributes.getDimension(3, TimelineKeyframeEngine.ezDzCv6);
                    gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                    float dimension2 = obtainAttributes.getDimension(2, TimelineKeyframeEngine.ezDzCv6);
                    gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                    if (obtainAttributes.hasValue(1)) {
                        TypedValue typedValue2 = new TypedValue();
                        obtainAttributes.getValue(1, typedValue2);
                        if (typedValue2.type == 2) {
                            xmlResourceParser = xml;
                            j3 = FLGa5.yzolvGg;
                            i7 = obtainAttributes.getInt(6, -1);
                            gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                            if (i7 != -1) {
                                if (i7 == 3) {
                                    Ads_i8 = 3;
                                } else if (i7 != 5) {
                                    if (i7 != 9) {
                                        switch (i7) {
                                            case 14:
                                                Ads_i8 = 13;
                                                break;
                                            case 15:
                                                Ads_i8 = 14;
                                                break;
                                            case 16:
                                                Ads_i8 = 12;
                                                break;
                                        }
                                    } else {
                                        Ads_i8 = 9;
                                    }
                                }
                                float f = dimension / resources.getDisplayMetrics().density;
                                float f2 = dimension2 / resources.getDisplayMetrics().density;
                                obtainAttributes.recycle();
                                d5fsFvv1S d5fsfvv1s = new d5fsFvv1S(null, f, f2, whjgU, whjgU2, j3, Ads_i8, z2, 1);
                                int i16 = 0;
                                while (true) {
                                    if (xmlResourceParser.getEventType() != 1) {
                                        Ads_z = (xmlResourceParser.getDepth() < 1 && xmlResourceParser.getEventType() == 3) ? true : true;
                                        List list = iSrlW8ZYG.ADIKda;
                                        XmlPullParser xmlPullParser = gsqf2.f6rOkeW;
                                        OYFP5 oyfp5 = gsqf2.ezDzCv6;
                                        int i17 = i4;
                                        int eventType = xmlPullParser.getEventType();
                                        int i18 = i15;
                                        if (eventType != 2) {
                                            if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                                int i19 = i16 + 1;
                                                for (int i20 = 0; i20 < i19; i20++) {
                                                    ArrayList arrayList = d5fsfvv1s.ADIKda;
                                                    if (d5fsfvv1s.QVd7WzeM) {
                                                        C7CkTP.whjgU("ImageVector.Builder Net_is single use, create a new instance to create a new ImageVector");
                                                    }
                                                    Onxvdf onxvdf = (Onxvdf) arrayList.remove(arrayList.size() - 1);
                                                    ((Onxvdf) arrayList.get(arrayList.size() - 1)).AAWjF6fH.add(new TKw6KU(onxvdf.f6rOkeW, onxvdf.whjgU, onxvdf.ezDzCv6, onxvdf.ul9uLJUM, onxvdf.l844Z, onxvdf.UgSSdblux, onxvdf.HFMOOd6dn, onxvdf.pCMOplmOO, onxvdf.ADIKda, onxvdf.AAWjF6fH));
                                                }
                                                i16 = 0;
                                                c = '\t';
                                                xmlResourceParser.next();
                                                i4 = i17;
                                                i15 = i18;
                                            }
                                            UI_i9 = i16;
                                            c = '\t';
                                        } else {
                                            String name = xmlPullParser.getName();
                                            if (name != null) {
                                                int hashCode = name.hashCode();
                                                UI_i9 = i16;
                                                if (hashCode != -1649314686) {
                                                    if (hashCode != 3433509) {
                                                        if (hashCode == 98629247 && name.equals("group")) {
                                                            int[] iArr2 = EffectDef_mkhcLAB.whjgU;
                                                            TypedArray obtainAttributes2 = theme == null ? resources.obtainAttributes(asAttributeSet, iArr2) : theme.obtainStyledAttributes(asAttributeSet, iArr2, 0, 0);
                                                            gsqf2.ezDzCv6(obtainAttributes2.getChangingConfigurations());
                                                            float whjgU3 = gsqf2.whjgU(obtainAttributes2, "rotation", 5, TimelineKeyframeEngine.ezDzCv6);
                                                            float f3 = obtainAttributes2.getFloat(1, TimelineKeyframeEngine.ezDzCv6);
                                                            gsqf2.ezDzCv6(obtainAttributes2.getChangingConfigurations());
                                                            float f4 = obtainAttributes2.getFloat(2, TimelineKeyframeEngine.ezDzCv6);
                                                            gsqf2.ezDzCv6(obtainAttributes2.getChangingConfigurations());
                                                            float whjgU4 = gsqf2.whjgU(obtainAttributes2, "scaleX", 3, 1.0f);
                                                            float whjgU5 = gsqf2.whjgU(obtainAttributes2, "scaleY", 4, 1.0f);
                                                            float whjgU6 = gsqf2.whjgU(obtainAttributes2, "translateX", 6, TimelineKeyframeEngine.ezDzCv6);
                                                            float whjgU7 = gsqf2.whjgU(obtainAttributes2, "translateY", 7, TimelineKeyframeEngine.ezDzCv6);
                                                            String string = obtainAttributes2.getString(0);
                                                            gsqf2.ezDzCv6(obtainAttributes2.getChangingConfigurations());
                                                            String str = string == null ? "" : string;
                                                            obtainAttributes2.recycle();
                                                            int DataModel_i21 = eYdkT.f6rOkeW;
                                                            if (d5fsfvv1s.QVd7WzeM) {
                                                                C7CkTP.whjgU("ImageVector.Builder Net_is single use, create a new instance to create a new ImageVector");
                                                            }
                                                            d5fsfvv1s.ADIKda.add(new Onxvdf(str, whjgU3, f3, f4, whjgU4, whjgU5, whjgU6, whjgU7, list, 512));
                                                            i16 = UI_i9;
                                                            c = '\t';
                                                        }
                                                    } else if (name.equals("path")) {
                                                        int[] iArr3 = EffectDef_mkhcLAB.ezDzCv6;
                                                        if (theme == null) {
                                                            obtainStyledAttributes2 = resources.obtainAttributes(asAttributeSet, iArr3);
                                                            i11 = 0;
                                                        } else {
                                                            i11 = 0;
                                                            obtainStyledAttributes2 = theme.obtainStyledAttributes(asAttributeSet, iArr3, 0, 0);
                                                        }
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                                            Analytics_hLre3N.wZgCypW("No path data available");
                                                            return;
                                                        }
                                                        String string2 = obtainStyledAttributes2.getString(i11);
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        String str2 = string2 == null ? "" : string2;
                                                        String string3 = obtainStyledAttributes2.getString(2);
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        if (string3 == null) {
                                                            int i22 = eYdkT.f6rOkeW;
                                                        } else {
                                                            list = OYFP5.ezDzCv6(oyfp5, string3);
                                                        }
                                                        List list2 = list;
                                                        pv f6rOkeW2 = gsqf2.f6rOkeW(obtainStyledAttributes2, theme, "fillColor", 1);
                                                        float whjgU8 = gsqf2.whjgU(obtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                                                        int i23 = !EffectDef_b7ZaW2Sr.l844Z(gsqf2.f6rOkeW, "strokeLineCap") ? -1 : obtainStyledAttributes2.getInt(8, -1);
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        if (i23 != 0) {
                                                            if (i23 == 1) {
                                                                i12 = 1;
                                                            } else if (i23 == 2) {
                                                                i12 = 2;
                                                            }
                                                            if (EffectDef_b7ZaW2Sr.l844Z(gsqf2.f6rOkeW, "strokeLineJoin")) {
                                                                i13 = -1;
                                                                c2 = '\t';
                                                            } else {
                                                                c2 = '\t';
                                                                i13 = obtainStyledAttributes2.getInt(9, -1);
                                                            }
                                                            gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                            int i24 = i13 == 0 ? i13 != 1 ? 2 : 1 : 0;
                                                            float whjgU9 = gsqf2.whjgU(obtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                                            pv f6rOkeW3 = gsqf2.f6rOkeW(obtainStyledAttributes2, theme, "strokeColor", 3);
                                                            float whjgU10 = gsqf2.whjgU(obtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                                            float whjgU11 = gsqf2.whjgU(obtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                                            float whjgU12 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                                            float whjgU13 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathOffset", 7, TimelineKeyframeEngine.ezDzCv6);
                                                            float whjgU14 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathStart", 5, TimelineKeyframeEngine.ezDzCv6);
                                                            int i25 = EffectDef_b7ZaW2Sr.l844Z(gsqf2.f6rOkeW, "fillType") ? 0 : obtainStyledAttributes2.getInt(13, 0);
                                                            gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                            obtainStyledAttributes2.recycle();
                                                            Shader shader = (Shader) f6rOkeW2.QVd7WzeM;
                                                            int i26 = f6rOkeW2.AAWjF6fH;
                                                            GzURhGOF lfEb3 = (shader == null && i26 == 0) ? null : shader == null ? new LfEb3(shader, 0) : new T6lqm57d(Timeline_an1.whjgU(i26));
                                                            Shader shader2 = (Shader) f6rOkeW3.QVd7WzeM;
                                                            int i27 = f6rOkeW3.AAWjF6fH;
                                                            GzURhGOF lfEb32 = (shader2 == null && i27 == 0) ? null : shader2 != null ? new LfEb3(shader2, 0) : new T6lqm57d(Timeline_an1.whjgU(i27));
                                                            int i28 = i25 != 0 ? 0 : 1;
                                                            if (d5fsfvv1s.QVd7WzeM) {
                                                                C7CkTP.whjgU("ImageVector.Builder Net_is single use, create a new instance to create a new ImageVector");
                                                            }
                                                            ((Onxvdf) d5fsfvv1s.ADIKda.get(r2.size() - 1)).AAWjF6fH.add(new gzxc75wb4(str2, list2, i28, lfEb3, whjgU8, lfEb32, whjgU10, whjgU11, i12, i24, whjgU9, whjgU14, whjgU12, whjgU13));
                                                            c = c2;
                                                            i16 = UI_i9;
                                                        }
                                                        i12 = 0;
                                                        if (EffectDef_b7ZaW2Sr.l844Z(gsqf2.f6rOkeW, "strokeLineJoin")) {
                                                        }
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        if (i13 == 0) {
                                                        }
                                                        float whjgU92 = gsqf2.whjgU(obtainStyledAttributes2, "strokeMiterLimit", 10, 1.0f);
                                                        pv f6rOkeW32 = gsqf2.f6rOkeW(obtainStyledAttributes2, theme, "strokeColor", 3);
                                                        float whjgU102 = gsqf2.whjgU(obtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                                        float whjgU112 = gsqf2.whjgU(obtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                                        float whjgU122 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                                        float whjgU132 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathOffset", 7, TimelineKeyframeEngine.ezDzCv6);
                                                        float whjgU142 = gsqf2.whjgU(obtainStyledAttributes2, "trimPathStart", 5, TimelineKeyframeEngine.ezDzCv6);
                                                        if (EffectDef_b7ZaW2Sr.l844Z(gsqf2.f6rOkeW, "fillType")) {
                                                        }
                                                        gsqf2.ezDzCv6(obtainStyledAttributes2.getChangingConfigurations());
                                                        obtainStyledAttributes2.recycle();
                                                        Shader shader3 = (Shader) f6rOkeW2.QVd7WzeM;
                                                        int i262 = f6rOkeW2.AAWjF6fH;
                                                        if (shader3 == null) {
                                                            Shader shader22 = (Shader) f6rOkeW32.QVd7WzeM;
                                                            int i272 = f6rOkeW32.AAWjF6fH;
                                                            if (shader22 == null) {
                                                                if (i25 != 0) {
                                                                }
                                                                if (d5fsfvv1s.QVd7WzeM) {
                                                                }
                                                                ((Onxvdf) d5fsfvv1s.ADIKda.get(r2.size() - 1)).AAWjF6fH.add(new gzxc75wb4(str2, list2, i28, lfEb3, whjgU8, lfEb32, whjgU102, whjgU112, i12, i24, whjgU92, whjgU142, whjgU122, whjgU132));
                                                                c = c2;
                                                                i16 = UI_i9;
                                                            }
                                                            if (i25 != 0) {
                                                            }
                                                            if (d5fsfvv1s.QVd7WzeM) {
                                                            }
                                                            ((Onxvdf) d5fsfvv1s.ADIKda.get(r2.size() - 1)).AAWjF6fH.add(new gzxc75wb4(str2, list2, i28, lfEb3, whjgU8, lfEb32, whjgU102, whjgU112, i12, i24, whjgU92, whjgU142, whjgU122, whjgU132));
                                                            c = c2;
                                                            i16 = UI_i9;
                                                        }
                                                        Shader shader222 = (Shader) f6rOkeW32.QVd7WzeM;
                                                        int i2722 = f6rOkeW32.AAWjF6fH;
                                                        if (shader222 == null) {
                                                        }
                                                        if (i25 != 0) {
                                                        }
                                                        if (d5fsfvv1s.QVd7WzeM) {
                                                        }
                                                        ((Onxvdf) d5fsfvv1s.ADIKda.get(r2.size() - 1)).AAWjF6fH.add(new gzxc75wb4(str2, list2, i28, lfEb3, whjgU8, lfEb32, whjgU102, whjgU112, i12, i24, whjgU92, whjgU142, whjgU122, whjgU132));
                                                        c = c2;
                                                        i16 = UI_i9;
                                                    }
                                                    c = '\t';
                                                } else {
                                                    c = '\t';
                                                    if (name.equals("clip-path")) {
                                                        int[] iArr4 = EffectDef_mkhcLAB.ul9uLJUM;
                                                        if (theme == null) {
                                                            obtainStyledAttributes = resources.obtainAttributes(asAttributeSet, iArr4);
                                                            i10 = 0;
                                                        } else {
                                                            i10 = 0;
                                                            obtainStyledAttributes = theme.obtainStyledAttributes(asAttributeSet, iArr4, 0, 0);
                                                        }
                                                        gsqf2.ezDzCv6(obtainStyledAttributes.getChangingConfigurations());
                                                        String string4 = obtainStyledAttributes.getString(i10);
                                                        gsqf2.ezDzCv6(obtainStyledAttributes.getChangingConfigurations());
                                                        String str3 = string4 == null ? "" : string4;
                                                        String string5 = obtainStyledAttributes.getString(1);
                                                        gsqf2.ezDzCv6(obtainStyledAttributes.getChangingConfigurations());
                                                        if (string5 == null) {
                                                            int i29 = eYdkT.f6rOkeW;
                                                        } else {
                                                            list = OYFP5.ezDzCv6(oyfp5, string5);
                                                        }
                                                        List list3 = list;
                                                        obtainStyledAttributes.recycle();
                                                        if (d5fsfvv1s.QVd7WzeM) {
                                                            C7CkTP.whjgU("ImageVector.Builder Net_is single use, create a new instance to create a new ImageVector");
                                                        }
                                                        d5fsfvv1s.ADIKda.add(new Onxvdf(str3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, list3, 512));
                                                        i16 = UI_i9 + 1;
                                                    }
                                                }
                                                xmlResourceParser.next();
                                                i4 = i17;
                                                i15 = i18;
                                            }
                                            UI_i9 = i16;
                                            c = '\t';
                                        }
                                        i16 = UI_i9;
                                        xmlResourceParser.next();
                                        i4 = i17;
                                        i15 = i18;
                                    }
                                }
                            }
                            Ads_i8 = 5;
                            float f5 = dimension / resources.getDisplayMetrics().density;
                            float f22 = dimension2 / resources.getDisplayMetrics().density;
                            obtainAttributes.recycle();
                            d5fsFvv1S d5fsfvv1s2 = new d5fsFvv1S(null, f5, f22, whjgU, whjgU2, j3, Ads_i8, z2, 1);
                            int i162 = 0;
                            while (true) {
                                if (xmlResourceParser.getEventType() != 1) {
                                }
                                xmlResourceParser.next();
                                i4 = i17;
                                i15 = i18;
                            }
                        } else {
                            if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
                                TypedValue typedValue3 = new TypedValue();
                                obtainAttributes.getValue(1, typedValue3);
                                int i30 = typedValue3.type;
                                if (i30 == 2) {
                                    throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                                }
                                if (i30 < 28 || i30 > 31) {
                                    Resources resources2 = obtainAttributes.getResources();
                                    xmlResourceParser = xml;
                                    int resourceId = obtainAttributes.getResourceId(1, 0);
                                    ThreadLocal threadLocal = kJmvDcAZS.f6rOkeW;
                                    try {
                                        colorStateList = kJmvDcAZS.f6rOkeW(resources2, resources2.getXml(resourceId), theme);
                                    } catch (Exception unused) {
                                    }
                                } else {
                                    colorStateList = ColorStateList.valueOf(typedValue3.data);
                                    xmlResourceParser = xml;
                                }
                                gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                                j2 = colorStateList == null ? Timeline_an1.whjgU(colorStateList.getDefaultColor()) : FLGa5.yzolvGg;
                            } else {
                                xmlResourceParser = xml;
                            }
                            colorStateList = null;
                            gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                            if (colorStateList == null) {
                            }
                        }
                    } else {
                        xmlResourceParser = xml;
                        j2 = FLGa5.yzolvGg;
                    }
                    j3 = j2;
                    i7 = obtainAttributes.getInt(6, -1);
                    gsqf2.ezDzCv6(obtainAttributes.getChangingConfigurations());
                    if (i7 != -1) {
                    }
                    Ads_i8 = 5;
                    float f52 = dimension / resources.getDisplayMetrics().density;
                    float f222 = dimension2 / resources.getDisplayMetrics().density;
                    obtainAttributes.recycle();
                    d5fsFvv1S d5fsfvv1s22 = new d5fsFvv1S(null, f52, f222, whjgU, whjgU2, j3, Ads_i8, z2, 1);
                    int i1622 = 0;
                    while (true) {
                        if (xmlResourceParser.getEventType() != 1) {
                        }
                        xmlResourceParser.next();
                        i4 = i17;
                        i15 = i18;
                    }
                } else {
                    i6 = i4;
                    Ads_z = true;
                }
                bMLWfak7N u7AVZt5 = PoseTrack_HQZUzW.u7AVZt5(p0YxgkR.f6rOkeW, a9wpCYS);
                a9wpCYS.VqSO4Lt(false);
                jCqpS3s1 = u7AVZt5;
                obj = null;
            }
            boolean z3 = (i6 & Token.DOT) == i5 ? Ads_z : false;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (z3 || NypfFTf3 == FIgRr.f6rOkeW) {
                if (j == 16) {
                    j4 = j;
                    aWCbWhO = obj;
                } else {
                    j4 = j;
                    aWCbWhO = new Graphics_AWCbWhO(j4, 5);
                }
                a9wpCYS.IlzY9q(aWCbWhO);
                NypfFTf3 = aWCbWhO;
            } else {
                j4 = j;
            }
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.ul9uLJUM(K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, BD4Lg7.l844Z), jCqpS3s1, pK9WRK.whjgU, (pI9VjHN) NypfFTf3, 22), a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final int i31 = 1;
            v1apS2.ul9uLJUM = new HZG6iE9() { // from class: UlVlM19
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj22, Object obj3) {
                    int i152 = i31;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i163 = i2;
                    long j5 = j4;
                    int i172 = i;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj22;
                    ((Integer) obj3).getClass();
                    switch (i152) {
                        case 0:
                            PoseTrack_nYRA3r.whjgU(i172, j5, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i163 | 1));
                            break;
                        default:
                            PoseTrack_nYRA3r.whjgU(i172, j5, a9wpCYS2, PoseTrack_m6rBuRHqC.YjE2wtb2(i163 | 1));
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }
}
