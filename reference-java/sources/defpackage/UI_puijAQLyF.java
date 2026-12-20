package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class UI_puijAQLyF {
    public static final fhuwURNv UgSSdblux = new fhuwURNv(2);
    public final Rect f6rOkeW = new Rect();
    public final Rect whjgU = new Rect();
    public final Rect ezDzCv6 = new Rect();
    public final UI_XjEmpHE4a ul9uLJUM = new UI_XjEmpHE4a(new Analytics_hLre3N(this));
    public final ArrayList l844Z = new ArrayList();

    public static void ul9uLJUM(ViewGroup viewGroup, Rect rect) {
        int height = viewGroup.getHeight() + viewGroup.getScrollY();
        int width = viewGroup.getWidth() + viewGroup.getScrollX();
        rect.set(width, height, width, height);
    }

    public final View ezDzCv6(int i, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        Rect rect2 = this.whjgU;
        rect2.set(rect);
        if (i == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i == 66) {
            rect2.offset((-rect.width()) - 1, 0);
        } else if (i == 130) {
            rect2.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = (View) arrayList.get(i2);
            if (!EffectDef_kpF3wsvz.efpUr(view3, view) && !EffectDef_kpF3wsvz.efpUr(view3, viewGroup)) {
                Rect rect3 = this.ezDzCv6;
                view3.getFocusedRect(rect3);
                viewGroup.offsetDescendantRectToMyCoords(view3, rect3);
                G47j96X K9OlLG = PoseTrack_uoUWWh.K9OlLG(rect3);
                G47j96X K9OlLG2 = PoseTrack_uoUWWh.K9OlLG(rect2);
                G47j96X K9OlLG3 = PoseTrack_uoUWWh.K9OlLG(rect);
                dckJoht tGbU5au = EffectDef_Vc02bE4.tGbU5au(i);
                if (EffectDef_BglaSBzKQ.nccOKIk2y(K9OlLG, K9OlLG2, K9OlLG3, tGbU5au != null ? tGbU5au.f6rOkeW : 1)) {
                    rect2.set(rect3);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    public final View f6rOkeW(int i, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        ArrayList arrayList2;
        int indexOf;
        int lastIndexOf;
        int i2;
        Rect rect2 = this.f6rOkeW;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i != 1) {
            if (i != 2) {
                if (i == 17 || i == 33) {
                    ul9uLJUM(viewGroup, rect2);
                } else if (i == 66 || i == 130) {
                    int scrollY = viewGroup.getScrollY();
                    int scrollX = viewGroup.getScrollX();
                    rect2.set(scrollX, scrollY, scrollX, scrollY);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                ul9uLJUM(viewGroup, rect2);
            } else {
                int scrollY2 = viewGroup.getScrollY();
                int scrollX2 = viewGroup.getScrollX();
                rect2.set(scrollX2, scrollY2, scrollX2, scrollY2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            int scrollY3 = viewGroup.getScrollY();
            int scrollX3 = viewGroup.getScrollX();
            rect2.set(scrollX3, scrollY3, scrollX3, scrollY3);
        } else {
            ul9uLJUM(viewGroup, rect2);
        }
        View view2 = null;
        if (i != 1 && i != 2) {
            if (i == 17 || i == 33 || i == 66 || i == 130) {
                return ezDzCv6(i, rect2, view, viewGroup, arrayList);
            }
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Unknown direction: "));
            return null;
        }
        UI_XjEmpHE4a xjEmpHE4a = this.ul9uLJUM;
        try {
            xjEmpHE4a.f6rOkeW(arrayList, viewGroup);
            Collections.sort(arrayList, xjEmpHE4a);
            xjEmpHE4a.QVd7WzeM.f6rOkeW();
            xjEmpHE4a.AAWjF6fH.whjgU();
            xjEmpHE4a.ETXmI.f6rOkeW();
            xjEmpHE4a.ADIKda.f6rOkeW();
            int size = arrayList.size();
            if (size < 2) {
                return null;
            }
            if (i == 1) {
                arrayList2 = arrayList;
                if (size >= 2) {
                    view2 = (view == null || (indexOf = arrayList2.indexOf(view)) <= 0) ? (View) arrayList2.get(size - 1) : (View) arrayList2.get(indexOf - 1);
                }
            } else if (i == 2) {
                arrayList2 = arrayList;
                if (size >= 2) {
                    view2 = (view == null || (lastIndexOf = arrayList2.lastIndexOf(view)) < 0 || (i2 = lastIndexOf + 1) >= size) ? (View) arrayList2.get(0) : (View) arrayList2.get(i2);
                }
            } else if (i == 17 || i == 33 || i == 66 || i == 130) {
                arrayList2 = arrayList;
                view2 = ezDzCv6(i, this.f6rOkeW, view, viewGroup, arrayList2);
            } else {
                arrayList2 = arrayList;
            }
            return view2 == null ? (View) arrayList2.get(size - 1) : view2;
        } catch (Throwable th) {
            xjEmpHE4a.QVd7WzeM.f6rOkeW();
            xjEmpHE4a.AAWjF6fH.whjgU();
            xjEmpHE4a.ETXmI.f6rOkeW();
            xjEmpHE4a.ADIKda.f6rOkeW();
            throw th;
        }
    }

    public final View whjgU(int i, View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        View view2 = null;
        if (view != null && view != viewGroup) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup3 = null;
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                if (parent != viewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) parent;
                    if (viewGroup4.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                        viewGroup3 = viewGroup4;
                    }
                    parent = viewGroup4.getParent();
                } else if (viewGroup3 != null) {
                    viewGroup2 = viewGroup3;
                }
            }
        }
        viewGroup2 = viewGroup;
        View rj2oTU = EffectDef_gFtJR2g0.rj2oTU(view, viewGroup2, i);
        boolean Ads_z = true;
        View view3 = rj2oTU;
        while (rj2oTU != null) {
            if (rj2oTU.isFocusable() && rj2oTU.getVisibility() == 0 && (!rj2oTU.isInTouchMode() || rj2oTU.isFocusableInTouchMode())) {
                view2 = rj2oTU;
                break;
            }
            rj2oTU = EffectDef_gFtJR2g0.rj2oTU(rj2oTU, viewGroup2, i);
            boolean z2 = !Ads_z;
            if (!Ads_z) {
                view3 = view3 != null ? EffectDef_gFtJR2g0.rj2oTU(view3, viewGroup2, i) : null;
                if (view3 == rj2oTU) {
                    break;
                }
            }
            Ads_z = z2;
        }
        if (view2 != null) {
            return view2;
        }
        ArrayList<View> arrayList = this.l844Z;
        try {
            arrayList.clear();
            viewGroup2.addFocusables(arrayList, i, viewGroup2.isInTouchMode() ? 1 : 0);
            if (!arrayList.isEmpty()) {
                view2 = f6rOkeW(i, null, view, viewGroup2, arrayList);
            }
            arrayList.clear();
            return view2;
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }
}
