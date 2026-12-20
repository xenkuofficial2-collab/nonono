.class public abstract LUI_jj90yEyE;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static f6rOkeW(Landroid/view/View;)LUI_E9psu;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-static {v0, v1}, LUI_E9psu;->ezDzCv6(Landroid/view/WindowInsets;Landroid/view/View;)LUI_E9psu;

    move-result-object v0

    iget-object v1, v0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    invoke-virtual {v1, v0}, LUI_egEfn;->rGxYDgGQl(LUI_E9psu;)V

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {v1, p0}, LUI_egEfn;->ul9uLJUM(Landroid/view/View;)V

    return-object v0
.end method
