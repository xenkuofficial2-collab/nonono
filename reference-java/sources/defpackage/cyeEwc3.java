package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class cyeEwc3 {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new RzOz2vrzS("floor.y", -20000.0f, 20000.0f, new UETcSn(28), new UvFCBjnK9(3)), new RzOz2vrzS("floor.size", 50.0f, 20000.0f, new zlCKpv(5), new UvFCBjnK9(10)), new RzOz2vrzS("floor.opacity", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(7), new UvFCBjnK9(11)), new RzOz2vrzS("floor.reflectivity", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(8), new UvFCBjnK9(12)), new RzOz2vrzS("floor.blur", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(9), new UvFCBjnK9(14)), new RzOz2vrzS("floor.fade", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(3), new UvFCBjnK9(13)), new RzOz2vrzS("fog.start", TimelineKeyframeEngine.ezDzCv6, 50000.0f, new zlCKpv(10), new UvFCBjnK9(15)), new RzOz2vrzS("fog.end", 1.0f, 50000.0f, new zlCKpv(11), new UvFCBjnK9(16)), new RzOz2vrzS("fog.density", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(12), new UvFCBjnK9(17)), new RzOz2vrzS("bloom.threshold", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(13), new UvFCBjnK9(2)), new RzOz2vrzS("bloom.intensity", TimelineKeyframeEngine.ezDzCv6, 4.0f, new UETcSn(29), new UvFCBjnK9(4)), new RzOz2vrzS("bloom.radius", 1.0f, 200.0f, new zlCKpv(0), new UvFCBjnK9(5)), new RzOz2vrzS("flare.intensity", TimelineKeyframeEngine.ezDzCv6, 4.0f, new zlCKpv(1), new UvFCBjnK9(6)), new RzOz2vrzS("flare.size", 0.1f, 4.0f, new zlCKpv(2), new UvFCBjnK9(7)), new RzOz2vrzS("flare.streaks", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(4), new UvFCBjnK9(8)), new RzOz2vrzS("flare.haze", TimelineKeyframeEngine.ezDzCv6, 1.0f, new zlCKpv(6), new UvFCBjnK9(9)));

    public static RzOz2vrzS f6rOkeW(String str) {
        str.getClass();
        Object obj = null;
        if (!str.startsWith("scene:")) {
            return null;
        }
        Iterator it = f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ("scene:".concat(((RzOz2vrzS) next).f6rOkeW).equals(str)) {
                obj = next;
                break;
            }
        }
        return (RzOz2vrzS) obj;
    }
}
