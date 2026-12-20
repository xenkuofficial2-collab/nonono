package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.ObjectInputStream;
import java.Ads_io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_t4HKSl2w {
    public static PKZt48 ezDzCv6;
    public static PKZt48 ul9uLJUM;
    public static PKZt48 whjgU;
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ EffectDef_t4HKSl2w(int i) {
        this.f6rOkeW = i;
    }

    public static final String AAWjF6fH(clnTCv2M clntcv2m, String str) {
        clntcv2m.getClass();
        str.getClass();
        return v9PYFr2V.ETXmI(clntcv2m.e3HaO4Wz(), " · ", str);
    }

    public static final PKZt48 ADIKda() {
        PKZt48 pKZt48 = ul9uLJUM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Videocam", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(17.0f, 10.5f);
        ol8hshfc.yzolvGg(7.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        ol8hshfc.UgSSdblux(4.0f);
        ol8hshfc.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        ol8hshfc.LyrUgTu(10.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        ol8hshfc.HFMOOd6dn(12.0f);
        ol8hshfc.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.0f, -0.45f, 1.0f, -1.0f);
        ol8hshfc.LyrUgTu(-3.5f);
        ol8hshfc.ADIKda(4.0f, 4.0f);
        ol8hshfc.LyrUgTu(-11.0f);
        ol8hshfc.ADIKda(-4.0f, 4.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ul9uLJUM = whjgU2;
        return whjgU2;
    }

    public static void ETXmI(TextView textView, int i) {
        if (i < 0) {
            Analytics_hLre3N.whjgU();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static irhUyHa1 HFMOOd6dn(Graphics_x1Zv2n5 x1zv2n5) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new irhUyHa1(UI_oPCxjDsMs.ETXmI(x1zv2n5));
        }
        TextPaint textPaint = new TextPaint(x1zv2n5.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = x1zv2n5.getBreakStrategy();
        int hyphenationFrequency = x1zv2n5.getHyphenationFrequency();
        if (x1zv2n5.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i < 28 || (x1zv2n5.getInputType() & 15) != 3) {
                boolean Ads_z = x1zv2n5.getLayoutDirection() == 1;
                switch (x1zv2n5.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (Ads_z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(UI_oPCxjDsMs.ul9uLJUM(DecimalFormatSymbols.getInstance(x1zv2n5.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new irhUyHa1(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final Timeline_xsf5Ve8AE K9OlLG(Timeline_xsf5Ve8AE xsf5ve8ae, String str, int i) {
        int Nz1TwXGk;
        xsf5ve8ae.getClass();
        ArrayList arrayList = new ArrayList(xsf5ve8ae.HFMOOd6dn.ezDzCv6());
        int indexOf = arrayList.indexOf(str);
        if (indexOf < 0 || (Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(indexOf + i, 0, arrayList.size() - 1)) == indexOf) {
            return xsf5ve8ae;
        }
        arrayList.add(Nz1TwXGk, arrayList.remove(indexOf));
        return Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, OfhZnUJa.f6rOkeW(xsf5ve8ae.HFMOOd6dn, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, null, arrayList, 65535), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535);
    }

    public static TextView LjzdkTaiR(Context context, String str, int i, int i2, float f, String str2) {
        TextView textView = new TextView(context);
        textView.setTag(str2);
        nccOKIk2y(textView, -2, -2);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        textView.setTextAppearance(context, i);
        textView.setTextColor(i2);
        textView.setText(str);
        return textView;
    }

    public static final Timeline_xsf5Ve8AE LyrUgTu(Timeline_xsf5Ve8AE xsf5ve8ae, w2wd8d w2wd8dVar) {
        int i;
        Object obj;
        String pCMOplmOO;
        OfhZnUJa f6rOkeW;
        String pCMOplmOO2;
        xsf5ve8ae.getClass();
        OfhZnUJa ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
        w2wd8dVar.getClass();
        int i2 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
        if (i2 == 1) {
            i = 3;
        } else {
            if (i2 != 2 && i2 != 3) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
            i = 2;
        }
        Iterator it = new yLL1s(1, i, 1).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                obj = null;
                break;
            }
            obj = vga4y9fVar.next();
            int intValue = ((Number) obj).intValue();
            int i3 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
            if (i3 == 1) {
                pCMOplmOO2 = lwH0w.pCMOplmOO(intValue, "R");
            } else if (i3 == 2) {
                pCMOplmOO2 = lwH0w.pCMOplmOO(intValue, "W");
            } else {
                if (i3 != 3) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                pCMOplmOO2 = lwH0w.pCMOplmOO(intValue, "E");
            }
            if (ofhZnUJa.whjgU(pCMOplmOO2) == null) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return null;
        }
        int intValue2 = num.intValue();
        int i4 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
        if (i4 == 1) {
            pCMOplmOO = lwH0w.pCMOplmOO(intValue2, "R");
        } else if (i4 == 2) {
            pCMOplmOO = lwH0w.pCMOplmOO(intValue2, "W");
        } else {
            if (i4 != 3) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
            pCMOplmOO = lwH0w.pCMOplmOO(intValue2, "E");
        }
        if (pCMOplmOO.equals("R1")) {
            f6rOkeW = OfhZnUJa.f6rOkeW(xsf5ve8ae.HFMOOd6dn, null, false, null, null, true, null, null, null, null, false, null, false, null, null, false, null, null, 131055);
        } else {
            boolean equals = pCMOplmOO.equals("W1");
            OfhZnUJa ofhZnUJa2 = xsf5ve8ae.HFMOOd6dn;
            if (equals) {
                f6rOkeW = OfhZnUJa.f6rOkeW(ofhZnUJa2, null, false, null, null, false, null, null, null, null, false, null, true, null, null, false, null, null, 129023);
            } else {
                f6rOkeW = OfhZnUJa.f6rOkeW(ofhZnUJa2, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, BVWVeKmIb.Iae6nVod2(ofhZnUJa2.K9OlLG, new QardIN(w2wd8dVar, intValue2, (uWIsa4O) null, (YUcJTl) null, (shc8cS) null, (QnTFb4O) null, false, (String) null, false, 1020)), null, 98303);
            }
        }
        return Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, OfhZnUJa.f6rOkeW(f6rOkeW, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, null, BVWVeKmIb.Iae6nVod2(ofhZnUJa.ezDzCv6(), pCMOplmOO), 65535), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        r2 = r2.getSupportedPerformancePoints();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int O6GpiiET(boolean Ads_z) {
        List supportedPerformancePoints;
        boolean covers;
        try {
            f32 f32Var = new f32();
            f32Var.l844Z("video/avc");
            i42 i42Var = new i42(f32Var);
            String str = i42Var.wZgCypW;
            if (str != null) {
                List f6rOkeW = MediaCodec_d52.f6rOkeW(str, Ads_z, false);
                String ul9uLJUM2 = MediaCodec_d52.ul9uLJUM(i42Var);
                Iterable f6rOkeW2 = ul9uLJUM2 == null ? l51.yzolvGg : MediaCodec_d52.f6rOkeW(ul9uLJUM2, Ads_z, false);
                d41 d41Var = h41.AAWjF6fH;
                c41 c41Var = new c41(4);
                c41Var.whjgU(f6rOkeW);
                c41Var.whjgU(f6rOkeW2);
                l51 UgSSdblux = c41Var.UgSSdblux();
                for (int i = 0; i < UgSSdblux.ETXmI; i++) {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodec_u42) UgSSdblux.get(i)).ul9uLJUM.getVideoCapabilities();
                    if (videoCapabilities != null && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
                        MediaCodec_glQZ3n.udFZ2CUi();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint pCMOplmOO = MediaCodec_glQZ3n.pCMOplmOO();
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            covers = MediaCodec_glQZ3n.AAWjF6fH(supportedPerformancePoints.get(i2)).covers(pCMOplmOO);
                            if (covers) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (b52 unused) {
        }
        return 0;
    }

    public static void QVd7WzeM(TextView textView, int i) {
        if (i < 0) {
            Analytics_hLre3N.whjgU();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            UI_oPCxjDsMs.bZnQgG(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static final PKZt48 UgSSdblux() {
        PKZt48 pKZt48 = whjgU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(17.65f, 6.35f);
        HFMOOd6dn.ul9uLJUM(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
        HFMOOd6dn.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -7.99f, 3.58f, -7.99f, 8.0f);
        HFMOOd6dn.ETXmI(3.57f, 8.0f, 7.99f, 8.0f);
        HFMOOd6dn.l844Z(3.73f, TimelineKeyframeEngine.ezDzCv6, 6.84f, -2.55f, 7.73f, -6.0f);
        HFMOOd6dn.HFMOOd6dn(-2.08f);
        HFMOOd6dn.l844Z(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
        HFMOOd6dn.l844Z(-3.31f, TimelineKeyframeEngine.ezDzCv6, -6.0f, -2.69f, -6.0f, -6.0f);
        HFMOOd6dn.ETXmI(2.69f, -6.0f, 6.0f, -6.0f);
        HFMOOd6dn.l844Z(1.66f, TimelineKeyframeEngine.ezDzCv6, 3.14f, 0.69f, 4.22f, 1.78f);
        HFMOOd6dn.pCMOplmOO(13.0f, 11.0f);
        HFMOOd6dn.HFMOOd6dn(7.0f);
        HFMOOd6dn.yzolvGg(4.0f);
        HFMOOd6dn.ADIKda(-2.35f, 2.35f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        whjgU = whjgU2;
        return whjgU2;
    }

    public static int VqSO4Lt(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static final long ezDzCv6(float f, long j, float f2, float f3, float f4, float f5, VjcHj vjcHj) {
        float intBitsToFloat = ((vjcHj.f6rOkeW - (f2 / 2.0f)) * f3) + Float.intBitsToFloat((int) (j >> 32)) + (f / 2.0f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float f6 = (vjcHj.whjgU - (f5 / 2.0f)) * f3;
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f6 + intBitsToFloat2 + (f4 / 2.0f)) & 4294967295L);
    }

    public static final void f6rOkeW(pbcfT pbcft, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        pbcfT pbcft2;
        int i2;
        pbcfT pbcft3;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1888553799);
        int i3 = i | (a9wpCYS2.l844Z(pbcft.ordinal()) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int i4 = 3;
            uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i4, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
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
            boolean Ads_z = false;
            PoseTrack_SOH0xex.whjgU(clntcv2m.q1hLB4(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            boolean z2 = true;
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i4, Ads_z ? (byte) 1 : (byte) 0));
            float f = 1.0f;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(xckivj, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, hnbcH2);
            a9wpCYS.rinpGNjq6(837634014);
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(pbcfT.NONE, clntcv2m.MlITu3Std()), new DataModel_yluye(pbcfT.FRAME_BLEND, clntcv2m.DnaEf()), new DataModel_yluye(pbcfT.OPTICAL_FLOW, clntcv2m.FDgQYRHdb()))) {
                pbcfT pbcft4 = (pbcfT) yluyeVar.ADIKda;
                String str = (String) yluyeVar.AAWjF6fH;
                xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(new LayoutWeightElement(f, z2), 32.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
                boolean l844Z = a9wpCYS.l844Z(pbcft4.ordinal()) | ((i3 & 14) == 4 ? z2 : Ads_z) | ((i3 & Token.DOT) == 32 ? z2 : Ads_z);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (l844Z || NypfFTf == FIgRr.f6rOkeW) {
                    i2 = 18;
                    pbcft3 = pbcft;
                    NypfFTf = new GLRender_XMYt1(i2, pbcft4, pbcft3, dlg4i);
                    a9wpCYS.IlzY9q(NypfFTf);
                } else {
                    i2 = 18;
                    pbcft3 = pbcft;
                }
                xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, Ads_z);
                int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi5);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH3);
                boolean z3 = z2;
                AudioDecodeAAC_Merged.pCMOplmOO(str, null, pbcft4 == pbcft3 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27648, 994);
                a9wpCYS.VqSO4Lt(z3);
                z2 = z3;
                Ads_z = false;
                f = 1.0f;
            }
            pbcft2 = pbcft;
            boolean Ads_z4 = Ads_z;
            boolean z5 = z2;
            a9wpCYS.VqSO4Lt(Ads_z4);
            a9wpCYS.VqSO4Lt(z5);
            PoseTrack_SOH0xex.whjgU(clntcv2m.VlVBNV4cW(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(z5);
        } else {
            pbcft2 = pbcft;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_aKkBB3WU(pbcft2, dlg4i, i, 17);
        }
    }

    public static void kYyJL6z(ByteBuffer byteBuffer, boolean Ads_z) {
        int i;
        int i2;
        int i3;
        int i4;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        if (limit - position >= 4) {
            while (position < limit) {
                int u7AVZt5 = u7AVZt5(byteBuffer, position, limit);
                if (u7AVZt5 == limit || (i = u7AVZt5 + 3) >= limit || (i2 = (byteBuffer.get(i) & 126) >> 1) <= 31) {
                    return;
                }
                if (i2 == 39) {
                    int i5 = u7AVZt5 + 5;
                    i = u7AVZt5(byteBuffer, i5, limit);
                    int i6 = 0;
                    while (true) {
                        if (i5 < i) {
                            int i7 = 0;
                            while (true) {
                                if (i5 >= i) {
                                    i3 = i6;
                                    i4 = -1;
                                    break;
                                }
                                int Ads_i8 = i5 + 1;
                                int UI_i9 = byteBuffer.get(i5) & 255;
                                if (UI_i9 == 3) {
                                    if (i6 >= 2) {
                                        i6 = 0;
                                        i5 = Ads_i8;
                                    } else {
                                        UI_i9 = 3;
                                    }
                                }
                                i6 = UI_i9 == 0 ? i6 + 1 : 0;
                                i7 += UI_i9;
                                if (UI_i9 != 255) {
                                    if (i7 == 4) {
                                        i3 = i6;
                                        i4 = i5;
                                    } else {
                                        i3 = i6;
                                        i4 = -1;
                                    }
                                    i5 = Ads_i8;
                                } else {
                                    i5 = Ads_i8;
                                }
                            }
                            if (i5 < i) {
                                int i10 = 0;
                                while (true) {
                                    if (i5 >= i) {
                                        break;
                                    }
                                    int i11 = i5 + 1;
                                    int i12 = byteBuffer.get(i5) & 255;
                                    if (i12 == 3) {
                                        if (i3 >= 2) {
                                            i3 = 0;
                                            i5 = i11;
                                        } else {
                                            i12 = 3;
                                        }
                                    }
                                    i3 = i12 == 0 ? i3 + 1 : 0;
                                    i10 += i12;
                                    if (i12 != 255) {
                                        i5 = i11;
                                        break;
                                    }
                                    i5 = i11;
                                }
                                if (i4 != -1 && (!Ads_z || !q50.UgSSdblux(byteBuffer, i5, Math.min(i5 + i10, i)))) {
                                    byteBuffer.put(i4, (byte) -2);
                                }
                                i6 = i3;
                                int i13 = 0;
                                while (i13 < i10 && i5 < i) {
                                    int i14 = i5 + 1;
                                    int i15 = byteBuffer.get(i5) & 255;
                                    if (i15 == 3) {
                                        if (i6 >= 2) {
                                            i13--;
                                        }
                                    } else if (i15 == 0) {
                                        i6++;
                                        i13++;
                                        i5 = i14;
                                    }
                                    i6 = 0;
                                    i13++;
                                    i5 = i14;
                                }
                            } else if (i4 != -1) {
                                byteBuffer.put(i4, (byte) -2);
                            }
                        }
                    }
                }
                position = i;
            }
        }
    }

    public static final String l844Z(String str) {
        str.getClass();
        DataModel_yluye ADIKda = MediaCodec_L8WylxF6.ADIKda(str);
        if (ADIKda == null) {
            return str;
        }
        w2wd8d w2wd8dVar = (w2wd8d) ADIKda.ADIKda;
        int intValue = ((Number) ADIKda.AAWjF6fH).intValue();
        int i = ckUZE.f6rOkeW[w2wd8dVar.ordinal()];
        if (i == 1) {
            return lwH0w.pCMOplmOO(intValue, "Range Selector ");
        }
        if (i == 2) {
            return lwH0w.pCMOplmOO(intValue, "Wiggly Selector ");
        }
        if (i == 3) {
            return lwH0w.pCMOplmOO(intValue, "Expression Selector ");
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static void nccOKIk2y(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.height = i;
        layoutParams2.width = i2;
        view.setLayoutParams(layoutParams2);
    }

    public static final PKZt48 pCMOplmOO() {
        PKZt48 pKZt48 = ezDzCv6;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(3.0f, 17.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(3.0f, 17.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.0f, 5.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(10.0f);
        ol8hshfc.pCMOplmOO(13.0f, 5.0f);
        ol8hshfc.pCMOplmOO(3.0f, 5.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 21.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(8.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-8.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(7.0f, 9.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(3.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        cJndfciT.kYyJL6z(ol8hshfc, 9.0f, 9.0f, 7.0f, 9.0f);
        ol8hshfc.AAWjF6fH(21.0f, 13.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(11.0f, 11.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(10.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.0f, 9.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(17.0f, 7.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 4.0f, 21.0f, 5.0f, -4.0f);
        ol8hshfc.pCMOplmOO(17.0f, 3.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ezDzCv6 = whjgU2;
        return whjgU2;
    }

    public static int rGxYDgGQl(Object obj) {
        return VqSO4Lt(obj == null ? 0 : obj.hashCode());
    }

    public static int rj2oTU(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 5;
        }
        if (i != 4) {
            return i != 5 ? 0 : 7;
        }
        return 6;
    }

    public static int u7AVZt5(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            int i4 = byteBuffer.get(i) & 255;
            if (i3 >= 2 && i4 == 1) {
                return i - 2;
            }
            i3 = i4 == 0 ? i3 + 1 : 0;
            i++;
        }
        return i2;
    }

    public static final void ul9uLJUM(final String str, final List list, final Object obj, final dLG4I dlg4i, final float f, final dLG4I dlg4i2, final float f2, final OeH2scV0n oeH2scV0n, final pbcfT pbcft, final dLG4I dlg4i3, final long j, final long j2, final OeH2scV0n oeH2scV0n2, final xxxBs8 xxxbs8, final String str2, final long j3, final String str3, final String str4, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        clnTCv2M clntcv2m;
        Object obj2;
        dlg4i.getClass();
        dlg4i2.getClass();
        oeH2scV0n.getClass();
        dlg4i3.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(811417428);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ul9uLJUM(f2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(oeH2scV0n) ? 8388608 : 4194304) | (a9wpCYS.l844Z(pbcft == null ? -1 : pbcft.ordinal()) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i3) ? 536870912 : 268435456);
        int i3 = 384 | (a9wpCYS.UgSSdblux(j) ? 4 : 2) | (a9wpCYS.UgSSdblux(j2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(str2) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str3) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(str4) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 4793491) == 4793490) ? false : true)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    clntcv2m = clntcv2m2;
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    clntcv2m = clntcv2m2;
                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj2).getKey(), obj)) {
                        break;
                    } else {
                        clntcv2m2 = clntcv2m;
                    }
                }
            }
            final boolean Ads_z = !list.isEmpty();
            final clnTCv2M clntcv2m3 = clntcv2m;
            Timeline_UIHeku9.whjgU(oeH2scV0n2, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(1151207916, new DhQ3Ik(2, j, j2, (DzgBfVgY) obj2), a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1548525639, new GDlMcAC() { // from class: VzpjR
                /* JADX WARN: Code restructure failed: missing block: B:98:0x05e1, code lost:
                
                    if (r3 == r35) goto L114;
                 */
                @Override // defpackage.GDlMcAC
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    int i4;
                    Ag92vGOx1 ag92vGOx1;
                    Rn7KVJ rn7KVJ;
                    Object obj6;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    Analytics_js1 js1Var = EffectDef_kpF3wsvz.UgSSdblux;
                    Rn7KVJ rn7KVJ2 = DepthMeshTextureRenderer.O6GpiiET;
                    ((PoseTrack_jmuqr) obj3).getClass();
                    byte Ads_b = 0;
                    boolean EdgpIq = a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16);
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    if (!EdgpIq) {
                        a9wpCYS2.VIhQS3();
                        return rHta768t;
                    }
                    Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                    boolean z2 = Ads_z;
                    clnTCv2M clntcv2m4 = clntcv2m3;
                    if (!z2) {
                        a9wpCYS2.rinpGNjq6(-116377344);
                        String str5 = str4;
                        if (str5 == null) {
                            str5 = clntcv2m4.wG8XtF();
                        }
                        PoseTrack_SOH0xex.whjgU(str5, K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 25008, 0, 262120);
                        a9wpCYS2.VqSO4Lt(false);
                        return rHta768t;
                    }
                    a9wpCYS2.rinpGNjq6(-120282693);
                    a9wpCYS2.VqSO4Lt(false);
                    uTZMx f6rOkeW = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx12);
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
                    xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                    wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(js1Var, rn7KVJ2, a9wpCYS2, 54);
                    int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
                    if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                    String Oniv55y = clntcv2m4.Oniv55y();
                    long j4 = XcKdE5p6S.nxY6Wnl;
                    long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
                    ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
                    PoseTrack_SOH0xex.whjgU(Oniv55y, null, j4, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                    String AAWjF6fH = clntcv2m4.AAWjF6fH(AudioDecodeAAC_Merged.v1apS("%.2fx", Float.valueOf(f2)));
                    long j5 = XcKdE5p6S.LjzdkTaiR;
                    PoseTrack_SOH0xex.whjgU(AAWjF6fH, null, j5, EffectDef_swMCD5Wa.kYyJL6z(11), null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                    a9wpCYS2.VqSO4Lt(true);
                    float f3 = f;
                    float log = ((float) Math.log(EffectDef_p54LN8d.j8bBm6Bc(f3, 0.1f, 4.0f) / 0.1f)) / ((float) Math.log(40.0d));
                    PoseTrack_Ecl51LNZV ecl51LNZV = PoseTrack_Ecl51LNZV.f6rOkeW;
                    PoseTrack_GAL5vw l844Z = PoseTrack_Ecl51LNZV.l844Z(j5, j5, 0L, XcKdE5p6S.rGxYDgGQl, 0L, 0L, 0L, 0L, a9wpCYS2, 1012);
                    Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
                    xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(ag92vGOx13, 24.0f);
                    dLG4I dlg4i4 = dlg4i2;
                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i4);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    ss1 ss1Var = FIgRr.f6rOkeW;
                    if (HFMOOd6dn || NypfFTf == ss1Var) {
                        NypfFTf = new iQi7puyI(dlg4i4, 26);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    ss1 ss1Var2 = ss1Var;
                    PoseTrack_jBGSIfX.f6rOkeW(log, (dLG4I) NypfFTf, pCMOplmOO, false, null, 0, null, l844Z, null, a9wpCYS2, 384, 376);
                    PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS2;
                    a9wpCYS3.VqSO4Lt(true);
                    int i5 = 3;
                    boolean z3 = false;
                    char c = 0;
                    xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(i5, false ? 1 : 0));
                    float f4 = 1.0f;
                    xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
                    wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(xckivj, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS3, 6);
                    int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux2);
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR5);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi, f6rOkeW3);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, yzolvGg3);
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi4, hnbcH3);
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(0.1f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(4.0f));
                    a9wpCYS3.rinpGNjq6(-1110206350);
                    Iterator it2 = w1oFEcp8.iterator();
                    while (it2.hasNext()) {
                        float floatValue = ((Number) it2.next()).floatValue();
                        boolean Ads_z4 = Math.abs((f3 / floatValue) - f4) < 0.03f ? true : z3;
                        xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(new LayoutWeightElement(f4, true), 32.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
                        boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(dlg4i4) | a9wpCYS3.ul9uLJUM(floatValue);
                        Object NypfFTf2 = a9wpCYS3.NypfFTf();
                        if (HFMOOd6dn2 || NypfFTf2 == ss1Var2) {
                            NypfFTf2 = new ypaTl(dlg4i4, floatValue, 2);
                            a9wpCYS3.IlzY9q(NypfFTf2);
                        }
                        xxxBs8 HFMOOd6dn3 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15);
                        BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z3);
                        int hashCode4 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, HFMOOd6dn3);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(kJ6awnFR52);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg4);
                        PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode4))) {
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS3, hashCode4, b4nhmkOZi5);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH4);
                        boolean z5 = z3;
                        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                        PoseTrack_SOH0xex.whjgU(floatValue + "x", null, Ads_z4 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS4, 1597440, 0, 262058);
                        a9wpCYS3 = a9wpCYS4;
                        a9wpCYS3.VqSO4Lt(true);
                        z3 = z5;
                        dlg4i4 = dlg4i4;
                        ss1Var2 = ss1Var2;
                        ag92vGOx13 = ag92vGOx13;
                        f4 = 1.0f;
                        i5 = 3;
                        c = 0;
                    }
                    ss1 ss1Var3 = ss1Var2;
                    boolean z6 = z3;
                    Ag92vGOx1 ag92vGOx14 = ag92vGOx13;
                    a9wpCYS3.VqSO4Lt(z6);
                    a9wpCYS3.VqSO4Lt(true);
                    EffectDef_rFNUJbAal.ul9uLJUM(list, obj, dlg4i, j, j2, null, 0, null, a9wpCYS3, 0, 224);
                    pbcfT pbcft2 = pbcft;
                    if (pbcft2 != null) {
                        a9wpCYS3.rinpGNjq6(-112963345);
                        EffectDef_t4HKSl2w.f6rOkeW(pbcft2, dlg4i3, a9wpCYS3, z6 ? 1 : 0);
                        a9wpCYS3.VqSO4Lt(z6);
                        i4 = -120282693;
                    } else {
                        i4 = -120282693;
                        a9wpCYS3.rinpGNjq6(-120282693);
                        a9wpCYS3.VqSO4Lt(z6);
                    }
                    String str6 = str2;
                    if (str6 != null) {
                        a9wpCYS3.rinpGNjq6(-112817862);
                        a9wpCYS3.QsFrG(2074571120, str);
                        EffectDef_dw.ezDzCv6(str6, j3, a9wpCYS3, z6 ? 1 : 0);
                        a9wpCYS3.VqSO4Lt(z6);
                    } else {
                        a9wpCYS3.rinpGNjq6(i4);
                    }
                    a9wpCYS3.VqSO4Lt(z6);
                    if (((Boolean) EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS3).getValue()).booleanValue()) {
                        ag92vGOx1 = ag92vGOx14;
                        rn7KVJ = rn7KVJ2;
                        a9wpCYS3.rinpGNjq6(i4);
                    } else {
                        a9wpCYS3.rinpGNjq6(-112426177);
                        wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ2, a9wpCYS3, 48);
                        int hashCode5 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                        SLvc5Mh yzolvGg5 = a9wpCYS3.yzolvGg();
                        xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, ag92vGOx14);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.w1oFEcp8) {
                            a9wpCYS3.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW4);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg5);
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode5))) {
                            v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS3, hashCode5, b4nhmkOZi6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH5);
                        EffectDef_vg0.QVd7WzeM(null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS3, z6 ? 1 : 0, 3);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS3, K1RHrz.rj2oTU(ag92vGOx14, 6.0f));
                        PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS3;
                        rn7KVJ = rn7KVJ2;
                        ag92vGOx1 = ag92vGOx14;
                        PoseTrack_SOH0xex.whjgU(clntcv2m4.ArOFjJ(), new LayoutWeightElement(1.0f, true), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS5, 24960, 0, 262120);
                        a9wpCYS3 = a9wpCYS5;
                        a9wpCYS3.VqSO4Lt(true);
                    }
                    a9wpCYS3.VqSO4Lt(z6);
                    Ag92vGOx1 ag92vGOx15 = ag92vGOx1;
                    xxxBs8 UgSSdblux3 = K1RHrz.UgSSdblux(ag92vGOx15, 1.0f);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(js1Var, rn7KVJ, a9wpCYS3, 54);
                    int hashCode6 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
                    SLvc5Mh yzolvGg6 = a9wpCYS3.yzolvGg();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, UgSSdblux3);
                    msyZfDThs.whjgU.getClass();
                    KJ6awnFR5 kJ6awnFR54 = aeKBw8qF.whjgU;
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.w1oFEcp8) {
                        a9wpCYS3.ETXmI(kJ6awnFR54);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.UgSSdblux, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.l844Z, yzolvGg6);
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode6))) {
                        v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS3, hashCode6, b4nhmkOZi7);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, aeKBw8qF.ul9uLJUM, hnbcH6);
                    String str7 = str3;
                    if (str7 == null) {
                        str7 = clntcv2m4.ZMUExkYtf();
                    }
                    PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS3;
                    PoseTrack_SOH0xex.whjgU(str7, new LayoutWeightElement(1.0f, true), XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 24960, 0, 262120);
                    String ffJdtpW = clntcv2m4.ffJdtpW();
                    long j6 = XcKdE5p6S.LjzdkTaiR;
                    long kYyJL6z2 = EffectDef_swMCD5Wa.kYyJL6z(11);
                    ZSYDwg6 zSYDwg62 = ZSYDwg6.K9OlLG;
                    xxxBs8 whjgU3 = MediaCodec_X5PRUel.whjgU(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(ag92vGOx15, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
                    OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                    boolean HFMOOd6dn4 = a9wpCYS6.HFMOOd6dn(oeH2scV0n3);
                    Object NypfFTf3 = a9wpCYS6.NypfFTf();
                    if (!HFMOOd6dn4) {
                        obj6 = NypfFTf3;
                    }
                    e1Xlh e1xlh = new e1Xlh(1, oeH2scV0n3);
                    a9wpCYS6.IlzY9q(e1xlh);
                    obj6 = e1xlh;
                    PoseTrack_SOH0xex.whjgU(ffJdtpW, androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.HFMOOd6dn(whjgU3, false, null, null, (OeH2scV0n) obj6, 15), 10.0f, 6.0f), j6, kYyJL6z2, null, zSYDwg62, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS6, 1597824, 0, 262056);
                    a9wpCYS6.VqSO4Lt(true);
                    return rHta768t;
                }
            }, a9wpCYS), a9wpCYS, 100666374 | ((i3 >> 6) & Token.DOT), 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(str, list, obj, dlg4i, f, dlg4i2, f2, oeH2scV0n, pbcft, dlg4i3, j, j2, oeH2scV0n2, xxxbs8, str2, j3, str3, str4, i) { // from class: osjqh7i
                public final /* synthetic */ List AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ dLG4I ETXmI;
                public final /* synthetic */ OeH2scV0n K9OlLG;
                public final /* synthetic */ String LjzdkTaiR;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ OeH2scV0n O6GpiiET;
                public final /* synthetic */ Object QVd7WzeM;
                public final /* synthetic */ pbcfT VqSO4Lt;
                public final /* synthetic */ long kYyJL6z;
                public final /* synthetic */ String nccOKIk2y;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ long rGxYDgGQl;
                public final /* synthetic */ long rj2oTU;
                public final /* synthetic */ String u7AVZt5;
                public final /* synthetic */ xxxBs8 v1apS;
                public final /* synthetic */ float wZgCypW;
                public final /* synthetic */ float yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(3073);
                    EffectDef_t4HKSl2w.ul9uLJUM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static HashMap v1apS(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (HashMap) new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str.getBytes(), 0))).readObject();
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Timeline_xsf5Ve8AE wZgCypW(Timeline_xsf5Ve8AE xsf5ve8ae, String str, dLG4I dlg4i) {
        OfhZnUJa f6rOkeW;
        xsf5ve8ae.getClass();
        str.getClass();
        OfhZnUJa ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
        QardIN whjgU2 = ofhZnUJa.whjgU(str);
        if (whjgU2 == null) {
            return xsf5ve8ae;
        }
        QardIN qardIN = (QardIN) dlg4i.invoke(whjgU2);
        qardIN.getClass();
        String whjgU3 = qardIN.whjgU();
        if (whjgU3.equals("R1")) {
            uWIsa4O uwisa4o = qardIN.ezDzCv6;
            f6rOkeW = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, qardIN.l844Z, qardIN.ul9uLJUM, uwisa4o, qardIN.UgSSdblux, qardIN.HFMOOd6dn, qardIN.pCMOplmOO, false, null, null, false, null, null, 129055);
        } else if (whjgU3.equals("W1")) {
            f6rOkeW = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, qardIN.ezDzCv6, qardIN.ul9uLJUM, qardIN.ADIKda, null, null, 102399);
        } else {
            List<QardIN> list = ofhZnUJa.K9OlLG;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (QardIN qardIN2 : list) {
                if (qardIN2.whjgU().equals(qardIN.whjgU())) {
                    qardIN2 = qardIN;
                }
                arrayList.add(qardIN2);
            }
            f6rOkeW = OfhZnUJa.f6rOkeW(ofhZnUJa, null, false, null, null, false, null, null, null, null, false, null, false, null, null, false, arrayList, null, 98303);
        }
        return Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, f6rOkeW, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -65, 65535);
    }

    public static final void whjgU(iwGtx iwgtx, gfavR902F gfavr902f, xIoW1C xiow1c, float f, long j, String str, String str2, HZG6iE9 hZG6iE9, dLG4I dlg4i, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        gfavr902f.getClass();
        str.getClass();
        str2.getClass();
        hZG6iE9.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(1955826792);
        int i2 = i | (a9wpCYS.HFMOOd6dn(iwgtx) ? 4 : 2) | (a9wpCYS.l844Z(gfavr902f.ordinal()) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 256 : Token.CATCH) | (a9wpCYS.ul9uLJUM(f) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(str) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str2) ? 1048576 : 524288) | (a9wpCYS.ADIKda(hZG6iE9) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i) ? 67108864 : 33554432) | 805306368;
        if (a9wpCYS.EdgpIq(i2 & 1, (306783379 & i2) != 306783378)) {
            AudioDecodeAAC_Merged.f6rOkeW(EffectDef_dw.u7AVZt5(K1RHrz.ezDzCv6), null, EffectDef_ahYTF0COw.ABtCvv(608207442, new PoseTrack_MDu537(xiow1c, f, iwgtx, gfavr902f, hZG6iE9, dlg4i, j, str, str2), a9wpCYS), a9wpCYS, 3072, 6);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NvFI6C9l(iwgtx, gfavr902f, xiow1c, f, j, str, str2, hZG6iE9, dlg4i, xxxbs82, i);
        }
    }

    public static final xxxBs8 yzolvGg(xxxBs8 xxxbs8) {
        return EffectDef_wMIEmhTEE.JYycKj(xxxbs8, new PoseTrack_Bzea5(11));
    }

    public int hashCode() {
        switch (this.f6rOkeW) {
            case 3:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public abstract HashMap qLct9R1Ik();

    public String toString() {
        switch (this.f6rOkeW) {
            case 3:
                String f6rOkeW = DHsPDwe.f6rOkeW(getClass()).f6rOkeW();
                f6rOkeW.getClass();
                return f6rOkeW;
            case 11:
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(qLct9R1Ik());
                    objectOutputStream.close();
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                } catch (IOException unused) {
                    return null;
                }
            default:
                return super.toString();
        }
    }
}
