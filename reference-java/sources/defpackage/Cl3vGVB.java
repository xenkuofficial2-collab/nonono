package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Cl3vGVB {
    public static final ObpsH ezDzCv6;
    public static final aEscxe1F f6rOkeW;
    public static final List whjgU;

    static {
        Float valueOf = Float.valueOf(0.85f);
        Float valueOf2 = Float.valueOf(0.08f);
        Float valueOf3 = Float.valueOf(0.8f);
        Float valueOf4 = Float.valueOf(0.3f);
        Float valueOf5 = Float.valueOf(0.05f);
        aEscxe1F aescxe1f = aEscxe1F.f6rOkeW;
        f6rOkeW = aescxe1f;
        Float valueOf6 = Float.valueOf(1.0f);
        Float valueOf7 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(oq9Xze3p.w1oFEcp8(valueOf6, valueOf7, valueOf7), oq9Xze3p.w1oFEcp8(valueOf6, valueOf6, valueOf7), oq9Xze3p.w1oFEcp8(valueOf7, valueOf6, valueOf7), oq9Xze3p.w1oFEcp8(valueOf7, valueOf6, valueOf6), oq9Xze3p.w1oFEcp8(valueOf7, valueOf7, valueOf6), oq9Xze3p.w1oFEcp8(valueOf6, valueOf7, valueOf6));
        whjgU = w1oFEcp8;
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new uPO8W("offset", "Offset", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192), new uPO8W("repeat", "Repeat", 1.0f, 0.1f, 20.0f, 100.0f, null, null, null, 2, false, null, false, null, null, 32192), new uPO8W("luma", "Luma", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, null, null, 2, false, null, false, null, null, 32192), aEscxe1F.UgSSdblux(aescxe1f, "smoothing", "Smoothing", 1.0f, 8), aEscxe1F.UgSSdblux(aescxe1f, "alpha", "Alpha", 1.0f, 8));
        ArrayList arrayList = new ArrayList();
        Iterator it = w1oFEcp8.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            List list = (List) next;
            aEscxe1F aescxe1f2 = f6rOkeW;
            String pCMOplmOO = lwH0w.pCMOplmOO(i2, "color");
            String pCMOplmOO2 = lwH0w.pCMOplmOO(i2, "Color ");
            float floatValue = ((Number) list.get(0)).floatValue();
            Iterator it2 = it;
            float floatValue2 = ((Number) list.get(1)).floatValue();
            float floatValue3 = ((Number) list.get(2)).floatValue();
            aescxe1f2.getClass();
            kD6XDyk.rinpGNjq6(aEscxe1F.ul9uLJUM(pCMOplmOO, pCMOplmOO2, floatValue, floatValue2, floatValue3), arrayList);
            i = i2;
            it = it2;
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList, w1oFEcp82);
        yLL1s yll1s = new yLL1s(1, 6, 1);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it3 = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it3;
            if (!vga4y9fVar.QVd7WzeM) {
                ezDzCv6 = new ObpsH("spectral_map", "Spectral Map", "Warna", UwABhz, Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        varying vec2 vTex;\n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize, uSrcTexelSize, uCompSize;\n        vec4 readUv(vec2 p) {\n            if (p.x<0.0 || p.y<0.0 || p.x>1.0 || p.y>1.0) return vec4(0.0);\n            return texture2D(uTexture,clamp(p,0.5*uSrcTexelSize,1.0-0.5*uSrcTexelSize));\n        }\n        vec3 straight(vec4 c) { return c.a>0.00001 ? c.rgb/c.a : vec3(0.0); }\n        float luma(vec3 c) { return dot(c,vec3(0.2126,0.7152,0.0722)); }\n        float hash(vec2 p) { return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n        float noise(vec2 p) {\n            vec2 i=floor(p),f=fract(p); f=f*f*(3.0-2.0*f);\n            return mix(mix(hash(i),hash(i+vec2(1,0)),f.x),\n                       mix(hash(i+vec2(0,1)),hash(i+vec2(1,1)),f.x),f.y);\n        }\n    \n            uniform float uOffset,uRepeat,uLuma,uSmoothing,uAlpha;\n            uniform float uColor1R,uColor1G,uColor1B,uColor2R,uColor2G,uColor2B;\n            uniform float uColor3R,uColor3G,uColor3B,uColor4R,uColor4G,uColor4B;\n            uniform float uColor5R,uColor5G,uColor5B,uColor6R,uColor6G,uColor6B;\n            vec3 spectrum(float p) {\n                vec3 a,Ads_b;float t=p*5.0;\n                if(t<1.0) {a=vec3(uColor1R,uColor1G,uColor1B);Ads_b=vec3(uColor2R,uColor2G,uColor2B);}\n                else if(t<2.0) {a=vec3(uColor2R,uColor2G,uColor2B);Ads_b=vec3(uColor3R,uColor3G,uColor3B);t-=1.0;}\n                else if(t<3.0) {a=vec3(uColor3R,uColor3G,uColor3B);Ads_b=vec3(uColor4R,uColor4G,uColor4B);t-=2.0;}\n                else if(t<4.0) {a=vec3(uColor4R,uColor4G,uColor4B);Ads_b=vec3(uColor5R,uColor5G,uColor5B);t-=3.0;}\n                else {a=vec3(uColor5R,uColor5G,uColor5B);Ads_b=vec3(uColor6R,uColor6G,uColor6B);t-=4.0;}\n                t=clamp(t,0.0,1.0);\n                return mix(a,Ads_b,mix(t,smoothstep(0.0,1.0,t),clamp(uSmoothing,0.0,1.0)));\n            }\n            void main() {\n                vec4 base=texture2D(uTexture,vTex);\n                if(uAlpha<=0.0 || base.a<=0.0) {gl_FragColor=base;return;}\n                vec3 rgb=straight(base);\n                float brightness=clamp(luma(clamp(rgb,0.0,1.0))*max(uLuma,0.0),0.0,1.0);\n                float position=brightness*clamp(uRepeat,0.1,20.0)+fract(uOffset);\n                float wrapped=fract(position);\n                // A positive exact endpoint uses Color 6, not a sudden jump to Color 1.\n                if(position>0.0 && wrapped<0.00001) wrapped=1.0;\n                vec3 mapped=spectrum(wrapped);\n                gl_FragColor=vec4(clamp(mix(rgb,mapped,clamp(uAlpha,0.0,1.0)),0.0,1.0)*base.a,base.a);\n            }\n        ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, null, bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, arrayList2, null, null, null, null, null, null, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("spectrum", "Spectrum", whjgU(whjgU)), new uhcXuDzt0("fire", "Fire", whjgU(oq9Xze3p.w1oFEcp8(oq9Xze3p.w1oFEcp8(Float.valueOf(0.03f), valueOf7, valueOf5), oq9Xze3p.w1oFEcp8(valueOf4, valueOf7, valueOf2), oq9Xze3p.w1oFEcp8(valueOf3, valueOf5, valueOf7), oq9Xze3p.w1oFEcp8(valueOf6, valueOf4, valueOf7), oq9Xze3p.w1oFEcp8(valueOf6, valueOf3, Float.valueOf(0.1f)), oq9Xze3p.w1oFEcp8(valueOf6, valueOf6, Float.valueOf(0.9f))))), new uhcXuDzt0("ocean", "Ocean", whjgU(oq9Xze3p.w1oFEcp8(oq9Xze3p.w1oFEcp8(valueOf7, Float.valueOf(0.01f), valueOf2), oq9Xze3p.w1oFEcp8(valueOf7, valueOf5, valueOf4), oq9Xze3p.w1oFEcp8(valueOf7, Float.valueOf(0.2f), Float.valueOf(0.65f)), oq9Xze3p.w1oFEcp8(valueOf7, Float.valueOf(0.6f), valueOf3), oq9Xze3p.w1oFEcp8(Float.valueOf(0.15f), Float.valueOf(0.95f), valueOf), oq9Xze3p.w1oFEcp8(valueOf, valueOf6, valueOf6))))), null, null, 0, null, null, null, 133953376);
                return;
            }
            int nextInt = vga4y9fVar.nextInt();
            aEscxe1F aescxe1f3 = f6rOkeW;
            aescxe1f3.getClass();
            arrayList2.add(aEscxe1F.ezDzCv6(lwH0w.pCMOplmOO(nextInt, "color"), "Color " + nextInt));
        }
    }

    public static ObpsH f6rOkeW() {
        return ezDzCv6;
    }

    public static Map whjgU(List list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            List list2 = (List) obj;
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8("R", "G", "B");
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
            int i3 = 0;
            for (Object obj2 : w1oFEcp8) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                arrayList2.add(new DataModel_yluye(lwH0w.ADIKda(i2, "color", (String) obj2), list2.get(i3)));
                i3 = i4;
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
            i = i2;
        }
        return P70L5.M2b6zB(arrayList);
    }
}
