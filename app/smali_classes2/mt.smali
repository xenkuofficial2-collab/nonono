.class public final Lmt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic AAWjF6fH:LGraphics_st;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(LGraphics_st;I)V
    .locals 0

    iput p2, p0, Lmt;->ADIKda:I

    iput-object p1, p0, Lmt;->AAWjF6fH:LGraphics_st;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lmt;->ADIKda:I

    iget-object p0, p0, Lmt;->AAWjF6fH:LGraphics_st;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LGraphics_st;->vnhhF08tq()V

    return-void

    :pswitch_0
    invoke-static {p0}, LGraphics_st;->BeCsUfuE(LGraphics_st;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
