.class public final synthetic Ljc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic ezDzCv6:Landroid/content/Context;

.field public final synthetic f6rOkeW:I

.field public final synthetic whjgU:LUI_c6;


# direct methods
.method public synthetic constructor <init>(LUI_c6;Landroid/content/Context;I)V
    .locals 0

    iput p3, p0, Ljc0;->f6rOkeW:I

    iput-object p1, p0, Ljc0;->whjgU:LUI_c6;

    iput-object p2, p0, Ljc0;->ezDzCv6:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ljc0;->f6rOkeW:I

    iget-object v1, p0, Ljc0;->ezDzCv6:Landroid/content/Context;

    iget-object p0, p0, Ljc0;->whjgU:LUI_c6;

    packed-switch v0, :pswitch_data_0

    iget-object p0, p0, LUI_c6;->whjgU:LUI_a6;

    invoke-interface {p0, v1}, LUI_a6;->ul9uLJUM(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_0
    iget-object p0, p0, LUI_c6;->whjgU:LUI_a6;

    invoke-interface {p0, v1}, LUI_a6;->UgSSdblux(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
