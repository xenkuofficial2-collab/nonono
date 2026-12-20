.class public final LO1PuDvpo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRj2299;


# static fields
.field public static UgSSdblux:Z = true


# instance fields
.field public ezDzCv6:LGraphics_GtVIpoQ;

.field public final f6rOkeW:LGraphics_x1Yof7A;

.field public final l844Z:LTiFHn;

.field public ul9uLJUM:Z

.field public final whjgU:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LGraphics_x1Yof7A;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO1PuDvpo;->f6rOkeW:LGraphics_x1Yof7A;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LO1PuDvpo;->whjgU:Ljava/lang/Object;

    new-instance v0, LTiFHn;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LO1PuDvpo;->l844Z:LTiFHn;

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-boolean v3, p0, LO1PuDvpo;->ul9uLJUM:Z

    if-nez v3, :cond_0

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    iput-boolean v2, p0, LO1PuDvpo;->ul9uLJUM:Z

    :cond_0
    new-instance v0, LUI_DmxMdT;

    invoke-direct {v0, v2, p0}, LUI_DmxMdT;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method


# virtual methods
.method public final ezDzCv6(LGraphics_x1Yof7A;)LUI_kamS3oD;
    .locals 3

    iget-object v0, p0, LO1PuDvpo;->ezDzCv6:LGraphics_GtVIpoQ;

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, LGraphics_GtVIpoQ;

    invoke-direct {v1, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    const v0, 0x7f0800c5

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 v0, -0x1

    invoke-virtual {p1, v1, v0}, LGraphics_x1Yof7A;->addView(Landroid/view/View;I)V

    iput-object v1, p0, LO1PuDvpo;->ezDzCv6:LGraphics_GtVIpoQ;

    return-object v1

    :cond_0
    return-object v0
.end method

.method public final f6rOkeW(LOScF1WZ;)V
    .locals 1

    iget-object p0, p0, LO1PuDvpo;->whjgU:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p1, LOScF1WZ;->rj2oTU:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, LOScF1WZ;->rj2oTU:Z

    invoke-virtual {p1}, LOScF1WZ;->whjgU()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final whjgU()LOScF1WZ;
    .locals 5

    iget-object v0, p0, LO1PuDvpo;->whjgU:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LO1PuDvpo;->f6rOkeW:LGraphics_x1Yof7A;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_0

    invoke-static {v1}, LUI_AbvFo;->UgSSdblux(LGraphics_x1Yof7A;)J

    :cond_0
    if-lt v2, v3, :cond_1

    new-instance p0, LGraphics_WojRW3y9;

    invoke-direct {p0}, LGraphics_WojRW3y9;-><init>()V

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    sget-boolean v1, LO1PuDvpo;->UgSSdblux:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    :try_start_1
    new-instance v1, LGraphics_w9P52YLss;

    iget-object v2, p0, LO1PuDvpo;->f6rOkeW:LGraphics_x1Yof7A;

    new-instance v3, LdJ5cJ;

    invoke-direct {v3}, LdJ5cJ;-><init>()V

    new-instance v4, LIPZeZUvD1;

    invoke-direct {v4}, LIPZeZUvD1;-><init>()V

    invoke-direct {v1, v2, v3, v4}, LGraphics_w9P52YLss;-><init>(LGraphics_x1Yof7A;LdJ5cJ;LIPZeZUvD1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    const/4 v1, 0x0

    :try_start_2
    sput-boolean v1, LO1PuDvpo;->UgSSdblux:Z

    new-instance v1, LGraphics_WM65o8Wki;

    iget-object v2, p0, LO1PuDvpo;->f6rOkeW:LGraphics_x1Yof7A;

    invoke-virtual {p0, v2}, LO1PuDvpo;->ezDzCv6(LGraphics_x1Yof7A;)LUI_kamS3oD;

    move-result-object p0

    invoke-direct {v1, p0}, LGraphics_WM65o8Wki;-><init>(LUI_kamS3oD;)V

    goto :goto_0

    :cond_2
    new-instance v1, LGraphics_WM65o8Wki;

    iget-object v2, p0, LO1PuDvpo;->f6rOkeW:LGraphics_x1Yof7A;

    invoke-virtual {p0, v2}, LO1PuDvpo;->ezDzCv6(LGraphics_x1Yof7A;)LUI_kamS3oD;

    move-result-object p0

    invoke-direct {v1, p0}, LGraphics_WM65o8Wki;-><init>(LUI_kamS3oD;)V

    :goto_0
    move-object p0, v1

    :goto_1
    new-instance v1, LOScF1WZ;

    invoke-direct {v1, p0}, LOScF1WZ;-><init>(LlsxuA6Zu;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-object v1

    :goto_2
    monitor-exit v0

    throw p0
.end method
