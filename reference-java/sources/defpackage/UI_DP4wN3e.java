package defpackage;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.eureka.keytools.R;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class UI_DP4wN3e extends UI_rxY3e implements View.OnClickListener {
    public static final /* synthetic */ int rDKpR1 = 0;
    public int JDp16;
    public final int K9OlLG;
    public final int LjzdkTaiR;
    public final Context O6GpiiET;
    public final int VqSO4Lt;
    public int YjE2wtb2;
    public int efpUr;
    public int kYyJL6z;
    public int nccOKIk2y;
    public final LayoutInflater qLct9R1Ik;
    public final SearchableInfo rGxYDgGQl;
    public final SearchView rj2oTU;
    public ColorStateList u7AVZt5;
    public final WeakHashMap v1apS;
    public int wDcZsq;
    public int wG8XtF;

    public UI_DP4wN3e(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.AAWjF6fH = true;
        this.QVd7WzeM = null;
        this.ADIKda = false;
        this.ETXmI = -1;
        this.yzolvGg = new uBWdrgA(this);
        this.LyrUgTu = new fAAli9(this);
        this.VqSO4Lt = suggestionRowLayout;
        this.K9OlLG = suggestionRowLayout;
        this.qLct9R1Ik = (LayoutInflater) context.getSystemService("layout_inflater");
        this.kYyJL6z = 1;
        this.nccOKIk2y = -1;
        this.efpUr = -1;
        this.wG8XtF = -1;
        this.YjE2wtb2 = -1;
        this.wDcZsq = -1;
        this.JDp16 = -1;
        this.rj2oTU = searchView;
        this.rGxYDgGQl = searchableInfo;
        this.LjzdkTaiR = searchView.getSuggestionCommitIconResId();
        this.O6GpiiET = context;
        this.v1apS = weakHashMap;
    }

    public static String ETXmI(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Cursor ADIKda(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.O6GpiiET.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable UgSSdblux(String str) {
        WeakHashMap weakHashMap = this.v1apS;
        Context context = this.O6GpiiET;
        Drawable drawable = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int parseInt = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + parseInt;
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(str2);
                Drawable newDrawable = constantState == null ? null : constantState.newDrawable();
                if (newDrawable != null) {
                    return newDrawable;
                }
                Drawable drawable2 = context.getDrawable(parseInt);
                if (drawable2 != null) {
                    weakHashMap.put(str2, drawable2.getConstantState());
                }
                return drawable2;
            } catch (Resources.NotFoundException unused) {
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(str);
                Drawable newDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (newDrawable2 != null) {
                    return newDrawable2;
                }
                Uri parse = Uri.parse(str);
                try {
                } catch (FileNotFoundException e) {
                    Objects.toString(parse);
                    e.getMessage();
                }
                if ("android.resource".equals(parse.getScheme())) {
                    try {
                        drawable = l844Z(parse);
                        if (drawable != null) {
                            weakHashMap.put(str, drawable.getConstantState());
                        }
                    } catch (Resources.NotFoundException unused3) {
                        throw new FileNotFoundException("Resource does not exist: " + parse);
                    }
                } else {
                    InputStream openInputStream = context.getContentResolver().openInputStream(parse);
                    if (openInputStream == null) {
                        throw new FileNotFoundException("Failed to open " + parse);
                    }
                    try {
                        drawable = Drawable.createFromStream(openInputStream, null);
                        if (drawable != null) {
                        }
                    } finally {
                        try {
                            openInputStream.close();
                        } catch (IOException unused4) {
                            parse.toString();
                        }
                    }
                }
            }
        }
        return drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a  */
    @Override // defpackage.UI_rxY3e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(View view, Cursor cursor) {
        int i;
        int i2;
        Drawable UgSSdblux;
        ActivityInfo activityInfo;
        int iconResource;
        String str;
        UI_zKDMDC zkdmdc = (UI_zKDMDC) view.getTag();
        int i3 = this.JDp16;
        int i4 = i3 != -1 ? cursor.getInt(i3) : 0;
        TextView textView = zkdmdc.f6rOkeW;
        TextView textView2 = zkdmdc.whjgU;
        ImageView imageView = zkdmdc.l844Z;
        if (textView != null) {
            String ETXmI = ETXmI(cursor, this.nccOKIk2y);
            textView.setText(ETXmI);
            if (TextUtils.isEmpty(ETXmI)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.O6GpiiET;
        if (textView2 != null) {
            String ETXmI2 = ETXmI(cursor, this.wG8XtF);
            if (ETXmI2 != null) {
                if (this.u7AVZt5 == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
                    this.u7AVZt5 = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(ETXmI2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.u7AVZt5, null), 0, ETXmI2.length(), 33);
                str = spannableString;
            } else {
                str = ETXmI(cursor, this.efpUr);
            }
            if (TextUtils.isEmpty(str)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(str);
            if (TextUtils.isEmpty(str)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView2 = zkdmdc.ezDzCv6;
        if (imageView2 != null) {
            int i5 = this.YjE2wtb2;
            if (i5 == -1) {
                UgSSdblux = null;
            } else {
                UgSSdblux = UgSSdblux(cursor.getString(i5));
                if (UgSSdblux == null) {
                    ComponentName searchActivity = this.rGxYDgGQl.getSearchActivity();
                    String flattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = this.v1apS;
                    if (weakHashMap.containsKey(flattenToShortString)) {
                        Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(flattenToShortString);
                        UgSSdblux = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, Token.CATCH);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e) {
                            e.toString();
                        }
                        if (iconResource != 0) {
                            Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                            if (drawable == null) {
                                searchActivity.flattenToShortString();
                            } else {
                                UgSSdblux = drawable;
                                weakHashMap.put(flattenToShortString, UgSSdblux != null ? null : UgSSdblux.getConstantState());
                            }
                        }
                        UgSSdblux = null;
                        weakHashMap.put(flattenToShortString, UgSSdblux != null ? null : UgSSdblux.getConstantState());
                    }
                    if (UgSSdblux == null) {
                        UgSSdblux = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView2.setImageDrawable(UgSSdblux);
            if (UgSSdblux == null) {
                imageView2.setVisibility(4);
            } else {
                imageView2.setVisibility(0);
                UgSSdblux.setVisible(false, false);
                UgSSdblux.setVisible(true, false);
            }
        }
        ImageView imageView3 = zkdmdc.ul9uLJUM;
        if (imageView3 != null) {
            int i6 = this.wDcZsq;
            Drawable UgSSdblux2 = i6 == -1 ? null : UgSSdblux(cursor.getString(i6));
            imageView3.setImageDrawable(UgSSdblux2);
            if (UgSSdblux2 != null) {
                imageView3.setVisibility(0);
                UgSSdblux2.setVisible(false, false);
                i = 1;
                UgSSdblux2.setVisible(true, false);
                i2 = this.kYyJL6z;
                if (i2 == 2 && (i2 != i || (i4 & 1) == 0)) {
                    imageView.setVisibility(8);
                    return;
                }
                imageView.setVisibility(0);
                imageView.setTag(textView.getText());
                imageView.setOnClickListener(this);
            }
            imageView3.setVisibility(8);
        }
        i = 1;
        i2 = this.kYyJL6z;
        if (i2 == 2) {
        }
        imageView.setVisibility(0);
        imageView.setTag(textView.getText());
        imageView.setOnClickListener(this);
    }

    @Override // defpackage.UI_rxY3e, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View inflate = this.qLct9R1Ik.inflate(this.VqSO4Lt, viewGroup, false);
            if (inflate != null) {
                ((UI_zKDMDC) inflate.getTag()).f6rOkeW.setText(e.toString());
            }
            return inflate;
        }
    }

    @Override // defpackage.UI_rxY3e, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View inflate = this.qLct9R1Ik.inflate(this.K9OlLG, viewGroup, false);
            inflate.setTag(new UI_zKDMDC(inflate));
            ((ImageView) inflate.findViewById(R.id.edit_query)).setImageResource(this.LjzdkTaiR);
            ((UI_zKDMDC) inflate.getTag()).f6rOkeW.setText(e.toString());
            return inflate;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    public final Drawable l844Z(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            MLInfer_w0AmcI.v1apS(uri, "No authority: ");
            return null;
        }
        try {
            Resources resourcesForApplication = this.O6GpiiET.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                MLInfer_w0AmcI.v1apS(uri, "No path: ");
                return null;
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    MLInfer_w0AmcI.v1apS(uri, "Single path segment Net_is not a resource ID: ");
                    return null;
                }
            } else {
                if (size != 2) {
                    MLInfer_w0AmcI.v1apS(uri, "More than two path segments: ");
                    return null;
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            MLInfer_w0AmcI.v1apS(uri, "No resource found for: ");
            return null;
        } catch (PackageManager.NameNotFoundException unused2) {
            MLInfer_w0AmcI.v1apS(uri, "No package found for authority: ");
            return null;
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.QVd7WzeM;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.QVd7WzeM;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.rj2oTU.AAWjF6fH((CharSequence) tag);
        }
    }

    @Override // defpackage.UI_rxY3e
    public final String ul9uLJUM(Cursor cursor) {
        String ETXmI;
        String ETXmI2;
        if (cursor == null) {
            return null;
        }
        String ETXmI3 = ETXmI(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (ETXmI3 != null) {
            return ETXmI3;
        }
        SearchableInfo searchableInfo = this.rGxYDgGQl;
        if (searchableInfo.shouldRewriteQueryFromData() && (ETXmI2 = ETXmI(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return ETXmI2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (ETXmI = ETXmI(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return ETXmI;
    }

    @Override // defpackage.UI_rxY3e
    public final void whjgU(Cursor cursor) {
        try {
            super.whjgU(cursor);
            if (cursor != null) {
                this.nccOKIk2y = cursor.getColumnIndex("suggest_text_1");
                this.efpUr = cursor.getColumnIndex("suggest_text_2");
                this.wG8XtF = cursor.getColumnIndex("suggest_text_2_url");
                this.YjE2wtb2 = cursor.getColumnIndex("suggest_icon_1");
                this.wDcZsq = cursor.getColumnIndex("suggest_icon_2");
                this.JDp16 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }
}
