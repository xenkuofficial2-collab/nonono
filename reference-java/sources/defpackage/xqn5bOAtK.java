package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class xqn5bOAtK {
    public static final LX3NpR f6rOkeW;
    public static final List whjgU;

    static {
        LX3NpR lX3NpR = LX3NpR.f6rOkeW;
        f6rOkeW = lX3NpR;
        aEscxe1F aescxe1f = aEscxe1F.f6rOkeW;
        uPO8W pCMOplmOO = LX3NpR.pCMOplmOO(lX3NpR, "maxTime", "Max Displacement (seconds)", 0.25f, TimelineKeyframeEngine.ezDzCv6, 5.0f, null, 3, 32);
        uPO8W f6rOkeW2 = uPO8W.f6rOkeW(LX3NpR.pCMOplmOO(lX3NpR, "samples", "Time Resolution", 9.0f, 3.0f, 33.0f, null, 0, 32), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 31743);
        uPO8W upo8w = LX3NpR.ezDzCv6;
        ObpsH ul9uLJUM = ul9uLJUM("time_displacement", "Time Displacement", oq9Xze3p.w1oFEcp8(pCMOplmOO, f6rOkeW2, upo8w, aEscxe1F.whjgU(aescxe1f, "invert", "Invert Map", 12), aEscxe1F.whjgU(aescxe1f, "viewMap", "View Map", 12)), "\n        uniform float uMaxTime,uSamples,uPlacement,uInvert,uViewMap;\n        vec4 %FN%(vec2 p) {\n            vec4 old=readUv(p); vec2 q=%P%local(p);\n            if(uMapOn<0.5) return texture2D(uTemporalFrame,p);\n            vec4 m=%P%mapAt(q,uPlacement);\n            float level=clamp(%P%luma(%P%straight(m)),0.0,1.0);\n            if(uInvert>0.5)level=1.0-level;\n            if(uViewMap>0.5)return vec4(vec3(level)*m.a,m.a);\n            float count=max(3.0,floor(uSamples));if(mod(count,2.0)<0.5) count-=1.0;\n            float weight=max(0.0,1.0-abs(level-uTemporalPosition)*(count-1.0));\n            return %P%valid((uTemporalFirst>0.5?vec4(0):old)+texture2D(uTemporalFrame,p)*weight);\n        }\n        ", LX3NpR.l844Z("Displacement Map"), null, 32);
        ArrayList UwABhz = BVWVeKmIb.UwABhz(Timeline_xc1.LjzdkTaiR(LX3NpR.ezDzCv6(3)), BVWVeKmIb.UwABhz(aEscxe1F.ul9uLJUM("newColor", "New Color", 1.0f, 1.0f, 1.0f), BVWVeKmIb.UwABhz(aEscxe1F.ul9uLJUM("prevColor", "Previous Color", 1.0f, 1.0f, 1.0f), BVWVeKmIb.UwABhz(LX3NpR.whjgU("Center"), oq9Xze3p.w1oFEcp8(uPO8W.f6rOkeW(LX3NpR.pCMOplmOO(lX3NpR, "maxSteps", "Max Steps", 15.0f, 2.0f, 32.0f, null, 0, 32), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 31743), LX3NpR.UgSSdblux(0.8f, 8, "prevBrightness", "Previous Brightness"), LX3NpR.pCMOplmOO(lX3NpR, "prevHue", "Previous Hue Shift", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, null, 0, 96), Graphics_eUIIUBuip.rj2oTU("combine", "Combine New", oq9Xze3p.w1oFEcp8("Average", "Maximum", "Screen", "Add", "Over", "Under", "Minimum"), 0, null, 24), LX3NpR.pCMOplmOO(lX3NpR, "newOpacity", "New Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "blur", "Blur Amount", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 100.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "diffuse", "Diffuse Amount", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 100.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "zDist", "Z Distance", 1.0f, 0.01f, 10.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "rotate", "Rotate", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shiftX", "Shift X", TimelineKeyframeEngine.ezDzCv6, -2000.0f, 2000.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shiftY", "Shift Y", TimelineKeyframeEngine.ezDzCv6, -2000.0f, 2000.0f, null, 0, 96))))));
        String udFZ2CUi = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi("\n        uniform float uPrevBrightness,uPrevHue,uCombine,uNewOpacity,uBlur,uDiffuse,uZDist,uRotate,uShiftX,uShiftY,uCenterX,uCenterY,uEdge;\n        uniform float uPrevColorR,uPrevColorG,uPrevColorB,uNewColorR,uNewColorG,uNewColorB;\n        %BUBBLE_DECL%\n        vec4 %FN%(vec2 p) {\n            vec4 fresh=texture2D(uTemporalFrame,p);fresh.rgb*=vec3(uNewColorR,uNewColorG,uNewColorB);fresh*=uNewOpacity;\n            if(uTemporalFirst>0.5)return %P%valid(fresh);\n            vec2 size=%P%size(),center=vec2(uCenterX,uCenterY),q=%P%local(p);\n            q=center+(%P%rotate(-uRotate*0.0174532925)*((q-center)*size)-vec2(uShiftX,uShiftY))/size*max(uZDist,0.01);\n            %BUBBLE_APPLY%\n            // Both branches are on uniforms, so the whole draw takes one side: with Diffuse or\n            // Blur at 0 the noise and the 8 extra taps added nothing, on every one Ads_of Ads_up to 32 steps.\n            if(uDiffuse!=0.0)q+=(vec2(%P%noise(q*27.0),%P%noise(q*27.0+31.0))-0.5)*uDiffuse/size;\n            vec4 prev=vec4(0);\n            if(uBlur!=0.0){for(int j=-1;j<=1;j++){for(int i=-1;i<=1;i++){\n                prev+=%P%tap(q+vec2(float(i),float(j))*uBlur/size,uEdge)/9.0;\n            }}}else prev=%P%tap(q,uEdge);\n            vec3 rgb=%P%straight(prev)*vec3(uPrevColorR,uPrevColorG,uPrevColorB);\n            float angle=uPrevHue*0.0174532925;vec3 axis=normalize(vec3(1));\n            rgb=rgb*cos(angle)+cross(axis,rgb)*sin(angle)+axis*dot(axis,rgb)*(1.0-cos(angle));\n            prev.rgb=clamp(rgb,0.0,1.0)*prev.a;prev*=uPrevBrightness;\n            vec4 outColor;\n            if(uCombine<0.5)outColor=prev+fresh*(1.0-uPrevBrightness);\n            else if(uCombine<1.5)outColor=max(prev,fresh);\n            else if(uCombine<2.5)outColor=prev+fresh-prev*fresh;\n            else if(uCombine<3.5)outColor=prev+fresh;\n            else if(uCombine<4.5)outColor=fresh+prev*(1.0-fresh.a);\n            else if(uCombine<5.5)outColor=prev+fresh*(1.0-prev.a);\n            else outColor=min(prev,fresh);\n            return %P%valid(outColor);\n        }\n    ", "%BUBBLE_DECL%", ""), "%BUBBLE_APPLY%", "");
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        DataModel_yluye yluyeVar = new DataModel_yluye("edge", valueOf);
        Float valueOf2 = Float.valueOf(1.03f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("zDist", valueOf2);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("rotate", Float.valueOf(2.0f));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("shiftX", Float.valueOf(12.0f));
        Float valueOf3 = Float.valueOf(4.0f);
        ObpsH f6rOkeW3 = ObpsH.f6rOkeW(ul9uLJUM("feedback", "Feedback", UwABhz, udFZ2CUi, null, P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("combine", valueOf3)), 16), null, null, null, null, null, oq9Xze3p.w1oFEcp8(aEscxe1F.ezDzCv6("prevColor", "Previous Color"), aEscxe1F.ezDzCv6("newColor", "New Color")), null, null, null, null, null, 134215679);
        ObpsH f6rOkeW4 = ObpsH.f6rOkeW(ul9uLJUM("feedback_bubble", "Feedback Bubble", BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(LX3NpR.pCMOplmOO(lX3NpR, "bubbleAmount", "Bubble Amount", 12.0f, TimelineKeyframeEngine.ezDzCv6, 200.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "bubbleFreq", "Bubble Frequency", 4.0f, 0.1f, 30.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "bubbleRelX", "Relative Frequency X", 1.0f, 0.1f, 10.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "seed", "Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10000.0f, null, 0, 32)), UwABhz), T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi("\n        uniform float uPrevBrightness,uPrevHue,uCombine,uNewOpacity,uBlur,uDiffuse,uZDist,uRotate,uShiftX,uShiftY,uCenterX,uCenterY,uEdge;\n        uniform float uPrevColorR,uPrevColorG,uPrevColorB,uNewColorR,uNewColorG,uNewColorB;\n        %BUBBLE_DECL%\n        vec4 %FN%(vec2 p) {\n            vec4 fresh=texture2D(uTemporalFrame,p);fresh.rgb*=vec3(uNewColorR,uNewColorG,uNewColorB);fresh*=uNewOpacity;\n            if(uTemporalFirst>0.5)return %P%valid(fresh);\n            vec2 size=%P%size(),center=vec2(uCenterX,uCenterY),q=%P%local(p);\n            q=center+(%P%rotate(-uRotate*0.0174532925)*((q-center)*size)-vec2(uShiftX,uShiftY))/size*max(uZDist,0.01);\n            %BUBBLE_APPLY%\n            // Both branches are on uniforms, so the whole draw takes one side: with Diffuse or\n            // Blur at 0 the noise and the 8 extra taps added nothing, on every one Ads_of Ads_up to 32 steps.\n            if(uDiffuse!=0.0)q+=(vec2(%P%noise(q*27.0),%P%noise(q*27.0+31.0))-0.5)*uDiffuse/size;\n            vec4 prev=vec4(0);\n            if(uBlur!=0.0){for(int j=-1;j<=1;j++){for(int i=-1;i<=1;i++){\n                prev+=%P%tap(q+vec2(float(i),float(j))*uBlur/size,uEdge)/9.0;\n            }}}else prev=%P%tap(q,uEdge);\n            vec3 rgb=%P%straight(prev)*vec3(uPrevColorR,uPrevColorG,uPrevColorB);\n            float angle=uPrevHue*0.0174532925;vec3 axis=normalize(vec3(1));\n            rgb=rgb*cos(angle)+cross(axis,rgb)*sin(angle)+axis*dot(axis,rgb)*(1.0-cos(angle));\n            prev.rgb=clamp(rgb,0.0,1.0)*prev.a;prev*=uPrevBrightness;\n            vec4 outColor;\n            if(uCombine<0.5)outColor=prev+fresh*(1.0-uPrevBrightness);\n            else if(uCombine<1.5)outColor=max(prev,fresh);\n            else if(uCombine<2.5)outColor=prev+fresh-prev*fresh;\n            else if(uCombine<3.5)outColor=prev+fresh;\n            else if(uCombine<4.5)outColor=fresh+prev*(1.0-fresh.a);\n            else if(uCombine<5.5)outColor=prev+fresh*(1.0-prev.a);\n            else outColor=min(prev,fresh);\n            return %P%valid(outColor);\n        }\n    ", "%BUBBLE_DECL%", "uniform float uBubbleAmount,uBubbleFreq,uBubbleRelX,uSeed;"), "%BUBBLE_APPLY%", "q+=(vec2(%P%noise(q*vec2(uBubbleFreq*uBubbleRelX,uBubbleFreq)+uSeed),%P%noise(q*uBubbleFreq+17.0+uSeed))-0.5)*uBubbleAmount/size;"), null, P70L5.VIhQS3(new DataModel_yluye("edge", valueOf), new DataModel_yluye("bubbleAmount", Float.valueOf(30.0f)), new DataModel_yluye("combine", valueOf3), new DataModel_yluye("zDist", valueOf2)), 16), null, null, null, null, null, f6rOkeW3.ETXmI, null, null, null, null, null, 134215679);
        ObpsH ul9uLJUM2 = ul9uLJUM("blur_mocurves", "Blur MoCurves", BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(LX3NpR.pCMOplmOO(lX3NpR, "zDist", "Z Distance", 1.0f, 0.01f, 10.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "rotate", "Rotate", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shiftX", "Shift X", TimelineKeyframeEngine.ezDzCv6, -2000.0f, 2000.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shiftY", "Shift Y", TimelineKeyframeEngine.ezDzCv6, -2000.0f, 2000.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shutterDuration", "Shutter Duration (frames)", 1.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "shutterShift", "Shutter Shift (frames)", TimelineKeyframeEngine.ezDzCv6, -20.0f, 20.0f, null, 0, 96), LX3NpR.UgSSdblux(0.5f, 8, "exposureBias", "Exposure Bias"), uPO8W.f6rOkeW(LX3NpR.pCMOplmOO(lX3NpR, "samples", "Samples", 12.0f, 2.0f, 24.0f, null, 0, 32), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 31743), Graphics_eUIIUBuip.rj2oTU("mode", "Mode", oq9Xze3p.w1oFEcp8("Transform and Blur", "Blur Only"), 0, null, 24), LX3NpR.pCMOplmOO(lX3NpR, "brightness", "Brightness", 1.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, null, 0, 96), LX3NpR.ezDzCv6(3)), LX3NpR.whjgU("Center")), "\n        uniform float uCenterX,uCenterY,uZDist,uRotate,uShiftX,uShiftY,uMode,uBrightness;\n        uniform float uCurveCenterX,uCurveCenterY,uCurveZDist,uCurveRotate,uCurveShiftX,uCurveShiftY,uCurveWeight,uEdge;\n        vec2 %P%curve(vec2 q,vec2 c,float Ads_z,float r,vec2 shift){\n            vec2 size=%P%size();return c+(%P%rotate(-r*0.0174532925)*((q-c)*size)-shift)/size*max(Ads_z,0.01);\n        }\n        vec4 %FN%(vec2 p) {\n            vec2 q=%P%local(p),current=%P%curve(q,vec2(uCenterX,uCenterY),uZDist,uRotate,vec2(uShiftX,uShiftY));\n            vec2 moved=%P%curve(q,vec2(uCurveCenterX,uCurveCenterY),uCurveZDist,uCurveRotate,vec2(uCurveShiftX,uCurveShiftY));\n            if(uMode>0.5)moved+=q-current;\n            vec2 mapped=%P%uv(%P%wrap(moved,uEdge));\n            vec4 frame=(mapped.x<0.0||mapped.y<0.0||mapped.x>1.0||mapped.y>1.0)?vec4(0):texture2D(uTemporalFrame,mapped);\n            vec4 old=uTemporalFirst>0.5?vec4(0):readUv(p);\n            return %P%valid(old+frame*uCurveWeight*uBrightness);\n        }\n        ", null, null, 48);
        whjgU = oq9Xze3p.w1oFEcp8(ul9uLJUM, f6rOkeW3, f6rOkeW4, ObpsH.f6rOkeW(ul9uLJUM2, null, null, null, P70L5.VIhQS3(new DataModel_yluye("shutterDuration", Float.valueOf(6.0f)), new DataModel_yluye("edge", valueOf)), null, null, null, null, null, null, null, 134217663), ObpsH.f6rOkeW(ezDzCv6("dissolve_pixelmosh", "Dissolve PixelMosh", oq9Xze3p.w1oFEcp8(LX3NpR.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, 12, "progress", "Dissolve Percent"), Graphics_eUIIUBuip.rj2oTU("direction", "Transition Direction", oq9Xze3p.w1oFEcp8("Dissolve Off to Background", "Dissolve On from Background"), 0, null, 24), aEscxe1F.whjgU(aescxe1f, "auto", "Auto Transition", 12), LX3NpR.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, 12, "slowInOut", "Slow In/Out"), uPO8W.f6rOkeW(LX3NpR.pCMOplmOO(lX3NpR, "frameInterval", "Frame Interval", 15.0f, 1.0f, 240.0f, null, 0, 32), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, null, null, 31743), aEscxe1F.whjgU(aescxe1f, "holdFrame", "Hold Frame", 12), LX3NpR.pCMOplmOO(lX3NpR, "holdTime", "Hold Time (seconds)", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 600.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "blockSizeX", "Block Size X", 32.0f, 4.0f, 256.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "blockSizeY", "Block Size Y", 32.0f, 4.0f, 256.0f, null, 0, 96), LX3NpR.pCMOplmOO(lX3NpR, "flowWarp", "Flow Warp Scale", 2.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, null, 0, 96), LX3NpR.UgSSdblux(0.8f, 8, "flowSmooth", "Flow Smoothness"), LX3NpR.UgSSdblux(0.7f, 8, "variation", "Variation"), LX3NpR.pCMOplmOO(lX3NpR, "seed", "Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10000.0f, null, 0, 32), upo8w, LX3NpR.ezDzCv6(3)), "\n        uniform float uLayerDuration,uAuto,uDirection,uSlowInOut;\n        uniform float uProgress,uBlockSizeX,uBlockSizeY,uFlowWarp,uFlowSmooth,uVariation,uSeed,uPlacement,uEdge;\n        float %P%held(vec2 p){return %P%luma(%P%straight(texture2D(uTemporalFrame,%P%uv(clamp(p,0.0,1.0)))));}\n        float %P%now(vec2 p){return %P%luma(%P%straight(%P%tap(p,3.0)));}\n        vec4 %FN%(vec2 p){\n            vec4 current=readUv(p);vec2 q=%P%local(p),size=%P%size();float t=uAuto>0.5?clamp(uTime/max(uLayerDuration,0.001),0.0,1.0):clamp(uProgress,0.0,1.0);\n            t=mix(t,t*t*(3.0-2.0*t),uSlowInOut);if(uDirection>0.5)t=1.0-t;\n            vec4 background=uMapOn>0.5?%P%mapAt(q,uPlacement):vec4(0);\n            if(t<=0.0)return current;if(t>=1.0)return background;\n            vec2 block=vec2(uBlockSizeX,uBlockSizeY),cell=floor(q*size/block),center=(cell+0.5)*block/size;\n            float xx=0.0,xy=0.0,yy=0.0,Graphics_xt=0.0,yt=0.0;\n            for(int j=-1;j<=1;j++){for(int i=-1;i<=1;i++){\n                vec2 s=center+vec2(float(i),float(j))*block/size*0.3,e=1.0/size;\n                float gx=(%P%now(s+vec2(e.x,0))-%P%now(s-vec2(e.x,0))+%P%held(s+vec2(e.x,0))-%P%held(s-vec2(e.x,0)))*0.25;\n                float gy=(%P%now(s+vec2(0,e.y))-%P%now(s-vec2(0,e.y))+%P%held(s+vec2(0,e.y))-%P%held(s-vec2(0,e.y)))*0.25;\n                float dt=%P%now(s)-%P%held(s);xx+=gx*gx;xy+=gx*gy;yy+=gy*gy;Graphics_xt+=gx*dt;yt+=gy*dt;\n            }}\n            float reg=mix(0.0001,0.01,uFlowSmooth);xx+=reg;yy+=reg;\n            vec2 flow=vec2(yy*Graphics_xt-xy*yt,xx*yt-xy*Graphics_xt)/max(xx*yy-xy*xy,0.0000001);\n            flow=clamp(flow,-block,block)*uFlowWarp*sin(t*3.14159265)/size;\n            vec4 held=texture2D(uTemporalFrame,%P%uv(%P%wrap(q+flow,uEdge)));\n            float jitter=(%P%hash(cell+uSeed)-0.5)*uVariation;\n            float reveal=smoothstep(0.0,1.0,clamp(t+jitter*sin(t*3.14159265),0.0,1.0));\n            return %P%valid(mix(mix(current,held,sin(t*3.14159265)),background,reveal));\n        }\n        ", LX3NpR.l844Z("Background"), v9PYFr2V.rj2oTU("progress", 0.4f)), null, null, null, null, LX3NpR.f6rOkeW(lX3NpR, new aCfaIW(18), 1), null, null, null, null, null, null, 134216699));
    }

    public static ObpsH ezDzCv6(String str, String str2, List list, String str3, List list2, Map map) {
        String concat = "uniform sampler2D uTemporalFrame; uniform float uTemporalFirst,uTemporalNorm,uTemporalPosition;\n".concat(str3);
        LX3NpR lX3NpR = f6rOkeW;
        return ObpsH.f6rOkeW(LX3NpR.ul9uLJUM(lX3NpR, str, str2, "Gerak", list, concat, 0, list2, null, map, LX3NpR.f6rOkeW(lX3NpR, null, 3), 160), null, null, null, null, null, null, rNQUL1DZ.TEMPORAL, null, null, null, null, 134086655);
    }

    public static List f6rOkeW() {
        return whjgU;
    }

    public static float l844Z(Map map, String str, float f, float f2, float f3) {
        map.getClass();
        Float f4 = (Float) map.get(str);
        float floatValue = f4 != null ? f4.floatValue() : f;
        return Math.abs(floatValue) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(floatValue, f2, f3) : f;
    }

    public static /* synthetic */ ObpsH ul9uLJUM(String str, String str2, List list, String str3, List list2, Map map, int i) {
        if ((i & 16) != 0) {
            list2 = iSrlW8ZYG.ADIKda;
        }
        List list3 = list2;
        if ((i & 32) != 0) {
            map = LQieKsISC.ADIKda;
        }
        return ezDzCv6(str, str2, list, str3, list3, map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0179, code lost:
    
        if (EffectDef_r20.equals("feedback") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x018d, code lost:
    
        r0 = (int) l844Z(r26, "maxSteps", 15.0f, 2.0f, 32.0f);
        r10 = defpackage.ModelVideoImportPipeline.RJNeFuOXC((UI_r6 * r21) / 1000.0d) * 1000.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a2, code lost:
    
        if (UI_r6 >= 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a4, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01b2, code lost:
    
        if (((long) java.lang.Math.floor((r10 / r5) + 0.5d)) != r21) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b4, code lost:
    
        r0 = defpackage.EffectDef_p54LN8d.udFZ2CUi(r0 - 1, 0);
        r1 = new java.util.ArrayList(defpackage.vughN.nRQYckxJL(r0, 10));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01cb, code lost:
    
        if (((defpackage.vga4y9f) r0).QVd7WzeM == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01cd, code lost:
    
        r10 = (r8 - r2.nextInt()) * 1000.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01d7, code lost:
    
        if (UI_r6 >= 1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01d9, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01dc, code lost:
    
        r1.add(java.lang.Long.valueOf((long) java.lang.Math.floor((r10 / r2) + 0.5d)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01db, code lost:
    
        r2 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01ed, code lost:
    
        r0 = new java.util.ArrayList();
        r2 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01f6, code lost:
    
        if (r15 >= r2) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01f8, code lost:
    
        r5 = r1.get(r15);
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0207, code lost:
    
        if (((java.lang.Number) r5).longValue() < r23) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0209, code lost:
    
        r0.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x020d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x020e, code lost:
    
        r0 = defpackage.EffectDef_p54LN8d.udFZ2CUi(r0 - 1, 0);
        r5 = new java.util.ArrayList(defpackage.vughN.nRQYckxJL(r0, 10));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0225, code lost:
    
        if (((defpackage.vga4y9f) r0).QVd7WzeM == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0227, code lost:
    
        r5.add(java.lang.Long.valueOf(r21 - defpackage.ModelVideoImportPipeline.RJNeFuOXC((r7.nextInt() * 1000.0d) / UI_r6)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x023e, code lost:
    
        r0 = new java.util.ArrayList();
        r1 = r5.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0247, code lost:
    
        if (r15 >= r1) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0249, code lost:
    
        r2 = r5.get(r15);
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0258, code lost:
    
        if (((java.lang.Number) r2).longValue() < r23) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x025a, code lost:
    
        r0.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x025e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a6, code lost:
    
        r5 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0182, code lost:
    
        if (EffectDef_r20.equals("feedback_bubble") == false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List whjgU(String str, long j, long j2, int i, Map map) {
        long floor;
        long l844Z;
        str.getClass();
        map.getClass();
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 1, 240);
        int i2 = 0;
        switch (str.hashCode()) {
            case -1522420090:
                break;
            case -191501435:
                break;
            case 138741935:
                if (str.equals("dissolve_pixelmosh")) {
                    int l844Z2 = (int) l844Z(map, "frameInterval", 15.0f, 1.0f, 240.0f);
                    if (l844Z(map, "holdFrame", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f) > 0.5f) {
                        floor = ModelVideoImportPipeline.RJNeFuOXC(l844Z(map, "holdTime", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 600.0f) * 1000.0f) + j2;
                    } else {
                        long j3 = j - j2;
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        double d = l844Z2;
                        floor = ((long) (((Math.floor(((j3 * Nz1TwXGk) / 1000.0d) / d) * d) * 1000.0d) / Nz1TwXGk)) + j2;
                    }
                    return Timeline_xc1.LjzdkTaiR(Long.valueOf(floor));
                }
                return Timeline_xc1.LjzdkTaiR(Long.valueOf(j));
            case 165825803:
                if (str.equals("holomatrix")) {
                    if (l844Z(map, "disableTime", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f) > 0.5f) {
                        l844Z = j;
                    } else {
                        List list = OGAqC.f6rOkeW;
                        l844Z = OGAqC.l844Z(l844Z(map, "frameRate", 10.0f, 0.1f, 120.0f), j, j2);
                    }
                    return Timeline_xc1.LjzdkTaiR(Long.valueOf(l844Z));
                }
                return Timeline_xc1.LjzdkTaiR(Long.valueOf(j));
            case 778476105:
                if (str.equals("time_displacement")) {
                    int l844Z3 = (int) l844Z(map, "samples", 9.0f, 3.0f, 33.0f);
                    if (l844Z3 % 2 == 0) {
                        l844Z3--;
                    }
                    double l844Z4 = l844Z(map, "maxTime", 0.25f, TimelineKeyframeEngine.ezDzCv6, 5.0f) * 1000.0d;
                    yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z3);
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                    Iterator it = rinpGNjq6.iterator();
                    while (true) {
                        if (!((vga4y9f) it).QVd7WzeM) {
                            return arrayList;
                        }
                        arrayList.add(Long.valueOf(ModelVideoImportPipeline.RJNeFuOXC((((r8.nextInt() * 2.0d) / (l844Z3 - 1)) - 1.0d) * l844Z4) + j));
                    }
                }
                return Timeline_xc1.LjzdkTaiR(Long.valueOf(j));
            case 1107521118:
                if (str.equals("blur_mocurves")) {
                    double d2 = Nz1TwXGk;
                    double l844Z5 = (l844Z(map, "shutterDuration", 1.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f) * 1000.0d) / d2;
                    double l844Z6 = (l844Z(map, "shutterShift", TimelineKeyframeEngine.ezDzCv6, -20.0f, 20.0f) * 1000.0d) / d2;
                    yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, (int) l844Z(map, "samples", 12.0f, 2.0f, 24.0f));
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                    Iterator it2 = rinpGNjq62.iterator();
                    while (true) {
                        if (!((vga4y9f) it2).QVd7WzeM) {
                            return arrayList2;
                        }
                        arrayList2.add(Long.valueOf(ModelVideoImportPipeline.RJNeFuOXC((((r10.nextInt() / (r0 - 1)) - 0.5d) * l844Z5) + l844Z6) + j));
                    }
                }
                return Timeline_xc1.LjzdkTaiR(Long.valueOf(j));
            default:
                return Timeline_xc1.LjzdkTaiR(Long.valueOf(j));
        }
    }
}
