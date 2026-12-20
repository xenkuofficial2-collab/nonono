package defpackage;

import android.media.MediaCodecInfo;
import android.util.Range;
import com.alluka.keyflawx.export.ExportCodecCompatHelper;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class MediaCodec_PuumZWNyP {
    public static final xTCUf4aI f6rOkeW = new xTCUf4aI(new Ovbvbxug(0));

    public static V7vwIWFGQ ezDzCv6(int i, int i2, hFrXrc7c hfrxrc7c) {
        if (i > 0 && i2 > 0) {
            mpQ9Uzafk whjgU = whjgU(i, i2, hfrxrc7c);
            mpQ9Uzafk whjgU2 = i != i2 ? whjgU(i2, i, hfrxrc7c) : null;
            if (whjgU2 != null && (whjgU == null || whjgU2.f6rOkeW * whjgU2.whjgU > whjgU.f6rOkeW * whjgU.whjgU)) {
                int i3 = whjgU2.whjgU;
                int i4 = whjgU2.f6rOkeW;
                return new V7vwIWFGQ(i3, i4, i4, i3, 90);
            }
            if (whjgU != null) {
                int i5 = whjgU.f6rOkeW;
                int i6 = whjgU.whjgU;
                return new V7vwIWFGQ(i5, i6, i5, i6, 0);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MqzS0vao f6rOkeW(int i, int i2, int i3, int i4, JFQRMx jFQRMx) {
        V7vwIWFGQ ezDzCv6;
        Object qTFpCLH;
        Object supportedFrameRatesFor;
        Integer num;
        Object obj;
        int i5;
        Object qTFpCLH2;
        Range<Integer> bitrateRange;
        int i6;
        int i7 = i3;
        DataModel_yluye yluyeVar = (DataModel_yluye) f6rOkeW.getValue();
        if ((yluyeVar == null || (ezDzCv6 = ExportCodecCompatHelper.resolveForcedPlan(i, i2, yluyeVar)) == null) && (ezDzCv6 = ezDzCv6(i, i2, Graphics_yhKfRoIU.ETXmI)) == null) {
            ezDzCv6 = new V7vwIWFGQ(i, i2, i, i2, 0);
        }
        V7vwIWFGQ v7vwIWFGQ = ezDzCv6;
        int Ads_i8 = v7vwIWFGQ.ul9uLJUM;
        int UI_i9 = v7vwIWFGQ.ezDzCv6;
        MediaCodecInfo.VideoCapabilities videoCapabilities = yluyeVar != null ? (MediaCodecInfo.VideoCapabilities) yluyeVar.AAWjF6fH : null;
        if (videoCapabilities != null) {
            try {
                supportedFrameRatesFor = videoCapabilities.getSupportedFrameRatesFor(UI_i9, Ads_i8);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
        } else {
            supportedFrameRatesFor = null;
        }
        qTFpCLH = supportedFrameRatesFor;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        Range range = (Range) qTFpCLH;
        if (range != null) {
            double d = i7;
            try {
                Object lower = range.getLower();
                lower.getClass();
                double doubleValue = ((Number) lower).doubleValue();
                Object upper = range.getUpper();
                upper.getClass();
                num = Integer.valueOf((int) EffectDef_p54LN8d.lfEweIeJ(d, doubleValue, ((Number) upper).doubleValue()));
            } catch (Throwable th2) {
                obj = new DataModel_QTFpCLH(th2);
            }
        } else {
            num = null;
        }
        obj = num;
        if (obj instanceof DataModel_QTFpCLH) {
            obj = null;
        }
        Integer num2 = (Integer) obj;
        int i10 = 30;
        int intValue = num2 != null ? num2.intValue() : videoCapabilities == null ? EffectDef_p54LN8d.Nz1TwXGk(i7, 1, 30) : i7;
        Double d2 = range != null ? (Double) range.getUpper() : null;
        int i11 = i7 < 1 ? 1 : i7;
        if (d2 != null) {
            double doubleValue2 = d2.doubleValue();
            if (Math.abs(doubleValue2) > Double.MAX_VALUE || doubleValue2 <= 0.0d) {
                d2 = null;
            }
            if (d2 != null && (i10 = (int) d2.doubleValue()) < 1) {
                i10 = 1;
            }
        }
        int min = Math.min(i11, i10);
        if (jFQRMx == null) {
            if (intValue < 1) {
                intValue = 1;
            }
            i7 = intValue;
        }
        if (jFQRMx != null) {
            oV6mVb ov6mvb = (oV6mVb) jFQRMx.QVd7WzeM;
            ov6mvb.getClass();
            int BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE((long) (UI_i9 * Ads_i8 * i7 * 0.16d), 2000000L, 60000000L);
            ou8pz ou8pzVar = ov6mvb.f6rOkeW;
            int ordinal = ou8pzVar.ordinal();
            if (ordinal == 0) {
                i6 = BeCsUfuE;
            } else if (ordinal != 5) {
                i6 = (int) EffectDef_p54LN8d.BeCsUfuE(ModelVideoImportPipeline.RJNeFuOXC(BeCsUfuE * ou8pzVar.AAWjF6fH), 1000000L, 100000000L);
            } else {
                oV6mVb ov6mvb2 = oV6mVb.ezDzCv6;
                i6 = EffectDef_VVuLd.IexGxNR(ov6mvb.whjgU);
            }
            i5 = i6;
        } else {
            i5 = i4;
        }
        if (videoCapabilities != null) {
            try {
                bitrateRange = videoCapabilities.getBitrateRange();
            } catch (Throwable th3) {
                qTFpCLH2 = new DataModel_QTFpCLH(th3);
            }
            if (bitrateRange != null) {
                int intValue2 = bitrateRange.getLower().intValue();
                Integer upper2 = bitrateRange.getUpper();
                upper2.getClass();
                qTFpCLH2 = new yLL1s(intValue2, upper2.intValue(), 1);
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    qTFpCLH2 = null;
                }
                yLL1s yll1s = (yLL1s) qTFpCLH2;
                int Nz1TwXGk = yll1s == null ? EffectDef_p54LN8d.Nz1TwXGk(i5, yll1s.ADIKda, yll1s.AAWjF6fH) : i5;
                if (jFQRMx != null) {
                    Range<Integer> supportedWidths = videoCapabilities != null ? videoCapabilities.getSupportedWidths() : null;
                    Range<Integer> supportedHeights = videoCapabilities != null ? videoCapabilities.getSupportedHeights() : null;
                    if (videoCapabilities != null) {
                        videoCapabilities.getWidthAlignment();
                    }
                    if (videoCapabilities != null) {
                        videoCapabilities.getHeightAlignment();
                    }
                    Objects.toString(supportedWidths);
                    Objects.toString(supportedHeights);
                    Objects.toString(yll1s);
                }
                int i12 = i7;
                return new MqzS0vao(v7vwIWFGQ.f6rOkeW, v7vwIWFGQ.whjgU, v7vwIWFGQ.ezDzCv6, v7vwIWFGQ.ul9uLJUM, v7vwIWFGQ.l844Z, i12, Nz1TwXGk, yluyeVar != null ? (String) yluyeVar.ADIKda : null, i5, yll1s, jFQRMx == null ? min : i12);
            }
        }
        qTFpCLH2 = null;
        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
        }
        yLL1s yll1s2 = (yLL1s) qTFpCLH2;
        if (yll1s2 == null) {
        }
        if (jFQRMx != null) {
        }
        int i122 = i7;
        return new MqzS0vao(v7vwIWFGQ.f6rOkeW, v7vwIWFGQ.whjgU, v7vwIWFGQ.ezDzCv6, v7vwIWFGQ.ul9uLJUM, v7vwIWFGQ.l844Z, i122, Nz1TwXGk, yluyeVar != null ? (String) yluyeVar.ADIKda : null, i5, yll1s2, jFQRMx == null ? min : i122);
    }

    public static mpQ9Uzafk whjgU(int i, int i2, hFrXrc7c hfrxrc7c) {
        int whjgU = hfrxrc7c.whjgU();
        if (whjgU < 2) {
            whjgU = 2;
        }
        int pCMOplmOO = hfrxrc7c.pCMOplmOO();
        int i3 = pCMOplmOO >= 2 ? pCMOplmOO : 2;
        double d = i;
        double d2 = i2;
        double min = Math.min(1.0d, Math.min(hfrxrc7c.AAWjF6fH() / d, hfrxrc7c.ADIKda() / d2));
        for (int i4 = 0; i4 < 120; i4++) {
            int i5 = (((int) ((d * min) + 1.0E-6d)) / whjgU) * whjgU;
            int i6 = (((int) ((d2 * min) + 1.0E-6d)) / i3) * i3;
            if (i5 < whjgU || i6 < i3) {
                return null;
            }
            if (hfrxrc7c.l844Z(i5, i6)) {
                return new mpQ9Uzafk(i5, i6);
            }
            min *= 0.97d;
        }
        return null;
    }
}
