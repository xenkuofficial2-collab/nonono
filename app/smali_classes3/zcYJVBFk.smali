.class public final synthetic LzcYJVBFk;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDvt01usk;


# instance fields
.field public final synthetic GNJJJSAf:LGraphics_xTQz4LZi;

.field public final synthetic VjuiSz15:I


# direct methods
.method public synthetic constructor <init>(LGraphics_xTQz4LZi;I)V
    .locals 0

    iput p2, p0, LzcYJVBFk;->VjuiSz15:I

    iput-object p1, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final VjuiSz15(Ljava/lang/Integer;)V
    .locals 1

    iget v0, p0, LzcYJVBFk;->VjuiSz15:I

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->UHRdfFZU(LGraphics_xTQz4LZi;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->CGCJaHsiIM(LGraphics_xTQz4LZi;I)V

    return-void

    :pswitch_1
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->GNJJJSAf(LGraphics_xTQz4LZi;I)V

    return-void

    :pswitch_2
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-virtual {v0, p1}, LGraphics_xTQz4LZi;->w0KhwPmH4(I)V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_3
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-virtual {v0, p1}, LGraphics_xTQz4LZi;->w0KhwPmH4(I)V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_4
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-virtual {v0, p1}, LGraphics_xTQz4LZi;->w0KhwPmH4(I)V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_5
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-virtual {v0, p1}, LGraphics_xTQz4LZi;->w0KhwPmH4(I)V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void

    :pswitch_6
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->VjuiSz15(LGraphics_xTQz4LZi;I)V

    return-void

    :pswitch_7
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->gF9zmS4(LGraphics_xTQz4LZi;I)V

    return-void

    :pswitch_8
    iget-object v0, p0, LzcYJVBFk;->GNJJJSAf:LGraphics_xTQz4LZi;

    invoke-static {v0, p1}, LGraphics_xTQz4LZi;->GKq38MfC(LGraphics_xTQz4LZi;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
