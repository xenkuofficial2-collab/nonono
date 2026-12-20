.class public final LUI_E9psu;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final whjgU:LUI_E9psu;


# instance fields
.field public final f6rOkeW:LUI_egEfn;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    sget-object v0, LUI_bu7hoKp0E;->VqSO4Lt:LUI_E9psu;

    sput-object v0, LUI_E9psu;->whjgU:LUI_E9psu;

    return-void

    :cond_0
    sget-object v0, LUI_egEfn;->whjgU:LUI_E9psu;

    sput-object v0, LUI_E9psu;->whjgU:LUI_E9psu;

    return-void
.end method

.method public constructor <init>(LUI_E9psu;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_5

    iget-object p1, p1, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    instance-of v1, p1, LUI_bu7hoKp0E;

    if-eqz v1, :cond_0

    new-instance v0, LUI_bu7hoKp0E;

    move-object v1, p1

    check-cast v1, LUI_bu7hoKp0E;

    invoke-direct {v0, p0, v1}, LUI_bu7hoKp0E;-><init>(LUI_E9psu;LUI_bu7hoKp0E;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    instance-of v1, p1, LYDBFha4f;

    if-eqz v1, :cond_1

    new-instance v0, LYDBFha4f;

    move-object v1, p1

    check-cast v1, LYDBFha4f;

    invoke-direct {v0, p0, v1}, LYDBFha4f;-><init>(LUI_E9psu;LYDBFha4f;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    instance-of v0, p1, LbJVJC;

    if-eqz v0, :cond_2

    new-instance v0, LbJVJC;

    move-object v1, p1

    check-cast v1, LbJVJC;

    invoke-direct {v0, p0, v1}, LbJVJC;-><init>(LUI_E9psu;LbJVJC;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    goto :goto_0

    :cond_2
    instance-of v0, p1, Lk2Zk9MS;

    if-eqz v0, :cond_3

    new-instance v0, Lk2Zk9MS;

    move-object v1, p1

    check-cast v1, Lk2Zk9MS;

    invoke-direct {v0, p0, v1}, Lk2Zk9MS;-><init>(LUI_E9psu;Lk2Zk9MS;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    goto :goto_0

    :cond_3
    instance-of v0, p1, LUI_QhRbb7;

    if-eqz v0, :cond_4

    new-instance v0, LUI_QhRbb7;

    move-object v1, p1

    check-cast v1, LUI_QhRbb7;

    invoke-direct {v0, p0, v1}, LUI_QhRbb7;-><init>(LUI_E9psu;LUI_QhRbb7;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    goto :goto_0

    :cond_4
    new-instance v0, LUI_egEfn;

    invoke-direct {v0, p0}, LUI_egEfn;-><init>(LUI_E9psu;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    :goto_0
    invoke-virtual {p1, p0}, LUI_egEfn;->l844Z(LUI_E9psu;)V

    return-void

    :cond_5
    new-instance p1, LUI_egEfn;

    invoke-direct {p1, p0}, LUI_egEfn;-><init>(LUI_E9psu;)V

    iput-object p1, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 115
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 116
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 117
    new-instance v0, LUI_bu7hoKp0E;

    invoke-direct {v0, p0, p1}, LUI_bu7hoKp0E;-><init>(LUI_E9psu;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    return-void

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 118
    new-instance v0, LYDBFha4f;

    invoke-direct {v0, p0, p1}, LYDBFha4f;-><init>(LUI_E9psu;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    return-void

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    .line 119
    new-instance v0, LbJVJC;

    invoke-direct {v0, p0, p1}, LbJVJC;-><init>(LUI_E9psu;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    return-void

    .line 120
    :cond_2
    new-instance v0, Lk2Zk9MS;

    invoke-direct {v0, p0, p1}, Lk2Zk9MS;-><init>(LUI_E9psu;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    return-void
.end method

.method public static ezDzCv6(Landroid/view/WindowInsets;Landroid/view/View;)LUI_E9psu;
    .locals 2

    new-instance v0, LUI_E9psu;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0, p0}, LUI_E9psu;-><init>(Landroid/view/WindowInsets;)V

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object p0, LUI_YLklNBk9A;->f6rOkeW:Ljava/lang/reflect/Field;

    invoke-static {p1}, LUI_jj90yEyE;->f6rOkeW(Landroid/view/View;)LUI_E9psu;

    move-result-object p0

    iget-object v1, v0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    invoke-virtual {v1, p0}, LUI_egEfn;->rGxYDgGQl(LUI_E9psu;)V

    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {v1, p0}, LUI_egEfn;->ul9uLJUM(Landroid/view/View;)V

    :cond_0
    return-object v0
.end method

.method public static f6rOkeW(LSZfC1kKe;IIII)LSZfC1kKe;
    .locals 5

    iget v0, p0, LSZfC1kKe;->f6rOkeW:I

    sub-int/2addr v0, p1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v2, p0, LSZfC1kKe;->whjgU:I

    sub-int/2addr v2, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v3, p0, LSZfC1kKe;->ezDzCv6:I

    sub-int/2addr v3, p3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v4, p0, LSZfC1kKe;->ul9uLJUM:I

    sub-int/2addr v4, p4

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-ne v0, p1, :cond_0

    if-ne v2, p2, :cond_0

    if-ne v3, p3, :cond_0

    if-ne v1, p4, :cond_0

    return-object p0

    :cond_0
    invoke-static {v0, v2, v3, v1}, LSZfC1kKe;->whjgU(IIII)LSZfC1kKe;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    instance-of v0, p1, LUI_E9psu;

    if-nez v0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    check-cast p1, LUI_E9psu;

    iget-object p0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    iget-object p1, p1, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final hashCode()I
    .locals 0

    iget-object p0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    invoke-virtual {p0}, LUI_egEfn;->hashCode()I

    move-result p0

    return p0
.end method

.method public final whjgU()Landroid/view/WindowInsets;
    .locals 1

    iget-object p0, p0, LUI_E9psu;->f6rOkeW:LUI_egEfn;

    instance-of v0, p0, LUI_QhRbb7;

    if-eqz v0, :cond_0

    check-cast p0, LUI_QhRbb7;

    iget-object p0, p0, LUI_QhRbb7;->ezDzCv6:Landroid/view/WindowInsets;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method
