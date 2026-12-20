package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.auth.AccountPolicyManager;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract /* synthetic */ class Timeline_lw0 {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static PKZt48 HFMOOd6dn;
    public static PKZt48 pCMOplmOO;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new EffectDef_XjXER(5), false, 1935022468);
    public static final Analytics_js1 whjgU = new Analytics_js1(19);
    public static final float[] ezDzCv6 = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public static final Graphics_gYOzq72AO ul9uLJUM = new Graphics_gYOzq72AO(16);
    public static final a9 l844Z = new a9(29);
    public static final ak0 UgSSdblux = new ak0(12);

    public static MediaCodec_y40 A05T2PMh(m9fuUr m9fuur, float f, float f2, int i, int i2, float f3, float f4) {
        m9fuur.getClass();
        float f5 = m9fuur.HFMOOd6dn * f;
        float f6 = m9fuur.pCMOplmOO * f2;
        double d = m9fuur.ezDzCv6;
        double d2 = m9fuur.ul9uLJUM;
        double d3 = (m9fuur.l844Z * 3.141592653589793d) / 180.0d;
        double cos = Math.cos(d3);
        double sin = Math.sin(d3);
        double d4 = ((f / 2.0f) - f5) * d;
        double d5 = ((f2 / 2.0f) - f6) * d2;
        double d6 = ((cos * d4) + (m9fuur.f6rOkeW + f5)) - (sin * d5);
        double d7 = (cos * d5) + (sin * d4) + m9fuur.whjgU + f6;
        int i3 = 4;
        Object obj = null;
        if (Math.abs(d6) > (f3 * 0.004d) + 0.5d || Math.abs(d7) > (f4 * 0.004d) + 0.5d) {
            return new MediaCodec_y40(obj, i3, TbvGgH.ADIKda);
        }
        if (d == 0.0d || d2 == 0.0d || Math.abs((Math.abs(d) / Math.abs(d2)) - 1.0d) > 0.01d) {
            return new MediaCodec_y40(obj, i3, TbvGgH.AAWjF6fH);
        }
        double d8 = ((f2 / i2) + (f / i)) / 2.0d;
        double Ads_d9 = d * d2;
        return new MediaCodec_y40(new xMFYJ(Math.sqrt(Math.abs(Ads_d9)) * d8, d3 + (d2 < 0.0d ? 3.141592653589793d : 0.0d), Ads_d9 < 0.0d, d8), i3, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int AAWjF6fH(int i, int i2, int i3, boolean Ads_z) {
        if (i2 >= i3) {
            if (Ads_z) {
                return 0;
            }
            return i3 - i2;
        }
        if (Ads_z) {
            if (Ads_z) {
                if (Ads_z) {
                }
            } else if (Ads_z) {
            }
        } else {
            if (Ads_z ? i3 - i2 <= i : i2 > i) {
                if (Ads_z) {
                    return i3 - i2;
                }
                return 0;
            }
            if (Ads_z) {
                return i - i2;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_WS0kg ABtCvv(PoseTrack_gUo9vfan guo9vfan, rQxAQQ rqxaqq, dLG4I dlg4i, boolean Ads_z) {
        LinkedHashMap linkedHashMap;
        Integer num;
        R7ZJN r7zjn;
        int intValue;
        Object obj;
        BNCXrIt bNCXrIt;
        boolean z2;
        R7ZJN r7zjn2;
        Object obj2;
        guo9vfan.getClass();
        Map map = guo9vfan.LjzdkTaiR;
        List list = guo9vfan.VqSO4Lt;
        HsZSY hsZSY = guo9vfan.qLct9R1Ik;
        String str = guo9vfan.O6GpiiET;
        String str2 = guo9vfan.ezDzCv6;
        rqxaqq.getClass();
        String str3 = guo9vfan.f6rOkeW;
        iE1Yf3yp ie1yf3yp = (iE1Yf3yp) dlg4i.invoke(guo9vfan.whjgU);
        Map map2 = guo9vfan.AAWjF6fH;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap2.put(entry.getKey(), (iE1Yf3yp) dlg4i.invoke(entry.getValue()));
        }
        String str4 = guo9vfan.ezDzCv6;
        String str5 = guo9vfan.QVd7WzeM;
        PoseTrack_p9iBoa4Xc p9iboa4xc = guo9vfan.LyrUgTu;
        boolean z3 = guo9vfan.wZgCypW;
        H2ruV h2ruV = guo9vfan.l844Z;
        float f = guo9vfan.UgSSdblux;
        float f2 = guo9vfan.HFMOOd6dn;
        float f3 = guo9vfan.pCMOplmOO;
        List list2 = guo9vfan.ADIKda;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Iterator it2 = it;
            kwxop kwxopVar = (kwxop) it.next();
            linkedHashMap3.put(kwxopVar.f6rOkeW, kwxopVar.l844Z);
            f = f;
            it = it2;
        }
        float f4 = f;
        if (Ads_z && str != null) {
            num = -1;
            linkedHashMap = linkedHashMap3;
        } else if (Ads_z && EffectDef_kpF3wsvz.efpUr(str2, "glb")) {
            Integer num2 = hsZSY.f6rOkeW;
            if (num2 != null) {
                int intValue2 = num2.intValue();
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        linkedHashMap = linkedHashMap3;
                        obj = null;
                        break;
                    }
                    obj = it3.next();
                    linkedHashMap = linkedHashMap3;
                    if (((R7ZJN) obj).f6rOkeW == intValue2) {
                        break;
                    }
                    linkedHashMap3 = linkedHashMap;
                }
                r7zjn = (R7ZJN) obj;
            } else {
                linkedHashMap = linkedHashMap3;
                r7zjn = null;
            }
            if (r7zjn != null) {
                intValue = r7zjn.f6rOkeW;
            } else {
                Integer num3 = guo9vfan.LyrUgTu.f6rOkeW;
                intValue = num3 != null ? num3.intValue() : -1;
            }
            num = Integer.valueOf(intValue);
        } else {
            linkedHashMap = linkedHashMap3;
            num = null;
        }
        BNCXrIt bNCXrIt2 = guo9vfan.rj2oTU;
        if (bNCXrIt2 != null) {
            List list3 = Model3D_kWqxv.f6rOkeW;
            bNCXrIt = Model3D_kWqxv.ul9uLJUM(bNCXrIt2);
        } else {
            bNCXrIt = null;
        }
        boolean Ads_z4 = true;
        if (Ads_z && EffectDef_kpF3wsvz.efpUr(str2, "glb")) {
            Integer num4 = hsZSY.f6rOkeW;
            if (num4 != null) {
                int intValue3 = num4.intValue();
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it4.next();
                    if (((R7ZJN) obj2).f6rOkeW == intValue3) {
                        break;
                    }
                }
                r7zjn2 = (R7ZJN) obj2;
            } else {
                r7zjn2 = null;
            }
            if (r7zjn2 == null) {
                z2 = true;
                iE1Yf3yp ie1yf3yp2 = str == null ? (iE1Yf3yp) dlg4i.invoke(str) : null;
                vIMA6 vima6 = guo9vfan.v1apS;
                return new PoseTrack_WS0kg(str3, ie1yf3yp, linkedHashMap2, str4, str5, p9iboa4xc, z3, h2ruV, f4, f2, f3, linkedHashMap, rqxaqq, num, bNCXrIt, Ads_z4, ie1yf3yp2, vima6 != null ? vima6.ezDzCv6() : null, (Ads_z || !EffectDef_kpF3wsvz.efpUr(str2, "glb") || map.isEmpty()) ? false : z2, (Ads_z || !EffectDef_kpF3wsvz.efpUr(str2, "glb")) ? u3kuG.ADIKda : BVWVeKmIb.veVFw0SX(map.keySet()));
            }
        }
        z2 = true;
        Ads_z4 = false;
        if (str == null) {
        }
        vIMA6 vima62 = guo9vfan.v1apS;
        return new PoseTrack_WS0kg(str3, ie1yf3yp, linkedHashMap2, str4, str5, p9iboa4xc, z3, h2ruV, f4, f2, f3, linkedHashMap, rqxaqq, num, bNCXrIt, Ads_z4, ie1yf3yp2, vima62 != null ? vima62.ezDzCv6() : null, (Ads_z || !EffectDef_kpF3wsvz.efpUr(str2, "glb") || map.isEmpty()) ? false : z2, (Ads_z || !EffectDef_kpF3wsvz.efpUr(str2, "glb")) ? u3kuG.ADIKda : BVWVeKmIb.veVFw0SX(map.keySet()));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static long ADIKda(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2141602328:
                if (str.equals("starfield")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case -2076913094:
                if (str.equals("timecode")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case -2062606614:
                if (str.equals("hexagon_tiling")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case -2029164829:
                if (str.equals("raster_extrude")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -2028959455:
                if (str.equals("linear_wipe")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -2009767179:
                if (str.equals("contour_gradient")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case -1987589168:
                if (str.equals("circular_ripple")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -1965003230:
                if (str.equals("squeeze")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case -1924186510:
                if (str.equals("shape_star_prism")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1922888767:
                if (str.equals("gradient_ramp")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case -1916424127:
                if (str.equals("shape_three_axis_cross")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1852475210:
                if (str.equals("dark_glow")) {
                    return Timeline_an1.ezDzCv6(4284703590L);
                }
                break;
            case -1794618702:
                if (str.equals("shape_pyramid")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1705847516:
                if (str.equals("voronoi_cells")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case -1676296883:
                if (str.equals("lens_flare")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1665087476:
                if (str.equals("tile_rotate")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -1664688712:
                if (str.equals("spin_streaks")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case -1638972371:
                if (str.equals("shape_box")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1624194075:
                if (str.equals("shape_ellipsoid")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1596057515:
                if (str.equals("shadow_highlight")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case -1512999658:
                if (str.equals("chroma_key")) {
                    return Timeline_an1.ezDzCv6(4281389400L);
                }
                break;
            case -1422241156:
                if (str.equals("repeater_path")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -1392658522:
                if (str.equals("bender")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -1392607189:
                if (str.equals("gaussian_blur")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -1383304148:
                if (str.equals("border")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case -1349267840:
                if (str.equals("viewer_360")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -1349116572:
                if (str.equals("curves")) {
                    return Timeline_an1.ezDzCv6(4281521995L);
                }
                break;
            case -1333669979:
                if (str.equals("shape_star_polyhedron")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -1312580909:
                if (str.equals("bump_map")) {
                    return Timeline_an1.ezDzCv6(4289498728L);
                }
                break;
            case -1282316779:
                if (str.equals("polar_displacement_map")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -1206369853:
                if (str.equals("edge_softness")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case -1152699686:
                if (str.equals("edges_colorize")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case -1106127505:
                if (str.equals("levels")) {
                    return Timeline_an1.ezDzCv6(4284929231L);
                }
                break;
            case -1078201347:
                if (str.equals("luma_key")) {
                    return Timeline_an1.ezDzCv6(4284929231L);
                }
                break;
            case -1019779949:
                if (str.equals("offset")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -974012392:
                if (str.equals("chromatic_aberration")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case -931257130:
                if (str.equals("ribbon")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case -917612364:
                if (str.equals("electric_edges")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case -887425744:
                if (str.equals("color_balance_hls")) {
                    return Timeline_an1.ezDzCv6(4294927490L);
                }
                break;
            case -862999145:
                if (str.equals("motion_tile")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -862547864:
                if (str.equals("tunnel")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case -860844077:
                if (str.equals("twitch")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case -771931656:
                if (str.equals("flicker")) {
                    return Timeline_an1.ezDzCv6(4294953984L);
                }
                break;
            case -709511495:
                if (str.equals("liquid_glass")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case -653397093:
                if (str.equals("simple_starfield")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case -607197263:
                if (str.equals("tile_shift")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case -594550373:
                if (str.equals("linear_streaks")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -591149716:
                if (str.equals("camera_shake")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case -583889844:
                if (str.equals("fractal_noise")) {
                    return Timeline_an1.ezDzCv6(4289498728L);
                }
                break;
            case -519278452:
                if (str.equals("magnify_background")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case -415958688:
                if (str.equals("contour_strips")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -415360708:
                if (str.equals("iridescence")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case -392217792:
                if (str.equals("radial_shadow")) {
                    return Timeline_an1.ezDzCv6(4284703590L);
                }
                break;
            case -143044020:
                if (str.equals("pixelate")) {
                    return Timeline_an1.ezDzCv6(4288931381L);
                }
                break;
            case -65186152:
                if (str.equals("color_temperature")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case -53094363:
                if (str.equals("halftone")) {
                    return Timeline_an1.ezDzCv6(4294933081L);
                }
                break;
            case -35232976:
                if (str.equals("brightness_contrast")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case 3020089:
                if (str.equals("bend")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    return Timeline_an1.ezDzCv6(4281389400L);
                }
                break;
            case 3065388:
                if (str.equals("curl")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 3089482:
                if (str.equals("dots")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return Timeline_an1.ezDzCv6(4294913365L);
                }
                break;
            case 3181382:
                if (str.equals("grid")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 3371385:
                if (str.equals("hue_saturation")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 3493257:
                if (str.equals("rays")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case 3536962:
                if (str.equals("spin")) {
                    return Timeline_an1.ezDzCv6(4281521995L);
                }
                break;
            case 10007960:
                if (str.equals("palette_map")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 25109205:
                if (str.equals("particular")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 98436988:
                if (str.equals("glass")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 109854462:
                if (str.equals("swing")) {
                    return Timeline_an1.ezDzCv6(4281521995L);
                }
                break;
            case 109854591:
                if (str.equals("swirl")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case 222902024:
                if (str.equals("lens_blur")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case 240232095:
                if (str.equals("gamma_exposure")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case 304239326:
                if (str.equals("fast_box_blur")) {
                    return Timeline_an1.ezDzCv6(4282424575L);
                }
                break;
            case 432958576:
                if (str.equals("drop_shadow")) {
                    return Timeline_an1.ezDzCv6(4287532691L);
                }
                break;
            case 434091088:
                if (str.equals("find_edges")) {
                    return Timeline_an1.ezDzCv6(4284139770L);
                }
                break;
            case 473865754:
                if (str.equals("audio_spectrum")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 573409800:
                if (str.equals("oscillate")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 596137977:
                if (str.equals("stretch_segment")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 610071639:
                if (str.equals("fade_in_out")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case 616881993:
                if (str.equals("shape_octahedron")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 648361338:
                if (str.equals("unsharp_mask")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case 686445258:
                if (str.equals("lightning")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 731499027:
                if (str.equals("shape_cube")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 749927047:
                if (str.equals("radial_blur")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case 750393257:
                if (str.equals("radial_rays")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case 750549607:
                if (str.equals("radial_wipe")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 752481072:
                if (str.equals("hexagon_tile_shift")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case 823074992:
                if (str.equals("inner_blur")) {
                    return Timeline_an1.ezDzCv6(4286413567L);
                }
                break;
            case 868084581:
                if (str.equals("hexagonal_array")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 883890221:
                if (str.equals("page_turn")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 917810466:
                if (str.equals("reorient_sphere_360")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case 949616986:
                if (str.equals("contour_lines")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 994658501:
                if (str.equals("four_color_gradient")) {
                    return Timeline_an1.ezDzCv6(4290730738L);
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    return Timeline_an1.ezDzCv6(4284374246L);
                }
                break;
            case 1075882065:
                if (str.equals("checkerboard")) {
                    return Timeline_an1.ezDzCv6(4287532691L);
                }
                break;
            case 1105732114:
                if (str.equals("vibrance")) {
                    return Timeline_an1.ezDzCv6(4294915935L);
                }
                break;
            case 1142567062:
                if (str.equals("count_up_down")) {
                    return Timeline_an1.ezDzCv6(4281521995L);
                }
                break;
            case 1217170455:
                if (str.equals("shape_torus")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 1222766824:
                if (str.equals("block_noise")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 1225510198:
                if (str.equals("gradient_exposure")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 1245309242:
                if (str.equals("vignette")) {
                    return Timeline_an1.ezDzCv6(4284703590L);
                }
                break;
            case 1362764567:
                if (str.equals("pixel_motion_blur")) {
                    return Timeline_an1.ezDzCv6(4284386303L);
                }
                break;
            case 1436399524:
                if (str.equals("spot_exposure")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
            case 1652306259:
                if (str.equals("zoom_blur")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 1664215113:
                if (str.equals("zoom_streaks")) {
                    return Timeline_an1.ezDzCv6(4278879487L);
                }
                break;
            case 1773821389:
                if (str.equals("channel_mixer")) {
                    return Timeline_an1.ezDzCv6(4281521995L);
                }
                break;
            case 1778309133:
                if (str.equals("channel_remap")) {
                    return Timeline_an1.ezDzCv6(4284797695L);
                }
                break;
            case 1821274031:
                if (str.equals("shape_hexagonal_prism")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 1830235245:
                if (str.equals("hexagon_tile_rotate")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 1834600661:
                if (str.equals("turbulent_displace")) {
                    return Timeline_an1.ezDzCv6(4281390536L);
                }
                break;
            case 1943345587:
                if (str.equals("haze_flare")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 2054228499:
                if (str.equals("sharpen")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 2109747673:
                if (str.equals("shape_hollow_box")) {
                    return Timeline_an1.ezDzCv6(4294942474L);
                }
                break;
            case 2123964035:
                if (str.equals("light_sweep")) {
                    return Timeline_an1.ezDzCv6(4294956554L);
                }
                break;
        }
        return Timeline_an1.ezDzCv6(4287532691L);
    }

    public static final boolean BeCsUfuE(hDB7w hdb7w, int i) {
        return i <= hdb7w.l844Z() && hdb7w.ezDzCv6() <= i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x01de, code lost:
    
        if (r0 > r24) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f1, code lost:
    
        if (r0 > r24) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static I8btPwT5k CaRhJh1(List list, Xke4AdRM xke4AdRM, List list2, nAQQfTi9 naqqfti9) {
        float f;
        float f2;
        boolean Ads_z;
        float f3;
        ArrayList arrayList;
        float f4;
        nAQQfTi9 naqqfti92;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        float f11;
        float hypot;
        float f12;
        nAQQfTi9 naqqfti93 = naqqfti9;
        Map map = xke4AdRM.whjgU;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM2 = (Xke4AdRM) it.next();
            Map map2 = xke4AdRM2.whjgU;
            float UhKhm3qDn = UhKhm3qDn(map2, "pointX", TimelineKeyframeEngine.ezDzCv6);
            float UhKhm3qDn2 = UhKhm3qDn(map2, "pointY", TimelineKeyframeEngine.ezDzCv6);
            String str = (String) xke4AdRM2.ul9uLJUM.get("followLayer");
            awtYwvbE K9OlLG = str != null ? naqqfti93.K9OlLG(str) : null;
            float yzolvGg = (K9OlLG != null ? K9OlLG.f6rOkeW : naqqfti93.yzolvGg() / 2.0f) + UhKhm3qDn;
            float QVd7WzeM = (K9OlLG != null ? K9OlLG.whjgU : naqqfti93.QVd7WzeM() / 2.0f) + UhKhm3qDn2;
            boolean z2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map2, "shape", TimelineKeyframeEngine.ezDzCv6)) == 1;
            double UhKhm3qDn3 = UhKhm3qDn(map2, "bandAngle", TimelineKeyframeEngine.ezDzCv6) * 0.017453292f;
            arrayList2.add(new kdvoBIAP(yzolvGg, QVd7WzeM, z2, -((float) Math.sin(UhKhm3qDn3)), (float) Math.cos(UhKhm3qDn3), ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map2, "falloff", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map2, "radius", 300.0f), wZgCypW("invert", map2)));
        }
        kdvoBIAP kdvobiap = (kdvoBIAP) BVWVeKmIb.K54fJgGL(arrayList2);
        float UhKhm3qDn4 = UhKhm3qDn(map, "scale", 2.0f);
        float UhKhm3qDn5 = UhKhm3qDn(map, "push", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn6 = UhKhm3qDn(map, "rotate", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn7 = UhKhm3qDn(map, "opacity", 1.0f);
        float UhKhm3qDn8 = UhKhm3qDn(map, "face", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn9 = UhKhm3qDn(map, "faceAngle", TimelineKeyframeEngine.ezDzCv6);
        boolean wZgCypW = wZgCypW("tintOn", map);
        float f13 = 0.0f;
        float UhKhm3qDn10 = UhKhm3qDn(map, "tintR", 0.11f);
        float UhKhm3qDn11 = UhKhm3qDn(map, "tintG", 0.73f);
        float UhKhm3qDn12 = UhKhm3qDn(map, "tintB", 0.33f);
        float f14 = kdvobiap.f6rOkeW;
        float f15 = kdvobiap.l844Z;
        float f16 = kdvobiap.ul9uLJUM;
        float f17 = 1.0f;
        boolean z3 = kdvobiap.ezDzCv6;
        float f18 = kdvobiap.whjgU;
        awtYwvbE AAWjF6fH2 = naqqfti93.AAWjF6fH(f14, f18);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            r5si7mVN r5si7mvn = (r5si7mVN) it2.next();
            float f19 = UhKhm3qDn9;
            boolean Ads_z4 = wZgCypW;
            awtYwvbE LyrUgTu = naqqfti93.LyrUgTu(r5si7mvn.whjgU(), r5si7mvn.ezDzCv6());
            if (LyrUgTu == null) {
                f3 = f14;
                arrayList = arrayList2;
                f = f16;
                f2 = UhKhm3qDn6;
                Ads_z = z3;
                f4 = UhKhm3qDn8;
                f5 = f17;
                naqqfti92 = naqqfti93;
            } else {
                float f20 = LyrUgTu.f6rOkeW;
                float f21 = LyrUgTu.whjgU;
                f = f16;
                int size = arrayList2.size();
                f2 = UhKhm3qDn6;
                Ads_z = z3;
                float f22 = f13;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    int i2 = i + 1;
                    ArrayList arrayList3 = arrayList2;
                    kdvoBIAP kdvobiap2 = (kdvoBIAP) obj;
                    int i3 = size;
                    float f23 = kdvobiap2.whjgU;
                    float f24 = kdvobiap2.HFMOOd6dn;
                    boolean z5 = kdvobiap2.ezDzCv6;
                    float f25 = f20 - kdvobiap2.f6rOkeW;
                    if (z5) {
                        hypot = Math.abs(((f21 - f23) * kdvobiap2.l844Z) + (kdvobiap2.ul9uLJUM * f25));
                        f11 = f14;
                        f10 = UhKhm3qDn8;
                    } else {
                        f10 = UhKhm3qDn8;
                        f11 = f14;
                        hypot = (float) Math.hypot(f25, f21 - f23);
                    }
                    int i4 = kdvobiap2.UgSSdblux;
                    if (i4 == 1) {
                        if (f24 > f13) {
                            f12 = f17 - (hypot / f24);
                            if (f12 >= f13) {
                            }
                        }
                        f12 = f13;
                    } else if (i4 == 2) {
                        f12 = v9PYFr2V.nccOKIk2y(f24, hypot, 2.0f, 0.5f);
                        if (f12 >= f13) {
                        }
                        f12 = f13;
                    } else if (i4 == 3) {
                        f12 = f17;
                    } else if (f24 > f13) {
                        float f26 = f17 - (hypot / f24);
                        if (f26 < f13) {
                            f26 = f13;
                        } else if (f26 > f17) {
                            f26 = f17;
                        }
                        f12 = x81uH1X.whjgU(f26, 2.0f, 3.0f, f26 * f26);
                    } else {
                        f12 = f13;
                    }
                    if (kdvobiap2.pCMOplmOO) {
                        f12 = f17 - f12;
                    }
                    f22 = Math.max(f22, f12);
                    size = i3;
                    i = i2;
                    arrayList2 = arrayList3;
                    UhKhm3qDn8 = f10;
                    f14 = f11;
                }
                f3 = f14;
                arrayList = arrayList2;
                f4 = UhKhm3qDn8;
                if (f22 > f13) {
                    if (UhKhm3qDn4 == f17) {
                        f6 = f13;
                    } else {
                        f6 = f13;
                        r5si7mvn.yzolvGg = Math.max(f6, DeqBrqJkz(f17, UhKhm3qDn4, f22)) * r5si7mvn.yzolvGg;
                    }
                    if (UhKhm3qDn5 == f6) {
                        Ads_f9 = f6;
                        naqqfti92 = naqqfti9;
                    } else {
                        if (Ads_z) {
                            float f27 = v9PYFr2V.whjgU(f21, f18, f15, (f20 - f3) * f) >= f6 ? 1.0f : -1.0f;
                            UI_f7 = f * f27;
                            f8 = f27 * f15;
                        } else {
                            float f28 = f20 - f3;
                            float f29 = f21 - f18;
                            float hypot2 = (float) Math.hypot(f28, f29);
                            if (hypot2 > 0.001f) {
                                f8 = f29 / hypot2;
                                UI_f7 = f28 / hypot2;
                            } else {
                                UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                f8 = TimelineKeyframeEngine.ezDzCv6;
                            }
                        }
                        float wG8XtF = v9PYFr2V.wG8XtF(UI_f7, UhKhm3qDn5, f22, f20);
                        float wG8XtF2 = v9PYFr2V.wG8XtF(f8, UhKhm3qDn5, f22, f21);
                        naqqfti92 = naqqfti9;
                        awtYwvbE AAWjF6fH3 = naqqfti92.AAWjF6fH(wG8XtF, wG8XtF2);
                        awtYwvbE AAWjF6fH4 = naqqfti92.AAWjF6fH(f20, f21);
                        if (AAWjF6fH3 != null && AAWjF6fH4 != null) {
                            r5si7mvn.AAWjF6fH = (AAWjF6fH3.f6rOkeW - AAWjF6fH4.f6rOkeW) + r5si7mvn.AAWjF6fH;
                            r5si7mvn.QVd7WzeM = (AAWjF6fH3.whjgU - AAWjF6fH4.whjgU) + r5si7mvn.QVd7WzeM;
                        }
                        Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                    }
                    if (f2 != Ads_f9) {
                        r5si7mvn.ETXmI = (f2 * f22) + r5si7mvn.ETXmI;
                    }
                    f5 = 1.0f;
                    if (UhKhm3qDn7 != 1.0f) {
                        r5si7mvn.LyrUgTu = DeqBrqJkz(1.0f, UhKhm3qDn7, f22) * r5si7mvn.LyrUgTu;
                    }
                    f13 = TimelineKeyframeEngine.ezDzCv6;
                    if (f4 > TimelineKeyframeEngine.ezDzCv6 && AAWjF6fH2 != null) {
                        float atan2 = (((float) Math.atan2(AAWjF6fH2.whjgU - r5si7mvn.ezDzCv6(), AAWjF6fH2.f6rOkeW - r5si7mvn.whjgU())) / 0.017453292f) + f19;
                        float atan22 = ((float) Math.atan2(r5si7mvn.ezDzCv6, r5si7mvn.whjgU)) / 0.017453292f;
                        float f30 = r5si7mvn.ETXmI;
                        r5si7mvn.ETXmI = ((((((atan2 - (atan22 + f30)) % 360.0f) + 540.0f) % 360.0f) - 180.0f) * f4 * f22) + f30;
                    }
                    if (Ads_z4) {
                        r5si7mvn.pCMOplmOO(UhKhm3qDn10, UhKhm3qDn11, UhKhm3qDn12, f22, 1);
                    }
                } else {
                    naqqfti92 = naqqfti9;
                    f5 = f17;
                }
            }
            f17 = f5;
            naqqfti93 = naqqfti92;
            UhKhm3qDn9 = f19;
            wZgCypW = Ads_z4;
            f16 = f;
            UhKhm3qDn6 = f2;
            z3 = Ads_z;
            arrayList2 = arrayList;
            UhKhm3qDn8 = f4;
            f14 = f3;
        }
        boolean z6 = z3;
        return new I8btPwT5k(f14, f18, z6 ? Float.valueOf(f16) : null, z6 ? Float.valueOf(f15) : null);
    }

    public static float DeqBrqJkz(float f, float f2, float f3) {
        return v9PYFr2V.whjgU(f2, f, f3, f);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|(1:(1:(4:11|12|13|14)(2:16|17))(11:18|19|20|21|22|23|24|25|(3:27|28|29)|13|14))(6:92|(1:94)|95|96|97|(11:99|100|(1:102)(1:105)|103|104|23|24|25|(0)|13|14)(2:106|107))))|113|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00f8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd A[Catch: bfrpNR -> 0x01a1, TRY_ENTER, TRY_LEAVE, TryCatch #3 {bfrpNR -> 0x01a1, blocks: (B:25:0x00bf, B:32:0x00dd, B:39:0x0102, B:41:0x0116, B:44:0x012b, B:47:0x0133), top: B:24:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x017c -> B:22:0x0185). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object ETXmI(hDB7w hdb7w, int i, int i2, RIs4oPKOG rIs4oPKOG, ZoQjxgQI zoQjxgQI) {
        d8ENw d8enw;
        int i3;
        int i4;
        hDB7w hdb7w2;
        hDB7w hdb7w3;
        G4tDHF71Z nxY6Wnl;
        Float f;
        boolean Ads_z;
        zHCuvYh zhcuvyh;
        int i5;
        hDB7w hdb7w4;
        float JYycKj;
        float JYycKj2;
        float JYycKj3;
        DataModel_TXEfk3 tXEfk3;
        DataModel_EyVXRY eyVXRY;
        float f2;
        int i6;
        float f3;
        final int i7;
        final DataModel_xFIPftT xfipftt;
        d8ENw d8enw2;
        int Ads_i8;
        float f4;
        final int UI_i9;
        final float f5;
        final DataModel_TXEfk3 tXEfk32;
        final DataModel_EyVXRY eyVXRY2;
        final hDB7w hdb7w5;
        DataModel_xFIPftT xfipftt2;
        int i10;
        int i11 = i;
        if (zoQjxgQI instanceof d8ENw) {
            d8enw = (d8ENw) zoQjxgQI;
            int i12 = d8enw.rGxYDgGQl;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                d8enw.rGxYDgGQl = i12 - Integer.MIN_VALUE;
                Object obj = d8enw.rj2oTU;
                i3 = d8enw.rGxYDgGQl;
                int i13 = 30;
                float f6 = TimelineKeyframeEngine.ezDzCv6;
                int i14 = 1;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i3 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (i11 < TimelineKeyframeEngine.ezDzCv6) {
                        DpV6Uo.f6rOkeW("Index should be non-negative");
                    }
                    try {
                        JYycKj = rIs4oPKOG.JYycKj(2500.0f);
                        JYycKj2 = rIs4oPKOG.JYycKj(1500.0f);
                        JYycKj3 = rIs4oPKOG.JYycKj(50.0f);
                        tXEfk3 = new DataModel_TXEfk3();
                        tXEfk3.ADIKda = true;
                        eyVXRY = new DataModel_EyVXRY();
                        eyVXRY.ADIKda = EffectDef_ts0.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                    } catch (bfrpNR e) {
                        e = e;
                        hdb7w2 = hdb7w;
                        i4 = i11;
                        hdb7w3 = hdb7w2;
                        nxY6Wnl = EffectDef_ts0.nxY6Wnl(e.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                        float UI_f7 = e.ADIKda;
                        DataModel_aPtHE apthe = new DataModel_aPtHE();
                        f = new Float(UI_f7);
                        if (((Number) nxY6Wnl.ezDzCv6()).floatValue() == TimelineKeyframeEngine.ezDzCv6) {
                        }
                        zhcuvyh = new zHCuvYh(UI_f7, apthe, hdb7w3, i14);
                        d8enw.ADIKda = hdb7w3;
                        d8enw.AAWjF6fH = null;
                        d8enw.QVd7WzeM = null;
                        d8enw.ETXmI = null;
                        d8enw.yzolvGg = i4;
                        d8enw.rGxYDgGQl = 2;
                        if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl, f, null, !Ads_z, zhcuvyh, d8enw, 2) != chvqd) {
                        }
                        return chvqd;
                    }
                    if (BeCsUfuE(hdb7w, i)) {
                        throw new bfrpNR(hdb7w.whjgU(i), (G4tDHF71Z) eyVXRY.ADIKda);
                    }
                    hdb7w2 = hdb7w;
                    int i15 = i11 > ((PoseTrack_PGGFC5a1) hdb7w2.ezDzCv6).pCMOplmOO() ? 1 : 0;
                    DataModel_xFIPftT xfipftt3 = new DataModel_xFIPftT();
                    xfipftt3.ADIKda = 1;
                    f2 = JYycKj3;
                    i6 = i15;
                    f3 = JYycKj;
                    i7 = i2;
                    xfipftt = xfipftt3;
                    final float f8 = JYycKj2;
                    if (tXEfk3.ADIKda) {
                    }
                    return RHta768t.f6rOkeW;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i5 = d8enw.yzolvGg;
                    hdb7w4 = d8enw.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hdb7w4.UgSSdblux(i5);
                    return RHta768t.f6rOkeW;
                }
                i6 = d8enw.wZgCypW;
                float Ads_f9 = d8enw.qLct9R1Ik;
                JYycKj2 = d8enw.VqSO4Lt;
                f3 = d8enw.K9OlLG;
                int i16 = d8enw.LyrUgTu;
                int i17 = d8enw.yzolvGg;
                DataModel_xFIPftT xfipftt4 = d8enw.ETXmI;
                DataModel_EyVXRY eyVXRY3 = d8enw.QVd7WzeM;
                tXEfk3 = d8enw.AAWjF6fH;
                hdb7w3 = d8enw.ADIKda;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    hdb7w2 = hdb7w3;
                    eyVXRY = eyVXRY3;
                    f2 = Ads_f9;
                    i7 = i16;
                    i11 = i17;
                } catch (bfrpNR e2) {
                    e = e2;
                    i4 = i17;
                    nxY6Wnl = EffectDef_ts0.nxY6Wnl(e.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                    float f72 = e.ADIKda;
                    DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                    f = new Float(f72);
                    Ads_z = ((Number) nxY6Wnl.ezDzCv6()).floatValue() == TimelineKeyframeEngine.ezDzCv6;
                    zhcuvyh = new zHCuvYh(f72, apthe2, hdb7w3, i14);
                    d8enw.ADIKda = hdb7w3;
                    d8enw.AAWjF6fH = null;
                    d8enw.QVd7WzeM = null;
                    d8enw.ETXmI = null;
                    d8enw.yzolvGg = i4;
                    d8enw.rGxYDgGQl = 2;
                    if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl, f, null, !Ads_z, zhcuvyh, d8enw, 2) != chvqd) {
                        i5 = i4;
                        hdb7w4 = hdb7w3;
                        hdb7w4.UgSSdblux(i5);
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
                try {
                    xfipftt4.ADIKda++;
                    xfipftt = xfipftt4;
                    i13 = 30;
                    f6 = TimelineKeyframeEngine.ezDzCv6;
                } catch (bfrpNR e3) {
                    e = e3;
                    i4 = i11;
                    hdb7w3 = hdb7w2;
                    nxY6Wnl = EffectDef_ts0.nxY6Wnl(e.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                    float f722 = e.ADIKda;
                    DataModel_aPtHE apthe22 = new DataModel_aPtHE();
                    f = new Float(f722);
                    if (((Number) nxY6Wnl.ezDzCv6()).floatValue() == TimelineKeyframeEngine.ezDzCv6) {
                    }
                    zhcuvyh = new zHCuvYh(f722, apthe22, hdb7w3, i14);
                    d8enw.ADIKda = hdb7w3;
                    d8enw.AAWjF6fH = null;
                    d8enw.QVd7WzeM = null;
                    d8enw.ETXmI = null;
                    d8enw.yzolvGg = i4;
                    d8enw.rGxYDgGQl = 2;
                    if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl, f, null, !Ads_z, zhcuvyh, d8enw, 2) != chvqd) {
                    }
                    return chvqd;
                }
                final float f82 = JYycKj2;
                if (tXEfk3.ADIKda) {
                    try {
                    } catch (bfrpNR e4) {
                        e = e4;
                        i4 = i11;
                        d8enw2 = d8enw;
                        hdb7w3 = hdb7w2;
                    }
                    switch (hdb7w2.f6rOkeW) {
                        case 0:
                            Ads_i8 = ((PoseTrack_PGGFC5a1) hdb7w2.ezDzCv6).AAWjF6fH().LyrUgTu;
                            if (Ads_i8 > 0) {
                                try {
                                    try {
                                        try {
                                            int whjgU2 = hdb7w2.whjgU(i11);
                                            if (Math.abs(whjgU2) >= f3) {
                                                f4 = i6 != 0 ? f3 : -f3;
                                            } else {
                                                f4 = Math.max(Math.abs(whjgU2), f2);
                                                if (i6 == 0) {
                                                    f4 = -f4;
                                                }
                                            }
                                            G4tDHF71Z nxY6Wnl2 = EffectDef_ts0.nxY6Wnl((G4tDHF71Z) eyVXRY.ADIKda, f6, f6, i13);
                                            eyVXRY.ADIKda = nxY6Wnl2;
                                            final DataModel_aPtHE apthe3 = new DataModel_aPtHE();
                                            Float f10 = new Float(f4);
                                            boolean z2 = !(((Number) ((G4tDHF71Z) eyVXRY.ADIKda).ezDzCv6()).floatValue() == f6);
                                            final boolean z3 = i6 != 0;
                                            dLG4I dlg4i = new dLG4I() { // from class: n4cXT4Xw
                                                /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                                                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v24 float, still in use, count: 2, list:
                                                      (r2v24 float) from 0x002b: PHI (r2v20 float) = (r2v7 float), (r2v24 float) binds: [B:36:0x003b, B:6:0x0028] A[DONT_GENERATE, DONT_INLINE]
                                                      (r2v24 float) from 0x0026: CMP_L (r2v24 float), (r7v0 float) A[WRAPPED]
                                                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                                                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                                                    	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
                                                    	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
                                                    	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                    	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
                                                    	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
                                                    	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
                                                    	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                                                    */
                                                @Override // defpackage.dLG4I
                                                public final java.lang.Object invoke(java.lang.Object r11) {
                                                    /*
                                                        r10 = this;
                                                        C7xUxTg r11 = (defpackage.C7xUxTg) r11
                                                        hDB7w r0 = defpackage.hDB7w.this
                                                        int r1 = r2
                                                        boolean r2 = defpackage.Timeline_lw0.BeCsUfuE(r0, r1)
                                                        DataModel_TXEfk3 r3 = r5
                                                        boolean r4 = UI_r6
                                                        RHta768t r5 = defpackage.RHta768t.f6rOkeW
                                                        UI_r6 = 0
                                                        if (r2 != 0) goto Lb5
                                                        r2 = 0
                                                        float r7 = r3
                                                        int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                                                        if (r2 <= 0) goto L2d
                                                        DataModel_V5wTnZ r2 = r11.l844Z
                                                        java.lang.Object r2 = r2.getValue()
                                                        java.lang.Number r2 = (java.lang.Number) r2
                                                        float r2 = r2.floatValue()
                                                        int r8 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                                                        if (r8 <= 0) goto L2b
                                                        goto L3d
                                                    L2b:
                                                        r7 = r2
                                                        goto L3d
                                                    L2d:
                                                        DataModel_V5wTnZ r2 = r11.l844Z
                                                        java.lang.Object r2 = r2.getValue()
                                                        java.lang.Number r2 = (java.lang.Number) r2
                                                        float r2 = r2.floatValue()
                                                        int r8 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                                                        if (r8 >= 0) goto L2b
                                                    L3d:
                                                        DataModel_aPtHE r2 = r4
                                                        float r8 = r2.ADIKda
                                                        float r7 = r7 - r8
                                                        float r8 = r0.f6rOkeW(r7)
                                                        boolean r9 = defpackage.Timeline_lw0.BeCsUfuE(r0, r1)
                                                        if (r9 == 0) goto L4d
                                                        goto Lb5
                                                    L4d:
                                                        boolean r9 = defpackage.Timeline_lw0.yzolvGg(r4, r0, r1)
                                                        if (r9 != 0) goto Lb5
                                                        int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                                                        if (r8 != 0) goto Laf
                                                        float r8 = r2.ADIKda
                                                        float r8 = r8 + r7
                                                        r2.ADIKda = r8
                                                        float r2 = r7
                                                        if (r4 == 0) goto L74
                                                        DataModel_V5wTnZ r7 = r11.l844Z
                                                        java.lang.Object r7 = r7.getValue()
                                                        java.lang.Number r7 = (java.lang.Number) r7
                                                        float r7 = r7.floatValue()
                                                        int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                                                        if (r2 <= 0) goto L88
                                                        r11.f6rOkeW()
                                                        goto L88
                                                    L74:
                                                        DataModel_V5wTnZ r7 = r11.l844Z
                                                        java.lang.Object r7 = r7.getValue()
                                                        java.lang.Number r7 = (java.lang.Number) r7
                                                        float r7 = r7.floatValue()
                                                        float r2 = -r2
                                                        int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
                                                        if (r2 >= 0) goto L88
                                                        r11.f6rOkeW()
                                                    L88:
                                                        DataModel_xFIPftT r2 = r8
                                                        int r2 = r2.ADIKda
                                                        int r7 = r9
                                                        r8 = 2
                                                        if (r4 == 0) goto La1
                                                        if (r2 < r8) goto Lb5
                                                        int r2 = r0.l844Z()
                                                        int r2 = r1 - r2
                                                        if (r2 <= r7) goto Lb5
                                                        int r2 = r1 - r7
                                                        r0.UgSSdblux(r2)
                                                        goto Lb5
                                                    La1:
                                                        if (r2 < r8) goto Lb5
                                                        int r2 = r0.ezDzCv6()
                                                        int r2 = r2 - r1
                                                        if (r2 <= r7) goto Lb5
                                                        int r7 = r7 + r1
                                                        r0.UgSSdblux(r7)
                                                        goto Lb5
                                                    Laf:
                                                        r11.f6rOkeW()
                                                        r3.ADIKda = UI_r6
                                                        return r5
                                                    Lb5:
                                                        boolean r2 = defpackage.Timeline_lw0.yzolvGg(r4, r0, r1)
                                                        if (r2 == 0) goto Lc4
                                                        r0.UgSSdblux(r1)
                                                        r3.ADIKda = UI_r6
                                                        r11.f6rOkeW()
                                                        return r5
                                                    Lc4:
                                                        boolean r11 = defpackage.Timeline_lw0.BeCsUfuE(r0, r1)
                                                        if (r11 != 0) goto Lcb
                                                        return r5
                                                    Lcb:
                                                        int r11 = r0.whjgU(r1)
                                                        bfrpNR r0 = new bfrpNR
                                                        DataModel_EyVXRY r10 = r10
                                                        java.lang.Object r10 = r10.ADIKda
                                                        G4tDHF71Z r10 = (defpackage.G4tDHF71Z) r10
                                                        r0.<init>(r11, r10)
                                                        throw r0
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.n4cXT4Xw.invoke(java.lang.Object):java.lang.Object");
                                                }
                                            };
                                            d8enw.ADIKda = hdb7w3;
                                            d8enw.AAWjF6fH = tXEfk3;
                                            d8enw.QVd7WzeM = eyVXRY2;
                                            d8enw.ETXmI = xfipftt2;
                                            d8enw.yzolvGg = i4;
                                            d8enw.LyrUgTu = i10;
                                            d8enw.K9OlLG = f3;
                                            d8enw.VqSO4Lt = JYycKj2;
                                            d8enw.qLct9R1Ik = f2;
                                            d8enw.wZgCypW = i6;
                                            d8enw.rGxYDgGQl = 1;
                                            if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl2, f10, null, z2, dlg4i, d8enw2, 2) != chvqd) {
                                                hdb7w2 = hdb7w3;
                                                eyVXRY = eyVXRY2;
                                                xfipftt4 = xfipftt2;
                                                i11 = i4;
                                                i7 = i10;
                                                d8enw = d8enw2;
                                                xfipftt4.ADIKda++;
                                                xfipftt = xfipftt4;
                                                i13 = 30;
                                                f6 = TimelineKeyframeEngine.ezDzCv6;
                                                final float f822 = JYycKj2;
                                                if (tXEfk3.ADIKda) {
                                                }
                                            }
                                        } catch (bfrpNR e5) {
                                            e = e5;
                                            d8enw = d8enw2;
                                            nxY6Wnl = EffectDef_ts0.nxY6Wnl(e.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                                            float f7222 = e.ADIKda;
                                            DataModel_aPtHE apthe222 = new DataModel_aPtHE();
                                            f = new Float(f7222);
                                            if (((Number) nxY6Wnl.ezDzCv6()).floatValue() == TimelineKeyframeEngine.ezDzCv6) {
                                            }
                                            zhcuvyh = new zHCuvYh(f7222, apthe222, hdb7w3, i14);
                                            d8enw.ADIKda = hdb7w3;
                                            d8enw.AAWjF6fH = null;
                                            d8enw.QVd7WzeM = null;
                                            d8enw.ETXmI = null;
                                            d8enw.yzolvGg = i4;
                                            d8enw.rGxYDgGQl = 2;
                                            if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl, f, null, !Ads_z, zhcuvyh, d8enw, 2) != chvqd) {
                                            }
                                            return chvqd;
                                        }
                                        d8enw2 = d8enw;
                                    } catch (bfrpNR PoseTrack_e6) {
                                        e = PoseTrack_e6;
                                        nxY6Wnl = EffectDef_ts0.nxY6Wnl(e.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 30);
                                        float f72222 = e.ADIKda;
                                        DataModel_aPtHE apthe2222 = new DataModel_aPtHE();
                                        f = new Float(f72222);
                                        if (((Number) nxY6Wnl.ezDzCv6()).floatValue() == TimelineKeyframeEngine.ezDzCv6) {
                                        }
                                        zhcuvyh = new zHCuvYh(f72222, apthe2222, hdb7w3, i14);
                                        d8enw.ADIKda = hdb7w3;
                                        d8enw.AAWjF6fH = null;
                                        d8enw.QVd7WzeM = null;
                                        d8enw.ETXmI = null;
                                        d8enw.yzolvGg = i4;
                                        d8enw.rGxYDgGQl = 2;
                                        if (EffectDef_L2rF0s4.u7AVZt5(nxY6Wnl, f, null, !Ads_z, zhcuvyh, d8enw, 2) != chvqd) {
                                        }
                                        return chvqd;
                                    }
                                    hdb7w3 = hdb7w5;
                                    i4 = UI_i9;
                                    tXEfk3 = tXEfk32;
                                    JYycKj2 = f822;
                                    xfipftt2 = xfipftt;
                                    i10 = i7;
                                } catch (bfrpNR e7) {
                                    e = e7;
                                    hdb7w3 = hdb7w5;
                                    i4 = UI_i9;
                                }
                                UI_i9 = i11;
                                f5 = f4;
                                tXEfk32 = tXEfk3;
                                eyVXRY2 = eyVXRY;
                                hdb7w5 = hdb7w2;
                                return chvqd;
                            }
                            break;
                        default:
                            Ads_i8 = ((FIA8Zj) hdb7w2.ezDzCv6).LyrUgTu();
                            if (Ads_i8 > 0) {
                            }
                            break;
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }
        d8enw = new d8ENw(zoQjxgQI);
        Object obj2 = d8enw.rj2oTU;
        i3 = d8enw.rGxYDgGQl;
        int i132 = 30;
        float f62 = TimelineKeyframeEngine.ezDzCv6;
        int i142 = 1;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i3 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x00ed, code lost:
    
        if (r13.equals("left") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0103, code lost:
    
        r13 = 'l';
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x00f6, code lost:
    
        if (r13.equals("r") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0101, code lost:
    
        if (r13.equals("l") != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e6, code lost:
    
        if (r13.equals("right") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f9, code lost:
    
        r13 = 'r';
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TlNu9WR EdgpIq(String str) {
        boolean Ads_z;
        String str2;
        boolean z2;
        int i;
        int i2 = Token.EXPORT;
        DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            char charAt = str.charAt(i4);
            if (Character.isLetterOrDigit(charAt)) {
                if (i3 >= 0) {
                    char charAt2 = str.charAt(i4 - 1);
                    if (Character.isDigit(charAt2) != Character.isDigit(charAt) || ((Character.isLowerCase(charAt2) && Character.isUpperCase(charAt)) || (Character.isUpperCase(charAt2) && Character.isUpperCase(charAt) && (i = i4 + 1) < str.length() && Character.isLowerCase(str.charAt(i))))) {
                        arrayList.add(EffectDef_p54LN8d.rinpGNjq6(i3, i4));
                    }
                }
                i3 = i4;
            } else {
                if (i3 >= 0) {
                    arrayList.add(EffectDef_p54LN8d.rinpGNjq6(i3, i4));
                }
                i3 = -1;
            }
        }
        if (i3 >= 0) {
            arrayList.add(EffectDef_p54LN8d.rinpGNjq6(i3, str.length()));
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            Ads_z = true;
            if (i5 >= size) {
                break;
            }
            Object obj = arrayList.get(i5);
            i5++;
            yLL1s yll1s = (yLL1s) obj;
            yll1s.getClass();
            String lowerCase = str.substring(yll1s.ADIKda, yll1s.AAWjF6fH + 1).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList2.add(lowerCase);
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        Character ch = null;
        while (true) {
            if (i6 >= size2) {
                str2 = null;
                i6 = -1;
                break;
            }
            String str3 = (String) arrayList2.get(i6);
            int hashCode = str3.hashCode();
            if (hashCode != 108) {
                if (hashCode != i2) {
                    if (hashCode != 3317767) {
                        if (hashCode == 108511772) {
                        }
                    }
                    ch = null;
                }
            }
            if (ch != null) {
                String substring = str.substring(0, ((yLL1s) arrayList.get(i6)).ADIKda);
                Locale locale = Locale.ROOT;
                String lowerCase2 = substring.toLowerCase(locale);
                lowerCase2.getClass();
                String lowerCase3 = str.substring(((yLL1s) arrayList.get(i6)).AAWjF6fH + 1).toLowerCase(locale);
                lowerCase3.getClass();
                str2 = v9PYFr2V.ETXmI(lowerCase2, "#", lowerCase3);
                break;
            }
            i6++;
            i2 = Token.EXPORT;
        }
        int i7 = 0;
        boolean z3 = false;
        while (i7 < arrayList2.size()) {
            if (i7 != i6) {
                String str4 = (String) arrayList2.get(i7);
                if (!TlNu9WR.l844Z.contains(str4)) {
                    break;
                }
                if (EffectDef_kpF3wsvz.efpUr(str4, "bip")) {
                    z3 = Ads_z;
                }
                int Ads_i8 = i7 + 1;
                if (Ads_i8 >= arrayList2.size() || Ads_i8 == i6) {
                    z2 = z3;
                } else {
                    CharSequence charSequence = (CharSequence) arrayList2.get(Ads_i8);
                    z2 = z3;
                    for (int UI_i9 = 0; UI_i9 < charSequence.length(); UI_i9++) {
                        if (Character.isDigit(charSequence.charAt(UI_i9))) {
                        }
                    }
                    i7 += 2;
                    z3 = z2;
                    Ads_z = true;
                }
                i7 = Ads_i8;
                z3 = z2;
                Ads_z = true;
            } else {
                i7++;
            }
        }
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(i7, arrayList2.size());
        ArrayList arrayList3 = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            Object next = vga4y9fVar.next();
            if (((Number) next).intValue() != i6) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        if (arrayList4.size() > 1 && TlNu9WR.UgSSdblux.contains(arrayList2.get(((Number) arrayList4.get(0)).intValue()))) {
            arrayList4.remove(0);
        }
        String RB9Whqf = BVWVeKmIb.RB9Whqf(arrayList4, "", null, null, new Xf9BNCqkM(2, arrayList2), 30);
        if (ch == null && z3 && !arrayList4.isEmpty()) {
            int i10 = 0;
            while (true) {
                if (i10 >= str.length()) {
                    break;
                }
                if (Character.isUpperCase(str.charAt(i10))) {
                    for (int i11 = 0; i11 < str.length(); i11++) {
                        if (Character.isLowerCase(str.charAt(i11))) {
                            break;
                        }
                    }
                } else {
                    i10++;
                }
            }
            String str5 = (String) arrayList2.get(((Number) arrayList4.get(0)).intValue());
            if (str5.length() > 1 && FrFCZD.EdgpIq("EffectDef_lr", str5.charAt(0)) && Character.isLetter(str5.charAt(1))) {
                ch = Character.valueOf(str5.charAt(0));
                int i12 = ((yLL1s) arrayList.get(((Number) arrayList4.get(0)).intValue())).ADIKda;
                String substring2 = str.substring(0, i12);
                Locale locale2 = Locale.ROOT;
                String lowerCase4 = substring2.toLowerCase(locale2);
                lowerCase4.getClass();
                String lowerCase5 = str.substring(i12 + 1).toLowerCase(locale2);
                lowerCase5.getClass();
                str2 = v9PYFr2V.ETXmI(lowerCase4, "#", lowerCase5);
                RB9Whqf = RB9Whqf.substring(1);
            }
        }
        if (ch == null) {
            String lowerCase6 = str.toLowerCase(Locale.ROOT);
            lowerCase6.getClass();
            Iterator it2 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("left", 'l'), new DataModel_yluye("right", 'r'), new DataModel_yluye("左", 'l'), new DataModel_yluye("右", 'r')).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) it2.next();
                String str6 = (String) yluyeVar.ADIKda;
                Character ch2 = (Character) yluyeVar.AAWjF6fH;
                ch2.getClass();
                if (FrFCZD.UhKhm3qDn(lowerCase6, str6, false)) {
                    str2 = T2AXuk0.NypfFTf(lowerCase6, str6, "#");
                    RB9Whqf = T2AXuk0.NypfFTf(RB9Whqf, str6, "");
                    ch = ch2;
                    break;
                }
            }
        }
        return new TlNu9WR(ch, RB9Whqf, z3, str2);
    }

    public static final long HFMOOd6dn(BpwpezWGZ bpwpezWGZ, OYFP5 oyfp5, float f, float f2, float f3, float f4, float f5) {
        long f6rOkeW2 = bpwpezWGZ != null ? bpwpezWGZ.f6rOkeW(f4, f5) : oyfp5.whjgU(f4, f5);
        return (Float.floatToRawIntBits(v9PYFr2V.ezDzCv6(f2, f, (int) (f6rOkeW2 >> 32))) << 32) | (Float.floatToRawIntBits(v9PYFr2V.ezDzCv6(f2, f3, (int) (f6rOkeW2 & 4294967295L))) & 4294967295L);
    }

    public static float HyZdy(int i, int i2, int i3) {
        return (j8bBm6Bc((i * 73856093) ^ (i2 * 19349663), i3 * 83492791, 7) * 2.0f) - 1.0f;
    }

    public static float ICM9sxe(float f) {
        return x81uH1X.whjgU(f, 2.0f, 3.0f, f * f);
    }

    public static float IexGxNR(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    public static float[] IlzY9q(float f) {
        double d = f * 0.017453292f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        return new float[]{cos, TimelineKeyframeEngine.ezDzCv6, sin, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -sin, TimelineKeyframeEngine.ezDzCv6, cos};
    }

    public static final PKZt48 JDp16() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Gradient", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(11.0f, 9.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 9.0f, 11.0f, 2.0f, 2.0f);
        ol8hshfc.pCMOplmOO(9.0f, 13.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 11.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 15.0f, 9.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(7.0f, 9.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(7.0f, 11.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 3.0f);
        ol8hshfc.pCMOplmOO(5.0f, 3.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfc.LyrUgTu(14.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(14.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.pCMOplmOO(21.0f, 5.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 18.0f);
        ol8hshfc.pCMOplmOO(7.0f, 18.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 13.0f, 18.0f, -2.0f, -2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(17.0f, 18.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 19.0f, 11.0f, -2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(9.0f, 15.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(7.0f, 13.0f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 15.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 11.0f);
        ol8hshfc.pCMOplmOO(5.0f, 5.0f);
        ol8hshfc.HFMOOd6dn(14.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Lq4ABli JYycKj(Model3D_eCfmV ecfmv, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        boolean HFMOOd6dn2;
        Object NypfFTf;
        bcOBOeMNL bcoboemnl;
        boolean HFMOOd6dn3;
        Object NypfFTf2;
        Object obj = ecfmv.VqSO4Lt;
        if (Ads_z) {
            PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
            guo9vfan.getClass();
            List list = guo9vfan.nccOKIk2y;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj2;
                if (z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                z2 = true;
                bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
                HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
                NypfFTf = a9wpCYS.NypfFTf();
                Object obj3 = FIgRr.f6rOkeW;
                if (!HFMOOd6dn2 || NypfFTf == obj3) {
                    NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new Lq4ABli());
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                bcoboemnl = (bcOBOeMNL) NypfFTf;
                Boolean valueOf = Boolean.valueOf(z2);
                HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (!HFMOOd6dn3 || NypfFTf2 == obj3) {
                    NypfFTf2 = new cwid2Z(z2, bcoboemnl, nxY6Wnl, (Skjdi) null);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                EffectDef_wMIEmhTEE.DeqBrqJkz(obj, valueOf, (HZG6iE9) NypfFTf2, a9wpCYS);
                return !z2 ? (Lq4ABli) bcoboemnl.getValue() : new Lq4ABli();
            }
        }
        z2 = false;
        bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
        HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(obj);
        NypfFTf = a9wpCYS.NypfFTf();
        Object obj32 = FIgRr.f6rOkeW;
        if (!HFMOOd6dn2) {
        }
        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(new Lq4ABli());
        a9wpCYS.IlzY9q(NypfFTf);
        bcoboemnl = (bcOBOeMNL) NypfFTf;
        Boolean valueOf2 = Boolean.valueOf(z2);
        HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.pCMOplmOO(z2) | a9wpCYS.HFMOOd6dn(nxY6Wnl2);
        NypfFTf2 = a9wpCYS.NypfFTf();
        if (!HFMOOd6dn3) {
        }
        NypfFTf2 = new cwid2Z(z2, bcoboemnl, nxY6Wnl2, (Skjdi) null);
        a9wpCYS.IlzY9q(NypfFTf2);
        EffectDef_wMIEmhTEE.DeqBrqJkz(obj, valueOf2, (HZG6iE9) NypfFTf2, a9wpCYS);
        if (!z2) {
        }
    }

    public static final lEQ2Qob K54fJgGL(lEQ2Qob leq2qob, GDlMcAC gDlMcAC, dLG4I dlg4i) {
        gDlMcAC.getClass();
        dlg4i.getClass();
        return new lEQ2Qob(new PoseTrack_VBxM8JI(leq2qob, 3, gDlMcAC), leq2qob.whjgU, leq2qob.ezDzCv6, dlg4i);
    }

    public static final int K9OlLG(Integer num, int i, DataModel_TXEfk3 tXEfk3, int i2) {
        if (num != null) {
            i2 = num.intValue();
        }
        if (i2 > i) {
            tXEfk3.ADIKda = true;
        }
        return EffectDef_p54LN8d.Nz1TwXGk(i2, 0, i);
    }

    public static final Dr4CJZP LjzdkTaiR(Dr4CJZP dr4CJZP) {
        Dr4CJZP ezDzCv62 = dr4CJZP.ezDzCv6();
        int whjgU2 = ezDzCv62.whjgU();
        for (int i = 0; i < whjgU2; i++) {
            ezDzCv62.l844Z(dr4CJZP.f6rOkeW(i), i);
        }
        return ezDzCv62;
    }

    public static DataModel_yluye LyrUgTu(float f, float f2, float[] fArr) {
        return new DataModel_yluye(Float.valueOf((fArr[2] * f2) + (fArr[0] * f) + fArr[4]), Float.valueOf((fArr[3] * f2) + (fArr[1] * f) + fArr[5]));
    }

    public static final fdESU M2b6zB(Context context, Uri uri) {
        Object qTFpCLH;
        Object obj = Yw0mQEmO.f6rOkeW;
        context.getClass();
        uri.getClass();
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[Parser.ARGC_LIMIT];
                    long j = 0;
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                            qTFpCLH = new VTEAoCF(byteArray);
                            break;
                        }
                        j += read;
                        if (j > 2097152) {
                            qTFpCLH = BJV1k.f6rOkeW;
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    openInputStream.close();
                } finally {
                }
            } else {
                qTFpCLH = obj;
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null) {
            obj = qTFpCLH;
        }
        return (fdESU) obj;
    }

    public static final void NypfFTf(BIDjF bIDjF, f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        bIDjF.getClass();
        if (EffectDef_kpF3wsvz.efpUr(f84bunfVar.l844Z(), nFoYqD.l844Z)) {
            bIDjF.f6rOkeW.getClass();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static PKZt48 Nz1TwXGk(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -2141602328:
                if (str.equals("starfield")) {
                    return EffectDef_kpF3wsvz.HyZdy();
                }
                break;
            case -2084080173:
                if (str.equals("constellation")) {
                    return BitmapEffectRenderer_Merged.wDcZsq();
                }
                break;
            case -2076913094:
                if (str.equals("timecode")) {
                    return EffectDef_GrA1D9F.HFMOOd6dn();
                }
                break;
            case -2062606614:
                if (str.equals("hexagon_tiling")) {
                    return EffectDef_s4.vm8bbaTX();
                }
                break;
            case -2029164829:
                if (str.equals("raster_extrude")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -2028959455:
                if (str.equals("linear_wipe")) {
                    return EffectDef_AzTh91e.efpUr();
                }
                break;
            case -2009767179:
                if (str.equals("contour_gradient")) {
                    return JDp16();
                }
                break;
            case -1987589168:
                if (str.equals("circular_ripple")) {
                    return Timeline_lEaEuxc.efpUr();
                }
                break;
            case -1965003230:
                if (str.equals("squeeze")) {
                    return EffectDef_Vc02bE4.kYyJL6z();
                }
                break;
            case -1924186510:
                if (str.equals("shape_star_prism")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -1922888767:
                if (str.equals("gradient_ramp")) {
                    return JDp16();
                }
                break;
            case -1916424127:
                if (str.equals("shape_three_axis_cross")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -1852475210:
                if (str.equals("dark_glow")) {
                    return EffectDef_t4.yzolvGg();
                }
                break;
            case -1814752257:
                if (str.equals("slider_control")) {
                    return EffectDef_ahYTF0COw.j8bBm6Bc();
                }
                break;
            case -1794618702:
                if (str.equals("shape_pyramid")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -1705847516:
                if (str.equals("voronoi_cells")) {
                    return Timeline_vOY1MgJ.v1apS();
                }
                break;
            case -1676296883:
                if (str.equals("lens_flare")) {
                    return EffectDef_AzTh91e.wDcZsq();
                }
                break;
            case -1665087476:
                if (str.equals("tile_rotate")) {
                    return EffectDef_BglaSBzKQ.kYyJL6z();
                }
                break;
            case -1664798664:
                if (str.equals("copy_background")) {
                    return EffectDef_yk.HyZdy();
                }
                break;
            case -1664688712:
                if (str.equals("spin_streaks")) {
                    return Timeline_lEaEuxc.efpUr();
                }
                break;
            case -1638972371:
                if (str.equals("shape_box")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -1624194075:
                if (str.equals("shape_ellipsoid")) {
                    return EffectDef_yk.jFnKp();
                }
                break;
            case -1596057515:
                if (str.equals("shadow_highlight")) {
                    return EffectDef_P7QN3tBz.kYyJL6z();
                }
                break;
            case -1512999658:
                if (str.equals("chroma_key")) {
                    return EffectDef_kg2B870dM.wZgCypW();
                }
                break;
            case -1422241156:
                if (str.equals("repeater_path")) {
                    return EffectDef_s4NUsDJA4.QVd7WzeM();
                }
                break;
            case -1392658522:
                if (str.equals("bender")) {
                    return EffectDef_kg2B870dM.qLct9R1Ik();
                }
                break;
            case -1392607189:
                if (str.equals("gaussian_blur")) {
                    return Timeline_xc1.K9OlLG();
                }
                break;
            case -1392586322:
                if (str.equals("point_control")) {
                    return EffectDef_vg0.lfEweIeJ();
                }
                break;
            case -1383304148:
                if (str.equals("border")) {
                    return EffectDef_wMIEmhTEE.y5Wb1RRUB();
                }
                break;
            case -1349267840:
                if (str.equals("viewer_360")) {
                    return EffectDef_b7.LjzdkTaiR();
                }
                break;
            case -1349116572:
                if (str.equals("curves")) {
                    return EffectDef_sZJ9jWcP.LyrUgTu();
                }
                break;
            case -1333669979:
                if (str.equals("shape_star_polyhedron")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case -1312580909:
                if (str.equals("bump_map")) {
                    return EffectDef_sTjtLM2WD.rj2oTU();
                }
                break;
            case -1282316779:
                if (str.equals("polar_displacement_map")) {
                    return EffectDef_bapWYK.yzolvGg();
                }
                break;
            case -1206369853:
                if (str.equals("edge_softness")) {
                    return EffectDef_rFNUJbAal.LjzdkTaiR();
                }
                break;
            case -1152699686:
                if (str.equals("edges_colorize")) {
                    return EffectDef_b22.efpUr();
                }
                break;
            case -1106127505:
                if (str.equals("levels")) {
                    return EffectDef_ZbzY8.VqSO4Lt();
                }
                break;
            case -1078201347:
                if (str.equals("luma_key")) {
                    return Timeline_xc1.VqSO4Lt();
                }
                break;
            case -1059496547:
                if (str.equals("tritone")) {
                    return EffectDef_b22.efpUr();
                }
                break;
            case -1019779949:
                if (str.equals("offset")) {
                    return EffectDef_kkE67MZZm.K9OlLG();
                }
                break;
            case -974012392:
                if (str.equals("chromatic_aberration")) {
                    return Timeline_xc1.VqSO4Lt();
                }
                break;
            case -931257130:
                if (str.equals("ribbon")) {
                    return EffectDef_wMIEmhTEE.K54fJgGL();
                }
                break;
            case -917612364:
                if (str.equals("electric_edges")) {
                    return Timeline_an1.JDp16();
                }
                break;
            case -891985829:
                if (str.equals("strips")) {
                    return EffectDef_b7ZaW2Sr.ul9uLJUM();
                }
                break;
            case -887425744:
                if (str.equals("color_balance_hls")) {
                    return EffectDef_b22.efpUr();
                }
                break;
            case -862999145:
                if (str.equals("motion_tile")) {
                    return EffectDef_P7QN3tBz.nccOKIk2y();
                }
                break;
            case -862547864:
                if (str.equals("tunnel")) {
                    return Timeline_an1.YjE2wtb2();
                }
                break;
            case -860844077:
                if (str.equals("twitch")) {
                    return EffectDef_sTjtLM2WD.rGxYDgGQl();
                }
                break;
            case -771931656:
                if (str.equals("flicker")) {
                    return Timeline_vOY1MgJ.u7AVZt5();
                }
                break;
            case -709511495:
                if (str.equals("liquid_glass")) {
                    return EffectDef_z3JbSK.yzolvGg();
                }
                break;
            case -685472288:
                if (str.equals("depth_map")) {
                    return EffectDef_kpF3wsvz.nxY6Wnl();
                }
                break;
            case -653397093:
                if (str.equals("simple_starfield")) {
                    return BitmapEffectRenderer_Merged.wDcZsq();
                }
                break;
            case -607197263:
                if (str.equals("tile_shift")) {
                    PKZt48 pKZt48 = PoseTrack_hIZMnwM.f6rOkeW;
                    if (pKZt48 != null) {
                        return pKZt48;
                    }
                    d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ViewQuilt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc ol8hshfc = new oL8HshFc();
                    ol8hshfc.AAWjF6fH(21.0f, 5.0f);
                    ol8hshfc.LyrUgTu(6.5f);
                    ol8hshfc.UgSSdblux(9.33f);
                    ol8hshfc.yzolvGg(5.0f);
                    ol8hshfc.UgSSdblux(21.0f);
                    ol8hshfc.ezDzCv6();
                    ol8hshfc.AAWjF6fH(14.67f, 19.0f);
                    ol8hshfc.LyrUgTu(-6.5f);
                    ol8hshfc.UgSSdblux(9.33f);
                    ol8hshfc.yzolvGg(19.0f);
                    ol8hshfc.UgSSdblux(14.67f);
                    ol8hshfc.ezDzCv6();
                    ol8hshfc.AAWjF6fH(15.67f, 12.5f);
                    ol8hshfc.yzolvGg(19.0f);
                    ol8hshfc.UgSSdblux(21.0f);
                    ol8hshfc.LyrUgTu(-6.5f);
                    ol8hshfc.UgSSdblux(15.67f);
                    ol8hshfc.ezDzCv6();
                    ol8hshfc.AAWjF6fH(8.33f, 19.0f);
                    ol8hshfc.yzolvGg(5.0f);
                    ol8hshfc.UgSSdblux(3.0f);
                    ol8hshfc.LyrUgTu(14.0f);
                    ol8hshfc.UgSSdblux(8.33f);
                    ol8hshfc.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU2 = d5fsfvv1s.whjgU();
                    PoseTrack_hIZMnwM.f6rOkeW = whjgU2;
                    return whjgU2;
                }
                break;
            case -594550373:
                if (str.equals("linear_streaks")) {
                    return EffectDef_lr.u7AVZt5();
                }
                break;
            case -591149716:
                if (str.equals("camera_shake")) {
                    return EffectDef_t4HKSl2w.ADIKda();
                }
                break;
            case -583889844:
                if (str.equals("fractal_noise")) {
                    return EffectDef_p54LN8d.UhKhm3qDn();
                }
                break;
            case -519278452:
                if (str.equals("magnify_background")) {
                    return EffectDef_b7.kYyJL6z();
                }
                break;
            case -415958688:
                if (str.equals("contour_strips")) {
                    return EffectDef_b7ZaW2Sr.ul9uLJUM();
                }
                break;
            case -415360708:
                if (str.equals("iridescence")) {
                    return JDp16();
                }
                break;
            case -392217792:
                if (str.equals("radial_shadow")) {
                    return EffectDef_FnJjO.UgSSdblux();
                }
                break;
            case -381615631:
                if (str.equals("angle_control")) {
                    return EffectDef_BglaSBzKQ.kYyJL6z();
                }
                break;
            case -341977881:
                if (str.equals("pulse_size")) {
                    return EffectDef_sZJ9jWcP.wZgCypW();
                }
                break;
            case -267623558:
                if (str.equals("bevel_emboss")) {
                    return EffectDef_wMIEmhTEE.y5Wb1RRUB();
                }
                break;
            case -143044020:
                if (str.equals("pixelate")) {
                    return EffectDef_b22.nccOKIk2y();
                }
                break;
            case -133556559:
                if (str.equals("psyko_blobs")) {
                    return Timeline_an1.IexGxNR();
                }
                break;
            case -65186152:
                if (str.equals("color_temperature")) {
                    PKZt48 pKZt482 = EffectDef_BglaSBzKQ.whjgU;
                    if (pKZt482 != null) {
                        return pKZt482;
                    }
                    d5fsFvv1S d5fsfvv1s2 = new d5fsFvv1S("Filled.Thermostat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i2 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d2 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc ol8hshfc2 = new oL8HshFc();
                    ol8hshfc2.AAWjF6fH(15.0f, 13.0f);
                    ol8hshfc2.yzolvGg(5.0f);
                    ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                    ol8hshfc2.QVd7WzeM(9.0f, 3.34f, 9.0f, 5.0f);
                    ol8hshfc2.LyrUgTu(8.0f);
                    ol8hshfc2.l844Z(-1.21f, 0.91f, -2.0f, 2.37f, -2.0f, 4.0f);
                    ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
                    ol8hshfc2.ETXmI(5.0f, -2.24f, 5.0f, -5.0f);
                    ol8hshfc2.ul9uLJUM(17.0f, 15.37f, 16.21f, 13.91f, 15.0f, 13.0f);
                    ol8hshfc2.ezDzCv6();
                    ol8hshfc2.AAWjF6fH(11.0f, 11.0f);
                    ol8hshfc2.yzolvGg(5.0f);
                    ol8hshfc2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                    ol8hshfc2.ETXmI(1.0f, 0.45f, 1.0f, 1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.HFMOOd6dn(-1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.HFMOOd6dn(1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.HFMOOd6dn(-1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.HFMOOd6dn(1.0f);
                    ol8hshfc2.LyrUgTu(1.0f);
                    ol8hshfc2.UgSSdblux(11.0f);
                    ol8hshfc2.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s2, ol8hshfc2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU3 = d5fsfvv1s2.whjgU();
                    EffectDef_BglaSBzKQ.whjgU = whjgU3;
                    return whjgU3;
                }
                break;
            case -53094363:
                if (str.equals("halftone")) {
                    return Timeline_an1.IexGxNR();
                }
                break;
            case -35232976:
                if (str.equals("brightness_contrast")) {
                    return EffectDef_t4HKSl2w.pCMOplmOO();
                }
                break;
            case 3020089:
                if (str.equals("bend")) {
                    return EffectDef_lr.wG8XtF();
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    return EffectDef_q6Jrxn.O6GpiiET();
                }
                break;
            case 3065388:
                if (str.equals("curl")) {
                    return Timeline_lEaEuxc.efpUr();
                }
                break;
            case 3089482:
                if (str.equals("dots")) {
                    return Timeline_xc1.K9OlLG();
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    return EffectDef_rFNUJbAal.kYyJL6z();
                }
                break;
            case 3181382:
                if (str.equals("grid")) {
                    return AudioDecodeAAC_Merged.YjE2wtb2();
                }
                break;
            case 3371385:
                if (str.equals("hue_saturation")) {
                    return EffectDef_vg0.j8bBm6Bc();
                }
                break;
            case 3493257:
                if (str.equals("rays")) {
                    return EffectDef_lpDEzQ097.efpUr();
                }
                break;
            case 3536962:
                if (str.equals("spin")) {
                    return EffectDef_p54LN8d.w1oFEcp8();
                }
                break;
            case 10007960:
                if (str.equals("palette_map")) {
                    return EffectDef_vg0.j8bBm6Bc();
                }
                break;
            case 25109205:
                if (str.equals("particular")) {
                    return EffectDef_kpF3wsvz.HyZdy();
                }
                break;
            case 98436988:
                if (str.equals("glass")) {
                    return EffectDef_BglaSBzKQ.u7AVZt5();
                }
                break;
            case 109209483:
                if (str.equals("satin")) {
                    return EffectDef_lr.wG8XtF();
                }
                break;
            case 109854462:
                if (str.equals("swing")) {
                    return EffectDef_ZbzY8.rj2oTU();
                }
                break;
            case 109854591:
                if (str.equals("swirl")) {
                    return Timeline_lEaEuxc.efpUr();
                }
                break;
            case 222902024:
                if (str.equals("lens_blur")) {
                    return EffectDef_t4.ETXmI();
                }
                break;
            case 240232095:
                if (str.equals("gamma_exposure")) {
                    return EffectDef_IbZHUkiv.HyZdy();
                }
                break;
            case 304239326:
                if (str.equals("fast_box_blur")) {
                    return EffectDef_a21.NypfFTf();
                }
                break;
            case 375980143:
                if (str.equals("layer_control")) {
                    return EffectDef_kpF3wsvz.nxY6Wnl();
                }
                break;
            case 432958576:
                if (str.equals("drop_shadow")) {
                    return EffectDef_kpF3wsvz.DeqBrqJkz();
                }
                break;
            case 434091088:
                if (str.equals("find_edges")) {
                    return EffectDef_wMIEmhTEE.K54fJgGL();
                }
                break;
            case 449194113:
                if (str.equals("color_control")) {
                    return ModelVideoImportPipeline.vnhhF08tq();
                }
                break;
            case 473865754:
                if (str.equals("audio_spectrum")) {
                    return EffectDef_rFNUJbAal.u7AVZt5();
                }
                break;
            case 573409800:
                if (str.equals("oscillate")) {
                    return EffectDef_kkE67MZZm.K9OlLG();
                }
                break;
            case 596137977:
                if (str.equals("stretch_segment")) {
                    return EffectDef_P7QN3tBz.u7AVZt5();
                }
                break;
            case 610071639:
                if (str.equals("fade_in_out")) {
                    return Timeline_vOY1MgJ.nccOKIk2y();
                }
                break;
            case 616881993:
                if (str.equals("shape_octahedron")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case 648361338:
                if (str.equals("unsharp_mask")) {
                    return Timeline_an1.j8bBm6Bc();
                }
                break;
            case 661577444:
                if (str.equals("water_floor")) {
                    return EffectDef_p54LN8d.UhKhm3qDn();
                }
                break;
            case 686445258:
                if (str.equals("lightning")) {
                    return Timeline_an1.JDp16();
                }
                break;
            case 731499027:
                if (str.equals("shape_cube")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case 749927047:
                if (str.equals("radial_blur")) {
                    return wG8XtF();
                }
                break;
            case 750393257:
                if (str.equals("radial_rays")) {
                    return EffectDef_AzTh91e.wDcZsq();
                }
                break;
            case 750549607:
                if (str.equals("radial_wipe")) {
                    PKZt48 pKZt483 = EffectShapeDefinitions.ADIKda;
                    if (pKZt483 != null) {
                        return pKZt483;
                    }
                    d5fsFvv1S d5fsfvv1s3 = new d5fsFvv1S("Filled.Timelapse", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d3 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(16.24f, 7.76f);
                    HFMOOd6dn2.ul9uLJUM(15.07f, 6.59f, 13.54f, 6.0f, 12.0f, 6.0f);
                    HFMOOd6dn2.LyrUgTu(6.0f);
                    HFMOOd6dn2.ADIKda(-4.24f, 4.24f);
                    HFMOOd6dn2.l844Z(2.34f, 2.34f, 6.14f, 2.34f, 8.49f, TimelineKeyframeEngine.ezDzCv6);
                    HFMOOd6dn2.l844Z(2.34f, -2.34f, 2.34f, -6.14f, -0.01f, -8.48f);
                    HFMOOd6dn2.ezDzCv6();
                    HFMOOd6dn2.AAWjF6fH(12.0f, 2.0f);
                    HFMOOd6dn2.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    HFMOOd6dn2.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
                    HFMOOd6dn2.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
                    HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
                    HFMOOd6dn2.ezDzCv6();
                    HFMOOd6dn2.AAWjF6fH(12.0f, 20.0f);
                    HFMOOd6dn2.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.58f, -8.0f, -8.0f);
                    HFMOOd6dn2.ETXmI(3.58f, -8.0f, 8.0f, -8.0f);
                    HFMOOd6dn2.ETXmI(8.0f, 3.58f, 8.0f, 8.0f);
                    HFMOOd6dn2.ETXmI(-3.58f, 8.0f, -8.0f, 8.0f);
                    HFMOOd6dn2.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s3, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU4 = d5fsfvv1s3.whjgU();
                    EffectShapeDefinitions.ADIKda = whjgU4;
                    return whjgU4;
                }
                break;
            case 752481072:
                if (str.equals("hexagon_tile_shift")) {
                    return Timeline_an1.IexGxNR();
                }
                break;
            case 823074992:
                if (str.equals("inner_blur")) {
                    return wG8XtF();
                }
                break;
            case 823223766:
                if (str.equals("inner_glow")) {
                    return EffectDef_AzTh91e.wDcZsq();
                }
                break;
            case 864064319:
                if (str.equals("point3d_control")) {
                    return EffectDef_GrA1D9F.pCMOplmOO();
                }
                break;
            case 868084581:
                if (str.equals("hexagonal_array")) {
                    return EffectDef_s4.vm8bbaTX();
                }
                break;
            case 883890221:
                if (str.equals("page_turn")) {
                    return EffectDef_ahYTF0COw.wDcZsq();
                }
                break;
            case 917810466:
                if (str.equals("reorient_sphere_360")) {
                    return EffectDef_t4.LyrUgTu();
                }
                break;
            case 949616986:
                if (str.equals("contour_lines")) {
                    return EffectDef_p54LN8d.UhKhm3qDn();
                }
                break;
            case 994658501:
                if (str.equals("four_color_gradient")) {
                    PKZt48 pKZt484 = MediaCodec_L8WylxF6.f6rOkeW;
                    if (pKZt484 != null) {
                        return pKZt484;
                    }
                    d5fsFvv1S d5fsfvv1s4 = new d5fsFvv1S("Filled.Texture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d4 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc HFMOOd6dn3 = lwH0w.HFMOOd6dn(19.51f, 3.08f, 3.08f, 19.51f);
                    HFMOOd6dn3.l844Z(0.09f, 0.34f, 0.27f, 0.65f, 0.51f, 0.9f);
                    HFMOOd6dn3.l844Z(0.25f, 0.24f, 0.56f, 0.42f, 0.9f, 0.51f);
                    HFMOOd6dn3.pCMOplmOO(20.93f, 4.49f);
                    HFMOOd6dn3.l844Z(-0.19f, -0.69f, -0.73f, -1.23f, -1.42f, -1.41f);
                    HFMOOd6dn3.ezDzCv6();
                    HFMOOd6dn3.AAWjF6fH(11.88f, 3.0f);
                    HFMOOd6dn3.pCMOplmOO(3.0f, 11.88f);
                    HFMOOd6dn3.LyrUgTu(2.83f);
                    HFMOOd6dn3.pCMOplmOO(14.71f, 3.0f);
                    HFMOOd6dn3.HFMOOd6dn(-2.83f);
                    HFMOOd6dn3.ezDzCv6();
                    HFMOOd6dn3.AAWjF6fH(5.0f, 3.0f);
                    HFMOOd6dn3.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
                    HFMOOd6dn3.LyrUgTu(2.0f);
                    HFMOOd6dn3.ADIKda(4.0f, -4.0f);
                    HFMOOd6dn3.pCMOplmOO(5.0f, 3.0f);
                    HFMOOd6dn3.ezDzCv6();
                    HFMOOd6dn3.AAWjF6fH(19.0f, 21.0f);
                    HFMOOd6dn3.l844Z(0.55f, TimelineKeyframeEngine.ezDzCv6, 1.05f, -0.22f, 1.41f, -0.59f);
                    HFMOOd6dn3.l844Z(0.37f, -0.36f, 0.59f, -0.86f, 0.59f, -1.41f);
                    HFMOOd6dn3.LyrUgTu(-2.0f);
                    HFMOOd6dn3.ADIKda(-4.0f, 4.0f);
                    HFMOOd6dn3.HFMOOd6dn(2.0f);
                    HFMOOd6dn3.ezDzCv6();
                    HFMOOd6dn3.AAWjF6fH(9.29f, 21.0f);
                    HFMOOd6dn3.HFMOOd6dn(2.83f);
                    HFMOOd6dn3.pCMOplmOO(21.0f, 12.12f);
                    cJndfciT.kYyJL6z(HFMOOd6dn3, 21.0f, 9.29f, 9.29f, 21.0f);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s4, HFMOOd6dn3.f6rOkeW, 0, t6lqm57d4, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU5 = d5fsfvv1s4.whjgU();
                    MediaCodec_L8WylxF6.f6rOkeW = whjgU5;
                    return whjgU5;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    return EffectDef_VVuLd.YjE2wtb2();
                }
                break;
            case 1075882065:
                if (str.equals("checkerboard")) {
                    return EffectDef_BglaSBzKQ.u7AVZt5();
                }
                break;
            case 1105732114:
                if (str.equals("vibrance")) {
                    return EffectDef_kg2B870dM.wZgCypW();
                }
                break;
            case 1142567062:
                if (str.equals("count_up_down")) {
                    return EffectDef_gFtJR2g0.VIhQS3();
                }
                break;
            case 1183480617:
                if (str.equals("inner_shadow")) {
                    return EffectDef_kpF3wsvz.DeqBrqJkz();
                }
                break;
            case 1217170455:
                if (str.equals("shape_torus")) {
                    PKZt48 pKZt485 = EffectDef_VVuLd.u7AVZt5;
                    if (pKZt485 != null) {
                        return pKZt485;
                    }
                    d5fsFvv1S d5fsfvv1s5 = new d5fsFvv1S("Filled.DonutLarge", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i5 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d5 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc ol8hshfc3 = new oL8HshFc();
                    ol8hshfc3.AAWjF6fH(11.0f, 5.08f);
                    ol8hshfc3.yzolvGg(2.0f);
                    ol8hshfc3.ul9uLJUM(6.0f, 2.5f, 2.0f, 6.81f, 2.0f, 12.0f);
                    ol8hshfc3.ETXmI(4.0f, 9.5f, 9.0f, 10.0f);
                    ol8hshfc3.LyrUgTu(-3.08f);
                    ol8hshfc3.l844Z(-3.0f, -0.48f, -6.0f, -3.4f, -6.0f, -6.92f);
                    ol8hshfc3.QVd7WzeM(8.0f, 5.56f, 11.0f, 5.08f);
                    ol8hshfc3.ezDzCv6();
                    ol8hshfc3.AAWjF6fH(18.97f, 11.0f);
                    ol8hshfc3.UgSSdblux(22.0f);
                    ol8hshfc3.l844Z(-0.47f, -5.0f, -4.0f, -8.53f, -9.0f, -9.0f);
                    ol8hshfc3.LyrUgTu(3.08f);
                    ol8hshfc3.ul9uLJUM(16.0f, 5.51f, 18.54f, 8.0f, 18.97f, 11.0f);
                    ol8hshfc3.ezDzCv6();
                    ol8hshfc3.AAWjF6fH(13.0f, 18.92f);
                    ol8hshfc3.yzolvGg(22.0f);
                    ol8hshfc3.l844Z(5.0f, -0.47f, 8.53f, -4.0f, 9.0f, -9.0f);
                    ol8hshfc3.HFMOOd6dn(-3.03f);
                    ol8hshfc3.ul9uLJUM(18.54f, 16.0f, 16.0f, 18.49f, 13.0f, 18.92f);
                    ol8hshfc3.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s5, ol8hshfc3.f6rOkeW, 0, t6lqm57d5, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU6 = d5fsfvv1s5.whjgU();
                    EffectDef_VVuLd.u7AVZt5 = whjgU6;
                    return whjgU6;
                }
                break;
            case 1222766824:
                if (str.equals("block_noise")) {
                    PKZt48 pKZt486 = PoseTrack_Ws70Ncn.ADIKda;
                    if (pKZt486 != null) {
                        return pKZt486;
                    }
                    d5fsFvv1S d5fsfvv1s6 = new d5fsFvv1S("Filled.ViewModule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i6 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d6 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc ol8hshfc4 = new oL8HshFc();
                    ol8hshfc4.AAWjF6fH(14.67f, 5.0f);
                    ol8hshfc4.LyrUgTu(6.5f);
                    ol8hshfc4.UgSSdblux(9.33f);
                    ol8hshfc4.yzolvGg(5.0f);
                    ol8hshfc4.UgSSdblux(14.67f);
                    ol8hshfc4.ezDzCv6();
                    ol8hshfc4.AAWjF6fH(15.67f, 11.5f);
                    ol8hshfc4.UgSSdblux(21.0f);
                    ol8hshfc4.yzolvGg(5.0f);
                    ol8hshfc4.HFMOOd6dn(-5.33f);
                    ol8hshfc4.yzolvGg(11.5f);
                    ol8hshfc4.ezDzCv6();
                    ol8hshfc4.AAWjF6fH(14.67f, 19.0f);
                    ol8hshfc4.LyrUgTu(-6.5f);
                    ol8hshfc4.UgSSdblux(9.33f);
                    ol8hshfc4.yzolvGg(19.0f);
                    ol8hshfc4.UgSSdblux(14.67f);
                    ol8hshfc4.ezDzCv6();
                    ol8hshfc4.AAWjF6fH(15.67f, 12.5f);
                    ol8hshfc4.yzolvGg(19.0f);
                    ol8hshfc4.UgSSdblux(21.0f);
                    ol8hshfc4.LyrUgTu(-6.5f);
                    ol8hshfc4.UgSSdblux(15.67f);
                    ol8hshfc4.ezDzCv6();
                    ol8hshfc4.AAWjF6fH(8.33f, 12.5f);
                    ol8hshfc4.UgSSdblux(3.0f);
                    ol8hshfc4.yzolvGg(19.0f);
                    ol8hshfc4.HFMOOd6dn(5.33f);
                    ol8hshfc4.yzolvGg(12.5f);
                    ol8hshfc4.ezDzCv6();
                    ol8hshfc4.AAWjF6fH(8.33f, 11.5f);
                    ol8hshfc4.yzolvGg(5.0f);
                    ol8hshfc4.UgSSdblux(3.0f);
                    ol8hshfc4.LyrUgTu(6.5f);
                    ol8hshfc4.UgSSdblux(8.33f);
                    ol8hshfc4.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s6, ol8hshfc4.f6rOkeW, 0, t6lqm57d6, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU7 = d5fsfvv1s6.whjgU();
                    PoseTrack_Ws70Ncn.ADIKda = whjgU7;
                    return whjgU7;
                }
                break;
            case 1225510198:
                if (str.equals("gradient_exposure")) {
                    return JDp16();
                }
                break;
            case 1245309242:
                if (str.equals("vignette")) {
                    return EffectShapeDefinitions.HFMOOd6dn();
                }
                break;
            case 1317489605:
                if (str.equals("diffusion")) {
                    return Timeline_xc1.K9OlLG();
                }
                break;
            case 1362764567:
                if (str.equals("pixel_motion_blur")) {
                    PKZt48 pKZt487 = EffectDef_P7QN3tBz.LjzdkTaiR;
                    if (pKZt487 != null) {
                        return pKZt487;
                    }
                    d5fsFvv1S d5fsfvv1s7 = new d5fsFvv1S("Filled.DirectionsRun", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i7 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d7 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc HFMOOd6dn4 = x81uH1X.HFMOOd6dn(13.49f, 5.48f);
                    HFMOOd6dn4.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
                    HFMOOd6dn4.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
                    HFMOOd6dn4.ETXmI(-2.0f, 0.9f, -2.0f, 2.0f);
                    HFMOOd6dn4.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
                    HFMOOd6dn4.ezDzCv6();
                    HFMOOd6dn4.AAWjF6fH(9.89f, 19.38f);
                    HFMOOd6dn4.ADIKda(1.0f, -4.4f);
                    HFMOOd6dn4.ADIKda(2.1f, 2.0f);
                    HFMOOd6dn4.LyrUgTu(6.0f);
                    HFMOOd6dn4.HFMOOd6dn(2.0f);
                    HFMOOd6dn4.LyrUgTu(-7.5f);
                    HFMOOd6dn4.ADIKda(-2.1f, -2.0f);
                    HFMOOd6dn4.ADIKda(0.6f, -3.0f);
                    HFMOOd6dn4.l844Z(1.3f, 1.5f, 3.3f, 2.5f, 5.5f, 2.5f);
                    HFMOOd6dn4.LyrUgTu(-2.0f);
                    HFMOOd6dn4.l844Z(-1.9f, TimelineKeyframeEngine.ezDzCv6, -3.5f, -1.0f, -4.3f, -2.4f);
                    HFMOOd6dn4.ADIKda(-1.0f, -1.6f);
                    HFMOOd6dn4.l844Z(-0.4f, -0.6f, -1.0f, -1.0f, -1.7f, -1.0f);
                    HFMOOd6dn4.l844Z(-0.3f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.1f, -0.8f, 0.1f);
                    HFMOOd6dn4.ADIKda(-5.2f, 2.2f);
                    HFMOOd6dn4.LyrUgTu(4.7f);
                    HFMOOd6dn4.HFMOOd6dn(2.0f);
                    HFMOOd6dn4.LyrUgTu(-3.4f);
                    HFMOOd6dn4.ADIKda(1.8f, -0.7f);
                    HFMOOd6dn4.ADIKda(-1.6f, 8.1f);
                    HFMOOd6dn4.ADIKda(-4.9f, -1.0f);
                    v9PYFr2V.LjzdkTaiR(HFMOOd6dn4, -0.4f, 2.0f, 7.0f, 1.4f);
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s7, HFMOOd6dn4.f6rOkeW, 0, t6lqm57d7, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU8 = d5fsfvv1s7.whjgU();
                    EffectDef_P7QN3tBz.LjzdkTaiR = whjgU8;
                    return whjgU8;
                }
                break;
            case 1421981165:
                if (str.equals("neg_bleach_bypass")) {
                    return Timeline_xc1.VqSO4Lt();
                }
                break;
            case 1436399524:
                if (str.equals("spot_exposure")) {
                    return EffectDef_AzTh91e.nccOKIk2y();
                }
                break;
            case 1652306259:
                if (str.equals("zoom_blur")) {
                    return EffectDef_sZJ9jWcP.wZgCypW();
                }
                break;
            case 1664215113:
                if (str.equals("zoom_streaks")) {
                    return EffectDef_sZJ9jWcP.wZgCypW();
                }
                break;
            case 1773821389:
                if (str.equals("channel_mixer")) {
                    return EffectDef_t4HKSl2w.pCMOplmOO();
                }
                break;
            case 1778309133:
                if (str.equals("channel_remap")) {
                    return EffectDef_kkE67MZZm.K9OlLG();
                }
                break;
            case 1821274031:
                if (str.equals("shape_hexagonal_prism")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case 1830235245:
                if (str.equals("hexagon_tile_rotate")) {
                    return EffectDef_ZbzY8.rj2oTU();
                }
                break;
            case 1834600661:
                if (str.equals("turbulent_displace")) {
                    PKZt48 pKZt488 = EffectDef_wUzRf.LjzdkTaiR;
                    if (pKZt488 != null) {
                        return pKZt488;
                    }
                    d5fsFvv1S d5fsfvv1s8 = new d5fsFvv1S("Filled.Air", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int Ads_i8 = eYdkT.f6rOkeW;
                    T6lqm57d t6lqm57d8 = new T6lqm57d(FLGa5.whjgU);
                    oL8HshFc HFMOOd6dn5 = x81uH1X.HFMOOd6dn(14.5f, 17.0f);
                    HFMOOd6dn5.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
                    HFMOOd6dn5.ETXmI(-3.0f, -1.35f, -3.0f, -3.0f);
                    HFMOOd6dn5.HFMOOd6dn(2.0f);
                    HFMOOd6dn5.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    HFMOOd6dn5.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
                    HFMOOd6dn5.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
                    HFMOOd6dn5.UgSSdblux(2.0f);
                    HFMOOd6dn5.LyrUgTu(-2.0f);
                    HFMOOd6dn5.HFMOOd6dn(9.5f);
                    HFMOOd6dn5.ul9uLJUM(13.15f, 14.0f, 14.5f, 15.35f, 14.5f, 17.0f);
                    HFMOOd6dn5.ezDzCv6();
                    HFMOOd6dn5.AAWjF6fH(19.0f, 6.5f);
                    HFMOOd6dn5.ul9uLJUM(19.0f, 4.57f, 17.43f, 3.0f, 15.5f, 3.0f);
                    HFMOOd6dn5.QVd7WzeM(12.0f, 4.57f, 12.0f, 6.5f);
                    HFMOOd6dn5.HFMOOd6dn(2.0f);
                    HFMOOd6dn5.ul9uLJUM(14.0f, 5.67f, 14.67f, 5.0f, 15.5f, 5.0f);
                    HFMOOd6dn5.QVd7WzeM(17.0f, 5.67f, 17.0f, 6.5f);
                    HFMOOd6dn5.QVd7WzeM(16.33f, 8.0f, 15.5f, 8.0f);
                    HFMOOd6dn5.UgSSdblux(2.0f);
                    HFMOOd6dn5.LyrUgTu(2.0f);
                    HFMOOd6dn5.HFMOOd6dn(13.5f);
                    HFMOOd6dn5.ul9uLJUM(17.43f, 10.0f, 19.0f, 8.43f, 19.0f, 6.5f);
                    HFMOOd6dn5.ezDzCv6();
                    HFMOOd6dn5.AAWjF6fH(18.5f, 11.0f);
                    HFMOOd6dn5.UgSSdblux(2.0f);
                    HFMOOd6dn5.LyrUgTu(2.0f);
                    HFMOOd6dn5.HFMOOd6dn(16.5f);
                    HFMOOd6dn5.l844Z(0.83f, TimelineKeyframeEngine.ezDzCv6, 1.5f, 0.67f, 1.5f, 1.5f);
                    HFMOOd6dn5.QVd7WzeM(19.33f, 16.0f, 18.5f, 16.0f);
                    HFMOOd6dn5.LyrUgTu(2.0f);
                    HFMOOd6dn5.l844Z(1.93f, TimelineKeyframeEngine.ezDzCv6, 3.5f, -1.57f, 3.5f, -3.5f);
                    HFMOOd6dn5.QVd7WzeM(20.43f, 11.0f, 18.5f, 11.0f);
                    HFMOOd6dn5.ezDzCv6();
                    d5fsFvv1S.f6rOkeW(d5fsfvv1s8, HFMOOd6dn5.f6rOkeW, 0, t6lqm57d8, 1.0f, null, 1.0f, 0, 2, 1.0f);
                    PKZt48 whjgU9 = d5fsfvv1s8.whjgU();
                    EffectDef_wUzRf.LjzdkTaiR = whjgU9;
                    return whjgU9;
                }
                break;
            case 1913935003:
                if (str.equals("stretch_axis")) {
                    return EffectDef_VVuLd.YjE2wtb2();
                }
                break;
            case 1943345587:
                if (str.equals("haze_flare")) {
                    return EffectDef_AzTh91e.wDcZsq();
                }
                break;
            case 2054228499:
                if (str.equals("sharpen")) {
                    return EffectDef_AzTh91e.nccOKIk2y();
                }
                break;
            case 2109191393:
                if (str.equals("checkbox_control")) {
                    return Timeline_lEaEuxc.wG8XtF();
                }
                break;
            case 2109747673:
                if (str.equals("shape_hollow_box")) {
                    return EffectDef_SzY3wFc.v1apS();
                }
                break;
            case 2123964035:
                if (str.equals("light_sweep")) {
                    return EffectDef_lpDEzQ097.efpUr();
                }
                break;
        }
        return EffectDef_SzY3wFc.O6GpiiET();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List O6GpiiET(List list, PvWW9H pvWW9H, PoseTrack_gUo9vfan guo9vfan, Rm7UYhg rm7UYhg, float f, float f2, float f3) {
        H2ruV IexGxNR;
        char c;
        long j;
        float[] fArr;
        Float valueOf;
        Float valueOf2;
        l1XHl5bQ l1xhl5bq;
        H2ruV IexGxNR2;
        list.getClass();
        guo9vfan.getClass();
        rm7UYhg.getClass();
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        if (f2 <= TimelineKeyframeEngine.ezDzCv6 || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            return iSrlW8ZYG.ADIKda;
        }
        float[] kYyJL6z = EffectDef_b22.kYyJL6z(guo9vfan, rm7UYhg, f, f2, f3);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WTz79Z wTz79Z = (WTz79Z) it.next();
            H2ruV h2ruV = (H2ruV) pvWW9H.f6rOkeW.get(wTz79Z.f6rOkeW);
            if (h2ruV != null && (IexGxNR = EffectDef_b22.IexGxNR(kYyJL6z, h2ruV, f2, f3)) != null) {
                float f5 = wTz79Z.ul9uLJUM;
                H2ruV IexGxNR3 = EffectDef_b22.IexGxNR(kYyJL6z, h2ruV, f2, f3);
                if (IexGxNR3 == null) {
                    fArr = kYyJL6z;
                    c = ' ';
                    j = 4294967295L;
                    valueOf2 = null;
                } else {
                    float f6 = IexGxNR3.whjgU;
                    float UI_f7 = IexGxNR3.f6rOkeW;
                    c = ' ';
                    j = 4294967295L;
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new H2ruV(f5, f4, f4), new H2ruV(f4, f5, f4), new H2ruV(f4, f4, f5));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = w1oFEcp8.iterator();
                    while (it2.hasNext()) {
                        H2ruV IexGxNR4 = EffectDef_b22.IexGxNR(kYyJL6z, h2ruV.ul9uLJUM((H2ruV) it2.next()), f2, f3);
                        if (IexGxNR4 != null) {
                            arrayList2.add(IexGxNR4);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    if (it3.hasNext()) {
                        H2ruV h2ruV2 = (H2ruV) it3.next();
                        fArr = kYyJL6z;
                        float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn((Float.floatToRawIntBits(h2ruV2.whjgU) & 4294967295L) | (Float.floatToRawIntBits(h2ruV2.f6rOkeW) << 32), (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(UI_f7) << 32)));
                        while (it3.hasNext()) {
                            H2ruV h2ruV3 = (H2ruV) it3.next();
                            l844Z2 = Math.max(l844Z2, GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn((Float.floatToRawIntBits(h2ruV3.f6rOkeW) << 32) | (Float.floatToRawIntBits(h2ruV3.whjgU) & 4294967295L), (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(UI_f7) << 32))));
                            UI_f7 = UI_f7;
                        }
                        valueOf = Float.valueOf(l844Z2);
                    } else {
                        fArr = kYyJL6z;
                        valueOf = null;
                    }
                    valueOf2 = Float.valueOf(valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6);
                }
                if (valueOf2 != null) {
                    float floatValue = valueOf2.floatValue();
                    H2ruV h2ruV4 = (H2ruV) pvWW9H.whjgU.get(wTz79Z.f6rOkeW);
                    kYyJL6z = fArr;
                    l1xhl5bq = new l1XHl5bQ(floatValue, IexGxNR.ezDzCv6, (Float.floatToRawIntBits(IexGxNR.f6rOkeW) << c) | (Float.floatToRawIntBits(IexGxNR.whjgU) & j), (h2ruV4 == null || (IexGxNR2 = EffectDef_b22.IexGxNR(kYyJL6z, h2ruV4, f2, f3)) == null) ? null : new GXIrryl0((Float.floatToRawIntBits(IexGxNR2.f6rOkeW) << c) | (Float.floatToRawIntBits(IexGxNR2.whjgU) & j)), wTz79Z.f6rOkeW);
                    if (l1xhl5bq == null) {
                        arrayList.add(l1xhl5bq);
                    }
                    f4 = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    kYyJL6z = fArr;
                }
            }
            l1xhl5bq = null;
            if (l1xhl5bq == null) {
            }
            f4 = TimelineKeyframeEngine.ezDzCv6;
        }
        return arrayList;
    }

    public static final PvWW9H OR3ZV9Ue(Model3D_eCfmV ecfmv, Float f, Map map, boolean Ads_z, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.rinpGNjq6(1377224562);
        List<WTz79Z> list = ecfmv.ul9uLJUM.efpUr;
        H2ruV h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            WTz79Z wTz79Z = (WTz79Z) obj;
            if (!wTz79Z.ezDzCv6.equals(h2ruV) || wTz79Z.l844Z != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((WTz79Z) obj2).whjgU);
        }
        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2));
        Object obj3 = Ac1xaIjt9.f6rOkeW;
        Object ICM9sxe = (!Ads_z || ChGta.isEmpty()) ? null : ecfmv.ICM9sxe();
        Object[] objArr = {ICM9sxe, f, ChGta, obj3};
        boolean ADIKda2 = a9wpCYS.ADIKda(ICM9sxe) | a9wpCYS.ADIKda(obj3) | ((((i & Token.DOT) ^ 48) > 32 && a9wpCYS.HFMOOd6dn(f)) || (i & 48) == 32) | a9wpCYS.ADIKda(ChGta);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
            Object qenqfz4 = new PoseTrack_qenqFZ4(ICM9sxe, obj3, f, ChGta, null, 4);
            a9wpCYS.IlzY9q(qenqfz4);
            NypfFTf = qenqfz4;
        }
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        bcOBOeMNL DeqBrqJkz = EffectDef_lpDEzQ097.DeqBrqJkz(lQieKsISC, objArr, (HZG6iE9) NypfFTf, a9wpCYS);
        if (!Ads_z) {
            PvWW9H pvWW9H = new PvWW9H(lQieKsISC, lQieKsISC);
            a9wpCYS.VqSO4Lt(false);
            return pvWW9H;
        }
        ArrayList arrayList3 = new ArrayList();
        for (WTz79Z wTz79Z2 : list) {
            Map map2 = (Map) DeqBrqJkz.getValue();
            String str = wTz79Z2.whjgU;
            H2ruV h2ruV2 = wTz79Z2.ezDzCv6;
            tCN3uD tcn3ud = (tCN3uD) map2.get(str);
            if (tcn3ud == null || (h2ruV2.equals(h2ruV) && wTz79Z2.l844Z == null)) {
                tcn3ud = null;
            }
            H2ruV h2ruV3 = (H2ruV) map.get(wTz79Z2.whjgU);
            if (tcn3ud != null) {
                h2ruV3 = tcn3ud.f6rOkeW.ul9uLJUM(tcn3ud.whjgU.l844Z(h2ruV2.f6rOkeW)).ul9uLJUM(tcn3ud.ezDzCv6.l844Z(h2ruV2.whjgU)).ul9uLJUM(tcn3ud.ul9uLJUM.l844Z(h2ruV2.ezDzCv6));
            }
            DataModel_yluye yluyeVar = h2ruV3 != null ? new DataModel_yluye(wTz79Z2.f6rOkeW, h2ruV3) : null;
            if (yluyeVar != null) {
                arrayList3.add(yluyeVar);
            }
        }
        Map M2b6zB = P70L5.M2b6zB(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (WTz79Z wTz79Z3 : list) {
            tCN3uD tcn3ud2 = (tCN3uD) ((Map) DeqBrqJkz.getValue()).get(wTz79Z3.whjgU);
            H2ruV h2ruV4 = wTz79Z3.l844Z;
            H2ruV ul9uLJUM2 = (h2ruV4 == null || tcn3ud2 == null) ? null : tcn3ud2.f6rOkeW.ul9uLJUM(tcn3ud2.whjgU.l844Z(h2ruV4.f6rOkeW)).ul9uLJUM(tcn3ud2.ezDzCv6.l844Z(h2ruV4.whjgU)).ul9uLJUM(tcn3ud2.ul9uLJUM.l844Z(h2ruV4.ezDzCv6));
            DataModel_yluye yluyeVar2 = ul9uLJUM2 != null ? new DataModel_yluye(wTz79Z3.f6rOkeW, ul9uLJUM2) : null;
            if (yluyeVar2 != null) {
                arrayList4.add(yluyeVar2);
            }
        }
        PvWW9H pvWW9H2 = new PvWW9H(M2b6zB, P70L5.M2b6zB(arrayList4));
        a9wpCYS.VqSO4Lt(false);
        return pvWW9H2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void QVd7WzeM(List list, Xke4AdRM xke4AdRM, nAQQfTi9 naqqfti9) {
        float f;
        int i;
        int i2;
        int i3;
        DataModel_yluye yluyeVar;
        float UhKhm3qDn;
        float UhKhm3qDn2;
        smR4Hn smr4hn;
        int i4;
        float f2;
        float f3;
        float f4;
        boolean Ads_z;
        float ICM9sxe;
        float f5;
        int i5;
        Iterator it;
        float f6;
        float atan2;
        float UI_f7;
        float f8;
        GLRender_NOXDWhz ADIKda2;
        int size = list.size();
        if (size == 0) {
            return;
        }
        Map map = xke4AdRM.whjgU;
        float rGxYDgGQl = rGxYDgGQl(UhKhm3qDn(map, "amount", 1.0f));
        boolean z2 = false;
        if (rGxYDgGQl <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "pathShape", TimelineKeyframeEngine.ezDzCv6));
        int i6 = 1;
        if (JYycKj == 8) {
            String str = (String) xke4AdRM.ul9uLJUM.get("pathLayer");
            if (str == null || (ADIKda2 = naqqfti9.ADIKda(str)) == null) {
                return;
            }
            float[] fArr = (float[]) ADIKda2.AAWjF6fH;
            smr4hn = new smR4Hn(ADIKda2);
            int length = fArr.length / 2;
            float Ads_f9 = 0.0f;
            float f10 = 0.0f;
            int i7 = 0;
            for (int Ads_i8 = 0; Ads_i8 < length; Ads_i8++) {
                int UI_i9 = Ads_i8 * 2;
                awtYwvbE AAWjF6fH2 = naqqfti9.AAWjF6fH(fArr[UI_i9], fArr[UI_i9 + 1]);
                if (AAWjF6fH2 != null) {
                    Ads_f9 += AAWjF6fH2.f6rOkeW;
                    f10 += AAWjF6fH2.whjgU;
                    i7++;
                }
            }
            f = 0.017453292f;
            i = 0;
            if (i7 == 0) {
                return;
            }
            float f11 = i7;
            UhKhm3qDn = Ads_f9 / f11;
            UhKhm3qDn2 = f10 / f11;
            i2 = 2;
            i3 = 1;
            i4 = 0;
        } else {
            f = 0.017453292f;
            i = 0;
            float max = Math.max(UhKhm3qDn(map, "sizeX", 600.0f), TimelineKeyframeEngine.ezDzCv6);
            float max2 = Math.max(UhKhm3qDn(map, "sizeY", 400.0f), TimelineKeyframeEngine.ezDzCv6);
            int i10 = 5;
            switch (JYycKj) {
                case 1:
                    i2 = 2;
                    i3 = 1;
                    yluyeVar = new DataModel_yluye(vm8bbaTX(new CjvSq788t(max, max2, i10)), Boolean.TRUE);
                    break;
                case 2:
                    i2 = 2;
                    i3 = 1;
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(UhKhm3qDn(map, "turns", 3.0f), 0.05f, 100.0f);
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (256.0f * j8bBm6Bc), 64, 8192);
                    float f12 = max > TimelineKeyframeEngine.ezDzCv6 ? max2 / max : 1.0f;
                    float[] fArr2 = new float[(Nz1TwXGk + 1) * 2];
                    if (Nz1TwXGk >= 0) {
                        int i11 = 0;
                        while (true) {
                            float f13 = i11 / Nz1TwXGk;
                            int i12 = i11 * 2;
                            float f14 = (max / 2.0f) * f13;
                            double d = 6.2831855f * j8bBm6Bc * f13;
                            fArr2[i12] = ((float) Math.cos(d)) * f14;
                            fArr2[i12 + 1] = f14 * ((float) Math.sin(d)) * f12;
                            if (i11 != Nz1TwXGk) {
                                i11++;
                            }
                        }
                    }
                    yluyeVar = new DataModel_yluye(fArr2, Boolean.FALSE);
                    break;
                case 3:
                    i2 = 2;
                    i3 = 1;
                    float UhKhm3qDn3 = UhKhm3qDn(map, "waveAmplitude", 80.0f);
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) (((max * 64.0f) / Math.max(UhKhm3qDn(map, "waveLength", 300.0f), 1.0f)) + 64.0f), 64, 8192);
                    float[] fArr3 = new float[(Nz1TwXGk2 + 1) * 2];
                    if (Nz1TwXGk2 >= 0) {
                        int i13 = 0;
                        while (true) {
                            int i14 = i13 * 2;
                            fArr3[i14] = ((i13 * max) / Nz1TwXGk2) + ((-max) / 2.0f);
                            fArr3[i14 + 1] = ((float) Math.sin((r13 * 6.2831855f) / r7)) * UhKhm3qDn3;
                            if (i13 != Nz1TwXGk2) {
                                i13++;
                            }
                        }
                    }
                    yluyeVar = new DataModel_yluye(fArr3, Boolean.FALSE);
                    break;
                case 4:
                    i2 = 2;
                    i3 = 1;
                    yluyeVar = new DataModel_yluye(vm8bbaTX(new CjvSq788t(max, max2, 6)), Boolean.TRUE);
                    break;
                case 5:
                    i2 = 2;
                    i3 = 1;
                    int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "sides", 5.0f)), 3, 64);
                    float[] fArr4 = new float[Nz1TwXGk3 * 2];
                    int i15 = 0;
                    while (i15 < Nz1TwXGk3) {
                        int i16 = i15 * 2;
                        double d2 = ((i15 * 6.2831855f) / Nz1TwXGk3) - 1.5707964f;
                        fArr4[i16] = (max / 2.0f) * ((float) Math.cos(d2));
                        fArr4[i16 + 1] = (max2 / 2.0f) * ((float) Math.sin(d2));
                        i15++;
                        z2 = z2;
                        Nz1TwXGk3 = Nz1TwXGk3;
                    }
                    yluyeVar = new DataModel_yluye(fArr4, Boolean.TRUE);
                    break;
                case 6:
                    float[] vm8bbaTX = vm8bbaTX(new kyv9TVr(i10));
                    float f15 = -3.4028235E38f;
                    i2 = 2;
                    float f16 = Float.MAX_VALUE;
                    float f17 = Float.MAX_VALUE;
                    int i17 = 0;
                    float f18 = -3.4028235E38f;
                    while (i17 < 720) {
                        int i18 = i17 * 2;
                        f16 = Math.min(f16, vm8bbaTX[i18]);
                        f15 = Math.max(f15, vm8bbaTX[i18]);
                        int i19 = i18 + 1;
                        f17 = Math.min(f17, vm8bbaTX[i19]);
                        f18 = Math.max(f18, vm8bbaTX[i19]);
                        i17++;
                        i6 = i6;
                    }
                    i3 = i6;
                    float max3 = max / Math.max(f15 - f16, 1.0E-6f);
                    float max4 = max2 / Math.max(f18 - f17, 1.0E-6f);
                    for (int i20 = 0; i20 < 720; i20++) {
                        int DataModel_i21 = i20 * 2;
                        vm8bbaTX[DataModel_i21] = (vm8bbaTX[DataModel_i21] - ((f16 + f15) / 2.0f)) * max3;
                        int i22 = DataModel_i21 + 1;
                        vm8bbaTX[i22] = (vm8bbaTX[i22] - ((f17 + f18) / 2.0f)) * max4;
                    }
                    yluyeVar = new DataModel_yluye(vm8bbaTX, Boolean.TRUE);
                    break;
                case 7:
                    yluyeVar = new DataModel_yluye(new float[]{(-max) / 2.0f, TimelineKeyframeEngine.ezDzCv6, max / 2.0f, TimelineKeyframeEngine.ezDzCv6}, Boolean.FALSE);
                    i2 = 2;
                    i3 = 1;
                    break;
                default:
                    yluyeVar = new DataModel_yluye(vm8bbaTX(new HlQXtZ6tK(max, 19)), Boolean.TRUE);
                    i2 = 2;
                    i3 = 1;
                    break;
            }
            float[] fArr5 = (float[]) yluyeVar.ADIKda;
            boolean booleanValue = ((Boolean) yluyeVar.AAWjF6fH).booleanValue();
            UhKhm3qDn = UhKhm3qDn(map, "centerX", TimelineKeyframeEngine.ezDzCv6) + naqqfti9.whjgU();
            UhKhm3qDn2 = UhKhm3qDn(map, "centerY", TimelineKeyframeEngine.ezDzCv6) + naqqfti9.UgSSdblux();
            double UhKhm3qDn4 = UhKhm3qDn(map, "pathRotation", TimelineKeyframeEngine.ezDzCv6) * 0.017453292f;
            float cos = (float) Math.cos(UhKhm3qDn4);
            float sin = (float) Math.sin(UhKhm3qDn4);
            float[] fArr6 = new float[fArr5.length];
            int length2 = fArr5.length / 2;
            for (int i23 = 0; i23 < length2; i23++) {
                int i24 = i23 * 2;
                float f19 = fArr5[i24];
                int i25 = i24 + 1;
                float f20 = fArr5[i25];
                fArr6[i24] = ((cos * f19) + UhKhm3qDn) - (sin * f20);
                fArr6[i25] = (f20 * cos) + (f19 * sin) + UhKhm3qDn2;
            }
            smr4hn = new smR4Hn(new GLRender_NOXDWhz(fArr6, booleanValue));
            i4 = i3;
        }
        float UhKhm3qDn5 = UhKhm3qDn(map, "start", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn6 = UhKhm3qDn(map, "end", 1.0f);
        float UhKhm3qDn7 = UhKhm3qDn(map, "offset", TimelineKeyframeEngine.ezDzCv6);
        boolean z3 = smr4hn.f6rOkeW;
        int i26 = (!z3 || Math.abs(UhKhm3qDn6 - UhKhm3qDn5) < 1.0f) ? i : i3;
        int i27 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "spacing", TimelineKeyframeEngine.ezDzCv6)) == i3 ? 1 : i;
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "orient", TimelineKeyframeEngine.ezDzCv6));
        float f21 = 1.0f;
        float UhKhm3qDn8 = UhKhm3qDn(map, "rotationOffset", TimelineKeyframeEngine.ezDzCv6);
        Iterator it2 = list.iterator();
        int i28 = i;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i29 = i28 + 1;
            Float f22 = null;
            if (i28 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            int i30 = i4;
            r5si7mVN r5si7mvn = (r5si7mVN) next;
            if (i26 != 0) {
                f2 = UhKhm3qDn8;
                f3 = i28 / size;
            } else {
                f2 = UhKhm3qDn8;
                f3 = size > 1 ? i28 / (size - f21) : TimelineKeyframeEngine.ezDzCv6;
            }
            if (i27 != 0) {
                f3 = IexGxNR(f3);
            }
            float f23 = f3 + UhKhm3qDn7;
            if (i26 != 0) {
                f4 = UhKhm3qDn7;
                Ads_z = z3;
                f23 -= (float) Math.floor(f23);
            } else {
                f4 = UhKhm3qDn7;
                Ads_z = z3;
                if (f23 < TimelineKeyframeEngine.ezDzCv6 || f23 > f21) {
                    f23 -= (float) Math.floor(f23);
                }
                if (f4 != TimelineKeyframeEngine.ezDzCv6) {
                    ICM9sxe = ICM9sxe(rGxYDgGQl((f21 - f23) / 0.04f)) * ICM9sxe(rGxYDgGQl(f23 / 0.04f));
                    float whjgU2 = v9PYFr2V.whjgU(UhKhm3qDn6, UhKhm3qDn5, f23, UhKhm3qDn5);
                    int i31 = i26;
                    float[] f6rOkeW2 = smr4hn.f6rOkeW(!Ads_z ? whjgU2 - ((float) Math.floor(whjgU2)) : rGxYDgGQl(whjgU2));
                    if (i30 == 0) {
                        f5 = f6rOkeW2[i];
                        UI_f7 = f6rOkeW2[1];
                        atan2 = f6rOkeW2[i2] / f;
                        i5 = size;
                        it = it2;
                        f6 = UhKhm3qDn5;
                    } else {
                        awtYwvbE AAWjF6fH3 = naqqfti9.AAWjF6fH(f6rOkeW2[i], f6rOkeW2[1]);
                        if (AAWjF6fH3 == null) {
                            r5si7mvn.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
                            i5 = size;
                            it = it2;
                            f6 = UhKhm3qDn5;
                            f8 = f21;
                            i26 = i31;
                            f21 = f8;
                            UhKhm3qDn8 = f2;
                            i28 = i29;
                            i4 = i30;
                            UhKhm3qDn7 = f4;
                            z3 = Ads_z;
                            size = i5;
                            UhKhm3qDn5 = f6;
                            it2 = it;
                            i2 = 2;
                        } else {
                            float f24 = AAWjF6fH3.whjgU;
                            f5 = AAWjF6fH3.f6rOkeW;
                            i5 = size;
                            it = it2;
                            f6 = UhKhm3qDn5;
                            atan2 = naqqfti9.AAWjF6fH((((float) Math.cos(f6rOkeW2[i2])) * 4.0f) + f6rOkeW2[i], (((float) Math.sin(f6rOkeW2[i2])) * 4.0f) + f6rOkeW2[1]) != null ? ((float) Math.atan2(r2.whjgU - f24, r2.f6rOkeW - f5)) / f : TimelineKeyframeEngine.ezDzCv6;
                            UI_f7 = f24;
                        }
                    }
                    r5si7mvn.AAWjF6fH = ((f5 - r5si7mvn.whjgU()) * rGxYDgGQl) + r5si7mvn.AAWjF6fH;
                    r5si7mvn.QVd7WzeM = ((UI_f7 - r5si7mvn.ezDzCv6()) * rGxYDgGQl) + r5si7mvn.QVd7WzeM;
                    if (JYycKj2 != 0) {
                        f22 = Float.valueOf(atan2 + f2);
                    } else if (JYycKj2 == 1) {
                        f22 = Float.valueOf(f2);
                    } else if (JYycKj2 != i2) {
                        r5si7mvn.ETXmI = (f2 * rGxYDgGQl) + r5si7mvn.ETXmI;
                    } else {
                        f22 = Float.valueOf((((float) Math.atan2(UhKhm3qDn - f5, UI_f7 - UhKhm3qDn2)) / f) + f2);
                    }
                    if (f22 != null) {
                        float f25 = r5si7mvn.ETXmI;
                        float floatValue = (f22.floatValue() - ((((float) Math.atan2(r5si7mvn.ezDzCv6, r5si7mvn.whjgU)) / f) + r5si7mvn.ETXmI)) % 360.0f;
                        if (floatValue > 180.0f) {
                            floatValue -= 360.0f;
                        }
                        if (floatValue <= -180.0f) {
                            floatValue += 360.0f;
                        }
                        r5si7mvn.ETXmI = (floatValue * rGxYDgGQl) + f25;
                    }
                    if (ICM9sxe < f21) {
                        f8 = f21;
                        r5si7mvn.LyrUgTu = DeqBrqJkz(f8, ICM9sxe, rGxYDgGQl) * r5si7mvn.LyrUgTu;
                        i26 = i31;
                        f21 = f8;
                        UhKhm3qDn8 = f2;
                        i28 = i29;
                        i4 = i30;
                        UhKhm3qDn7 = f4;
                        z3 = Ads_z;
                        size = i5;
                        UhKhm3qDn5 = f6;
                        it2 = it;
                        i2 = 2;
                    }
                    f8 = f21;
                    i26 = i31;
                    f21 = f8;
                    UhKhm3qDn8 = f2;
                    i28 = i29;
                    i4 = i30;
                    UhKhm3qDn7 = f4;
                    z3 = Ads_z;
                    size = i5;
                    UhKhm3qDn5 = f6;
                    it2 = it;
                    i2 = 2;
                }
            }
            ICM9sxe = f21;
            float whjgU22 = v9PYFr2V.whjgU(UhKhm3qDn6, UhKhm3qDn5, f23, UhKhm3qDn5);
            int i312 = i26;
            float[] f6rOkeW22 = smr4hn.f6rOkeW(!Ads_z ? whjgU22 - ((float) Math.floor(whjgU22)) : rGxYDgGQl(whjgU22));
            if (i30 == 0) {
            }
            r5si7mvn.AAWjF6fH = ((f5 - r5si7mvn.whjgU()) * rGxYDgGQl) + r5si7mvn.AAWjF6fH;
            r5si7mvn.QVd7WzeM = ((UI_f7 - r5si7mvn.ezDzCv6()) * rGxYDgGQl) + r5si7mvn.QVd7WzeM;
            if (JYycKj2 != 0) {
            }
            if (f22 != null) {
            }
            if (ICM9sxe < f21) {
            }
            f8 = f21;
            i26 = i312;
            f21 = f8;
            UhKhm3qDn8 = f2;
            i28 = i29;
            i4 = i30;
            UhKhm3qDn7 = f4;
            z3 = Ads_z;
            size = i5;
            UhKhm3qDn5 = f6;
            it2 = it;
            i2 = 2;
        }
    }

    public static final I3SCFW QsFrG(wrznDVW wrzndvw, DiUbf diUbf, xIoW1C xiow1c) {
        Object obj;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        diUbf.getClass();
        String str = diUbf.whjgU;
        if (str != null) {
            Iterator it = wrzndvw.wZgCypW.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj).f6rOkeW, str)) {
                    break;
                }
            }
            l7wYZH l7wyzh = (l7wYZH) obj;
            if (l7wyzh != null && !l7wyzh.ul9uLJUM()) {
                k2Ltq f6rOkeW2 = xiow1c == null ? wrzndvw.f6rOkeW() : bR5hKZl9 instanceof uPkbNEF ? new k2Ltq(xiow1c.f6rOkeW, xiow1c.whjgU) : wrzndvw.f6rOkeW();
                List list = l7wyzh.ezDzCv6;
                float whjgU2 = f6rOkeW2.whjgU();
                float f = whjgU2 < 1.0f ? 1.0f : whjgU2;
                float f6rOkeW3 = f6rOkeW2.f6rOkeW();
                return new I3SCFW(list, f, f6rOkeW3 < 1.0f ? 1.0f : f6rOkeW3, 0L, 0L, l7wyzh.ul9uLJUM, (Map) null, (p6aM5) null, false, 984);
            }
        } else if (bR5hKZl9 instanceof I3SCFW) {
            return (I3SCFW) bR5hKZl9;
        }
        return null;
    }

    public static final View RJNeFuOXC(sBrs9isV1 sbrs9isv1) {
        if (!((WPeoRG) sbrs9isv1).ADIKda.v1apS) {
            C7CkTP.whjgU("Cannot get View because the Modifier node Net_is not currently attached.");
        }
        return (View) IB3qeDb.f6rOkeW(EffectDef_ts0.tGbU5au(sbrs9isv1));
    }

    public static final void UgSSdblux(final wrznDVW wrzndvw, final String str, final m9fuUr m9fuur, final xIoW1C xiow1c, final float f, final long j, final xxxBs8 xxxbs8, final BpwpezWGZ bpwpezWGZ, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        m9fuUr m9fuur2;
        xIoW1C xiow1c2;
        xxxBs8 xxxbs82;
        d1j8kzvbl v1apS;
        HZG6iE9 hZG6iE9;
        int i2;
        m9fuur.getClass();
        a9wpCYS.tGbU5au(-427186992);
        int i3 = (i & 6) == 0 ? (a9wpCYS.ADIKda(wrzndvw) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            m9fuur2 = m9fuur;
            i3 |= a9wpCYS.HFMOOd6dn(m9fuur2) ? 256 : Token.CATCH;
        } else {
            m9fuur2 = m9fuur;
        }
        if ((i & 3072) == 0) {
            xiow1c2 = xiow1c;
            i3 |= a9wpCYS.HFMOOd6dn(xiow1c2) ? 2048 : 1024;
        } else {
            xiow1c2 = xiow1c;
        }
        if ((i & 24576) == 0) {
            i3 |= a9wpCYS.ul9uLJUM(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((i & 1572864) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= a9wpCYS.ADIKda(bpwpezWGZ) ? 8388608 : 4194304;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) != 4793490)) {
            List list = wrzndvw.wZgCypW;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                l7wYZH l7wyzh = (l7wYZH) obj;
                if (!EffectDef_kpF3wsvz.efpUr(l7wyzh.f6rOkeW, str) && !l7wyzh.ezDzCv6.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i4 = 0;
                    final m9fuUr m9fuur3 = m9fuur2;
                    final xIoW1C xiow1c3 = xiow1c2;
                    hZG6iE9 = new HZG6iE9() { // from class: aPLvwemBP
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int i5 = i4;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int i6 = i;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                                    Timeline_lw0.UgSSdblux(wrzndvw, str, m9fuur3, xiow1c3, f, j, xxxbs8, bpwpezWGZ, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                                    Timeline_lw0.UgSSdblux(wrzndvw, str, m9fuur3, xiow1c3, f, j, xxxbs8, bpwpezWGZ, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    v1apS.ul9uLJUM = hZG6iE9;
                }
                return;
            }
            xxxbs82 = xxxbs8;
            boolean ADIKda2 = a9wpCYS.ADIKda(wrzndvw) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072) | a9wpCYS.ADIKda(bpwpezWGZ) | a9wpCYS.ADIKda(arrayList);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                i2 = i3;
                Object ybbtnd0z8 = new Graphics_ybbTND0Z8(wrzndvw, xiow1c, m9fuur, f, j, arrayList, bpwpezWGZ);
                a9wpCYS.IlzY9q(ybbtnd0z8);
                NypfFTf = ybbtnd0z8;
            } else {
                i2 = i3;
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf, a9wpCYS, (i2 >> 18) & 14);
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            final int i5 = 1;
            final xxxBs8 xxxbs83 = xxxbs82;
            hZG6iE9 = new HZG6iE9() { // from class: aPLvwemBP
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    int UI_i52 = i5;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    int i6 = i;
                    switch (UI_i52) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                            Timeline_lw0.UgSSdblux(wrzndvw, str, m9fuur, xiow1c, f, j, xxxbs83, bpwpezWGZ, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i6 | 1);
                            Timeline_lw0.UgSSdblux(wrzndvw, str, m9fuur, xiow1c, f, j, xxxbs83, bpwpezWGZ, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
            v1apS.ul9uLJUM = hZG6iE9;
        }
    }

    public static float UhKhm3qDn(Map map, String str, float f) {
        Float f2 = (Float) map.get(str);
        if (f2 != null) {
            if (Math.abs(f2.floatValue()) > Float.MAX_VALUE) {
                f2 = null;
            }
            if (f2 != null) {
                return f2.floatValue();
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0d81  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0e55  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0e87  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0ce7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b75  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0bc3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0a0b A[LOOP:1: B:20:0x0a05->B:22:0x0a0b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0c22  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0c40  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0c60  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0d27  */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r44v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dg554EJZ VqSO4Lt(YyhVdtUrz yyhVdtUrz, nAQQfTi9 naqqfti9, int i) {
        ?? r44;
        Object obj;
        Integer num;
        Map map;
        Map map2;
        DataModel_TXEfk3 tXEfk3;
        float f;
        float f2;
        String str;
        String str2;
        List list;
        float f3;
        int i2;
        DataModel_yluye yluyeVar;
        float f4;
        float f5;
        DataModel_TXEfk3 tXEfk32;
        float f6;
        DataModel_TXEfk3 tXEfk33;
        float UI_f7;
        DataModel_yluye yluyeVar2;
        float f8;
        smR4Hn smr4hn;
        r5si7mVN r5si7mvn;
        float Ads_f9;
        String str3;
        float f10;
        float f11;
        GLRender_NOXDWhz ADIKda2;
        float f12;
        float[] fArr;
        int i3;
        int i4;
        float[] fArr2;
        float[] fArr3;
        float f13;
        String str4;
        int i5;
        float f14;
        Iterator it;
        List<r5si7mVN> list2;
        Map map3;
        float UhKhm3qDn;
        float UhKhm3qDn2;
        float[] copyOf;
        float UhKhm3qDn3;
        boolean Ads_z;
        float f15;
        Map map4;
        List<r5si7mVN> list3;
        float f16;
        float f17;
        ArrayList arrayList;
        Iterator it2;
        nAQQfTi9 naqqfti92;
        int size;
        int i6;
        int size2;
        I8btPwT5k i8btPwT5k;
        int i7;
        List list4;
        Map map5;
        float UhKhm3qDn4;
        int Ads_i8;
        List list5;
        Object obj2;
        int UI_i9;
        List list6;
        int vMWSEP5G;
        int i10 = i;
        Xke4AdRM xke4AdRM = yyhVdtUrz.f6rOkeW;
        Map map6 = xke4AdRM.ul9uLJUM;
        Map map7 = xke4AdRM.whjgU;
        Map map8 = xke4AdRM.whjgU;
        int vMWSEP5G2 = vMWSEP5G(2, "layout", map8);
        ArrayList arrayList2 = yyhVdtUrz.whjgU;
        int size3 = arrayList2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                r44 = 0;
                obj = null;
                break;
            }
            obj = arrayList2.get(i11);
            i11++;
            Xke4AdRM xke4AdRM2 = (Xke4AdRM) obj;
            r44 = 0;
            if (EffectDef_kpF3wsvz.efpUr(xke4AdRM2.f6rOkeW, "repeater_data") && wZgCypW("useRows", xke4AdRM2.whjgU)) {
                break;
            }
        }
        Xke4AdRM xke4AdRM3 = (Xke4AdRM) obj;
        if (xke4AdRM3 != null) {
            Map map9 = xke4AdRM3.whjgU;
            pv pvVar = vjHMP.f6rOkeW;
            num = Integer.valueOf(Math.max(0, vjHMP.ul9uLJUM(vjHMP.l844Z(xke4AdRM3.ul9uLJUM), wZgCypW("header", map9)).whjgU.size() - ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map9, "rowOffset", TimelineKeyframeEngine.ezDzCv6))));
        } else {
            num = r44;
        }
        float whjgU2 = naqqfti9.whjgU();
        float UgSSdblux2 = naqqfti9.UgSSdblux();
        boolean wZgCypW = wZgCypW("orient", map7);
        int i12 = 2;
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "stacking", TimelineKeyframeEngine.ezDzCv6));
        DataModel_TXEfk3 tXEfk34 = new DataModel_TXEfk3();
        float f18 = 1.0f;
        String str5 = "orient";
        Object obj3 = "repeater_data";
        int i13 = vMWSEP5G2;
        ArrayList arrayList3 = arrayList2;
        switch (i13) {
            case 0:
                map = map6;
                map2 = map8;
                tXEfk3 = tXEfk34;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                int K9OlLG = K9OlLG(num, i10, tXEfk3, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn5 = UhKhm3qDn(map7, "spacing", 150.0f);
                float UhKhm3qDn6 = UhKhm3qDn(map7, "angle", TimelineKeyframeEngine.ezDzCv6) * 0.017453292f;
                ArrayList arrayList4 = new ArrayList(K9OlLG);
                for (int i14 = 0; i14 < K9OlLG; i14++) {
                    float f19 = (i14 - ((K9OlLG - 1) / 2.0f)) * UhKhm3qDn5;
                    r5si7mVN r5si7mvn2 = new r5si7mVN(i14);
                    double d = UhKhm3qDn6;
                    r5si7mvn2.UgSSdblux((((float) Math.cos(d)) * f19) + f, (((float) Math.sin(d)) * f19) + f2, f, f2);
                    arrayList4.add(r5si7mvn2);
                }
                str2 = r44;
                list = arrayList4;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                    ((r5si7mVN) it.next()).f6rOkeW(f, f2);
                }
                List list7 = list;
                Dg554EJZ dg554EJZ = new Dg554EJZ(list7, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list7;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6 || UhKhm3qDn2 != TimelineKeyframeEngine.ezDzCv6) {
                    float[] vnhhF08tq = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                    int JYycKj2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                    boolean z2 = (JYycKj2 != 9 || JYycKj2 == 10) && !wZgCypW(str, map3);
                    float whjgU3 = naqqfti9.whjgU();
                    float UgSSdblux3 = naqqfti9.UgSSdblux();
                    for (r5si7mVN r5si7mvn3 : list2) {
                        float f20 = r5si7mvn3.pCMOplmOO;
                        float f21 = f20 - whjgU3;
                        float f22 = r5si7mvn3.ADIKda;
                        float f23 = f22 - UgSSdblux3;
                        float f24 = r5si7mvn3.efpUr;
                        boolean z3 = z2;
                        float kYyJL6z = x81uH1X.kYyJL6z(vnhhF08tq[2], f24, (vnhhF08tq[1] * f23) + (vnhhF08tq[0] * f21), whjgU3);
                        float f25 = whjgU3;
                        float kYyJL6z2 = x81uH1X.kYyJL6z(vnhhF08tq[5], f24, (vnhhF08tq[4] * f23) + (vnhhF08tq[3] * f21), UgSSdblux3);
                        float f26 = (vnhhF08tq[8] * f24) + (vnhhF08tq[7] * f23) + (vnhhF08tq[6] * f21);
                        r5si7mvn3.UgSSdblux = (kYyJL6z - f20) + r5si7mvn3.UgSSdblux;
                        r5si7mvn3.HFMOOd6dn = (kYyJL6z2 - f22) + r5si7mvn3.HFMOOd6dn;
                        r5si7mvn3.pCMOplmOO = kYyJL6z;
                        r5si7mvn3.ADIKda = kYyJL6z2;
                        r5si7mvn3.efpUr = f26;
                        if (!z3) {
                            float[] fArr4 = r5si7mvn3.YjE2wtb2;
                            if (fArr4 != null) {
                                copyOf = new float[9];
                                int i15 = 0;
                                for (int i16 = 9; i15 < i16; i16 = 9) {
                                    int i17 = i15 % 3;
                                    int i18 = (i15 / 3) * 3;
                                    copyOf[i15] = (vnhhF08tq[i18 + 2] * fArr4[i17 + 6]) + (vnhhF08tq[i18 + 1] * fArr4[i17 + 3]) + (vnhhF08tq[i18] * fArr4[i17]);
                                    i15++;
                                }
                            } else {
                                copyOf = Arrays.copyOf(vnhhF08tq, 9);
                            }
                            r5si7mvn3.YjE2wtb2 = copyOf;
                        }
                        z2 = z3;
                        whjgU3 = f25;
                    }
                }
                int i19 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn7 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn8 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn9 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn10 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f && UhKhm3qDn7 == 1.0f && UhKhm3qDn8 == 1.0f && UhKhm3qDn9 == 1.0f && UhKhm3qDn10 == TimelineKeyframeEngine.ezDzCv6) {
                    map4 = map3;
                    list3 = list2;
                } else {
                    Ads_z = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1;
                    int size4 = list2.size();
                    if (Ads_z) {
                        f15 = TimelineKeyframeEngine.ezDzCv6;
                    } else {
                        f15 = TimelineKeyframeEngine.ezDzCv6;
                        for (r5si7mVN r5si7mvn4 : list2) {
                            f15 = Math.max(f15, (float) Math.hypot(r5si7mvn4.pCMOplmOO - naqqfti9.whjgU(), r5si7mvn4.ADIKda - naqqfti9.UgSSdblux()));
                            list2 = list2;
                            map3 = map3;
                        }
                    }
                    map4 = map3;
                    list3 = list2;
                    for (r5si7mVN r5si7mvn5 : list3) {
                        if (!Ads_z) {
                            f16 = f15;
                            if (size4 > 1) {
                                f17 = r5si7mvn5.f6rOkeW / (size4 - 1);
                            }
                            f17 = TimelineKeyframeEngine.ezDzCv6;
                        } else if (f15 > TimelineKeyframeEngine.ezDzCv6) {
                            f16 = f15;
                            f17 = ((float) Math.hypot(r5si7mvn5.pCMOplmOO - naqqfti9.whjgU(), r5si7mvn5.ADIKda - naqqfti9.UgSSdblux())) / f16;
                        } else {
                            f16 = f15;
                            f17 = TimelineKeyframeEngine.ezDzCv6;
                        }
                        r5si7mvn5.yzolvGg = DeqBrqJkz(UhKhm3qDn3, UhKhm3qDn7, f17) * r5si7mvn5.yzolvGg;
                        r5si7mvn5.LyrUgTu = DeqBrqJkz(UhKhm3qDn8, UhKhm3qDn9, f17) * r5si7mvn5.LyrUgTu;
                        r5si7mvn5.ETXmI = (f17 * UhKhm3qDn10) + r5si7mvn5.ETXmI;
                        f15 = f16;
                    }
                }
                List list8 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list8.iterator();
                while (it2.hasNext()) {
                    Map map10 = map;
                    String str6 = (String) map10.get((String) it2.next());
                    if (str6 != null) {
                        arrayList.add(str6);
                    }
                    map = map10;
                }
                dg554EJZ.UgSSdblux = arrayList;
                if (!arrayList.isEmpty() && !list3.isEmpty()) {
                    int size5 = arrayList.size();
                    int i20 = size5 + 1;
                    int size6 = list3.size();
                    vMWSEP5G = vMWSEP5G(0, "sourceMode", map7);
                    if (vMWSEP5G != 1) {
                        naqqfti92 = naqqfti9;
                        int JYycKj3 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "sourceSeed", 1.0f));
                        for (r5si7mVN r5si7mvn6 : list3) {
                            r5si7mvn6.LjzdkTaiR = EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc(r5si7mvn6.f6rOkeW, JYycKj3, 313) * i20), 0, size5);
                        }
                    } else if (vMWSEP5G == 2) {
                        naqqfti92 = naqqfti9;
                        float[] nRQYckxJL = nRQYckxJL(dg554EJZ.f6rOkeW, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "sourceOrder", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map7, "sourceOrderAngle", TimelineKeyframeEngine.ezDzCv6), ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "sourceSeed", 1.0f)), naqqfti92, null);
                        int DataModel_i21 = 0;
                        for (Object obj4 : list3) {
                            int i22 = DataModel_i21 + 1;
                            if (DataModel_i21 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw r44;
                            }
                            ((r5si7mVN) obj4).LjzdkTaiR = EffectDef_p54LN8d.Nz1TwXGk((int) (nRQYckxJL[DataModel_i21] * i20), 0, size5);
                            DataModel_i21 = i22;
                        }
                    } else if (vMWSEP5G != 3) {
                        for (r5si7mVN r5si7mvn7 : list3) {
                            r5si7mvn7.LjzdkTaiR = r5si7mvn7.f6rOkeW % i20;
                        }
                    } else {
                        for (r5si7mVN r5si7mvn8 : list3) {
                            r5si7mvn8.LjzdkTaiR = r5si7mvn8.f6rOkeW == size6 + (-1) ? size5 : 0;
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    size = arrayList3.size();
                    int i23 = -1;
                    int i24 = 0;
                    i6 = 0;
                    while (i6 < size) {
                        ArrayList arrayList5 = arrayList3;
                        Object obj5 = arrayList5.get(i6);
                        i6++;
                        int i25 = i24 + 1;
                        if (i24 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw r44;
                        }
                        Xke4AdRM xke4AdRM4 = (Xke4AdRM) obj5;
                        if (EffectDef_kpF3wsvz.efpUr(xke4AdRM4.f6rOkeW, "repeater_proximity")) {
                            if (vMWSEP5G(0, "combine", xke4AdRM4.whjgU) != 1 || i23 < 0) {
                                linkedHashMap.put(Integer.valueOf(i24), oq9Xze3p.EdgpIq(xke4AdRM4));
                            } else {
                                ((Collection) P70L5.EdgpIq(Integer.valueOf(i23), linkedHashMap)).add(xke4AdRM4);
                                i24 = i23;
                            }
                            i23 = i24;
                        }
                        arrayList3 = arrayList5;
                        i24 = i25;
                    }
                    ArrayList arrayList6 = arrayList3;
                    size2 = arrayList6.size();
                    i8btPwT5k = r44;
                    int i26 = 0;
                    i7 = 0;
                    while (i7 < size2) {
                        Object obj6 = arrayList6.get(i7);
                        i7++;
                        int i27 = i26 + 1;
                        if (i26 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw r44;
                        }
                        Xke4AdRM xke4AdRM5 = (Xke4AdRM) obj6;
                        String str7 = xke4AdRM5.f6rOkeW;
                        Map map11 = xke4AdRM5.whjgU;
                        switch (str7.hashCode()) {
                            case -1422598655:
                                Ads_i8 = i19;
                                list5 = list3;
                                obj2 = obj3;
                                UI_i9 = i13;
                                if (str7.equals(obj2)) {
                                    kYyJL6z(xke4AdRM5, list5);
                                    break;
                                } else {
                                    break;
                                }
                            case -1422241156:
                                list5 = list3;
                                UI_i9 = i13;
                                if (str7.equals("repeater_path")) {
                                    Ads_i8 = 7;
                                    if (UI_i9 != 7) {
                                        QVd7WzeM(list5, xke4AdRM5, naqqfti92);
                                    }
                                    obj2 = obj3;
                                    break;
                                }
                                obj2 = obj3;
                                Ads_i8 = 7;
                                break;
                            case -1239880202:
                                list5 = list3;
                                UI_i9 = i13;
                                if (str7.equals("repeater_stagger")) {
                                    tbvUv(list5, map11, naqqfti92, i8btPwT5k);
                                }
                                obj2 = obj3;
                                Ads_i8 = 7;
                                break;
                            case -1151398932:
                                list5 = list3;
                                UI_i9 = i13;
                                if (str7.equals("repeater_color")) {
                                    v1apS(list5, map11, naqqfti92, i8btPwT5k);
                                }
                                obj2 = obj3;
                                Ads_i8 = 7;
                                break;
                            case -1142157935:
                                list5 = list3;
                                if (str7.equals("repeater_morph")) {
                                    int i28 = i19;
                                    UI_i9 = i13;
                                    if (UI_i9 != i28) {
                                        nxY6Wnl(dg554EJZ, xke4AdRM5, naqqfti92, i8btPwT5k);
                                        obj2 = obj3;
                                        Ads_i8 = 7;
                                        break;
                                    } else {
                                        Ads_i8 = i28;
                                        obj2 = obj3;
                                        break;
                                    }
                                }
                                Ads_i8 = i19;
                                obj2 = obj3;
                                UI_i9 = i13;
                                break;
                            case -190756422:
                                list5 = list3;
                                if (str7.equals("repeater_randomize")) {
                                    rinpGNjq6(list5, map11, naqqfti92);
                                }
                                Ads_i8 = i19;
                                obj2 = obj3;
                                UI_i9 = i13;
                                break;
                            case 146735240:
                                if (str7.equals("repeater_proximity") && (list6 = (List) linkedHashMap.get(Integer.valueOf(i26))) != null) {
                                    list5 = list3;
                                    i8btPwT5k = CaRhJh1(list5, xke4AdRM5, list6, naqqfti92);
                                    Ads_i8 = i19;
                                    obj2 = obj3;
                                    UI_i9 = i13;
                                    break;
                                }
                                break;
                            default:
                                Ads_i8 = i19;
                                list5 = list3;
                                obj2 = obj3;
                                UI_i9 = i13;
                                break;
                        }
                        i13 = UI_i9;
                        i26 = i27;
                        i19 = Ads_i8;
                        list3 = list5;
                        obj3 = obj2;
                    }
                    list4 = list3;
                    map5 = map4;
                    UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                    int size7 = list4.size();
                    if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6 && size7 >= 2) {
                        float[] nRQYckxJL2 = nRQYckxJL(list4, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map5, "timeOrder", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map5, "timeOrderAngle", TimelineKeyframeEngine.ezDzCv6), ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map5, "timeSeed", 1.0f)), naqqfti92, i8btPwT5k);
                        int i29 = 0;
                        for (Object obj7 : list4) {
                            int i30 = i29 + 1;
                            if (i29 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw r44;
                            }
                            r5si7mVN r5si7mvn9 = (r5si7mVN) obj7;
                            r5si7mvn9.kYyJL6z = v9PYFr2V.wG8XtF(nRQYckxJL2[i29], size7 - 1, UhKhm3qDn4, r5si7mvn9.kYyJL6z);
                            i29 = i30;
                        }
                    }
                    return dg554EJZ;
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                int i232 = -1;
                int i242 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList62 = arrayList3;
                size2 = arrayList62.size();
                i8btPwT5k = r44;
                int i262 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size72 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                    float[] nRQYckxJL22 = nRQYckxJL(list4, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map5, "timeOrder", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map5, "timeOrderAngle", TimelineKeyframeEngine.ezDzCv6), ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map5, "timeSeed", 1.0f)), naqqfti92, i8btPwT5k);
                    int i292 = 0;
                    while (r0.hasNext()) {
                    }
                }
                return dg554EJZ;
            case 1:
                map2 = map8;
                DataModel_TXEfk3 tXEfk35 = tXEfk34;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                int K9OlLG2 = K9OlLG(num, i10, tXEfk35, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn11 = UhKhm3qDn(map7, "anchorX", TimelineKeyframeEngine.ezDzCv6) + f;
                float UhKhm3qDn12 = UhKhm3qDn(map7, "anchorY", TimelineKeyframeEngine.ezDzCv6) + f2;
                float UhKhm3qDn13 = UhKhm3qDn(map7, "stepScale", 0.9f);
                if (UhKhm3qDn13 < 1.0E-4f) {
                    UhKhm3qDn13 = 1.0E-4f;
                }
                float UhKhm3qDn14 = UhKhm3qDn(map7, "stepRotation", 15.0f) * 0.017453292f;
                float UhKhm3qDn15 = UhKhm3qDn(map7, "stepX", 120.0f);
                float UhKhm3qDn16 = UhKhm3qDn(map7, "stepY", TimelineKeyframeEngine.ezDzCv6);
                float UhKhm3qDn17 = UhKhm3qDn(map7, "stepOffset", TimelineKeyframeEngine.ezDzCv6);
                ArrayList arrayList7 = new ArrayList(K9OlLG2);
                int i31 = 0;
                while (i31 < K9OlLG2) {
                    int i32 = K9OlLG2;
                    r5si7mVN r5si7mvn10 = new r5si7mVN(i31);
                    float f27 = UhKhm3qDn12;
                    float f28 = i31 + UhKhm3qDn17;
                    DataModel_TXEfk3 tXEfk36 = tXEfk35;
                    float f29 = UhKhm3qDn15;
                    Map map12 = map6;
                    float pow = (float) Math.pow(UhKhm3qDn13, f28);
                    double d2 = UhKhm3qDn14 * f28;
                    int i33 = i31;
                    float cos = ((float) Math.cos(d2)) * pow;
                    float sin = pow * ((float) Math.sin(d2));
                    double d3 = UhKhm3qDn14;
                    float f30 = UhKhm3qDn14;
                    float cos2 = (((float) Math.cos(d3)) * UhKhm3qDn13) - 1.0f;
                    float sin2 = ((float) Math.sin(d3)) * UhKhm3qDn13;
                    float f31 = (sin2 * sin2) + (cos2 * cos2);
                    if (f31 < 1.0E-10f) {
                        yluyeVar = new DataModel_yluye(Float.valueOf(f29 * f28), Float.valueOf(UhKhm3qDn16 * f28));
                        f3 = f30;
                        i2 = i33;
                    } else {
                        f3 = f30;
                        float f32 = cos - 1.0f;
                        i2 = i33;
                        float efpUr = x81uH1X.efpUr(sin, sin2, f32 * cos2, f31);
                        float YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(f32, sin2, cos2 * sin, f31);
                        yluyeVar = new DataModel_yluye(Float.valueOf((f29 * efpUr) - (UhKhm3qDn16 * YjE2wtb2)), Float.valueOf((efpUr * UhKhm3qDn16) + (f29 * YjE2wtb2)));
                    }
                    float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
                    float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                    r5si7mvn10.whjgU = cos;
                    r5si7mvn10.ezDzCv6 = sin;
                    r5si7mvn10.ul9uLJUM = -sin;
                    r5si7mvn10.l844Z = cos;
                    r5si7mvn10.UgSSdblux = (UhKhm3qDn11 - ((cos * UhKhm3qDn11) - (sin * f27))) + floatValue;
                    r5si7mvn10.HFMOOd6dn = (f27 - ((cos * f27) + (sin * UhKhm3qDn11))) + floatValue2;
                    arrayList7.add(r5si7mvn10);
                    i31 = i2 + 1;
                    K9OlLG2 = i32;
                    UhKhm3qDn12 = f27;
                    UhKhm3qDn15 = f29;
                    map6 = map12;
                    UhKhm3qDn14 = f3;
                    tXEfk35 = tXEfk36;
                }
                map = map6;
                str2 = r44;
                tXEfk3 = tXEfk35;
                list = arrayList7;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list72 = list;
                Dg554EJZ dg554EJZ2 = new Dg554EJZ(list72, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list72;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                    break;
                }
                float[] vnhhF08tq2 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj22 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj22 != 9) {
                    break;
                }
                float whjgU32 = naqqfti9.whjgU();
                float UgSSdblux32 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i192 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn72 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn82 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn92 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn102 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                    break;
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size42 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list82 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list82.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ2.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                    int size52 = arrayList.size();
                    int i202 = size52 + 1;
                    int size62 = list3.size();
                    vMWSEP5G = vMWSEP5G(0, "sourceMode", map7);
                    if (vMWSEP5G != 1) {
                    }
                    LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                    size = arrayList3.size();
                    int i2322 = -1;
                    int i2422 = 0;
                    i6 = 0;
                    while (i6 < size) {
                    }
                    ArrayList arrayList622 = arrayList3;
                    size2 = arrayList622.size();
                    i8btPwT5k = r44;
                    int i2622 = 0;
                    i7 = 0;
                    while (i7 < size2) {
                    }
                    list4 = list3;
                    map5 = map4;
                    UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                    int size722 = list4.size();
                    if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                    }
                    return dg554EJZ2;
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap222 = new LinkedHashMap();
                size = arrayList3.size();
                int i23222 = -1;
                int i24222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList6222 = arrayList3;
                size2 = arrayList6222.size();
                i8btPwT5k = r44;
                int i26222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size7222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ2;
            case 2:
                map2 = map8;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                int JYycKj4 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "columns", 5.0f));
                if (JYycKj4 < 1) {
                    JYycKj4 = 1;
                }
                int JYycKj5 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "rows", 5.0f));
                if (JYycKj5 < 1) {
                    JYycKj5 = 1;
                }
                int i34 = JYycKj4 * JYycKj5;
                if (i34 > i10) {
                    tXEfk34.ADIKda = true;
                } else {
                    i10 = i34;
                }
                float UhKhm3qDn18 = UhKhm3qDn(map7, "cellX", 150.0f);
                float UhKhm3qDn19 = UhKhm3qDn(map7, "cellY", 150.0f);
                boolean wZgCypW2 = wZgCypW("brick", map7);
                ArrayList arrayList8 = new ArrayList(i10);
                int i35 = 0;
                while (i35 < i10) {
                    int i36 = JYycKj5;
                    int i37 = i35 / JYycKj4;
                    int i38 = i10;
                    float f33 = (((i35 % JYycKj4) - ((JYycKj4 - 1) / 2.0f)) * UhKhm3qDn18) + f;
                    if (wZgCypW2) {
                        f4 = UhKhm3qDn19;
                        if (i37 % 2 == 1) {
                            f5 = UhKhm3qDn18 / 2.0f;
                            r5si7mVN r5si7mvn11 = new r5si7mVN(i35);
                            r5si7mvn11.UgSSdblux(f33 + f5, ((i37 - ((i36 - 1) / 2.0f)) * f4) + f2, f, f2);
                            arrayList8.add(r5si7mvn11);
                            i35++;
                            UhKhm3qDn19 = f4;
                            JYycKj5 = i36;
                            i10 = i38;
                        }
                    } else {
                        f4 = UhKhm3qDn19;
                    }
                    f5 = TimelineKeyframeEngine.ezDzCv6;
                    r5si7mVN r5si7mvn112 = new r5si7mVN(i35);
                    r5si7mvn112.UgSSdblux(f33 + f5, ((i37 - ((i36 - 1) / 2.0f)) * f4) + f2, f, f2);
                    arrayList8.add(r5si7mvn112);
                    i35++;
                    UhKhm3qDn19 = f4;
                    JYycKj5 = i36;
                    i10 = i38;
                }
                str2 = r44;
                map = map6;
                tXEfk3 = tXEfk34;
                list = arrayList8;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list722 = list;
                Dg554EJZ dg554EJZ22 = new Dg554EJZ(list722, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list722;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq22 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj222 != 9) {
                }
                float whjgU322 = naqqfti9.whjgU();
                float UgSSdblux322 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i1922 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn722 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn822 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn922 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn1022 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size422 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list822 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list822.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ22.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap2222 = new LinkedHashMap();
                size = arrayList3.size();
                int i232222 = -1;
                int i242222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList62222 = arrayList3;
                size2 = arrayList62222.size();
                i8btPwT5k = r44;
                int i262222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size72222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ22;
            case 3:
                map2 = map8;
                tXEfk32 = tXEfk34;
                str = str5;
                int K9OlLG3 = K9OlLG(num, i10, tXEfk32, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                int JYycKj6 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "rings", 1.0f));
                list = rj2oTU(K9OlLG3, JYycKj6 < 1 ? 1 : JYycKj6, UhKhm3qDn(map7, "radius", 300.0f), UhKhm3qDn(map7, "sweep", 360.0f), wZgCypW, whjgU2, UgSSdblux2);
                f = whjgU2;
                f2 = UgSSdblux2;
                str2 = r44;
                map = map6;
                tXEfk3 = tXEfk32;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list7222 = list;
                Dg554EJZ dg554EJZ222 = new Dg554EJZ(list7222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list7222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj2222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj2222 != 9) {
                }
                float whjgU3222 = naqqfti9.whjgU();
                float UgSSdblux3222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i19222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn7222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn8222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn9222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn10222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size4222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list8222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list8222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap22222 = new LinkedHashMap();
                size = arrayList3.size();
                int i2322222 = -1;
                int i2422222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList622222 = arrayList3;
                size2 = arrayList622222.size();
                i8btPwT5k = r44;
                int i2622222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size722222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ222;
            case 4:
                map2 = map8;
                f = whjgU2;
                float f34 = UgSSdblux2;
                str = str5;
                int K9OlLG4 = K9OlLG(num, i10, tXEfk34, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn20 = UhKhm3qDn(map7, "spread", 30.0f);
                float UhKhm3qDn21 = UhKhm3qDn(map7, "spiralAngle", 137.5f) * 0.017453292f;
                ArrayList arrayList9 = new ArrayList(K9OlLG4);
                int i39 = 0;
                while (i39 < K9OlLG4) {
                    float sqrt = ((float) Math.sqrt(r12 + 0.5f)) * UhKhm3qDn20;
                    float f35 = i39 * UhKhm3qDn21;
                    r5si7mVN r5si7mvn12 = new r5si7mVN(i39);
                    int i40 = K9OlLG4;
                    float f36 = UhKhm3qDn20;
                    double d4 = f35;
                    float f37 = f34;
                    float f38 = f;
                    r5si7mvn12.ul9uLJUM((((float) Math.cos(d4)) * sqrt) + f, (((float) Math.sin(d4)) * sqrt) + f34, wZgCypW ? f35 / 0.017453292f : TimelineKeyframeEngine.ezDzCv6, f38, f37);
                    arrayList9.add(r5si7mvn12);
                    i39++;
                    K9OlLG4 = i40;
                    f = f38;
                    f34 = f37;
                    UhKhm3qDn20 = f36;
                }
                str2 = r44;
                map = map6;
                list = arrayList9;
                tXEfk3 = tXEfk34;
                f6 = 0.5f;
                f2 = f34;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list72222 = list;
                Dg554EJZ dg554EJZ2222 = new Dg554EJZ(list72222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list72222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq2222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj22222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj22222 != 9) {
                }
                float whjgU32222 = naqqfti9.whjgU();
                float UgSSdblux32222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i192222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn72222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn82222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn92222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn102222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size42222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list82222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list82222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ2222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i23222222 = -1;
                int i24222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList6222222 = arrayList3;
                size2 = arrayList6222222.size();
                i8btPwT5k = r44;
                int i26222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size7222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ2222;
            case 5:
                map2 = map8;
                tXEfk32 = tXEfk34;
                f = whjgU2;
                str = str5;
                int K9OlLG5 = K9OlLG(num, i10, tXEfk32, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                int JYycKj7 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "seed", 1.0f));
                float UhKhm3qDn22 = UhKhm3qDn(map7, "areaX", 800.0f);
                float UhKhm3qDn23 = UhKhm3qDn(map7, "areaY", 800.0f);
                ArrayList arrayList10 = new ArrayList(K9OlLG5);
                int i41 = 0;
                while (i41 < K9OlLG5) {
                    r5si7mVN r5si7mvn13 = new r5si7mVN(i41);
                    r5si7mvn13.UgSSdblux(((j8bBm6Bc(i41, JYycKj7, 1) - 0.5f) * UhKhm3qDn22) + f, ((j8bBm6Bc(i41, JYycKj7, i12) - 0.5f) * UhKhm3qDn23) + UgSSdblux2, f, UgSSdblux2);
                    arrayList10.add(r5si7mvn13);
                    i41++;
                    i12 = 2;
                }
                str2 = r44;
                map = map6;
                f2 = UgSSdblux2;
                list = arrayList10;
                tXEfk3 = tXEfk32;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list722222 = list;
                Dg554EJZ dg554EJZ22222 = new Dg554EJZ(list722222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list722222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq22222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj222222 != 9) {
                }
                float whjgU322222 = naqqfti9.whjgU();
                float UgSSdblux322222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i1922222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn722222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn822222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn922222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn1022222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size422222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list822222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list822222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ22222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap2222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i232222222 = -1;
                int i242222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList62222222 = arrayList3;
                size2 = arrayList62222222.size();
                i8btPwT5k = r44;
                int i262222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size72222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ22222;
            case 6:
                map2 = map8;
                tXEfk33 = tXEfk34;
                UI_f7 = whjgU2;
                String str8 = (String) map6.get("pathLayer");
                smR4Hn smr4hn2 = (str8 == null || (ADIKda2 = naqqfti9.ADIKda(str8)) == null) ? r44 : new smR4Hn(ADIKda2);
                if (smr4hn2 == null) {
                    list = Timeline_xc1.LjzdkTaiR(new r5si7mVN(0));
                    str2 = r44;
                    map = map6;
                    tXEfk3 = tXEfk33;
                    f2 = UgSSdblux2;
                    str = str5;
                    f = UI_f7;
                    f6 = 0.5f;
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    List list7222222 = list;
                    Dg554EJZ dg554EJZ222222 = new Dg554EJZ(list7222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                    list2 = list7222222;
                    map3 = map2;
                    UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                    UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                    if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                    }
                    float[] vnhhF08tq222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                    int JYycKj2222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                    if (JYycKj2222222 != 9) {
                    }
                    float whjgU3222222 = naqqfti9.whjgU();
                    float UgSSdblux3222222 = naqqfti9.UgSSdblux();
                    while (UI_r6.hasNext()) {
                    }
                    int i19222222 = 7;
                    UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                    float UhKhm3qDn7222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                    float UhKhm3qDn8222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                    float UhKhm3qDn9222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                    float UhKhm3qDn10222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                    if (UhKhm3qDn3 != 1.0f) {
                    }
                    if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                    }
                    int size4222222 = list2.size();
                    if (Ads_z) {
                    }
                    map4 = map3;
                    list3 = list2;
                    while (r8.hasNext()) {
                    }
                    List list8222222 = JmgJQgjg.HFMOOd6dn;
                    arrayList = new ArrayList();
                    it2 = list8222222.iterator();
                    while (it2.hasNext()) {
                    }
                    dg554EJZ222222.UgSSdblux = arrayList;
                    if (!arrayList.isEmpty()) {
                    }
                    naqqfti92 = naqqfti9;
                    LinkedHashMap linkedHashMap22222222 = new LinkedHashMap();
                    size = arrayList3.size();
                    int i2322222222 = -1;
                    int i2422222222 = 0;
                    i6 = 0;
                    while (i6 < size) {
                    }
                    ArrayList arrayList622222222 = arrayList3;
                    size2 = arrayList622222222.size();
                    i8btPwT5k = r44;
                    int i2622222222 = 0;
                    i7 = 0;
                    while (i7 < size2) {
                    }
                    list4 = list3;
                    map5 = map4;
                    UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                    int size722222222 = list4.size();
                    if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                    }
                    return dg554EJZ222222;
                }
                int K9OlLG6 = K9OlLG(num, i10, tXEfk33, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float ETXmI = (naqqfti9.ETXmI() * UhKhm3qDn(map7, "pathSpeed", TimelineKeyframeEngine.ezDzCv6)) + UhKhm3qDn(map7, "pathOffset", TimelineKeyframeEngine.ezDzCv6);
                ArrayList arrayList11 = new ArrayList(K9OlLG6);
                int i42 = 0;
                while (i42 < K9OlLG6) {
                    if (smr4hn2.f6rOkeW) {
                        float f39 = (i42 / K9OlLG6) + ETXmI;
                        yluyeVar2 = new DataModel_yluye(Float.valueOf(f39 - ((float) Math.floor(f39))), Float.valueOf(1.0f));
                    } else {
                        float f40 = (K9OlLG6 > 1 ? i42 / (K9OlLG6 - 1) : TimelineKeyframeEngine.ezDzCv6) + ETXmI;
                        if (f40 < TimelineKeyframeEngine.ezDzCv6 || f40 > 1.0f) {
                            f40 -= (float) Math.floor(f40);
                        }
                        float ICM9sxe = ICM9sxe(rGxYDgGQl((1.0f - f40) / 0.04f)) * ICM9sxe(rGxYDgGQl(f40 / 0.04f));
                        Float valueOf = Float.valueOf(f40);
                        if (ETXmI == TimelineKeyframeEngine.ezDzCv6) {
                            ICM9sxe = 1.0f;
                        }
                        yluyeVar2 = new DataModel_yluye(valueOf, Float.valueOf(ICM9sxe));
                    }
                    float floatValue3 = ((Number) yluyeVar2.ADIKda).floatValue();
                    float floatValue4 = ((Number) yluyeVar2.AAWjF6fH).floatValue();
                    r5si7mVN r5si7mvn14 = new r5si7mVN(i42);
                    float[] f6rOkeW2 = smr4hn2.f6rOkeW(floatValue3);
                    awtYwvbE AAWjF6fH2 = naqqfti9.AAWjF6fH(f6rOkeW2[0], f6rOkeW2[1]);
                    if (AAWjF6fH2 == null) {
                        r5si7mvn14.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
                        f8 = ETXmI;
                        smr4hn = smr4hn2;
                        f11 = UgSSdblux2;
                        str3 = str5;
                        f10 = UI_f7;
                    } else {
                        if (wZgCypW) {
                            f8 = ETXmI;
                            smr4hn = smr4hn2;
                            if (naqqfti9.AAWjF6fH((((float) Math.cos(f6rOkeW2[2])) * 4.0f) + f6rOkeW2[0], (((float) Math.sin(f6rOkeW2[2])) * 4.0f) + f6rOkeW2[1]) != null) {
                                r5si7mvn = r5si7mvn14;
                                Ads_f9 = ((float) Math.atan2(UI_r6.whjgU - AAWjF6fH2.whjgU, UI_r6.f6rOkeW - AAWjF6fH2.f6rOkeW)) / 0.017453292f;
                                str3 = str5;
                                float f41 = UI_f7;
                                float f42 = UgSSdblux2;
                                r5si7mvn14 = r5si7mvn;
                                r5si7mvn14.ul9uLJUM(AAWjF6fH2.f6rOkeW, AAWjF6fH2.whjgU, Ads_f9, f41, f42);
                                f10 = f41;
                                f11 = f42;
                            }
                        } else {
                            f8 = ETXmI;
                            smr4hn = smr4hn2;
                        }
                        r5si7mvn = r5si7mvn14;
                        Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                        str3 = str5;
                        float f412 = UI_f7;
                        float f422 = UgSSdblux2;
                        r5si7mvn14 = r5si7mvn;
                        r5si7mvn14.ul9uLJUM(AAWjF6fH2.f6rOkeW, AAWjF6fH2.whjgU, Ads_f9, f412, f422);
                        f10 = f412;
                        f11 = f422;
                    }
                    r5si7mvn14.LyrUgTu *= floatValue4;
                    arrayList11.add(r5si7mvn14);
                    i42++;
                    str5 = str3;
                    UI_f7 = f10;
                    UgSSdblux2 = f11;
                    smr4hn2 = smr4hn;
                    ETXmI = f8;
                }
                str = str5;
                str2 = r44;
                list = arrayList11;
                map = map6;
                tXEfk3 = tXEfk33;
                f2 = UgSSdblux2;
                f = UI_f7;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list72222222 = list;
                Dg554EJZ dg554EJZ2222222 = new Dg554EJZ(list72222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list72222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq2222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj22222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj22222222 != 9) {
                }
                float whjgU32222222 = naqqfti9.whjgU();
                float UgSSdblux32222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i192222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn72222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn82222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn92222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn102222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size42222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list82222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list82222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ2222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i23222222222 = -1;
                int i24222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList6222222222 = arrayList3;
                size2 = arrayList6222222222.size();
                i8btPwT5k = r44;
                int i26222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size7222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ2222222;
            case 7:
                map2 = map8;
                tXEfk33 = tXEfk34;
                int K9OlLG7 = K9OlLG(num, i10, tXEfk33, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn24 = UhKhm3qDn(map7, "trailDelay", 3.0f);
                float[] wZgCypW3 = naqqfti9.wZgCypW(TimelineKeyframeEngine.ezDzCv6);
                if (wZgCypW3 == null) {
                    list = Timeline_xc1.LjzdkTaiR(new r5si7mVN(0));
                } else {
                    float f43 = (wZgCypW3[0] * wZgCypW3[3]) - (wZgCypW3[1] * wZgCypW3[2]);
                    if (Math.abs(f43) < 1.0E-12f) {
                        f12 = UhKhm3qDn24;
                        i3 = 0;
                        fArr = r44;
                    } else {
                        float f44 = wZgCypW3[3] / f43;
                        float f45 = (-wZgCypW3[1]) / f43;
                        float f46 = (-wZgCypW3[2]) / f43;
                        float f47 = wZgCypW3[0] / f43;
                        float f48 = wZgCypW3[4];
                        float f49 = wZgCypW3[5];
                        float f50 = -((f46 * f49) + (f44 * f48));
                        float f51 = -((f49 * f47) + (f48 * f45));
                        f12 = UhKhm3qDn24;
                        i3 = 0;
                        fArr = new float[]{f44, f45, f46, f47, f50, f51};
                    }
                    if (fArr != null) {
                        float VqSO4Lt = naqqfti9.VqSO4Lt();
                        if (VqSO4Lt < 1.0f) {
                            VqSO4Lt = 1.0f;
                        }
                        float f52 = f12 / VqSO4Lt;
                        ArrayList arrayList12 = new ArrayList(K9OlLG7);
                        int i43 = 0;
                        while (i43 < K9OlLG7) {
                            r5si7mVN r5si7mvn15 = new r5si7mVN(i43);
                            float[] wZgCypW4 = i43 == 0 ? wZgCypW3 : naqqfti9.wZgCypW(i43 * f52);
                            if (wZgCypW4 == null) {
                                r5si7mvn15.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
                            } else {
                                float[] udFZ2CUi = udFZ2CUi(fArr, wZgCypW4);
                                r5si7mvn15.whjgU = udFZ2CUi[0];
                                r5si7mvn15.ezDzCv6 = udFZ2CUi[1];
                                r5si7mvn15.ul9uLJUM = udFZ2CUi[2];
                                r5si7mvn15.l844Z = udFZ2CUi[3];
                                r5si7mvn15.UgSSdblux = udFZ2CUi[4];
                                r5si7mvn15.HFMOOd6dn = udFZ2CUi[5];
                                if (wZgCypW) {
                                    float f53 = i43 * f52;
                                    float VqSO4Lt2 = naqqfti9.VqSO4Lt();
                                    if (VqSO4Lt2 < 1.0f) {
                                        VqSO4Lt2 = 1.0f;
                                    }
                                    float[] wZgCypW5 = naqqfti9.wZgCypW((1.0f / VqSO4Lt2) + f53);
                                    if (wZgCypW5 != null) {
                                        DataModel_yluye LyrUgTu = LyrUgTu(whjgU2, UgSSdblux2, wZgCypW4);
                                        DataModel_yluye LyrUgTu2 = LyrUgTu(whjgU2, UgSSdblux2, wZgCypW5);
                                        DataModel_yluye LyrUgTu3 = LyrUgTu(((Number) LyrUgTu.ADIKda).floatValue(), ((Number) LyrUgTu.AAWjF6fH).floatValue(), fArr);
                                        Object obj8 = LyrUgTu3.AAWjF6fH;
                                        Object obj9 = LyrUgTu3.ADIKda;
                                        i4 = K9OlLG7;
                                        DataModel_yluye LyrUgTu4 = LyrUgTu(((Number) LyrUgTu2.ADIKda).floatValue(), ((Number) LyrUgTu2.AAWjF6fH).floatValue(), fArr);
                                        Object obj10 = LyrUgTu4.AAWjF6fH;
                                        Number number = (Number) obj9;
                                        Number number2 = (Number) LyrUgTu4.ADIKda;
                                        fArr2 = fArr;
                                        Number number3 = (Number) obj8;
                                        Number number4 = (Number) obj10;
                                        fArr3 = wZgCypW3;
                                        f13 = whjgU2;
                                        if (((float) Math.hypot(number.floatValue() - number2.floatValue(), number3.floatValue() - number4.floatValue())) > 0.001f) {
                                            r5si7mvn15.ETXmI = ((((float) Math.atan2(number3.floatValue() - number4.floatValue(), number.floatValue() - number2.floatValue())) / 0.017453292f) - (((float) Math.atan2(r5si7mvn15.ezDzCv6, r5si7mvn15.whjgU)) / 0.017453292f)) + r5si7mvn15.ETXmI;
                                        }
                                        arrayList12.add(r5si7mvn15);
                                        i43++;
                                        K9OlLG7 = i4;
                                        fArr = fArr2;
                                        whjgU2 = f13;
                                        wZgCypW3 = fArr3;
                                    }
                                }
                            }
                            i4 = K9OlLG7;
                            fArr2 = fArr;
                            fArr3 = wZgCypW3;
                            f13 = whjgU2;
                            arrayList12.add(r5si7mvn15);
                            i43++;
                            K9OlLG7 = i4;
                            fArr = fArr2;
                            whjgU2 = f13;
                            wZgCypW3 = fArr3;
                        }
                        UI_f7 = whjgU2;
                        list = arrayList12;
                        str2 = r44;
                        map = map6;
                        tXEfk3 = tXEfk33;
                        f2 = UgSSdblux2;
                        str = str5;
                        f = UI_f7;
                        f6 = 0.5f;
                        it = list.iterator();
                        while (it.hasNext()) {
                        }
                        List list722222222 = list;
                        Dg554EJZ dg554EJZ22222222 = new Dg554EJZ(list722222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                        list2 = list722222222;
                        map3 = map2;
                        UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                        UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                        if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                        }
                        float[] vnhhF08tq22222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                        int JYycKj222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                        if (JYycKj222222222 != 9) {
                        }
                        float whjgU322222222 = naqqfti9.whjgU();
                        float UgSSdblux322222222 = naqqfti9.UgSSdblux();
                        while (UI_r6.hasNext()) {
                        }
                        int i1922222222 = 7;
                        UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                        float UhKhm3qDn722222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                        float UhKhm3qDn822222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                        float UhKhm3qDn922222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                        float UhKhm3qDn1022222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                        if (UhKhm3qDn3 != 1.0f) {
                        }
                        if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                        }
                        int size422222222 = list2.size();
                        if (Ads_z) {
                        }
                        map4 = map3;
                        list3 = list2;
                        while (r8.hasNext()) {
                        }
                        List list822222222 = JmgJQgjg.HFMOOd6dn;
                        arrayList = new ArrayList();
                        it2 = list822222222.iterator();
                        while (it2.hasNext()) {
                        }
                        dg554EJZ22222222.UgSSdblux = arrayList;
                        if (!arrayList.isEmpty()) {
                        }
                        naqqfti92 = naqqfti9;
                        LinkedHashMap linkedHashMap2222222222 = new LinkedHashMap();
                        size = arrayList3.size();
                        int i232222222222 = -1;
                        int i242222222222 = 0;
                        i6 = 0;
                        while (i6 < size) {
                        }
                        ArrayList arrayList62222222222 = arrayList3;
                        size2 = arrayList62222222222.size();
                        i8btPwT5k = r44;
                        int i262222222222 = 0;
                        i7 = 0;
                        while (i7 < size2) {
                        }
                        list4 = list3;
                        map5 = map4;
                        UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                        int size72222222222 = list4.size();
                        if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                        }
                        return dg554EJZ22222222;
                    }
                    list = Timeline_xc1.LjzdkTaiR(new r5si7mVN(i3));
                }
                UI_f7 = whjgU2;
                str2 = r44;
                map = map6;
                tXEfk3 = tXEfk33;
                f2 = UgSSdblux2;
                str = str5;
                f = UI_f7;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list7222222222 = list;
                Dg554EJZ dg554EJZ222222222 = new Dg554EJZ(list7222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list7222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj2222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj2222222222 != 9) {
                }
                float whjgU3222222222 = naqqfti9.whjgU();
                float UgSSdblux3222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i19222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn7222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn8222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn9222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn10222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size4222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list8222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list8222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap22222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i2322222222222 = -1;
                int i2422222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList622222222222 = arrayList3;
                size2 = arrayList622222222222.size();
                i8btPwT5k = r44;
                int i2622222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size722222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ222222222;
            case 8:
                map2 = map8;
                String str9 = (String) map6.get("fillLayer");
                float[] HFMOOd6dn2 = str9 != null ? naqqfti9.HFMOOd6dn(str9) : r44;
                if (str9 == null || HFMOOd6dn2 == null) {
                    list = Timeline_xc1.LjzdkTaiR(new r5si7mVN(0));
                    str2 = r44;
                    map = map6;
                    tXEfk3 = tXEfk34;
                    f = whjgU2;
                    f2 = UgSSdblux2;
                    str = str5;
                    f6 = 0.5f;
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    List list72222222222 = list;
                    Dg554EJZ dg554EJZ2222222222 = new Dg554EJZ(list72222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                    list2 = list72222222222;
                    map3 = map2;
                    UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                    UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                    if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                    }
                    float[] vnhhF08tq2222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                    int JYycKj22222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                    if (JYycKj22222222222 != 9) {
                    }
                    float whjgU32222222222 = naqqfti9.whjgU();
                    float UgSSdblux32222222222 = naqqfti9.UgSSdblux();
                    while (UI_r6.hasNext()) {
                    }
                    int i192222222222 = 7;
                    UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                    float UhKhm3qDn72222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                    float UhKhm3qDn82222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                    float UhKhm3qDn92222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                    float UhKhm3qDn102222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                    if (UhKhm3qDn3 != 1.0f) {
                    }
                    if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                    }
                    int size42222222222 = list2.size();
                    if (Ads_z) {
                    }
                    map4 = map3;
                    list3 = list2;
                    while (r8.hasNext()) {
                    }
                    List list82222222222 = JmgJQgjg.HFMOOd6dn;
                    arrayList = new ArrayList();
                    it2 = list82222222222.iterator();
                    while (it2.hasNext()) {
                    }
                    dg554EJZ2222222222.UgSSdblux = arrayList;
                    if (!arrayList.isEmpty()) {
                    }
                    naqqfti92 = naqqfti9;
                    LinkedHashMap linkedHashMap222222222222 = new LinkedHashMap();
                    size = arrayList3.size();
                    int i23222222222222 = -1;
                    int i24222222222222 = 0;
                    i6 = 0;
                    while (i6 < size) {
                    }
                    ArrayList arrayList6222222222222 = arrayList3;
                    size2 = arrayList6222222222222.size();
                    i8btPwT5k = r44;
                    int i26222222222222 = 0;
                    i7 = 0;
                    while (i7 < size2) {
                    }
                    list4 = list3;
                    map5 = map4;
                    UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                    int size7222222222222 = list4.size();
                    if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                    }
                    return dg554EJZ2222222222;
                }
                ArrayList jFnKp = jFnKp(HFMOOd6dn2, UhKhm3qDn(map7, "spacing", 150.0f), i10, new GLRender_N2FX9(18, tXEfk34));
                ArrayList arrayList13 = new ArrayList(vughN.nRQYckxJL(jFnKp, 10));
                int size8 = jFnKp.size();
                int i44 = 0;
                int i45 = 0;
                while (i45 < size8) {
                    Object obj11 = jFnKp.get(i45);
                    i45++;
                    int i46 = i44 + 1;
                    if (i44 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw r44;
                    }
                    DataModel_yluye yluyeVar3 = (DataModel_yluye) obj11;
                    float floatValue5 = ((Number) yluyeVar3.ADIKda).floatValue();
                    float floatValue6 = ((Number) yluyeVar3.AAWjF6fH).floatValue();
                    r5si7mVN r5si7mvn16 = new r5si7mVN(i44);
                    awtYwvbE AAWjF6fH3 = naqqfti9.AAWjF6fH(floatValue5, floatValue6);
                    if (AAWjF6fH3 == null) {
                        str4 = str9;
                        r5si7mvn16.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
                    } else {
                        str4 = str9;
                        r5si7mvn16.UgSSdblux(AAWjF6fH3.f6rOkeW, AAWjF6fH3.whjgU, whjgU2, UgSSdblux2);
                    }
                    r5si7mvn16.rGxYDgGQl = 1.0f;
                    r5si7mvn16.O6GpiiET = floatValue5;
                    r5si7mvn16.v1apS = floatValue6;
                    arrayList13.add(r5si7mvn16);
                    i44 = i46;
                    str9 = str4;
                }
                String str10 = str9;
                list = arrayList13;
                map = map6;
                tXEfk3 = tXEfk34;
                f = whjgU2;
                f2 = UgSSdblux2;
                str2 = str10;
                str = str5;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list722222222222 = list;
                Dg554EJZ dg554EJZ22222222222 = new Dg554EJZ(list722222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list722222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq22222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj222222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj222222222222 != 9) {
                }
                float whjgU322222222222 = naqqfti9.whjgU();
                float UgSSdblux322222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i1922222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn722222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn822222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn922222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn1022222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size422222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list822222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list822222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ22222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap2222222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i232222222222222 = -1;
                int i242222222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList62222222222222 = arrayList3;
                size2 = arrayList62222222222222.size();
                i8btPwT5k = r44;
                int i262222222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size72222222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ22222222222;
            case 9:
                int K9OlLG8 = K9OlLG(num, i10, tXEfk34, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn25 = UhKhm3qDn(map7, "radius", 300.0f);
                float sqrt2 = (3.0f - ((float) Math.sqrt(5.0d))) * 3.1415927f;
                ArrayList arrayList14 = new ArrayList(K9OlLG8);
                int i47 = 0;
                while (i47 < K9OlLG8) {
                    float f54 = K9OlLG8 > 1 ? f18 - ((i47 * 2.0f) / (K9OlLG8 - f18)) : TimelineKeyframeEngine.ezDzCv6;
                    float sqrt3 = (float) Math.sqrt(Math.max(TimelineKeyframeEngine.ezDzCv6, f18 - (f54 * f54)));
                    r5si7mVN r5si7mvn17 = new r5si7mVN(i47);
                    Map map13 = map8;
                    DataModel_TXEfk3 tXEfk37 = tXEfk34;
                    double d5 = i47 * sqrt2;
                    r5si7mvn17.UgSSdblux(v9PYFr2V.wG8XtF((float) Math.cos(d5), sqrt3, UhKhm3qDn25, whjgU2), UgSSdblux2 - (f54 * UhKhm3qDn25), whjgU2, UgSSdblux2);
                    r5si7mvn17.efpUr = ((float) Math.sin(d5)) * sqrt3 * UhKhm3qDn25;
                    if (wZgCypW) {
                        i5 = K9OlLG8;
                        f14 = UhKhm3qDn25;
                        r5si7mvn17.HFMOOd6dn(vnhhF08tq(IlzY9q(((float) Math.atan2((-((float) Math.cos(d5))) * sqrt3, (-((float) Math.sin(d5))) * sqrt3)) / 0.017453292f), krCyMP(((float) Math.asin(EffectDef_p54LN8d.j8bBm6Bc(-f54, -1.0f, f18))) / 0.017453292f)));
                    } else {
                        i5 = K9OlLG8;
                        f14 = UhKhm3qDn25;
                    }
                    arrayList14.add(r5si7mvn17);
                    i47++;
                    K9OlLG8 = i5;
                    UhKhm3qDn25 = f14;
                    map8 = map13;
                    tXEfk34 = tXEfk37;
                    f18 = 1.0f;
                }
                map2 = map8;
                str2 = r44;
                map = map6;
                tXEfk3 = tXEfk34;
                list = arrayList14;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list7222222222222 = list;
                Dg554EJZ dg554EJZ222222222222 = new Dg554EJZ(list7222222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list7222222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq222222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj2222222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj2222222222222 != 9) {
                }
                float whjgU3222222222222 = naqqfti9.whjgU();
                float UgSSdblux3222222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i19222222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn7222222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn8222222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn9222222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn10222222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size4222222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list8222222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list8222222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ222222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap22222222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i2322222222222222 = -1;
                int i2422222222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList622222222222222 = arrayList3;
                size2 = arrayList622222222222222.size();
                i8btPwT5k = r44;
                int i2622222222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size722222222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ222222222222;
            case 10:
                int K9OlLG9 = K9OlLG(num, i10, tXEfk34, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "count", 8.0f)));
                float UhKhm3qDn26 = UhKhm3qDn(map7, "radius", 300.0f);
                float UhKhm3qDn27 = UhKhm3qDn(map7, "helixTurns", 3.0f);
                float UhKhm3qDn28 = UhKhm3qDn(map7, "helixHeight", 600.0f);
                ArrayList arrayList15 = new ArrayList(K9OlLG9);
                int i48 = 0;
                while (i48 < K9OlLG9) {
                    float f55 = K9OlLG9 > 1 ? i48 / (K9OlLG9 - 1.0f) : TimelineKeyframeEngine.ezDzCv6;
                    r5si7mVN r5si7mvn18 = new r5si7mVN(i48);
                    int i49 = K9OlLG9;
                    float f56 = UhKhm3qDn26;
                    double d6 = f55 * UhKhm3qDn27 * 2.0f * 3.1415927f;
                    r5si7mvn18.UgSSdblux((((float) Math.cos(d6)) * f56) + whjgU2, v9PYFr2V.whjgU(f55, 0.5f, UhKhm3qDn28, UgSSdblux2), whjgU2, UgSSdblux2);
                    r5si7mvn18.efpUr = ((float) Math.sin(d6)) * f56;
                    if (wZgCypW) {
                        r5si7mvn18.HFMOOd6dn(IlzY9q(((float) Math.atan2(-((float) Math.cos(d6)), -((float) Math.sin(d6)))) / 0.017453292f));
                    }
                    arrayList15.add(r5si7mvn18);
                    i48++;
                    K9OlLG9 = i49;
                    UhKhm3qDn26 = f56;
                }
                str2 = r44;
                map = map6;
                map2 = map8;
                tXEfk3 = tXEfk34;
                list = arrayList15;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list72222222222222 = list;
                Dg554EJZ dg554EJZ2222222222222 = new Dg554EJZ(list72222222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list72222222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq2222222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj22222222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj22222222222222 != 9) {
                }
                float whjgU32222222222222 = naqqfti9.whjgU();
                float UgSSdblux32222222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i192222222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn72222222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn82222222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn92222222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn102222222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size42222222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list82222222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list82222222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ2222222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap222222222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i23222222222222222 = -1;
                int i24222222222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList6222222222222222 = arrayList3;
                size2 = arrayList6222222222222222.size();
                i8btPwT5k = r44;
                int i26222222222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size7222222222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ2222222222222;
            case 11:
                int JYycKj8 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "columns", 5.0f));
                if (JYycKj8 < 1) {
                    JYycKj8 = 1;
                }
                int JYycKj9 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "rows", 5.0f));
                if (JYycKj9 < 1) {
                    JYycKj9 = 1;
                }
                int JYycKj10 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map7, "layers", 3.0f));
                if (JYycKj10 < 1) {
                    JYycKj10 = 1;
                }
                long j = JYycKj10 * JYycKj9 * JYycKj8;
                int i50 = JYycKj10;
                long j2 = i10;
                int DataModel_i51 = JYycKj9;
                if (j > j2) {
                    tXEfk34.ADIKda = true;
                }
                if (j > j2) {
                    j = j2;
                }
                int UI_i52 = (int) j;
                float UhKhm3qDn29 = UhKhm3qDn(map7, "cellX", 150.0f);
                float UhKhm3qDn30 = UhKhm3qDn(map7, "cellY", 150.0f);
                float UhKhm3qDn31 = UhKhm3qDn(map7, "cellZ", 150.0f);
                ArrayList arrayList16 = new ArrayList(UI_i52);
                int i53 = 0;
                while (i53 < UI_i52) {
                    float f57 = UhKhm3qDn31;
                    r5si7mVN r5si7mvn19 = new r5si7mVN(i53);
                    r5si7mvn19.UgSSdblux((((i53 % JYycKj8) - ((r19 - 1) / 2.0f)) * UhKhm3qDn29) + whjgU2, ((((i53 / JYycKj8) % DataModel_i51) - ((DataModel_i51 - 1) / 2.0f)) * UhKhm3qDn30) + UgSSdblux2, whjgU2, UgSSdblux2);
                    r5si7mvn19.efpUr = ((i53 / (JYycKj8 * DataModel_i51)) - ((i50 - 1) / 2.0f)) * f57;
                    arrayList16.add(r5si7mvn19);
                    i53++;
                    UhKhm3qDn31 = f57;
                    JYycKj8 = JYycKj8;
                    UI_i52 = UI_i52;
                }
                str2 = r44;
                map = map6;
                map2 = map8;
                tXEfk3 = tXEfk34;
                list = arrayList16;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list722222222222222 = list;
                Dg554EJZ dg554EJZ22222222222222 = new Dg554EJZ(list722222222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list722222222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq22222222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj222222222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj222222222222222 != 9) {
                }
                float whjgU322222222222222 = naqqfti9.whjgU();
                float UgSSdblux322222222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i1922222222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn722222222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn822222222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn922222222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn1022222222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size422222222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list822222222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list822222222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ22222222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap2222222222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i232222222222222222 = -1;
                int i242222222222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList62222222222222222 = arrayList3;
                size2 = arrayList62222222222222222.size();
                i8btPwT5k = r44;
                int i262222222222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size72222222222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ22222222222222;
            default:
                list = Timeline_xc1.LjzdkTaiR(new r5si7mVN(0));
                str2 = r44;
                map = map6;
                map2 = map8;
                tXEfk3 = tXEfk34;
                f = whjgU2;
                f2 = UgSSdblux2;
                str = str5;
                f6 = 0.5f;
                it = list.iterator();
                while (it.hasNext()) {
                }
                List list7222222222222222 = list;
                Dg554EJZ dg554EJZ222222222222222 = new Dg554EJZ(list7222222222222222, tXEfk3.ADIKda, str2, UhKhm3qDn(map7, "fillThreshold", f6), JYycKj, iSrlW8ZYG.ADIKda);
                list2 = list7222222222222222;
                map3 = map2;
                UhKhm3qDn = UhKhm3qDn(map3, "turnX", TimelineKeyframeEngine.ezDzCv6);
                UhKhm3qDn2 = UhKhm3qDn(map3, "turnY", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                }
                float[] vnhhF08tq222222222222222 = vnhhF08tq(IlzY9q(UhKhm3qDn2), krCyMP(UhKhm3qDn));
                int JYycKj2222222222222222 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "layout", 2.0f));
                if (JYycKj2222222222222222 != 9) {
                }
                float whjgU3222222222222222 = naqqfti9.whjgU();
                float UgSSdblux3222222222222222 = naqqfti9.UgSSdblux();
                while (UI_r6.hasNext()) {
                }
                int i19222222222222222 = 7;
                UhKhm3qDn3 = UhKhm3qDn(map3, "startScale", 1.0f);
                float UhKhm3qDn7222222222222222 = UhKhm3qDn(map3, "endScale", 1.0f);
                float UhKhm3qDn8222222222222222 = UhKhm3qDn(map3, "startOpacity", 1.0f);
                float UhKhm3qDn9222222222222222 = UhKhm3qDn(map3, "endOpacity", 1.0f);
                float UhKhm3qDn10222222222222222 = UhKhm3qDn(map3, "twist", TimelineKeyframeEngine.ezDzCv6);
                if (UhKhm3qDn3 != 1.0f) {
                }
                if (ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rampBy", TimelineKeyframeEngine.ezDzCv6)) != 1) {
                }
                int size4222222222222222 = list2.size();
                if (Ads_z) {
                }
                map4 = map3;
                list3 = list2;
                while (r8.hasNext()) {
                }
                List list8222222222222222 = JmgJQgjg.HFMOOd6dn;
                arrayList = new ArrayList();
                it2 = list8222222222222222.iterator();
                while (it2.hasNext()) {
                }
                dg554EJZ222222222222222.UgSSdblux = arrayList;
                if (!arrayList.isEmpty()) {
                }
                naqqfti92 = naqqfti9;
                LinkedHashMap linkedHashMap22222222222222222 = new LinkedHashMap();
                size = arrayList3.size();
                int i2322222222222222222 = -1;
                int i2422222222222222222 = 0;
                i6 = 0;
                while (i6 < size) {
                }
                ArrayList arrayList622222222222222222 = arrayList3;
                size2 = arrayList622222222222222222.size();
                i8btPwT5k = r44;
                int i2622222222222222222 = 0;
                i7 = 0;
                while (i7 < size2) {
                }
                list4 = list3;
                map5 = map4;
                UhKhm3qDn4 = UhKhm3qDn(map5, "timeOffset", TimelineKeyframeEngine.ezDzCv6);
                int size722222222222222222 = list4.size();
                if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                }
                return dg554EJZ222222222222222;
        }
    }

    public static List WfEYtijf(long j) {
        Integer valueOf = Integer.valueOf(Parser.ARGC_LIMIT);
        if (j <= 229376) {
            return Timeline_xc1.LjzdkTaiR(new DataModel_yluye(0L, Integer.valueOf((int) j)));
        }
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new DataModel_yluye(0L, valueOf));
        for (int i = 1; i < 7; i++) {
            arrayList.add(new DataModel_yluye(Long.valueOf((i * j) / 7), 16384));
        }
        arrayList.add(new DataModel_yluye(Long.valueOf(j - 65536), valueOf));
        return arrayList;
    }

    public static final String YjE2wtb2(zSwqAfXe zswqafxe) {
        String ETXmI;
        Map map = zSwqAfXe.whjgU;
        Class cls = zswqafxe.f6rOkeW;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String ETXmI2 = EffectDef_lr.ETXmI(cls.getName());
            return ETXmI2 == null ? cls.getCanonicalName() : ETXmI2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (ETXmI = EffectDef_lr.ETXmI(componentType.getName())) != null) {
            str = ETXmI.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0335  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e4yVz14B bZnQgG(Timeline_CIEeezFy cIEeezFy) {
        Map map;
        boolean Ads_z;
        boolean z2;
        lHeGSFXII lhegsfxii;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        boolean z6;
        lHeGSFXII lhegsfxii2;
        float f;
        boolean z7;
        ArrayList arrayList;
        boolean z8;
        boolean z9;
        int size;
        int i;
        boolean z10;
        boolean z11;
        FLGIkr fLGIkr;
        boolean z12;
        boolean z13;
        List<l7wYZH> list;
        nyPG7 nypg7;
        Timeline_CIEeezFy cIEeezFy2 = cIEeezFy;
        cIEeezFy2.getClass();
        Map map2 = cIEeezFy2.yzolvGg;
        Map map3 = cIEeezFy2.efpUr;
        List list2 = cIEeezFy2.f6rOkeW;
        int i2 = 10;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list2) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            wrznDVW wrzndvw = (wrznDVW) obj2;
            int i3 = 0;
            while (wrzndvw != null) {
                int i4 = i3 + 1;
                if (i3 >= 64) {
                    break;
                }
                if (EffectDef_kpF3wsvz.efpUr(map2.get(wrzndvw.f6rOkeW), Boolean.FALSE)) {
                    break;
                }
                String str = wrzndvw.AAWjF6fH;
                wrzndvw = str != null ? (wrznDVW) linkedHashMap.get(str) : null;
                i3 = i4;
            }
            arrayList2.add(obj2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            linkedHashSet.add(((wrznDVW) obj3).f6rOkeW);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(map3.size()));
        Iterator it = map3.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list3 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list3) {
                if (((HyAptSK) obj4).ezDzCv6) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, i2));
            int i6 = 0;
            for (int size3 = arrayList3.size(); i6 < size3; size3 = size3) {
                Object obj5 = arrayList3.get(i6);
                i6++;
                HyAptSK hyAptSK = (HyAptSK) obj5;
                arrayList4.add(new Xke4AdRM(hyAptSK.whjgU, null, LQieKsISC.ADIKda, hyAptSK.l844Z));
                it = it;
            }
            linkedHashMap2.put(key, arrayList4);
            i2 = 10;
        }
        Collection values = linkedHashMap2.values();
        boolean z14 = values instanceof Collection;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (!z14 || !values.isEmpty()) {
            Iterator it2 = values.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (!EffectDef_sZJ9jWcP.v1apS((List) it2.next()).isEmpty()) {
                    Set veVFw0SX = BVWVeKmIb.veVFw0SX(EffectDef_sZJ9jWcP.pCMOplmOO(list2, linkedHashMap2).f6rOkeW);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : list2) {
                        if (((wrznDVW) obj6).AAWjF6fH != null) {
                            arrayList5.add(obj6);
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    int size4 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size4) {
                        Object obj7 = arrayList5.get(i7);
                        i7++;
                        String str2 = ((wrznDVW) obj7).AAWjF6fH;
                        Object obj8 = linkedHashMap3.get(str2);
                        if (obj8 == null) {
                            obj8 = lwH0w.rj2oTU(str2, linkedHashMap3);
                        }
                        ((List) obj8).add(obj7);
                    }
                    JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7(linkedHashSet);
                    while (!jAvXTOIr7.isEmpty()) {
                        List list4 = (List) linkedHashMap2.get(jAvXTOIr7.removeFirst());
                        if (list4 == null) {
                            list4 = isrlw8zyg;
                        }
                        for (String str3 : EffectDef_sZJ9jWcP.v1apS(list4)) {
                            if (veVFw0SX.contains(str3)) {
                                if (EffectDef_sZJ9jWcP.O6GpiiET((wrznDVW) linkedHashMap.get(str3))) {
                                    Iterator it3 = EffectDef_sZJ9jWcP.HFMOOd6dn(str3, list2).iterator();
                                    while (it3.hasNext()) {
                                        String str4 = ((wrznDVW) it3.next()).f6rOkeW;
                                        if (!EffectDef_kpF3wsvz.efpUr(map2.get(str4), Boolean.FALSE)) {
                                            if (linkedHashSet.add(str4)) {
                                                jAvXTOIr7.addLast(str4);
                                            }
                                            u7AVZt5(linkedHashMap3, cIEeezFy2, linkedHashSet, jAvXTOIr7, str4);
                                        }
                                    }
                                } else {
                                    if (linkedHashSet.add(str3)) {
                                        jAvXTOIr7.addLast(str3);
                                    }
                                    wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get(str3);
                                    if ((wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null) instanceof WqvhZ9) {
                                        u7AVZt5(linkedHashMap3, cIEeezFy2, linkedHashSet, jAvXTOIr7, str3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList6 = new ArrayList();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        Iterator it4 = list2.iterator();
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        while (it4.hasNext()) {
            wrznDVW wrzndvw3 = (wrznDVW) it4.next();
            Iterator it5 = it4;
            String str5 = wrzndvw3.f6rOkeW;
            iSrlW8ZYG isrlw8zyg2 = isrlw8zyg;
            BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
            boolean contains = linkedHashSet.contains(str5);
            LinkedHashSet linkedHashSet5 = linkedHashSet;
            if (contains) {
                List<HyAptSK> list5 = (List) map3.get(str5);
                if (list5 == null) {
                    list5 = isrlw8zyg2;
                }
                if (!list5.isEmpty()) {
                    for (HyAptSK hyAptSK2 : list5) {
                        JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                        if (JmgJQgjg.ADIKda(hyAptSK2.whjgU)) {
                            ArrayList wZgCypW = EffectShapeDefinitions.wZgCypW(list5);
                            map = map3;
                            arrayList = new ArrayList();
                            z8 = z15;
                            int Ads_i8 = 0;
                            for (Object obj9 : list5) {
                                boolean z20 = z16;
                                int UI_i9 = Ads_i8 + 1;
                                if (Ads_i8 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                boolean z21 = z17;
                                if (((HyAptSK) obj9).ezDzCv6 && wZgCypW.get(Ads_i8) != IVy471p.QVd7WzeM) {
                                    arrayList.add(obj9);
                                }
                                Ads_i8 = UI_i9;
                                z16 = z20;
                                z17 = z21;
                            }
                            Ads_z = z16;
                            z9 = z17;
                            lhegsfxii = null;
                            size = arrayList.size();
                            boolean z22 = false;
                            i = 0;
                            while (i < size) {
                                Object obj10 = arrayList.get(i);
                                i++;
                                Set set = f60d5.f6rOkeW;
                                String str6 = ((HyAptSK) obj10).whjgU;
                                if (f60d5.f6rOkeW(str6)) {
                                    linkedHashSet3.add(str6);
                                } else if (f60d5.whjgU(str6)) {
                                    linkedHashSet4.add(str6);
                                }
                                z22 = true;
                            }
                            DataModel_eQlr9C eqlr9c = pE6DD.f6rOkeW;
                            if (bR5hKZl9 instanceof Qcmk62) {
                                z10 = z22;
                                z15 = z8;
                            } else {
                                z10 = true;
                                z15 = true;
                            }
                            z11 = bR5hKZl9 instanceof FLGIkr;
                            fLGIkr = !z11 ? (FLGIkr) bR5hKZl9 : lhegsfxii;
                            if (fLGIkr == 0 && (nypg7 = fLGIkr.ADIKda) != null && nypg7.whjgU) {
                                z10 = true;
                                z12 = true;
                            } else {
                                z12 = z9;
                            }
                            if (z11 && ((list = wrzndvw3.wZgCypW) == null || !list.isEmpty())) {
                                for (l7wYZH l7wyzh : list) {
                                    boolean z23 = z10;
                                    if (l7wyzh.pCMOplmOO != null && l7wyzh.ezDzCv6()) {
                                        z18 = true;
                                        z13 = true;
                                        break;
                                    }
                                    z10 = z23;
                                }
                            }
                            z13 = z10;
                            z2 = z12;
                            if (EffectDef_VVuLd.rDKpR1(wrzndvw3)) {
                                z3 = z13;
                            } else {
                                z3 = true;
                                z19 = true;
                            }
                        }
                    }
                }
                map = map3;
                z8 = z15;
                Ads_z = z16;
                z9 = z17;
                lhegsfxii = null;
                arrayList = new ArrayList();
                for (Object obj11 : list5) {
                    if (((HyAptSK) obj11).ezDzCv6) {
                        arrayList.add(obj11);
                    }
                }
                size = arrayList.size();
                boolean z222 = false;
                i = 0;
                while (i < size) {
                }
                DataModel_eQlr9C eqlr9c2 = pE6DD.f6rOkeW;
                if (bR5hKZl9 instanceof Qcmk62) {
                }
                z11 = bR5hKZl9 instanceof FLGIkr;
                if (!z11) {
                }
                if (fLGIkr == 0) {
                }
                z12 = z9;
                if (z11) {
                    while (r8.hasNext()) {
                    }
                }
                z13 = z10;
                z2 = z12;
                if (EffectDef_VVuLd.rDKpR1(wrzndvw3)) {
                }
            } else {
                map = map3;
                Ads_z = z16;
                z2 = z17;
                lhegsfxii = null;
                z3 = false;
            }
            boolean z24 = bR5hKZl9 instanceof FLGIkr;
            if (z24) {
                FLGIkr fLGIkr2 = (FLGIkr) bR5hKZl9;
                Ads_z4 = z15;
                z5 = z3;
                z6 = z18;
                lhegsfxii2 = new lHeGSFXII(fLGIkr2.l844Z, fLGIkr2.UgSSdblux);
            } else {
                Ads_z4 = z15;
                z5 = z3;
                z6 = z18;
                if (bR5hKZl9 instanceof hXQHzPE1) {
                    hXQHzPE1 hxqhzpe1 = (hXQHzPE1) bR5hKZl9;
                    lhegsfxii2 = new lHeGSFXII(hxqhzpe1.ezDzCv6, hxqhzpe1.l844Z);
                } else {
                    lhegsfxii2 = lhegsfxii;
                }
            }
            if ((lhegsfxii2 != null || Timeline_an1.v1apS(wrzndvw3) != null) && (contains || z24)) {
                List list6 = (List) cIEeezFy2.ezDzCv6("time:remap").get(str5);
                if (list6 == null) {
                    list6 = isrlw8zyg2;
                }
                if (list6.size() >= 2) {
                    List pKfbhz1 = BVWVeKmIb.pKfbhz1(list6, new H6eEapd(28));
                    long j = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).AAWjF6fH;
                    long j2 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(pKfbhz1)).AAWjF6fH - j;
                    if (j2 >= 20) {
                        float f2 = 1.0f;
                        if (pKfbhz1.size() < 2) {
                            f = TimelineKeyframeEngine.ezDzCv6;
                        } else {
                            long j3 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(pKfbhz1)).AAWjF6fH;
                            Object K54fJgGL = BVWVeKmIb.K54fJgGL(pKfbhz1);
                            f = TimelineKeyframeEngine.ezDzCv6;
                            float f3 = j3 - ((AXn6vn2N) K54fJgGL).AAWjF6fH;
                            if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                                float f4 = (((AXn6vn2N) BVWVeKmIb.Kw4VCW3(pKfbhz1)).QVd7WzeM - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).QVd7WzeM) / f3;
                                if (Math.abs(f4) <= Float.MAX_VALUE) {
                                    f2 = f4;
                                }
                            }
                        }
                        float max = Math.max(Math.abs(f2) * 0.03f, 0.02f);
                        long j4 = j2 / 10;
                        int i10 = (int) (j4 > 400 ? 400L : j4);
                        float lfEweIeJ = DepthMeshTextureRenderer.lfEweIeJ(pKfbhz1, j, ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).QVd7WzeM);
                        int i11 = 1;
                        if (1 <= i10) {
                            long j5 = j;
                            float f5 = lfEweIeJ;
                            while (true) {
                                long j6 = ((i11 * j2) / i10) + j5;
                                float f6 = f5;
                                f5 = DepthMeshTextureRenderer.lfEweIeJ(pKfbhz1, j6, ((AXn6vn2N) BVWVeKmIb.K54fJgGL(pKfbhz1)).QVd7WzeM);
                                float UI_f7 = j6 - j5;
                                if (UI_f7 > f && Math.abs(((f5 - f6) / UI_f7) - f2) > max) {
                                    z7 = true;
                                    z16 = true;
                                    break;
                                }
                                if (i11 == i10) {
                                    break;
                                }
                                i11++;
                                j5 = j6;
                            }
                        }
                    }
                }
            }
            z7 = z5;
            z16 = Ads_z;
            if (z7) {
                linkedHashSet2.add(str5);
            }
            cIEeezFy2 = cIEeezFy;
            it4 = it5;
            isrlw8zyg = isrlw8zyg2;
            linkedHashSet = linkedHashSet5;
            z15 = Ads_z4;
            map3 = map;
            z18 = z6;
            z17 = z2;
        }
        boolean z25 = z15;
        boolean z26 = z16;
        boolean z27 = z17;
        if (!linkedHashSet2.isEmpty()) {
            int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
            if (ABtCvv2 < 16) {
                ABtCvv2 = 16;
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv2);
            for (Object obj12 : list2) {
                linkedHashMap4.put(((wrznDVW) obj12).f6rOkeW, obj12);
            }
            Iterator it6 = BVWVeKmIb.ChGta(linkedHashSet2).iterator();
            while (it6.hasNext()) {
                wrznDVW wrzndvw4 = (wrznDVW) linkedHashMap4.get((String) it6.next());
                String str7 = wrzndvw4 != null ? wrzndvw4.AAWjF6fH : null;
                int i12 = 0;
                while (str7 != null) {
                    int i13 = i12 + 1;
                    if (i12 < 64) {
                        linkedHashSet2.add(str7);
                        wrznDVW wrzndvw5 = (wrznDVW) linkedHashMap4.get(str7);
                        str7 = wrzndvw5 != null ? wrzndvw5.AAWjF6fH : null;
                        i12 = i13;
                    }
                }
            }
        }
        ArrayList arrayList7 = EffectDef_X5eGk7w.VqSO4Lt;
        ArrayList arrayList8 = new ArrayList();
        int size5 = arrayList7.size();
        int i14 = 0;
        while (i14 < size5) {
            Object obj13 = arrayList7.get(i14);
            i14++;
            if (linkedHashSet3.contains(((ObpsH) obj13).f6rOkeW)) {
                arrayList8.add(obj13);
            }
        }
        int size6 = arrayList8.size();
        int i15 = 0;
        while (i15 < size6) {
            Object obj14 = arrayList8.get(i15);
            i15++;
            arrayList6.add(new vXvSt(((ObpsH) obj14).f6rOkeW));
        }
        ArrayList f6rOkeW2 = t1WXl4G.whjgU.f6rOkeW();
        ArrayList arrayList9 = new ArrayList();
        int size7 = f6rOkeW2.size();
        int i16 = 0;
        while (i16 < size7) {
            Object obj15 = f6rOkeW2.get(i16);
            i16++;
            if (linkedHashSet4.contains(((ObpsH) obj15).f6rOkeW)) {
                arrayList9.add(obj15);
            }
        }
        int size8 = arrayList9.size();
        int i17 = 0;
        while (i17 < size8) {
            Object obj16 = arrayList9.get(i17);
            i17++;
            arrayList6.add(new hk8TKCX(((ObpsH) obj16).f6rOkeW));
        }
        if (z25) {
            arrayList6.add(XDNimG.f6rOkeW);
        }
        if (z26) {
            arrayList6.add(xp6ZNAK.f6rOkeW);
        }
        if (z27) {
            arrayList6.add(flwdoWR4j.f6rOkeW);
        }
        if (z18) {
            arrayList6.add(r9oYcSiKY.f6rOkeW);
        }
        if (z19) {
            arrayList6.add(ET5adrz6.f6rOkeW);
        }
        return new e4yVz14B(arrayList6, linkedHashSet2);
    }

    public static float[] efpUr(FLai6z fLai6z) {
        float[] fArr = fLai6z.VqSO4Lt;
        return fArr == null ? new float[]{fLai6z.f6rOkeW, fLai6z.whjgU, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fLai6z.ezDzCv6, fLai6z.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, fLai6z.l844Z, fLai6z.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f} : fArr;
    }

    public static final void ezDzCv6(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(-914871370);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            EffectDef_gFtJR2g0.ezDzCv6(RyRPy.LyrUgTu.f6rOkeW(bf7HG.ADIKda), EffectDef_dw.ul9uLJUM, a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new kqX6QuKU(i, 7);
        }
    }

    public static final void f6rOkeW(final Model3D_eCfmV ecfmv, final Map map, final PvWW9H pvWW9H, final Rm7UYhg rm7UYhg, final float f, final String str, final String str2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        rm7UYhg.getClass();
        xxxbs8.getClass();
        a9wpCYS.tGbU5au(1633994447);
        int i2 = i | (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS.ADIKda(map) ? 32 : 16) | (a9wpCYS.ADIKda(pvWW9H) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(rm7UYhg) ? 2048 : 1024) | (a9wpCYS.ul9uLJUM(f) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(str) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(str2) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean ADIKda2 = ((i2 & 7168) == 2048) | a9wpCYS.ADIKda(ecfmv) | a9wpCYS.ADIKda(pvWW9H) | ((57344 & i2) == 16384) | ((3670016 & i2) == 1048576) | a9wpCYS.ADIKda(map) | ((i2 & 458752) == 131072);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                Graphics_szUOpf szuopf = new Graphics_szUOpf(ecfmv, pvWW9H, rm7UYhg, f, map, str2, str, 3);
                a9wpCYS.IlzY9q(szuopf);
                NypfFTf = szuopf;
            }
            xxxbs82 = xxxbs8;
            EffectDef_wUzRf.f6rOkeW(xxxbs82, (dLG4I) NypfFTf, a9wpCYS, 6);
        } else {
            xxxbs82 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(map, pvWW9H, rm7UYhg, f, str, str2, xxxbs82, i) { // from class: rhfbmCU
                public final /* synthetic */ Map AAWjF6fH;
                public final /* synthetic */ Rm7UYhg ETXmI;
                public final /* synthetic */ xxxBs8 K9OlLG;
                public final /* synthetic */ String LyrUgTu;
                public final /* synthetic */ PvWW9H QVd7WzeM;
                public final /* synthetic */ String wZgCypW;
                public final /* synthetic */ float yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12582913);
                    Timeline_lw0.f6rOkeW(Model3D_eCfmV.this, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, (PoseTrack_A9wpCYS) obj, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static float j8bBm6Bc(int i, int i2, int i3) {
        int i4 = (i3 * (-1028477379)) + (i2 * 668265263) + (i * 374761393);
        int i5 = ((i4 >>> 13) ^ i4) * 1274126177;
        return ((i5 ^ (i5 >>> 16)) >>> 8) / 1.6777216E7f;
    }

    public static ArrayList jFnKp(float[] fArr, float f, int i, OeH2scV0n oeH2scV0n) {
        char c = 2;
        float f2 = fArr[2] - fArr[0];
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        float f3 = fArr[3] - fArr[1];
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        float f4 = f < 2.0f ? 2.0f : f;
        if (((f3 / (f4 * 0.866f)) + 1.0f) * ((f2 / f4) + 1.0f) > i) {
            f4 *= ((float) Math.sqrt(UI_r6 / r2)) * 1.02f;
            oeH2scV0n.f6rOkeW();
        }
        ArrayList arrayList = new ArrayList();
        float f5 = (0.433f * f4) + fArr[1];
        int i2 = 0;
        while (f5 < fArr[3] && arrayList.size() < i) {
            float f6 = f4 / 2.0f;
            float UI_f7 = fArr[0] + f6;
            if (i2 % 2 != 1) {
                f6 = TimelineKeyframeEngine.ezDzCv6;
            }
            float f8 = UI_f7 + f6;
            int i3 = 0;
            while (f8 < fArr[c] && arrayList.size() < i) {
                int i4 = (i3 * 977) + i2;
                arrayList.add(new DataModel_yluye(Float.valueOf(((j8bBm6Bc(i4, 11, 0) - 0.5f) * f4 * 0.35f) + f8), Float.valueOf(((j8bBm6Bc(i4, 12, 0) - 0.5f) * f4 * 0.35f) + f5)));
                f8 += f4;
                i3++;
                c = 2;
            }
            f5 += f4 * 0.866f;
            i2++;
            c = 2;
        }
        return arrayList;
    }

    public static void kYyJL6z(Xke4AdRM xke4AdRM, List list) {
        Map map;
        ArrayList arrayList;
        int i;
        int i2;
        float f;
        DataModel_yluye yluyeVar;
        Map map2;
        ArrayList arrayList2;
        int i3;
        Long rDKpR1;
        float[] fArr;
        Map map3 = xke4AdRM.whjgU;
        pv pvVar = vjHMP.f6rOkeW;
        EuSnp ul9uLJUM2 = vjHMP.ul9uLJUM(vjHMP.l844Z(xke4AdRM.ul9uLJUM), wZgCypW("header", map3));
        ArrayList arrayList3 = ul9uLJUM2.whjgU;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "rowOffset", TimelineKeyframeEngine.ezDzCv6));
        if (JYycKj < 0) {
            JYycKj = 0;
        }
        boolean wZgCypW = wZgCypW("useRows", map3);
        int i4 = 1;
        int i5 = 1;
        while (i5 < 5) {
            int JYycKj2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, lwH0w.ADIKda(i5, "m", "Column"), i5 == i4 ? 2 : 0));
            if (JYycKj2 <= 0 || JYycKj2 > ul9uLJUM2.f6rOkeW.size()) {
                map = map3;
                arrayList = arrayList3;
                i = JYycKj;
                i2 = i4;
            } else {
                int JYycKj3 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map3, "m" + i5 + "Target", f2));
                float UhKhm3qDn = UhKhm3qDn(map3, "m" + i5 + "Min", f2);
                float UhKhm3qDn2 = UhKhm3qDn(map3, "m" + i5 + "Max", 1.0f);
                StringBuilder sb = new StringBuilder("m");
                sb.append(i5);
                i2 = i4;
                sb.append("Auto");
                if (UhKhm3qDn(map3, sb.toString(), 1.0f) >= 0.5f) {
                    int size = arrayList3.size();
                    float f3 = Float.MAX_VALUE;
                    float f4 = -3.4028235E38f;
                    int i6 = 0;
                    f = 0.5f;
                    for (int i7 = 0; i7 < size; i7++) {
                        Float f6rOkeW2 = ul9uLJUM2.f6rOkeW(i7, JYycKj2);
                        if (f6rOkeW2 != null) {
                            float floatValue = f6rOkeW2.floatValue();
                            if (floatValue < f3) {
                                f3 = floatValue;
                            }
                            if (floatValue > f4) {
                                f4 = floatValue;
                            }
                            i6 = i2;
                        }
                    }
                    yluyeVar = i6 != 0 ? new DataModel_yluye(Float.valueOf(f3), Float.valueOf(f4)) : null;
                    if (yluyeVar == null) {
                        yluyeVar = new DataModel_yluye(Float.valueOf(f2), Float.valueOf(1.0f));
                    }
                } else {
                    f = 0.5f;
                    yluyeVar = new DataModel_yluye(Float.valueOf(UhKhm3qDn(map3, "m" + i5 + "InMin", f2)), Float.valueOf(UhKhm3qDn(map3, "m" + i5 + "InMax", 100.0f)));
                }
                float floatValue2 = ((Number) yluyeVar.ADIKda).floatValue();
                float floatValue3 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    r5si7mVN r5si7mvn = (r5si7mVN) it.next();
                    int Ads_i8 = r5si7mvn.f6rOkeW + JYycKj;
                    if (JYycKj3 == 9) {
                        List list2 = (List) BVWVeKmIb.rhcemTaC(arrayList3, Ads_i8);
                        String str = list2 != null ? (String) BVWVeKmIb.rhcemTaC(list2, JYycKj2 - 1) : null;
                        if (str != null) {
                            pv pvVar2 = vjHMP.f6rOkeW;
                            String IlzY9q = FrFCZD.IlzY9q(FrFCZD.KGq6Kc274(str).toString(), "#");
                            map2 = map3;
                            if (IlzY9q.length() == 3) {
                                ArrayList arrayList4 = new ArrayList(IlzY9q.length());
                                int UI_i9 = 0;
                                arrayList2 = arrayList3;
                                while (UI_i9 < IlzY9q.length()) {
                                    char charAt = IlzY9q.charAt(UI_i9);
                                    int i10 = UI_i9;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(charAt);
                                    sb2.append(charAt);
                                    arrayList4.add(sb2.toString());
                                    UI_i9 = i10 + 1;
                                }
                                IlzY9q = BVWVeKmIb.RB9Whqf(arrayList4, "", null, null, null, 62);
                            } else {
                                arrayList2 = arrayList3;
                            }
                            if ((IlzY9q.length() == 6 || IlzY9q.length() == 8) && (rDKpR1 = IfHYK.rDKpR1(16, FrFCZD.DVehOvVpO(6, IlzY9q))) != null) {
                                long longValue = rDKpR1.longValue();
                                i3 = JYycKj;
                                fArr = new float[3];
                                fArr[0] = ((longValue >> 16) & 255) / 255.0f;
                                fArr[i2] = ((longValue >> 8) & 255) / 255.0f;
                                fArr[2] = (longValue & 255) / 255.0f;
                            } else {
                                i3 = JYycKj;
                                fArr = null;
                            }
                            if (fArr != null) {
                                r5si7mvn.pCMOplmOO(fArr[0], fArr[i2], fArr[2], 1.0f, 1);
                            }
                        } else {
                            map2 = map3;
                            arrayList2 = arrayList3;
                            i3 = JYycKj;
                        }
                    } else {
                        map2 = map3;
                        arrayList2 = arrayList3;
                        i3 = JYycKj;
                        Float f6rOkeW3 = ul9uLJUM2.f6rOkeW(Ads_i8, JYycKj2);
                        if (f6rOkeW3 != null) {
                            float floatValue4 = f6rOkeW3.floatValue();
                            if (JYycKj3 != 10) {
                                float f5 = floatValue3 - floatValue2;
                                float DeqBrqJkz = DeqBrqJkz(UhKhm3qDn, UhKhm3qDn2, Math.abs(f5) > 1.0E-9f ? (floatValue4 - floatValue2) / f5 : 1.0f);
                                switch (JYycKj3) {
                                    case 0:
                                        r5si7mvn.yzolvGg *= DeqBrqJkz;
                                        break;
                                    case 1:
                                        r5si7mvn.u7AVZt5 *= DeqBrqJkz;
                                        break;
                                    case 2:
                                        r5si7mvn.nccOKIk2y *= DeqBrqJkz;
                                        break;
                                    case 3:
                                        r5si7mvn.AAWjF6fH += DeqBrqJkz;
                                        break;
                                    case 4:
                                        r5si7mvn.QVd7WzeM += DeqBrqJkz;
                                        break;
                                    case 5:
                                        r5si7mvn.wG8XtF += DeqBrqJkz;
                                        break;
                                    case 6:
                                        r5si7mvn.ETXmI += DeqBrqJkz;
                                        break;
                                    case 7:
                                        r5si7mvn.LyrUgTu = rGxYDgGQl(DeqBrqJkz) * r5si7mvn.LyrUgTu;
                                        break;
                                    case 8:
                                        r5si7mvn.kYyJL6z += DeqBrqJkz;
                                        break;
                                }
                            } else if (floatValue4 >= f) {
                                r5si7mvn.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
                                r5si7mvn.kYyJL6z = TimelineKeyframeEngine.ezDzCv6;
                            }
                        }
                    }
                    JYycKj = i3;
                    map3 = map2;
                    arrayList3 = arrayList2;
                }
                map = map3;
                arrayList = arrayList3;
                i = JYycKj;
            }
            i5++;
            JYycKj = i;
            i4 = i2;
            map3 = map;
            arrayList3 = arrayList;
            f2 = TimelineKeyframeEngine.ezDzCv6;
        }
        ArrayList arrayList5 = arrayList3;
        int i11 = JYycKj;
        if (!wZgCypW || arrayList5.size() <= 0) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            r5si7mVN r5si7mvn2 = (r5si7mVN) it2.next();
            if (r5si7mvn2.f6rOkeW + i11 >= arrayList5.size()) {
                r5si7mvn2.LyrUgTu = TimelineKeyframeEngine.ezDzCv6;
            }
        }
    }

    public static float[] krCyMP(float f) {
        double d = f * 0.017453292f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        return new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, cos, -sin, TimelineKeyframeEngine.ezDzCv6, sin, cos};
    }

    public static final void l844Z(umLoksz umloksz, bcOBOeMNL bcoboemnl, Context context, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, String str, String str2) {
        if (((String) bcoboemnl.getValue()) != null) {
            return;
        }
        bcoboemnl.setValue(str);
        EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new Uh7pZ(str, context, str2, bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl, (Skjdi) null), 3);
    }

    public static final PKZt48 lfEweIeJ() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.NearMe", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(21.0f, 3.0f));
        arrayList.add(new U8a9StTwD(3.0f, 10.53f));
        arrayList.add(new pcf73e(0.98f));
        arrayList.add(new uonzo3H5s(6.84f, 2.65f));
        arrayList.add(new U8a9StTwD(12.48f, 21.0f));
        arrayList.add(new HjjZ8(0.98f));
        arrayList.add(new U8a9StTwD(21.0f, 3.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU2;
        return whjgU2;
    }

    public static ib3rYY nATouEU(ib3rYY ib3ryy, String str, String str2, dLG4I dlg4i, dLG4I dlg4i2, HZG6iE9 hZG6iE9) {
        Object obj;
        WEjjVK wEjjVK;
        str2.getClass();
        Iterator it = ib3ryy.pCMOplmOO.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((u6rhnCywH) obj).f6rOkeW.equals(str)) {
                break;
            }
        }
        u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
        if (u6rhncywh != null) {
            Djsh1Uwy djsh1Uwy = u6rhncywh.ezDzCv6;
            if (djsh1Uwy == Djsh1Uwy.FRONT || djsh1Uwy == Djsh1Uwy.BEND) {
                u6rhncywh = null;
            }
            if (u6rhncywh != null && (wEjjVK = (WEjjVK) dlg4i.invoke(str2)) != null) {
                WEjjVK f6rOkeW2 = wEjjVK.f6rOkeW();
                kyNQXH7st kynqxh7st = f6rOkeW2 != null ? new kyNQXH7st(str2, f6rOkeW2) : null;
                if (kynqxh7st != null) {
                    ib3rYY y5Wb1RRUB = y5Wb1RRUB(ib3ryy, new PoseTrack_XWtVkYo(2, u6rhncywh), dlg4i, dlg4i2, hZG6iE9);
                    List<u6rhnCywH> list = y5Wb1RRUB.pCMOplmOO;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (u6rhnCywH u6rhncywh2 : list) {
                        if (u6rhncywh2.f6rOkeW.equals(str)) {
                            u6rhncywh2 = u6rhnCywH.f6rOkeW(u6rhncywh2, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, kynqxh7st, 511);
                        }
                        arrayList.add(u6rhncywh2);
                    }
                    return ib3rYY.f6rOkeW(y5Wb1RRUB, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x015d A[LOOP:0: B:5:0x015b->B:6:0x015d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float[] nRQYckxJL(List list, int i, float f, int i2, nAQQfTi9 naqqfti9, I8btPwT5k i8btPwT5k) {
        float f2;
        double hypot;
        float f3;
        int i3;
        int i4;
        int size = list.size();
        float[] fArr = new float[size];
        float whjgU2 = naqqfti9.whjgU();
        float UgSSdblux2 = naqqfti9.UgSSdblux();
        switch (i) {
            case 0:
                float[] fArr2 = new float[size];
                for (int i5 = 0; i5 < size; i5++) {
                    fArr2[i5] = size > 1 ? i5 / (size - 1) : TimelineKeyframeEngine.ezDzCv6;
                }
                return fArr2;
            case 1:
                float[] fArr3 = new float[size];
                for (int i6 = 0; i6 < size; i6++) {
                    fArr3[i6] = size > 1 ? 1.0f - (i6 / (size - 1)) : TimelineKeyframeEngine.ezDzCv6;
                }
                return fArr3;
            case 2:
            case 3:
                f2 = 1.0f;
                int i7 = 0;
                for (Object obj : list) {
                    int Ads_i8 = i7 + 1;
                    if (i7 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    r5si7mVN r5si7mvn = (r5si7mVN) obj;
                    fArr[i7] = (float) Math.hypot(r5si7mvn.whjgU() - whjgU2, r5si7mvn.ezDzCv6() - UgSSdblux2);
                    i7 = Ads_i8;
                }
                float f4 = Float.MAX_VALUE;
                float f5 = -3.4028235E38f;
                for (i3 = 0; i3 < size; i3++) {
                    float f6 = fArr[i3];
                    f4 = Math.min(f4, f6);
                    f5 = Math.max(f5, f6);
                }
                float UI_f7 = f5 - f4;
                float[] fArr4 = new float[size];
                for (i4 = 0; i4 < size; i4++) {
                    fArr4[i4] = UI_f7 > 1.0E-4f ? (fArr[i4] - f4) / UI_f7 : TimelineKeyframeEngine.ezDzCv6;
                }
                if (i == 3) {
                    for (int UI_i9 = 0; UI_i9 < size; UI_i9++) {
                        fArr4[UI_i9] = f2 - fArr4[UI_i9];
                    }
                }
                return fArr4;
            case 4:
                float[] fArr5 = new float[size];
                for (int i10 = 0; i10 < size; i10++) {
                    fArr5[i10] = j8bBm6Bc(((r5si7mVN) list.get(i10)).f6rOkeW, i2, 77);
                }
                return fArr5;
            case 5:
                f2 = 1.0f;
                int i11 = 0;
                for (Object obj2 : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    r5si7mVN r5si7mvn2 = (r5si7mVN) obj2;
                    awtYwvbE LyrUgTu = naqqfti9.LyrUgTu(r5si7mvn2.whjgU(), r5si7mvn2.ezDzCv6());
                    if (i8btPwT5k != null) {
                        float f8 = i8btPwT5k.whjgU;
                        float Ads_f9 = i8btPwT5k.f6rOkeW;
                        Float f10 = i8btPwT5k.ul9uLJUM;
                        if (LyrUgTu != null) {
                            float f11 = LyrUgTu.whjgU;
                            float f12 = LyrUgTu.f6rOkeW;
                            Float f13 = i8btPwT5k.ezDzCv6;
                            if (f13 == null || f10 == null) {
                                hypot = Math.hypot(f12 - Ads_f9, f11 - f8);
                                f3 = (float) hypot;
                                fArr[i11] = f3;
                                i11 = i12;
                            } else {
                                f3 = Math.abs((f10.floatValue() * (f11 - f8)) + (f13.floatValue() * (f12 - Ads_f9)));
                                fArr[i11] = f3;
                                i11 = i12;
                            }
                        }
                    }
                    hypot = Math.hypot(r5si7mvn2.whjgU() - whjgU2, r5si7mvn2.ezDzCv6() - UgSSdblux2);
                    f3 = (float) hypot;
                    fArr[i11] = f3;
                    i11 = i12;
                }
                float f42 = Float.MAX_VALUE;
                float f52 = -3.4028235E38f;
                while (i3 < size) {
                }
                float f72 = f52 - f42;
                float[] fArr42 = new float[size];
                while (i4 < size) {
                }
                if (i == 3) {
                }
                return fArr42;
            case 6:
                f2 = 1.0f;
                double d = f * 0.017453292f;
                float cos = (float) Math.cos(d);
                float sin = (float) Math.sin(d);
                int i13 = 0;
                for (Object obj3 : list) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    r5si7mVN r5si7mvn3 = (r5si7mVN) obj3;
                    fArr[i13] = (r5si7mvn3.ezDzCv6() * sin) + (r5si7mvn3.whjgU() * cos);
                    i13 = i14;
                }
                float f422 = Float.MAX_VALUE;
                float f522 = -3.4028235E38f;
                while (i3 < size) {
                }
                float f722 = f522 - f422;
                float[] fArr422 = new float[size];
                while (i4 < size) {
                }
                if (i == 3) {
                }
                return fArr422;
            case 7:
                int i15 = 0;
                for (Object obj4 : list) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    r5si7mVN r5si7mvn4 = (r5si7mVN) obj4;
                    fArr[i15] = ((((((float) Math.atan2(r5si7mvn4.ezDzCv6() - UgSSdblux2, r5si7mvn4.whjgU() - whjgU2)) / 0.017453292f) - f) % 360.0f) + 360.0f) % 360.0f;
                    i15 = i16;
                }
            default:
                f2 = 1.0f;
                float f4222 = Float.MAX_VALUE;
                float f5222 = -3.4028235E38f;
                while (i3 < size) {
                }
                float f7222 = f5222 - f4222;
                float[] fArr4222 = new float[size];
                while (i4 < size) {
                }
                if (i == 3) {
                }
                return fArr4222;
        }
    }

    public static float nccOKIk2y(float f, int i) {
        if (i == 1) {
            float f2 = f - 1.0f;
            return v9PYFr2V.wG8XtF(f2, 1.70158f, f2, (2.70158f * f2 * f2 * f2) + 1.0f);
        }
        if (i != 2) {
            return i != 3 ? IexGxNR(f) : f;
        }
        if (f < 0.36363637f) {
            return 7.5625f * f * f;
        }
        if (f < 0.72727275f) {
            float f3 = f - 0.54545456f;
            return v9PYFr2V.wG8XtF(f3, 7.5625f, f3, 0.75f);
        }
        if (f < 0.90909094f) {
            float f4 = f - 0.8181818f;
            return v9PYFr2V.wG8XtF(f4, 7.5625f, f4, 0.9375f);
        }
        float f5 = f - 0.95454544f;
        return v9PYFr2V.wG8XtF(f5, 7.5625f, f5, 0.984375f);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0053. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void nxY6Wnl(Dg554EJZ dg554EJZ, Xke4AdRM xke4AdRM, nAQQfTi9 naqqfti9, I8btPwT5k i8btPwT5k) {
        List list;
        int i;
        int i2;
        float f;
        Throwable th;
        ArrayList arrayList;
        ArrayList arrayList2;
        float f2;
        float f3;
        float f4;
        GLRender_NOXDWhz ADIKda2;
        ArrayList arrayList3;
        awtYwvbE AAWjF6fH2;
        awtYwvbE LyrUgTu;
        List list2 = dg554EJZ.f6rOkeW;
        int size = list2.size();
        if (size == 0) {
            return;
        }
        Map map = xke4AdRM.whjgU;
        Map map2 = xke4AdRM.ul9uLJUM;
        char c = 0;
        float UhKhm3qDn = UhKhm3qDn(map, "amount", 1.0f);
        if (UhKhm3qDn <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "target", 2.0f));
        float UhKhm3qDn2 = UhKhm3qDn(map, "size", 600.0f);
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "seed", 1.0f));
        float whjgU2 = naqqfti9.whjgU();
        float UgSSdblux2 = naqqfti9.UgSSdblux();
        Throwable th2 = null;
        int i3 = 0;
        switch (JYycKj) {
            case 0:
                list = list2;
                int i4 = 1;
                i = JYycKj2;
                i2 = 0;
                f = UhKhm3qDn;
                th = null;
                float UhKhm3qDn3 = UhKhm3qDn(map, "angle", TimelineKeyframeEngine.ezDzCv6) * 0.017453292f;
                ArrayList arrayList4 = new ArrayList(size);
                while (i3 < size) {
                    float f5 = (size > i4 ? (i3 / (size - 1.0f)) - 0.5f : TimelineKeyframeEngine.ezDzCv6) * UhKhm3qDn2;
                    double d = UhKhm3qDn3;
                    arrayList4.add(new DataModel_yluye(Float.valueOf((((float) Math.cos(d)) * f5) + whjgU2), Float.valueOf((((float) Math.sin(d)) * f5) + UgSSdblux2)));
                    i3++;
                    UhKhm3qDn2 = UhKhm3qDn2;
                    i4 = 1;
                }
                arrayList = arrayList4;
                UI_r6 = i2;
                break;
            case 1:
                list = list2;
                i = JYycKj2;
                i2 = 0;
                f = UhKhm3qDn;
                float f6 = size;
                int ceil = (int) Math.ceil((float) Math.sqrt(f6));
                if (ceil < 1) {
                    ceil = 1;
                }
                int ceil2 = (int) Math.ceil(f6 / ceil);
                int i5 = ceil - 1;
                float max = UhKhm3qDn2 / Math.max(1, i5);
                arrayList = new ArrayList(size);
                int i6 = 0;
                while (i6 < size) {
                    arrayList.add(new DataModel_yluye(Float.valueOf((((i6 % ceil) - (i5 / 2.0f)) * max) + whjgU2), Float.valueOf((((i6 / ceil) - ((ceil2 - 1) / 2.0f)) * max) + UgSSdblux2)));
                    i6++;
                    th2 = th2;
                    UI_r6 = UI_r6;
                }
                th = th2;
                UI_r6 = i2;
                break;
            case 2:
                list = list2;
                i2 = 0;
                f = UhKhm3qDn;
                int JYycKj3 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "rings", 1.0f));
                UI_r6 = JYycKj3 >= 1 ? JYycKj3 : 1;
                i = JYycKj2;
                ArrayList rj2oTU = rj2oTU(size, UI_r6, UhKhm3qDn2 / 2.0f, 360.0f, false, whjgU2, UgSSdblux2);
                int size2 = rj2oTU.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = rj2oTU.get(i7);
                    i7++;
                    ((r5si7mVN) obj).f6rOkeW(whjgU2, UgSSdblux2);
                }
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(rj2oTU, 10));
                int size3 = rj2oTU.size();
                int Ads_i8 = 0;
                while (Ads_i8 < size3) {
                    Object obj2 = rj2oTU.get(Ads_i8);
                    Ads_i8++;
                    r5si7mVN r5si7mvn = (r5si7mVN) obj2;
                    arrayList5.add(new DataModel_yluye(Float.valueOf(r5si7mvn.pCMOplmOO), Float.valueOf(r5si7mvn.ADIKda)));
                }
                arrayList = arrayList5;
                th = th2;
                UI_r6 = i2;
                break;
            case 3:
                i2 = 0;
                f = UhKhm3qDn;
                float sqrt = (UhKhm3qDn2 / 2.0f) / ((float) Math.sqrt(size));
                ArrayList arrayList6 = new ArrayList(size);
                int UI_i9 = 0;
                while (UI_i9 < size) {
                    float sqrt2 = ((float) Math.sqrt(r3 + 0.5f)) * sqrt;
                    double d2 = UI_i9 * 137.5f * 0.017453292f;
                    arrayList6.add(new DataModel_yluye(Float.valueOf((((float) Math.cos(d2)) * sqrt2) + whjgU2), Float.valueOf((((float) Math.sin(d2)) * sqrt2) + UgSSdblux2)));
                    UI_i9++;
                    list2 = list2;
                }
                list = list2;
                arrayList = arrayList6;
                i = JYycKj2;
                th = th2;
                UI_r6 = i2;
                break;
            case 4:
                i2 = 0;
                f = UhKhm3qDn;
                arrayList2 = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(new DataModel_yluye(Float.valueOf(((j8bBm6Bc(i10, JYycKj2, 41) - 0.5f) * UhKhm3qDn2) + whjgU2), Float.valueOf(((j8bBm6Bc(i10, JYycKj2, 42) - 0.5f) * UhKhm3qDn2) + UgSSdblux2)));
                }
                arrayList = arrayList2;
                list = list2;
                i = JYycKj2;
                th = th2;
                UI_r6 = i2;
                break;
            case 5:
                i2 = 0;
                f = UhKhm3qDn;
                String str = (String) map2.get("pathLayer");
                smR4Hn smr4hn = (str == null || (ADIKda2 = naqqfti9.ADIKda(str)) == null) ? null : new smR4Hn(ADIKda2);
                if (smr4hn == null) {
                    arrayList2 = new ArrayList(size);
                    for (int i11 = 0; i11 < size; i11++) {
                        arrayList2.add(null);
                    }
                } else {
                    arrayList2 = new ArrayList(size);
                    for (int i12 = 0; i12 < size; i12++) {
                        if (smr4hn.f6rOkeW) {
                            f3 = i12;
                            f4 = size;
                        } else if (size > 1) {
                            f3 = i12;
                            f4 = size - 1.0f;
                        } else {
                            f2 = TimelineKeyframeEngine.ezDzCv6;
                            float[] f6rOkeW2 = smr4hn.f6rOkeW(f2);
                            awtYwvbE AAWjF6fH3 = naqqfti9.AAWjF6fH(f6rOkeW2[0], f6rOkeW2[1]);
                            arrayList2.add(AAWjF6fH3 == null ? new DataModel_yluye(Float.valueOf(AAWjF6fH3.f6rOkeW), Float.valueOf(AAWjF6fH3.whjgU)) : null);
                        }
                        f2 = f3 / f4;
                        float[] f6rOkeW22 = smr4hn.f6rOkeW(f2);
                        awtYwvbE AAWjF6fH32 = naqqfti9.AAWjF6fH(f6rOkeW22[0], f6rOkeW22[1]);
                        arrayList2.add(AAWjF6fH32 == null ? new DataModel_yluye(Float.valueOf(AAWjF6fH32.f6rOkeW), Float.valueOf(AAWjF6fH32.whjgU)) : null);
                    }
                }
                arrayList = arrayList2;
                list = list2;
                i = JYycKj2;
                th = th2;
                UI_r6 = i2;
                break;
            case 6:
                String str2 = (String) map2.get("fillLayer");
                float[] HFMOOd6dn2 = str2 != null ? naqqfti9.HFMOOd6dn(str2) : null;
                if (str2 != null && HFMOOd6dn2 != null) {
                    float UI_f7 = (HFMOOd6dn2[3] - HFMOOd6dn2[1]) * (HFMOOd6dn2[2] - HFMOOd6dn2[0]);
                    if (UI_f7 < 1.0f) {
                        UI_f7 = 1.0f;
                    }
                    ArrayList jFnKp = jFnKp(HFMOOd6dn2, ((float) Math.sqrt(UI_f7 / size)) * 0.8f, 1024, new t8uXYFVy(i3));
                    dg554EJZ.ezDzCv6 = str2;
                    arrayList3 = new ArrayList(size);
                    int i13 = 0;
                    while (i13 < size) {
                        int i14 = i3;
                        char c2 = c;
                        float f8 = UhKhm3qDn;
                        DataModel_yluye yluyeVar = (DataModel_yluye) BVWVeKmIb.rhcemTaC(jFnKp, (int) ((i13 * jFnKp.size()) / size));
                        arrayList3.add((yluyeVar == null || (AAWjF6fH2 = naqqfti9.AAWjF6fH(((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue())) == null) ? null : new DataModel_yluye(Float.valueOf(AAWjF6fH2.f6rOkeW), Float.valueOf(AAWjF6fH2.whjgU)));
                        i13++;
                        i3 = i14;
                        c = c2;
                        UhKhm3qDn = f8;
                    }
                    f = UhKhm3qDn;
                    list = list2;
                    i2 = i3;
                    th = null;
                    arrayList = arrayList3;
                    i = JYycKj2;
                    break;
                } else {
                    i2 = 0;
                    f = UhKhm3qDn;
                    arrayList2 = new ArrayList(size);
                    for (int i15 = 0; i15 < size; i15++) {
                        arrayList2.add(null);
                    }
                    arrayList = arrayList2;
                    list = list2;
                    i = JYycKj2;
                    th = th2;
                    UI_r6 = i2;
                    break;
                }
                break;
            default:
                arrayList3 = new ArrayList(size);
                for (int i16 = 0; i16 < size; i16++) {
                    arrayList3.add(null);
                }
                list = list2;
                UI_r6 = 0;
                i2 = 0;
                f = UhKhm3qDn;
                th = null;
                arrayList = arrayList3;
                i = JYycKj2;
                break;
        }
        List list3 = list;
        float[] nRQYckxJL = nRQYckxJL(list3, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "order", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map, "orderAngle", TimelineKeyframeEngine.ezDzCv6), i, naqqfti9, i8btPwT5k);
        float UhKhm3qDn4 = UhKhm3qDn(map, "wave", TimelineKeyframeEngine.ezDzCv6) * 1.5f;
        int i17 = i2;
        for (Object obj3 : list3) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                oq9Xze3p.Je7HgT();
                throw th;
            }
            r5si7mVN r5si7mvn2 = (r5si7mVN) obj3;
            DataModel_yluye yluyeVar2 = (DataModel_yluye) arrayList.get(i17);
            if (yluyeVar2 != null) {
                Object obj4 = yluyeVar2.AAWjF6fH;
                Object obj5 = yluyeVar2.ADIKda;
                float IexGxNR = IexGxNR(rGxYDgGQl(((UhKhm3qDn4 + 1.0f) * f) - (nRQYckxJL[i17] * UhKhm3qDn4)));
                if (IexGxNR > TimelineKeyframeEngine.ezDzCv6) {
                    Number number = (Number) obj5;
                    float DeqBrqJkz = DeqBrqJkz(r5si7mvn2.whjgU(), number.floatValue(), IexGxNR);
                    Number number2 = (Number) obj4;
                    float DeqBrqJkz2 = DeqBrqJkz(r5si7mvn2.ezDzCv6(), number2.floatValue(), IexGxNR);
                    r5si7mvn2.AAWjF6fH = (DeqBrqJkz - r5si7mvn2.whjgU()) + r5si7mvn2.AAWjF6fH;
                    r5si7mvn2.QVd7WzeM = (DeqBrqJkz2 - r5si7mvn2.ezDzCv6()) + r5si7mvn2.QVd7WzeM;
                    if (UI_r6 != 0 && (LyrUgTu = naqqfti9.LyrUgTu(number.floatValue(), number2.floatValue())) != null) {
                        r5si7mvn2.rGxYDgGQl = Math.max(r5si7mvn2.rGxYDgGQl, IexGxNR);
                        r5si7mvn2.O6GpiiET = LyrUgTu.f6rOkeW;
                        r5si7mvn2.v1apS = LyrUgTu.whjgU;
                    }
                }
            }
            i17 = i18;
        }
    }

    public static final float oi1me3gJ(int i, float f, int i2, float f2, r5si7mVN r5si7mvn, int i3, float f3) {
        if (i == 1) {
            float f4 = i3;
            return w1oFEcp8((i2 * 0.37f) + (31.7f * f4) + (r5si7mvn.whjgU() / f), (f4 * 17.3f) + (r5si7mvn.ezDzCv6() / f), f3);
        }
        if (i == 2) {
            float f5 = i3;
            return w1oFEcp8((23.1f * f5) + (r5si7mvn.f6rOkeW / f2), (f5 * 5.3f) + (i2 * 0.61f), f3);
        }
        float floor = (float) Math.floor(f3);
        float ICM9sxe = ICM9sxe(f3 - floor);
        int i4 = (int) floor;
        int i5 = r5si7mvn.f6rOkeW;
        int i6 = (i2 * Token.RESERVED) + i3;
        return DeqBrqJkz((j8bBm6Bc(i5, i6, i4) * 2.0f) - 1.0f, (j8bBm6Bc(r5si7mvn.f6rOkeW, i6, i4 + 1) * 2.0f) - 1.0f, ICM9sxe);
    }

    public static Graphics_V1iwRXBMq pCMOplmOO(String str, k9aSAXlAz k9asaxlaz, long j, RIs4oPKOG rIs4oPKOG, Cx6aSDZpW cx6aSDZpW, int i, int i2) {
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        return new Graphics_V1iwRXBMq(new tfQrfllm9(str, k9asaxlaz, isrlw8zyg, isrlw8zyg, cx6aSDZpW, rIs4oPKOG), i, 1, j);
    }

    public static ib3rYY qLct9R1Ik(ib3rYY ib3ryy, String str, long j, mRYsLmT mryslmt) {
        ib3rYY ib3ryy2 = ib3ryy;
        List<u6rhnCywH> list = ib3ryy2.pCMOplmOO;
        str.getClass();
        if (mryslmt != null && (list == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((u6rhnCywH) it.next()).AAWjF6fH != null) {
                    HashSet hashSet = new HashSet();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        kyNQXH7st kynqxh7st = ((u6rhnCywH) it2.next()).AAWjF6fH;
                        String str2 = kynqxh7st != null ? kynqxh7st.f6rOkeW : null;
                        if (str2 != null) {
                            hashSet.add(str2);
                        }
                    }
                    Map f6rOkeW2 = mryslmt.f6rOkeW(str, hashSet, j);
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            if (((u6rhnCywH) it3.next()).AAWjF6fH != null) {
                                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                                boolean Ads_z = false;
                                for (u6rhnCywH u6rhncywh : list) {
                                    kyNQXH7st kynqxh7st2 = u6rhncywh.AAWjF6fH;
                                    float f = u6rhncywh.HFMOOd6dn;
                                    float f2 = u6rhncywh.UgSSdblux;
                                    if (kynqxh7st2 != null) {
                                        Object obj = kynqxh7st2.f6rOkeW;
                                        obj.getClass();
                                        WEjjVK wEjjVK = (WEjjVK) f6rOkeW2.get(obj);
                                        if (wEjjVK != null) {
                                            WEjjVK l844Z2 = kynqxh7st2.whjgU.l844Z(wEjjVK);
                                            u6rhnCywH f6rOkeW3 = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z2.ezDzCv6(f2, f), l844Z2.ul9uLJUM(f2, f), false, null, null, 927);
                                            if (!f6rOkeW3.equals(u6rhncywh)) {
                                                Ads_z = true;
                                            }
                                            u6rhncywh = f6rOkeW3;
                                        }
                                    }
                                    arrayList.add(u6rhncywh);
                                }
                                if (Ads_z) {
                                    return ib3rYY.f6rOkeW(ib3ryy2, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
                                }
                            } else {
                                ib3ryy2 = ib3ryy;
                            }
                        }
                    }
                } else {
                    ib3ryy2 = ib3ryy;
                }
            }
        }
        return ib3ryy;
    }

    public static final int rDKpR1(f84bunf f84bunfVar, BIDjF bIDjF, String str) {
        f84bunfVar.getClass();
        bIDjF.getClass();
        str.getClass();
        ss89Nh ss89nh = bIDjF.f6rOkeW;
        ss89nh.getClass();
        NypfFTf(bIDjF, f84bunfVar);
        int ul9uLJUM2 = f84bunfVar.ul9uLJUM(str);
        if (ul9uLJUM2 != -3 || !ss89nh.ETXmI) {
            return ul9uLJUM2;
        }
        KJ0eGKOw kJ0eGKOw = bIDjF.ezDzCv6;
        Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(f84bunfVar, 3, bIDjF);
        kJ0eGKOw.getClass();
        ConcurrentHashMap concurrentHashMap = kJ0eGKOw.f6rOkeW;
        Map map = (Map) concurrentHashMap.get(f84bunfVar);
        Analytics_js1 js1Var = whjgU;
        Object obj = map != null ? map.get(js1Var) : null;
        Object obj2 = obj != null ? obj : null;
        if (obj2 == null) {
            obj2 = d7qc5z58.f6rOkeW();
            Object obj3 = concurrentHashMap.get(f84bunfVar);
            if (obj3 == null) {
                obj3 = new ConcurrentHashMap(2);
                concurrentHashMap.put(f84bunfVar, obj3);
            }
            ((Map) obj3).put(js1Var, obj2);
        }
        Integer num = (Integer) ((Map) obj2).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static float rGxYDgGQl(float f) {
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static void rinpGNjq6(List list, Map map, nAQQfTi9 naqqfti9) {
        float f;
        float f2;
        float f3;
        int vMWSEP5G = vMWSEP5G(0, "pattern", map);
        float UhKhm3qDn = UhKhm3qDn(map, "positionX", 40.0f);
        float UhKhm3qDn2 = UhKhm3qDn(map, "positionY", 40.0f);
        float UhKhm3qDn3 = UhKhm3qDn(map, "rotation", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn4 = UhKhm3qDn(map, "scale", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn5 = UhKhm3qDn(map, "opacity", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn6 = UhKhm3qDn(map, "positionZ", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn7 = UhKhm3qDn(map, "rotationX", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn8 = UhKhm3qDn(map, "rotationY", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn9 = UhKhm3qDn(map, "speed", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn10 = UhKhm3qDn(map, "evolution", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn11 = UhKhm3qDn(map, "loop", TimelineKeyframeEngine.ezDzCv6);
        float f4 = 1.0f;
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "seed", 1.0f));
        float UhKhm3qDn12 = UhKhm3qDn(map, "waveSize", 400.0f);
        if (UhKhm3qDn12 < 1.0f) {
            UhKhm3qDn12 = 1.0f;
        }
        float UhKhm3qDn13 = UhKhm3qDn(map, "waveLength", 10.0f);
        float f5 = UhKhm3qDn13 >= 0.01f ? UhKhm3qDn13 : 0.01f;
        float ETXmI = naqqfti9.ETXmI();
        if (ETXmI < TimelineKeyframeEngine.ezDzCv6) {
            ETXmI = 0.0f;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r5si7mVN r5si7mvn = (r5si7mVN) it.next();
            if (UhKhm3qDn == TimelineKeyframeEngine.ezDzCv6) {
                float f6 = UhKhm3qDn12;
                f = ETXmI;
                f2 = f4;
                f3 = f6;
            } else {
                float UI_f7 = UhKhm3qDn12;
                f = ETXmI;
                f2 = f4;
                f3 = UI_f7;
                r5si7mvn.AAWjF6fH = (tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 0) * UhKhm3qDn) + r5si7mvn.AAWjF6fH;
            }
            if (UhKhm3qDn2 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.QVd7WzeM = (tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 1) * UhKhm3qDn2) + r5si7mvn.QVd7WzeM;
            }
            if (UhKhm3qDn3 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.ETXmI = (tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 2) * UhKhm3qDn3) + r5si7mvn.ETXmI;
            }
            if (UhKhm3qDn4 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.yzolvGg = Math.max(TimelineKeyframeEngine.ezDzCv6, (tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 3) * UhKhm3qDn4) + f2) * r5si7mvn.yzolvGg;
            }
            if (UhKhm3qDn5 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.LyrUgTu = (f2 - (((tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 4) * 0.5f) + 0.5f) * UhKhm3qDn5)) * r5si7mvn.LyrUgTu;
            }
            if (UhKhm3qDn6 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.wG8XtF = (tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 5) * UhKhm3qDn6) + r5si7mvn.wG8XtF;
            }
            if (UhKhm3qDn7 != TimelineKeyframeEngine.ezDzCv6 || UhKhm3qDn8 != TimelineKeyframeEngine.ezDzCv6) {
                r5si7mvn.HFMOOd6dn(vnhhF08tq(IlzY9q(tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 7) * UhKhm3qDn8), krCyMP(tGbU5au(UhKhm3qDn11, UhKhm3qDn9, f, UhKhm3qDn10, vMWSEP5G, f3, JYycKj, f5, r5si7mvn, 6) * UhKhm3qDn7)));
            }
            ETXmI = f;
            UhKhm3qDn12 = f3;
            f4 = 1.0f;
        }
    }

    public static ArrayList rj2oTU(int i, int i2, float f, float f2, boolean Ads_z, float f3, float f4) {
        ArrayList arrayList = new ArrayList(i);
        float f5 = 2.0f;
        float f6 = ((i2 + 1) * i2) / 2.0f;
        int i3 = 1;
        if (1 <= i2) {
            int i4 = i;
            int i5 = 1;
            while (i4 > 0) {
                int min = i5 == i2 ? i4 : Math.min(i4, Math.max(i3, ModelVideoImportPipeline.JYycKj((i * i5) / f6)));
                int i6 = i4 - min;
                float UI_f7 = (i5 * f) / i2;
                int i7 = 0;
                int Ads_i8 = f2 >= 359.99f ? i3 : 0;
                while (i7 < min) {
                    float f8 = -90.0f;
                    if (Ads_i8 != 0) {
                        f8 = (i5 % 2 == 0 ? 180.0f / min : 0.0f) + (((i7 * 360.0f) / r14) - 90.0f);
                    } else if (min != i3) {
                        f8 = ((-90.0f) - (f2 / f5)) + ((i7 * f2) / (min - 1));
                    }
                    r5si7mVN r5si7mvn = new r5si7mVN(arrayList.size());
                    int UI_i9 = i6;
                    double d = 0.017453292f * f8;
                    r5si7mvn.ul9uLJUM((((float) Math.cos(d)) * UI_f7) + f3, (((float) Math.sin(d)) * UI_f7) + f4, Ads_z ? f8 : 0.0f, f3, f4);
                    arrayList.add(r5si7mvn);
                    i7++;
                    i6 = UI_i9;
                    f5 = 2.0f;
                    i3 = 1;
                }
                int i10 = i6;
                if (i5 == i2) {
                    break;
                }
                i5++;
                i4 = i10;
                f5 = 2.0f;
                i3 = 1;
            }
        }
        return arrayList;
    }

    public static final float tGbU5au(float f, float f2, float f3, float f4, int i, float f5, int i2, float f6, r5si7mVN r5si7mvn, int i3) {
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 == TimelineKeyframeEngine.ezDzCv6) {
            return oi1me3gJ(i, f5, i2, f6, r5si7mvn, i3, (f3 * f2) + f4);
        }
        float UI_f7 = f3 % f;
        float f8 = (UI_f7 * f2) + f4;
        return DeqBrqJkz(oi1me3gJ(i, f5, i2, f6, r5si7mvn, i3, f8), oi1me3gJ(i, f5, i2, f6, r5si7mvn, i3, f8 - (f * f2)), UI_f7 / f);
    }

    public static void tbvUv(List list, Map map, nAQQfTi9 naqqfti9, I8btPwT5k i8btPwT5k) {
        int i;
        float f;
        float nccOKIk2y;
        Iterator it;
        float f2;
        if (list.isEmpty()) {
            return;
        }
        int vMWSEP5G = vMWSEP5G(0, "play", map);
        float[] nRQYckxJL = nRQYckxJL(list, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "order", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map, "orderAngle", TimelineKeyframeEngine.ezDzCv6), ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "seed", 1.0f)), naqqfti9, i8btPwT5k);
        float ETXmI = naqqfti9.ETXmI();
        float pCMOplmOO2 = naqqfti9.pCMOplmOO();
        if (pCMOplmOO2 < TimelineKeyframeEngine.ezDzCv6) {
            pCMOplmOO2 = 0.0f;
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "ease", TimelineKeyframeEngine.ezDzCv6));
        float UhKhm3qDn = UhKhm3qDn(map, "delay", TimelineKeyframeEngine.ezDzCv6);
        if (UhKhm3qDn < TimelineKeyframeEngine.ezDzCv6) {
            UhKhm3qDn = 0.0f;
        }
        float UhKhm3qDn2 = UhKhm3qDn(map, "duration", 0.5f);
        if (UhKhm3qDn2 < 0.001f) {
            UhKhm3qDn2 = 0.001f;
        }
        float UhKhm3qDn3 = UhKhm3qDn(map, "spread", 1.0f);
        if (UhKhm3qDn3 < TimelineKeyframeEngine.ezDzCv6) {
            UhKhm3qDn3 = 0.0f;
        }
        if (vMWSEP5G == 2) {
            float f3 = pCMOplmOO2 / 2.0f;
            float f4 = f3 - UhKhm3qDn;
            if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
                UhKhm3qDn = f3 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f3;
                UhKhm3qDn3 = 0.0f;
            } else if (UhKhm3qDn3 + UhKhm3qDn2 > f4) {
                UhKhm3qDn3 = Math.max(TimelineKeyframeEngine.ezDzCv6, f4 - UhKhm3qDn2);
                if (UhKhm3qDn2 > f4) {
                    if (f4 >= 0.001f) {
                        UhKhm3qDn2 = f4;
                    }
                }
            }
            UhKhm3qDn2 = 0.001f;
        }
        float UhKhm3qDn4 = UhKhm3qDn(map, "fromX", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn5 = UhKhm3qDn(map, "fromY", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn6 = UhKhm3qDn(map, "fromZ", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn7 = UhKhm3qDn(map, "fromRotation", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn8 = UhKhm3qDn(map, "fromScale", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn9 = UhKhm3qDn(map, "fromOpacity", TimelineKeyframeEngine.ezDzCv6);
        float UhKhm3qDn10 = UhKhm3qDn(map, "progress", TimelineKeyframeEngine.ezDzCv6);
        float f5 = 0.0f;
        float UhKhm3qDn11 = UhKhm3qDn(map, "window", 0.3f);
        if (UhKhm3qDn11 < 0.001f) {
            UhKhm3qDn11 = 0.001f;
        }
        float f6 = UhKhm3qDn11;
        float UhKhm3qDn12 = UhKhm3qDn(map, "period", 1.0f);
        if (UhKhm3qDn12 < 0.001f) {
            UhKhm3qDn12 = 0.001f;
        }
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            r5si7mVN r5si7mvn = (r5si7mVN) next;
            float UI_f7 = nRQYckxJL[i2];
            float f8 = UhKhm3qDn12;
            if (vMWSEP5G != 3) {
                if (vMWSEP5G != 4) {
                    float nccOKIk2y2 = nccOKIk2y(rGxYDgGQl((ETXmI - ((UI_f7 * UhKhm3qDn3) + UhKhm3qDn)) / UhKhm3qDn2), JYycKj);
                    f = 1.0f;
                    float rGxYDgGQl = rGxYDgGQl((ETXmI - (((pCMOplmOO2 - UhKhm3qDn) - UhKhm3qDn2) - ((1.0f - UI_f7) * UhKhm3qDn3))) / UhKhm3qDn2);
                    if (vMWSEP5G != 0) {
                        f2 = nccOKIk2y2;
                        if (vMWSEP5G == 1) {
                            nccOKIk2y = nccOKIk2y(1.0f - rGxYDgGQl, JYycKj);
                            i = vMWSEP5G;
                        } else if (rGxYDgGQl > f5) {
                            nccOKIk2y = nccOKIk2y(1.0f - rGxYDgGQl, JYycKj);
                            i = vMWSEP5G;
                        }
                    } else {
                        f2 = nccOKIk2y2;
                    }
                    nccOKIk2y = f2;
                    i = vMWSEP5G;
                } else {
                    if (ETXmI - (UI_f7 * UhKhm3qDn3) < f5) {
                        i = vMWSEP5G;
                        nccOKIk2y = 1.0f;
                    } else {
                        i = vMWSEP5G;
                        nccOKIk2y = (((float) Math.cos((r0 * 6.2831855f) / f8)) * 0.5f) + 0.5f;
                    }
                }
                f = 1.0f;
            } else {
                i = vMWSEP5G;
                f = 1.0f;
                nccOKIk2y = nccOKIk2y(rGxYDgGQl((((f6 + 1.0f) * UhKhm3qDn10) - UI_f7) / f6), JYycKj);
            }
            float Ads_f9 = f - nccOKIk2y;
            if (Ads_f9 == f5) {
                it = it2;
            } else {
                r5si7mvn.AAWjF6fH = (UhKhm3qDn4 * Ads_f9) + r5si7mvn.AAWjF6fH;
                r5si7mvn.QVd7WzeM = (UhKhm3qDn5 * Ads_f9) + r5si7mvn.QVd7WzeM;
                r5si7mvn.wG8XtF = (UhKhm3qDn6 * Ads_f9) + r5si7mvn.wG8XtF;
                r5si7mvn.ETXmI = (UhKhm3qDn7 * Ads_f9) + r5si7mvn.ETXmI;
                it = it2;
                r5si7mvn.yzolvGg = Math.max(f5, DeqBrqJkz(UhKhm3qDn8, 1.0f, nccOKIk2y)) * r5si7mvn.yzolvGg;
                r5si7mvn.LyrUgTu = rGxYDgGQl(DeqBrqJkz(UhKhm3qDn9, 1.0f, nccOKIk2y)) * r5si7mvn.LyrUgTu;
            }
            it2 = it;
            UhKhm3qDn12 = f8;
            i2 = i3;
            vMWSEP5G = i;
            f5 = TimelineKeyframeEngine.ezDzCv6;
        }
    }

    public static final void u7AVZt5(LinkedHashMap linkedHashMap, Timeline_CIEeezFy cIEeezFy, LinkedHashSet linkedHashSet, JAvXTOIr7 jAvXTOIr7, String str) {
        Iterable iterable = (List) linkedHashMap.get(str);
        if (iterable == null) {
            iterable = iSrlW8ZYG.ADIKda;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = ((wrznDVW) it.next()).f6rOkeW;
            if (!EffectDef_kpF3wsvz.efpUr(cIEeezFy.yzolvGg.get(str2), Boolean.FALSE)) {
                if (linkedHashSet.add(str2)) {
                    jAvXTOIr7.addLast(str2);
                }
                u7AVZt5(linkedHashMap, cIEeezFy, linkedHashSet, jAvXTOIr7, str2);
            }
        }
    }

    public static float[] udFZ2CUi(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0];
        float f3 = fArr[2];
        float f4 = fArr2[1];
        float f5 = (f3 * f4) + (f * f2);
        float f6 = fArr[1];
        float UI_f7 = fArr[3];
        float f8 = (f4 * UI_f7) + (f2 * f6);
        float Ads_f9 = fArr2[2];
        float f10 = fArr2[3];
        float f11 = fArr2[4];
        float f12 = fArr2[5];
        return new float[]{f5, f8, (f3 * f10) + (f * Ads_f9), (f10 * UI_f7) + (Ads_f9 * f6), (f3 * f12) + (f * f11) + fArr[4], (UI_f7 * f12) + (f6 * f11) + fArr[5]};
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(W9XynOIJ w9XynOIJ, String str, String str2, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4, boolean z5, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        String str4;
        int i5;
        boolean z6;
        int i6;
        boolean z7;
        int i7;
        boolean z8;
        int Ads_i8;
        int UI_i9;
        int i10;
        final W9XynOIJ w9XynOIJ2;
        final boolean z9;
        final boolean z10;
        final String str5;
        final String str6;
        final boolean z11;
        final boolean z12;
        final boolean z13;
        d1j8kzvbl v1apS;
        boolean z14;
        Object obj;
        String str7;
        final Context context;
        int i11;
        String str8;
        Skjdi skjdi;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        final DataModel_ku1nCC8J ku1ncc8j;
        final bcOBOeMNL bcoboemnl3;
        boolean z15;
        DataModel_yluye yluyeVar;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        String str9;
        String str10;
        Timeline_CIEeezFy cIEeezFy;
        Object NypfFTf;
        String str11;
        bcOBOeMNL bcoboemnl7;
        Object NypfFTf2;
        boolean ADIKda2;
        Object NypfFTf3;
        boolean ADIKda3;
        Object NypfFTf4;
        Object NypfFTf5;
        a9wpCYS.tGbU5au(-825832263);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (a9wpCYS.l844Z(w9XynOIJ == null ? -1 : w9XynOIJ.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str3 = str;
            i3 |= a9wpCYS.HFMOOd6dn(str3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str4 = str2;
                i3 |= a9wpCYS.HFMOOd6dn(str4) ? 256 : Token.CATCH;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    z6 = Ads_z;
                    i3 |= a9wpCYS.pCMOplmOO(z6) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        z7 = z2;
                        i3 |= a9wpCYS.pCMOplmOO(z7) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                            z8 = z3;
                        } else {
                            z8 = z3;
                            if ((i & 196608) == 0) {
                                i3 |= a9wpCYS.pCMOplmOO(z8) ? 131072 : Parser.ARGC_LIMIT;
                            }
                        }
                        Ads_i8 = i2 & 64;
                        if (Ads_i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= a9wpCYS.pCMOplmOO(Ads_z4) ? 1048576 : 524288;
                        }
                        UI_i9 = i2 & Token.CATCH;
                        if (UI_i9 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i10 = UI_i9;
                            i3 |= a9wpCYS.pCMOplmOO(z5) ? 8388608 : 4194304;
                            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
                                a9wpCYS.VIhQS3();
                                w9XynOIJ2 = w9XynOIJ;
                                z9 = z5;
                                z10 = z8;
                                str5 = str3;
                                str6 = str4;
                                z11 = z6;
                                z12 = z7;
                                z13 = Ads_z4;
                            } else {
                                W9XynOIJ w9XynOIJ3 = W9XynOIJ.ADIKda;
                                W9XynOIJ w9XynOIJ4 = i12 != 0 ? w9XynOIJ3 : w9XynOIJ;
                                String str12 = i13 != 0 ? "Project Liburan" : str3;
                                String str13 = i4 != 0 ? null : str4;
                                boolean z20 = i5 != 0 ? false : z6;
                                boolean z21 = i6 != 0 ? false : z7;
                                boolean z22 = i7 != 0 ? false : z8;
                                boolean z23 = Ads_i8 != 0 ? false : Ads_z4;
                                boolean z24 = i10 != 0 ? false : z5;
                                Context context2 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
                                Object NypfFTf6 = a9wpCYS.NypfFTf();
                                Object obj2 = FIgRr.f6rOkeW;
                                if (NypfFTf6 == obj2) {
                                    NypfFTf6 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                                    a9wpCYS.IlzY9q(NypfFTf6);
                                }
                                umLoksz umloksz = (umLoksz) NypfFTf6;
                                Object NypfFTf7 = a9wpCYS.NypfFTf();
                                if (NypfFTf7 == obj2) {
                                    boolean z25 = EffectDef_s4NUsDJA4.whjgU;
                                    EffectDef_s4NUsDJA4.whjgU = false;
                                    NypfFTf7 = EffectDef_lpDEzQ097.Nz1TwXGk(z25 ? W9XynOIJ.ETXmI : w9XynOIJ4);
                                    a9wpCYS.IlzY9q(NypfFTf7);
                                }
                                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf7;
                                Object NypfFTf8 = a9wpCYS.NypfFTf();
                                if (NypfFTf8 == obj2) {
                                    NypfFTf8 = EffectDef_lpDEzQ097.Nz1TwXGk(w9XynOIJ3);
                                    a9wpCYS.IlzY9q(NypfFTf8);
                                }
                                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf8;
                                Object NypfFTf9 = a9wpCYS.NypfFTf();
                                if (NypfFTf9 == obj2) {
                                    z14 = z21;
                                    NypfFTf9 = new DataModel_cC6426(0L);
                                    a9wpCYS.IlzY9q(NypfFTf9);
                                } else {
                                    z14 = z21;
                                }
                                DataModel_cC6426 cc6426 = (DataModel_cC6426) NypfFTf9;
                                Object NypfFTf10 = a9wpCYS.NypfFTf();
                                if (NypfFTf10 == obj2) {
                                    NypfFTf10 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                                    a9wpCYS.IlzY9q(NypfFTf10);
                                }
                                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) NypfFTf10;
                                Object NypfFTf11 = a9wpCYS.NypfFTf();
                                if (NypfFTf11 == obj2) {
                                    NypfFTf11 = new DataModel_ku1nCC8J();
                                    a9wpCYS.IlzY9q(NypfFTf11);
                                }
                                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) NypfFTf11;
                                ListIterator listIterator = ku1ncc8j2.listIterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                                    if (!l3yuamda6.hasNext()) {
                                        obj = null;
                                        break;
                                    } else {
                                        obj = l3yuamda6.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((x1tKun) obj).l844Z, (String) bcoboemnl10.getValue())) {
                                            break;
                                        }
                                    }
                                }
                                x1tKun x1tkun = (x1tKun) obj;
                                if (x1tkun == null || (str7 = x1tkun.f6rOkeW) == null) {
                                    str7 = str12;
                                }
                                String str14 = (String) bcoboemnl10.getValue();
                                if (str14 == null) {
                                    str14 = str12;
                                }
                                Object NypfFTf12 = a9wpCYS.NypfFTf();
                                if (NypfFTf12 == obj2) {
                                    NypfFTf12 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                                    a9wpCYS.IlzY9q(NypfFTf12);
                                }
                                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf12;
                                boolean ADIKda4 = a9wpCYS.ADIKda(context2);
                                String str15 = str7;
                                Object NypfFTf13 = a9wpCYS.NypfFTf();
                                if (ADIKda4 || NypfFTf13 == obj2) {
                                    NypfFTf13 = new Graphics_RyQn1YFc(context2, ku1ncc8j2, bcoboemnl11, (Skjdi) null, 20);
                                    context = context2;
                                    a9wpCYS.IlzY9q(NypfFTf13);
                                } else {
                                    context = context2;
                                }
                                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf13, RHta768t.f6rOkeW);
                                Uri uri = (Uri) L0li8.f6rOkeW.getValue();
                                boolean ADIKda5 = a9wpCYS.ADIKda(uri);
                                Object NypfFTf14 = a9wpCYS.NypfFTf();
                                if (ADIKda5 || NypfFTf14 == obj2) {
                                    i11 = i3;
                                    str8 = str14;
                                    skjdi = null;
                                    NypfFTf14 = new Graphics_Xh2PCzxk((Object) uri, bcoboemnl8, skjdi, 15);
                                    a9wpCYS.IlzY9q(NypfFTf14);
                                } else {
                                    i11 = i3;
                                    str8 = str14;
                                    skjdi = null;
                                }
                                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf14, uri);
                                Object NypfFTf15 = a9wpCYS.NypfFTf();
                                if (NypfFTf15 == obj2) {
                                    NypfFTf15 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi);
                                    a9wpCYS.IlzY9q(NypfFTf15);
                                }
                                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf15;
                                Object NypfFTf16 = a9wpCYS.NypfFTf();
                                if (NypfFTf16 == obj2) {
                                    NypfFTf16 = EffectDef_lpDEzQ097.Nz1TwXGk(skjdi);
                                    a9wpCYS.IlzY9q(NypfFTf16);
                                }
                                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) NypfFTf16;
                                DataModel_yluye yluyeVar2 = (DataModel_yluye) rJtgy.f6rOkeW.getValue();
                                Boolean bool = (Boolean) bcoboemnl11.getValue();
                                bool.getClass();
                                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(yluyeVar2) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(umloksz);
                                Object NypfFTf17 = a9wpCYS.NypfFTf();
                                if (HFMOOd6dn2 || NypfFTf17 == obj2) {
                                    bcoboemnl = bcoboemnl12;
                                    bcoboemnl2 = bcoboemnl13;
                                    NypfFTf17 = new FEAMNPWgP(yluyeVar2, ku1ncc8j2, context, bcoboemnl11, umloksz, bcoboemnl2, bcoboemnl, bcoboemnl10, bcoboemnl8, (Skjdi) null);
                                    ku1ncc8j = ku1ncc8j2;
                                    bcoboemnl3 = bcoboemnl10;
                                    z15 = z20;
                                    yluyeVar = yluyeVar2;
                                    a9wpCYS.IlzY9q(NypfFTf17);
                                } else {
                                    bcoboemnl2 = bcoboemnl13;
                                    bcoboemnl3 = bcoboemnl10;
                                    z15 = z20;
                                    bcoboemnl = bcoboemnl12;
                                    yluyeVar = yluyeVar2;
                                    ku1ncc8j = ku1ncc8j2;
                                }
                                EffectDef_wMIEmhTEE.DeqBrqJkz(bool, yluyeVar, (HZG6iE9) NypfFTf17, a9wpCYS);
                                int i14 = 6;
                                switch (((W9XynOIJ) bcoboemnl8.getValue()).ordinal()) {
                                    case 0:
                                        z16 = z22;
                                        z17 = z24;
                                        String str16 = str13;
                                        z18 = z15;
                                        bcOBOeMNL bcoboemnl14 = bcoboemnl;
                                        z19 = z23;
                                        a9wpCYS.rinpGNjq6(-790770966);
                                        List pKfbhz1 = BVWVeKmIb.pKfbhz1(ku1ncc8j, new hmdnWs(13));
                                        String str17 = (String) bcoboemnl2.getValue();
                                        Uri uri2 = ((Boolean) bcoboemnl11.getValue()).booleanValue() ? uri : null;
                                        boolean ADIKda6 = a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(context);
                                        Object NypfFTf18 = a9wpCYS.NypfFTf();
                                        if (ADIKda6 || NypfFTf18 == obj2) {
                                            bcOBOeMNL bcoboemnl15 = bcoboemnl3;
                                            bcOBOeMNL bcoboemnl16 = bcoboemnl2;
                                            NypfFTf18 = new Graphics_In05yeQw(umloksz, bcoboemnl16, context, bcoboemnl14, bcoboemnl15, bcoboemnl8, 8);
                                            bcoboemnl4 = bcoboemnl16;
                                            bcoboemnl5 = bcoboemnl14;
                                            bcoboemnl6 = bcoboemnl15;
                                            a9wpCYS.IlzY9q(NypfFTf18);
                                        } else {
                                            bcoboemnl5 = bcoboemnl14;
                                            bcoboemnl4 = bcoboemnl2;
                                            bcoboemnl6 = bcoboemnl3;
                                        }
                                        dLG4I dlg4i = (dLG4I) NypfFTf18;
                                        boolean ADIKda7 = a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(umloksz);
                                        Object NypfFTf19 = a9wpCYS.NypfFTf();
                                        if (ADIKda7 || NypfFTf19 == obj2) {
                                            NypfFTf19 = new ddm1RwU(ku1ncc8j, context, umloksz, bcoboemnl4, bcoboemnl5, bcoboemnl6, bcoboemnl8, 5);
                                            a9wpCYS.IlzY9q(NypfFTf19);
                                        }
                                        dLG4I dlg4i2 = (dLG4I) NypfFTf19;
                                        boolean ADIKda8 = a9wpCYS.ADIKda(context);
                                        Object NypfFTf20 = a9wpCYS.NypfFTf();
                                        if (ADIKda8 || NypfFTf20 == obj2) {
                                            NypfFTf20 = new Graphics_LOUczobE(ku1ncc8j, 26, context);
                                            a9wpCYS.IlzY9q(NypfFTf20);
                                        }
                                        dLG4I dlg4i3 = (dLG4I) NypfFTf20;
                                        boolean ADIKda9 = a9wpCYS.ADIKda(context);
                                        Object NypfFTf21 = a9wpCYS.NypfFTf();
                                        if (ADIKda9 || NypfFTf21 == obj2) {
                                            NypfFTf21 = new ZW7kEeh8(ku1ncc8j, context);
                                            a9wpCYS.IlzY9q(NypfFTf21);
                                        }
                                        HZG6iE9 hZG6iE9 = (HZG6iE9) NypfFTf21;
                                        boolean ADIKda10 = a9wpCYS.ADIKda(context);
                                        Object NypfFTf22 = a9wpCYS.NypfFTf();
                                        if (ADIKda10 || NypfFTf22 == obj2) {
                                            NypfFTf22 = new ZW7kEeh8(context, ku1ncc8j);
                                            a9wpCYS.IlzY9q(NypfFTf22);
                                        }
                                        HZG6iE9 hZG6iE92 = (HZG6iE9) NypfFTf22;
                                        Object NypfFTf23 = a9wpCYS.NypfFTf();
                                        if (NypfFTf23 == obj2) {
                                            NypfFTf23 = new UeIFbT8(bcoboemnl8, 7);
                                            a9wpCYS.IlzY9q(NypfFTf23);
                                        }
                                        OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf23;
                                        Object NypfFTf24 = a9wpCYS.NypfFTf();
                                        if (NypfFTf24 == obj2) {
                                            NypfFTf24 = new UeIFbT8(bcoboemnl8, 8);
                                            a9wpCYS.IlzY9q(NypfFTf24);
                                        }
                                        OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf24;
                                        Object NypfFTf25 = a9wpCYS.NypfFTf();
                                        if (NypfFTf25 == obj2) {
                                            NypfFTf25 = new MnYsno(ku1ncc8j, 3);
                                            a9wpCYS.IlzY9q(NypfFTf25);
                                        }
                                        dLG4I dlg4i4 = (dLG4I) NypfFTf25;
                                        Object NypfFTf26 = a9wpCYS.NypfFTf();
                                        if (NypfFTf26 == obj2) {
                                            NypfFTf26 = new zwEsaTUr(i14);
                                            a9wpCYS.IlzY9q(NypfFTf26);
                                        }
                                        str9 = str16;
                                        Timeline_vOY1MgJ.UgSSdblux(pKfbhz1, dlg4i, dlg4i2, dlg4i3, hZG6iE9, hZG6iE92, str17, oeH2scV0n, oeH2scV0n2, dlg4i4, uri2, (dLG4I) NypfFTf26, null, a9wpCYS, 918552576);
                                        a9wpCYS.VqSO4Lt(false);
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    case 1:
                                        String str18 = str8;
                                        a9wpCYS.rinpGNjq6(-786866702);
                                        xIoW1C xiow1c = xIoW1C.ul9uLJUM;
                                        xIoW1C K9OlLG = x1tkun == null ? xIoW1C.ul9uLJUM : EffectDef_ZbzY8.K9OlLG(x1tkun.whjgU, x1tkun.ul9uLJUM, x1tkun.ezDzCv6);
                                        DataModel_yluye yluyeVar3 = (DataModel_yluye) bcoboemnl.getValue();
                                        if (yluyeVar3 != null) {
                                            if (!EffectDef_kpF3wsvz.efpUr(yluyeVar3.ADIKda, str18)) {
                                                yluyeVar3 = null;
                                            }
                                            if (yluyeVar3 != null) {
                                                Timeline_CIEeezFy cIEeezFy2 = (Timeline_CIEeezFy) yluyeVar3.AAWjF6fH;
                                                str10 = str18;
                                                cIEeezFy = cIEeezFy2;
                                                NypfFTf = a9wpCYS.NypfFTf();
                                                if (NypfFTf != obj2) {
                                                    str11 = str15;
                                                    bcoboemnl7 = bcoboemnl;
                                                    NypfFTf = new Timeline_puc7ir8(bcoboemnl7, bcoboemnl8, 23);
                                                    a9wpCYS.IlzY9q(NypfFTf);
                                                } else {
                                                    str11 = str15;
                                                    bcoboemnl7 = bcoboemnl;
                                                }
                                                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) NypfFTf;
                                                NypfFTf2 = a9wpCYS.NypfFTf();
                                                if (NypfFTf2 == obj2) {
                                                    NypfFTf2 = new XmFRe(cc6426, bcoboemnl7, bcoboemnl8);
                                                    a9wpCYS.IlzY9q(NypfFTf2);
                                                }
                                                dLG4I dlg4i5 = (dLG4I) NypfFTf2;
                                                ADIKda2 = a9wpCYS.ADIKda(context);
                                                NypfFTf3 = a9wpCYS.NypfFTf();
                                                if (!ADIKda2 || NypfFTf3 == obj2) {
                                                    final int i15 = 0;
                                                    NypfFTf3 = new dLG4I() { // from class: fp74Y6T
                                                        @Override // defpackage.dLG4I
                                                        public final Object invoke(Object obj3) {
                                                            int i16 = i15;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            int i17 = 0;
                                                            bcOBOeMNL bcoboemnl17 = bcoboemnl3;
                                                            Context context3 = context;
                                                            DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                                                            switch (i16) {
                                                                case 0:
                                                                    xIoW1C xiow1c2 = (xIoW1C) obj3;
                                                                    xiow1c2.getClass();
                                                                    int i18 = xiow1c2.whjgU;
                                                                    int i19 = xiow1c2.f6rOkeW;
                                                                    ListIterator listIterator2 = ku1ncc8j3.listIterator();
                                                                    while (true) {
                                                                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                                                        if (!l3yuamda62.hasNext()) {
                                                                            i17 = -1;
                                                                        } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda62.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    if (i17 != -1) {
                                                                        xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                                                                        x1tKun x1tkun2 = (x1tKun) ku1ncc8j3.get(i17);
                                                                        int min = Math.min(i19, i18);
                                                                        x1tKun f6rOkeW2 = x1tKun.f6rOkeW(x1tkun2, null, xiow1c2.ezDzCv6, EffectDef_ZbzY8.nccOKIk2y(i19, i18), min != 720 ? min != 2160 ? "1080p" : "4K" : "720p", null, 0L, System.currentTimeMillis(), 433);
                                                                        ku1ncc8j3.set(i17, f6rOkeW2);
                                                                        EffectDef_VVuLd.l844Z(context3, f6rOkeW2);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    String str19 = (String) obj3;
                                                                    str19.getClass();
                                                                    ListIterator listIterator3 = ku1ncc8j3.listIterator();
                                                                    while (true) {
                                                                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                                                        if (!l3yuamda63.hasNext()) {
                                                                            i17 = -1;
                                                                        } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda63.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    if (i17 != -1 && !EffectDef_kpF3wsvz.efpUr(((x1tKun) ku1ncc8j3.get(i17)).ezDzCv6, str19)) {
                                                                        x1tKun f6rOkeW3 = x1tKun.f6rOkeW((x1tKun) ku1ncc8j3.get(i17), null, 0, str19, null, null, 0L, System.currentTimeMillis(), 443);
                                                                        ku1ncc8j3.set(i17, f6rOkeW3);
                                                                        EffectDef_VVuLd.l844Z(context3, f6rOkeW3);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS.IlzY9q(NypfFTf3);
                                                }
                                                dLG4I dlg4i6 = (dLG4I) NypfFTf3;
                                                ADIKda3 = a9wpCYS.ADIKda(context);
                                                NypfFTf4 = a9wpCYS.NypfFTf();
                                                if (!ADIKda3 || NypfFTf4 == obj2) {
                                                    final int i16 = 1;
                                                    NypfFTf4 = new dLG4I() { // from class: fp74Y6T
                                                        @Override // defpackage.dLG4I
                                                        public final Object invoke(Object obj3) {
                                                            int i162 = i16;
                                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                                            int i17 = 0;
                                                            bcOBOeMNL bcoboemnl17 = bcoboemnl3;
                                                            Context context3 = context;
                                                            DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                                                            switch (i162) {
                                                                case 0:
                                                                    xIoW1C xiow1c2 = (xIoW1C) obj3;
                                                                    xiow1c2.getClass();
                                                                    int i18 = xiow1c2.whjgU;
                                                                    int i19 = xiow1c2.f6rOkeW;
                                                                    ListIterator listIterator2 = ku1ncc8j3.listIterator();
                                                                    while (true) {
                                                                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                                                        if (!l3yuamda62.hasNext()) {
                                                                            i17 = -1;
                                                                        } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda62.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    if (i17 != -1) {
                                                                        xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                                                                        x1tKun x1tkun2 = (x1tKun) ku1ncc8j3.get(i17);
                                                                        int min = Math.min(i19, i18);
                                                                        x1tKun f6rOkeW2 = x1tKun.f6rOkeW(x1tkun2, null, xiow1c2.ezDzCv6, EffectDef_ZbzY8.nccOKIk2y(i19, i18), min != 720 ? min != 2160 ? "1080p" : "4K" : "720p", null, 0L, System.currentTimeMillis(), 433);
                                                                        ku1ncc8j3.set(i17, f6rOkeW2);
                                                                        EffectDef_VVuLd.l844Z(context3, f6rOkeW2);
                                                                        break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    String str19 = (String) obj3;
                                                                    str19.getClass();
                                                                    ListIterator listIterator3 = ku1ncc8j3.listIterator();
                                                                    while (true) {
                                                                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                                                        if (!l3yuamda63.hasNext()) {
                                                                            i17 = -1;
                                                                        } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda63.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    if (i17 != -1 && !EffectDef_kpF3wsvz.efpUr(((x1tKun) ku1ncc8j3.get(i17)).ezDzCv6, str19)) {
                                                                        x1tKun f6rOkeW3 = x1tKun.f6rOkeW((x1tKun) ku1ncc8j3.get(i17), null, 0, str19, null, null, 0L, System.currentTimeMillis(), 443);
                                                                        ku1ncc8j3.set(i17, f6rOkeW3);
                                                                        EffectDef_VVuLd.l844Z(context3, f6rOkeW3);
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                            return rHta768t;
                                                        }
                                                    };
                                                    a9wpCYS.IlzY9q(NypfFTf4);
                                                }
                                                dLG4I dlg4i7 = (dLG4I) NypfFTf4;
                                                NypfFTf5 = a9wpCYS.NypfFTf();
                                                if (NypfFTf5 == obj2) {
                                                    NypfFTf5 = new Xr07VNX(ku1ncc8j, bcoboemnl3, 2);
                                                    a9wpCYS.IlzY9q(NypfFTf5);
                                                }
                                                int i17 = i11 >> 6;
                                                int i18 = ((i11 >> 9) & 14) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & 458752);
                                                String str19 = str13;
                                                xIoW1C xiow1c2 = K9OlLG;
                                                boolean z26 = z14;
                                                boolean z27 = z15;
                                                Timeline_G5BExk.f6rOkeW(str10, str11, oeH2scV0n3, dlg4i5, cIEeezFy, xiow1c2, dlg4i6, dlg4i7, (OeH2scV0n) NypfFTf5, str19, z27, false, z26, z22, z23, z24, null, a9wpCYS, ((i11 << 21) & 1879048192) | 100666752, i18, 67584);
                                                z18 = z27;
                                                z16 = z22;
                                                z19 = z23;
                                                z17 = z24;
                                                z14 = z26;
                                                a9wpCYS.VqSO4Lt(false);
                                                str9 = str19;
                                                str6 = str9;
                                                z10 = z16;
                                                z12 = z14;
                                                z13 = z19;
                                                z9 = z17;
                                                z11 = z18;
                                                w9XynOIJ2 = w9XynOIJ4;
                                                str5 = str12;
                                                break;
                                            }
                                        }
                                        str10 = str18;
                                        cIEeezFy = null;
                                        NypfFTf = a9wpCYS.NypfFTf();
                                        if (NypfFTf != obj2) {
                                        }
                                        OeH2scV0n oeH2scV0n32 = (OeH2scV0n) NypfFTf;
                                        NypfFTf2 = a9wpCYS.NypfFTf();
                                        if (NypfFTf2 == obj2) {
                                        }
                                        dLG4I dlg4i52 = (dLG4I) NypfFTf2;
                                        ADIKda2 = a9wpCYS.ADIKda(context);
                                        NypfFTf3 = a9wpCYS.NypfFTf();
                                        if (!ADIKda2) {
                                        }
                                        final int i152 = 0;
                                        NypfFTf3 = new dLG4I() { // from class: fp74Y6T
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj3) {
                                                int i162 = i152;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                int i172 = 0;
                                                bcOBOeMNL bcoboemnl17 = bcoboemnl3;
                                                Context context3 = context;
                                                DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                                                switch (i162) {
                                                    case 0:
                                                        xIoW1C xiow1c22 = (xIoW1C) obj3;
                                                        xiow1c22.getClass();
                                                        int i182 = xiow1c22.whjgU;
                                                        int i19 = xiow1c22.f6rOkeW;
                                                        ListIterator listIterator2 = ku1ncc8j3.listIterator();
                                                        while (true) {
                                                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                                            if (!l3yuamda62.hasNext()) {
                                                                i172 = -1;
                                                            } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda62.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                i172++;
                                                            }
                                                        }
                                                        if (i172 != -1) {
                                                            xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                                                            x1tKun x1tkun2 = (x1tKun) ku1ncc8j3.get(i172);
                                                            int min = Math.min(i19, i182);
                                                            x1tKun f6rOkeW2 = x1tKun.f6rOkeW(x1tkun2, null, xiow1c22.ezDzCv6, EffectDef_ZbzY8.nccOKIk2y(i19, i182), min != 720 ? min != 2160 ? "1080p" : "4K" : "720p", null, 0L, System.currentTimeMillis(), 433);
                                                            ku1ncc8j3.set(i172, f6rOkeW2);
                                                            EffectDef_VVuLd.l844Z(context3, f6rOkeW2);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        String str192 = (String) obj3;
                                                        str192.getClass();
                                                        ListIterator listIterator3 = ku1ncc8j3.listIterator();
                                                        while (true) {
                                                            l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                                            if (!l3yuamda63.hasNext()) {
                                                                i172 = -1;
                                                            } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda63.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                i172++;
                                                            }
                                                        }
                                                        if (i172 != -1 && !EffectDef_kpF3wsvz.efpUr(((x1tKun) ku1ncc8j3.get(i172)).ezDzCv6, str192)) {
                                                            x1tKun f6rOkeW3 = x1tKun.f6rOkeW((x1tKun) ku1ncc8j3.get(i172), null, 0, str192, null, null, 0L, System.currentTimeMillis(), 443);
                                                            ku1ncc8j3.set(i172, f6rOkeW3);
                                                            EffectDef_VVuLd.l844Z(context3, f6rOkeW3);
                                                            break;
                                                        }
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS.IlzY9q(NypfFTf3);
                                        dLG4I dlg4i62 = (dLG4I) NypfFTf3;
                                        ADIKda3 = a9wpCYS.ADIKda(context);
                                        NypfFTf4 = a9wpCYS.NypfFTf();
                                        if (!ADIKda3) {
                                        }
                                        final int i162 = 1;
                                        NypfFTf4 = new dLG4I() { // from class: fp74Y6T
                                            @Override // defpackage.dLG4I
                                            public final Object invoke(Object obj3) {
                                                int i1622 = i162;
                                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                                int i172 = 0;
                                                bcOBOeMNL bcoboemnl17 = bcoboemnl3;
                                                Context context3 = context;
                                                DataModel_ku1nCC8J ku1ncc8j3 = ku1ncc8j;
                                                switch (i1622) {
                                                    case 0:
                                                        xIoW1C xiow1c22 = (xIoW1C) obj3;
                                                        xiow1c22.getClass();
                                                        int i182 = xiow1c22.whjgU;
                                                        int i19 = xiow1c22.f6rOkeW;
                                                        ListIterator listIterator2 = ku1ncc8j3.listIterator();
                                                        while (true) {
                                                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                                            if (!l3yuamda62.hasNext()) {
                                                                i172 = -1;
                                                            } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda62.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                i172++;
                                                            }
                                                        }
                                                        if (i172 != -1) {
                                                            xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                                                            x1tKun x1tkun2 = (x1tKun) ku1ncc8j3.get(i172);
                                                            int min = Math.min(i19, i182);
                                                            x1tKun f6rOkeW2 = x1tKun.f6rOkeW(x1tkun2, null, xiow1c22.ezDzCv6, EffectDef_ZbzY8.nccOKIk2y(i19, i182), min != 720 ? min != 2160 ? "1080p" : "4K" : "720p", null, 0L, System.currentTimeMillis(), 433);
                                                            ku1ncc8j3.set(i172, f6rOkeW2);
                                                            EffectDef_VVuLd.l844Z(context3, f6rOkeW2);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        String str192 = (String) obj3;
                                                        str192.getClass();
                                                        ListIterator listIterator3 = ku1ncc8j3.listIterator();
                                                        while (true) {
                                                            l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                                            if (!l3yuamda63.hasNext()) {
                                                                i172 = -1;
                                                            } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda63.next()).l844Z, (String) bcoboemnl17.getValue())) {
                                                                i172++;
                                                            }
                                                        }
                                                        if (i172 != -1 && !EffectDef_kpF3wsvz.efpUr(((x1tKun) ku1ncc8j3.get(i172)).ezDzCv6, str192)) {
                                                            x1tKun f6rOkeW3 = x1tKun.f6rOkeW((x1tKun) ku1ncc8j3.get(i172), null, 0, str192, null, null, 0L, System.currentTimeMillis(), 443);
                                                            ku1ncc8j3.set(i172, f6rOkeW3);
                                                            EffectDef_VVuLd.l844Z(context3, f6rOkeW3);
                                                            break;
                                                        }
                                                        break;
                                                }
                                                return rHta768t;
                                            }
                                        };
                                        a9wpCYS.IlzY9q(NypfFTf4);
                                        dLG4I dlg4i72 = (dLG4I) NypfFTf4;
                                        NypfFTf5 = a9wpCYS.NypfFTf();
                                        if (NypfFTf5 == obj2) {
                                        }
                                        int i172 = i11 >> 6;
                                        int i182 = ((i11 >> 9) & 14) | (i172 & 896) | (i172 & 7168) | (57344 & i172) | (i172 & 458752);
                                        String str192 = str13;
                                        xIoW1C xiow1c22 = K9OlLG;
                                        boolean z262 = z14;
                                        boolean z272 = z15;
                                        Timeline_G5BExk.f6rOkeW(str10, str11, oeH2scV0n32, dlg4i52, cIEeezFy, xiow1c22, dlg4i62, dlg4i72, (OeH2scV0n) NypfFTf5, str192, z272, false, z262, z22, z23, z24, null, a9wpCYS, ((i11 << 21) & 1879048192) | 100666752, i182, 67584);
                                        z18 = z272;
                                        z16 = z22;
                                        z19 = z23;
                                        z17 = z24;
                                        z14 = z262;
                                        a9wpCYS.VqSO4Lt(false);
                                        str9 = str192;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                    case 2:
                                        if (AccountPolicyManager.checkFeatureOrNotify(context, "export")) {
                                            a9wpCYS.rinpGNjq6(-781802945);
                                            xIoW1C xiow1c3 = xIoW1C.ul9uLJUM;
                                            xIoW1C K9OlLG2 = x1tkun == null ? xIoW1C.ul9uLJUM : EffectDef_ZbzY8.K9OlLG(x1tkun.whjgU, x1tkun.ul9uLJUM, x1tkun.ezDzCv6);
                                            Object NypfFTf27 = a9wpCYS.NypfFTf();
                                            if (NypfFTf27 == obj2) {
                                                NypfFTf27 = new UeIFbT8(bcoboemnl8, i14);
                                                a9wpCYS.IlzY9q(NypfFTf27);
                                            }
                                            OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf27;
                                            Object NypfFTf28 = a9wpCYS.NypfFTf();
                                            if (NypfFTf28 == obj2) {
                                                NypfFTf28 = new Timeline_puc7ir8(bcoboemnl9, bcoboemnl8, 22);
                                                a9wpCYS.IlzY9q(NypfFTf28);
                                            }
                                            EffectDef_wMIEmhTEE.ETXmI(str8, str15, oeH2scV0n4, (OeH2scV0n) NypfFTf28, K9OlLG2, cc6426.HFMOOd6dn(), null, a9wpCYS, 3456);
                                            a9wpCYS.VqSO4Lt(false);
                                        } else {
                                            bcoboemnl8.setValue(W9XynOIJ.AAWjF6fH);
                                        }
                                        z16 = z22;
                                        z17 = z24;
                                        str9 = str13;
                                        z18 = z15;
                                        z19 = z23;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    case 3:
                                        a9wpCYS.rinpGNjq6(-782869965);
                                        Object NypfFTf29 = a9wpCYS.NypfFTf();
                                        if (NypfFTf29 == obj2) {
                                            NypfFTf29 = new UeIFbT8(bcoboemnl8, 9);
                                            a9wpCYS.IlzY9q(NypfFTf29);
                                        }
                                        OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf29;
                                        Object NypfFTf30 = a9wpCYS.NypfFTf();
                                        if (NypfFTf30 == obj2) {
                                            NypfFTf30 = new Timeline_puc7ir8(bcoboemnl9, bcoboemnl8, 24);
                                            a9wpCYS.IlzY9q(NypfFTf30);
                                        }
                                        OeH2scV0n oeH2scV0n6 = (OeH2scV0n) NypfFTf30;
                                        Object NypfFTf31 = a9wpCYS.NypfFTf();
                                        if (NypfFTf31 == obj2) {
                                            NypfFTf31 = new UeIFbT8(bcoboemnl8, 10);
                                            a9wpCYS.IlzY9q(NypfFTf31);
                                        }
                                        EffectDef_BglaSBzKQ.AAWjF6fH(oeH2scV0n5, oeH2scV0n6, (OeH2scV0n) NypfFTf31, null, a9wpCYS, 438);
                                        a9wpCYS.VqSO4Lt(false);
                                        z16 = z22;
                                        z17 = z24;
                                        str9 = str13;
                                        z18 = z15;
                                        z19 = z23;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    case 4:
                                        a9wpCYS.rinpGNjq6(-781989131);
                                        Object NypfFTf32 = a9wpCYS.NypfFTf();
                                        if (NypfFTf32 == obj2) {
                                            NypfFTf32 = new Timeline_puc7ir8(bcoboemnl9, bcoboemnl8, 21);
                                            a9wpCYS.IlzY9q(NypfFTf32);
                                        }
                                        Timeline_lEaEuxc.ADIKda((OeH2scV0n) NypfFTf32, null, a9wpCYS, 6);
                                        a9wpCYS.VqSO4Lt(false);
                                        z16 = z22;
                                        z17 = z24;
                                        str9 = str13;
                                        z18 = z15;
                                        z19 = z23;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    case 5:
                                        a9wpCYS.rinpGNjq6(-782317328);
                                        Object NypfFTf33 = a9wpCYS.NypfFTf();
                                        if (NypfFTf33 == obj2) {
                                            NypfFTf33 = new UeIFbT8(bcoboemnl8, 5);
                                            a9wpCYS.IlzY9q(NypfFTf33);
                                        }
                                        OeH2scV0n oeH2scV0n7 = (OeH2scV0n) NypfFTf33;
                                        Object NypfFTf34 = a9wpCYS.NypfFTf();
                                        if (NypfFTf34 == obj2) {
                                            NypfFTf34 = new Timeline_puc7ir8(bcoboemnl9, bcoboemnl8, 20);
                                            a9wpCYS.IlzY9q(NypfFTf34);
                                        }
                                        EffectDef_mkhcLAB.kYyJL6z(oeH2scV0n7, (OeH2scV0n) NypfFTf34, null, a9wpCYS, 54);
                                        a9wpCYS.VqSO4Lt(false);
                                        z16 = z22;
                                        z17 = z24;
                                        str9 = str13;
                                        z18 = z15;
                                        z19 = z23;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    case 6:
                                        if (AccountPolicyManager.checkFeatureOrNotify(context, "plugins")) {
                                            a9wpCYS.rinpGNjq6(-782509497);
                                            Object NypfFTf35 = a9wpCYS.NypfFTf();
                                            if (NypfFTf35 == obj2) {
                                                NypfFTf35 = new UeIFbT8(bcoboemnl8, 4);
                                                a9wpCYS.IlzY9q(NypfFTf35);
                                            }
                                            PoseTrack_DlZn4.ul9uLJUM((OeH2scV0n) NypfFTf35, null, a9wpCYS, 6);
                                            a9wpCYS.VqSO4Lt(false);
                                        } else {
                                            bcoboemnl8.setValue(W9XynOIJ.ADIKda);
                                        }
                                        z16 = z22;
                                        z17 = z24;
                                        str9 = str13;
                                        z18 = z15;
                                        z19 = z23;
                                        str6 = str9;
                                        z10 = z16;
                                        z12 = z14;
                                        z13 = z19;
                                        z9 = z17;
                                        z11 = z18;
                                        w9XynOIJ2 = w9XynOIJ4;
                                        str5 = str12;
                                        break;
                                    default:
                                        throw lwH0w.UgSSdblux(944326774, a9wpCYS, false);
                                }
                            }
                            v1apS = a9wpCYS.v1apS();
                            if (v1apS == null) {
                                v1apS.ul9uLJUM = new HZG6iE9() { // from class: oejOvA
                                    @Override // defpackage.HZG6iE9
                                    public final Object invoke(Object obj3, Object obj4) {
                                        ((Integer) obj4).getClass();
                                        Timeline_lw0.ul9uLJUM(W9XynOIJ.this, str5, str6, z11, z12, z10, z13, z9, (PoseTrack_A9wpCYS) obj3, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i10 = UI_i9;
                        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
                        }
                        v1apS = a9wpCYS.v1apS();
                        if (v1apS == null) {
                        }
                    }
                    z7 = z2;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    Ads_i8 = i2 & 64;
                    if (Ads_i8 != 0) {
                    }
                    UI_i9 = i2 & Token.CATCH;
                    if (UI_i9 != 0) {
                    }
                    i10 = UI_i9;
                    if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
                    }
                    v1apS = a9wpCYS.v1apS();
                    if (v1apS == null) {
                    }
                }
                z6 = Ads_z;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                z7 = z2;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                Ads_i8 = i2 & 64;
                if (Ads_i8 != 0) {
                }
                UI_i9 = i2 & Token.CATCH;
                if (UI_i9 != 0) {
                }
                i10 = UI_i9;
                if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
                }
                v1apS = a9wpCYS.v1apS();
                if (v1apS == null) {
                }
            }
            str4 = str2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            z6 = Ads_z;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            z7 = z2;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            Ads_i8 = i2 & 64;
            if (Ads_i8 != 0) {
            }
            UI_i9 = i2 & Token.CATCH;
            if (UI_i9 != 0) {
            }
            i10 = UI_i9;
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
            }
        }
        str3 = str;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str4 = str2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        z6 = Ads_z;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        z7 = z2;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        Ads_i8 = i2 & 64;
        if (Ads_i8 != 0) {
        }
        UI_i9 = i2 & Token.CATCH;
        if (UI_i9 != 0) {
        }
        i10 = UI_i9;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static void v1apS(List list, Map map, nAQQfTi9 naqqfti9, I8btPwT5k i8btPwT5k) {
        int i;
        int i2;
        float[] fArr;
        int i3;
        if (list.isEmpty()) {
            return;
        }
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        int i4 = 1;
        int i5 = 2;
        yzolvGg.add(new float[]{UhKhm3qDn(map, "aR", 0.11f), UhKhm3qDn(map, "aG", 0.73f), UhKhm3qDn(map, "aB", 0.33f)});
        float f = 1.0f;
        yzolvGg.add(new float[]{UhKhm3qDn(map, "bR", 0.39f), UhKhm3qDn(map, "bG", 0.82f), UhKhm3qDn(map, "bB", 1.0f)});
        if (wZgCypW("cOn", map)) {
            yzolvGg.add(new float[]{UhKhm3qDn(map, "cR", 0.37f), UhKhm3qDn(map, "cG", 0.36f), UhKhm3qDn(map, "cB", 0.9f)});
        }
        if (wZgCypW("dOn", map)) {
            yzolvGg.add(new float[]{UhKhm3qDn(map, "dR", 1.0f), UhKhm3qDn(map, "dG", 0.18f), UhKhm3qDn(map, "dB", 0.33f)});
        }
        keVpa AAWjF6fH2 = Timeline_xc1.AAWjF6fH(yzolvGg);
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        int JYycKj = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "mode", TimelineKeyframeEngine.ezDzCv6));
        float UhKhm3qDn = UhKhm3qDn(map, "shift", TimelineKeyframeEngine.ezDzCv6);
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "seed", 1.0f));
        int JYycKj3 = ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "blend", TimelineKeyframeEngine.ezDzCv6));
        float UhKhm3qDn2 = UhKhm3qDn(map, "amount", 1.0f);
        if (UhKhm3qDn2 <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        int l844Z2 = AAWjF6fH2.l844Z();
        float[] nRQYckxJL = JYycKj == 0 ? nRQYckxJL(list, ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, "source", TimelineKeyframeEngine.ezDzCv6)), UhKhm3qDn(map, "orderAngle", TimelineKeyframeEngine.ezDzCv6), JYycKj2, naqqfti9, i8btPwT5k) : null;
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            r5si7mVN r5si7mvn = (r5si7mVN) obj;
            if (JYycKj == i4) {
                i = i4;
                i2 = i5;
                fArr = (float[]) AAWjF6fH2.get(EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc(r5si7mvn.f6rOkeW, JYycKj2, 91) * l844Z2), 0, l844Z2 - 1));
            } else if (JYycKj != i5) {
                nRQYckxJL.getClass();
                float f3 = nRQYckxJL[i6] + UhKhm3qDn;
                if (f3 < f2 || f3 > f) {
                    i3 = i4;
                    i2 = i5;
                    f3 -= (float) Math.floor(f3);
                } else {
                    i3 = i4;
                    i2 = i5;
                }
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(r12), 0, l844Z2 - 2);
                float[] fArr2 = (float[]) AAWjF6fH2.get(Nz1TwXGk);
                i = i3;
                float[] fArr3 = (float[]) AAWjF6fH2.get(Nz1TwXGk + 1);
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((f3 * (l844Z2 - 1)) - Nz1TwXGk, f2, f);
                float DeqBrqJkz = DeqBrqJkz(fArr2[0], fArr3[0], j8bBm6Bc);
                float DeqBrqJkz2 = DeqBrqJkz(fArr2[i], fArr3[i], j8bBm6Bc);
                float DeqBrqJkz3 = DeqBrqJkz(fArr2[i2], fArr3[i2], j8bBm6Bc);
                fArr = new float[3];
                fArr[0] = DeqBrqJkz;
                fArr[i] = DeqBrqJkz2;
                fArr[i2] = DeqBrqJkz3;
            } else {
                i = i4;
                i2 = i5;
                float f4 = (l844Z2 * UhKhm3qDn) + r5si7mvn.f6rOkeW;
                float floor = (float) Math.floor(f4);
                int Ads_i8 = ((((int) floor) % l844Z2) + l844Z2) % l844Z2;
                float[] fArr4 = (float[]) AAWjF6fH2.get(Ads_i8);
                float[] fArr5 = (float[]) AAWjF6fH2.get((Ads_i8 + 1) % l844Z2);
                float f5 = f4 - floor;
                float DeqBrqJkz4 = DeqBrqJkz(fArr4[0], fArr5[0], f5);
                float DeqBrqJkz5 = DeqBrqJkz(fArr4[i], fArr5[i], f5);
                float DeqBrqJkz6 = DeqBrqJkz(fArr4[i2], fArr5[i2], f5);
                float[] fArr6 = new float[3];
                fArr6[0] = DeqBrqJkz4;
                fArr6[i] = DeqBrqJkz5;
                fArr6[i2] = DeqBrqJkz6;
                fArr = fArr6;
            }
            r5si7mvn.pCMOplmOO(fArr[0], fArr[i], fArr[i2], UhKhm3qDn2, JYycKj3);
            i4 = i;
            i6 = i7;
            i5 = i2;
            f2 = TimelineKeyframeEngine.ezDzCv6;
            f = 1.0f;
        }
    }

    public static int vMWSEP5G(int i, String str, Map map) {
        return ModelVideoImportPipeline.JYycKj(UhKhm3qDn(map, str, i));
    }

    public static final float[] vm8bbaTX(dLG4I dlg4i) {
        float[] fArr = new float[1440];
        for (int i = 0; i < 720; i++) {
            DataModel_yluye yluyeVar = (DataModel_yluye) dlg4i.invoke(Float.valueOf((6.2831855f * i) / 720.0f));
            float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
            float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
            int i2 = i * 2;
            fArr[i2] = floatValue;
            fArr[i2 + 1] = floatValue2;
        }
        return fArr;
    }

    public static float[] vnhhF08tq(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        for (int i = 0; i < 9; i++) {
            int i2 = i % 3;
            int i3 = (i / 3) * 3;
            fArr3[i] = (fArr[i3 + 2] * fArr2[i2 + 6]) + (fArr[i3 + 1] * fArr2[i2 + 3]) + (fArr[i3] * fArr2[i2]);
        }
        return fArr3;
    }

    public static float w1oFEcp8(float f, float f2, float f3) {
        float floor = (float) Math.floor(f);
        float floor2 = (float) Math.floor(f2);
        float floor3 = (float) Math.floor(f3);
        int i = (int) floor;
        int i2 = (int) floor2;
        int i3 = (int) floor3;
        float ICM9sxe = ICM9sxe(f - floor);
        float ICM9sxe2 = ICM9sxe(f2 - floor2);
        float ICM9sxe3 = ICM9sxe(f3 - floor3);
        int i4 = i + 1;
        int i5 = i2 + 1;
        float DeqBrqJkz = DeqBrqJkz(DeqBrqJkz(HyZdy(i, i2, i3), HyZdy(i4, i2, i3), ICM9sxe), DeqBrqJkz(HyZdy(i, i5, i3), HyZdy(i4, i5, i3), ICM9sxe), ICM9sxe2);
        int i6 = i3 + 1;
        return DeqBrqJkz(DeqBrqJkz, DeqBrqJkz(DeqBrqJkz(HyZdy(i, i2, i6), HyZdy(i4, i2, i6), ICM9sxe), DeqBrqJkz(HyZdy(i, i5, i6), HyZdy(i4, i5, i6), ICM9sxe), ICM9sxe2), ICM9sxe3);
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = pCMOplmOO;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Code", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(9.4f, 16.6f, 4.8f, 12.0f);
        HFMOOd6dn2.ADIKda(4.6f, -4.6f);
        HFMOOd6dn2.pCMOplmOO(8.0f, 6.0f);
        HFMOOd6dn2.ADIKda(-6.0f, 6.0f);
        v9PYFr2V.LjzdkTaiR(HFMOOd6dn2, 6.0f, 6.0f, 1.4f, -1.4f);
        HFMOOd6dn2.AAWjF6fH(14.6f, 16.6f);
        HFMOOd6dn2.ADIKda(4.6f, -4.6f);
        HFMOOd6dn2.ADIKda(-4.6f, -4.6f);
        HFMOOd6dn2.pCMOplmOO(16.0f, 6.0f);
        HFMOOd6dn2.ADIKda(6.0f, 6.0f);
        v9PYFr2V.LjzdkTaiR(HFMOOd6dn2, -6.0f, 6.0f, -1.4f, -1.4f);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        pCMOplmOO = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 wG8XtF() {
        PKZt48 pKZt48 = HFMOOd6dn;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.BlurCircular", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(10.0f, 9.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 13.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(7.0f, 9.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 16.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(7.0f, 13.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(10.0f, 7.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 9.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 7.5f);
        HFMOOd6dn2.l844Z(0.28f, TimelineKeyframeEngine.ezDzCv6, 0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.0f, 13.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(17.0f, 9.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 2.0f);
        HFMOOd6dn2.ul9uLJUM(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        HFMOOd6dn2.ETXmI(4.48f, 10.0f, 10.0f, 10.0f);
        HFMOOd6dn2.ETXmI(10.0f, -4.48f, 10.0f, -10.0f);
        HFMOOd6dn2.QVd7WzeM(17.52f, 2.0f, 12.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 20.0f);
        HFMOOd6dn2.l844Z(-4.42f, TimelineKeyframeEngine.ezDzCv6, -8.0f, -3.58f, -8.0f, -8.0f);
        HFMOOd6dn2.ETXmI(3.58f, -8.0f, 8.0f, -8.0f);
        HFMOOd6dn2.ETXmI(8.0f, 3.58f, 8.0f, 8.0f);
        HFMOOd6dn2.ETXmI(-3.58f, 8.0f, -8.0f, 8.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 16.5f);
        HFMOOd6dn2.l844Z(-0.28f, TimelineKeyframeEngine.ezDzCv6, -0.5f, 0.22f, -0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.22f, 0.5f, 0.5f, 0.5f);
        HFMOOd6dn2.ETXmI(0.5f, -0.22f, 0.5f, -0.5f);
        HFMOOd6dn2.ETXmI(-0.22f, -0.5f, -0.5f, -0.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(14.0f, 13.0f);
        HFMOOd6dn2.l844Z(-0.55f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 0.45f, -1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(0.45f, 1.0f, 1.0f, 1.0f);
        HFMOOd6dn2.ETXmI(1.0f, -0.45f, 1.0f, -1.0f);
        HFMOOd6dn2.ETXmI(-0.45f, -1.0f, -1.0f, -1.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        HFMOOd6dn = whjgU2;
        return whjgU2;
    }

    public static boolean wZgCypW(String str, Map map) {
        return UhKhm3qDn(map, str, TimelineKeyframeEngine.ezDzCv6) >= 0.5f;
    }

    public static final GXIrryl0 whjgU(String str, Map map) {
        H2ruV h2ruV = (H2ruV) map.get(str);
        if (h2ruV == null) {
            return null;
        }
        float f = h2ruV.f6rOkeW;
        float f2 = h2ruV.whjgU;
        return new GXIrryl0((Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    public static ib3rYY y5Wb1RRUB(ib3rYY ib3ryy, dLG4I dlg4i, dLG4I dlg4i2, dLG4I dlg4i3, HZG6iE9 hZG6iE9) {
        int i;
        ArrayList arrayList;
        u6rhnCywH u6rhncywh;
        dLG4I dlg4i4 = dlg4i;
        ib3ryy.getClass();
        List<u6rhnCywH> list = ib3ryy.pCMOplmOO;
        if (list == null || !list.isEmpty()) {
            for (u6rhnCywH u6rhncywh2 : list) {
                if (u6rhncywh2.AAWjF6fH != null && ((Boolean) dlg4i4.invoke(u6rhncywh2)).booleanValue()) {
                    int i2 = 10;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (u6rhnCywH u6rhncywh3 : list) {
                        kyNQXH7st kynqxh7st = u6rhncywh3.AAWjF6fH;
                        String str = u6rhncywh3.f6rOkeW;
                        float f = u6rhncywh3.UgSSdblux;
                        float f2 = u6rhncywh3.HFMOOd6dn;
                        if (kynqxh7st == null || !((Boolean) dlg4i4.invoke(u6rhncywh3)).booleanValue()) {
                            i = i2;
                            arrayList = arrayList2;
                        } else {
                            WEjjVK wEjjVK = (WEjjVK) dlg4i2.invoke(kynqxh7st.f6rOkeW);
                            if (wEjjVK != null) {
                                WEjjVK l844Z2 = kynqxh7st.whjgU.l844Z(wEjjVK);
                                Object VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.x");
                                Object VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", str, ":pos.y");
                                List list2 = (List) dlg4i3.invoke(VqSO4Lt);
                                List<AXn6vn2N> list3 = (List) dlg4i3.invoke(VqSO4Lt2);
                                if (list2.isEmpty() && list3.isEmpty()) {
                                    i = i2;
                                    arrayList = arrayList2;
                                    u6rhncywh = u6rhncywh3;
                                } else {
                                    if (list2.isEmpty()) {
                                        arrayList = arrayList2;
                                        u6rhncywh = u6rhncywh3;
                                    } else {
                                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list2, i2));
                                        Iterator it = list2.iterator();
                                        while (it.hasNext()) {
                                            AXn6vn2N aXn6vn2N = (AXn6vn2N) it.next();
                                            arrayList3.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, l844Z2.ezDzCv6(aXn6vn2N.QVd7WzeM, DepthMeshTextureRenderer.lfEweIeJ(list3, aXn6vn2N.AAWjF6fH, f2)), null, null, null, 0, null, null, null, null, 2043));
                                            it = it;
                                            arrayList2 = arrayList2;
                                            u6rhncywh3 = u6rhncywh3;
                                        }
                                        arrayList = arrayList2;
                                        u6rhncywh = u6rhncywh3;
                                        hZG6iE9.invoke(VqSO4Lt, arrayList3);
                                    }
                                    if (list3.isEmpty()) {
                                        i = 10;
                                    } else {
                                        i = 10;
                                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                        for (AXn6vn2N aXn6vn2N2 : list3) {
                                            arrayList4.add(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, l844Z2.ul9uLJUM(DepthMeshTextureRenderer.lfEweIeJ(list2, aXn6vn2N2.AAWjF6fH, f), aXn6vn2N2.QVd7WzeM), null, null, null, 0, null, null, null, null, 2043));
                                        }
                                        hZG6iE9.invoke(VqSO4Lt2, arrayList4);
                                    }
                                }
                                u6rhncywh3 = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z2.ezDzCv6(f, f2), l844Z2.ul9uLJUM(f, f2), false, null, null, 415);
                            } else {
                                i = i2;
                                u6rhncywh3 = u6rhnCywH.f6rOkeW(u6rhncywh3, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 511);
                                arrayList2.add(u6rhncywh3);
                                i2 = i;
                                dlg4i4 = dlg4i;
                            }
                        }
                        arrayList2 = arrayList;
                        arrayList2.add(u6rhncywh3);
                        i2 = i;
                        dlg4i4 = dlg4i;
                    }
                    return ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList2, null, 383);
                }
                dlg4i4 = dlg4i;
            }
        }
        return ib3ryy;
    }

    public static final boolean yzolvGg(boolean Ads_z, hDB7w hdb7w, int i) {
        if (Ads_z) {
            if (hdb7w.ezDzCv6() > i) {
                return true;
            }
            return hdb7w.ezDzCv6() == i && hdb7w.ul9uLJUM() > 0;
        }
        if (hdb7w.ezDzCv6() < i) {
            return true;
        }
        return hdb7w.ezDzCv6() == i && hdb7w.ul9uLJUM() < 0;
    }

    public abstract void Je7HgT(Object obj);

    public abstract void VIhQS3(O2U4fKawy o2U4fKawy);
}
