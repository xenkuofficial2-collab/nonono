.class public final synthetic Lus;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic AAWjF6fH:LUI_vs;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(LUI_vs;I)V
    .locals 0

    iput p2, p0, Lus;->ADIKda:I

    iput-object p1, p0, Lus;->AAWjF6fH:LUI_vs;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 2

    iget v0, p0, Lus;->ADIKda:I

    iget-object p0, p0, Lus;->AAWjF6fH:LUI_vs;

    packed-switch v0, :pswitch_data_0

    iget-object p0, p0, LUI_vs;->yzolvGg:LGraphics_cr;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, LGraphics_cr;->l844Z()V

    :cond_0
    return-void

    :pswitch_0
    iget-object p0, p0, LUI_vs;->yzolvGg:LGraphics_cr;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, LGraphics_cr;->HFMOOd6dn()V

    :cond_1
    return-void

    :pswitch_1
    iget-object v0, p0, LUI_vs;->yzolvGg:LGraphics_cr;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, LUI_vs;->LyrUgTu:Z

    if-nez v1, :cond_2

    invoke-virtual {v0}, LGraphics_cr;->QVd7WzeM()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LUI_vs;->LyrUgTu:Z

    :cond_2
    iget-object p0, p0, LUI_vs;->yzolvGg:LGraphics_cr;

    invoke-virtual {p0}, LGraphics_cr;->UgSSdblux()V

    :cond_3
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
