package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class n {
    public static final ArrayList f6rOkeW = new ArrayList();
    public static final Pattern whjgU = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static String AAWjF6fH(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static yvIgG ADIKda(String str) {
        Matcher matcher = whjgU.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            Integer.parseInt(group, 16);
            return new yvIgG(group2 != null ? Integer.parseInt(group2) : 0, 3);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int HFMOOd6dn(String str, String str2) {
        yvIgG ADIKda;
        switch (str.hashCode()) {
            case -2123537834:
                return str.equals("audio/eac3-joc") ? 18 : 0;
            case -1365340241:
                if (str.equals("audio/vnd.dts.hd;profile=lbr")) {
                    return 8;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    return 7;
                }
                break;
            case -53558318:
                if (!str.equals("audio/mp4a-latm") || str2 == null || (ADIKda = ADIKda(str2)) == null) {
                    return 0;
                }
                return ADIKda.f6rOkeW();
            case 187078296:
                if (str.equals("audio/ac3")) {
                    return 5;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    return 17;
                }
                break;
            case 187081724:
                if (str.equals("audio/dsd")) {
                    return 31;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=Ads_p2")) {
                    return 30;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    return 6;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    return 9;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    return 20;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    return 8;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    return 14;
                }
                break;
        }
    }

    public static int UgSSdblux(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (f6rOkeW(str)) {
            return 1;
        }
        if (whjgU(str)) {
            return 2;
        }
        if ("text".equals(AAWjF6fH(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if (ezDzCv6(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f6rOkeW;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        Analytics_hLre3N.K9OlLG();
        return 0;
    }

    public static boolean ezDzCv6(String str) {
        return "image".equals(AAWjF6fH(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean f6rOkeW(String str) {
        return "audio".equals(AAWjF6fH(str));
    }

    public static String l844Z(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case Token.ASSIGN_BITAND /* 96 */:
            case Token.ASSIGN_LSH /* 97 */:
            case Token.ASSIGN_RSH /* 98 */:
            case Token.ASSIGN_URSH /* 99 */:
            case 100:
            case Token.ASSIGN_SUB /* 101 */:
                return "video/mpeg2";
            case Token.ASSIGN_MUL /* 102 */:
            case Token.ASSIGN_DIV /* 103 */:
            case Token.ASSIGN_MOD /* 104 */:
                return "audio/mp4a-latm";
            case 105:
            case Token.COLON /* 107 */:
                return "audio/mpeg";
            case Token.HOOK /* 106 */:
                return "video/mpeg";
            case Token.OR /* 108 */:
                return "image/jpeg";
            default:
                switch (i) {
                    case Token.YIELD_STAR /* 169 */:
                    case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                        return "audio/vnd.dts";
                    case 170:
                    case Token.TEMPLATE_CHARS /* 171 */:
                        return "audio/vnd.dts.hd";
                    case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static String pCMOplmOO(String str) {
        if (str == null) {
            return null;
        }
        String tGbU5au = EffectDef_p54LN8d.tGbU5au(str);
        switch (tGbU5au.hashCode()) {
            case -1833600100:
                return tGbU5au.equals("video/x-mvhevc") ? "video/mv-hevc" : tGbU5au;
            case -1007807498:
                return tGbU5au.equals("audio/x-flac") ? "audio/flac" : tGbU5au;
            case -979095690:
                return tGbU5au.equals("application/x-mpegurl") ? "application/x-mpegURL" : tGbU5au;
            case -586683234:
                return tGbU5au.equals("audio/x-wav") ? "audio/wav" : tGbU5au;
            case -432836268:
                return tGbU5au.equals("audio/mpeg-l1") ? "audio/mpeg-L1" : tGbU5au;
            case -432836267:
                return tGbU5au.equals("audio/mpeg-l2") ? "audio/mpeg-L2" : tGbU5au;
            case 187090231:
                return tGbU5au.equals("audio/mp3") ? "audio/mpeg" : tGbU5au;
            default:
                return tGbU5au;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean ul9uLJUM(String str, String str2) {
        yvIgG ADIKda;
        int f6rOkeW2;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                }
                break;
            case -1354451219:
                if (str.equals("application/vnd.dvb.ait")) {
                }
                break;
            case -1348231605:
                if (str.equals("application/x-icy")) {
                }
                break;
            case -1265048566:
                if (str.equals("application/x-camera-motion")) {
                }
                break;
            case -1248341703:
                if (str.equals("application/id3")) {
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                }
                break;
            case -53558318:
                if (!str.equals("audio/mp4a-latm") || str2 == null || (ADIKda = ADIKda(str2)) == null || (f6rOkeW2 = ADIKda.f6rOkeW()) == 0 || f6rOkeW2 == 16) {
                }
                break;
            case -43764892:
                if (str.equals("application/meta")) {
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                }
                break;
            case 469933706:
                if (str.equals("application/x-media3-cues")) {
                }
                break;
            case 1054472807:
                if (str.equals("application/x-itut-t35")) {
                }
                break;
            case 1154383568:
                if (str.equals("application/x-emsg")) {
                }
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                }
                break;
            case 1652648887:
                if (str.equals("application/x-scte35")) {
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                }
                break;
        }
        return false;
    }

    public static boolean whjgU(String str) {
        return "video".equals(AAWjF6fH(str));
    }
}
