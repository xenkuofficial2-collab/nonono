package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Jt291r {
    public static final List f6rOkeW;
    public static final ArrayList whjgU;

    static {
        List<rWPTY> w1oFEcp8 = oq9Xze3p.w1oFEcp8(new rWPTY("red", "Red", TimelineKeyframeEngine.ezDzCv6), new rWPTY("orange", "Orange", 30.0f), new rWPTY("yellow", "Yellow", 60.0f), new rWPTY("green", "Green", 120.0f), new rWPTY("cyan", "Cyan", 180.0f), new rWPTY("blue", "Blue", 240.0f), new rWPTY("purple", "Purple", 270.0f), new rWPTY("magenta", "Magenta", 300.0f));
        f6rOkeW = w1oFEcp8;
        ArrayList arrayList = new ArrayList();
        for (rWPTY rwpty : w1oFEcp8) {
            String f6rOkeW2 = rwpty.f6rOkeW("hue");
            String str = rwpty.whjgU;
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(new uPO8W(f6rOkeW2, "Hue", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 180.0f, null, str, null, 0, false, null, false, null, null, 32576), new uPO8W(rwpty.f6rOkeW("saturation"), "Saturation", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, str, null, 0, false, null, false, null, null, 32576), new uPO8W(rwpty.f6rOkeW("lightness"), "Lightness", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, str, null, 0, false, null, false, null, null, 32576)), arrayList);
        }
        whjgU = arrayList;
        BVWVeKmIb.RB9Whqf(arrayList, "\n", null, null, new zwEsaTUr(1), 30);
    }
}
