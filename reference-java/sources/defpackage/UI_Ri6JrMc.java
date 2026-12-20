package defpackage;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class UI_Ri6JrMc extends Filter {
    public UI_rxY3e f6rOkeW;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return this.f6rOkeW.ul9uLJUM((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursor;
        UI_DP4wN3e dP4wN3e = (UI_DP4wN3e) this.f6rOkeW;
        SearchView searchView = dP4wN3e.rj2oTU;
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursor = dP4wN3e.ADIKda(dP4wN3e.rGxYDgGQl, charSequence2);
            } catch (RuntimeException unused) {
            }
            if (cursor != null) {
                cursor.getCount();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                if (cursor == null) {
                    filterResults.count = cursor.getCount();
                    filterResults.values = cursor;
                } else {
                    filterResults.count = 0;
                    filterResults.values = null;
                }
                return filterResults;
            }
        }
        cursor = null;
        Filter.FilterResults filterResults2 = new Filter.FilterResults();
        if (cursor == null) {
        }
        return filterResults2;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        UI_rxY3e rxy3e = this.f6rOkeW;
        Cursor cursor = rxy3e.QVd7WzeM;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        rxy3e.whjgU((Cursor) obj);
    }
}
