package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Typeface;
import java.lang.Character;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class Tk7Rnue {
    public static final Tk7Rnue f6rOkeW = new Tk7Rnue();
    public static final LinkedHashMap whjgU = new LinkedHashMap();
    public static final LinkedHashMap ezDzCv6 = new LinkedHashMap();
    public static final Set ul9uLJUM = MediaCodec_L8WylxF6.v1apS(Character.UnicodeScript.COMMON, Character.UnicodeScript.INHERITED, Character.UnicodeScript.LATIN, Character.UnicodeScript.GREEK, Character.UnicodeScript.CYRILLIC, Character.UnicodeScript.ARMENIAN, Character.UnicodeScript.GEORGIAN, Character.UnicodeScript.HAN, Character.UnicodeScript.HIRAGANA, Character.UnicodeScript.KATAKANA, Character.UnicodeScript.HANGUL, Character.UnicodeScript.BOPOMOFO, Character.UnicodeScript.THAI);

    public static GJCoMO1Io f6rOkeW(BNCXrIt bNCXrIt) {
        int i;
        int i2;
        ArrayList arrayList;
        float[] fArr;
        ArrayList arrayList2;
        int i3;
        String str;
        bNCXrIt.getClass();
        BNCXrIt f6rOkeW2 = BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, 200.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, "round", null, 31);
        LinkedHashMap linkedHashMap = whjgU;
        synchronized (linkedHashMap) {
            if (linkedHashMap.containsKey(f6rOkeW2)) {
                Object remove = linkedHashMap.remove(f6rOkeW2);
                linkedHashMap.put(f6rOkeW2, (GJCoMO1Io) remove);
                return (GJCoMO1Io) remove;
            }
            Paint paint = new Paint(1);
            Context context = aXXR203aB.f6rOkeW;
            Typeface whjgU2 = aXXR203aB.whjgU(f6rOkeW2.whjgU);
            if (whjgU2 == null) {
                whjgU2 = Typeface.DEFAULT;
            }
            int i4 = 0;
            Typeface create = Typeface.create(whjgU2, (f6rOkeW2.ezDzCv6 ? 1 : 0) | (f6rOkeW2.ul9uLJUM ? 2 : 0));
            create.getClass();
            paint.setTypeface(create);
            paint.setTextSize(200.0f);
            List list = Model3D_kWqxv.f6rOkeW;
            String str2 = f6rOkeW2.f6rOkeW;
            str2.getClass();
            List NypfFTf = PXGrCl.NypfFTf(new ZkrBfa(4, new PoseTrack_rr7SV(i4), new ukUXo4(DataModel_eQlr9C.whjgU(new DataModel_eQlr9C("[^\\r\\n]*(?:\\r\\n|\\r|\\n|$)"), str2), true, new qvLrDS(29))));
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(NypfFTf, 10));
            Iterator it = NypfFTf.iterator();
            while (it.hasNext()) {
                arrayList3.add((String) ((DataModel_yluye) it.next()).AAWjF6fH);
            }
            int size = arrayList3.size();
            float[] fArr2 = new float[size];
            for (int i5 = 0; i5 < size; i5++) {
                fArr2[i5] = paint.measureText((String) arrayList3.get(i5));
            }
            Float NrZbcH = vgE25n5N.NrZbcH(fArr2);
            float floatValue = NrZbcH != null ? NrZbcH.floatValue() : TimelineKeyframeEngine.ezDzCv6;
            float fontSpacing = paint.getFontSpacing();
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                GJCoMO1Io gJCoMO1Io = null;
                if (i7 >= size2) {
                    ArrayList arrayList5 = arrayList4;
                    if (!arrayList5.isEmpty()) {
                        try {
                            gJCoMO1Io = new GJCoMO1Io(arrayList5);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    LinkedHashMap linkedHashMap2 = whjgU;
                    synchronized (linkedHashMap2) {
                        linkedHashMap2.put(f6rOkeW2, gJCoMO1Io);
                        while (true) {
                            LinkedHashMap linkedHashMap3 = whjgU;
                            if (linkedHashMap3.size() > 8) {
                                Set keySet = linkedHashMap3.keySet();
                                keySet.getClass();
                                linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet));
                            }
                        }
                    }
                    return gJCoMO1Io;
                }
                Object obj = arrayList3.get(i7);
                int Ads_i8 = i7 + 1;
                int UI_i9 = i6 + 1;
                if (i6 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str3 = (String) obj;
                if (!FrFCZD.M2b6zB(str3)) {
                    String str4 = f6rOkeW2.l844Z;
                    float f = EffectDef_kpF3wsvz.efpUr(str4, "left") ? TimelineKeyframeEngine.ezDzCv6 : EffectDef_kpF3wsvz.efpUr(str4, "right") ? floatValue - fArr2[i6] : (floatValue - fArr2[i6]) / 2.0f;
                    float f2 = i6 * fontSpacing;
                    int i10 = i4;
                    while (true) {
                        if (i10 < str3.length()) {
                            int codePointAt = str3.codePointAt(i10);
                            if (ul9uLJUM.contains(Character.UnicodeScript.Ads_of(codePointAt))) {
                                i10 += Character.charCount(codePointAt);
                            } else {
                                ct5DDcp whjgU3 = whjgU(paint, f6rOkeW2, str3, i4, str3.length());
                                if (whjgU3 != null) {
                                    arrayList4.add(new gJkQW(whjgU3, f, f2, ((Number) ((DataModel_yluye) NypfFTf.get(i6)).ADIKda).intValue(), str3.length() + ((Number) ((DataModel_yluye) NypfFTf.get(i6)).ADIKda).intValue()));
                                }
                            }
                        } else {
                            BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                            characterInstance.setText(str3);
                            int first = characterInstance.first();
                            int next = characterInstance.next();
                            while (next != -1) {
                                if (FrFCZD.M2b6zB(str3.substring(first, next))) {
                                    i = size2;
                                    i2 = next;
                                    arrayList = arrayList3;
                                    fArr = fArr2;
                                    arrayList2 = arrayList4;
                                    i3 = i6;
                                    str = str3;
                                } else {
                                    ArrayList arrayList6 = arrayList4;
                                    str = str3;
                                    fArr = fArr2;
                                    i3 = i6;
                                    i2 = next;
                                    arrayList = arrayList3;
                                    arrayList2 = arrayList6;
                                    i = size2;
                                    float runAdvance = f + paint.getRunAdvance((CharSequence) str, 0, str3.length(), 0, str3.length(), false, first);
                                    ct5DDcp whjgU4 = whjgU(paint, f6rOkeW2, str, first, i2);
                                    if (whjgU4 != null) {
                                        float f3 = f2;
                                        f2 = f3;
                                        arrayList2.add(new gJkQW(whjgU4, runAdvance, f3, ((Number) ((DataModel_yluye) NypfFTf.get(i3)).ADIKda).intValue() + first, ((Number) ((DataModel_yluye) NypfFTf.get(i3)).ADIKda).intValue() + i2));
                                    }
                                }
                                next = characterInstance.next();
                                str3 = str;
                                first = i2;
                                arrayList4 = arrayList2;
                                i6 = i3;
                                arrayList3 = arrayList;
                                size2 = i;
                                fArr2 = fArr;
                            }
                        }
                    }
                }
                arrayList4 = arrayList4;
                i7 = Ads_i8;
                i6 = UI_i9;
                arrayList3 = arrayList3;
                size2 = size2;
                fArr2 = fArr2;
                i4 = 0;
            }
        }
    }

    public static ct5DDcp whjgU(Paint paint, BNCXrIt bNCXrIt, String str, int i, int i2) {
        RF7Zjcr rF7Zjcr = new RF7Zjcr(bNCXrIt.whjgU, bNCXrIt.ezDzCv6, bNCXrIt.ul9uLJUM, str.substring(i, i2));
        LinkedHashMap linkedHashMap = ezDzCv6;
        synchronized (linkedHashMap) {
            if (linkedHashMap.containsKey(rF7Zjcr)) {
                Object remove = linkedHashMap.remove(rF7Zjcr);
                linkedHashMap.put(rF7Zjcr, (ct5DDcp) remove);
                return (ct5DDcp) remove;
            }
            Path path = new Path();
            paint.getTextPath(str, i, i2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, path);
            ct5DDcp ct5ddcp = null;
            if (!path.isEmpty()) {
                Path path2 = new Path();
                if (!path2.UI_op(path, new Path(), Path.Op.UNION) || path2.isEmpty()) {
                    path2 = null;
                }
                if (path2 != null) {
                    path = path2;
                }
                int i3 = TR4by5.f6rOkeW[path.getFillType().ordinal()];
                JVpAf jVpAf = (i3 == 1 || i3 == 2) ? JVpAf.AAWjF6fH : JVpAf.ADIKda;
                ArrayList arrayList = new ArrayList();
                PathMeasure pathMeasure = new PathMeasure(path, false);
                Path path3 = new Path();
                do {
                    float length = pathMeasure.getLength();
                    if (length > TimelineKeyframeEngine.ezDzCv6) {
                        path3.reset();
                        if (pathMeasure.getSegment(TimelineKeyframeEngine.ezDzCv6, length, path3, true)) {
                            float[] approximate = path3.approximate(0.25f);
                            approximate.getClass();
                            int length2 = (approximate.length / 3) * 2;
                            float[] fArr = new float[length2];
                            int length3 = approximate.length / 3;
                            for (int i4 = 0; i4 < length3; i4++) {
                                int i5 = i4 * 2;
                                int i6 = i4 * 3;
                                fArr[i5] = approximate[i6 + 1];
                                fArr[i5 + 1] = approximate[i6 + 2];
                            }
                            if (length2 >= 6) {
                                arrayList.add(fArr);
                            }
                        }
                    }
                } while (pathMeasure.nextContour());
                if (!arrayList.isEmpty()) {
                    ct5ddcp = new ct5DDcp(arrayList, jVpAf);
                }
            }
            LinkedHashMap linkedHashMap2 = ezDzCv6;
            synchronized (linkedHashMap2) {
                linkedHashMap2.put(rF7Zjcr, ct5ddcp);
                while (true) {
                    LinkedHashMap linkedHashMap3 = ezDzCv6;
                    if (linkedHashMap3.size() > 1024) {
                        Set keySet = linkedHashMap3.keySet();
                        keySet.getClass();
                        linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet));
                    }
                }
            }
            return ct5ddcp;
        }
    }
}
